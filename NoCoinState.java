public class NoCoinState implements State {
    private VendingMachine machine;

    public NoCoinState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Pièce insérée");
        machine.setState(machine.getHasCoinState());
    }

    @Override
    public void ejectCoin() {
        System.out.println("Aucune pièce à éjecter");
    }

    @Override
    public void selectDrink() {
        System.out.println("Veuillez insérer une pièce d'abord");
    }

    @Override
    public void dispense() {
        System.out.println("Veuillez payer d'abord");
    }
}