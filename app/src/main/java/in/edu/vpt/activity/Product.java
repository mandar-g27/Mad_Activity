package in.edu.vpt.activity;

public class Product {
    private String name;
    private double price;
    private float rating;
    private int imageResId;
    private String category;

    public Product(String name, double price, float rating, int imageResId, String category) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.imageResId = imageResId;
        this.category = category;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public float getRating() { return rating; }
    public int getImageResId() { return imageResId; }
    public String getCategory() { return category; }
}