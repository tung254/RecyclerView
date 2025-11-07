package com.example.recyclerview;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements RecyclerViewInterface {

    ArrayList<ProgrammingLanguage> programmingLanguages = new ArrayList<>();

    // Bạn cần thêm các hình ảnh này vào thư mục res/drawable
    // Ví dụ: R.drawable.ic_java, R.drawable.ic_python...
    // Tạm thời tôi sẽ dùng placeholder của Android
    int[] langImages = {
            R.mipmap.ic_launcher_round, R.mipmap.ic_launcher_round, R.mipmap.ic_launcher_round,
            R.mipmap.ic_launcher_round, R.mipmap.ic_launcher_round, R.mipmap.ic_launcher_round,
            R.mipmap.ic_launcher_round, R.mipmap.ic_launcher_round, R.mipmap.ic_launcher_round
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        // Chuẩn bị dữ liệu
        setupProgrammingLanguages();

        // Khởi tạo Adapter
        MyAdapter adapter = new MyAdapter(this, programmingLanguages, this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    // Tạo dữ liệu mẫu
    private void setupProgrammingLanguages() {
        String[] langNames = getResources().getStringArray(R.array.language_names);
        String[] langDescriptions = getResources().getStringArray(R.array.language_descriptions);

        for (int i = 0; i < langNames.length; i++) {
            programmingLanguages.add(new ProgrammingLanguage(
                    langNames[i],
                    langDescriptions[i],
                    langImages[i] // Sử dụng hình ảnh từ mảng
            ));
        }
    }

    // Đây là nơi xử lý sự kiện click từ Interface
    @Override
    public void onItemClick(int position) {
        // Lấy thông tin của item được click
        String clickedLangName = programmingLanguages.get(position).getName();

        // Hiển thị thông báo Toast
        Toast.makeText(this, "Bạn đã chọn: " + clickedLangName, Toast.LENGTH_SHORT).show();


    }
}