package Controller;

public class subprocessConsults extends Thread {

    private mgAcount mga;

    public subprocessConsults(mgAcount mga) {
        super();
        this.mga = mga;
    }

    public void run() {

        while (true) {

            mga.consultAcount();
            System.out.println("consultando");

            try {
                sleep(3000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}