# 📚 SSD Interactive Lab: Java Collections (Issue-Driven Workflow)
**Software Systems Development (CRN 12391) · Level 5**  
**The British College (Leeds Beckett University) · Sudan Pudasaini**

```
Progress: [██████░░░░░░░░░░░░] Step 1 of 3 (Issue #1 Active)
```

---

## 🎯 Current Assignment: Check Your GitHub Issues Tab!

Your first engineering ticket (**`[Task 1] Implement NameManager (List & Safe Iterator Removal)`**) has been opened in your repository's **[Issues](../../issues)** tab!

### Your Workflow for Task 1:
1. Open the **[Issues](../../issues)** tab and read **Task 1** carefully.
2. Create a feature branch referencing the issue:
   ```bash
   git checkout -b fix/issue-1-name-manager
   ```
3. Implement [`src/main/java/collections/NameManager.java`](src/main/java/collections/NameManager.java) and verify locally:
   ```bash
   mvn test -Dtest=Step1NameManagerTest
   ```
4. Commit with `Closes #1` and push your branch:
   ```bash
   git add src/main/java/collections/NameManager.java
   git commit -m "feat: implement NameManager list and iterator removal (Closes #1)"
   git push -u origin fix/issue-1-name-manager
   ```
   *GitHub Actions will run `Step1NameManagerTest` and comment test feedback directly on your Issue!*
5. Open a **Pull Request** to `main` on GitHub and merge it (or merge locally into `main` and push `main`).
6. Once merged to `main`, GitHub Actions will **automatically close Task 1** and **open Task 2**!
