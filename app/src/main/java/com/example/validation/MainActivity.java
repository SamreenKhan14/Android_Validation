package com.example.validation;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.*;
import android.widget.*;
import android.view.inputmethod.EditorInfo;

public class MainActivity extends AppCompatActivity {
    EditText edtname,edtaddr,edtphn,edtemail;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        edtname=(EditText) findViewById(R.id.edtname);
        edtaddr=(EditText) findViewById(R.id.edtaddr);
        edtemail=(EditText) findViewById(R.id.edtemail);
        edtphn=(EditText) findViewById(R.id.edtphn);
        edtemail.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView textView, int actionId, KeyEvent keyEvent)
            {
                if(EditorInfo.IME_ACTION_DONE==actionId)
                {
                    if(edtname.getText().toString().isEmpty()||edtaddr.getText().toString().isEmpty()||edtphn.getText().toString().isEmpty()||edtemail.getText().toString().isEmpty()){
                        Toast.makeText(getApplicationContext(),"All fields are mandatory!",Toast.LENGTH_LONG).show();
                    }
                    else if(edtphn.getText().toString().length()!=10)
                    {
                        Toast.makeText(getApplicationContext(),"The phone number should be in 10 digits",Toast.LENGTH_LONG).show();
                    }
                    else if((edtemail.getText().toString().indexOf('@')==1)||(edtemail.getText().toString().indexOf('.')==-1))
                    {
                        Toast.makeText(getApplicationContext(),"Enter Valid Email Id", Toast.LENGTH_LONG).show();
                    }
                    else{
                        Toast.makeText(getApplicationContext(),"Your Data has been validated successfully!",Toast.LENGTH_LONG).show();
                    }
                }
                return false;
            }
        });
    }
}