public class Employee {
    private int id ;
    private String name ;
    private String Dept;
    TrainingModule module;
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return Dept;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDept(String dept) {
        Dept = dept;
    }
   public Employee(){
        this(21,"GK","Backend");
   }
    Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.Dept = department;
        this.module = new TrainingModule("Java Basics", 10); // Object Collaboration
    }

    public void showDetails() {
        System.out.println("Employee Info:");
        System.out.println("Name: " + name + " | ID: " + id + " | Department: " + getDept());
    }
    public void calculateBonus(int base) {
        System.out.println("Bonus (base " + base + "): " + base / 10);
    }

    public void calculateBonus(int base, int rating) {
        System.out.println("Bonus (base " + base + ", rating " + rating + "): " + (base * rating / 10));
    }


    class TrainingModule{

        String title;
        int durationInHrs;

        TrainingModule(String title, int durationInHrs) {
            this.title = title;
            this.durationInHrs = durationInHrs;
        }

        void showModule() {
            System.out.println("Training Module: " + title + " | Duration: " + durationInHrs + " hrs");
        }


    }

}
