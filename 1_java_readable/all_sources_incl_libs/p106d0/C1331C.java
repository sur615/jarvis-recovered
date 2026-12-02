package p106d0;

import java.lang.reflect.InvocationTargetException;
import p010C1.AbstractC0087a;
import p085X1.C0906b;
import p161s.C2021k;

/* renamed from: d0.C */
/* loaded from: classes.dex */
public final class C1331C {

    /* renamed from: b */
    public static final C2021k f4814b = new C2021k();

    /* renamed from: a */
    public final /* synthetic */ C1337I f4815a;

    public C1331C(C1337I c1337i) {
        this.f4815a = c1337i;
    }

    /* renamed from: b */
    public static Class m3162b(String str, ClassLoader classLoader) {
        C2021k c2021k = f4814b;
        C2021k c2021k2 = (C2021k) c2021k.getOrDefault(classLoader, null);
        if (c2021k2 == null) {
            c2021k2 = new C2021k();
            c2021k.put(classLoader, c2021k2);
        }
        Class cls = (Class) c2021k2.getOrDefault(str, null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c2021k2.put(str, cls2);
        return cls2;
    }

    /* renamed from: c */
    public static Class m3163c(String str, ClassLoader classLoader) {
        try {
            return m3162b(str, classLoader);
        } catch (ClassCastException e) {
            throw new C0906b(AbstractC0087a.m241n("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e3) {
            throw new C0906b(AbstractC0087a.m241n("Unable to instantiate fragment ", str, ": make sure class name exists"), e3);
        }
    }

    /* renamed from: a */
    public final AbstractComponentCallbacksC1369t m3164a(String str) {
        try {
            return (AbstractComponentCallbacksC1369t) m3163c(str, this.f4815a.f4854t.f5061h.getClassLoader()).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new C0906b(AbstractC0087a.m241n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e3) {
            throw new C0906b(AbstractC0087a.m241n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e3);
        } catch (NoSuchMethodException e4) {
            throw new C0906b(AbstractC0087a.m241n("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e4);
        } catch (InvocationTargetException e5) {
            throw new C0906b(AbstractC0087a.m241n("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e5);
        }
    }
}
