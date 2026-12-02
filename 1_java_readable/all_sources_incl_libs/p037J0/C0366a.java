package p037J0;

import android.widget.CompoundButton;
import android.widget.Toast;
import com.google.android.material.chip.Chip;
import com.jarvis.assistant.p104ui.settings.SettingsFragment;
import com.jarvis.assistant.p104ui.voice.VoiceEnrollmentActivity;

/* renamed from: J0.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0366a implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f1246a;

    /* renamed from: b */
    public final /* synthetic */ Object f1247b;

    public /* synthetic */ C0366a(int i, Object obj) {
        this.f1246a = i;
        this.f1247b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
        Object obj = this.f1247b;
        switch (this.f1246a) {
            case 0:
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = ((Chip) obj).f4163j;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z2);
                    break;
                }
                break;
            case 1:
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                settingsFragment.m3151Q().f1314a.edit().putBoolean("key_silent_execution_mode", z2).apply();
                Toast.makeText(settingsFragment.m3275K(), z2 ? "Silent Execution Mode Enabled" : "Silent Execution Mode Disabled", 0).show();
                break;
            default:
                int i = VoiceEnrollmentActivity.f4775M;
                VoiceEnrollmentActivity voiceEnrollmentActivity = (VoiceEnrollmentActivity) obj;
                voiceEnrollmentActivity.m3154v().f1314a.edit().putBoolean("key_owner_voice_enabled", z2).apply();
                voiceEnrollmentActivity.m3155w();
                break;
        }
    }
}
