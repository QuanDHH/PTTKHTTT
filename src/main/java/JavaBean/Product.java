package JavaBean;

public class Product {
    private int id;
    private String name;
    private float price;
    private int amountStored;
    private String description;
    private String img_url;

    public Product() {
    }

    public Product(String name, float price, int amountStored, String description, String img_url) {
        this.name = name;
        this.price = price;
        this.amountStored = amountStored;
        this.description = description;
        this.img_url = img_url;
    }

    public void setId(int id) { this.id = id;}

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getPrice() {
        return price;
    }

    public int getAmountStored() {
        return amountStored;
    }

    public String getDescription() {
        return description;
    }

    public String getImg_url() {
        return img_url;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public void setAmountStored(int amountStored) {
        this.amountStored = amountStored;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImg_url(String img_url) {
        this.img_url = img_url;
    }
}
