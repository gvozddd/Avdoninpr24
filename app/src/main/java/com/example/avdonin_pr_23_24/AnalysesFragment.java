package com.example.avdonin_pr_23_24;


import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AnalysesFragment extends Fragment {

    private static final List<AnalysisItem> POPULAR = Arrays.asList(
            new AnalysisItem("ПЦР-тест на COVID-19",
                    "Определение РНК коронавируса методом ПЦР", "2 дня", 1800),
            new AnalysisItem("Общий анализ крови",
                    "Клинический анализ с лейкоцитарной формулой", "1 день", 400),
            new AnalysisItem("Биохимический анализ крови",
                    "Базовый биохимический профиль — 15 показателей", "1 день", 1200),
            new AnalysisItem("Анализ мочи общий",
                    "Физико-химические свойства и микроскопия осадка", "1 день", 350),
            new AnalysisItem("Гормоны щитовидной железы",
                    "ТТГ, Т3, Т4, антитела к ТПО", "3 дня", 950),
            new AnalysisItem("Аллергопанель",
                    "Определение специфических IgE к 36 аллергенам", "5 дней", 1500)
    );

    private static final List<AnalysisItem> COVID = Arrays.asList(
            new AnalysisItem("ПЦР-тест на COVID-19",
                    "Определение РНК коронавируса методом ПЦР", "2 дня", 1800),
            new AnalysisItem("Антитела IgG к COVID-19",
                    "Определение уровня иммунитета после болезни", "2 дня", 1200),
            new AnalysisItem("Антитела IgM к COVID-19",
                    "Диагностика острой фазы COVID-19", "2 дня", 1200),
            new AnalysisItem("Экспресс-тест на COVID-19",
                    "Быстрый антигенный тест на месте", "1 час", 900)
    );

    private static final List<AnalysisItem> COMPLEX = Arrays.asList(
            new AnalysisItem("Check-up базовый",
                    "Комплексное обследование — 20 показателей", "1 день", 3500),
            new AnalysisItem("Check-up расширенный",
                    "Полный профиль здоровья — более 40 показателей", "2 дня", 6800),
            new AnalysisItem("Женское здоровье",
                    "Гормоны, онкомаркеры, репродуктивная панель", "3 дня", 4200),
            new AnalysisItem("Мужское здоровье",
                    "Гормоны, простата, сердечно-сосудистый профиль", "3 дня", 4500),
            new AnalysisItem("Здоровье сердца",
                    "Липиды, маркеры воспаления, коагулограмма", "2 дня", 5200)
    );

    private static final List<NewsItem> NEWS = Arrays.asList(
            new NewsItem("Сдайте анализы быстро\nи без очередей", "#4A90E2"),
            new NewsItem("Скидка 20% на\nкомплексный чекап", "#EB5757"),
            new NewsItem("Бесплатная консультация\nпри первом заказе", "#27AE60")
    );

    private AnalysisAdapter analysisAdapter;
    private List<AnalysisItem> currentList = new ArrayList<>(POPULAR);
    private String currentQuery = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_analyses, container, false);

        EditText searchInput = view.findViewById(R.id.search_input);
        RecyclerView newsRecycler = view.findViewById(R.id.news_recycler);
        RecyclerView analysesRecycler = view.findViewById(R.id.analyses_recycler);
        TabLayout categoryTabs = view.findViewById(R.id.category_tabs);

        // Горизонтальный скроллинг новостей
        newsRecycler.setLayoutManager(
                new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        newsRecycler.setAdapter(new NewsAdapter(NEWS));

        // Вертикальный список анализов
        analysesRecycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        analysisAdapter = new AnalysisAdapter();
        analysesRecycler.setAdapter(analysisAdapter);

        // Вкладки категорий
        categoryTabs.addTab(categoryTabs.newTab().setText("Популярные"));
        categoryTabs.addTab(categoryTabs.newTab().setText("Covid"));
        categoryTabs.addTab(categoryTabs.newTab().setText("Комплексные"));

        categoryTabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                switch (tab.getPosition()) {
                    case 0: currentList = new ArrayList<>(POPULAR); break;
                    case 1: currentList = new ArrayList<>(COVID);   break;
                    case 2: currentList = new ArrayList<>(COMPLEX); break;
                }
                applyFilter();
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Поиск
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s.toString();
                applyFilter();
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        applyFilter();
        return view;
    }

    private void applyFilter() {
        if (currentQuery.isEmpty()) {
            analysisAdapter.updateList(currentList);
            return;
        }
        String q = currentQuery.toLowerCase();
        List<AnalysisItem> filtered = new ArrayList<>();
        for (AnalysisItem item : currentList) {
            if (item.name.toLowerCase().contains(q)
                    || item.description.toLowerCase().contains(q)) {
                filtered.add(item);
            }
        }
        analysisAdapter.updateList(filtered);
    }
}