package data;

public enum Product {
    SAUCE_LABS_FLEECE_JACKET(5),
    SAUCE_LABS_ONESIE(2);

    private final int id;

    Product(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}