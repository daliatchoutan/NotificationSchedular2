package com.example.notificationschedular;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity{
    Button btnCreate, btnView;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnCreate = findViewById(R.id.btnCreate);
        btnView = findViewById(R.id.btnView);
        if (btnCreate != null){
            btnCreate.setOnClickListener(v ->
                    startActivity(new Intent(this, CreateNotificationActivity.class)));
        }
        if (btnView != null){
            btnView.setOnClickListener(v ->
                    startActivity(new Intent(this, NotificationListActivity.class)));

        }


    }
}

