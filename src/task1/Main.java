package task1;

public class Main {
    public static void main(String[] args) {
        Pizza pizza = new Pizza.Builder("Large")
                .cheese(true)
                .pepperoni(true)
                .bacon(false)
                .mushrooms(true)
                .extraSauce(true)
                .build();

        System.out.println(pizza);

        Pizza veggie = new Pizza.Builder("Medium")
                .cheese(true)
                .mushrooms(true)
                .build();

        System.out.println(veggie);
    }
}
