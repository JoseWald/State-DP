public class HasCoinState implements State {
    private VendingMachine machine;

    public HasCoinState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Vous ne pouvez pas insérer plus d'une pièce");
    }

    @Override
    public void ejectCoin() {
        System.out.println("Pièce retournée");
        machine.setState(machine.getNoCoinState());
    }

    @Override
    public void selectDrink() {
        System.out.println("Boisson sélectionnée");
        machine.setState(machine.getSoldState());
    }

    @Override
    public void dispense() {
        System.out.println("Aucune boisson sélectionnée");
    }
}