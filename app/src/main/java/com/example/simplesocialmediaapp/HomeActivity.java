package com.example.simplesocialmediaapp;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.simplesocialmediaapp.Fragments.ChatsFragment;
import com.example.simplesocialmediaapp.Fragments.CircleFragment;
import com.example.simplesocialmediaapp.Fragments.CreateFragment;
import com.example.simplesocialmediaapp.Fragments.HomeFragment;
import com.example.simplesocialmediaapp.Fragments.ProfileFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class HomeActivity extends AppCompatActivity {


    FirebaseAuth mAuth;
    TabLayout apptabs;
    ViewPager2 pager;
    ViewPagerFragmentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initvar();

        settabs();

        pager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                apptabs.selectTab(apptabs.getTabAt(position));
            }
        });




    }
    void initvar()
    {
        mAuth =FirebaseAuth.getInstance();

        pager=findViewById(R.id.pager);
        apptabs=findViewById(R.id.apptabs);
        adapter=new ViewPagerFragmentAdapter(this,apptabs.getTabCount());
        pager.setAdapter(adapter);
        pager.setOffscreenPageLimit(5);

    }
    void settabs(){
        apptabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                tab.getIcon().setColorFilter(Color.GREEN, PorterDuff.Mode.SRC_IN);
                pager.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                tab.getIcon().setColorFilter(Color.parseColor("#27659F"),PorterDuff.Mode.SRC_IN);

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
        TabLayout.Tab tab=apptabs.getTabAt(0);
        tab.getIcon().setColorFilter(Color.GREEN, PorterDuff.Mode.SRC_IN);
        apptabs.selectTab(tab);
        pager.setCurrentItem(0);


    }
    public static class ViewPagerFragmentAdapter extends FragmentStateAdapter{
        int size;
        public ViewPagerFragmentAdapter(@NonNull FragmentActivity fragmentActivity,int size) {
            super(fragmentActivity);
            this.size=size;
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            switch (position){
                case 0:
                    return new HomeFragment();
                case 1:
                    return new CircleFragment();
                case 2:
                    return new CreateFragment();
                case 3:
                    return new ChatsFragment();
                case 4:
                    return new ProfileFragment();

            }
            return new HomeFragment();
        }

        @Override
        public int getItemCount() {
            return size;
        }
    }
    private void checkUserStatus(){
        FirebaseUser user = mAuth.getCurrentUser();
        if(user != null){

        }else {
            startActivity(new Intent(HomeActivity.this,SignInActivity.class));
            finish();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id=item.getItemId();
        if(id== R.id.action_logout){
            mAuth.signOut();
            checkUserStatus();
        }
        return super.onOptionsItemSelected(item);
    }


    }
