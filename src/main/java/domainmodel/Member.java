package domainmodel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Member {
    private static int nextId = 1;

    private String firstName;
    private String lastName;
    private LocalDate birthday;
    private int memberId;
    private boolean active = true;
    private boolean paid;

    public Member(String firstName, String lastName, LocalDate birthday) {
        this.memberId = nextId;
        nextId++;
        this.firstName = firstName;
        this.lastName = lastName;
        setBirthday(birthday);
    }

    public String getName() {
        return firstName + " " + lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public int getAge(LocalDate date) {
        long years = ChronoUnit.YEARS.between(birthday, date);
        return (int) years;
    }

    public void setBirthday(LocalDate birthday) {
        if (birthday.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Fødselsdag må ikke være i fremtiden.");
        }
        this.birthday = birthday;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public double getAnnualFee() {
        if (!active) return 500;
        int age = getAge(LocalDate.now());
        if (age < 18) return 1000;
        if (age >= 60) return 1200;
        return 1600;
    }

    public String getInfo() {
        String result = "\n";
        result += "Medlemsnummer: " + this.memberId + ", ";
        result += "\nNavn: " + this.getName();
        result += "\nAlder: " + this.getAge(LocalDate.now()) + " år";
        result += "\nKontingent: " + this.getAnnualFee() + " kr.";
        return result;
    }
}