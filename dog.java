public class dog {
    String breed;
    int age;
    String colour;
    String name;

    public dog(String dogName, String dogBreed, int dogAge, String dogColour) {
        this.name = dogName;
        this.breed = dogBreed;
        this.age = dogAge;
        this.colour = dogColour;
        System.out.println("Dog created: " + this.name);
    }

    void bark() {
        System.out.println(name + " says: woof!");
    }

    void celebrateBirthday() {
        this.age++;
        System.out.println("Happy birthday, " + name + "! You are now " + age + ".");
    }

    public static void main(String[] args) {
        dog myDog = new dog("Buddy", "Labrador", 3, "golden");
        myDog.bark();
        myDog.celebrateBirthday();
    }
}