public class SoldOutState implements State {
    private VendingMachine machine;

    public SoldOutState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Plus de boissons disponibles");
    }

    @Override
    public void ejectCoin() {
        System.out.println("Aucune pièce insérée");
    }

    @Override
    public void selectDrink() {
        System.out.println("Plus de boissons disponibles");
    }

    @Override
    public void dispense() {
        System.out.println("Plus de boissons disponibles");
    }
}