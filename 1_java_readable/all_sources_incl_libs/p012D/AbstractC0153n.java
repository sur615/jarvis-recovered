package p012D;

import android.app.Notification;
import android.widget.RemoteViews;

/* renamed from: D.n */
/* loaded from: classes.dex */
public abstract class AbstractC0153n {
    /* renamed from: a */
    public static Notification.Action.Builder m339a(Notification.Action.Builder builder, boolean z2) {
        return builder.setAllowGeneratedReplies(z2);
    }

    /* renamed from: b */
    public static Notification.Builder m340b(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomBigContentView(remoteViews);
    }

    /* renamed from: c */
    public static Notification.Builder m341c(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomContentView(remoteViews);
    }

    /* renamed from: d */
    public static Notification.Builder m342d(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomHeadsUpContentView(remoteViews);
    }

    /* renamed from: e */
    public static Notification.Builder m343e(Notification.Builder builder, CharSequence[] charSequenceArr) {
        return builder.setRemoteInputHistory(charSequenceArr);
    }
}
