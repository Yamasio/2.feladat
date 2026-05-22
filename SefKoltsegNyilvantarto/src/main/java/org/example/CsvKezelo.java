package org.example;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvKezelo {

    private static final String FAJL = "chef_koltsegek_2025.csv";

    public static List<ChefKoltseg> beolvas() {

        List<ChefKoltseg> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(FAJL), StandardCharsets.UTF_8))) {

            String sor;

            // fejléc átugrása
            br.readLine();

            while ((sor = br.readLine()) != null) {

                String[] adatok = sor.split(";");

                ChefKoltseg k = new ChefKoltseg(
                        Integer.parseInt(adatok[0]),
                        adatok[1],
                        adatok[2],
                        adatok[3],
                        Double.parseDouble(adatok[4]),
                        adatok.length > 5 ? adatok[5] : ""
                );

                lista.add(k);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public static void kiir(List<ChefKoltseg> lista) {

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(FAJL), StandardCharsets.UTF_8))) {

            bw.write("id;chefname;datum;kategoria;osszeg;megjegyzes");
            bw.newLine();

            for (ChefKoltseg k : lista) {

                bw.write(
                        k.getId() + ";" +
                                k.getChefname() + ";" +
                                k.getDatum() + ";" +
                                k.getKategoria() + ";" +
                                k.getOsszeg() + ";" +
                                k.getMegjegyzes()
                );

                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}