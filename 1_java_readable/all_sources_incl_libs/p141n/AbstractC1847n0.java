package p141n;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* renamed from: n.n0 */
/* loaded from: classes.dex */
public abstract class AbstractC1847n0 {

    /* renamed from: a */
    public static final Method f6393a;

    /* renamed from: b */
    public static final Method f6394b;

    /* renamed from: c */
    public static final Method f6395c;

    /* renamed from: d */
    public static final boolean f6396d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
            f6393a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f6394b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            f6395c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f6396d = true;
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
}
