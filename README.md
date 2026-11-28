# Alphabet Coding-Decoding Toolkit (Java)

A fun, beginner-friendly console app for alphabet reasoning,
based on SSC / RRB NTPC / Banking previous-year question patterns.

## Highlights

- 🎯 **500 SSC PYQ-style questions** across 6 categories
- 🛑 **STOP anytime** inside the quiz
- 🤝 **Crash-proof input** — wrong data types get friendly suggestions instead of errors
- 🎮 **Fun output** — emojis, streaks, encouragement
- 📚 **13 tools** including SSC-specific codings

## Tools

1. Replace Your Name with your actual name EJOTY memory trick
2. Alphabet position chart
3. Forward position
4. Reverse positionReplace Your Name with your actual name
5. Opposite letter
6. Opposite-letter word coding (BAT → YZG)
7. Word position sum (CAT → 24)
8. Forward / backward shift (wrap-around)
9. Reverse a word
10. Letter → Number coding (SSC)
11. Alternate letter coding (SSC)
12. Alternate position sum (SSC)
13. Mirror coding (SSC)
14. 500-question practice quiz

## Project Structure

    Alphabet-Coding-Decoding/
    ├── src/
    │   ├── Main.java
    │   ├── AlphabetUtils.java
    │   ├── CodingDecoder.java
    │   ├── InputHelper.java
    │   ├── Quiz.java
    │   └── QuestionBank.java
    ├── screenshots/
    ├── README.md
    ├── .gitignore
    └── LICENSE

## How to Run

    cd src
    javac *.java
    java Main

## Quiz Rules

- Type `STOP` at any question to exit early
- Type-safe: numbers for position questions, letters for coding questions
- Wrong type gets a friendly hint instead of an error

## Sample

    Q1: Opposite letter of G?
    Your answer: T
    ✅ Correct!

    Q2: Sum of positions of CAT?
    Your answer: 24
    🎉 Yes!

    Q3: BAT shifted forward by 2?
    Your answer: STOP
    ⏹️ Quiz stopped by user. Final score: 2/2