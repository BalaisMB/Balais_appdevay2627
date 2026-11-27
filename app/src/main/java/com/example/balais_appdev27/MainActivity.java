package com.example.balais_appdev27;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.balais_appdev27.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_STATION_CODE = "extra_station_code";
    public static final String EXTRA_STATUS = "extra_status";
    public static final String EXTRA_ISSUE_NOTE = "extra_issue_note";

    private static final String[] STATION_CODES = {"PC-07", "PC-08", "PC-09"};
    private static final String[] STATION_SPECS = {
            "PC-07 - Android Studio SDK",
            "PC-08 - Android Studio + JDK 17",
            "PC-09 - Android Studio + AVD"
    };
    private static final String[] DEFAULT_STATUSES = {
            "Needs Check",
            "Ready",
            "Issue Logged"
    };
    private static final String[] DEFAULT_NOTES = {
            "Emulator slow to boot",
            "All SDK tools verified",
            "USB cable loose on hub"
    };

    private ActivityMainBinding binding;
    private int currentStationIndex = 0;
    private String currentCode = STATION_CODES[0];
    private String currentStatus = DEFAULT_STATUSES[0];
    private String currentNote = DEFAULT_NOTES[0];

    private final ActivityResultLauncher<Intent> detailLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            String updatedStatus = result.getData().getStringExtra(EXTRA_STATUS);
                            String updatedNote = result.getData().getStringExtra(EXTRA_ISSUE_NOTE);

                            if (updatedStatus != null) {
                                currentStatus = updatedStatus;
                            }
                            if (updatedNote != null) {
                                currentNote = updatedNote;
                            }

                            refreshStationUi();
                            Toast.makeText(
                                    this,
                                    "Updated " + currentCode + " -> " + currentStatus,
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        refreshStationUi();

        binding.btnSwitchStation.setOnClickListener(v -> {
            currentStationIndex = (currentStationIndex + 1) % STATION_CODES.length;
            currentCode = STATION_CODES[currentStationIndex];
            currentStatus = DEFAULT_STATUSES[currentStationIndex];
            currentNote = DEFAULT_NOTES[currentStationIndex];
            refreshStationUi();
        });

        binding.btnInspect.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, StationDetailActivity.class);
            intent.putExtra(EXTRA_STATION_CODE, currentCode);
            intent.putExtra(EXTRA_STATUS, currentStatus);
            intent.putExtra(EXTRA_ISSUE_NOTE, currentNote);
            detailLauncher.launch(intent);
        });

        binding.btnShareStatus.setOnClickListener(v -> {
            String shareText = "Station: " + currentCode + "\n"
                    + "Status: " + currentStatus + "\n"
                    + "Note: " + currentNote;

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Workstation Readiness - " + currentCode);
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

            startActivity(Intent.createChooser(shareIntent, "Share Status via"));
        });

        binding.btnLabSupport.setOnClickListener(v -> {
            Intent dialIntent = new Intent(Intent.ACTION_DIAL);
            dialIntent.setData(Uri.parse("tel:0281234567"));
            startActivity(dialIntent);
        });
    }

    private void refreshStationUi() {
        binding.tvStationTitle.setText(STATION_SPECS[currentStationIndex]);
        binding.tvStationStatus.setText(currentStatus);
        binding.tvStationSpec.setText("Note: " + currentNote);
    }

    public static class StationDetailActivity {
    }
}