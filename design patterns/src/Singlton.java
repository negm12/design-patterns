public class Singlton {
    private static Singlton singlton;


    private Singlton(){};

    public static Singlton getSinglton(){
        if (singlton == null){
            synchronized (Singlton.class) {
                if (singlton==null){
                    singlton = new Singlton();
                }
            }
        }
        return singlton;
    }
}
