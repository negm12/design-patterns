interface Login{
    void request();
}

class LoginService implements Login{

    @Override
    public void request() {
        System.out.println("login service");
    }
}

public class Broxy implements Login{

    private LoginService loginService;
    @Override
    public void request() {
        if (loginService== null){
            loginService = new LoginService();
        }
        System.out.println("before the login req");
        loginService.request();
        System.out.println("after login req");
    }
}
