package p012D;

import android.app.Notification;
import android.content.Context;

/* renamed from: D.o */
/* loaded from: classes.dex */
public abstract class AbstractC0154o {
    /* renamed from: a */
    public static Notification.Builder m344a(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    /* renamed from: b */
    public static Notification.Builder m345b(Notification.Builder builder, int i) {
        return builder.setBadgeIconType(i);
    }

    /* renamed from: c */
    public static Notification.Builder m346c(Notification.Builder builder, boolean z2) {
        return builder.setColorized(z2);
    }

    /* renamed from: d */
    public static Notification.Builder m347d(Notification.Builder builder, int i) {
        return builder.setGroupAlertBehavior(i);
    }

    /* renamed from: e */
    public static Notification.Builder m348e(Notification.Builder builder, CharSequence charSequence) {
        return builder.setSettingsText(charSequence);
    }

    /* renamed from: f */
    public static Notification.Builder m349f(Notification.Builder builder, String str) {
        return builder.setShortcutId(str);
    }

    /* renamed from: g */
    public static Notification.Builder m350g(Notification.Builder builder, long j) {
        return builder.setTimeoutAfter(j);
    }
}
