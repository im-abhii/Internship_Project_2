# Number Guessing Game 🎯

A Java Swing GUI application built as part of the **AICTE OIBSIP Java Development Internship (Task 2)**.

---

## 📌 Project Description

The **Number Guessing Game** challenges the player to guess a randomly generated number within a limited number of attempts. The game features multiple difficulty levels, a live statistics panel, a complete round history, a hint system, and a polished soft-blue UI — all built using **pure Java Swing** with no external libraries.

---

## ✨ Features

| Feature | Details |
|---|---|
| **3 Difficulty Levels** | Easy (1–50, 10 attempts), Medium (1–100, 7), Hard (1–200, 5) |
| **Random Number Generation** | New secret number every round |
| **Guess Validation** | Rejects empty, decimal, out-of-range, and non-numeric input |
| **Real-time Feedback** | "Too High!", "Too Low!", "Correct!" after every guess |
| **Attempt Counter** | Shows used/remaining attempts with a color-coded progress bar |
| **Hint System** | Reveals a mathematical + range hint after 3 wrong guesses |
| **Win / Lose Dialogs** | Congratulations or Game Over dialogs with the secret number |
| **Play Again Flow** | Prompted after every round ends |
| **Reset Button** | Abandons current round and starts fresh |
| **Guess History Log** | Scrollable log of all guesses made in the current round |
| **Statistics Sidebar** | Live: Games Played, Won, Lost, Win %, Best Score, Avg Attempts |
| **History Dialog** | Full round-by-round history in a sortable table |
| **Exit Confirmation** | "Are you sure you want to quit?" on window close or Exit button |
| **Session Summary** | Auto-shown when declining to play again |
| **Keyboard Support** | Press Enter to submit a guess |
| **Sound Feedback** | System beep on win and lose |

---

## 📸 Screenshots

> Screenshots to be added after first run.

---

## 🛠 Technologies Used

- **Language**: Java 17+
- **GUI**: Java Swing (JFrame, JPanel, JTable, JProgressBar, JDialog, etc.)
- **Libraries**: Java Standard Library only — no external dependencies

---

## 🗂 Project Structure

```
Internship_Project_2/
├── src/
│   └── numbergame/
│       ├── Main.java           — Entry point; launches the Swing window on EDT
│       ├── Difficulty.java     — Enum: EASY / MEDIUM / HARD (range + max attempts)
│       ├── GuessResult.java    — Enum: CORRECT / TOO_HIGH / TOO_LOW / *_LOST
│       ├── GameLogic.java      — Core round state: random number, guess eval, hints
│       ├── RoundResult.java    — POJO storing one completed round's outcome
│       ├── GameStats.java      — Aggregate session statistics across all rounds
│       ├── Utils.java          — Color palette, fonts, button factories, validation
│       ├── HeaderPanel.java    — Blue title banner with round/difficulty subtitle
│       ├── GuessPanel.java     — Difficulty selector, range label, input + button
│       ├── FeedbackPanel.java  — Feedback label, hint, guess history log
│       ├── AttemptsPanel.java  — Attempt counters + rounded JProgressBar
│       ├── ScorePanel.java     — Live stats sidebar
│       ├── SummaryDialog.java  — Modal history table + session summary
│       └── GameUI.java         — Main JFrame controller; wires all components
├── out/                        — Compiled .class files (auto-generated)
├── .gitignore
└── README.md
```

---

## ▶️ How to Run

### Prerequisites
- Java 17 or higher installed
- `javac` and `java` available in your terminal PATH

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/im-abhii/Internship_Project_2.git
cd Internship_Project_2

# 2. Compile
javac -d out src/numbergame/*.java

# 3. Run
java -cp out numbergame.Main
```

The game window will open immediately.

---

## 🎮 How to Play

1. Select a **difficulty level** from the dropdown (Easy / Medium / Hard)
2. Click **"Guess →"** or press **Enter** after typing a number
3. Read the feedback: **Too High!** / **Too Low!** / **Correct!**
4. A **hint** appears automatically after 3 wrong guesses
5. Win before running out of attempts — or the secret number is revealed
6. After each round: choose **Play Again** or view your **History**

---

## 📊 Difficulty Reference

| Level | Range | Max Attempts |
|-------|-------|-------------|
| Easy | 1 – 50 | 10 |
| Medium | 1 – 100 | 7 |
| Hard | 1 – 200 | 5 |

---

## 🚀 Future Improvements

- [ ] Persistent high-score file (save/load between sessions)
- [ ] Custom difficulty (user-defined range and attempts)
- [ ] Timer — track how long each round takes
- [ ] Sound toggle button (enable/disable beep)
- [ ] Themes: Dark mode / Light mode toggle
- [ ] Multiplayer mode — two players take turns

---

## 👨‍💻 Author

**Abhi**  
AICTE OIBSIP Java Development Internship — Task 2

---

## 📄 License

This project is submitted as part of an internship program. Feel free to use it as a reference.
