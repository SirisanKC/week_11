package com.example.soccermatch;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class FragmentPagerAdapter extends FragmentStateAdapter {

    private final List<List<? extends SoccerEntity>> entityTabs = new ArrayList<>();

    public FragmentPagerAdapter(@NonNull FragmentActivity fa) {
        super(fa);
    }

    public <T extends SoccerEntity & Serializable> void addTab(List<T> data) {
        entityTabs.add(new ArrayList<>(data));
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        List<? extends SoccerEntity> data = entityTabs.get(position);
        return EntityFragment.newInstance(data);
    }

    @Override
    public int getItemCount() {
        return entityTabs.size();
    }
}