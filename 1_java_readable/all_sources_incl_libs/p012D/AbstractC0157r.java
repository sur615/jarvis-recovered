package p012D;

import android.app.Notification;

/* renamed from: D.r */
/* loaded from: classes.dex */
public abstract class AbstractC0157r {
    /* renamed from: a */
    public static Notification.Action.Builder m357a(Notification.Action.Builder builder, boolean z2) {
        return builder.setAuthenticationRequired(z2);
    }

    /* renamed from: b */
    public static Notification.Builder m358b(Notification.Builder builder, int i) {
        return builder.setForegroundServiceBehavior(i);
    }
}
