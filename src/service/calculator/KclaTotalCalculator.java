package service.calculator;

import model.User;

public class KclaTotalCalculator
{
    // Metodo costruttore vuoto
    public KclaTotalCalculator()
    {
    }

    // ========== SEDENTARY MALE (1.2) ==========
    // Metodo che calcola il totale delle calorie per vita sedentary, per aumentare di peso (+300kcla al TDEE)
    public int calculateKclaTotalWeightGainSedentary(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return (int) (tdee.calculateSedentaryTDEE(user) + 300);
    }

    // Metodo che calcola il totale delle calorie per vita sedentary, per perdere peso (-400kcla al TDEE)
    public int calculateKclaTotalWeightLossSedentary(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return (int) (tdee.calculateSedentaryTDEE(user) - 400);
    }

    // Metodo che calcola il totale delle calorie per vita sedentary, per mantenere il peso (uguale al TDEE)
    public int calculateKclaTotalWeightMaintenanceSedentary(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return tdee.calculateSedentaryTDEE(user);
    }

    // ========== LIGHTLY ACTIVE MALE (1.375) ==========
    // Metodo che calcola il totale delle calorie per vita lightly active, per aumentare di peso (+300kcla al TDEE)
    public int calculateKclaTotalWeightGainLightlyActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return (int) (tdee.calculateLightlyActiveTDEE(user) + 300);
    }

    // Metodo che calcola il totale delle calorie per vita lightly active, per perdere peso (-400kcla al TDEE)
    public int calculateKclaTotalWeightLossLightlyActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return (int) (tdee.calculateLightlyActiveTDEE(user) - 400);
    }

    // Metodo che calcola il totale delle calorie per vita lightly active, per mantenere il peso (uguale al TDEE)
    public int calculateKclaTotalWeightMaintenanceLightlyActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return tdee.calculateLightlyActiveTDEE(user);
    }

    // ========== MODERATELY ACTIVE MALE (1.55) ==========
    // Metodo che calcola il totale delle calorie per vita moderately active, per aumentare di peso (+300kcla al TDEE)
    public int calculateKclaTotalWeightGainModeratelyActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return (int) (tdee.calculateModeratelyActiveTDEE(user) + 300);
    }

    // Metodo che calcola il totale delle calorie per vita moderately active, per perdere peso (-400kcla al TDEE)
    public int calculateKclaTotalWeightLossModeratelyActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return (int) (tdee.calculateModeratelyActiveTDEE(user) - 400);
    }

    // Metodo che calcola il totale delle calorie per vita moderately active, per mantenere il peso (uguale al TDEE)
    public int calculateKclaTotalWeightMaintenanceModeratelyActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return tdee.calculateModeratelyActiveTDEE(user);
    }

    // ========== VERY ACTIVE MALE (1.725) ==========
    // Metodo che calcola il totale delle calorie per vita very active, per aumentare di peso (+300kcla al TDEE)
    public int calculateKclaTotalWeightGainVeryActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return (int) (tdee.calculateVeryActiveTDEE(user) + 300);
    }

    // Metodo che calcola il totale delle calorie per vita very active, per perdere peso (-400kcla al TDEE)
    public int calculateKclaTotalWeightLossVeryActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return (int) (tdee.calculateVeryActiveTDEE(user) - 400);
    }

    // Metodo che calcola il totale delle calorie per vita very active, per mantenere il peso (uguale al TDEE)
    public int calculateKclaTotalWeightMaintenanceVeryActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return tdee.calculateVeryActiveTDEE(user);
    }

    // ========== EXTRA ACTIVE MALE (1.9) ==========
    // Metodo che calcola il totale delle calorie per vita extra active, per aumentare di peso (+300kcla al TDEE)
    public int calculateKclaTotalWeightGainExtraActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return (int) (tdee.calculateExtraActiveTDEE(user) + 300);
    }

    // Metodo che calcola il totale delle calorie per vita extra active, per perdere peso (-400kcla al TDEE)
    public int calculateKclaTotalWeightLossExtraActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return (int) (tdee.calculateExtraActiveTDEE(user) - 400);
    }

    // Metodo che calcola il totale delle calorie per vita extra active, per mantenere il peso (uguale al TDEE)
    public int calculateKclaTotalWeightMaintenanceExtraActive(User user)
    {
        TDEECalculator tdee = new TDEECalculator();
        return tdee.calculateExtraActiveTDEE(user);
    }

}