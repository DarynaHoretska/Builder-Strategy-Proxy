package ua.edu.ucu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    private static int counter;
    private int id = counter ++;

    private String name;
    private int age;
    private String sex;
}
