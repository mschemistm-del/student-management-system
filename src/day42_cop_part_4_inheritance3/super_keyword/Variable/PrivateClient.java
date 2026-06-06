package day42_cop_part_4_inheritance3.super_keyword.Variable;

public class PrivateClient extends Client{
    public double creditRate=3;

    public double getNonPrivateClientRate() {
        return super.creditRate;
    }

    @Override
    public String toString() {
        return "PrivateClient{" +
                "creditRateForClient=" + super.creditRate+
                "creditRateForPrivateClient=" + this.creditRate+
                '}';
    }
}
