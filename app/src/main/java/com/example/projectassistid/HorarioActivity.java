package com.example.projectassistid;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class HorarioActivity extends AppCompatActivity {
    Calendar calendar = Calendar.getInstance();
    int dia;
    {
        dia = calendar.get(Calendar.DAY_OF_WEEK);
    }

    int hora;

    {
        hora = calendar.get(Calendar.HOUR_OF_DAY);
    }

}
