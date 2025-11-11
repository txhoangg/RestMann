package model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private String id;                 
    private Timestamp invoiceTime;      
    private float totalAmount;          

    private Table table;              
    private SalesStaff salesStaff;     

    private List<InvoiceDetail> invoiceDetails;

    public Invoice() {
        this.invoiceDetails = new ArrayList<>();
    }

    public Invoice(String id, Timestamp invoiceTime, float totalAmount, Table table, SalesStaff salesStaff) {
        this.id = id;
        this.invoiceTime = invoiceTime;
        this.totalAmount = totalAmount;
        this.table = table;
        this.salesStaff = salesStaff;
        this.invoiceDetails = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Timestamp getInvoiceTime() {
        return invoiceTime;
    }

    public void setInvoiceTime(Timestamp invoiceTime) {
        this.invoiceTime = invoiceTime;
    }

    public float getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(float totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Table getTable() {
        return table;
    }

    public void setTable(Table table) {
        this.table = table;
    }

    public SalesStaff getSalesStaff() {
        return salesStaff;
    }

    public void setSalesStaff(SalesStaff salesStaff) {
        this.salesStaff = salesStaff;
    }

    public List<InvoiceDetail> getInvoiceDetails() {
        return invoiceDetails;
    }

    public void setInvoiceDetails(List<InvoiceDetail> invoiceDetails) {
        this.invoiceDetails = invoiceDetails;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "id='" + id + '\'' +
                ", invoiceTime=" + invoiceTime +
                ", totalAmount=" + totalAmount +
                ", table=" + (table != null ? table.getTableNumber() : "null") +
                ", salesStaff=" + (salesStaff != null ? salesStaff.getFullName() : "null") +
                '}';
    }
}
