package model;

public class InvoiceDetail {
    private int id;
    private int quantity;              
    private float unitPrice;            

    private Invoice invoice;           
    private Food food;                  

    public InvoiceDetail() {
    }

    public InvoiceDetail(int id, int quantity, float unitPrice, Invoice invoice, Food food) {
        this.id = id;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.invoice = invoice;
        this.food = food;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public float getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(float unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public Food getFood() {
        return food;
    }

    public void setFood(Food food) {
        this.food = food;
    }

    public float getTotalAmount() {
        return quantity * unitPrice;
    }

    @Override
    public String toString() {
        return "InvoiceDetail{" +
                "id=" + id +
                ", invoice=" + (invoice != null ? invoice.getId() : "null") +
                ", food=" + (food != null ? food.getFoodName() : "null") +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                '}';
    }
}
