package src;
/**
 * Represents a Dillo
 */
public class Dillo implements IAnimal {
    public int length;
    public boolean isExtinct;

    public Dillo(int howLong, boolean isE) {
        this.length = howLong;
        this.isExtinct = isE;
    }

    /**
     * @return true if this Dillo could shelter a human
     */
    public boolean canShelter() {
        return (this.length > 60) && (this.isExtinct);
    }

    public boolean isNormalSize() {
        return this.length >= 12 && this.length < 24;
    }
}
