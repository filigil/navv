package com.example.navigationapp;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

public class TestFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_test, container, false);

        Button btnStartTest = view.findViewById(R.id.btnStartTest);

        btnStartTest.setOnClickListener(v -> showTestDialog());

        return view;
    }

    private void showTestDialog() {
        RadioGroup radioGroup = new RadioGroup(requireContext());

        String[] answers = {"Санкт-Петербург", "Москва", "Казань", "Новосибирск"};
        for (String answer : answers) {
            RadioButton rb = new RadioButton(requireContext());
            rb.setText(answer);
            rb.setTextSize(18);
            radioGroup.addView(rb);
        }

        new AlertDialog.Builder(requireContext())
                .setTitle("Выберите правильный ответ")
                .setView(radioGroup)
                .setPositiveButton("Ответить", (dialog, which) -> {
                    int checkedId = radioGroup.getCheckedRadioButtonId();
                    if (checkedId != -1) {
                        RadioButton selected = radioGroup.findViewById(checkedId);
                        if ("Москва".equals(selected.getText())) {
                            Toast.makeText(requireContext(), "Правильно!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(requireContext(), "Неверно!", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(requireContext(), "Выберите ответ", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Отмена", null)
                .show();
    }
}