package p055P;

import android.view.VelocityTracker;

/* renamed from: P.v */
/* loaded from: classes.dex */
public abstract class AbstractC0573v {
    /* renamed from: a */
    public static float m1334a(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }

    /* renamed from: b */
    public static float m1335b(VelocityTracker velocityTracker, int i, int i3) {
        return velocityTracker.getAxisVelocity(i, i3);
    }

    /* renamed from: c */
    public static boolean m1336c(VelocityTracker velocityTracker, int i) {
        return velocityTracker.isAxisSupported(i);
    }
}
