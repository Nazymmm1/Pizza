public class MargarittaPizzaBuilder implements PizzaBuilder{
    private Pizza pizza= new Pizza();

    @Override
    public void setName(String name){
        pizza.setName(name);
    }

    @Override
    public void setTopping(String topping){
        pizza.setTopping(topping);
    };

    @Override
    public void setSize_in_sm(int size_in_sm){
        pizza.setSize_in_sm(size_in_sm);
    };

    @Override
    public Pizza build(){
        return pizza;
    }
}