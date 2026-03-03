public class ElectronicProduct extends Product{
    private int warrantyMonths;
    public ElectronicProduct(String id, String name, double price, int warrantyMonths){
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
    }
    @Override
    public double calculateFinalPrice(){
        return warrantyMonths > 12 ? getPrice() + 1_000_000 : getPrice();
    }
    @Override
    public void displayInfor(){
        super.displayInfor();
        System.out.println("Loai: Dien tu | Bao hanh: " + warrantyMonths + "thang.");
        System.out.println("Thanh tien: " + calculateFinalPrice());
    }
}
