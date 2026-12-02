package p159r1;

import java.lang.reflect.AccessibleObject;

/* renamed from: r1.q */
/* loaded from: classes.dex */
public abstract class AbstractC1991q {

    /* renamed from: a */
    public static final AbstractC1991q f6698a;

    /* JADX WARN: Removed duplicated region for block: B:5:0x001d  */
    static {
        AbstractC1991q c1989o;
        if (AbstractC1982h.f6670a >= 9) {
            try {
                c1989o = new C1989o(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
            } catch (NoSuchMethodException unused) {
            }
            if (c1989o == null) {
                c1989o = new C1990p();
            }
            f6698a = c1989o;
        }
        c1989o = null;
        if (c1989o == null) {
        }
        f6698a = c1989o;
    }

    /* renamed from: a */
    public abstract boolean mo4225a(Object obj, AccessibleObject accessibleObject);
}
