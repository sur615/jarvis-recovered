package p073T1;

import android.widget.RadioGroup;
import android.widget.Toast;
import com.jarvis.assistant.R;
import com.jarvis.assistant.p104ui.settings.OverlayAvatarActivity;
import com.jarvis.assistant.p104ui.voice.VoiceEnrollmentActivity;
import p120h.AbstractActivityC1430i;

/* renamed from: T1.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C0737e implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f2439a;

    /* renamed from: b */
    public final /* synthetic */ AbstractActivityC1430i f2440b;

    public /* synthetic */ C0737e(AbstractActivityC1430i abstractActivityC1430i, int i) {
        this.f2439a = i;
        this.f2440b = abstractActivityC1430i;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i) {
        AbstractActivityC1430i abstractActivityC1430i = this.f2440b;
        switch (this.f2439a) {
            case 0:
                int i3 = OverlayAvatarActivity.f4763E;
                ((OverlayAvatarActivity) abstractActivityC1430i).getClass();
                OverlayAvatarActivity.m3144x().f1314a.edit().putString("key_task_overlay_mode", (i == R.id.rbOverlayWorking ? "working" : "always").equals("working") ? "working" : "always").apply();
                break;
            default:
                int i4 = VoiceEnrollmentActivity.f4775M;
                VoiceEnrollmentActivity voiceEnrollmentActivity = (VoiceEnrollmentActivity) abstractActivityC1430i;
                if (i == R.id.rbStrict) {
                    voiceEnrollmentActivity.m3154v().f1314a.edit().putFloat("key_owner_voice_threshold", 0.62f).apply();
                } else if (i == R.id.rbBalanced) {
                    voiceEnrollmentActivity.m3154v().f1314a.edit().putFloat("key_owner_voice_threshold", 0.7f).apply();
                } else if (i == R.id.rbRelaxed) {
                    voiceEnrollmentActivity.m3154v().f1314a.edit().putFloat("key_owner_voice_threshold", 0.78f).apply();
                }
                Toast.makeText(voiceEnrollmentActivity, "Sensitivity updated", 0).show();
                break;
        }
    }
}
