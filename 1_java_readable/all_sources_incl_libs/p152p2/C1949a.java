package p152p2;

import java.util.Iterator;
import p070S2.AbstractC0730a;
import p137l2.InterfaceC1649a;

/* renamed from: p2.a */
/* loaded from: classes.dex */
public class C1949a implements Iterable, InterfaceC1649a {

    /* renamed from: b */
    public final int f6613b;

    /* renamed from: c */
    public final int f6614c;

    /* renamed from: d */
    public final int f6615d;

    public C1949a(int i, int i3, int i4) {
        if (i4 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i4 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f6613b = i;
        this.f6614c = AbstractC0730a.m1598z(i, i3, i4);
        this.f6615d = i4;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1949a) {
            if (!isEmpty() || !((C1949a) obj).isEmpty()) {
                C1949a c1949a = (C1949a) obj;
                if (this.f6613b != c1949a.f6613b || this.f6614c != c1949a.f6614c || this.f6615d != c1949a.f6615d) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f6613b * 31) + this.f6614c) * 31) + this.f6615d;
    }

    public boolean isEmpty() {
        int i = this.f6615d;
        int i3 = this.f6614c;
        int i4 = this.f6613b;
        if (i > 0) {
            if (i4 <= i3) {
                return false;
            }
        } else if (i4 >= i3) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1950b(this.f6613b, this.f6614c, this.f6615d);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.f6614c;
        int i3 = this.f6613b;
        int i4 = this.f6615d;
        if (i4 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i4);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i4);
        }
        return sb.toString();
    }
}
