public class PizzaDirector {
    public Pizza construct(PizzaBuilder builder){
        builder.setName("Margaritta");
        builder.setTopping("mushrooms, pineapples, tomatoes");
        builder.setSize_in_sm(40);
        return builder.build();
    }
}