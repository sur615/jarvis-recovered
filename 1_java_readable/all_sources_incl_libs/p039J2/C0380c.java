package p039J2;

import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC1547i;
import p015D2.AbstractC0170c;
import p062Q2.C0686h;
import p062Q2.C0689k;
import p062Q2.C0696r;
import p088Y1.AbstractC0928h;

/* renamed from: J2.c */
/* loaded from: classes.dex */
public final class C0380c {

    /* renamed from: c */
    public final C0696r f1335c;

    /* renamed from: f */
    public int f1338f;

    /* renamed from: g */
    public int f1339g;

    /* renamed from: a */
    public int f1333a = 4096;

    /* renamed from: b */
    public final ArrayList f1334b = new ArrayList();

    /* renamed from: d */
    public C0379b[] f1336d = new C0379b[8];

    /* renamed from: e */
    public int f1337e = 7;

    public C0380c(C0396s c0396s) {
        this.f1335c = new C0696r(c0396s);
    }

    /* renamed from: a */
    public final int m802a(int i) {
        int i3;
        int i4 = 0;
        if (i > 0) {
            int length = this.f1336d.length;
            while (true) {
                length--;
                i3 = this.f1337e;
                if (length < i3 || i <= 0) {
                    break;
                }
                C0379b c0379b = this.f1336d[length];
                AbstractC1547i.m3502b(c0379b);
                int i5 = c0379b.f1332c;
                i -= i5;
                this.f1339g -= i5;
                this.f1338f--;
                i4++;
            }
            C0379b[] c0379bArr = this.f1336d;
            System.arraycopy(c0379bArr, i3 + 1, c0379bArr, i3 + 1 + i4, this.f1338f);
            this.f1337e += i4;
        }
        return i4;
    }

    /* renamed from: b */
    public final C0689k m803b(int i) {
        if (i >= 0) {
            C0379b[] c0379bArr = AbstractC0382e.f1349a;
            if (i <= c0379bArr.length - 1) {
                return c0379bArr[i].f1330a;
            }
        }
        int length = this.f1337e + 1 + (i - AbstractC0382e.f1349a.length);
        if (length >= 0) {
            C0379b[] c0379bArr2 = this.f1336d;
            if (length < c0379bArr2.length) {
                C0379b c0379b = c0379bArr2[length];
                AbstractC1547i.m3502b(c0379b);
                return c0379b.f1330a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    /* renamed from: c */
    public final void m804c(C0379b c0379b) {
        this.f1334b.add(c0379b);
        int i = this.f1333a;
        int i3 = c0379b.f1332c;
        if (i3 > i) {
            AbstractC0928h.m1903Y(r7, null, 0, this.f1336d.length);
            this.f1337e = this.f1336d.length - 1;
            this.f1338f = 0;
            this.f1339g = 0;
            return;
        }
        m802a((this.f1339g + i3) - i);
        int i4 = this.f1338f + 1;
        C0379b[] c0379bArr = this.f1336d;
        if (i4 > c0379bArr.length) {
            C0379b[] c0379bArr2 = new C0379b[c0379bArr.length * 2];
            System.arraycopy(c0379bArr, 0, c0379bArr2, c0379bArr.length, c0379bArr.length);
            this.f1337e = this.f1336d.length - 1;
            this.f1336d = c0379bArr2;
        }
        int i5 = this.f1337e;
        this.f1337e = i5 - 1;
        this.f1336d[i5] = c0379b;
        this.f1338f++;
        this.f1339g += i3;
    }

    /* renamed from: d */
    public final C0689k m805d() {
        int i;
        C0696r c0696r = this.f1335c;
        byte m1515f = c0696r.m1515f();
        byte[] bArr = AbstractC0170c.f640a;
        int i3 = m1515f & 255;
        int i4 = 0;
        boolean z2 = (m1515f & 128) == 128;
        long m806e = m806e(i3, 127);
        if (!z2) {
            return c0696r.m1516g(m806e);
        }
        C0686h c0686h = new C0686h();
        int[] iArr = AbstractC0374A.f1317a;
        AbstractC1547i.m3505e("source", c0696r);
        C0403z c0403z = AbstractC0374A.f1319c;
        C0403z c0403z2 = c0403z;
        int i5 = 0;
        for (long j = 0; j < m806e; j++) {
            byte m1515f2 = c0696r.m1515f();
            byte[] bArr2 = AbstractC0170c.f640a;
            i4 = (i4 << 8) | (m1515f2 & 255);
            i5 += 8;
            while (i5 >= 8) {
                C0403z[] c0403zArr = (C0403z[]) c0403z2.f1456c;
                AbstractC1547i.m3502b(c0403zArr);
                c0403z2 = c0403zArr[(i4 >>> (i5 - 8)) & 255];
                AbstractC1547i.m3502b(c0403z2);
                if (((C0403z[]) c0403z2.f1456c) == null) {
                    c0686h.m1486z(c0403z2.f1454a);
                    i5 -= c0403z2.f1455b;
                    c0403z2 = c0403z;
                } else {
                    i5 -= 8;
                }
            }
        }
        while (i5 > 0) {
            C0403z[] c0403zArr2 = (C0403z[]) c0403z2.f1456c;
            AbstractC1547i.m3502b(c0403zArr2);
            C0403z c0403z3 = c0403zArr2[(i4 << (8 - i5)) & 255];
            AbstractC1547i.m3502b(c0403z3);
            if (((C0403z[]) c0403z3.f1456c) != null || (i = c0403z3.f1455b) > i5) {
                break;
            }
            c0686h.m1486z(c0403z3.f1454a);
            i5 -= i;
            c0403z2 = c0403z;
        }
        return c0686h.m1473m(c0686h.f2306c);
    }

    /* renamed from: e */
    public final int m806e(int i, int i3) {
        int i4 = i & i3;
        if (i4 < i3) {
            return i4;
        }
        int i5 = 0;
        while (true) {
            byte m1515f = this.f1335c.m1515f();
            byte[] bArr = AbstractC0170c.f640a;
            int i6 = m1515f & 255;
            if ((m1515f & 128) == 0) {
                return i3 + (i6 << i5);
            }
            i3 += (m1515f & Byte.MAX_VALUE) << i5;
            i5 += 7;
        }
    }
}
