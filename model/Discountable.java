package model;

interface Discountable {
    void applyDiscount(double percent);
    double getDiscountPercent();
    double getDiscountAmount();
    double getDiscountedTotal();
}
