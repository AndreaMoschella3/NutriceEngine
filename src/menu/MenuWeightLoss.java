package menu;

import model.User;
import service.WeightLoss;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuWeightLoss
{
    Scanner input = new Scanner(System.in);

    User user = new User(); // Instazio l'User per raccogliere i dati dell'utente

    // Metodo che gestisce la scelta del livello di attività fisica per la perdita di peso
    public void menuWL()
    {
        while (true)
        {
            try
            {
                System.out.println("=== LIVELLO DI ATTIVITÀ FISICA ===");
                System.out.println("1. Vita sedentaria: attività fisica quasi assente; lavoro principalmente da seduti e nessun esercizio regolare.");
                System.out.println("2. Leggermente attiva: attività fisica leggera 1–3 giorni a settimana (es. camminate brevi, esercizio leggero).");
                System.out.println("3. Moderatamente attiva: attività fisica moderata 3–5 giorni a settimana (es. palestra, corsa leggera, sport amatoriale).");
                System.out.println("4. Veramente attiva (molto attiva): allenamento intenso 6–7 giorni a settimana o lavoro fisico impegnativo.");
                System.out.println("5. Extra attiva: allenamenti molto intensi quotidiani e/o lavoro fisico pesante combinato con sport ad alta intensità.");

                int risposta = input.nextInt();

                switch (risposta)
                {
                    case 1:
                        user.inputUserData(); // Inserimento dei dati dell'utente
                        WeightLoss weightLossSedentary = new WeightLoss(); // Istanzio il WeightLoss per calcolare i macronutrienti in base al livello di attività fisica scelto
                        weightLossSedentary.calculateMacroWeightLossSedentary(user); // Calcolo dei macronutrienti per vita sedentary
                        return;

                    case 2:
                        user.inputUserData();
                        WeightLoss weightLossLightlyActive = new WeightLoss();
                        weightLossLightlyActive.calculateMacroWeightLossLightlyActive(user);
                        return;

                    case 3:
                        user.inputUserData();
                        WeightLoss weightLossModeratelyActive = new WeightLoss();
                        weightLossModeratelyActive.calculateMacroWeightLossModeratelyActive(user);
                        return;

                    case 4:
                        user.inputUserData();
                        WeightLoss weightLossVeryActive = new WeightLoss();
                        weightLossVeryActive.calculateMacroWeightLossVeryActive(user);
                        return;

                    case 5:
                        user.inputUserData();
                        WeightLoss weightLossExtraActive = new WeightLoss();
                        weightLossExtraActive.calculateMacroWeightLossExtraActive(user);
                        return;

                    default:
                        System.out.println("Scelta non valida. Riprova.");
                        break;
                }
            }
            catch (InputMismatchException e)
            {
                System.out.println("Input non valido. Riprova.");
                input.nextLine(); // Svuota il buffer dello scanner
            }
        }
    }

}