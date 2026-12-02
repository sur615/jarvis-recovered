package p096b;

import android.window.BackEvent;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: b.a */
/* loaded from: classes.dex */
public final class C1106a {

    /* renamed from: a */
    public static final C1106a f3834a = new C1106a();

    /* renamed from: a */
    public final BackEvent m2455a(float f3, float f4, float f5, int i) {
        return new BackEvent(f3, f4, f5, i);
    }

    /* renamed from: b */
    public final float m2456b(BackEvent backEvent) {
        AbstractC1547i.m3505e("backEvent", backEvent);
        return backEvent.getProgress();
    }

    /* renamed from: c */
    public final int m2457c(BackEvent backEvent) {
        AbstractC1547i.m3505e("backEvent", backEvent);
        return backEvent.getSwipeEdge();
    }

    /* renamed from: d */
    public final float m2458d(BackEvent backEvent) {
        AbstractC1547i.m3505e("backEvent", backEvent);
        return backEvent.getTouchX();
    }

    /* renamed from: e */
    public final float m2459e(BackEvent backEvent) {
        AbstractC1547i.m3505e("backEvent", backEvent);
        return backEvent.getTouchY();
    }
}
