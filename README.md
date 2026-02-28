# 🥗 Macro Calculator

A Java console application that calculates daily macronutrient targets (proteins, fats, carbohydrates) based on the user's physical data and personal goal.

---

## 📋 Features

- Supports three goals: **weight loss**, **weight maintenance**, **weight gain**
- Supports five activity levels: sedentary, lightly active, moderately active, very active, extra active
- Supports both **male and female** profiles
- Calculates **BMR** using the Mifflin-St Jeor formula
- Calculates **TDEE** by applying the activity multiplier to the BMR
- Adjusts total calories based on goal (+300 kcal for gain, -400 kcal for loss)
- Distributes macros based on goal-specific percentages

---

## 🧮 Formulas used

**BMR — Mifflin-St Jeor**
```
Male:   BMR = 88.362 + (13.397 × weight kg) + (4.799 × height cm) - (5.677 × age)
Female: BMR = 447.593 + (9.247 × weight kg) + (3.098 × height cm) - (4.330 × age)
```

**TDEE**
```
TDEE = BMR × activity multiplier
```
| Level | Multiplier |
|---|---|
| Sedentary | 1.2 |
| Lightly active | 1.375 |
| Moderately active | 1.55 |
| Very active | 1.725 |
| Extra active | 1.9 |

**Macro split**
| Goal | Proteins | Fats | Carbohydrates |
|---|---|---|---|
| Weight loss | 2g/kg body weight | 20% of kcal | remaining kcal |
| Maintenance | 2g/kg body weight | 30% of kcal | remaining kcal |
| Weight gain | 2g/kg body weight | 25% of kcal | remaining kcal |

---

## 🗂️ Project structure

```
src/
├── Main.java
├── menu/
│   ├── MenuChooseObjective.java
│   ├── MenuWeightGain.java
│   ├── MenuWeightLoss.java
│   └── MenuWeightMaintenance.java
├── model/
│   └── User.java
└── service/
    ├── Maintenance.java
    ├── WeightGain.java
    ├── WeightLoss.java
    └── calculator/
        ├── BMRCalculator.java
        ├── TDEECalculator.java
        └── KclaTotalCalculator.java
```

---

## ▶️ How to run

**Requirements:** Java 21 or higher (uses unnamed main method preview feature)

```bash
# Clone the repository
git clone https://github.com/AndreaMoschella3/NutriceEngine.git
cd macro-calculator

# Compile
javac --enable-preview --release 21 -d out src/**/*.java

# Run
java --enable-preview -cp out Main
```

---

## 💬 Example output

```
=== SCEGLI L'OBIETTIVO ===
1. Aumentare di peso
2. Perdere peso
3. Mantenere il peso
> 1

=== LIVELLO DI ATTIVITÀ FISICA ===
1. Vita sedentaria
...
> 3

Inserisci peso (kg): 64
Inserisci altezza (cm): 1.67
Inserisci età: 18
Inserisci sesso (M/F): M

Per raggiungere i tuoi obiettivi, dovresti consumare circa:
128 grammi di proteine al giorno.
79 grammi di grassi al giorno.
406 grammi di carboidrati al giorno.
Per un totale di 2849 kcal al giorno.
```

---

## 🛠️ Built with

- Java 21
- No external dependencies
