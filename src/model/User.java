package model;

import java.util.Scanner;

public class User
{
    Scanner input = new Scanner(System.in);

    // Dichiarazione attributi dell'utente
    private String gender;
    private double height;
    private double weight;
    private int age;

    // Metodo costruttore vuoto
    public User() {
    }

    // Metodo costruttore con parametri
    public User(String gender, double height, double weight, int age)
    {
        this.gender = gender;
        this.height = height;
        this.weight = weight;
        this.age = age;
    }

    // Metodo per leggere e validare il genere dell'utente
    private void readGenre()
    {
        while(true)
        {
            System.out.print("Inserisci il tuo genere (M/F): ");
            String genre = input.nextLine();

            if(genre.equalsIgnoreCase("M") || genre.equalsIgnoreCase("F"))
            {
                this.gender = genre;
                break;
            }
            else
            {
                System.out.print("Input non valido. Inserisci 'M' per maschio o 'F' per femmina: ");
            }
        }
    }

    // Metodo per leggere e validare l'eta dell'utente
    private void readAge()
    {
        while (true)
        {
            System.out.println("Inserisci la tua età: ");

            try
            {
                int ages = Integer.parseInt(input.nextLine());

                if (ages >= 18 && ages <= 100)
                {
                    this.age = ages;
                    break;
                }
                else
                {
                    System.out.println("Input non valido. Inserisci un'età compresa tra 18 e 100 anni.");
                }
            }
            catch (NumberFormatException e)
            {
                System.out.println("Input non valido. Inserisci un numero intero.");
            }
        }
    }

    private void readHeight()
    {
        while(true)
        {
            System.out.println("Inserisci la tua altezza in metri (es. 1.67 o 1,67): ");
            String altezzaStr = input.nextLine().replace(",", ".");

            try
            {
                double altezza = Double.parseDouble(altezzaStr); // prima converti

                if (altezza >= 0.50 && altezza <= 2.50) // poi confronta
                {
                    this.height = altezza * 100;
                    break;
                }
                else
                {
                    System.out.println("Input non valido. Inserisci un'altezza compresa tra 0.50 e 2.50 metri.");
                }
            }
            catch (NumberFormatException e)
            {
                System.out.println("Input non valido. Inserisci un numero.");
            }
        }
    }

    private void readWeight()
    {
        while(true)
        {
            System.out.println("Inserisci il tuo peso in kg: ");
            String pesoStr = input.nextLine().replace(",", ".");

            try
            {
                double peso = Double.parseDouble(pesoStr);

                if (peso >= 20 && peso <= 300)
                {
                    this.weight = peso;
                    break;
                }
                else
                {
                    System.out.println("Input non valido. Inserisci un peso compreso tra 20 e 300 kg.");
                }
            }
            catch (NumberFormatException e)
            {
                System.out.println("Input non valido. Inserisci un numero.");
            }
        }
    }

    // Metodo per inserire i dati dell'utente
    public void inputUserData()
    {
        readGenre();

        readHeight();

        readWeight();

        readAge();
    }

    // Metodi getter e setter per gli attributi dell'utente
    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Metodo toString per stampare i dati dell'utente
    @Override
    public String toString()
    {
        return "User{" +
                "gender='" + gender + '\'' +
                ", height=" + height +
                ", weight=" + weight +
                ", age=" + age +
                '}';
    }

}
