package model;

import java.sql.Date;

public class Staff extends Member {
    private int staffId;            
    private String position;

    public Staff() {
        super();
    }

    public Staff(int staffId, String position) {
        super();
        this.staffId = staffId;
        this.position = position;
    }

    public Staff(int id, String username, String password, String fullName,
                String email, String phone, String address, String role, Date birthDate,
                int staffId, String position) {
        super(id, username, password, fullName, email, phone, address, role, birthDate);
        this.staffId = staffId;
        this.position = position;
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Staff{" +
                "staffId=" + staffId +
                ", position='" + position + '\'' +
                ", " + super.toString() +
                '}';
    }
}
