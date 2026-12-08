// Author: Lai Hmun
// Review Focus: Check encapsulation and validation on monthlyPrice and billingMonths,
// and let me know if calculateRenewalCost() is clear enough for subclasses to override.

public class SubscriptionPlan {
    private String planId;
    private String serviceName;
    private double monthlyPrice;
    private int billingMonths;
    private boolean active;

    public SubscriptionPlan(String planId, String serviceName, double monthlyPrice, int billingMonths) {
        if (planId == null || planId.isBlank()) {
            throw new IllegalArgumentException("Plan ID cannot be blank.");
        }
        if (monthlyPrice < 0) {
            throw new IllegalArgumentException("Monthly price cannot be negative.");
        }
        if (billingMonths <= 0) {
            throw new IllegalArgumentException("Billing months must be greater than zero.");
        }
        this.planId = planId.trim();
        this.serviceName = (serviceName == null || serviceName.isBlank()) ? "Standard Service" : serviceName.trim();
        this.monthlyPrice = monthlyPrice;
        this.billingMonths = billingMonths;
        this.active = true;
    }

    public String getPlanId() {
        return planId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getMonthlyPrice() {
        return monthlyPrice;
    }

    public int getBillingMonths() {
        return billingMonths;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public double calculateRenewalCost() {
        if (!active) {
            return 0.0;
        }
        return monthlyPrice * billingMonths;
    }

    public String getSummary() {
        String status = active ? "ACTIVE" : "PAUSED";
        return String.format("[%s] %s (%s) | $%.2f/mo x %d mo | Renewal Total: $%.2f",
                planId, serviceName, status, monthlyPrice, billingMonths, calculateRenewalCost());
    }

    @Override
    public String toString() {
        return getSummary();
    }
}