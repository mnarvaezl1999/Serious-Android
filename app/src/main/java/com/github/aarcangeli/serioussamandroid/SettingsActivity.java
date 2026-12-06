package com.github.aarcangeli.serioussamandroid;

import android.os.Bundle;
import android.content.Intent;
import com.github.aarcangeli.serioussamandroid.input.ControllerMonitorActivity;
import android.preference.CheckBoxPreference;
import android.preference.Preference;
import android.preference.PreferenceActivity;
import android.preference.PreferenceFragment;

public class SettingsActivity extends PreferenceActivity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		getFragmentManager().beginTransaction().replace(android.R.id.content, new MyPreferenceFragment()).commit();
	}

	public static class MyPreferenceFragment extends PreferenceFragment {
		@Override
		public void onCreate(final Bundle savedInstanceState) {
			super.onCreate(savedInstanceState);
			addPreferencesFromResource(R.xml.preferences);

			Preference monitor = new Preference(getActivity());
			monitor.setTitle(R.string.input_monitor_title);
			monitor.setSummary(R.string.input_monitor_summary);
			monitor.setOrder(-100);
			monitor.setOnPreferenceClickListener(preference -> {
				startActivity(new Intent(getActivity(), ControllerMonitorActivity.class));
				return true;
			});
			getPreferenceScreen().addPreference(monitor);

			final CheckBoxPreference useGyroscope = (CheckBoxPreference) findPreference("use_gyroscope");
			final Preference gyroSensibility = findPreference("gyro_sensibility");
			final CheckBoxPreference useAimAssist = (CheckBoxPreference) findPreference("useAimAssist");
			final Preference autoAimSens = findPreference("autoAimSens");
			final CheckBoxPreference useVolumeKeys = (CheckBoxPreference) findPreference("useVolumeKeys");
			final Preference volumeUpAction = findPreference("volumeUpAction");
			final Preference volumeDownAction = findPreference("volumeDownAction");
			
			if (useGyroscope != null && gyroSensibility != null) {
				gyroSensibility.setEnabled(useGyroscope.isChecked());
				useGyroscope.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() {
					@Override
					public boolean onPreferenceChange(Preference preference, Object newValue) {
						gyroSensibility.setEnabled((Boolean) newValue);
						return true;
					}
				});
			}
			
			if (useAimAssist != null && autoAimSens != null) {
				autoAimSens.setEnabled(useAimAssist.isChecked());
				useAimAssist.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() {
					@Override
					public boolean onPreferenceChange(Preference preference, Object newValue) {
						autoAimSens.setEnabled((Boolean) newValue);
						return true;
					}
				});
			}
			
			if (useVolumeKeys != null) {
				volumeUpAction.setEnabled(useVolumeKeys.isChecked());
				volumeDownAction.setEnabled(useVolumeKeys.isChecked());
				useVolumeKeys.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() {
					@Override
					public boolean onPreferenceChange(Preference preference, Object newValue) {
						volumeUpAction.setEnabled((Boolean) newValue);
						volumeDownAction.setEnabled((Boolean) newValue);
						return true;
					}
				});
			}
		}
	}
}
