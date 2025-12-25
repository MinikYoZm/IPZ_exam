package examTask;

class Phone implements Observer {
    @Override
    public void update(double temp) {
        System.out.println("Температура: " + temp + " oC");
    }
}