package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0930j;
import p092a.AbstractC0979a;

/* renamed from: androidx.lifecycle.c0 */
/* loaded from: classes.dex */
public abstract class AbstractC1030c0 {

    /* renamed from: a */
    public static final List f3640a = AbstractC0930j.m1931g0(Application.class, C1020V.class);

    /* renamed from: b */
    public static final List f3641b = AbstractC0979a.m2020C(C1020V.class);

    /* renamed from: a */
    public static final Constructor m2224a(Class cls, List list) {
        AbstractC1547i.m3505e("signature", list);
        Constructor<?>[] constructors = cls.getConstructors();
        AbstractC1547i.m3504d("modelClass.constructors", constructors);
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            AbstractC1547i.m3504d("constructor.parameterTypes", parameterTypes);
            List m1907c0 = AbstractC0928h.m1907c0(parameterTypes);
            if (list.equals(m1907c0)) {
                return constructor;
            }
            if (list.size() == m1907c0.size() && m1907c0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final AbstractC1032d0 m2225b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (AbstractC1032d0) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e3) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e4.getCause());
        }
    }
}
