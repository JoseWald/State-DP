public class VendingMachine {
    private State noCoinState;
    private State hasCoinState;
    private State soldState;
    private State soldOutState;
    
    private State currentState;
    private int count = 0; // nombre de boissons disponibles

    public VendingMachine(int numberOfDrinks) {
        noCoinState = new NoCoinState(this);
        hasCoinState = new HasCoinState(this);
        soldState = new SoldState(this);
        soldOutState = new SoldOutState(this);
        
        this.count = numberOfDrinks;
        if (numberOfDrinks > 0) {
            currentState = noCoinState;
        } else {
            currentState = soldOutState;
        }
    }

    // Méthodes d'action qui délèguent à l'état courant
    public void insertCoin() {
        currentState.insertCoin();
    }

    public void ejectCoin() {
        currentState.ejectCoin();
    }

    public void selectDrink() {
        currentState.selectDrink();
        currentState.dispense();
    }

    public void releaseDrink() {
        System.out.println("Une boisson est distribuée...");
        if (count > 0) {
            count--;
        }
    }

    // Getters pour les états
    public State getNoCoinState() { return noCoinState; }
    public State getHasCoinState() { return hasCoinState; }
    public State getSoldState() { return soldState; }
    public State getSoldOutState() { return soldOutState; }
    
    // Setter pour changer d'état
    public void setState(State state) {
        this.currentState = state;
    }
    
    public int getCount() {
        return count;
    }
}