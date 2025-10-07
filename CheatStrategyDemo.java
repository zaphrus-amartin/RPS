/**
 * Demonstrates the Cheat strategy using the Strategy interface.
 * This version defines the Cheat class as an INNER class for testing.
 * In the final Rock Paper Scissors project, Cheat should be EXTERNAL.
 */
public class CheatStrategyDemo {
    public static void main(String[] args)
    {
        // Inner class to define the Cheat strategy just for testing.
        class Cheat implements Strategy
        {
            @Override
            public String getMove(String playerMove)
            {
                String computerMove = "";
                switch (playerMove)
                {
                    case "R":
                        computerMove = "P";
                        break;
                    case "P":
                        computerMove = "S";
                        break;
                    case "S":
                        computerMove = "R";
                        break;
                    default:
                        computerMove = "X";
                        break;
                }
                return computerMove;
            }
        }

        // Create an instance of the Cheat strategy
        Strategy cheat = new Cheat();

        // Test the getMove method
        System.out.println(cheat.getMove("R"));  // should print "P"
        System.out.println(cheat.getMove("P"));  // should print "S"
        System.out.println(cheat.getMove("S"));  // should print "R"
    }
}
