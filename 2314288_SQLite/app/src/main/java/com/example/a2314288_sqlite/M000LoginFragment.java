package com.example.a2314288_sqlite;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


public class M000LoginFragment extends Fragment {

    private Context mContext;
    private SQLiteHelper helper;
    private EditText edtEmail, edtPass;
    private TextView tvLogin, tvRegister;


    public M000LoginFragment(SQLiteHelper helper) {
        this.helper = helper;
    }
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context; // Gán context của Activity cho biến mContext
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.m000_frg_login, container, false);
        initViews(view);
        Event();

        return view;
    }
    private void initViews(View view){
        edtEmail = view.findViewById(R.id.edt_email);
        edtPass = view.findViewById(R.id.edt_pass);
        tvLogin = view.findViewById(R.id.tv_login);
        tvRegister = view.findViewById(R.id.tv_register);
    }
    private void Event(){
        tvLogin.setOnClickListener(v->{
            String mail = edtEmail.getText().toString();
            String pass = edtPass.getText().toString();
            login(mail, pass);
        });
        tvRegister.setOnClickListener(v->{
            gotoRegisterScreen();
        });
    }
    private void login(String mail, String pass){
        if(mail.isEmpty()||pass.isEmpty()) {
            Toast.makeText(mContext, "Empty value", Toast.LENGTH_SHORT).show();
            return;
        }
        /*SharedPreferences pref = mContext.getSharedPreferences(MainActivity.SAVE_PREF, Context.MODE_PRIVATE);
        String savedPass = pref.getString(mail, null);
        if (savedPass==null){
            Toast.makeText(mContext, "Email is not existed", Toast.LENGTH_SHORT).show();
            return;
        }
        if(!pass.equals(savedPass)){
            Toast.makeText(mContext, "Password is not correct", Toast.LENGTH_SHORT).show();
            return;
        }*/
        if(helper.login(mail, pass)){
            Toast.makeText(mContext, "Login account successfully", Toast.LENGTH_SHORT).show();
            return;
        }
        else
            Toast.makeText(mContext, "Wrong email or password", Toast.LENGTH_SHORT).show();

    }
    private void gotoRegisterScreen(){
        M001RegisterFragment registerFragment = new M001RegisterFragment(helper);
        if (getActivity() != null) {
            getActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.ln_main, registerFragment)
                    .addToBackStack(null)
                    .commit();
        }

    }

}