interface Supply110V{
    public void supply110();
}

class Supplay220V{
    public void supply220(){
        System.out.println("power is 220 v");
    }
}


public class Adapter implements Supply110V {

    Supplay220V supplay220V = new Supplay220V();

    @Override
    public void supply110() {
        System.out.println("convert 220 v to 110 v");
        supplay220V.supply220();
    }
}

class Device{
    Supply110V supply110V = new Adapter();

    public void charge(){
        System.out.println("the device is start charge on 110 v");
        supply110V.supply110();
    }
}
