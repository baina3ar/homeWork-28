package task1;

public class Main {

    public static void main(String[] args) {

        var cats = Cat.makeCats(10);
        Printer.print(cats);

        cats.sort(Cat::byBreed);
        System.out.println("Sort Breed");
        Printer.print(cats);
        cats.sort(Cat::byName);
        System.out.println("Sort Name");
        Printer.print(cats);
        cats.sort(Cat::byAge);
        System.out.println("Sort Age");
        Printer.print(cats);
        cats.removeIf(Cat::IsColorGrey);
        System.out.println("Remove - grey");
        Printer.print(cats);
        cats.removeIf(cat -> cat.getName().length() == 5);
        System.out.println("Remove - name length = 5");
        Printer.print(cats);
    }

}
