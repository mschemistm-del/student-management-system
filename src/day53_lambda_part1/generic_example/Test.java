package day53_lambda_part1.generic_example;

public class Test {
    public static void main(String[] args) {

        Repository <Customer> customerRepository= new Repository<Customer>();
        customerRepository.add(new Customer("melike","mlk@gmail.com"));
        System.out.println( customerRepository.getAll());

        Repository<Product> productRepository = new Repository<Product>();
        productRepository.add(new Product("item1", 3.45));  // ✅
        System.out.println(productRepository.getAll());
    }


    }

