package kotlin.jvm.internal;

/* renamed from: kotlin.jvm.internal.u */
/* loaded from: classes.dex */
public abstract class AbstractC1559u {

    /* renamed from: a */
    public static final C1560v f5537a;

    static {
        C1560v c1560v = null;
        try {
            c1560v = (C1560v) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c1560v == null) {
            c1560v = new C1560v();
        }
        f5537a = c1560v;
    }

    /* renamed from: a */
    public static C1542d m3511a(Class cls) {
        f5537a.getClass();
        return new C1542d(cls);
    }
}
