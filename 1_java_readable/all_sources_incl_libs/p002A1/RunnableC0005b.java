package p002A1;

import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import p075U0.C0752e;

/* renamed from: A1.b */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0005b implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f13b;

    /* renamed from: c */
    public final /* synthetic */ JarvisAccessibilityService f14c;

    /* renamed from: d */
    public final /* synthetic */ int f15d;

    public /* synthetic */ RunnableC0005b(JarvisAccessibilityService jarvisAccessibilityService, int i, int i3) {
        this.f13b = i3;
        this.f14c = jarvisAccessibilityService;
        this.f15d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JarvisAccessibilityService jarvisAccessibilityService = this.f14c;
        int i = this.f15d;
        switch (this.f13b) {
            case 0:
                C0752e c0752e = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3044R(i + 1);
                break;
            case 1:
                C0752e c0752e2 = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3046T(i + 1);
                break;
            case 2:
                C0752e c0752e3 = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3043Q(i + 1);
                break;
            case 3:
                C0752e c0752e4 = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3041O(i + 1);
                break;
            case 4:
                C0752e c0752e5 = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3042P(i + 1);
                break;
            default:
                C0752e c0752e6 = JarvisAccessibilityService.f4595v;
                jarvisAccessibilityService.m3045S(i + 1);
                break;
        }
    }
}
