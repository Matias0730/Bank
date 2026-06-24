package Controller;

public class subprocessWithdrawals extends Thread {

    private mgAcount mga;

    public subprocessWithdrawals(mgAcount mga) {
        super();
        this.mga = mga;
    }

    public void run() {

        mga.withdrawAcount();
        System.out.println("retiro");
    }
}