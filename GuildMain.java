public class GuildMain {

    public static void main(String[] args) {

        try {

            // Upcasting polymorphism
            Agent[] agents = {

                new Hacker("Zero", 100),
                new Cyborg("Titan", 150)

            };

            System.out.println(
                "=== ULTIMATE SKILL ==="
            );

            // Polymorphism loop
            for (Agent a : agents) {

                a.ultimateSkill();

                // Cek apakah object Hackable
                if (a instanceof Hackable) {

                    System.out.println(
                        "Agent adalah Hacker!"
                    );

                    // Downcasting
                    Hackable h = (Hackable) a;

                    h.bypassFirewall();
                }

                System.out.println();
            }

            System.out.println(
                "=== TEST HP ==="
            );

            // Mengurangi HP hingga minus
            agents[0].setHp(-50);

        } catch (DeadAgentException e) {

            System.out.println(
                "ERROR: " + e.getMessage()
            );
        }

    }

}