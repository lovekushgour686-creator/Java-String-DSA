# Java-String-DSA
# Java Strings — DSA Solutions

A collection of **String** data structure and algorithm problems solved in **Java**, organized by problem-solving pattern.

## Topics & Patterns Covered
- **Basics & Traversal** (`src/basics/`)
- **Two Pointers** (`src/two_pointers/`)
- **Sliding Window** (`src/sliding_window/`)
- **Hashing & Frequency Counting** (`src/hashing_frequency/`)
- **Pattern & Prefix Matching** (`src/pattern_matching/`)
- **Dynamic Programming on Strings** (`src/dp_strings/`)

## Progress Tracker

| # | Problem | Pattern | Time Complexity | Space Complexity | Solution |
|---|---|---|---|---|---|
| 1 | Reverse a String | String Traversal / `StringBuilder` | O(n) | O(n) | [ReverseString.java](src/basics/ReverseString.java) |
| 2 | Palindrome Check (`Yes` / `No`) | Two Pointers | O(n) | O(1) | [PalindromeCheck.java](src/basics/PalindromeCheck.java) |
| 3 | Check if Two Strings are Anagrams | Sorting / Frequency Count | O(n log n) | O(n) | [String03.java](src/hashing_frequency/String03.java) |
| 4 | Count Vowels in a String | Character Scan / Case Check | O(n) | O(1) | [String04.java](src/basics/String04.java) |
| 5 | Count Occurrences of a Character | Linear Scan / Character Match | O(n) | O(1) | [String05.java](src/basics/String05.java) |
| 6 | Remove All Spaces from a String | Linear Scan / Space Filter | O(n) | O(1) | [String06.java](src/basics/String06.java) |
| 7 | Remove All Spaces from a String (Built-in) | `String.replace()` | O(n) | O(n) | [String07.java](src/basics/String07.java) |
| 8 | Lexicographically Smallest and Largest Substring of Length K | Fixed Sliding Window / `compareTo()` | O(n · k) | O(k) | [String08.java](src/sliding_window/String08.java) |
| 9 | Count Non-Space Characters in a String | Linear Scan / Space Subtraction | O(n) | O(1) | [String09.java](src/basics/String09.java) |[cite: 1, 2, 3, 4, 5, 6, 7, 8, 9]
| 10 | Find Duplicate Characters | Nested Loop Frequency Scan | O(n²) | O(n) | [String10.java](src/hashing_frequency/String10.java)[cite: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
| 11 | Count Words in a String | `trim()`, `isEmpty()`, `split("\\s+")` | O(n) | O(n) | [String11.java](src/basics/String11.java) |[cite: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11]
| 12 | Compare Vowel and Consonant Counts | Character Scan / Comparison | O(n) | O(1) | [String12.java](src/basics/String12.java)[cite: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12]
| 13 | Remove Vowels from a String | `StringBuilder` / Character Filter | O(n) | O(n) | [String13.java](src/basics/String13.java) |[cite: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13]
| 14 | Check if Two Strings are Anagrams (Line Input) | Sorting / `compareTo()` | O(n log n) | O(n) | [String14.java](src/hashing_frequency/String14.java) |[cite: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14]
| 15 | Vowel vs. Consonant Ratio (`YES` / `NO` / `SAME`) | Character Scan / Comparison | O(n) | O(1) | [String15.java](src/basics/String15.java)[cite: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15]
| 16 | Remove Characters of `s2` from `s1` | `LinkedHashMap` / Character Filter | O(n + m) | O(k) | [String16.java](src/hashing_frequency/String16.java)[cite: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16]
| 17 | Distinct Characters in Exactly K Groups | Run-Length Boundaries / `HashMap` | O(n) | O(k) | [String17.java](src/hashing_frequency/String17.java)[cite: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15]
| 18 | Reverse a String Using Two Pointers | Two Pointers / Char Array Swap | O(n) | O(n) | [String18.java](src/two_pointers/String18.java)[cite: 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16]
| 21 | Count Words Separated by Whitespace (`\s+`) | `trim()`, `isEmpty()`, `split("\\s+")` | O(n) | O(n) | [string21.java](src/basics/string21.java) |
## Key Java Notes for String DSA
- **Avoid `+` concatenation in loops:** `String` objects are immutable in Java; use `StringBuilder` for $O(n)$ building instead of repeated concatenation.
- **Watch input reading:** `Scanner.next()` reads a single token (stops at whitespace), whereas `Scanner.nextLine()` reads an entire line including spaces.
- **Check edge cases:** Always test `null`, empty strings (`""`), single characters, spaces, and case sensitivity.

## How to Run Locally

```bash
javac -d out src/basics/ReverseString.java
java -cp out basics.ReverseString
