package com.example.recyclerviewmovie;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.MyViewHolder> {

    private Context context;
    private List<Movie> movieList;
    private int layoutResource;

    // Constructeur avec layout personnalisable
    public CustomAdapter(Context context, List<Movie> movieList, int layoutResource) {
        this.context = context;
        this.movieList = movieList;
        this.layoutResource = layoutResource;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflater le layout spécifié
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(layoutResource, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        // Récupérer le film à la position donnée
        Movie movie = movieList.get(position);

        // Assigner les données aux vues
        holder.titleTextView.setText(movie.getTitle());
        holder.imageView.setImageResource(movie.getImgURL());

        // Événement onClick sur l'élément
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context,
                        "Sélectionné: " + movie.getTitle(),
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Événement onLongClick sur l'élément
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(context,
                        "Long click: " + movie.getTitle(),
                        Toast.LENGTH_LONG).show();
                return true;
            }
        });
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }

    // Classe interne MyViewHolder
    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView;
        ImageView imageView;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.movieTitle);
            imageView = itemView.findViewById(R.id.movieImage);
        }
    }
}