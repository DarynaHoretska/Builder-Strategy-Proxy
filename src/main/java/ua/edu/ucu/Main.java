package ua.edu.ucu;

import java.util.List;

// import ua.edu.ucu.User.UserBuilder;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        // UserBuilder userBuilder = new UserBuilder();
        // User user = userBuilder
        // .age(10)
        // .name("Test")
        // .build();

        User user = User.builder()
        .age(100)
        .name("test 2")
        .gender(Gender.FEMALE)
        .weight(100)
        .height(180)
        .roles(List.of("ADMIN", "USER"))
        .role("SuperAdmin")
        .build();

        System.out.println(user);

        MailInfo mailInfo = new MailInfo(new Client(), new BirthdayMailCode());
        System.out.println(mailInfo.generate());
        MailInfo mailInfo2 = new MailInfo(new Client(), () -> "broadcast newsletter");
        System.out.println(mailInfo2.generate());

        // RealImage realImage = new RealImage("test_image.jpg");

    }
}