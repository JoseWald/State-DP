public class Main {
    public static void main(String[] args) {
        VendingMachine machine = new VendingMachine(2);
        
        machine.insertCoin();
        machine.selectDrink();
        
        machine.insertCoin();
        machine.ejectCoin();
        
        machine.insertCoin();
        machine.selectDrink();
        
        machine.insertCoin(); // Tentative quand machine vide
    }
}