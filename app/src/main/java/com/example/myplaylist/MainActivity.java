package com.example.myplaylist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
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


        lvSongs = findViewById(R.id.lvSongs);
        loadSongs();

        SongAdapter adapter = new SongAdapter(this, songs);
        lvSongs.setAdapter(adapter);

        lvSongs.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Song song = songs.get(position);
                Intent intent = new Intent(MainActivity.this, SongActivity.class);
                intent.putExtra("title", song.getTitle());
                intent.putExtra("artist", song.getArtist());
                intent.putExtra("genre", song.getGenre());
                intent.putExtra("duration", song.getDurationText());
                startActivity(intent);
            }
        });


    }
    void loadSongs() {
        songs.add(new Song("moonlapse vertigo", "opeth", "prog death", 540));
        songs.add(new Song("marigold", "periphery", "djent", 459));
        songs.add(new Song("return to hanger", "megadeth", "thrash", 266));
        songs.add(new Song("graves", "caligulas horse", "prog djent", 912));
        songs.add(new Song("unbrakeable", "sounddairy", "prog Pop rock", 375));
        songs.add(new Song("simon magus", "The tea club", "prog rock", 382));
        songs.add(new Song("end of the earth", "the dear hunter", "Prog Rock", 379));
        songs.add(new Song("creature", "The tea club", "Prog Rock", 1662));
        songs.add(new Song("black", "pearl jam", "graunge", 300));
        songs.add(new Song("animal bar", "red hot chilli peppers", "Rock", 390));
        songs.add(new Song("burden", "opeth", "prog rock", 431));
        songs.add(new Song("mr god", "periphery", "djent", 200));
        
        int sum = 0;
        for (int i = 0; i < songs.size(); i++) {
            sum += songs.get(i).getSeconds();
        }

        int totalMin = sum / 60;
        int totalSec = sum % 60;
        String Dsum = totalMin + ":" + totalSec;

        TextView tvSummary = findViewById(R.id.tvSummary);
        tvSummary.setText("Song Count: " + songs.size() + " Total Duration: " + Dsum);
    }
}