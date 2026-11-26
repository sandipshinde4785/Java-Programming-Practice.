
class Animal {

    void sound() {
        System.out.println("Animal Sound");
    }
	{
            @Override
            void sound() {
                System.out.println("Dog Barks");
            };
        }
}

public class Test {
    public static void main(String[] args) {
        Animal a = new Animal();

        a.sound();
    }
}