package utils;

public class TestAd {

    private final int id;
    private String title;
    private final String description;
    private final int price;

    public TestAd(int id, String title, String description, int price) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public int getPrice() {
        return price;
    }
}
