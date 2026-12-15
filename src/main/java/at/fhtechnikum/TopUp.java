package at.fhtechnikum;

public class TopUp extends Transaction {
    public TopUp(final String transactionId, final double amount) {
        super(transactionId, amount);
    }

    @Override
    public String getDescription() {
        return "Top-Up";
    }

    @Override
    public String toString() {
        return "TopUp{transactionId='" + getTransactionId() + "', amount=" + getAmount() + "}";
    }

}
