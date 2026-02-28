package menu;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuChooseObjective {
    Scanner input = new Scanner(System.in);

    // Metodo che gestisce la scelta dell'obbiettivo
    public void menuCO()
    {
        while (true)
        {
            try
            {
                System.out.println("=== SCEGLI L'OBIETTIVO ===");
                System.out.println("1. Aumentare di peso");
                System.out.println("2. Perdere peso");
                System.out.println("3. Mantenere il peso");

                int risposta = input.nextInt();

                switch (risposta)
                {
                    case 1:
                        MenuWeightGain menuWeightGain = new MenuWeightGain();
                        menuWeightGain.menuWG();
                        return;

                    case 2:
                        MenuWeightLoss menuWeightLoss = new MenuWeightLoss();
                        menuWeightLoss.menuWL();
                        return;

                    case 3:
                        MenuWeightMaintenance menuWeightMaintenance = new MenuWeightMaintenance();
                        menuWeightMaintenance.menuWM();
                        return;

                    default:
                        System.out.println("Scelta non valida. Riprova.");
                        break;
                }
            }
            catch (InputMismatchException e)
            {
                System.out.println("Errore: inserisci un numero valido.");
                input.nextLine(); // Svuota il buffer dello scanner
            }
        }
    }

}
