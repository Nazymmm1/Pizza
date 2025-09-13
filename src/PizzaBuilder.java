public interface PizzaBuilder {
    void setName(String name);
    void setTopping(String topping);
    void setSize_in_sm(int size_in_sm);

    Pizza build();
}