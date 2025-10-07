import java.util.Scanner;

public class SafeInput
{
    /**
     * Gets a Yes or No confirmation from the user.
     * @param pipe Scanner instance
     * @param prompt message shown to the user
     * @return true if user enters Y, false if N
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response;
        while(true)
        {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().trim().toUpperCase();
            if(response.equals("Y")) return true;
            if(response.equals("N")) return false;
            System.out.println("Invalid input, please enter Y or N.");
        }
    }
}
