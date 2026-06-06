package day54_lambda_part2;
@FunctionalInterface
public interface Calculator<T,K,R> {
    R calculate(T param1,K param2);

}
