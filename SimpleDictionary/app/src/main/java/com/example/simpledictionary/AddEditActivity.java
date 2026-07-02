package com.example.simpledictionary;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class AddEditActivity extends AppCompatActivity {

    private EditText editWord;
    private EditText editMeaning;
    private Button btnSave;
    private int position = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        editWord = findViewById(R.id.edit_word);
        editMeaning = findViewById(R.id.edit_meaning);
        btnSave = findViewById(R.id.btn_save);

        Intent intent = getIntent();
        if (intent.hasExtra("word_data")) {
            Word word = (Word) intent.getSerializableExtra("word_data");
            position = intent.getIntExtra("position", -1);
            editWord.setText(word.getWord());
            editMeaning.setText(word.getMeaning());
        }

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String wordText = editWord.getText().toString().trim();
                String meaningText = editMeaning.getText().toString().trim();

                if (!wordText.isEmpty() && !meaningText.isEmpty()) {
                    Word word = new Word(wordText, meaningText);
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("word_result", word);
                    resultIntent.putExtra("position", position);
                    setResult(RESULT_OK, resultIntent);
                    finish();
                }
            }
        });
    }
}
