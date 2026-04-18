package com.example.films;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView RV=findViewById(R.id.recyclerview);
        RV.setHasFixedSize(true);
        RV.setLayoutManager(new LinearLayoutManager(this));


        Mes_Films[] films = new Mes_Films[]{

                new Mes_Films("BLACKLIGHT", "1997", R.drawable.img),
                new Mes_Films("The Dark Knight", "2009", R.drawable.img_1),
                new Mes_Films("Elyas", "2010", R.drawable.img_2),
                new Mes_Films("Gunner", "2010", R.drawable.img_3),
                new Mes_Films("Inception", "2010", R.drawable.img_4),
                new Mes_Films("Inception", "2010", R.drawable.img_5),
                new Mes_Films("Inception", "2010", R.drawable.img_6),
        };

        Mon_Film_Adapter MF = new Mon_Film_Adapter(films, this);
        RV.setAdapter(MF);



    }
}