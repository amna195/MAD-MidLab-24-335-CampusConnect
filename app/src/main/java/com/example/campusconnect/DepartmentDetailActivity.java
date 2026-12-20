package com.example.campusconnect;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DepartmentDetailActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "extra_name";
    public static final String EXTRA_HOD = "extra_hod";
    public static final String EXTRA_ROOM = "extra_room";
    public static final String EXTRA_PHONE = "extra_phone";
    public static final String EXTRA_PROGRAMS = "extra_programs";
    public static final String EXTRA_DESCRIPTION = "extra_description";
    public static final String EXTRA_URL = "extra_url";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_department_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        String name = intent.getStringExtra(EXTRA_NAME);
        String hod = intent.getStringExtra(EXTRA_HOD);
        String room = intent.getStringExtra(EXTRA_ROOM);
        String phone = intent.getStringExtra(EXTRA_PHONE);
        String programs = intent.getStringExtra(EXTRA_PROGRAMS);
        String description = intent.getStringExtra(EXTRA_DESCRIPTION);
        String url = intent.getStringExtra(EXTRA_URL);

        TextView tvName = findViewById(R.id.tvDetailName);
        TextView tvHod = findViewById(R.id.tvDetailHod);
        TextView tvRoom = findViewById(R.id.tvDetailRoom);
        TextView tvPhone = findViewById(R.id.tvDetailPhone);
        TextView tvPrograms = findViewById(R.id.tvDetailPrograms);
        TextView tvDescription = findViewById(R.id.tvDetailDescription);
        Button btnCall = findViewById(R.id.btnCallDepartment);
        Button btnWeb = findViewById(R.id.btnDepartmentWeb);

        tvName.setText(name);
        tvHod.setText(getString(R.string.label_hod) + " " + hod);
        tvRoom.setText(getString(R.string.label_room) + " " + room);
        tvPhone.setText(getString(R.string.label_phone) + " " + phone);
        tvPrograms.setText(getString(R.string.label_programs) + " " + programs);
        tvDescription.setText(description);

        btnCall.setOnClickListener(v -> {
            if (phone != null && !phone.trim().isEmpty()) {
                startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone)));
            }
        });

        btnWeb.setOnClickListener(v -> {
            if (url != null && (url.startsWith("http://") || url.startsWith("https://"))) {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
            } else {
                Toast.makeText(this, R.string.toast_invalid_url, Toast.LENGTH_SHORT).show();
            }
        });
    }
}