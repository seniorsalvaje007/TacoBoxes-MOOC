
public class Main {

    public static void main(String[] args) {
        // Test your code here!
        TripleTacoBox box = new TripleTacoBox();
        CustomTacoBox customBox = new CustomTacoBox(10);
        
        System.out.println("Triple Taco Box");
        System.out.println("Remaining tacos: " + box.tacosRemaining());
        box.eat();
        box.eat();
        System.out.println("Remaining tacos: " + box.tacosRemaining());
        box.eat();
        box.eat();
        System.out.println("Remaining tacos: " + box.tacosRemaining());
        
        System.out.println("----");
        
        System.out.println("Custom Taco Box");
        System.out.println("Initial tacos: " + customBox.tacosRemaining());
        customBox.eat();
        customBox.eat();
        customBox.eat();
        customBox.eat();
        customBox.eat();
        System.out.println("Remaining tacos: " + customBox.tacosRemaining());
    }
}
