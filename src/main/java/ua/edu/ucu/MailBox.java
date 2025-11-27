package ua.edu.ucu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MailBox {
    private String infos;

    public void addMailInfo(String info) {
        this.infos = info;
    }

    public void sendAll(){

    }
}
