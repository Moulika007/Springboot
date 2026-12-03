package parkinglot;

import java.time.LocalDateTime;

public class Payment {
    private final String ticketId;
    private final double amount;
    private final LocalDateTime paymentTime;
    private final boolean successful;

    public Payment(String ticketId, double amount) {
        this.ticketId = ticketId;
        this.amount = amount;
        this.paymentTime = LocalDateTime.now();
        this.successful = true; // Demo payment: assumes payment succeeds.
    }

    public String getTicketId() { return ticketId; }
    public double getAmount() { return amount; }
    public LocalDateTime getPaymentTime() { return paymentTime; }
    public boolean isSuccessful() { return successful; }
}
