package model;

import enums.FurColor;
import enums.Habitat;

public class Cat extends Animal {

    private int livesRemaining;
    private int livesUsed;
    private FurColor furColor;
    private boolean isOutdoor;
    private String preferredPrey;
    private double clawLength;
    private int sleepHoursPerDay;
    private boolean isChipped;

    public Cat(String name, int age, double weight, FurColor furColor,
               boolean isOutdoor, String preferredPrey,
               double clawLength, int sleepHoursPerDay, boolean isChipped) {
        super(name, 45, age, weight,
              isOutdoor ? Habitat.URBAN : Habitat.DOMESTIC,
              isOutdoor);
        this.livesRemaining = 9;
        this.livesUsed = 0;
        this.furColor = furColor;
        this.isOutdoor = isOutdoor;
        this.preferredPrey = preferredPrey;
        this.clawLength = clawLength;
        this.sleepHoursPerDay = sleepHoursPerDay;
        this.isChipped = isChipped;
    }

    public int getLivesRemaining()   { return livesRemaining; }
    public int getLivesUsed()        { return livesUsed; }
    public FurColor getFurColor()    { return furColor; }
    public boolean isOutdoor()       { return isOutdoor; }
    public String getPreferredPrey() { return preferredPrey; }
    public double getClawLength()    { return clawLength; }
    public int getSleepHoursPerDay() { return sleepHoursPerDay; }
    public boolean isChipped()       { return isChipped; }

    @Override
    public void makeSound() {
        System.out.println(getName() + " lets out a sharp meow and stares judgmentally.");
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " collapses dramatically and sleeps for "
                + sleepHoursPerDay + " hours straight.");
    }

    public void move(int distance, int speed) {
        System.out.println(getName() + " dashes " + distance
                + " meters at " + speed + " km/h in a sudden burst.");
    }

    public void move(int distance, String target) {
        System.out.println(getName() + " creeps " + distance
                + " meters toward " + target + " without making a sound.");
    }

    public void vocalize() {
        System.out.println(getName() + " vibrates its whole chest and purrs contentedly.");
    }

    public void useLife() {
        if (livesUsed < 9) {
            livesUsed++;
            livesRemaining = 9 - livesUsed;
            System.out.println(getName() + " used life #" + livesUsed
                    + ". Lives remaining: " + livesRemaining);
        } else {
            System.out.println(getName() + " has no lives left.");
        }
    }

    public void sharpenClaws() {
        clawLength += 0.1;
        System.out.printf("%s sharpens its claws. Length now: %.1f cm%n", getName(), clawLength);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Lives remaining:  " + livesRemaining + " / 9");
        System.out.println("Lives used:       " + livesUsed);
        System.out.println("Fur color:        " + furColor.getDisplayName());
        System.out.println("Outdoor cat:      " + (isOutdoor ? "Yes" : "No"));
        System.out.println("Preferred prey:   " + preferredPrey);
        System.out.println("Claw length:      " + clawLength + " cm");
        System.out.println("Sleep hours/day:  " + sleepHoursPerDay + "h");
        System.out.println("Microchipped:     " + (isChipped ? "Yes" : "No"));
    }
}