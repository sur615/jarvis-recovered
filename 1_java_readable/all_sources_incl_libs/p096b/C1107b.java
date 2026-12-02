package p096b;

import android.window.BackEvent;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: b.b */
/* loaded from: classes.dex */
public final class C1107b {

    /* renamed from: a */
    public final float f3835a;

    /* renamed from: b */
    public final float f3836b;

    /* renamed from: c */
    public final float f3837c;

    /* renamed from: d */
    public final int f3838d;

    public C1107b(BackEvent backEvent) {
        AbstractC1547i.m3505e("backEvent", backEvent);
        C1106a c1106a = C1106a.f3834a;
        float m2458d = c1106a.m2458d(backEvent);
        float m2459e = c1106a.m2459e(backEvent);
        float m2456b = c1106a.m2456b(backEvent);
        int m2457c = c1106a.m2457c(backEvent);
        this.f3835a = m2458d;
        this.f3836b = m2459e;
        this.f3837c = m2456b;
        this.f3838d = m2457c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f3835a + ", touchY=" + this.f3836b + ", progress=" + this.f3837c + ", swipeEdge=" + this.f3838d + '}';
    }
}
