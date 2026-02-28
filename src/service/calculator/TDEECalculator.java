package service.calculator;

import model.User;

public class TDEECalculator
{
    // Metodo costruttore vuoto
    public TDEECalculator()
    {

    }

    // Metodo che calcola il TDEE Sedentary in versione male e female
    // ========== SEDENTARY (1.2) ==========
    public int calculateSedentaryTDEE(User user)
    {
        BMRCalculator bmrCalculator = new BMRCalculator();
        int bmr = user.getGender().equalsIgnoreCase("M") ?
                  bmrCalculator.calculateBMRMale(user) :
                  bmrCalculator.calculateBMRFemale(user);
        return (int) (bmr * 1.2);
    }

    // Metodo che calcola il TDEE Lightly Active in versione male e female
    // ========== LIGHTLY ACTIVE (1.375) ==========
    public int calculateLightlyActiveTDEE(User user)
    {
        BMRCalculator bmrCalculator = new BMRCalculator();
        int bmr = user.getGender().equalsIgnoreCase("M") ?
                  bmrCalculator.calculateBMRMale(user) :
                  bmrCalculator.calculateBMRFemale(user);
        return (int) (bmr * 1.375);
    }

    // Metodo che calcola il TDEE Moderately Active in versione male e female
    // ========== MODERATELY ACTIVE (1.55) ==========
    public int calculateModeratelyActiveTDEE(User user)
    {
        BMRCalculator bmrCalculator = new BMRCalculator();
        int bmr = user.getGender().equalsIgnoreCase("M") ?
                  bmrCalculator.calculateBMRMale(user) :
                  bmrCalculator.calculateBMRFemale(user);
        return (int) (bmr * 1.55);
    }

    // Metodo che calcola il TDEE Very Active in versione male e female
    // ========== VERY ACTIVE (1.725) ==========
    public int calculateVeryActiveTDEE(User user)
    {
        BMRCalculator bmrCalculator = new BMRCalculator();
        int bmr = user.getGender().equalsIgnoreCase("M") ?
                  bmrCalculator.calculateBMRMale(user) :
                  bmrCalculator.calculateBMRFemale(user);
        return (int) (bmr * 1.725);
    }

    // Metodo che calcola il TDEE Extra Active in versione male e female
    // ========== EXTRA ACTIVE (1.9) ==========
    public int calculateExtraActiveTDEE(User user)
    {
        BMRCalculator bmrCalculator = new BMRCalculator();
        int bmr = user.getGender().equalsIgnoreCase("M") ?
                  bmrCalculator.calculateBMRMale(user) :
                  bmrCalculator.calculateBMRFemale(user);
        return (int) (bmr * 1.9);
    }

}
