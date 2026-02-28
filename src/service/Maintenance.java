package service;

import model.User;
import service.calculator.KclaTotalCalculator;

public class Maintenance
{
    // Metodo costruttore vuoto
    public Maintenance()
    {
    }

    // ========== SEDENTARY MALE (1.2) ==========
    // Metodo che calcola i macro per vita sedentaria, per mantenere il peso
    public void calculateMacroWeightMaintenanceSedentary(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        // Calcolo proteine 2xkg di peso corporeo e conversione in kcal (4 kcal per grammo)
        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 30% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightMaintenanceSedentary(user) * 0.30) / 9);
        int kcalFats = fats * 9;

        // Calcolo carboidrati come il resto delle kcal dopo aver sottratto proteine e grassi, e conversione in grammi (4 kcal per grammo)
        int remainingKcal = kcalTotal.calculateKclaTotalWeightMaintenanceSedentary(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        // Stampa dei risultati
        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightMaintenanceSedentary(user) + " kcal al giorno.");
    }

    // ========== LIGHTLY ACTIVE MALE (1.375) ==========
    // Metodo che calcola i macro per vita lightly active, per mantenere il peso
    public void calculateMacroWeightMaintenanceLightlyActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 30% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightMaintenanceLightlyActive(user) * 0.30) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightMaintenanceLightlyActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightMaintenanceLightlyActive(user) + " kcal al giorno.");
    }

    // ========== MODERATELY ACTIVE MALE (1.55) ==========
    // Metodo che calcola i macro per vita moderately active, per mantenere il peso
    public void calculateMacroWeightMaintenanceModeratelyActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 30% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightMaintenanceModeratelyActive(user) * 0.30) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightMaintenanceModeratelyActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightMaintenanceModeratelyActive(user) + " kcal al giorno.");
    }

    // ========== VERY ACTIVE MALE (1.725) ==========
    // Metodo che calcola i macro per vita very active, per mantenere il peso
    public void calculateMacroWeightMaintenanceVeryActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 30% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightMaintenanceVeryActive(user) * 0.30) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightMaintenanceVeryActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightMaintenanceVeryActive(user) + " kcal al giorno.");
    }

    // ========== EXTRA ACTIVE MALE (1.9) ==========
    // Metodo che calcola i macro per vita extra active, per mantenere il peso
    public void calculateMacroWeightMaintenanceExtraActive(User user)
    {
        KclaTotalCalculator kcalTotal = new KclaTotalCalculator();

        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 30% del TDEE e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTotal.calculateKclaTotalWeightMaintenanceExtraActive(user) * 0.30) / 9);
        int kcalFats = fats * 9;

        int remainingKcal = kcalTotal.calculateKclaTotalWeightMaintenanceExtraActive(user) - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTotal.calculateKclaTotalWeightMaintenanceExtraActive(user) + " kcal al giorno.");
    }

    // ========== SEZIONE FEMMINILE ==========
    // SEDENTARY FEMALE (1.2)
    // Metodo che calcola i macro per vita sedentaria, per mantenere il peso
    public void calculateMacroWeightMaintenanceSedentaryFemale(User user)
    {
        calculateMacroWeightMaintenanceSedentary(user);
    }

    // LIGHTLY ACTIVE FEMALE (1.375)
    // Metodo che calcola i macro per vita lightly active, per mantenere il peso
    public void calculateMacroWeightMaintenanceLightlyActiveFemale(User user)
    {
        calculateMacroWeightMaintenanceLightlyActive(user);
    }

    // MODERATELY ACTIVE FEMALE (1.55)
    // Metodo che calcola i macro per vita moderately active, per mantenere il peso
    public void calculateMacroWeightMaintenanceModeratelyActiveFemale(User user)
    {
        calculateMacroWeightMaintenanceModeratelyActive(user);
    }

    // VERY ACTIVE FEMALE (1.725)
    // Metodo che calcola i macro per vita very active, per mantenere il peso
    public void calculateMacroWeightMaintenanceVeryActiveFemale(User user)
    {
        calculateMacroWeightMaintenanceVeryActive(user);
    }

    // EXTRA ACTIVE FEMALE (1.9)
    // Metodo che calcola i macro per vita extra active, per mantenere il peso
    public void calculateMacroWeightMaintenanceExtraActiveFemale(User user)
    {
        calculateMacroWeightMaintenanceExtraActive(user);
    }

}