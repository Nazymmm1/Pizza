public class Pizza {
    private String name;
    private String topping;
    private int size_in_sm;

    public String getName(){
        return name;
    }

    public String getTopping(){
        return topping;
    }

    public int getSize_in_sm(){
        return size_in_sm;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setTopping(String topping){
        this.topping=topping;
    }

    public void setSize_in_sm(int size_in_sm){
        this.size_in_sm=size_in_sm;
    }

    @Override
    public String toString(){
        return "Pizza= { name: "+ name + ", topping: " + topping + ", Size: " + size_in_sm + "sm}";
    }
}