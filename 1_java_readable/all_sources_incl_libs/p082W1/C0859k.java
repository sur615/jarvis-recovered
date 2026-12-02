package p082W1;

import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import p133k2.InterfaceC1517a;

/* renamed from: W1.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C0859k implements InterfaceC1517a {

    /* renamed from: b */
    public final /* synthetic */ int f2803b;

    /* renamed from: c */
    public final /* synthetic */ JarvisAccessibilityService f2804c;

    public /* synthetic */ C0859k(JarvisAccessibilityService jarvisAccessibilityService, int i) {
        this.f2803b = i;
        this.f2804c = jarvisAccessibilityService;
    }

    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        switch (this.f2803b) {
            case 0:
                return Boolean.valueOf(this.f2804c.m3040N("down", "medium"));
            default:
                return Boolean.valueOf(this.f2804c.m3040N("down", "large"));
        }
    }
}
