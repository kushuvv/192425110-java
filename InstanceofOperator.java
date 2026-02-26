class Animal {}

public class InstanceofOperator {
    public static void main(String[] args) {
        Animal obj = new Animal();

        if (obj instanceof Animal)
            System.out.println("obj belongs to Animal class.");
        else
            System.out.println("obj does not belong to Animal class.");
    }
}