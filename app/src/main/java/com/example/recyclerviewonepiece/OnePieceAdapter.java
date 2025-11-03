package com.example.recyclerviewonepiece;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class OnePieceAdapter extends RecyclerView.Adapter<OnePieceAdapter.ViewHolder> {

    private Context context;
    private ArrayList<CharacterOP> list;

    public OnePieceAdapter(Context context, ArrayList<CharacterOP> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_character, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CharacterOP c = list.get(position);
        holder.tvName.setText(c.getName());
        holder.tvTitle.setText(c.getTitle());
        holder.tvBounty.setText(c.getBounty());
        holder.imgCharacter.setImageResource(c.getImageRes());

        holder.itemView.setOnClickListener(v ->
                Toast.makeText(context,
                        c.getName() + " - " + c.getBounty(),
                        Toast.LENGTH_SHORT).show());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCharacter;
        TextView tvName, tvTitle, tvBounty;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCharacter = itemView.findViewById(R.id.imgCharacter);
            tvName = itemView.findViewById(R.id.tvName);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvBounty = itemView.findViewById(R.id.tvBounty);
        }
    }
}
