import java.time.LocalDate;

public class Member {
    private String name;
    private String address;
    private String email;
    private String personalNumber;
    private LocalDate memberSince;
    private LocalDate lastPayment;
    private String membershipType;


    public Member(String name, String address, String email, String personalNumber, LocalDate memberSince, LocalDate lastPayment, String membershipType) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.personalNumber = personalNumber;
        this.memberSince = memberSince;
        this.lastPayment = lastPayment;
        this.membershipType = membershipType;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPersonalNumber() {
        return personalNumber;
    }
    public void setPersonalNumber(String personalNumber) {
        this.personalNumber = personalNumber;
    }

    public LocalDate getMemberSince() {
        return memberSince;
    }
    public void setMemberSince(LocalDate memberSince) {
        this.memberSince = memberSince;
    }

    public LocalDate getLastPayment() {
        return lastPayment;
    }
    public void setLastPayment(LocalDate lastPayment) {
        this.lastPayment = lastPayment;
    }

    public String getMembershipType() {
        return membershipType;
    }
    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

}
