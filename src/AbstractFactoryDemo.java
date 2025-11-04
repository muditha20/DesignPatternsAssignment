public class AbstractFactoryDemo {
    public static void main(String[] args) {
        String theme = "light"; //select theme

        UIFactory factory;
        if (theme.equalsIgnoreCase("light")){
            factory = new LightThemeFactory();

        }else {
            factory = new DarkThemeFactory();
        }

        //use the factory to create related UI elements
        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();

        //use created objects
        button.paint();
        checkbox.check();
    }
}

// Product interfaces — define abstract types for UI components
interface Button{
    void paint();
}

interface Checkbox{
    void check();
}

//concrete products for light theme
class LightButton implements Button{
    @Override
    public void paint() {
        System.out.println("Painting light button");
    }
}

class LightCheckbox implements Checkbox{
    @Override
    public void check() {
        System.out.println("Checking Light checkbox");
    }
}

//concrete products for Dark theme

class DarkButton implements Button{
    @Override
    public void paint() {
        System.out.println("Painting Dark Button");
    }
}

class DarkCheckbox implements Checkbox{
    @Override
    public void check() {
        System.out.println("Checking Dark checkbox");
    }
}

//abstract factory
interface UIFactory{
    Button createButton();
    Checkbox createCheckbox();
}


//concrete factories
class LightThemeFactory implements UIFactory{
    public Button createButton(){
        return new LightButton();
    }

    public Checkbox createCheckbox(){
        return new LightCheckbox();
    }
}

class DarkThemeFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new DarkButton();
    }
    public Checkbox createCheckbox(){
        return new DarkCheckbox();
    }
}
