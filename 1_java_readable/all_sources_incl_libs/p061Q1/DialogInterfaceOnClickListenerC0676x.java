package p061Q1;

import android.content.DialogInterface;
import android.widget.Toast;
import com.jarvis.assistant.p104ui.home.MainActivity;
import com.jarvis.assistant.p104ui.voice.VoiceEnrollmentActivity;
import p040K2.AbstractC0415l;
import p120h.AbstractActivityC1430i;

/* renamed from: Q1.x */
/* loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0676x implements DialogInterface.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ int f2277b;

    /* renamed from: c */
    public final /* synthetic */ AbstractActivityC1430i f2278c;

    public /* synthetic */ DialogInterfaceOnClickListenerC0676x(AbstractActivityC1430i abstractActivityC1430i, int i) {
        this.f2277b = i;
        this.f2278c = abstractActivityC1430i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        AbstractActivityC1430i abstractActivityC1430i = this.f2278c;
        switch (this.f2277b) {
            case 0:
                int i3 = MainActivity.f4723P;
                ((MainActivity) abstractActivityC1430i).m3132z(2);
                break;
            case 1:
                int i4 = MainActivity.f4723P;
                ((MainActivity) abstractActivityC1430i).finish();
                break;
            case 2:
                int i5 = MainActivity.f4723P;
                AbstractC0415l.m992y0((MainActivity) abstractActivityC1430i);
                break;
            default:
                int i6 = VoiceEnrollmentActivity.f4775M;
                VoiceEnrollmentActivity voiceEnrollmentActivity = (VoiceEnrollmentActivity) abstractActivityC1430i;
                voiceEnrollmentActivity.m3154v().f1314a.edit().remove("key_owner_voice_profile").remove("key_owner_voice_samples").remove("key_owner_voice_sample_count").putBoolean("key_owner_voice_enabled", false).apply();
                voiceEnrollmentActivity.f4779E.clear();
                voiceEnrollmentActivity.f4780F = 0;
                voiceEnrollmentActivity.m3155w();
                Toast.makeText(voiceEnrollmentActivity, "Voice profile cleared", 0).show();
                break;
        }
    }
}
