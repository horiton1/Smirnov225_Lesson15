package Task6;

import java.time.LocalDate;

class Letter {
    public String authorName;      // имя отправителя
    public LocalDate dateReceived; // дата получения письма
    public String text;            // текст письма

    public Letter(String senderName, LocalDate dateReceived, String text) {
        this.authorName = senderName;
        this.dateReceived = dateReceived;
        this.text = text;
    }
}