package p041L;

import android.os.Bundle;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;

/* renamed from: L.b */
/* loaded from: classes.dex */
public abstract class AbstractC0419b {
    /* renamed from: a */
    public static <T> T m1011a(Bundle bundle, String str, Class<T> cls) {
        return (T) bundle.getParcelable(str, cls);
    }

    /* renamed from: b */
    public static <T> T[] m1012b(Bundle bundle, String str, Class<T> cls) {
        return (T[]) bundle.getParcelableArray(str, cls);
    }

    /* renamed from: c */
    public static <T> ArrayList<T> m1013c(Bundle bundle, String str, Class<? extends T> cls) {
        return bundle.getParcelableArrayList(str, cls);
    }

    /* renamed from: d */
    public static <T extends Serializable> T m1014d(Bundle bundle, String str, Class<T> cls) {
        return (T) bundle.getSerializable(str, cls);
    }

    /* renamed from: e */
    public static <T> SparseArray<T> m1015e(Bundle bundle, String str, Class<? extends T> cls) {
        return bundle.getSparseParcelableArray(str, cls);
    }
}
