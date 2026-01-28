package src;
/**
 * Represents a Dillo
 */
public class Dillo extends SizedAnimal implements IAnimal {
//    public int length;
    public boolean isExtinct;

    public Dillo(int howLong, boolean isE) {
        super(howLong);
        this.isExtinct = isE;
    }

    /**
     * @return true if this Dillo could shelter a human
     */
    public boolean canShelter() {
        return (this.length > 60) && (this.isExtinct);
    }

    public boolean isNormalSize() {
        // Old version:  return this.length >= 12 && this.length < 24
        return this.isLenWithin(12, 24); // New version:  uses isLenWithin from SizedAnimal
    }
}
