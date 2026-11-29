/*
 * Saveable.java
 * Rev 1.0
 * 28/11/2026
 * @author Inès Khabkhabi - x25116169@student.ncirl.ie
 *
 * Interface for any class whose objects are saved to a text file:
 * each object must be able to turn itself into one line of text.
 * (Same interface as the group's shared one in the class diagram.)
 */
package ca.scamshield;

public interface Saveable {

    /** Returns this object as one line of text, ready to be written to a file. */
    String toFileString();
}
