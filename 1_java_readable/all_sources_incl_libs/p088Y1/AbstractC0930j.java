package p088Y1;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p092a.AbstractC0979a;
import p152p2.C1951c;

/* renamed from: Y1.j */
/* loaded from: classes.dex */
public abstract class AbstractC0930j extends AbstractC0979a {
    /* renamed from: e0 */
    public static C1951c m1929e0(Collection collection) {
        AbstractC1547i.m3505e("<this>", collection);
        return new C1951c(0, collection.size() - 1, 1);
    }

    /* renamed from: f0 */
    public static int m1930f0(List list) {
        AbstractC1547i.m3505e("<this>", list);
        return list.size() - 1;
    }

    /* renamed from: g0 */
    public static List m1931g0(Object... objArr) {
        AbstractC1547i.m3505e("elements", objArr);
        return objArr.length > 0 ? AbstractC0928h.m1899U(objArr) : C0938r.f3124b;
    }

    /* renamed from: h0 */
    public static final List m1932h0(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : AbstractC0979a.m2020C(list.get(0)) : C0938r.f3124b;
    }

    /* renamed from: i0 */
    public static void m1933i0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* renamed from: j0 */
    public static void m1934j0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
