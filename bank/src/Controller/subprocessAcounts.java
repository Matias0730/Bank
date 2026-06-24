package Controller;

public class subprocessAcounts extends Thread {

    private mgAcount mga;

    public subprocessAcounts(mgAcount mga) {
        super();
        this.mga = mga;
    }

    public void run() {

        mga.createAcount();
        System.out.println("cuenta");
    }
}