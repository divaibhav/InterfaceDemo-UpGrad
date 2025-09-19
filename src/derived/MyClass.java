package derived;

import com.example.markerinterface.Playable;
import myinterfaces.Interface1;
import myinterfaces.Interface2;

public class MyClass extends TwoClass implements Interface1, Interface2, Playable {
    @Override
    public void show() {
        System.out.println("My Class");
    }

    @Override
    public void print() {
        System.out.println("My Class  is printing this from print method");
    }
}
