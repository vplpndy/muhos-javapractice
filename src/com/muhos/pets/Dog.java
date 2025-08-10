public class Dog{

    private String name;
    private int age;
    private String breed;
    private String color;
    private String size;
    private String gender;


    public Dog(String name, int age, String breed, String color, String size, String gender) {
        this.name = name;
        this.age = age;
        this.breed = breed;
        this.color = color;
        this.size = size;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }   

    public String getBreed() {
        return breed;
    }

    public String getColor() {
        return color;
    }

    public String getSize() {
        return size;
    }

    public String getGender() {
        return gender;
    }
    
    
        


    /**
     * static portion
     */
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }




}
