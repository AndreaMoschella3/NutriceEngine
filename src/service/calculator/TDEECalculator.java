package service.calculator;

import model.User;

public class TDEECalculator
{
    private int tdee; // Campo che salva il risultato
    private BMRCalculator bmrCalculator = new BMRCalculator(); // Composizione per utilizzare i metodi di calcolo del BMR

    // Metodo costruttore vuoto
    public TDEECalculator()
    {

    }

    // Getter per recuperare il TDEE calcolato
    public int getTDEE()
    {
        return this.tdee;
    }

    // Metodo privato che calcola il BMR in base al genere dell'utente
    // Evita la ripetizione del ternario in ogni metodo
    private int getBMR(User user)
    {
        return user.getGender().equalsIgnoreCase("M") ?
                bmrCalculator.calculateBMRMale(user) :
                bmrCalculator.calculateBMRFemale(user);
    }

    // Metodo che calcola il TDEE Sedentary in versione male e female
    // ========== SEDENTARY (1.2) ==========
    public int calculateSedentaryTDEE(User user)
    {
        this.tdee = (int) (getBMR(user) * 1.2);
        return this.tdee;
    }

    // Metodo che calcola il TDEE Lightly Active in versione male e female
    // ========== LIGHTLY ACTIVE (1.375) ==========
    public int calculateLightlyActiveTDEE(User user)
    {
        this.tdee = (int) (getBMR(user) * 1.375);
        return this.tdee;
    }

    // Metodo che calcola il TDEE Moderately Active in versione male e female
    // ========== MODERATELY ACTIVE (1.55) ==========
    public int calculateModeratelyActiveTDEE(User user)
    {
        this.tdee = (int) (getBMR(user) * 1.55);
        return this.tdee;
    }

    // Metodo che calcola il TDEE Very Active in versione male e female
    // ========== VERY ACTIVE (1.725) ==========
    public int calculateVeryActiveTDEE(User user)
    {
        this.tdee = (int) (getBMR(user) * 1.725);
        return this.tdee;
    }

    // Metodo che calcola il TDEE Extra Active in versione male e female
    // ========== EXTRA ACTIVE (1.9) ==========
    public int calculateExtraActiveTDEE(User user)
    {
        this.tdee = (int) (getBMR(user) * 1.9);
        return this.tdee;
    }

}