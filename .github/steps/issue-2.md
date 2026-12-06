### 🎯 Objective
Implement [`NumberSorter.java`](src/main/java/collections/NumberSorter.java) using the **Two-Stack Sorting Algorithm** with `java.util.Stack<Integer>`.

---

### 📋 Acceptance Criteria
In `public void sort(int[] numbers, boolean ascending)`:
1. Create two stacks: `Stack<Integer> srcStack = new Stack<>();` and `Stack<Integer> destStack = new Stack<>();`.
2. Push all integers from `numbers` onto `srcStack`.
3. While `srcStack` is not empty:
   - Pop `int next = srcStack.pop();`.
   - While `destStack` is not empty and its top element is out of order:
     - If `ascending == true` and `destStack.peek() > next`, pop from `destStack` and push back onto `srcStack`.
     - If `ascending == false` and `destStack.peek() < next`, pop from `destStack` and push back onto `srcStack`.
   - Push `next` onto `destStack`.
4. Output the sorted contents of `destStack` on a single line prefixed with `"Sorted: "` (e.g. `Sorted: 1 2 3 4`).

---

### 🌿 Your GitHub Issue Workflow
1. Sync `main` and create a feature branch for this issue:
   ```bash
   git checkout main
   git pull origin main
   git checkout -b fix/issue-2-number-sorter
   ```
2. Implement `NumberSorter.java` and verify locally:
   ```bash
   mvn test -Dtest=Step1NameManagerTest,Step2NumberSorterTest
   ```
3. Commit and push your branch:
   ```bash
   git add src/main/java/collections/NumberSorter.java
   git commit -m "feat: implement two-stack NumberSorter algorithm (Closes #2)"
   git push -u origin fix/issue-2-number-sorter
   ```
4. Merge via Pull Request into `main` (or merge locally and push `main`) to close this Issue and unlock **Task 3**!
