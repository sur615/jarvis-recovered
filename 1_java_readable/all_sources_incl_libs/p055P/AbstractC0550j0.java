package p055P;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* renamed from: P.j0 */
/* loaded from: classes.dex */
public abstract class AbstractC0550j0 {

    /* renamed from: a */
    public static final Field f1974a;

    /* renamed from: b */
    public static final Field f1975b;

    /* renamed from: c */
    public static final Field f1976c;

    /* renamed from: d */
    public static final boolean f1977d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f1974a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f1975b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f1976c = declaredField3;
            declaredField3.setAccessible(true);
            f1977d = true;
        } catch (ReflectiveOperationException e) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
        }
    }
}
