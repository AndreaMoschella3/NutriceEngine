package menu;

import model.User;
import service.calculator.TDEECalculator;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuLifeStyle
{
    Scanner input = new Scanner(System.in);

    // Metodo contruttore vuoto
    public MenuLifeStyle()
    {

    }

    public TDEECalculator menuLS(User user)
    {
        TDEECalculator tdeeCalculator = new TDEECalculator();

        System.out.println("Scegli il tuo stile di vita:");
        System.out.println("1. Sedentary (poco o nessun esercizio)");
        System.out.println("2. Lightly Active (esercizio leggero 1-3 giorni a settimana)");
        System.out.println("3. Moderately Active (esercizio moderato 3-5 giorni a settimana)");
        System.out.println("4. Very Active (esercizio intenso 6-7 giorni a settimana)");
        System.out.println("5. Extra Active (esercizio molto intenso o lavoro fisico)");

        while (true)
        {
            try
            {
                int choice = input.nextInt();

                switch (choice)
                {
                    case 1:
                        tdeeCalculator.calculateSedentaryTDEE(user);
                        return tdeeCalculator;
                    case 2:
                        tdeeCalculator.calculateLightlyActiveTDEE(user);
                        return tdeeCalculator;
                    case 3:
                        tdeeCalculator.calculateModeratelyActiveTDEE(user);
                        return tdeeCalculator;
                    case 4:
                        tdeeCalculator.calculateVeryActiveTDEE(user);
                        return tdeeCalculator;
                    case 5:
                        tdeeCalculator.calculateExtraActiveTDEE(user);
                        return tdeeCalculator;
                    default:
                        System.out.println("Scelta non valida. Inserisci un numero da 1 a 5.");
                }
            }
            catch (InputMismatchException e)
            {
                System.out.println("Input non valido. Inserisci un numero da 1 a 5.");
                input.nextLine(); // Pulisce il buffer
            }
        }
    }

}
