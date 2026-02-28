package service;

import model.User;
import service.calculator.KclaTotalCalculator;

public class WeightLoss
{
    // Metodo costruttore vuoto
    public WeightLoss()
    {
    }

    // ========== SEDENTARY MALE (1.2) ==========
    // Metodo che calcola i macro per vita sedentaria, per perdere peso
    public void calculateMacroWeightLossSedentary(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        // Calcolo proteine 2xkg di peso corporeo e conversione in kcal (4 kcal per grammo)
        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 20% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightLossSedentary(user) * 0.20) / 9);
        int kcalFats = fats * 9;

        // Calcolo carboidrati come il resto delle kcal dopo aver sottratto proteine e grassi, e conversione in grammi (4 kcal per grammo)
        int remainingKcal = kcalTotal.calculateKclaTotalWeightLossSedentary(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        // Stampa dei risultati
        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightLossSedentary(user) + " kcal al giorno.");
    }

    // ========== LIGHTLY ACTIVE MALE (1.375) ==========
    // Metodo che calcola i macro per vita lightly active, per perdere peso
    public void calculateMacroWeightLossLightlyActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 20% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightLossLightlyActive(user) * 0.20) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightLossLightlyActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightLossLightlyActive(user) + " kcal al giorno.");
    }

    // ========== MODERATELY ACTIVE MALE (1.55) ==========
    // Metodo che calcola i macro per vita moderately active, per perdere peso
    public void calculateMacroWeightLossModeratelyActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 20% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightLossModeratelyActive(user) * 0.20) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightLossModeratelyActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightLossModeratelyActive(user) + " kcal al giorno.");
    }

    // ========== VERY ACTIVE MALE (1.725) ==========
    // Metodo che calcola i macro per vita very active, per perdere peso
    public void calculateMacroWeightLossVeryActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 20% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightLossVeryActive(user) * 0.20) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightLossVeryActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightLossVeryActive(user) + " kcal al giorno.");
    }

    // ========== EXTRA ACTIVE MALE (1.9) ==========
    // Metodo che calcola i macro per vita extra active, per perdere peso
    public void calculateMacroWeightLossExtraActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 20% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightLossExtraActive(user) * 0.20) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightLossExtraActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightLossExtraActive(user) + " kcal al giorno.");
    }

    // ========== SEZIONE FEMMINILE ==========
    // SEDENTARY FEMALE (1.2)
    // Metodo che calcola i macro per vita sedentaria, per perdere peso
    public void calculateMacroWeightLossSedentaryFemale(User user)
    {
        calculateMacroWeightLossSedentary(user);
    }

    // LIGHTLY ACTIVE FEMALE (1.375)
    // Metodo che calcola i macro per vita lightly active, per perdere peso
    public void calculateMacroWeightLossLightlyActiveFemale(User user)
    {
        calculateMacroWeightLossLightlyActive(user);
    }

    // MODERATELY ACTIVE FEMALE (1.55)
    // Metodo che calcola i macro per vita moderately active, per perdere peso
    public void calculateMacroWeightLossModeratelyActiveFemale(User user)
    {
        calculateMacroWeightLossModeratelyActive(user);
    }

    // VERY ACTIVE FEMALE (1.725)
    // Metodo che calcola i macro per vita very active, per perdere peso
    public void calculateMacroWeightLossVeryActiveFemale(User user)
    {
        calculateMacroWeightLossVeryActive(user);
    }

    // EXTRA ACTIVE FEMALE (1.9)
    // Metodo che calcola i macro per vita extra active, per perdere peso
    public void calculateMacroWeightLossExtraActiveFemale(User user)
    {
        calculateMacroWeightLossExtraActive(user);
    }

}