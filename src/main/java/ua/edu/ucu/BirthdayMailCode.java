package ua.edu.ucu;

public class BirthdayMailCode implements MailCode {
    @Override
    public String generate() {
        return "Happy Birthday!";
    }
}
