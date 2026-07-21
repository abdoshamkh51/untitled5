package task2;

class TShirt {
    private double discount;
    private double priceAfterDiscount;

    public TShirt(double discount, double priceAfterDiscount) {
        this.discount = discount;
        this.priceAfterDiscount = priceAfterDiscount;
    }

    public double getOriginalPrice() {
        return priceAfterDiscount / (1 - discount / 100.0);
    }
}
