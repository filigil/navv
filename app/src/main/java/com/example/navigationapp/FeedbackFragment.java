package com.example.navigationapp;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.fragment.app.Fragment;

public class FeedbackFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_feedback, container, false);

        EditText etName = view.findViewById(R.id.etName);
        EditText etEmail = view.findViewById(R.id.etEmail);
        Button btnSend = view.findViewById(R.id.btnSend);

        btnSend.setOnClickListener(v -> {
            // Очищаем поля
            etName.setText("");
            etEmail.setText("");

            // Всплывающее окно
            new AlertDialog.Builder(requireContext())
                    .setTitle("Спасибо!")
                    .setMessage("Ваша заявка принята")
                    .setPositiveButton("OK", null)
                    .show();
        });

        return view;
    }
}