public class Manager extends Employee{

    void getFired(String Name){
        System.out.println(Name + ", you are fired");
        employmentStat(false);

    }
    void getPromoted(String Name){
        System.out.println(Name + ", congratulations, you have been promoted");

    }
    void getEmployed(String Name){

        System.out.println(Name + "you have been employed");
    }



}
