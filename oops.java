
class Animal {
    private String name;

   
    public Animal(String name) {
        this.name = name;
    }

    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    public Dog(String name) {
    }

    
    @Override
    public void sound() {
        System.out.println(getName() + " says: Woof Woof!");
    }
}


class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    
    @Override
    public void sound() {
        System.out.println(getName() + " says: Meow Meow!");
    }
}


public class OOPDemo {
    public static void main(String[] args) {
        
        Animal a1 = new Dog("Buddy");
        Animal a2 = new Cat("Kitty");

        
        a1.sound();
        a2.sound();
    }
}
