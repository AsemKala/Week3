public class Doctor {
    private int id;
    private String name;
    private String specialization;
    private int experience;

    public Doctor(int id, String name, String specialization, int experience) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        setExperience(experience);
    }

    public void setExperience(int experience) {
        if (experience >= 0) {
            this.experience = experience;
        } else {
            this.experience = 0;
        }
    }

    public boolean isSenior() {
        return experience >= 10;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + specialization +
                " | Experience: " + experience;
    }
}
