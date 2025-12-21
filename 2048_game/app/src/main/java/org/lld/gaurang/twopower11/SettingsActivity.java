package org.lld.gaurang.twopower11;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    private Spinner targetNumberSpinner;
    private Switch randomPowerSwitch;
    private Button saveButton;
    private SharedPreferences sharedPreferences;

    public static final String PREFS_NAME = "Game2048Prefs";
    public static final String KEY_TARGET_NUMBER = "target_number";
    public static final String KEY_RANDOM_POWER = "random_power_enabled";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // Set up action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Settings");
        }

        // Initialize views
        targetNumberSpinner = findViewById(R.id.target_number_spinner);
        randomPowerSwitch = findViewById(R.id.random_power_switch);
        saveButton = findViewById(R.id.save_button);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // Set up target number spinner
        String[] targetNumbers = {"512", "1024", "2048", "4096", "8192", "16384"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.spinner_item,
                targetNumbers
        );
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        targetNumberSpinner.setAdapter(adapter);
        
        // Set dropdown width to match spinner width
        targetNumberSpinner.post(() -> {
            try {
                java.lang.reflect.Field popup = android.widget.Spinner.class.getDeclaredField("mPopup");
                popup.setAccessible(true);
                android.widget.ListPopupWindow popupWindow = (android.widget.ListPopupWindow) popup.get(targetNumberSpinner);
                if (popupWindow != null) {
                    popupWindow.setWidth(targetNumberSpinner.getWidth());
                    popupWindow.setHeight(android.widget.ListPopupWindow.WRAP_CONTENT);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // Load saved preferences
        loadPreferences();

        // Save button click listener
        saveButton.setOnClickListener(v -> savePreferences());
    }

    private void loadPreferences() {
        // Load target number (default 2048)
        int targetNumber = sharedPreferences.getInt(KEY_TARGET_NUMBER, 2048);
        String targetStr = String.valueOf(targetNumber);
        
        // Set spinner selection
        ArrayAdapter<String> adapter = (ArrayAdapter<String>) targetNumberSpinner.getAdapter();
        int position = adapter.getPosition(targetStr);
        if (position >= 0) {
            targetNumberSpinner.setSelection(position);
        }

        // Load random power setting (default false)
        boolean randomPowerEnabled = sharedPreferences.getBoolean(KEY_RANDOM_POWER, false);
        randomPowerSwitch.setChecked(randomPowerEnabled);
    }

    private void savePreferences() {
        // Get selected target number
        String targetStr = targetNumberSpinner.getSelectedItem().toString();
        int targetNumber = Integer.parseInt(targetStr);

        // Get random power switch state
        boolean randomPowerEnabled = randomPowerSwitch.isChecked();

        // Save to SharedPreferences
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(KEY_TARGET_NUMBER, targetNumber);
        editor.putBoolean(KEY_RANDOM_POWER, randomPowerEnabled);
        editor.apply();

        Toast.makeText(this, "Settings saved! New game started.", Toast.LENGTH_SHORT).show();
        
        // Send result back to MainActivity to restart the game
        setResult(RESULT_OK);
        finish(); // Close settings activity
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
