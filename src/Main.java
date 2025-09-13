public class Main {
    public static void main(String[] args) {
        PizzaDirector director= new PizzaDirector();
        PizzaBuilder builder= new MargarittaPizzaBuilder();
        Pizza pizza=director.construct(builder);
        System.out.println(pizza);
    }
}