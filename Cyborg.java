public class Cyborg extends Agent {

    // Constructor
    public Cyborg(String name, int hp)
    throws DeadAgentException {

        super(name, hp);
    }

    // Override polymorphism
    @Override
    public void ultimateSkill() {

        System.out.println(
            name + " menembakkan Laser Plasma!"
        );
    }

}