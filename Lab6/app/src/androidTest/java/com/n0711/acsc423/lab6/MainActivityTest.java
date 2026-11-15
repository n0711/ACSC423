package com.n0711.acsc423.lab6;

import static org.junit.Assert.*;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import androidx.test.core.app.ActivityScenario;
import org.junit.Test;

public class MainActivityTest {
    @Test
    public void eachTapAddsOneContactAndRotationPreservesCount() {
        try (ActivityScenario<MainActivity> screen = ActivityScenario.launch(MainActivity.class)) {
            screen.onActivity(activity -> {
                RecyclerView list = activity.findViewById(R.id.recyclerView);
                ContactsAdapter adapter = (ContactsAdapter) list.getAdapter();
                assertEquals(20, adapter.getItemCount());
                ContactsAdapter.ViewHolder row = adapter.onCreateViewHolder(list, 0);
                adapter.onBindViewHolder(row, 10);
                assertFalse(row.message.isEnabled());
                assertEquals("Offline", row.message.getText().toString());
                adapter.onBindViewHolder(row, 0);
                assertTrue(row.message.isEnabled());
                assertEquals("Message", row.message.getText().toString());
                Button add = activity.findViewById(R.id.add_contact);
                add.performClick();
                assertEquals(21, adapter.getItemCount());
                add.performClick();
                assertEquals(22, adapter.getItemCount());
                adapter.onBindViewHolder(row, 21);
                assertEquals("Person 22", row.name.getText().toString());
            });
            screen.recreate();
            screen.onActivity(activity -> {
                RecyclerView list = activity.findViewById(R.id.recyclerView);
                assertEquals(22, list.getAdapter().getItemCount());
            });
        }

    }
}
