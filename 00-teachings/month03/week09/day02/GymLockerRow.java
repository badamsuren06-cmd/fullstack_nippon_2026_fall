
/**
 * Write a description of class GymLockerROw here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GymLockerRow {
    private String[] owners;

    public GymLockerRow(int lockerCount) {
        this.owners = new String[lockerCount];
    }

    public boolean assignLocker(int index, String memberName) {
        if (index >= 0 && index < owners.length && owners[index] == null && memberName != null) {
            owners[index] = memberName;
            return true;
        }
        return false;
    }

    public int countOccupied() {
        int count = 0;
        for (int i = 0; i < owners.length; i++) {
            if (owners[i] != null) {
                count++;
            }
        }
        return count;
    }
}