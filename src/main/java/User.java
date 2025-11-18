import java.io.Serializable;

public class User implements Serializable {
    private String firstName;
    private String lastName;
    private String email;
    private String dateOfBirth;
    private String hearAboutUs;
    private boolean wantAnnouncements;
    private boolean wantEmails;
    private String contactMethod;

    public User() {
        firstName = "";
        lastName = "";
        email = "";
        dateOfBirth = "";
        hearAboutUs = "";
        wantAnnouncements = false;
        wantEmails = false;
        contactMethod = "";
    }

    public User(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.dateOfBirth = "";
        this.hearAboutUs = "";
        this.wantAnnouncements = false;
        this.wantEmails = false;
        this.contactMethod = "";
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getHearAboutUs() {
        return hearAboutUs;
    }

    public void setHearAboutUs(String hearAboutUs) {
        this.hearAboutUs = hearAboutUs;
    }

    public boolean isWantAnnouncements() {
        return wantAnnouncements;
    }

    public void setWantAnnouncements(boolean wantAnnouncements) {
        this.wantAnnouncements = wantAnnouncements;
    }

    public boolean isWantEmails() {
        return wantEmails;
    }

    public void setWantEmails(boolean wantEmails) {
        this.wantEmails = wantEmails;
    }

    public String getContactMethod() {
        return contactMethod;
    }

    public void setContactMethod(String contactMethod) {
        this.contactMethod = contactMethod;
    }
}