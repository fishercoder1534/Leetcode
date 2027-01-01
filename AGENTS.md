# AGENTS.md

Repository guidelines for coding agents working in `fishercoder1534/Leetcode`.

## Overview

Java-first LeetCode solutions repository with additional solutions in SQL, JavaScript, C++, Python 3, and Shell, plus DSA pattern guides in `data_structures_n_algos_summary/` and problem index tables in `paginated_contents/`.

## Guiding Principles

- **Tests are mandatory for new solutions:** For any new solution added, corresponding unit tests **must** be added (e.g., `src/test/java/com/fishercoder/<bucket>/_<num>Test.java` covering the new solution). Otherwise, **fail the build** / do not consider the task complete or passing.

## Build, Test, and Lint

- **Toolchain:** JDK 27 (configured in `build.gradle`) and Gradle Wrapper 9.8.1 (`./gradlew`).
- **CI check (`.github/workflows/gradle.yml`):** `./gradlew build`
  - Compiles main/test sources, runs Checkstyle (`checkstyleMain` and `checkstyleTest`), and executes JUnit 5 tests in parallel.
- **Targeted commands:**
  - Run a single problem test: `./gradlew test --tests "com.fishercoder.<bucket>._<num>Test"`
  - Run Checkstyle only: `./gradlew checkstyleMain checkstyleTest`
  - Verify newly added solutions have tests: `./gradlew verifyNewSolutionsHaveTests` (override diff base with `-PsolutionTestBase=<ref>` or `SOLUTION_TEST_BASE`)
  - Run full verification: `./gradlew check`
- **Automated enforcement:** `verifyNewSolutionsHaveTests` (`gradle/verify-new-solution-tests.gradle`) is wired into `check` (and therefore `./gradlew build` and CI). It fails if a newly added `_<num>.java` file lacks `_<num>Test.java` or if a newly added `SolutionN` class isn't referenced in its test file.
- Note: `README.md` still mentions Travis CI and an older Gradle version; treat `.github/workflows/gradle.yml` and `build.gradle` as the source of truth.

## Repository Layout

| Path | Purpose |
| :--- | :--- |
| `src/main/java/com/fishercoder/solutions/<bucket>/_<num>.java` | Java solutions |
| `src/test/java/com/fishercoder/<bucket>/_<num>Test.java` | JUnit 5 tests (no `.solutions` segment in test package) |
| `src/main/java/com/fishercoder/solutions/_Contest.java` | Contest scratchpad (keep separate from permanent solutions) |
| `src/main/java/com/fishercoder/common/classes/` | Shared LeetCode models (`TreeNode`, `ListNode`, `Node`, `Interval`, `NestedInteger`, `Employee`, `Point`, `BinaryMatrix`, `BinaryMatrixImpl`, `Reader4`, `UndirectedGraphNode`) |
| `src/main/java/com/fishercoder/common/utils/` | Shared helpers (`CommonUtils`, `TreeUtils`, `LinkedListUtils`, `ArrayUtils`, `BTreePrinter`, `Notes`) |
| `database/_<num>.sql` | SQL solutions |
| `javascript/_<num>.js` | JavaScript solutions |
| `cpp/_<num>.cpp` | C++ solutions |
| `python3/<num>.py` | Python 3 solutions |
| `shell/_<num>.sh` | Shell solutions (some older files use PascalCase names) |
| `paginated_contents/` | Markdown index tables by category and problem number |
| `data_structures_n_algos_summary/` | DSA study guides organized by LeetCode 75 patterns (+ `supplementary_topics/`) |

### Problem Number Buckets (`<bucket>`)

| Range | Java package | `paginated_contents/algorithms/` folder |
| :--- | :--- | :--- |
| 1–999 | `firstthousand` | `1st_thousand/README.md` |
| 1000–1999 | `secondthousand` | `2nd_thousand/README.md` |
| 2000–2999 | `thirdthousand` | `3rd_thousand/README.md` |
| 3000–3999 | `fourththousand` | `4th_thousand/README.md` |
| 4000–4999 | `fifththousand` | `5th_thousand/README.md` |

## Java Solution & Test Conventions

- **Structure:** Outer class `_<num>` with nested `public static class Solution1`, `Solution2`, etc.
- **Adding approaches:** When adding a new approach to an existing problem, append the next `SolutionN` class rather than replacing existing solutions unless asked to refactor.
- **Tests:** Use JUnit 5 (`org.junit.jupiter.api.*`) with `@BeforeEach` initialization. Instantiate and test the new `SolutionN` class (keeping existing tests intact).
- **Reuse repo helpers instead of ad-hoc boilerplate:**
  - `CommonUtils`: `convertLeetCodeIrregularLengths2DArrayInputIntoJavaArray`, `convertLeetCodeIrregularLengths2DArrayInputIntoJavaList`, `convertLeetCodeRegularRectangleArrayInputIntoJavaArray`, `convertLeetCodeRegular2DCharArrayInputIntoJavaArray`, `convertLeetCode1DStringArrayInputIntoJavaArray`, `convertLeetCode2DStringArrayInputIntoJavaArray`, and print helpers.
  - `TreeUtils`: `constructBinaryTree`, `printBinaryTree`, `inOrderTraversal`.
  - `LinkedListUtils`: `contructLinkedList` (note existing spelling), `createSinglyLinkedList`, `printList`.
- **Available dependencies:** JUnit Jupiter `5.10.3`, AssertJ `3.11.1`, Lombok `1.18.48`, Gson `2.10.1`, Apache Commons Collections `4.0`.

## Checkstyle (`fishercoder_checkstyle.xml`)

Checkstyle `6.17` runs with `severity="error"` on both main and test sources. Key enforced rules:
- UTF-8 encoding, 4-space tab width, one top-level class matching the filename.
- `NeedBraces`, `LeftCurly`, `RightCurly` (`alone` on class/method/ctor/loop blocks).
- `WhitespaceAround`, `GenericWhitespace`, `MethodParamPad`, `EmptyLineSeparator`.
- `OneStatementPerLine`, `MultipleVariableDeclarations`, `ArrayTypeStyle`, `ModifierOrder`, `UpperEll`.
- `MissingSwitchDefault`, `FallThrough`, `NoFinalizer`.
- `OperatorWrap` on `NL` (operators at start of wrapped lines); `SeparatorWrap` with `DOT` on `nl` and `COMMA` on `EOL`.
- `VariableDeclarationUsageDistance` max `20`; `OverloadMethodsDeclarationOrder`.
- Do not suppress rules with `CHECKSTYLE_OFF` comments; fix the formatting instead.

## Index Tables & Study Guides

- **New solutions:** Add a row to the corresponding `paginated_contents/.../README.md` table, keeping rows ordered by descending problem number and matching existing columns (`# | Title | Solutions | Video | Difficulty | Tag`).
- **DSA guides:** When updating `data_structures_n_algos_summary/`, follow the structure in `data_structures_n_algos_summary/README.md` (Core Concept & Complexity, Pattern Recognition Checklist, Java Master Template preferring `ArrayDeque` over legacy `Stack`, and Curated Practice Problems linked to `src/main/java/com/fishercoder/solutions/`).

## Before Finishing Changes

- For Java edits, run the targeted test(s) and Checkstyle (or `./gradlew check`) covering your changes.
- Keep diffs minimal and scoped to the requested problem(s); do not modify unrelated solutions or historical index entries.
