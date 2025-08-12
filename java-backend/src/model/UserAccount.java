package model;

import java.time.LocalDate;

public class UserAccount {
    private int id;
    private String email;
    private String password;
    private String role;
    private boolean isActive;
    private LocalDate createdAt;
    private LocalDate updatedAt;

    public UserAccount (int id, String email, String password, String role, boolean isActive, LocalDate createdAt, LocalDate updatedAt) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.role = role;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public void setAccountId(int id) {this.id=id;}
    public int getAccountId (){return id;}

    public void setAccountEmail(String email){this.email=email;}
    public String getAccountEmail(){return email;}

    public void setAccountPassword(String password){this.password=password;}
    public String getAccountPassword(){return password;}

    public void setAccountRole(String role){this.role=role;}
    public String getAccountRole(){return role;}

    public void setAccountIsActive(boolean isActive){this.isActive=isActive;}
    public boolean getAccountIsActive(){return isActive;}

    public void setAccountCreatedAt(LocalDate createdAt){this.createdAt=createdAt;}
    public LocalDate getAccountCreatedAt(){return createdAt;}

    public void setAccountUpdatedAt(LocalDate updatedAt){this.updatedAt=updatedAt;}
    public LocalDate getAccountUpdatedAt(){return updatedAt;}

    public String toString () {
        return "UserAccount{" +
                "id: " + id + ","+
                "email: " + email + ","+
                "password: " + password + ","+
                "role: " + role + ","+
                "is_active: " + isActive + ","+
                "created_at: " + createdAt + ","+
                "updated_at: " + updatedAt + ","+
                "}";
    }
}
