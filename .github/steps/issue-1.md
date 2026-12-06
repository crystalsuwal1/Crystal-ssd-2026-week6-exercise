### 🎯 Objective
Implement [`NameManager.java`](src/main/java/collections/NameManager.java) using `java.util.List`, `java.util.ArrayList`, and `java.util.Iterator`.

---

### 📋 Acceptance Criteria
1. **`addName(String name)`**
   - Adds `name` to the internal `names` list.
   - Defensively ignores `null` values (do not add `null` to the list).
2. **`printNames()`**
   - Iterates over `names` (e.g., enhanced `for-each` loop) and prints each name to `System.out`.
3. **`removeLongNames()`**
   - Removes any name whose length is strictly greater than `15` characters (`name.length() > 15`).
   - **Constraint:** You **MUST** use an `Iterator<String>` (with `iter.remove()`) or `Collection.removeIf(...)` to avoid a `ConcurrentModificationException`!

---

### 🌿 Your GitHub Issue Workflow
1. Create a feature branch referencing this issue:
   ```bash
   git checkout -b fix/issue-1-name-manager
   ```
2. Implement the TODOs in `src/main/java/collections/NameManager.java`.
3. Verify locally with Maven:
   ```bash
   mvn test -Dtest=Step1NameManagerTest
   ```
4. Commit and push your feature branch:
   ```bash
   git add src/main/java/collections/NameManager.java
   git commit -m "feat: implement NameManager list and iterator removal (Closes #1)"
   git push -u origin fix/issue-1-name-manager
   ```
5. Open a **Pull Request** to `main` on GitHub (or merge into `main` locally and push `main`).
6. Once merged to `main` and all tests pass, GitHub Actions will **close this Issue** and **open Issue #2**!
