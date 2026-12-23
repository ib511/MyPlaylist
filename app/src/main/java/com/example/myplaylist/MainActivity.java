package com.example.myplaylist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.time.Instant;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<Song> songs = new ArrayList<>();
    ListView lvSongs;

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

        Button btnOpen = findViewById(R.id.btnOpen);
        btnOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent =new Intent(MainActivity.this, SongActivity.class);
                intent.putExtra("title", "miramare");
                intent.putExtra("artist", "big big train");
                startActivity(intent);
            }
        });




    }
    void loadSongs() {
        songs.add(new Song("monnlapse vertigo", "opeth", "prog death", 540));
        songs.add(new Song("marigold", "periphery", "djent", 459));
        songs.add(new Song("return to hanger", "megadeth", "thrash", 266));
        songs.add(new Song("graves", "caligulas horse", "prog djent", 912));
        songs.add(new Song("unbrakeable", "sounddairy", "prog Pop rock", 375));
        songs.add(new Song("simon magus", "The tea club", "prog rock", 382));
    }
}