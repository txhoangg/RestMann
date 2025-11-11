package model;

import java.sql.Date;

public class SalesStaff extends Staff {
    private int salesStaffId;   

    public SalesStaff() {
        super();
    }

    public SalesStaff(int salesStaffId) {
        super();
        this.salesStaffId = salesStaffId;
    }

    public SalesStaff(int id, String username, String password, String fullName,
                     String email, String phone, String address, String role, Date birthDate,
                     int staffId, String position,
                     int salesStaffId) {
        super(id, username, password, fullName, email, phone, address, role, birthDate,
              staffId, position);
        this.salesStaffId = salesStaffId;
    }

    public int getSalesStaffId() {
        return salesStaffId;
    }

    public void setSalesStaffId(int salesStaffId) {
        this.salesStaffId = salesStaffId;
    }

    @Override
    public String toString() {
        return "SalesStaff{" +
                "salesStaffId=" + salesStaffId +
                ", " + super.toString() +
                '}';
    }
}
