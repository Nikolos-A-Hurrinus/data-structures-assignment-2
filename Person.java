public abstract class Person {

    private String name;
    private String address;
    private short age;

    // constructor that takes only two paras
    // **modified by removing super which it has none**
    public Person(String name, short age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //removed abstract for address setters and getters for easier application
    public String getAddress(){
        return address;
    }

    public void setAddress(String address){
        this.address = address;
    }


    public short getAge() {
        return age;
    }

    public void setAge(short age) {
        this.age = age;
    }

}