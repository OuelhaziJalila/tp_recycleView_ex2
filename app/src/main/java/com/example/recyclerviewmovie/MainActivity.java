//verticale
/*package com.example.recyclerviewmovie;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CustomAdapter adapter;
    private List<Movie> movieList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Déclaration du RecyclerView
        recyclerView = findViewById(R.id.recyclerView);

        // Initialisation de la liste
        movieList = new ArrayList<>();

        // Ajout des données à la liste
        Movie movie = new Movie("Mad Max: Fury Road", R.drawable.madmax);
        movieList.add(movie);

        movie = new Movie("The Martian", R.drawable.themartian);
        movieList.add(movie);

        movie = new Movie("Shaun the Sheep", R.drawable.shaun);
        movieList.add(movie);

        movie = new Movie("Star Wars", R.drawable.starwars);
        movieList.add(movie);

        movie = new Movie("Inside Out", R.drawable.insideout);
        movieList.add(movie);

        // Création de l'adaptateur avec le layout vertical
        adapter = new CustomAdapter(this, movieList, R.layout.my_row);

        // Création du LayoutManager (Vertical)
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);

        // Assigner le LayoutManager au RecyclerView
        recyclerView.setLayoutManager(layoutManager);

        // Assigner l'adaptateur au RecyclerView
        recyclerView.setAdapter(adapter);
    }
}*/


//*************************circle images**************************************************************

/*package com.example.recyclerviewmovie;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CustomAdapter adapter;
    private List<Movie> movieList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Déclaration du RecyclerView
        recyclerView = findViewById(R.id.recyclerView);

        // Initialisation de la liste
        movieList = new ArrayList<>();

        // Ajout des données à la liste
        Movie movie = new Movie("Mad Max: Fury Road", R.drawable.madmax);
        movieList.add(movie);

        movie = new Movie("The Martian", R.drawable.themartian);
        movieList.add(movie);

        movie = new Movie("Shaun the Sheep", R.drawable.shaun);
        movieList.add(movie);

        movie = new Movie("Star Wars", R.drawable.starwars);
        movieList.add(movie);

        movie = new Movie("Inside Out", R.drawable.insideout);
        movieList.add(movie);

        // Création de l'adaptateur avec le layout circle
        adapter = new CustomAdapter(this, movieList, R.layout.my_row_circle);

        // Création du LayoutManager (Vertical)
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);

        // Assigner le LayoutManager au RecyclerView
        recyclerView.setLayoutManager(layoutManager);

        // Assigner l'adaptateur au RecyclerView
        recyclerView.setAdapter(adapter);
    }
}*/

//*********************************Horizontale************************************

/*package com.example.recyclerviewmovie;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CustomAdapter adapter;
    private List<Movie> movieList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Déclaration du RecyclerView
        recyclerView = findViewById(R.id.recyclerView);

        // Initialisation de la liste
        movieList = new ArrayList<>();

        // Ajout des données à la liste
        Movie movie = new Movie("Mad Max: Fury Road", R.drawable.madmax);
        movieList.add(movie);

        movie = new Movie("The Martian", R.drawable.themartian);
        movieList.add(movie);

        movie = new Movie("Shaun the Sheep", R.drawable.shaun);
        movieList.add(movie);

        movie = new Movie("Star Wars", R.drawable.starwars);
        movieList.add(movie);

        movie = new Movie("Inside Out", R.drawable.insideout);
        movieList.add(movie);

        // Création de l'adaptateur avec le layout horizontal
        adapter = new CustomAdapter(this, movieList, R.layout.my_row_horizontal);

        // Création du LayoutManager (HORIZONTAL)
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);

        // Assigner le LayoutManager au RecyclerView
        recyclerView.setLayoutManager(layoutManager);

        // Assigner l'adaptateur au RecyclerView
        recyclerView.setAdapter(adapter);
    }
}*/

package com.example.recyclerviewmovie;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CustomAdapter adapter;
    private List<Movie> movieList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Déclaration du RecyclerView
        recyclerView = findViewById(R.id.recyclerView);

        // Initialisation de la liste
        movieList = new ArrayList<>();

        // Ajout des données à la liste
        Movie movie = new Movie("Mad Max: Fury Road", R.drawable.madmax);
        movieList.add(movie);

        movie = new Movie("The Martian", R.drawable.themartian);
        movieList.add(movie);

        movie = new Movie("Shaun the Sheep", R.drawable.shaun);
        movieList.add(movie);

        movie = new Movie("Star Wars", R.drawable.starwars);
        movieList.add(movie);

        movie = new Movie("Inside Out", R.drawable.insideout);
        movieList.add(movie);

        // Ajout de plus de films pour mieux voir l'effet staggered
        movie = new Movie("Avengers", R.drawable.madmax);
        movieList.add(movie);

        movie = new Movie("Spider-Man", R.drawable.themartian);
        movieList.add(movie);

        movie = new Movie("Batman", R.drawable.starwars);
        movieList.add(movie);

        // Création de l'adaptateur avec le layout staggered
        adapter = new CustomAdapter(this, movieList, R.layout.my_row_staggered);

        // Création du StaggeredGridLayoutManager avec 2 colonnes
        StaggeredGridLayoutManager layoutManager =
                new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);

        // Assigner le LayoutManager au RecyclerView
        recyclerView.setLayoutManager(layoutManager);

        // Assigner l'adaptateur au RecyclerView
        recyclerView.setAdapter(adapter);
    }
}

