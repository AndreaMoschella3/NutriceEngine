# 🥗 Macro Calculator

Applicazione console Java che calcola i macronutrienti giornalieri (proteine, grassi, carboidrati) in base ai dati fisici dell'utente e al suo obiettivo.

---

## 📋 Funzionalità

- Supporta tre obiettivi: **perdita di peso**, **mantenimento del peso**, **aumento di peso**
- Supporta cinque livelli di attività fisica: sedentario, leggermente attivo, moderatamente attivo, molto attivo, extra attivo
- Supporta profili **maschili e femminili**
- Calcola il **BMR** tramite la formula di Mifflin-St Jeor
- Calcola il **TDEE** applicando il moltiplicatore di attività al BMR
- Adatta le calorie totali in base all'obiettivo (+300 kcal per aumento, -400 kcal per perdita)
- Distribuisce i macro in base a percentuali specifiche per obiettivo

---

## 🧮 Formule utilizzate

**BMR — Mifflin-St Jeor**
```
Maschio:  BMR = 88.362 + (13.397 × peso kg) + (4.799 × altezza cm) - (5.677 × età)
Femmina:  BMR = 447.593 + (9.247 × peso kg) + (3.098 × altezza cm) - (4.330 × età)
```

**TDEE**
```
TDEE = BMR × moltiplicatore di attività
```

| Livello | Moltiplicatore |
|---|---|
| Sedentario | 1.2 |
| Leggermente attivo | 1.375 |
| Moderatamente attivo | 1.55 |
| Molto attivo | 1.725 |
| Extra attivo | 1.9 |

**Distribuzione dei macro**

| Obiettivo | Proteine | Grassi | Carboidrati |
|---|---|---|---|
| Perdita di peso | 2g/kg di peso corporeo | 20% delle kcal | kcal rimanenti |
| Mantenimento | 2g/kg di peso corporeo | 30% delle kcal | kcal rimanenti |
| Aumento di peso | 2g/kg di peso corporeo | 25% delle kcal | kcal rimanenti |

---

## 🗂️ Struttura del progetto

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

## ▶️ Come eseguire

**Requisiti:** Java 21 o superiore (usa la feature unnamed main method in preview)

```bash
# Clona il repository
git clone https://github.com/AndreaMoschella3/NutriceEngine.git
cd NutriceEngine

# Compila
javac --enable-preview --release 21 -d out src/**/*.java

# Esegui
java --enable-preview -cp out Main
```

---

## 💬 Esempio di output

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
Inserisci altezza (cm): 167
Inserisci età: 18
Inserisci sesso (M/F): M

Per raggiungere i tuoi obiettivi, dovresti consumare circa:
128 grammi di proteine al giorno.
79 grammi di grassi al giorno.
406 grammi di carboidrati al giorno.
Per un totale di 2849 kcal al giorno.
```

---

## 🛠️ Tecnologie

- Java 21
- Nessuna dipendenza esterna
