package com.example.simpledictionary;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Word> wordList;
    private RecyclerView recyclerView;
    private WordAdapter adapter;
    private FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_view);
        fabAdd = findViewById(R.id.fab_add);

        if (savedInstanceState != null) {
            wordList = (ArrayList<Word>) savedInstanceState.getSerializable("word_list");
        } else {
            wordList = new ArrayList<>();
            wordList.add(new Word("Hello", "مرحبا"));
            wordList.add(new Word("Book", "كتاب"));
        }

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new WordAdapter(wordList, new WordAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
                intent.putExtra("word_data", wordList.get(position));
                intent.putExtra("position", position);
                startActivityForResult(intent, 2);
            }

            @Override
            public void onItemLongClick(int position) {
                wordList.remove(position);
                adapter.notifyItemRemoved(position);
                Toast.makeText(MainActivity.this, "Word deleted", Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(adapter);

        fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
                startActivityForResult(intent, 1);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null) {
            Word word = (Word) data.getSerializableExtra("word_result");
            int position = data.getIntExtra("position", -1);

            if (requestCode == 1) {
                wordList.add(word);
                adapter.notifyItemInserted(wordList.size() - 1);
                Toast.makeText(this, "Word added", Toast.LENGTH_SHORT).show();
            } else if (requestCode == 2 && position != -1) {
                wordList.set(position, word);
                adapter.notifyItemChanged(position);
                Toast.makeText(this, "Word updated", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable("word_list", wordList);
    }
}