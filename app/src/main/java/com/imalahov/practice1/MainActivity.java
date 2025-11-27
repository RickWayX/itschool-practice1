package com.imalahov.practice1;
import java.util.*;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import java.text.SimpleDateFormat;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView TextView;
    private Button Button1;
    private Button Button2;
    private int Number = 0;
    private ListView ListView;
    private ArrayList<String> historyList;
    private ArrayAdapter<String> historyAdapter;
    private SimpleDateFormat timeFormat;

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
        TextView = findViewById(R.id.TextView);
        Button1 = findViewById(R.id.Button1);
        Button2 = findViewById(R.id.Button2);
        ListView = findViewById(R.id.ListView);

        if (savedInstanceState != null) {
            Number = savedInstanceState.getInt("number", 0);
            historyList = savedInstanceState.getStringArrayList("history");
        }

        if (historyList == null) {
            historyList = new ArrayList<>();
        }

        timeFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());

        historyAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                historyList
        );
        ListView.setAdapter(historyAdapter);

        Button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Number++;
                TextView.setText(String.valueOf(Number));
                addHistory("Увеличено с " + (Number-1) + " до " + Number);
            }
        });

        Button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Number--;
                TextView.setText(String.valueOf(Number));
                addHistory("Уменьшили с " + (Number+1) + " до " + Number);
            }
        });
        TextView.setText(String.valueOf(Number));
    }
    private void addHistory(String action) {
        String time = timeFormat.format(new Date());
        String historyItem = time + " - " + action;
        historyList.add(0, historyItem);
        historyAdapter.notifyDataSetChanged();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("number", Number);
        outState.putStringArrayList("history", historyList);
    }
}