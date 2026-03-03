public class FoodProduct extends Product{
    private int discountPercent;
    public FoodProduct(String id, String name, double price, int discountPercent){
        super(id, name, price);
        this.discountPercent = discountPercent;
    }
    @Override
    public double calculateFinalPrice(){
        return getPrice() - (getPrice() * discountPercent/100);
    }
    @Override
    public void displayInfor(){
        super.displayInfor();
        System.out.println("Loai: Thuc pham | Giam: " + discountPercent + "%");
        System.out.println("Thanh tien: " + calculateFinalPrice());
    }
}
