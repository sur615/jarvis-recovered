package p012D;

import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.drawable.Icon;

/* renamed from: D.m */
/* loaded from: classes.dex */
public abstract class AbstractC0152m {
    /* renamed from: a */
    public static Notification.Action.Builder m336a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
        return new Notification.Action.Builder(icon, charSequence, pendingIntent);
    }

    /* renamed from: b */
    public static Notification.Builder m337b(Notification.Builder builder, Icon icon) {
        return builder.setLargeIcon(icon);
    }

    /* renamed from: c */
    public static Notification.Builder m338c(Notification.Builder builder, Object obj) {
        return builder.setSmallIcon((Icon) obj);
    }
}
