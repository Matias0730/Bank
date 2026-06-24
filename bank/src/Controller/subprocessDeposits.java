package Controller;

public class subprocessDeposits extends Thread {

    private mgAcount mga;

    public subprocessDeposits(mgAcount mga) {
        super();
        this.mga = mga;
    }

    public void run() {

        mga.depositAcount();
        System.out.println("deposito");
    }
}