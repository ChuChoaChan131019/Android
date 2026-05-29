package com.example.a2314288_sqlite;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.provider.ContactsContract;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;


public class M001RegisterFragment extends Fragment {
    private SQLiteHelper helper;
    private Context mContext;
    private EditText edtEmail, edtPass, edtRePass;
    private ImageView ivBack;
    private TextView tvRegister;
    public M001RegisterFragment(SQLiteHelper helper)
    {
        this.helper = helper;
    }
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context; // Gán context của Activity cho biến mContext
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.m001_frg_register, container, false);
        initView(view);
        Events();
        return view;
    }
    private void initView(View view) {
        edtEmail = view.findViewById(R.id.edt_email);
        edtPass = view.findViewById(R.id.edt_pass);
        edtRePass = view.findViewById(R.id.edt_re_pass);
        ivBack = view.findViewById(R.id.iv_back);
        tvRegister = view.findViewById(R.id.tv_register);
    }
    private void Events(){
        ivBack.setOnClickListener(v->{
            if (getActivity()!=null){
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });
        tvRegister.setOnClickListener(v->{
            String mail = edtEmail.getText().toString();
            String pass = edtPass.getText().toString();
            String repass = edtRePass.getText().toString();
            register(mail, pass, repass);
        });
    }
    private void register(String mail, String pass, String repass){
        if(mail.isEmpty()||pass.isEmpty()||repass.isEmpty()){
            Toast.makeText(mContext, "Empty value", Toast.LENGTH_SHORT).show();
            return;
        }
        if(!pass.equals(repass)) {
            Toast.makeText(mContext, "Password is not match", Toast.LENGTH_SHORT).show();
            return;
        }
        Account account = new Account(mail, pass);
        helper.insert(account);
        SharedPreferences pref =mContext.getSharedPreferences(MainActivity.SAVE_PREF, Context.MODE_PRIVATE);
        String savedPass = pref.getString(mail, null);
        Toast.makeText(mContext,"Successfully",Toast.LENGTH_SHORT).show();
        //quay về login khi đăng kí thành công
        if(getActivity()!=null)
        {
            getActivity().getSupportFragmentManager().popBackStack();
        }

    }

}