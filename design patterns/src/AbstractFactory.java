
interface SendMessage{
    void sendMessage();
}
class SendEmail implements SendMessage{
    @Override
    public void sendMessage() {
        System.out.println("email message");
    }
}

class SendSms implements SendMessage{

    @Override
    public void sendMessage() {
        System.out.println("sms message");
    }
}



interface CreateMessage{
    SendMessage createMessage();
}

class CreateEmail implements CreateMessage{

    @Override
    public SendMessage createMessage() {
        return new SendEmail();
    }
}

class CreateSms implements CreateMessage{

    @Override
    public SendMessage createMessage() {
        return new SendSms();
    }
}




public class AbstractFactory {
//    CreateMessage createMessage = new CreateEmail();
CreateMessage createMessage = new CreateSms();

    SendMessage message = createMessage.createMessage();

    public void send(){
        message.sendMessage();
    }
}
