package Classes;

public class Message {
    private String sender;
    private String recipient;
    private String text;

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public Message(String sndr, String rcpnt, String txt) {
        text = txt;
        sender = sndr;
        recipient=rcpnt;
    }

    public String getSender() {
        return sender;
    }

    public String getText() {
        return text;
    }
}
