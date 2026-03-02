package service;

import menu.MenuLifeStyle;
import model.User;
import service.calculator.TDEECalculator;

public class WeightLoss
{
    // Metodo costruttore vuoto
    public WeightLoss()
    {
    }

    // Metodo che calcola i macro per perdere peso
    // Proteine: 2g x kg di peso corporeo
    // Grassi: 20% delle kcal target
    // Carboidrati: kcal rimanenti dopo proteine e grassi
    public void calculateMacroWeightLoss(User user)
    {
        MenuLifeStyle menuLifeStyle = new MenuLifeStyle();

        // Calcolo kcal target con deficit del 15% in base allo stile di vita scelto dall'utente
        int kcalTarget = (int) (menuLifeStyle.menuLS(user).getTDEE() * 0.85);

        // Calcolo proteine 2g x kg di peso corporeo e conversione in kcal (4 kcal per grammo)
        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 20% delle kcal target e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTarget * 0.20) / 9);
        int kcalFats = fats * 9;

        // Calcolo carboidrati come il resto delle kcal dopo aver sottratto proteine e grassi, e conversione in grammi (4 kcal per grammo)
        int remainingKcal = kcalTarget - (kcalProteins + kcalFats);
        int carbohydrates = remainingKcal / 4;

        // Stampa dei risultati
        System.out.println("Per raggiungere i tuoi obiettivi, dovresti consumare circa:");
        System.out.println(proteins + " grammi di proteine al giorno.");
        System.out.println(fats + " grammi di grassi al giorno.");
        System.out.println(carbohydrates + " grammi di carboidrati al giorno.");
        System.out.println("Per un totale di " + kcalTarget + " kcal al giorno.");
    }
}