#!/usr/bin/env bash
# Automated Issue-Driven Evaluation & Step Advancement Script for SSD Week 6 Lab
# Manages GitHub Issues, posts test feedback, closes completed tasks, and unlocks next issues.

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="$(cd "$SCRIPT_DIR/../.." && pwd)"
STEP_FILE="$REPO_ROOT/.github/current_step.txt"
STEPS_DIR="$REPO_ROOT/.github/steps"
README_FILE="$REPO_ROOT/README.md"

cd "$REPO_ROOT"

# Ensure git identity is configured for automated commits
git config user.name "github-actions[bot]"
git config user.email "github-actions[bot]@users.noreply.github.com"

CURRENT_STEP="0"
if [ -f "$STEP_FILE" ]; then
  CURRENT_STEP=$(cat "$STEP_FILE" | tr -d '[:space:]')
fi

BRANCH="${REF_NAME:-$(git rev-parse --abbrev-ref HEAD)}"

echo "============================================================"
echo "🤖 SSD Issue-Driven Evaluator — Week 6 (Collections)"
echo "   Current Step: $CURRENT_STEP | Branch: $BRANCH"
echo "============================================================"

find_open_issue() {
  local query="$1"
  gh issue list --state open --search "$query in:title" --json number -q '.[0].number' 2>/dev/null || echo ""
}

ensure_issue_created() {
  local title="$1"
  local body_file="$2"
  local existing
  existing=$(gh issue list --state all --search "$title in:title" --json number -q '.[0].number' 2>/dev/null || echo "")
  if [ -z "$existing" ]; then
    gh issue create --title "$title" --body-file "$body_file"
  else
    echo "ℹ️  Issue '$title' already exists (#$existing)."
  fi
}

advance_on_main() {
  local next_step="$1"
  local next_readme="$2"
  local commit_msg="$3"

  echo "$next_step" > "$STEP_FILE"
  cp "$next_readme" "$README_FILE"
  git add "$README_FILE" "$STEP_FILE"
  git commit -m "$commit_msg [skip ci]"
  git push origin main
}

# Step 0 -> Initialize Issue #1
if [ "$CURRENT_STEP" = "0" ]; then
  echo "🚀 Initializing Lab: Creating Task 1 GitHub Issue..."
  git checkout main || true
  ensure_issue_created "[Task 1] Implement NameManager (List & Safe Iterator Removal)" "$STEPS_DIR/issue-1.md"
  advance_on_main "1" "$STEPS_DIR/step-1.md" "🤖 [Issue Lab] Open Task 1 and start Step 1"
  echo "✅ Task 1 Issue created! Check your repository Issues tab."
  exit 0
fi

if [ "$CURRENT_STEP" = "1" ]; then
  echo "🔍 Evaluating Task 1: NameManager..."
  ISSUE_NUM=$(find_open_issue "[Task 1]")

  if mvn -B test -Dtest=Step1NameManagerTest; then
    echo "✅ Task 1 tests passed!"
    if [ "$BRANCH" = "main" ]; then
      if [ -n "$ISSUE_NUM" ]; then
        gh issue comment "$ISSUE_NUM" --body "🎉 **All Task 1 tests passed on \`main\`!** Closing this issue and opening **Task 2**."
        gh issue close "$ISSUE_NUM"
      fi
      ensure_issue_created "[Task 2] Implement Two-Stack NumberSorter" "$STEPS_DIR/issue-2.md"
      advance_on_main "2" "$STEPS_DIR/step-2.md" "🤖 [Issue Lab] Close Task 1 and open Task 2"
      if [ -n "$GITHUB_STEP_SUMMARY" ]; then
        echo "## 🎉 Task 1 Completed! Task 2 Issue Opened!" >> "$GITHUB_STEP_SUMMARY"
      fi
    else
      if [ -n "$ISSUE_NUM" ]; then
        gh issue comment "$ISSUE_NUM" --body "✅ **Task 1 tests passed on branch \`$BRANCH\`!** Now open a Pull Request to \`main\` (or merge locally into \`main\` and push) to close this issue and unlock Task 2."
      fi
      if [ -n "$GITHUB_STEP_SUMMARY" ]; then
        echo "## ✅ Task 1 Tests Passed on \`$BRANCH\`" >> "$GITHUB_STEP_SUMMARY"
        echo "Merge your branch into \`main\` to close Issue #$ISSUE_NUM and unlock Task 2." >> "$GITHUB_STEP_SUMMARY"
      fi
    fi
  else
    echo "❌ Task 1 tests failed."
    if [ -n "$ISSUE_NUM" ]; then
      gh issue comment "$ISSUE_NUM" --body "❌ **Task 1 tests failed on branch \`$BRANCH\`.** Check \`NameManager.java\`:
- \`addName(String name)\` must store non-null names in \`names\`.
- \`printNames()\` must print each name to \`System.out\`.
- \`removeLongNames()\` must use \`Iterator<String>\` (or \`removeIf\`) to safely remove names with \`length() > 15\`."
    fi
    exit 1
  fi

elif [ "$CURRENT_STEP" = "2" ]; then
  echo "🔍 Evaluating Task 2: NumberSorter..."
  ISSUE_NUM=$(find_open_issue "[Task 2]")

  if mvn -B test -Dtest=Step1NameManagerTest,Step2NumberSorterTest; then
    echo "✅ Task 2 tests passed!"
    if [ "$BRANCH" = "main" ]; then
      if [ -n "$ISSUE_NUM" ]; then
        gh issue comment "$ISSUE_NUM" --body "🎉 **All Task 2 tests passed on \`main\`!** Closing this issue and opening **Task 3**."
        gh issue close "$ISSUE_NUM"
      fi
      ensure_issue_created "[Task 3] End-to-End Driver & Full Suite Verification" "$STEPS_DIR/issue-3.md"
      advance_on_main "3" "$STEPS_DIR/step-3.md" "🤖 [Issue Lab] Close Task 2 and open Task 3"
      if [ -n "$GITHUB_STEP_SUMMARY" ]; then
        echo "## 🎉 Task 2 Completed! Task 3 Issue Opened!" >> "$GITHUB_STEP_SUMMARY"
      fi
    else
      if [ -n "$ISSUE_NUM" ]; then
        gh issue comment "$ISSUE_NUM" --body "✅ **Task 2 tests passed on branch \`$BRANCH\`!** Merge into \`main\` via Pull Request (or local merge) to close this issue and unlock Task 3."
      fi
    fi
  else
    echo "❌ Task 2 tests failed."
    if [ -n "$ISSUE_NUM" ]; then
      gh issue comment "$ISSUE_NUM" --body "❌ **Task 2 tests failed on branch \`$BRANCH\`.** Check \`NumberSorter.java\`:
- Must use two \`Stack<Integer>\` instances (\`srcStack\` and \`destStack\`).
- Handle both \`ascending = true\` and \`ascending = false\`.
- Print \`\"Sorted: \"\` followed by space-separated values."
    fi
    exit 1
  fi

elif [ "$CURRENT_STEP" = "3" ]; then
  echo "🔍 Evaluating Task 3: Full Suite & Driver Integration..."
  ISSUE_NUM=$(find_open_issue "[Task 3]")

  if mvn -B test; then
    echo "✅ All tests passed! Lab completed!"
    if [ "$BRANCH" = "main" ]; then
      if [ -n "$ISSUE_NUM" ]; then
        gh issue comment "$ISSUE_NUM" --body "🏆 **All tests passed on \`main\`!** Closing Task 3 — Week 6 Collections Lab is 100% Complete!"
        gh issue close "$ISSUE_NUM"
      fi
      advance_on_main "completed" "$STEPS_DIR/completed.md" "🤖 [Issue Lab] Complete Week 6 Collections Lab"
      if [ -n "$GITHUB_STEP_SUMMARY" ]; then
        echo "## 🏆 100% Complete! All 3 Issues Resolved!" >> "$GITHUB_STEP_SUMMARY"
      fi
    else
      if [ -n "$ISSUE_NUM" ]; then
        gh issue comment "$ISSUE_NUM" --body "✅ **Full test suite passed on branch \`$BRANCH\`!** Merge into \`main\` to close this final issue and earn your completion badge."
      fi
    fi
  else
    echo "❌ Task 3 tests failed."
    if [ -n "$ISSUE_NUM" ]; then
      gh issue comment "$ISSUE_NUM" --body "❌ **Full test suite failed on branch \`$BRANCH\`.** Run \`mvn test\` locally to inspect failing assertions."
    fi
    exit 1
  fi

else
  echo "🎉 Lab already completed. Verifying all tests remain green..."
  mvn -B test
fi
