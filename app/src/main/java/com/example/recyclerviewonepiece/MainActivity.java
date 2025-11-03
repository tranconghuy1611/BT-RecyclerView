package com.example.recyclerviewonepiece;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewOP;
    private ArrayList<CharacterOP> characterList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewOP = findViewById(R.id.recyclerViewOP);
        recyclerViewOP.setLayoutManager(new LinearLayoutManager(this));

        characterList = new ArrayList<>();
        characterList.add(new CharacterOP("Monkey D. Luffy", "Thuyền trưởng Băng Mũ Rơm", "3,000,000,000 Berries", R.drawable.luffy));
        characterList.add(new CharacterOP("Roronoa Zoro", "Kiếm sĩ băng Mũ Rơm", "1,111,000,000 Berries", R.drawable.zoro));
        characterList.add(new CharacterOP("Nami", "Hoa tiêu băng Mũ Rơm", "366,000,000 Berries", R.drawable.nami));
        characterList.add(new CharacterOP("Sanji", "Đầu bếp băng Mũ Rơm", "1,032,000,000 Berries", R.drawable.sanji));
        characterList.add(new CharacterOP("Nico Robin", "Nhà khảo cổ học", "930,000,000 Berries", R.drawable.robin));
        characterList.add(new CharacterOP("Franky", "Thợ máy băng Mũ Rơm", "394,000,000 Berries", R.drawable.franky));
        characterList.add(new CharacterOP("Brook", "Nhạc công", "383,000,000 Berries", R.drawable.brook));

        OnePieceAdapter adapter = new OnePieceAdapter(this, characterList);
        recyclerViewOP.setAdapter(adapter);
    }
}
