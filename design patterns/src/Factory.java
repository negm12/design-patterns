interface  Message {
    void createMessage();
}

class Email implements Message{
    @Override
    public void createMessage() {
        System.out.println("email message");
    }
}

class Sms implements Message{
    @Override
    public void createMessage() {
        System.out.println("sms message");
    }
}


public class Factory {

    // create object without exposing the creation logic

    public static Message sendMessage(String type){
        if (type.equalsIgnoreCase("email")){
            return new Email();
        }
        else if (type.equalsIgnoreCase("sms")){
            return new Sms();
        }
        return  null;
    }
}


