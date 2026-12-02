package p002A1;

import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import p075U0.C0752e;
import p163s2.AbstractC2049j;

/* renamed from: A1.c */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0006c implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f16b;

    /* renamed from: c */
    public final /* synthetic */ JarvisAccessibilityService f17c;

    public /* synthetic */ RunnableC0006c(JarvisAccessibilityService jarvisAccessibilityService, int i) {
        this.f16b = i;
        this.f17c = jarvisAccessibilityService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JarvisAccessibilityService jarvisAccessibilityService = this.f17c;
        switch (this.f16b) {
            case 0:
                C0752e c0752e = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3041O(1);
                break;
            case 1:
                C0752e c0752e2 = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3043Q(1);
                break;
            case 2:
                C0752e c0752e3 = JarvisAccessibilityService.f4595v;
                AccessibilityNodeInfo m3034D = jarvisAccessibilityService.m3034D();
                if (m3034D != null) {
                    String m3014F = JarvisAccessibilityService.m3014F(m3034D);
                    if (m3014F == null || AbstractC2049j.m4286Q0(m3014F)) {
                        Log.i("JarvisAccessibility", "Verified: WhatsApp entry field is clear. Disarming send.");
                        jarvisAccessibilityService.f4601c = false;
                        jarvisAccessibilityService.f4602d = null;
                        break;
                    }
                }
                break;
            case 3:
                C0752e c0752e4 = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3045S(1);
                break;
            case 4:
                C0752e c0752e5 = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3046T(1);
                break;
            case 5:
                C0752e c0752e6 = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3044R(1);
                break;
            default:
                C0752e c0752e7 = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3042P(1);
                break;
        }
    }
}
