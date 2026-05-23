package com.example.menu;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import android.view.Menu;
import android.view.MenuItem;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import androidx.core.view.GravityCompat;

import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.app.ActionBarDrawerToggle;

public class MainActivity extends AppCompatActivity {

    ViewPager2 viewPager;
    BottomNavigationView bottomNav;
    PagerAdapter pagerAdapter;
    DrawerLayout drawerLayout;
    NavigationView navView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        toolbar.setTitleTextColor(
                androidx.core.content.ContextCompat.getColor(this, R.color.biru_soft)
        );

        viewPager = findViewById(R.id.viewPager);
        bottomNav = findViewById(R.id.bottomNav);

        pagerAdapter = new PagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        bottomNav.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_todo) {
                viewPager.setCurrentItem(0);
                return true;
            } else if (item.getItemId() == R.id.nav_done) {
                viewPager.setCurrentItem(1);
                return true;
            }
            return false;
        });

        viewPager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {
                    @Override
                    public void onPageSelected(int position) {
                        if (position == 0)
                            bottomNav.setSelectedItemId(R.id.nav_todo);
                        else
                            bottomNav.setSelectedItemId(R.id.nav_done);
                    }
                });

        drawerLayout = findViewById(R.id.drawer_layout);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.open,
                R.string.close
        );

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        toggle.getDrawerArrowDrawable().setColor(
                androidx.core.content.ContextCompat.getColor(this, R.color.biru_soft)
        );

        navView = findViewById(R.id.nav_view);

        //menu drawer
        navView.setNavigationItemSelectedListener(item -> {

            if (item.getItemId() == R.id.menu_todo) {
                viewPager.setCurrentItem(0);
            } else if (item.getItemId() == R.id.menu_done) {
                viewPager.setCurrentItem(1);
            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("≽^•˕•^≼");
        }
    }

    public void refreshFragments() {
        pagerAdapter.notifyDataSetChanged();
    }
}