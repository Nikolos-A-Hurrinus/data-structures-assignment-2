public class Student extends Person{ //extend makes it a child of person

    private double GPA; //creates GPA variable

    public Student(String name, short age, String address){ //added address variable to complete the data
        super(name, age);
        this.setAddress(address);
        //had to use setter to assign address (protected would probably be better than private)
        // or assigning it in the super
    }

    //GPA setter and getter

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }

    public double getGPA() {
        return GPA;
    }

    //toString for student
    @Override
    public String toString() {
        return "Name: " + getName() + ", age " + getAge() + ", address: " + getAddress() + ", GPA: " + GPA;
    }
}
