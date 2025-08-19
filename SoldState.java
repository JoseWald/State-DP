public class SoldState implements State {
    private VendingMachine machine;

    public SoldState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Veuillez patienter, boisson en cours de distribution");
    }

    @Override
    public void ejectCoin() {
        System.out.println("Désolé, vous avez déjà sélectionné une boisson");
    }

    @Override
    public void selectDrink() {
        System.out.println("Attendez votre boisson avant de sélectionner à nouveau");
    }

    @Override
    public void dispense() {
        machine.releaseDrink();
        if (machine.getCount() > 0) {
            machine.setState(machine.getNoCoinState());
        } else {
            System.out.println("Plus de boissons disponibles!");
            machine.setState(machine.getSoldOutState());
        }
    }
}