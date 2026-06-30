package com.example.avdonin_pr_23_24;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AnalysisAdapter extends RecyclerView.Adapter<AnalysisAdapter.ViewHolder> {

    private List<AnalysisItem> items = new ArrayList<>();

    public void updateList(List<AnalysisItem> newItems) {
        this.items = new ArrayList<>(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_analysis, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AnalysisItem item = items.get(position);
        holder.name.setText(item.name);
        holder.description.setText(item.description);
        holder.time.setText(item.time);
        holder.price.setText(item.price + " ₽");
        holder.btnAdd.setOnClickListener(v ->
                Toast.makeText(v.getContext(),
                        item.name + " добавлен в корзину",
                        Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, description, time, price;
        Button btnAdd;

        ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.analysis_name);
            description = itemView.findViewById(R.id.analysis_description);
            time = itemView.findViewById(R.id.analysis_time);
            price = itemView.findViewById(R.id.analysis_price);
            btnAdd = itemView.findViewById(R.id.btn_add);
        }
    }
}
