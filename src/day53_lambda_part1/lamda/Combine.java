package day53_lambda_part1.lamda;
@FunctionalInterface
public interface Combine<T,K,R> {
    R accept(T first,K second);

}
