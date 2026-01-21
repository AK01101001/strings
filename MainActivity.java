package com.example.kartak;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.example.kartak.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    boolean male;
    boolean duze;
    boolean specjalne;
    boolean liczby;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding= ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        binding.sprawdz.setOnClickListener(view1 -> Sprawdz());
        binding.popraw.setOnClickListener(view1 -> Popraw());
    }

    private void Popraw() {
        String haslo = "";
        if (!binding.input.getText().toString().equals("")) {
            haslo = binding.input.getText().toString();
            Analizuj(haslo);
            Random random = new Random();
            String hasloPoprawione = haslo;
            if (!male)
            {
                hasloPoprawione += (char)(random.nextInt(25)+97);
            }
            if (!duze)
            {
                hasloPoprawione += (char)(random.nextInt(25)+65);
            }
            if (!specjalne)
            {
                hasloPoprawione += (char)(random.nextInt(10)+33);
            }
            if (!liczby)
            {
                hasloPoprawione += (char)(random.nextInt(10)+48);
            }
            binding.input.setText(Mieszaj(hasloPoprawione));
        }
        else
        {
            Random random = new Random();
            String hasloPoprawione = haslo;
            hasloPoprawione += (char)(random.nextInt(25)+97);
            hasloPoprawione += (char)(random.nextInt(25)+65);
            hasloPoprawione += (char)(random.nextInt(10)+33);
            hasloPoprawione += (char)(random.nextInt(10)+48);
            binding.input.setText(Mieszaj(hasloPoprawione));
        }
    }

    private String Mieszaj(String hasloPoprawione) {
        StringBuilder haslo = new StringBuilder();

        char[] znaki1 = hasloPoprawione.toCharArray();
        ArrayList<Character> znaki = new ArrayList<>();
        for (char c : znaki1) {
            znaki.add(c);
        }

        int znak=0;
        Random random = new Random();
        while (znaki.size()>0)
        {
            znak = random.nextInt(znaki.size());
            haslo.append(znaki.get(znak));
            znaki.remove(znak);
        }
        return haslo.toString();
    }

    private void Sprawdz() {
        String haslo = "";
        if (!binding.input.getText().toString().equals(""))
        {
            haslo = binding.input.getText().toString();
            binding.male.setTextColor(Color.RED);
            binding.duze.setTextColor(Color.RED);
            binding.specjalne.setTextColor(Color.RED);
            binding.liczby.setTextColor(Color.RED);
            Analizuj(haslo);
            if (male)
            {
                binding.male.setTextColor(Color.GREEN);
            }
            if (duze)
            {
                binding.duze.setTextColor(Color.GREEN);
            }
            if (specjalne)
            {
                binding.specjalne.setTextColor(Color.GREEN);
            }
            if (liczby)
            {
                binding.liczby.setTextColor(Color.GREEN);
            }
        }
    }

    private void Analizuj(String haslo) {
        male = false;
        duze = false;
        specjalne = false;
        liczby = false;
        for (int i = 0; i < haslo.length(); i++) {
            int znak = (int)haslo.charAt(i);
            if (znak>=97&&znak<=122)
            {
                male =true;
            }
            if (znak>=65&&znak<=90)
            {
                duze =true;
            }
            if (znak>=33&&znak<=43)
            {
                specjalne =true;
            }
            if (znak>=48&&znak<=57)
            {
                liczby =true;
            }
        }
    }
}