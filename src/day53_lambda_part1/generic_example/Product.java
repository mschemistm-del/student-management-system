package day53_lambda_part1.generic_example;

public class Product {
    private String name;
    private double price;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Product{");
        sb.append("name='").append(name).append('\'');
        sb.append(", price=").append(price);
        sb.append('}');
        return "Product{name='" + name + "', price=" + price + "}";
    }

    public Product(String name, double price){
        this.name=name;
        this.price=price;



    }
}
