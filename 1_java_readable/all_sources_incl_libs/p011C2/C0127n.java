package p011C2;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1561w;
import p015D2.AbstractC0170c;
import p070S2.AbstractC0730a;
import p085X1.C0908d;
import p088Y1.AbstractC0935o;
import p137l2.InterfaceC1649a;

/* renamed from: C2.n */
/* loaded from: classes.dex */
public final class C0127n implements Iterable, InterfaceC1649a {

    /* renamed from: b */
    public final String[] f471b;

    public C0127n(String[] strArr) {
        this.f471b = strArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0127n) {
            if (Arrays.equals(this.f471b, ((C0127n) obj).f471b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String m277f(String str) {
        AbstractC1547i.m3505e("name", str);
        String[] strArr = this.f471b;
        int length = strArr.length - 2;
        int m1598z = AbstractC0730a.m1598z(length, 0, -2);
        if (m1598z <= length) {
            while (!str.equalsIgnoreCase(strArr[length])) {
                if (length != m1598z) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    /* renamed from: g */
    public final String m278g(int i) {
        return this.f471b[i * 2];
    }

    /* renamed from: h */
    public final C0126m m279h() {
        C0126m c0126m = new C0126m();
        AbstractC0935o.m1937m0(c0126m.f470a, this.f471b);
        return c0126m;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f471b);
    }

    /* renamed from: i */
    public final String m280i(int i) {
        return this.f471b[(i * 2) + 1];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        C0908d[] c0908dArr = new C0908d[size];
        for (int i = 0; i < size; i++) {
            c0908dArr[i] = new C0908d(m278g(i), m280i(i));
        }
        return AbstractC1561w.m3515c(c0908dArr);
    }

    public final int size() {
        return this.f471b.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String m278g = m278g(i);
            String m280i = m280i(i);
            sb.append(m278g);
            sb.append(": ");
            if (AbstractC0170c.m380q(m278g)) {
                m280i = "██";
            }
            sb.append(m280i);
            sb.append("\n");
        }
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("StringBuilder().apply(builderAction).toString()", sb2);
        return sb2;
    }
}
