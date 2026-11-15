package com.n0711.acsc423.lab6;

import android.app.Activity;
import android.os.Bundle;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends Activity {
    private static final int INITIAL_COUNT = 20;
    private final ArrayList<Contact> contacts = new ArrayList<>();

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        int count = state == null ? INITIAL_COUNT : state.getInt("count", INITIAL_COUNT);
        for (int number = 1; number <= count; number++) {
            contacts.add(new Contact(number, number <= INITIAL_COUNT / 2 || number > INITIAL_COUNT));
        }

        RecyclerView list = findViewById(R.id.recyclerView);
        ContactsAdapter adapter = new ContactsAdapter(contacts);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));
        list.setAdapter(adapter);
        findViewById(R.id.add_contact).setOnClickListener(v -> {
            int position = contacts.size();
            contacts.add(new Contact(position + 1, true));
            adapter.notifyItemInserted(position);
            list.scrollToPosition(position);
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putInt("count", contacts.size());
    }
}
