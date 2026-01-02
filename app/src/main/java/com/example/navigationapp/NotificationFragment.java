package com.example.navigationapp;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

public class NotificationFragment extends Fragment {

    private static final String CHANNEL_ID = "student_channel";

    // Лаунчер для запроса разрешения
    private ActivityResultLauncher<String> requestPermissionLauncher;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Инициализируем лаунчер для запроса разрешения
        requestPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    if (isGranted) {
                        sendNotification();
                        Toast.makeText(requireContext(), "Уведомление отправлено!", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(requireContext(), "Разрешение на уведомления отклонено", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notification, container, false);

        Button btnSendNotif = view.findViewById(R.id.btnSendNotif);

        btnSendNotif.setOnClickListener(v -> {
            // Проверяем версию Android и разрешение
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (ContextCompat.checkSelfPermission(requireContext(), android.Manifest.permission.POST_NOTIFICATIONS)
                        == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    sendNotification();
                } else {
                    // Запрашиваем разрешение
                    requestPermissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS);
                }
            } else {
                // На старых версиях разрешение не нужно
                sendNotification();
            }
        });

        return view;
    }

    private void sendNotification() {
        NotificationManager manager = (NotificationManager) requireContext().getSystemService(NotificationManager.class);

        // Создаём канал (для Android 8+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Уведомления студента",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            manager.createNotificationChannel(channel);
        }

        // Создаём уведомление
        NotificationCompat.Builder builder = new NotificationCompat.Builder(requireContext(), CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notification)  // твоя иконка колокольчика
                .setContentTitle("Студент")
                .setContentText("Кривых Виктория Евгеньевна, группа Т-423901-ИСТ")  // ← замени на свои ФИО и группу!
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        manager.notify(1, builder.build());
    }
}