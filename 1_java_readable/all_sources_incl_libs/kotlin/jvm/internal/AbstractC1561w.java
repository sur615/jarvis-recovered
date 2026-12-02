package kotlin.jvm.internal;

import p030H1.C0282D;
import p055P.C0526V;
import p085X1.InterfaceC0905a;
import p133k2.InterfaceC1517a;
import p133k2.InterfaceC1528l;
import p133k2.InterfaceC1532p;
import p133k2.InterfaceC1533q;
import p133k2.InterfaceC1534r;
import p164t.AbstractC2059a;

/* renamed from: kotlin.jvm.internal.w */
/* loaded from: classes.dex */
public abstract class AbstractC1561w {
    /* renamed from: a */
    public static void m3513a(int i, Object obj) {
        if (obj == null || m3514b(i, obj)) {
            return;
        }
        m3516d("kotlin.jvm.functions.Function" + i, obj);
        throw null;
    }

    /* renamed from: b */
    public static boolean m3514b(int i, Object obj) {
        if (obj instanceof InterfaceC0905a) {
            return (obj instanceof InterfaceC1544f ? ((InterfaceC1544f) obj).getArity() : obj instanceof InterfaceC1517a ? 0 : obj instanceof InterfaceC1528l ? 1 : obj instanceof InterfaceC1532p ? 2 : obj instanceof InterfaceC1533q ? 3 : obj instanceof InterfaceC1534r ? 4 : obj instanceof C0282D ? 5 : -1) == i;
        }
        return false;
    }

    /* renamed from: c */
    public static final C0526V m3515c(Object[] objArr) {
        AbstractC1547i.m3505e("array", objArr);
        return new C0526V(objArr);
    }

    /* renamed from: d */
    public static void m3516d(String str, Object obj) {
        ClassCastException classCastException = new ClassCastException(AbstractC2059a.m4318b(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        AbstractC1547i.m3507g(classCastException, AbstractC1561w.class.getName());
        throw classCastException;
    }
}
