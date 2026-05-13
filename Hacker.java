public class Hacker extends Agent
implements Hackable {

    // Constructor
    public Hacker(String name, int hp)
    throws DeadAgentException {

        super(name, hp);
    }

    // Override polymorphism
    @Override
    public void ultimateSkill() {

        System.out.println(
            name + " menyebarkan Virus EMP!"
        );
    }

    // Implement interface
    @Override
    public void bypassFirewall() {

        System.out.println(
            "Firewall jebol dalam 3 detik."
        );
    }

}