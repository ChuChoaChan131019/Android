package com.example.vnedudluctk472314288;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private TextView tvCashBalance, tvBankBalance;
    private EditText edtAmount, edtDate;
    private Spinner spnAccount, spnCategory;
    private Button btnSave;
    private RecyclerView rvHistory;
    private TransactionDAO transactionDAO;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        initView();
        initData();
        initEvent();
        loadSpinners();
        updateBalanceDisplay();

    }
    private void initView()
    {
        tvCashBalance = findViewById(R.id.tvCashBalance);
        tvBankBalance=findViewById(R.id.tvBankBalance);
        edtAmount=findViewById(R.id.edtAmount);
        edtDate=findViewById(R.id.edtDate);
        spnAccount=findViewById(R.id.spnAccount);
        spnCategory=findViewById(R.id.spnCategory);
        btnSave=findViewById(R.id.btnSave);
        rvHistory=findViewById(R.id.rvHistory);
    }
    private void initData() {
        transactionDAO = new TransactionDAO(this);
    }
    private void initEvent()
    {
        edtDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                java.util.Calendar c = java.util.Calendar.getInstance();
                int year = c.get(java.util.Calendar.YEAR);
                int month = c.get(java.util.Calendar.MONTH);
                int day = c.get(java.util.Calendar.DAY_OF_MONTH);

                android.app.DatePickerDialog datePicker = new android.app.DatePickerDialog(MainActivity.this,
                        (view, y, m, d) -> {
                            // Định dạng ngày thành DD/MM/YYYY
                            String formattedDate = String.format("%02d/%02d/%d", d, m + 1, y);
                            edtDate.setText(formattedDate);
                        }, year, month, day);
                datePicker.show();
            }

        });
        btnSave.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                String amountStr = edtAmount.getText().toString();
                String date = edtDate.getText().toString();
                double amount = Double.parseDouble(amountStr);
                Account selectedAcc = (Account) spnAccount.getSelectedItem();
                Category selectedCat = (Category) spnCategory.getSelectedItem();
                Transaction trans = new Transaction();
                trans.setAmount(amount);
                trans.setDate(date);
                trans.setAccId(selectedAcc.getId());
                trans.setCatId(selectedCat.getId());
                boolean success = transactionDAO.addTransaction(trans, selectedCat.getType());

                if (success) {
                    updateBalanceDisplay();
                    edtAmount.setText("");
                    edtDate.setText("");
                }
            }
        });
    }
    private void loadSpinners() {
        List<Account> accounts = transactionDAO.getAllAccounts();
        ArrayAdapter<Account> accAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, accounts);
        accAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnAccount.setAdapter(accAdapter);

        List<Category> categories = transactionDAO.getAllCategories();
        ArrayAdapter<Category> catAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnCategory.setAdapter(catAdapter);
    }
    private void updateBalanceDisplay() {
        List<Account> accounts = transactionDAO.getAllAccounts();
        for (Account acc : accounts) {
            if (acc.getAccName().equals("Tiền mặt")) {
                tvCashBalance.setText(String.format("%,.0fđ", acc.getBalance()));
            } else if (acc.getAccName().equals("Ngân hàng")) {
                tvBankBalance.setText(String.format("%,.0fđ", acc.getBalance()));
            }
        }
    }


}