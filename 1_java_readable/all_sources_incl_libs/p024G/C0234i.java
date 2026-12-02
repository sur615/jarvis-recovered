package p024G;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: G.i */
/* loaded from: classes.dex */
public final class C0234i extends C0233h {
    @Override // p024G.C0233h
    /* renamed from: N0 */
    public final Typeface mo561N0(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f835c, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f841i.invoke(null, newInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p024G.C0233h
    /* renamed from: T0 */
    public final Method mo565T0(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
