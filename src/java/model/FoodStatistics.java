package model;

public class FoodStatistics extends Food {
    private int orderCount;            
    private int totalQuantitySold;     
    private float totalRevenue;        

    public FoodStatistics() {
        super();
    }

    public FoodStatistics(int orderCount, int totalQuantitySold, float totalRevenue) {
        super();
        this.orderCount = orderCount;
        this.totalQuantitySold = totalQuantitySold;
        this.totalRevenue = totalRevenue;
    }

    public FoodStatistics(int id, String foodName, float price, String description, String image,
                         int orderCount, int totalQuantitySold, float totalRevenue) {
        super(id, foodName, price, description, image);
        this.orderCount = orderCount;
        this.totalQuantitySold = totalQuantitySold;
        this.totalRevenue = totalRevenue;
    }

    public int getOrderCount() {
        return orderCount;
    }

    public void setOrderCount(int orderCount) {
        this.orderCount = orderCount;
    }

    public int getTotalQuantitySold() {
        return totalQuantitySold;
    }

    public void setTotalQuantitySold(int totalQuantitySold) {
        this.totalQuantitySold = totalQuantitySold;
    }

    public float getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(float totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    @Override
    public String toString() {
        return "FoodStatistics{" +
                "id=" + getId() +
                ", foodName='" + getFoodName() + '\'' +
                ", price=" + getPrice() +
                ", orderCount=" + orderCount +
                ", totalQuantitySold=" + totalQuantitySold +
                ", totalRevenue=" + totalRevenue +
                '}';
    }
}
