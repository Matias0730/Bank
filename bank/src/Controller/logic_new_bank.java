package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import View.view_bank;

public class logic_new_bank implements ActionListener {

    private view_bank vb;
    private mgAcount mga;

    private subprocessAcounts hiloCuenta;
    private subprocessConsults hiloConsulta;

    public logic_new_bank(view_bank vb) {

        this.vb = vb;
        this.mga = new mgAcount();

        this.vb.btn_cuentas.addActionListener(this);
        this.vb.btn_depositos.addActionListener(this);
        this.vb.btn_pagos.addActionListener(this);
        this.vb.btn_consultas.addActionListener(this);

        startConsultThread();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vb.btn_cuentas) {

            hiloCuenta = new subprocessAcounts(mga);
            hiloCuenta.start();

        } else if (e.getSource() == vb.btn_depositos) {

            subprocessDeposits hiloDeposito =
                new subprocessDeposits(mga);

            hiloDeposito.start();

        } else if (e.getSource() == vb.btn_pagos) {

            subprocessWithdrawals hiloRetiro =
                new subprocessWithdrawals(mga);

            hiloRetiro.start();

        } else if (e.getSource() == vb.btn_consultas) {


            startConsultThread();
        }
    }

    private synchronized void startConsultThread() {

        if (hiloConsulta == null ||
            !hiloConsulta.isAlive()) {

            hiloConsulta =
                new subprocessConsults(mga);

            hiloConsulta.start();
        }
    }
}