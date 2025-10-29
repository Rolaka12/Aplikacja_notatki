package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    String NazwaPliku = "daneListy.txt";
    Button dodaj, zapisz, wyczysc, wczytaj;
    EditText nowy_element;
    ListView lista;
    String[] listaNotatek = {
            "Zakupy: chleb, masło, ser",
            "Do zrobienia: obiad, umyć podłogi",
            "weekend: kino, spacer z psem"
    };
    ArrayList<String> listaNotatekTablica;
    ArrayAdapter<String> adapterNotatek;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        dodaj = findViewById(R.id.przycisk_dodaj);
        zapisz = findViewById(R.id.przycisk_zapisz);
        wyczysc = findViewById(R.id.przycisk_wyczysc);
        wczytaj = findViewById(R.id.przycisk_wczytaj);
        nowy_element = findViewById(R.id.nowy_element);
        lista = findViewById(R.id.lista);
        listaNotatekTablica = new ArrayList<>(Arrays.asList(listaNotatek));
        adapterNotatek = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaNotatekTablica);
        adapterNotatek.notifyDataSetChanged();
        lista.setAdapter(adapterNotatek);
        dodaj.setOnClickListener(v -> {
            String nowyElement = nowy_element.getText().toString().trim();
            listaNotatekTablica.add(nowyElement);
            adapterNotatek.notifyDataSetChanged();
            Toast.makeText(this, "Dodano nowy element do listy", Toast.LENGTH_SHORT).show();
            nowy_element.setText("");
        });
        zapisz.setOnClickListener(v -> {
            try {
                FileOutputStream plik = openFileOutput(NazwaPliku, MODE_PRIVATE);
                OutputStreamWriter strumienZnakow = new OutputStreamWriter(plik);
                BufferedWriter writer = new BufferedWriter(strumienZnakow);
                for(String notatka : listaNotatekTablica){
                    writer.write(notatka);
                    writer.newLine();
                }
                writer.close();
            }catch (IOException e){
                Toast.makeText(this, "Blad podczas wczytania pliku" + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
            Toast.makeText(this, "Zapisano elementy listy do pliku" + NazwaPliku, Toast.LENGTH_SHORT).show();
        });
        wyczysc.setOnClickListener(v -> {
            listaNotatekTablica.clear();
            adapterNotatek.notifyDataSetChanged();
            Toast.makeText(this, "Wyczyszczono liste", Toast.LENGTH_SHORT).show();
        });
        wczytaj.setOnClickListener(v -> {
            try {
                FileInputStream plik = openFileInput(NazwaPliku);
                InputStreamReader odczytStrumienia = new InputStreamReader(plik);
                BufferedReader reader = new BufferedReader(odczytStrumienia);
                String linia;
                while((linia = reader.readLine()) != null){
                    listaNotatekTablica.add(linia);
                }
                adapterNotatek.notifyDataSetChanged();
            }catch (IOException e){
                Toast.makeText(this, "Blad podczas wczytania pliku" + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
            Toast.makeText(this, "Wczytano dane z pliku" + NazwaPliku, Toast.LENGTH_SHORT).show();
        });
    }
}