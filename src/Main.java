// Evelyn Woodruff
// B01080814
// Payload Pursuit - COM498 Coursework 2
// Assigned variant: B (4 rounds, initial target 42, overshoot x2, perfect hit -6,
// target shifts +5 / -5, simulation first guess 3-7, second player offset +1)

import java.util.Random;
import java.util.Scanner;

public class Main
{
    // Creates the registry, adds the demo data, and starts ConsoleApp
    public static void main(String[] args)
    {
        PlayerRegistry registry = new PlayerRegistry();
        DemoData.seed(registry);   // placeholder players; remove once Level 6 simulation exists

        ConsoleApp app = new ConsoleApp(new Scanner(System.in), System.out,
                RuleConfig.assigned(), registry, new Random());
        app.run();
    }
}