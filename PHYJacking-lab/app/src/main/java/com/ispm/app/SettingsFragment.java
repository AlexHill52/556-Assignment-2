package com.ispm.app;

import android.os.Bundle;

import androidx.preference.PreferenceFragmentCompat;

public class SettingsFragment extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        ((SettingsActivity) getActivity()).getSupportActionBar().setTitle("Settings");
        setPreferencesFromResource(R.xml.root_preferences, rootKey);
    }
}