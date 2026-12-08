// Author: Lai Hmun
// Review Focus: Check how calculateRenewalCost() overrides SubscriptionPlan with
// extra screens and bundle discount rules—does the discount logic read clearly?

public class StreamingBundle extends SubscriptionPlan {
    private int extraScreens;
    private double extraScreenFeePerMonth;
    private double bundleDiscountRate; // e.g., 0.15 for 15% off

    public StreamingBundle(String planId, String serviceName, double monthlyPrice, int billingMonths,
                           int extraScreens, double extraScreenFeePerMonth, double bundleDiscountRate) {
        super(planId, serviceName, monthlyPrice, billingMonths);
        if (extraScreens < 0 || extraScreenFeePerMonth < 0) {
            throw new IllegalArgumentException("Screen counts and fees cannot be negative.");
        }
        if (bundleDiscountRate < 0.0 || bundleDiscountRate > 0.50) {
            throw new IllegalArgumentException("Bundle discount rate must be between 0.0 and 0.50.");
        }
        this.extraScreens = extraScreens;
        this.extraScreenFeePerMonth = extraScreenFeePerMonth;
        this.bundleDiscountRate = bundleDiscountRate;
    }

    public int getExtraScreens() {
        return extraScreens;
    }

    public double getBundleDiscountRate() {
        return bundleDiscountRate;
    }

    @Override
    public double calculateRenewalCost() {
        if (!isActive()) {
            return 0.0;
        }
        double effectiveMonthly = getMonthlyPrice() + (extraScreens * extraScreenFeePerMonth);
        double grossTotal = effectiveMonthly * getBillingMonths();
        return grossTotal * (1.0 - bundleDiscountRate);
    }

    @Override
    public String getSummary() {
        return String.format("%s | Extra Screens: %d (+$%.2f/mo each) | Discount: %.0f%%",
                super.getSummary(), extraScreens, extraScreenFeePerMonth, bundleDiscountRate * 100);
    }
}