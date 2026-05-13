public abstract class Agent {

    // Encapsulation
    protected String name;
    private int hp;

    // Constructor
    public Agent(String name, int hp)
    throws DeadAgentException {

        this.name = name;
        setHp(hp);
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    // Setter HP
    public void setHp(int hp)
    throws DeadAgentException {

        // Validasi HP
        if (hp <= 0) {

            // Throw custom exception
            throw new DeadAgentException(
                name + " telah kalah!"
            );
        }

        this.hp = hp;
    }

    // Method abstract
    public abstract void ultimateSkill();

}