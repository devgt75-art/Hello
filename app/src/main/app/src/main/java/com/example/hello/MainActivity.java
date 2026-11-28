package com.example.hello;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    int count = 0;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);

        TextView t = new TextView(this);
        t.setTextSize(48);
        t.setText("0");
        t.setGravity(Gravity.CENTER);

        Button btn = new Button(this);
        btn.setText("+1");
        btn.setOnClickListener(v -> t.setText(String.valueOf(++count)));

        root.addView(t);
        root.addView(btn);
        setContentView(root);
    }
}
