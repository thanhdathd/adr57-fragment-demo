package com.adr57.fragmentdemo;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;

public class FragmentA extends Fragment {
    EditText edtName;
    Button sendBtn;

    public interface OnDataSendListener {
        void onDataSend(String name);
        void onError(String message);
    }

    private OnDataSendListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnDataSendListener) {
            listener = (OnDataSendListener) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement OnDataSendListener");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_a, container, false);
        edtName = view.findViewById(R.id.edtName);
        sendBtn = view.findViewById(R.id.sendBtn);

        sendBtn.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            if (!name.isEmpty()) {
                listener.onDataSend(name);
            } else {
                listener.onError("Please enter your name");
            }
        });
        return view;
    }
}

