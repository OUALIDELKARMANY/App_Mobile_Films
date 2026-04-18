package com.example.films;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class Mon_Film_Adapter extends RecyclerView.Adapter<Mon_Film_Adapter.ViewHolder> {

    Mes_Films[] films;
    Context context;

    public Mon_Film_Adapter(Mes_Films[] films, Context context) {
        this.films = films;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.movie_item_list, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        final Mes_Films data = films[position];

        holder.textView.setText(data.getName());
        holder.textViewDate.setText(data.getDate());
        holder.ImageFilm.setImageResource(data.getImage());

        holder.itemView.setOnClickListener(v ->
                Toast.makeText(context, data.getName(), Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public int getItemCount() {
        return films.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView ImageFilm;
        TextView textView;
        TextView textViewDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            ImageFilm = itemView.findViewById(R.id.imageView);
            textView = itemView.findViewById(R.id.textView);
            textViewDate = itemView.findViewById(R.id.textView2);
        }
    }
}