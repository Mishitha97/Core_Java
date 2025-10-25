package Java_Core.Encapsulation;

public class Dmart {
    private int prodiuct_id;
    private String Product_name;
    private String Product_category;
    private int Quantity;
    private int price;

    public int getProdiuct_id() {
        return prodiuct_id;
    }

    public void setProdiuct_id(int prodiuct_id) {
        this.prodiuct_id = prodiuct_id;
    }

    public String getProduct_name() {
        return Product_name;
    }

    public void setProduct_name(String product_name) {
        Product_name = product_name;
    }

    public String getProduct_category() {
        return Product_category;
    }

    public void setProduct_category(String product_category) {
        Product_category = product_category;
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int quantity) {
        Quantity = quantity;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public static void main(String[] args) {
        Dmart dd = new Dmart();
        dd.setProdiuct_id(101);
        dd.setProduct_name("Bag");
        dd.setProduct_category("Leather");
        dd.setQuantity(250);
        dd.setPrice(500);
       // System.out.println(dd.getProdiuct_id()+""+dd.getProduct_name()+""+dd.getProduct_category()+""+dd.getProduct_category()+""+dd.getQuantity()+""dd.getPrice());
        System.out.println(dd.getProdiuct_id()+""+dd.getProduct_name()+""+dd.getProduct_category()+""+dd.getQuantity()+""+dd.getPrice());
    }
}
