package com.example.simplesocialmediaapp.Fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toolbar;

import com.example.simplesocialmediaapp.Adapters.MessageAdapter;
import com.example.simplesocialmediaapp.R;
import com.google.firebase.database.DatabaseReference;


public class ChatsFragment extends Fragment {
    String receiverId,receiverName;
    String senderId,senderName;
    DatabaseReference dbReferenceSender,dbReferenceReceiver,userReference;
    ImageView sendBtn;
    EditText messageText;
    RecyclerView recyclerView;
    MessageAdapter messageAdapter;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_chats, container, false);

    }
}