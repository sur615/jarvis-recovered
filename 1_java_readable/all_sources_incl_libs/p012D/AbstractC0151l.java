package p012D;

import android.app.Notification;
import android.media.AudioAttributes;
import android.net.Uri;

/* renamed from: D.l */
/* loaded from: classes.dex */
public abstract class AbstractC0151l {
    /* renamed from: a */
    public static Notification.Builder m330a(Notification.Builder builder, String str) {
        return builder.addPerson(str);
    }

    /* renamed from: b */
    public static Notification.Builder m331b(Notification.Builder builder, String str) {
        return builder.setCategory(str);
    }

    /* renamed from: c */
    public static Notification.Builder m332c(Notification.Builder builder, int i) {
        return builder.setColor(i);
    }

    /* renamed from: d */
    public static Notification.Builder m333d(Notification.Builder builder, Notification notification) {
        return builder.setPublicVersion(notification);
    }

    /* renamed from: e */
    public static Notification.Builder m334e(Notification.Builder builder, Uri uri, Object obj) {
        return builder.setSound(uri, (AudioAttributes) obj);
    }

    /* renamed from: f */
    public static Notification.Builder m335f(Notification.Builder builder, int i) {
        return builder.setVisibility(i);
    }
}
