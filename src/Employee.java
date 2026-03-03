enum Gender{male, female}
public class Employee {
    private String fName, lName;
    private double salary;
    private double calculateBonus;
    private String gender;

    boolean getGender(String MorF){
        if(MorF== "f" || MorF=="F" ) {
            Gender Sex = Gender.female;
          return true;
        }
        else {
            Gender Sex = Gender.male;
            return false;
        }
    }


    void setfName(String name){
        this.fName= name;

    }
    String getfName(){

        return fName;
    }
    void setlName(String name){
        this.lName= name;

    }
    String getlName(){

        return lName;
    }

    void employmentStat(boolean num){
        if (num== true) {
            System.out.println("you are employed in the company");
        }
        else {
            System.out.println("You are no longer a member of this company .");
        }
    }
    void signIn(String fName,String MorF){
        if(getGender(MorF)) {
            System.out.println("Welcome to work, Mrs. " + fName);

        }
        else{
            System.out.println("Welcome to work, Mr." +fName);
        }

    }
    void signOut(String fName, String Morf){

        if(getGender(Morf)) {
            System.out.println("safe journey home, Mrs. " + fName);
        }
        else{
            System.out.println("Safe journey home, Mr." +fName);
        }
    }
    String getFullName(){
        return lName + fName;
    }
    void resign(String name){
        System.out.println(getFullName() + " , I quit!");
    }



}
