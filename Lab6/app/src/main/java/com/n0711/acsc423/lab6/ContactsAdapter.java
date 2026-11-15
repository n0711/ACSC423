package com.n0711.acsc423.lab6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

final class ContactsAdapter extends RecyclerView.Adapter<ContactsAdapter.ViewHolder> {
    private final List<Contact> contacts;

    ContactsAdapter(List<Contact> contacts) {
        this.contacts = contacts;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View row = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contact, parent, false);
        return new ViewHolder(row);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Contact contact = contacts.get(position);
        holder.name.setText(contact.name);
        holder.message.setText(contact.online ? R.string.message : R.string.offline);
        holder.message.setEnabled(contact.online);
        View.OnClickListener showName = v ->
                Toast.makeText(v.getContext(), contact.name, Toast.LENGTH_SHORT).show();
        holder.itemView.setOnClickListener(showName);
        holder.message.setOnClickListener(showName);
    }

    @Override
    public int getItemCount() {
        return contacts.size();
    }

    static final class ViewHolder extends RecyclerView.ViewHolder {
        final TextView name;
        final Button message;

        ViewHolder(View row) {
            super(row);
            name = row.findViewById(R.id.contact_name);
            message = row.findViewById(R.id.message_button);
        }
    }
}
