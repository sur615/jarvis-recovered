package p016E;

import android.content.Context;

/* renamed from: E.b */
/* loaded from: classes.dex */
public abstract class AbstractC0172b {
    /* renamed from: a */
    public static int m393a(Context context, int i) {
        return context.getColor(i);
    }

    /* renamed from: b */
    public static <T> T m394b(Context context, Class<T> cls) {
        return (T) context.getSystemService(cls);
    }

    /* renamed from: c */
    public static String m395c(Context context, Class<?> cls) {
        return context.getSystemServiceName(cls);
    }
}
