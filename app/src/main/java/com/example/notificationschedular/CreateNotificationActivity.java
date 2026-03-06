package com.example.notificationschedular;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TimePicker;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

    public class CreateNotificationActivity extends AppCompatActivity {

        EditText etTitle, etDescription;
        Button btnPickTime, btnSave;
        Calendar calendar = Calendar.getInstance();
        long selectedTime;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_create_notification);

            etTitle = findViewById(R.id.etTitle);
            etDescription = findViewById(R.id.etDescription);
            btnPickTime = findViewById(R.id.btnPickTime);
            btnSave = findViewById(R.id.btnSave);

            btnPickTime.setOnClickListener(v -> {
                TimePickerDialog dialog = new TimePickerDialog(this,
                        (TimePicker view, int hourOfDay, int minute) -> {
                            calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                            calendar.set(Calendar.MINUTE, minute);
                            calendar.set(Calendar.SECOND, 0);
                            selectedTime = calendar.getTimeInMillis();
                        },
                        calendar.get(Calendar.HOUR_OF_DAY),
                        calendar.get(Calendar.MINUTE),
                        true);
                dialog.show();
            });


            btnSave.setOnClickListener(v -> scheduleNotification());
        }

        private void scheduleNotification() {

            Intent intent = new Intent(this, ReminderReceiver.class);
            intent.putExtra("title", etTitle.getText().toString());
            intent.putExtra("description", etDescription.getText().toString());

            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    0,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            AlarmManager alarmManager =
                    (AlarmManager) getSystemService(ALARM_SERVICE);
            if (alarmManager != null) {

                alarmManager.setExact(
                        AlarmManager.RTC_WAKEUP,
                        selectedTime,
                        pendingIntent
                );
            }
        }
    }

