package p061Q1;

import android.widget.Toast;
import com.jarvis.assistant.p104ui.voice.VoiceEnrollmentActivity;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import p043L1.C0438i;
import p105d.InterfaceC1321b;

/* renamed from: Q1.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C0654b implements InterfaceC1321b {

    /* renamed from: a */
    public final /* synthetic */ int f2224a;

    /* renamed from: b */
    public final /* synthetic */ Object f2225b;

    public /* synthetic */ C0654b(int i, Object obj) {
        this.f2224a = i;
        this.f2225b = obj;
    }

    @Override // p105d.InterfaceC1321b
    /* renamed from: a */
    public void mo1433a(Object obj) {
        Object obj2 = this.f2225b;
        switch (this.f2224a) {
            case 0:
                Map map = (Map) obj;
                AbstractC1547i.m3505e("permissions", map);
                Object obj3 = map.get("android.permission.ACCESS_FINE_LOCATION");
                Boolean bool = Boolean.TRUE;
                boolean m3501a = AbstractC1547i.m3501a(obj3, bool);
                boolean m3501a2 = AbstractC1547i.m3501a(map.get("android.permission.ACCESS_COARSE_LOCATION"), bool);
                C0674v c0674v = (C0674v) obj2;
                if (!m3501a && !m3501a2) {
                    C0438i c0438i = c0674v.f2263V;
                    AbstractC1547i.m3502b(c0438i);
                    c0438i.f1651w.setText("Location Permission Needed");
                    C0438i c0438i2 = c0674v.f2263V;
                    AbstractC1547i.m3502b(c0438i2);
                    c0438i2.f1652x.setText("Tap here to grant location for accurate weather");
                    break;
                } else {
                    c0674v.m1439R();
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i = VoiceEnrollmentActivity.f4775M;
                if (!booleanValue) {
                    Toast.makeText((VoiceEnrollmentActivity) obj2, "Microphone permission required for voice enrollment", 1).show();
                    break;
                }
                break;
        }
    }
}
