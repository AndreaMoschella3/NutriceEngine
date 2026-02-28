package service.calculator;

import model.User;

public class BMRCalculator
{
    // Metodo crostruttore vuoto
    public BMRCalculator()
    {

    }

    // Metodo per calcolare il BMR per uomini
    public int calculateBMRMale(User user)
    {
        return (int) ((88.362 + (13.397 * user.getWeight()) + (4.799 * user.getHeight()) - (5.677 * user.getAge())));
    }

    // Metodo per calcolare il BMR per donne
    public int calculateBMRFemale(User user)
    {
        return (int) ((447.593 + (9.247 * user.getWeight()) + (3.098 * user.getHeight()) - (4.330 * user.getAge())));
    }

}
