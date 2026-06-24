package Controller;

import java.io.IOException;
import java.util.Date;

import Model.acount;
import Model.acountDAO;

public class mgAcount {

    private acount cuentaActual;
    private acountDAO adao;

    public mgAcount() {
        adao = new acountDAO();
    }

    private int getRandom() {
        return (int) (Math.random() * 10);
    }

    private double getMonto() {
        return Math.round(Math.random() * 10000.0) / 100.0;
    }

    public synchronized void createAcount() {

        String numberAcount = "12";

        for (int i = 0; i < 7; i++) {
            numberAcount += getRandom();
        }

        cuentaActual = new acount(
            Integer.parseInt(numberAcount),
            200,
            0,
            0,
            new Date()
        );

        guardarRegistro();
    }


    public synchronized boolean depositAcount() {

        if (!loadLastAcount()) {
            return false;
        }

        double monto = getMonto();

        cuentaActual.setMovimiento(1);
        cuentaActual.setMonto(monto);
        cuentaActual.setSaldo(
            cuentaActual.getSaldo() + monto
        );

        cuentaActual.setFecha(new Date());

        return guardarRegistro();
    }


    public synchronized boolean withdrawAcount() {

        if (!loadLastAcount()) {
            return false;
        }

        double monto = getMonto();

        if (monto > cuentaActual.getSaldo()) {
            System.out.println("Saldo insuficiente");
            return false;
        }

        cuentaActual.setMovimiento(2);
        cuentaActual.setMonto(monto);
        cuentaActual.setSaldo(
            cuentaActual.getSaldo() - monto
        );

        cuentaActual.setFecha(new Date());

        return guardarRegistro();
    }


    public synchronized acount consultAcount() {

        if (cuentaActual == null) {
            return null;
        }

        try {
            acount ultimo =
                new acountDAO(cuentaActual).getLastAcount();

            if (ultimo != null) {
                cuentaActual = ultimo;
            }

            return ultimo;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private boolean loadLastAcount() {
        return cuentaActual != null;
    }

    private boolean guardarRegistro() {

        try {
            adao = new acountDAO(cuentaActual);
            adao.writerAcount();
            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}