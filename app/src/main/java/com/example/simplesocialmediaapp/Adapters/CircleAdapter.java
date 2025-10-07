package com.example.simplesocialmediaapp.Adapters;

import android.content.Context;
import android.content.Intent;
import android.opengl.GLES10;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.simplesocialmediaapp.MessageActivity;
import com.example.simplesocialmediaapp.Models.CircleModel;
import com.example.simplesocialmediaapp.R;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class CircleAdapter extends RecyclerView.Adapter<CircleAdapter.MyHolder> {
    Context context;
    List<CircleModel> circleModelList;
    String friendid;

    public CircleAdapter(Context context,List<CircleModel>circleModelList){
        this.context=context;
        this.circleModelList=circleModelList;
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.layoutofusers,parent,false);

        return new MyHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
        CircleModel circleModel=circleModelList.get(position);
        holder.username.setText(circleModel .getUsername());
        if(circleModel.getImageURL().equals("default")){
            holder.imageView.setImageResource(R.drawable.circle);

        }else{
            Glide.with(context).load(circleModel.getImageURL()).into(holder.imageView);
        }
        holder.imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(context, MessageActivity.class);
                intent.putExtra("friendid",friendid);
                Toast.makeText(context,"ID is"+friendid,Toast.LENGTH_SHORT).show();
                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return circleModelList.size();
    }

    class MyHolder extends RecyclerView.ViewHolder{
        TextView username;
        CircleImageView imageView;

        public MyHolder(@NonNull View itemView) {
            super(itemView);
            username=itemView.findViewById(R.id.username_userfrag);
            imageView=itemView.findViewById(R.id.image_user_userfrag);
        }
    }
}
