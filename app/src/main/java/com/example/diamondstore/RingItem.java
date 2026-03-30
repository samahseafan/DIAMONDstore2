package com.example.diamondstore;

public class RingItem {
    private String id;
    private String gemstoneType;   // نوع المجوهره
    private String shape;          // شكل الخاتم
    private String size;           // الحجم
    private String weight;         // الوزن
    private String gemstoneColor;  // لون الحجر
    private String manufacturer;   // الشركة المصنعة
    private String country;        // الدولة المصنعة
    private String price;          // السعر
    private String imageUrl;       // رابط الصورة

    public RingItem() {}

    public RingItem(String id, String gemstoneType, String shape, String size, String weight,
                    String gemstoneColor, String manufacturer, String country, String price, String imageUrl) {
        this.id = id;
        this.gemstoneType = gemstoneType;
        this.shape = shape;
        this.size = size;
        this.weight = weight;
        this.gemstoneColor = gemstoneColor;
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.imageUrl = imageUrl;
    }

    // getters & setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getGemstoneType() { return gemstoneType; }
    public void setGemstoneType(String gemstoneType) { this.gemstoneType = gemstoneType; }
    public String getShape() { return shape; }
    public void setShape(String shape) { this.shape = shape; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String getWeight() { return weight; }
    public void setWeight(String weight) { this.weight = weight; }
    public String getGemstoneColor() { return gemstoneColor; }
    public void setGemstoneColor(String gemstoneColor) { this.gemstoneColor = gemstoneColor; }
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getPrice() { return price; }
    public void setPrice(String price) { this.price = price; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}