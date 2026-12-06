#!/usr/bin/env bash
# Quick-start script for SSD Week 6: Issue-Driven Collections Lab

set -e

echo "============================================================"
echo "🚀 Welcome to SSD Week 6: Issue-Driven Collections Lab!"
echo "   Module Lecturer: Sudan Pudasaini"
echo "   The British College (Leeds Beckett University)"
echo "============================================================"

CURRENT_STEP=$(cat .github/current_step.txt 2>/dev/null | tr -d '[:space:]' || echo "0")

if [ "$CURRENT_STEP" = "0" ]; then
  echo ""
  echo "📬 Triggering GitHub Actions to generate your first Task (Issue #1)..."
  git checkout main 2>/dev/null || true
  git commit --allow-empty -m "chore: start issue-driven lab"
  git push origin main
  echo ""
  echo "✅ Pushed! Wait ~15 seconds, then check your GitHub repository's 'Issues' tab"
  echo "   and run 'git pull origin main' to sync!"
else
  echo ""
  echo "ℹ️  Lab is already initialized at Step $CURRENT_STEP."
  echo "👉 Check your GitHub repository's 'Issues' tab for your active task."
fi
