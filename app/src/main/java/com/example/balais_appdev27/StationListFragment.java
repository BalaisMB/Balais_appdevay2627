package com.example.balais_appdev27;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.balais_appdev27.databinding.FragmentStationListBinding;

import java.util.ArrayList;
import java.util.List;

public class StationListFragment extends Fragment {

    private static final int FILTER_ALL = 0;
    private static final int FILTER_NEEDS_CHECK = 1;
    private static final int FILTER_ISSUES = 2;

    private FragmentStationListBinding binding;
    private StationAdapter adapter;
    private final List<WorkStation> masterList = new ArrayList<>();
    private int currentFilter = FILTER_ALL;

    private final ActivityResultLauncher<Intent> detailLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() != Activity.RESULT_OK || result.getData() == null) {
                    return;
                }

                Intent data = result.getData();
                String id = data.getStringExtra(StationDetailActivity.EXTRA_STATION_ID);
                String newStatus = data.getStringExtra(StationDetailActivity.EXTRA_STATUS);
                String newNote = data.getStringExtra(StationDetailActivity.EXTRA_ISSUE_NOTE);

                if (id != null) {
                    for (WorkStation w : masterList) {
                        if (w != null && id.equals(w.getId())) {
                            if (newStatus != null) {
                                w.setStatus(newStatus);
                            }
                            if (newNote != null) {
                                w.setIssueNote(newNote);
                            }
                            break;
                        }
                    }
                }

                applyCurrentFilter();

                if (newStatus != null && isAdded()) {
                    Toast.makeText(requireContext(), "Inspection saved: " + newStatus,
                            Toast.LENGTH_SHORT).show();
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentStationListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (masterList.isEmpty()) {
            seedSampleStations();
        }

        adapter = new StationAdapter(station -> {
            if (station == null) {
                return;
            }
            Intent intent = new Intent(requireContext(), StationDetailActivity.class);
            intent.putExtra(StationDetailActivity.EXTRA_STATION_ID, station.getId());
            intent.putExtra(StationDetailActivity.EXTRA_STATION_CODE, station.getStationCode());
            intent.putExtra(StationDetailActivity.EXTRA_LAB_ROOM, station.getLabRoom());
            intent.putExtra(StationDetailActivity.EXTRA_STATUS, station.getStatus());
            intent.putExtra(StationDetailActivity.EXTRA_ISSUE_NOTE, station.getIssueNote());
            detailLauncher.launch(intent);
        });

        binding.rvStations.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvStations.setAdapter(adapter);

        binding.btnFilterAll.setOnClickListener(v -> {
            currentFilter = FILTER_ALL;
            applyCurrentFilter();
        });

        binding.btnFilterNeedsCheck.setOnClickListener(v -> {
            currentFilter = FILTER_NEEDS_CHECK;
            applyCurrentFilter();
        });

        binding.btnFilterIssue.setOnClickListener(v -> {
            currentFilter = FILTER_ISSUES;
            applyCurrentFilter();
        });

        applyCurrentFilter();
    }

    private void applyCurrentFilter() {
        if (binding == null || adapter == null) {
            return;
        }

        if (currentFilter == FILTER_ALL) {
            adapter.setItems(masterList);
            return;
        }

        List<WorkStation> filtered = new ArrayList<>();
        for (WorkStation w : masterList) {
            if (w == null) {
                continue;
            }
            String status = w.getStatus();
            if (currentFilter == FILTER_NEEDS_CHECK && "Needs Check".equalsIgnoreCase(status)) {
                filtered.add(w);
            } else if (currentFilter == FILTER_ISSUES && "Issue Logged".equalsIgnoreCase(status)) {
                filtered.add(w);
            }
        }
        adapter.setItems(filtered);
    }

    private void seedSampleStations() {
        masterList.clear();
        masterList.add(new WorkStation("1", "PC-01", "ComLab 1", "Ready", "OK"));
        masterList.add(new WorkStation("2", "PC-02", "ComLab 1", "Needs Check", "Monitor flicker"));
        masterList.add(new WorkStation("3", "PC-03", "ComLab 2", "Issue Logged", "ADB unauthorized"));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}