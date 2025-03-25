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
        Scanner input = new Scanner(new File("testing/"+filename));
        String in=" ";
        String newName ="";
        in=input.nextLine();
        while(input.hasNext()){
         String name=input.nextLine();
         String[] nameSplit =name.split("Name: ");
        if(nameSplit.length==1){
            newName =null; //If the length after splitting is 1, then the input is invalid.
        }
        else {
            newName = nameSplit[1];
            if (newName.matches(".*[^a-zA-Z].*")) {
                newName = null;
            }
        }
         String age=input.nextLine();
         String[] ageSplit =age.split("Age: ");
         String newAge ="";
         if(ageSplit.length==1){
             newAge =null;
         }
         else {
              newAge = ageSplit[1];
             if (newAge.matches(".*[^0-9].*")) {
                 newAge = null;
             }
         }
            String gender=input.nextLine();
            String[] genderSplit =gender.split("Gender: ");
            String newGender ="";
            if(genderSplit.length==1){
                newGender =null;
            }
            else {
                newGender = genderSplit[1];
                if (!newGender.matches("(?i)Male|Female")) {
                    newGender = null;
                }
            }
            String year=input.nextLine();
            String[] yearSplit =year.split("Year: ");
            String newYear ="";
            if(yearSplit.length==1){
                newYear =null;
            }
            else {
                newYear = yearSplit[1];
                if (!newYear.matches("[0-4]")) {
                    newYear = null;
                }
            }
            String major=input.nextLine();
            String[] majorSplit=major.split("Major: ");
            String newMajor ="";
            if(majorSplit.length==1){
                newMajor =null;
            }
            else {
                newMajor = majorSplit[1];
                if (newMajor.matches(".*\\d.*")) {
                    newMajor = null;
                }
            }
            String GPA=input.nextLine();
            String[] gpaSplit =GPA.split("GPA: ");
            String newGpa ="";
            if(gpaSplit.length==1){
                newGpa =null;
            }
            else {
                newGpa = gpaSplit[1];
                if (!newGpa.matches("^[0-4](\\.\\d+)?$") || Double.parseDouble(newGpa) > 4.0) {
                    newGpa = null;
                }
            }
            List<String> prefList = new ArrayList<>(); // Creates an empty list of Strings
            String pref=input.nextLine();
            String[] prefSplit =pref.split("RoommatePreferences: ");
            String newPref ="";
            if(prefSplit.length==1){
                prefList.clear();
            }
            else {
                newPref = prefSplit[1];
                if (!newPref.matches("[a-zA-Z]+(, *[a-zA-Z]+)*")) {
                    prefList.clear();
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
                prevInternList.clear();
            }
            else {
                newPrevIntern = prevInternSplit[1];
                if (!newPrevIntern.matches("[a-zA-Z]+(, *[a-zA-Z]+)*")) {
                    prevInternList.clear();
                } else {
                    String[] newprevInternsplit = newPrevIntern.split(", ");
                    prevInternList.addAll(Arrays.asList(newprevInternsplit));
                }
            }
            if(input.hasNext()) {
                input.nextLine();
                input.nextLine();
            }
            int agePlus =0;
            int yearPlus=0;
            double gpaPlus=0;
            if (newAge == null) {
                agePlus = 0;
            }
            if (newYear == null) {
                yearPlus = 0;

            }
            if (newGpa == null) {
                gpaPlus = 0;
            }
            if(newAge !=null) {
                agePlus = Integer.parseInt(newAge);
            }
            if(newYear !=null) {
                yearPlus = Integer.parseInt(newYear);
            }
            if(newGpa !=null) {
                gpaPlus = Double.parseDouble(newGpa);
            }

       UniversityStudent student=new UniversityStudent(newName, agePlus, newGender, yearPlus, newMajor, gpaPlus, prefList, prevInternList);
       newStudents.add(student);




        }

        return newStudents;
        }
    }

