package p163s2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC1547i;
import p085X1.C0908d;
import p092a.AbstractC0979a;
import p137l2.InterfaceC1649a;
import p152p2.C1951c;

/* renamed from: s2.b */
/* loaded from: classes.dex */
public final class C2041b implements Iterator, InterfaceC1649a {

    /* renamed from: b */
    public int f6854b = -1;

    /* renamed from: c */
    public int f6855c;

    /* renamed from: d */
    public int f6856d;

    /* renamed from: e */
    public C1951c f6857e;

    /* renamed from: f */
    public int f6858f;

    /* renamed from: g */
    public final /* synthetic */ C2042c f6859g;

    public C2041b(C2042c c2042c) {
        this.f6859g = c2042c;
        int m2050m = AbstractC0979a.m2050m(c2042c.f6861b, 0, c2042c.f6860a.length());
        this.f6855c = m2050m;
        this.f6856d = m2050m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r7 < r3) goto L9;
     */
    /* JADX WARN: Type inference failed for: r0v1, types: [k2.p, kotlin.jvm.internal.j] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4273a() {
        int i = this.f6856d;
        if (i < 0) {
            this.f6854b = 0;
            this.f6857e = null;
            return;
        }
        C2042c c2042c = this.f6859g;
        int i3 = c2042c.f6862c;
        String str = c2042c.f6860a;
        if (i3 > 0) {
            int i4 = this.f6858f + 1;
            this.f6858f = i4;
        }
        if (i <= str.length()) {
            C0908d c0908d = (C0908d) c2042c.f6863d.invoke(str, Integer.valueOf(this.f6856d));
            if (c0908d == null) {
                this.f6857e = new C1951c(this.f6855c, AbstractC2049j.m4280K0(str), 1);
                this.f6856d = -1;
            } else {
                int intValue = ((Number) c0908d.f3059b).intValue();
                int intValue2 = ((Number) c0908d.f3060c).intValue();
                this.f6857e = AbstractC0979a.m2039b0(this.f6855c, intValue);
                int i5 = intValue + intValue2;
                this.f6855c = i5;
                this.f6856d = i5 + (intValue2 == 0 ? 1 : 0);
            }
            this.f6854b = 1;
        }
        this.f6857e = new C1951c(this.f6855c, AbstractC2049j.m4280K0(str), 1);
        this.f6856d = -1;
        this.f6854b = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6854b == -1) {
            m4273a();
        }
        return this.f6854b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f6854b == -1) {
            m4273a();
        }
        if (this.f6854b == 0) {
            throw new NoSuchElementException();
        }
        C1951c c1951c = this.f6857e;
        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.ranges.IntRange", c1951c);
        this.f6857e = null;
        this.f6854b = -1;
        return c1951c;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
