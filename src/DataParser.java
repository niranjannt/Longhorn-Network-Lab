import java.io.*;
import java.util.*;

/**
 * This is the DataParser class
 */
public class DataParser {
    /**
     * The DataParser method takes in the name of the file. First, the scanner takes in the input from the filename and then each line is read individually. First the student name is parsed by splitting the Name:, then that string is set to be newname. If there is unproper formatting and after the split there is only one word in the splitarray, then the result is deemed as invalid and then it is processed as null. If the split string contains a number, then it is also deemed as null.
     * For the age, if there is no age passed or the input is invalid, then the age is set to zero in a similar manner.
     * For the gender if it is not Female or Male or the input is invalid (no :), then it is also set to null
     * For the year, if it is not a single number from 0-4, it is set to null
     * For the major, if it has a number or there is no :, it is invalid
     * For the GPA, if it is greater than 4 or : is missing, it is invalid
     * For the roommate preferences, if the : is missing or contains a number than it is invalid
     * For the previous internships, if the : is missing or contains a number than it is invalid
     * @param filename file
     * @return list of university students
     * @throws IOException exception
     */
    public static List<UniversityStudent> parseStudents(String filename) throws IOException {
        List<UniversityStudent> newStudents=new ArrayList<>();
        Scanner input = new Scanner(new File("testing/testing_checkpointone/inputs/"+filename));
        String in=" ";
        String newName ="";
        in=input.nextLine();
        while(input.hasNext()){
         String name=input.nextLine();
         String[] nameSplit =name.split("Name: ");
        if(nameSplit.length==1){
            if(nameSplit[0].charAt(0)!='N'){
                throw new IllegalArgumentException("Missing required field 'Name' in student entry for "+ newName+".");
            }
            else {
                throw new IllegalArgumentException("Incorrect format in line: " + "'" + nameSplit[0] + "'" + "." + " Expected format 'Name: <value>'.");
            }
            }
        else {
            newName = nameSplit[1];
            if (newName.matches(".*[^a-zA-Z -].*")) {
                throw new IllegalArgumentException("Invalid word format for name: "+ "'" + nameSplit[1]+"'"+ " in student entry for "+ newName+".");
            }
        }
         String age=input.nextLine();
         String[] ageSplit =age.split("Age: ");
         String newAge ="";
         if(ageSplit.length==1){
             if(ageSplit[0].charAt(0)!='A'){
                 throw new IllegalArgumentException("Missing required field 'Age' in student entry for "+ newName+".");
             }
             else {

                 throw new IllegalArgumentException("Incorrect format in line: " + "'" + ageSplit[0] + "'" + "." + " Expected format 'Age: <value>'.");
             }
         }
         else {
              newAge = ageSplit[1];
             if (newAge.matches(".*[^0-9].*")) {
                 throw new NumberFormatException("Invalid number format for age: "+ "'" + ageSplit[1]+"'"+ " in student entry for "+ newName+".");
             }
         }
            String gender=input.nextLine();
            String[] genderSplit =gender.split("Gender: ");
            String newGender ="";
            if(genderSplit.length==1) {
                if (genderSplit[0].charAt(0) != 'G') {
                    throw new IllegalArgumentException("Missing required field 'Gender' in student entry for " + newName + ".");
                } else {

                    throw new IllegalArgumentException("Incorrect format in line: " + "'" + genderSplit[0] + "'" + "." + " Expected format 'Gender: <value>'.");
                }
            }
            else {
                newGender = genderSplit[1];
                if (!newGender.matches("Male|Female")) {
                    throw new IllegalArgumentException("Invalid word format for gender: "+ "'" + genderSplit[1]+"'"+ " in student entry for "+ newName+".");
                }
            }
            String year=input.nextLine();
            String[] yearSplit =year.split("Year: ");
            String newYear ="";
            if(yearSplit.length==1){
                if(yearSplit[0].charAt(0)!='Y'){
                    throw new IllegalArgumentException("Missing required field 'Year' in student entry for "+ newName+".");
                }
                else {

                    throw new IllegalArgumentException("Incorrect format in line: " + "'" + yearSplit[0] + "'" + "." + " Expected format 'Year: <value>'.");
                }  }
            else {
                newYear = yearSplit[1];
                if (!newYear.matches("[0-4]")) {
                    throw new NumberFormatException("Invalid number format for year: "+ "'" + yearSplit[1]+"'"+ " in student entry for "+ newName+".");
                }
            }
            String major=input.nextLine();
            String[] majorSplit=major.split("Major: ");
            String newMajor ="";
            if(majorSplit.length==1){
                if(majorSplit[0].charAt(0)!='M'){
                    throw new IllegalArgumentException("Missing required field 'Major' in student entry for "+ newName+".");
                }
                else {

                    throw new IllegalArgumentException("Incorrect format in line: " + "'" + majorSplit[0] + "'" + "." + " Expected format 'Major: <value>'.");
                } }
            else {
                newMajor = majorSplit[1];
                if (newMajor.matches(".*[^a-zA-Z -].*")) {
                    throw new IllegalArgumentException("Invalid word format for major: "+ "'" + majorSplit[1]+"'"+ " in student entry for "+ newName+".");
                }
            }
            String GPA=input.nextLine();
            String[] gpaSplit =GPA.split("GPA: ");
            String newGpa ="";
            if(gpaSplit.length==1){
                if(gpaSplit[0].charAt(0)!='G'){
                    throw new IllegalArgumentException("Missing required field 'GPA' in student entry for "+ newName+".");
                }
                else {

                    throw new IllegalArgumentException("Incorrect format in line: " + "'" + gpaSplit[0] + "'" + "." + " Expected format 'GPA: <value>'.");
                }}
            else {
                newGpa = gpaSplit[1];
                if (!newGpa.matches("^[0-4](\\.\\d+)?$") || Double.parseDouble(newGpa) > 4.0) {
                    throw new NumberFormatException("Invalid number format for GPA: "+ "'" + gpaSplit[1]+"'"+ " in student entry for "+ newName+".");
                }
            }
            List<String> prefList = new ArrayList<>(); // Creates an empty list of Strings
            String pref=input.nextLine();
            String[] prefSplit =pref.split("RoommatePreferences: ");
            String newPref ="";
            if(prefSplit.length==1){
                if(prefSplit[0].charAt(0)!='R'){
                    throw new IllegalArgumentException("Missing required field 'RoommatePreferences' in student entry for "+ newName+".");
                }
                else {

                    throw new IllegalArgumentException("Incorrect format in line: " + "'" + prefSplit[0] + "'" + "." + " Expected format 'RoommatePreferences: <value>'.");
                }}
            else {
                newPref = prefSplit[1];
                if (!newPref.matches("[a-zA-Z -]+(, *[a-zA-Z -]+)*")) {
                    throw new IllegalArgumentException("Invalid word format for RoommatePreferences: "+ "'" + majorSplit[1]+"'"+ " in student entry for "+ newName+".");

                } else {
                    String[] newPrefSplit = newPref.split(", ");
                    prefList.addAll(Arrays.asList(newPrefSplit));
                }
            }
            List<String> prevInternList = new ArrayList<>(); // Creates an empty list of Strings
            String prevIntern=input.nextLine();
            String[] prevInternSplit =prevIntern.split("PreviousInternships: ");
            String newPrevIntern ="";
            if(prevInternSplit.length==1){
                if(prevInternSplit[0].charAt(0)!='P'){
                    throw new IllegalArgumentException("Missing required field 'PreviousInternships' in student entry for "+ newName+".");
                }
                else {

                    throw new IllegalArgumentException("Incorrect format in line: " + "'" + prevInternSplit[0] + "'" + "." + " Expected format 'PreviousInternships: <value>'.");
                }}
            else {
                newPrevIntern = prevInternSplit[1];
                if (!newPrevIntern.matches("[a-zA-Z0-9 &.-]+(, *[a-zA-Z0-9 &.-]+)*")) {
                    throw new IllegalArgumentException("Invalid word format for PreviousInternships: "+ "'" + majorSplit[1]+"'"+ " in student entry for "+ newName+".");
                } else {
                    String[] newprevInternsplit = newPrevIntern.split(", ");
                    if(prevInternSplit[1].equals("None")){
                    prevInternList.clear();
                    }
                    else {
                        prevInternList.addAll(Arrays.asList(newprevInternsplit));
                    }
                }
            }
            if(input.hasNext()) {
                input.nextLine();
                input.nextLine();
            }
            int agePlus =0;
            int yearPlus=0;
            double gpaPlus=0;
                agePlus = Integer.parseInt(newAge);
                yearPlus = Integer.parseInt(newYear);
                gpaPlus = Double.parseDouble(newGpa);
       UniversityStudent student=new UniversityStudent(newName, agePlus, newGender, yearPlus, newMajor, gpaPlus, prefList, prevInternList);
       newStudents.add(student);




        }

        return newStudents;
        }
    }

