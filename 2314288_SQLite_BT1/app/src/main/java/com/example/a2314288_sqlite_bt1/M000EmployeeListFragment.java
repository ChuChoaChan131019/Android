package com.example.a2314288_sqlite_bt1;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.List;

public class M000EmployeeListFragment extends Fragment {

    // Khai báo các biến view và xử lý dữ liệu
    private ListView lvEmployee;
    private SQLiteHelper dbHelper;
    private ArrayAdapter<Employee> adapter;
    private List<Employee> employeeList;

    public M000EmployeeListFragment() {
        // Constructor rỗng bắt buộc
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // 1. Gắn giao diện layout vào Fragment
        View view = inflater.inflate(R.layout.m000_employee_list_fragment, container, false);

        // 2. Ánh xạ ListView từ giao diện (ID này phải khớp với file xml của bạn)
        lvEmployee = view.findViewById(R.id.lv_employee);

        // 3. Khởi tạo Database và các xử lý quan trọng
        initDatabase();

        // 4. Hiển thị dữ liệu lên màn hình
        loadEmployeeList();

        // 5. Xử lý sự kiện nhấn giữ (Long Click) vào tên nhân viên
        lvEmployee.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                // Lấy ra nhân viên vừa được chọn
                Employee selectedEmp = employeeList.get(position);
                // Hiển thị Dialog chi tiết
                showDetailDialog(selectedEmp);
                return true; // Trả về true để hệ thống biết sự kiện đã được xử lý
            }
        });

        return view;
    }

    // Hàm khởi tạo Database
    private void initDatabase() {
        dbHelper = new SQLiteHelper(getContext());
        // Mở kết nối (Bắt buộc vì bạn viết hàm openDB rời)
        dbHelper.openDB();
        // Tạo bảng và nhập dữ liệu mẫu 6 nhân viên (nếu chưa có)
        dbHelper.createTable();
    }

    // Hàm load danh sách từ SQLite lên ListView
    private void loadEmployeeList() {
        // Lấy toàn bộ danh sách nhân viên từ DB
        employeeList = dbHelper.getAllEmployees();

        // Đưa vào Adapter (sử dụng layout mặc định của Android cho từng dòng)
        // Lưu ý: Layout simple_list_item_1 có chữ màu đen. Nền app của bạn phải sáng màu mới thấy chữ.
        adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, employeeList);

        // Gán adapter vào ListView
        lvEmployee.setAdapter(adapter);
    }

    // Hàm hiển thị Dialog chi tiết và xử lý xóa
    private void showDetailDialog(Employee emp) {
        Dialog dialog = new Dialog(getContext());
        dialog.setContentView(R.layout.dialog_detail); // Sử dụng layout dialog_detail.xml bạn đã tạo

        // Chỉnh kích thước Dialog full chiều ngang màn hình cho đẹp
        if (dialog.getWindow() != null) {
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }

        // Ánh xạ các view trong Dialog
        TextView tvId = dialog.findViewById(R.id.edt_id);
        TextView tvName = dialog.findViewById(R.id.edt_Name);
        TextView tvAge = dialog.findViewById(R.id.edt_age);
        Button btnDelete = dialog.findViewById(R.id.btn_delete);
        Button btnBack = dialog.findViewById(R.id.btn_back);

        // Đổ dữ liệu của nhân viên được chọn lên các TextView
        tvId.setText(emp.getId());
        tvName.setText(emp.getName());
        tvAge.setText(String.valueOf(emp.getAge()));

        // Xử lý nút Xóa
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Gọi hàm xóa trong Database
                dbHelper.deleteEmployee(emp.getId());

                // Thông báo nhỏ
                Toast.makeText(getContext(), "Đã xóa " + emp.getName(), Toast.LENGTH_SHORT).show();

                // Load lại danh sách để cập nhật màn hình chính
                loadEmployeeList();

                // Tắt dialog
                dialog.dismiss();
            }
        });

        // Xử lý nút Trở về
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();
    }

    // Đóng kết nối Database khi Fragment bị hủy để tránh lỗi rò rỉ bộ nhớ
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (dbHelper != null) {
            dbHelper.closeDB();
        }
    }
}