package ru.mirea.katerina.pr10.z2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CountryInfo extends JFrame {
    private JTextArea infoArea;
    private JComboBox<String> countryBox;

    public CountryInfo() {
        setTitle("Информация о странах");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(400, 200);
        setLocationRelativeTo(null);

        String[] countries = {"Россия", "США", "Франция", "Япония"};
        countryBox = new JComboBox<>(countries);
        add(countryBox, BorderLayout.NORTH);

        infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        add(new JScrollPane(infoArea), BorderLayout.CENTER);

        countryBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = (String) countryBox.getSelectedItem();
                showCountryInfo(selected);
            }
        });

        // Изначально показываем информацию о первой стране
        showCountryInfo(countries[0]);

        setVisible(true);
    }

    private void showCountryInfo(String country) {
        String info;
        switch (country) {
            case "Россия":
                info = "Россия — крупнейшее по площади государство мира. Столица — Москва.";
                break;
            case "США":
                info = "США — федеративная республика в Северной Америке. Столица — Вашингтон.";
                break;
            case "Франция":
                info = "Франция — страна в Западной Европе. Столица — Париж.";
                break;
            case "Япония":
                info = "Япония — островное государство в Восточной Азии. Столица — Токио.";
                break;
            default:
                info = "Выберите страну.";
        }
        infoArea.setText(info);
    }

    public static void main(String[] args) {
        new CountryInfo();
    }
}