package menu;

import model.User;
import service.Maintenance;
import service.WeightGain;
import service.WeightLoss;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainMenu
{
    Scanner input = new Scanner(System.in);

    // Metodo costruttore vuoto
    public MainMenu()
    {
    }

    // Metodo principale che avvia il programma
    public void start()
    {
        User user = new User();

        // Inserimento dati utente
        user.inputUserData();

        System.out.println("Scegli il tuo obiettivo:");
        System.out.println("1. Perdere peso (deficit calorico)");
        System.out.println("2. Mantenere peso (calorie di mantenimento)");
        System.out.println("3. Aumentare peso (surplus calorico)");

        while (true)
        {
            try
            {
                int choice = input.nextInt();

                switch (choice)
                {
                    case 1:
                        new WeightLoss().calculateMacroWeightLoss(user);
                        return;
                    case 2:
                        new Maintenance().calculateMacroMaintenance(user);
                        return;
                    case 3:
                        new WeightGain().calculateMacroWeightGain(user);
                        return;
                    default:
                        System.out.println("Scelta non valida. Inserisci un numero da 1 a 3.");
                }
            }
            catch (InputMismatchException e)
            {
                System.out.println("Input non valido. Inserisci un numero da 1 a 3.");
                input.nextLine(); // Pulisce il buffer
            }
        }
    }
}