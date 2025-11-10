package com.example.s72137lab2task2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget. RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.AdapterView;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    // 1) Declare view references
    private ImageView imgLogo;
    private EditText edtName;
    private RadioGroup rgGender;
    private RadioButton rbMale, rbFemale;
    private CheckBox cbNewsletter;
    private Switch switchNotify;
    private Spinner spnCountry;
    private Button btnSubmit;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // IMPORTANT

        // 2) Initialize references using findViewByld
        imgLogo = findViewById(R.id.imgLogo);
        edtName = findViewById(R.id.edtName);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        cbNewsletter = findViewById(R.id.cbNewsletter);
        switchNotify = findViewById(R.id.switchNotify);
        spnCountry = findViewById(R.id.spnCountry);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtResult = findViewById(R.id.txtResult);

        // 3) Spinner adapter (from strings.xml)
        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(
                        this, R.array.countries,
                        android.R.layout.simple_spinner_item
                );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnCountry.setAdapter(adapter);

        // Hide spinner initially
        spnCountry.setVisibility(View.GONE);

        // Disable submit initially
        btnSubmit.setEnabled(false);

        // Preset male selected
        rbMale.setChecked(true);
        imgLogo.setImageResource(R.drawable.male_icon); // Replace with your drawable

        // Enable Submit only if name >=3 chars
        edtName.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                btnSubmit.setEnabled(s.length() >= 3);
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        // Show/hide spinner based on checkbox
        cbNewsletter.setOnCheckedChangeListener((buttonView, isChecked) -> {
            spnCountry.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        // Change image when gender selected
        rgGender.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbMale) imgLogo.setImageResource(R.drawable.male_icon);
            else if (checkedId == R.id.rbFemale) imgLogo.setImageResource(R.drawable.female_icon);
        });

        // Change image based on spinner selection
        spnCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String country = parent.getItemAtPosition(position).toString();
                switch (country) {
                    case "Malaysia": imgLogo.setImageResource(R.drawable.malaysia_flag); break;
                    case "Indonesia": imgLogo.setImageResource(R.drawable.indonesia_flag); break;
                    case "Singapore": imgLogo.setImageResource(R.drawable.singapore_flag); break;
                    case "Thailand": imgLogo.setImageResource(R.drawable.thailand_flag); break;
                    case "Brunei": imgLogo.setImageResource(R.drawable.brunei_flag); break;
                    default: imgLogo.setImageResource(R.drawable.ic_logo); break;
                }
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Submit button click
        btnSubmit.setOnClickListener(v -> handleSubmit());
    }

    private void handleSubmit() {
        String name = edtName.getText().toString().trim();

        if (name.isEmpty()) {
            edtName.setError("Name required");
            edtName.requestFocus();
            return;
        }

        int selectedId = rgGender.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, R.string.toast_select_gender, Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selectedGender = findViewById(selectedId);
        String gender = selectedGender.getText().toString();

        boolean wantsNewsletter = cbNewsletter.isChecked();
        boolean notifyEnabled = switchNotify.isChecked();
        String country = wantsNewsletter ? spnCountry.getSelectedItem().toString() : "N/A";

        String summary = "Name: " + name +
                "\nGender: " + gender +
                "\nCountry: " + country +
                "\nNewsletter: " + (wantsNewsletter ? "Yes" : "No") +
                "\nNotifications: " + (notifyEnabled ? "On" : "Off");

        txtResult.setText(summary);
        Toast.makeText(this, R.string.toast_submitted, Toast.LENGTH_SHORT).show();
    }
}