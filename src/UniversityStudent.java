import java.util.*;

/**
 * This is the UniversityStudent class
 */
public class UniversityStudent extends Student {
    /**
     * This method implements a formula to calculate the connection strength between two students based on the following criteria:
     *
     * Roommate: Add 5 if they are roommates.
     * Shared Internships: Add 4 for each shared internship.
     * Same Major: Add 3 if they share the same major.
     * Same Age: Add 2 if they are the same age.
     * @param other Student passed in
     * @return Connection strength
     */
    @Override
    public int calculateConnectionStrength(Student other) {

        return 0;
    }

    /**
     * This is the constructor for the UniversityStudent and creates a UniversityStudent with these parameters.
     * @param name
     * @param age
     * @param gender
     * @param year
     * @param major
     * @param GPA
     * @param preferences
     * @param prevInternships
     */
    // TODO: Constructor and additional methods to be implemented
    UniversityStudent(String name, int age, String gender, int year, String major, double GPA, List<String> preferences, List<String> prevInternships) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.year = year;
        this.major = major;
        this.gpa = GPA;
        this.roommatePreferences = preferences;
        this.previousInternships = prevInternships;

    }

    /** Return the student's name
     *
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the student's age
     * @return age
     */
    public int getAge() {
        return this.age;
    }

    /**
     * Returns the student's gender
     * @return gender
     */
    public String getGender() {
        return this.gender;
    }

    /**
     * Return's the student's year
     * @return year
     */
    public int getYear() {
        return this.year;
    }

    /**
     * Return's the student's major
     * @return major
     */
    public String getMajor() {
        return this.major;
    }

    /**
     * Returns the student's gpa
     * @return gpa
     */
    public double getGpa() {
        return this.gpa;
    }

    /**
     * Returns the students list of roommate preferences
     * @return roommate pref
     */
    public List<String> getRoommatePreferences() {
        return this.roommatePreferences;
    }

    /**
     * Returns the list of previous Internships of the student
     * @return previousIntern
     */
    public List<String> getPreviousInternships() {
        return this.previousInternships;
    }

    @Override
    public String toString() {
        return "UniversityStudent{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", year=" + year +
                ", major='" + major + '\'' +
                ", GPA=" + gpa +
                ", roommatePreferences=" + roommatePreferences +
                ", previousInternships=" + previousInternships +
                '}';
    }

}
