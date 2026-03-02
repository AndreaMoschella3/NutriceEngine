package service;

import menu.MenuLifeStyle;
import model.User;
import service.calculator.TDEECalculator;

public class Maintenance
{
    // Metodo costruttore vuoto
    public Maintenance()
    {
    }

    // Metodo che calcola i macro per mantenere il peso
    // Proteine: 2g x kg di peso corporeo
    // Grassi: 30% delle kcal target
    // Carboidrati: kcal rimanenti dopo proteine e grassi
    public void calculateMacroMaintenance(User user)
    {
        MenuLifeStyle menuLifeStyle = new MenuLifeStyle();

        // Calcolo kcal target (mantenimento, nessun moltiplicatore) in base allo stile di vita scelto dall'utente
        int kcalTarget = menuLifeStyle.menuLS(user).getTDEE();

        // Calcolo proteine 2g x kg di peso corporeo e conversione in kcal (4 kcal per grammo)
        int proteins = (int) (2 * user.getWeight());
        int kcalProteins = proteins * 4;

        // Calcolo grassi 30% delle kcal target e conversione in grammi (9 kcal per grammo)
        int fats = (int) ((kcalTarget * 0.30) / 9);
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