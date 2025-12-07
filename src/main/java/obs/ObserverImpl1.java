package obs;

public class ObserverImpl1 implements Observer {

    @Override
    public void update(Observable observable) {
        if (observable instanceof ObservableImpl obs) {
//        int state = ((ObservableImpl) observable).getState();
        int state = obs.getState();
        System.out.println("------------ obs.ObserverImpl1 -------------");
        double tendency = Math.sqrt(state)*Math.sqrt(state);
        System.out.println("Tendency: " + tendency);
        System.out.println("------------ obs.ObserverImpl1 -------------");
        }
    }



}
