# NeetCode Submissions — @surya9112005

> **Specialty:** Auto-synchronized coding-interview problem solutions from
> [NeetCode.io](https://neetcode.io), organized by problem and submission attempt.

## What this repository is

A living archive of solutions pushed automatically by **NeetCode.io's GitHub Sync**
feature. Every accepted (or synced) submission creates a versioned file under its
problem folder, so you can see how your approach evolved from `submission-0` to the
final accepted version.

## Specialties & highlights

- **68 Data Structures & Algorithms problems** — arrays/hashing, two-pointers,
  sliding window, stacks, binary search, heaps, intervals, trees, graphs,
  dynamic programming, backtracking, greedy, bit manipulation
- **3 Python For Beginners problems** — hello world, variables, introduction
- **71 problem folders** — 68 DSA + 3 Python For Beginners
- **75 Java solutions + 5 Python solutions** (80 source files)
- **Versioned attempts:** `<problem>/submission-0.java`, `submission-1.java`, …
  preserve iteration history for each problem
- **Automated sync:** managed via https://neetcode.io/profile/github — pushing
  here is done by NeetCode; manual edits can be overwritten on the next sync

## Repository structure

```
Data Structures & Algorithms/
  <problem-slug>/
    submission-0.java       # first attempt
    submission-1.java       # later attempt / accepted solution
Python For Beginners/
  python-hello-world/submission-0.py
  python-variable-declaration/submission-0.py
  python-what-is-python/submission-0.py
README.md
LICENSE
```

## How GitHub Sync works

1. Connect your GitHub account on https://neetcode.io/profile/github
2. Enable auto-commit for accepted/all submissions, or trigger a bulk sync
3. Each submission is committed to `main` automatically

## Working with the solutions locally

```bash
# List all Java solutions
find "Data Structures & Algorithms" -name '*.java' | sort

# Compile a single submission (Java file name may differ from class name)
javac "Data Structures & Algorithms/two-integer-sum/submission-0.java"
```

Java submissions are typically written for the NeetCode environment (inner
`Solution` classes), so they are best run on NeetCode itself or adapted slightly
for standalone `javac`.

## License

MIT — see [LICENSE](LICENSE). Solutions are personal interview-prep work;
problem statements belong to NeetCode.io.
