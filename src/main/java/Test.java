import obs.ObservableImpl;
import obs.Observer;
import obs.ObserverImpl1;
import obs.ObserverImpl2;

public class Test {
    public static void main(String[] args) {
        ObservableImpl observable = new ObservableImpl();
        Observer observer1 = new ObserverImpl1();
        Observer observer2 = new ObserverImpl2();

        observable.subscribe(observer1);
        observable.subscribe(observer2);
        System.out.println("--------------------");
        observable.setState(14);
        System.out.println("--------------------");
        observable.setState(25);
        System.out.println("--------------------");
        observable.setState(300);
    }
}
