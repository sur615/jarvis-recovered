package p012D;

import android.app.Notification;
import android.content.LocusId;

/* renamed from: D.q */
/* loaded from: classes.dex */
public abstract class AbstractC0156q {
    /* renamed from: a */
    public static Notification.Builder m353a(Notification.Builder builder, boolean z2) {
        return builder.setAllowSystemGeneratedContextualActions(z2);
    }

    /* renamed from: b */
    public static Notification.Builder m354b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
        return builder.setBubbleMetadata(bubbleMetadata);
    }

    /* renamed from: c */
    public static Notification.Action.Builder m355c(Notification.Action.Builder builder, boolean z2) {
        return builder.setContextual(z2);
    }

    /* renamed from: d */
    public static Notification.Builder m356d(Notification.Builder builder, Object obj) {
        return builder.setLocusId((LocusId) obj);
    }
}
