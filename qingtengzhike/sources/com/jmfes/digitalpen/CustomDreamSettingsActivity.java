package com.jmfes.digitalpen;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.ToggleButton;

/* loaded from: classes.dex */
public class CustomDreamSettingsActivity extends Activity {

    /* renamed from: com.jmfes.digitalpen.CustomDreamSettingsActivity$a */
    class C2012a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        final /* synthetic */ SharedPreferences f9693a;

        C2012a(SharedPreferences sharedPreferences) {
            this.f9693a = sharedPreferences;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            SharedPreferences.Editor edit = this.f9693a.edit();
            edit.putBoolean("animateDream", z5);
            edit.commit();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dream_settings);
        SharedPreferences sharedPreferences = getSharedPreferences("SampleDreamPrefs", 0);
        boolean z5 = sharedPreferences.getBoolean("animateDream", true);
        ToggleButton toggleButton = (ToggleButton) findViewById(R.id.toggle_animate_button);
        toggleButton.setChecked(z5);
        toggleButton.setOnCheckedChangeListener(new C2012a(sharedPreferences));
    }
}
