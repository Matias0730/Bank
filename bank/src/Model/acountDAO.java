package Model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;

public class acountDAO {

    private acount acount;
    private final String path = "src/resources/";

    public acountDAO() {
        super();
        this.acount = new acount();
    }

    public acountDAO(acount acount) {
        super();
        this.acount = acount;
    }

    public boolean writerAcount() throws IOException {

    	File file = new File(
    		    path + acount.getNumeroCuenta() + ".txt"
    		);

        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }

        FileWriter out = new FileWriter(file, true);
        out.write(acount.toString());
        out.close();

        return true;
    }

    public acount getLastAcount() throws IOException {

    	File file = new File(
    		    path + acount.getNumeroCuenta() + ".txt"
    		);

        if (!file.exists()) {
            return null;
        }

        BufferedReader in = new BufferedReader(
            new FileReader(file)
        );

        String line;
        String lastLine = "";

        while ((line = in.readLine()) != null) {
            if (!line.isBlank()) {
                lastLine = line;
            }
        }

        in.close();

        if (lastLine.isBlank()) {
            return null;
        }

        String[] data = lastLine.split(";");

        int numeroCuenta = Integer.parseInt(data[0].trim());

        double saldo = Double.parseDouble(
            data[1].trim().replace(",", ".")
        );

        int movimiento = Integer.parseInt(data[2].trim());

        double monto = Double.parseDouble(
            data[3].trim().replace(",", ".")
        );

        return new acount(
            numeroCuenta,
            saldo,
            movimiento,
            monto,
            new Date()
        );
    }
}