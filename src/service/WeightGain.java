package service;

import model.User;
import service.calculator.KclaTotalCalculator;

public class WeightGain
{
    // Metodo costruttore vuoto
    public WeightGain()
    {
    }

    // ========== SEDENTARY MALE (1.2) ==========
    // Metodo che calcola i macro per vita sedentaria, per aumentare di peso
    public void calculateMacroWeightGainSedentary(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        // Calcolo proteine 2xkg di peso corporeo e conversione in kcal (4 kcal per grammo)
        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 25% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightGainSedentary(user) * 0.25) / 9);
        int kcalFats = fats * 9;

        // Calcolo carboidrati come il resto delle kcal dopo aver sottratto proteine e grassi, e conversione in grammi (4 kcal per grammo)
        int remainingKcal = kcalTotal.calculateKclaTotalWeightGainSedentary(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        // Stampa dei risultati
        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightGainSedentary(user) + " kcal al giorno.");
    }

    // ========== LIGHTLY ACTIVE MALE (1.375) ==========
    // Metodo che calcola i macro per vita lightly active, per aumentare di peso
    public void calculateMacroWeightGainLightlyActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 25% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightGainLightlyActive(user) * 0.25) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightGainLightlyActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightGainLightlyActive(user) + " kcal al giorno.");
    }

    // ========== MODERATELY ACTIVE MALE (1.55) ==========
    // Metodo che calcola i macro per vita moderately active, per aumentare di peso
    public void calculateMacroWeightGainModeratelyActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 25% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightGainModeratelyActive(user) * 0.25) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightGainModeratelyActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightGainModeratelyActive(user) + " kcal al giorno.");
    }

    // ========== VERY ACTIVE MALE (1.725) ==========
    // Metodo che calcola i macro per vita very active, per aumentare di peso
    public void calculateMacroWeightGainVeryActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 25% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightGainVeryActive(user) * 0.25) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightGainVeryActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightGainVeryActive(user) + " kcal al giorno.");
    }

    // ========== EXTRA ACTIVE MALE (1.9) ==========
    // Metodo che calcola i macro per vita extra active, per aumentare di peso
    public void calculateMacroWeightGainExtraActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 25% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightGainExtraActive(user) * 0.25) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightGainExtraActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightGainExtraActive(user) + " kcal al giorno.");
    }

    // ========== SEZIONE FEMMINILE ==========
    // SEDENTARY FEMALE (1.2)
    // Metodo che calcola i macro per vita sedentaria, per aumentare di peso
    public void calculateMacroWeightGainSedentaryFemale(User user)
    {
        calculateMacroWeightGainSedentary(user);
    }

    // LIGHTLY ACTIVE FEMALE (1.375)
    // Metodo che calcola i macro per vita lightly active, per aumentare di peso
    public void calculateMacroWeightGainLightlyActiveFemale(User user)
    {
        calculateMacroWeightGainLightlyActive(user);
    }

    // MODERATELY ACTIVE FEMALE (1.55)
    // Metodo che calcola i macro per vita moderately active, per aumentare di peso
    public void calculateMacroWeightGainModeratelyActiveFemale(User user)
    {
        calculateMacroWeightGainModeratelyActive(user);
    }

    // VERY ACTIVE FEMALE (1.725)
    // Metodo che calcola i macro per vita very active, per aumentare di peso
    public void calculateMacroWeightGainVeryActiveFemale(User user)
    {
        calculateMacroWeightGainVeryActive(user);
    }

    // EXTRA ACTIVE FEMALE (1.9)
    // Metodo che calcola i macro per vita extra active, per aumentare di peso
    public void calculateMacroWeightGainExtraActiveFemale(User user)
    {
        calculateMacroWeightGainExtraActive(user);
    }

}