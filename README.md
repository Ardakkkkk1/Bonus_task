# KMP String Search Algorithm

Implementation of Knuth-Morris-Pratt algorithm for string pattern matching.

## Files

- `KMP.java` - main implementation
- `report.md` - analysis and test results

## How to Run

```bash
javac .\src\KMP.java
java -cp .\src KMP
```

## Output

```
TEST 1 - Short String
Searching for: "ma"
In text: "mama_myla_ramu"
Found at position: 0
Found at position: 2
Total matches: 2

TEST 2 - Medium String
Searching for: "abra"
In text: "abracadabrabrabracadabra"
Found at position: 0
Found at position: 7
Found at position: 10
Found at position: 13
Found at position: 20
Total matches: 5

TEST 3 - Longer String
Searching for: "pattern"
In text: "inthisprojectweimplementastringsearchalgorithmtofindpatternsinslightlylongertextswherepatternsmayrepeatmultipletimes"
Found at position: 52
Found at position: 86
Total matches: 2

TEST 4 - No Match
Searching for: "xyz"
In text: "hello world"
Pattern not found
```

## Algorithm

KMP algorithm searches for pattern in text in O(n+m) time by:
1. Building a prefix table from the pattern
2. Using the table to skip unnecessary comparisons during search

## Tests

Three different string lengths tested:
- Short: 14 characters
- Medium: 24 characters  
- Long: 116 characters