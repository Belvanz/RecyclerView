package com.example.recyclerview;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<ItemData> itemValues;
    private RecyclerView recyclerView;
    private ItemAdaptor itemAdaptor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.RecyclerView);
        itemValues = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            ItemData data = new ItemData();
            data.ItemTitle = "Title Data -" + i;
            data.ItemSubtitle = "Subtitle -" + i;
            itemValues.add(data);
        }
        itemAdaptor = new ItemAdaptor(this, itemValues);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this,
                LinearLayoutManager.VERTICAL, false);
            recyclerView.setLayoutManager(layoutManager);
            recyclerView.setAdapter(itemAdaptor);
    }

    public void addData(View view) {
        ItemData data = new ItemData();
        data.ItemTitle = "Title Data - Update";
        data.ItemSubtitle = "Subtitle - Update" ;
        itemValues.add(data);
        itemAdaptor.notifyDataSetChanged();
    }
}