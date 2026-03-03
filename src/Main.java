//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public static void main(String[] args) {

    Manager manager1= new Manager();
    manager1.setfName("Abeka");
    manager1.setlName("Sika");
    manager1.employmentStat(true);
    manager1.getGender("m");

    manager1.signIn("Abeka","m");
    manager1.getPromoted("Kofi");


    System.out.println(manager1.getFullName());

    Employee emp1 = new Employee();
    emp1.setlName("Baiden");
    emp1.setfName("Kofi");
    emp1.employmentStat(true);
    emp1.getGender("m");

    emp1.resign("Kofi");







}
