package p062Q2;

import java.security.MessageDigest;
import kotlin.jvm.internal.AbstractC1547i;
import p066R2.AbstractC0724b;
import p088Y1.AbstractC0928h;

/* renamed from: Q2.u */
/* loaded from: classes.dex */
public final class C0699u extends C0689k {

    /* renamed from: f */
    public final transient byte[][] f2340f;

    /* renamed from: g */
    public final transient int[] f2341g;

    public C0699u(byte[][] bArr, int[] iArr) {
        super(C0689k.f2307e.f2308b);
        this.f2340f = bArr;
        this.f2341g = iArr;
    }

    @Override // p062Q2.C0689k
    /* renamed from: a */
    public final String mo1487a() {
        throw null;
    }

    @Override // p062Q2.C0689k
    /* renamed from: b */
    public final C0689k mo1488b(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f2340f;
        int length = bArr.length;
        int i = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.f2341g;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            messageDigest.update(bArr[i], i4, i5 - i3);
            i++;
            i3 = i5;
        }
        byte[] digest = messageDigest.digest();
        AbstractC1547i.m3502b(digest);
        return new C0689k(digest);
    }

    @Override // p062Q2.C0689k
    /* renamed from: c */
    public final int mo1489c() {
        return this.f2341g[this.f2340f.length - 1];
    }

    @Override // p062Q2.C0689k
    /* renamed from: d */
    public final String mo1490d() {
        return new C0689k(m1532l()).mo1490d();
    }

    @Override // p062Q2.C0689k
    /* renamed from: e */
    public final byte[] mo1491e() {
        return m1532l();
    }

    @Override // p062Q2.C0689k
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0689k) {
            C0689k c0689k = (C0689k) obj;
            if (c0689k.mo1489c() == mo1489c() && mo1493g(mo1489c(), c0689k)) {
                return true;
            }
        }
        return false;
    }

    @Override // p062Q2.C0689k
    /* renamed from: f */
    public final byte mo1492f(int i) {
        byte[][] bArr = this.f2340f;
        int length = bArr.length - 1;
        int[] iArr = this.f2341g;
        AbstractC0680b.m1450d(iArr[length], i, 1L);
        int m1551b = AbstractC0724b.m1551b(this, i);
        return bArr[m1551b][(i - (m1551b == 0 ? 0 : iArr[m1551b - 1])) + iArr[bArr.length + m1551b]];
    }

    @Override // p062Q2.C0689k
    /* renamed from: g */
    public final boolean mo1493g(int i, C0689k c0689k) {
        AbstractC1547i.m3505e("other", c0689k);
        if (mo1489c() - i < 0) {
            return false;
        }
        int m1551b = AbstractC0724b.m1551b(this, 0);
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int[] iArr = this.f2341g;
            int i5 = m1551b == 0 ? 0 : iArr[m1551b - 1];
            int i6 = iArr[m1551b] - i5;
            byte[][] bArr = this.f2340f;
            int i7 = iArr[bArr.length + m1551b];
            int min = Math.min(i, i6 + i5) - i3;
            if (!c0689k.mo1494h(i4, bArr[m1551b], (i3 - i5) + i7, min)) {
                return false;
            }
            i4 += min;
            i3 += min;
            m1551b++;
        }
        return true;
    }

    @Override // p062Q2.C0689k
    /* renamed from: h */
    public final boolean mo1494h(int i, byte[] bArr, int i3, int i4) {
        AbstractC1547i.m3505e("other", bArr);
        if (i < 0 || i > mo1489c() - i4 || i3 < 0 || i3 > bArr.length - i4) {
            return false;
        }
        int i5 = i4 + i;
        int m1551b = AbstractC0724b.m1551b(this, i);
        while (i < i5) {
            int[] iArr = this.f2341g;
            int i6 = m1551b == 0 ? 0 : iArr[m1551b - 1];
            int i7 = iArr[m1551b] - i6;
            byte[][] bArr2 = this.f2340f;
            int i8 = iArr[bArr2.length + m1551b];
            int min = Math.min(i5, i7 + i6) - i;
            if (!AbstractC0680b.m1447a((i - i6) + i8, i3, min, bArr2[m1551b], bArr)) {
                return false;
            }
            i3 += min;
            i += min;
            m1551b++;
        }
        return true;
    }

    @Override // p062Q2.C0689k
    public final int hashCode() {
        int i = this.f2309c;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.f2340f;
        int length = bArr.length;
        int i3 = 0;
        int i4 = 1;
        int i5 = 0;
        while (i3 < length) {
            int[] iArr = this.f2341g;
            int i6 = iArr[length + i3];
            int i7 = iArr[i3];
            byte[] bArr2 = bArr[i3];
            int i8 = (i7 - i5) + i6;
            while (i6 < i8) {
                i4 = (i4 * 31) + bArr2[i6];
                i6++;
            }
            i3++;
            i5 = i7;
        }
        this.f2309c = i4;
        return i4;
    }

    @Override // p062Q2.C0689k
    /* renamed from: i */
    public final C0689k mo1495i() {
        return new C0689k(m1532l()).mo1495i();
    }

    @Override // p062Q2.C0689k
    /* renamed from: k */
    public final void mo1497k(C0686h c0686h, int i) {
        AbstractC1547i.m3505e("buffer", c0686h);
        int m1551b = AbstractC0724b.m1551b(this, 0);
        int i3 = 0;
        while (i3 < i) {
            int[] iArr = this.f2341g;
            int i4 = m1551b == 0 ? 0 : iArr[m1551b - 1];
            int i5 = iArr[m1551b] - i4;
            byte[][] bArr = this.f2340f;
            int i6 = iArr[bArr.length + m1551b];
            int min = Math.min(i, i5 + i4) - i3;
            int i7 = (i3 - i4) + i6;
            C0697s c0697s = new C0697s(bArr[m1551b], i7, i7 + min, true, false);
            C0697s c0697s2 = c0686h.f2305b;
            if (c0697s2 == null) {
                c0697s.f2336g = c0697s;
                c0697s.f2335f = c0697s;
                c0686h.f2305b = c0697s;
            } else {
                C0697s c0697s3 = c0697s2.f2336g;
                AbstractC1547i.m3502b(c0697s3);
                c0697s3.m1527b(c0697s);
            }
            i3 += min;
            m1551b++;
        }
        c0686h.f2306c += i;
    }

    /* renamed from: l */
    public final byte[] m1532l() {
        byte[] bArr = new byte[mo1489c()];
        byte[][] bArr2 = this.f2340f;
        int length = bArr2.length;
        int i = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length) {
            int[] iArr = this.f2341g;
            int i5 = iArr[length + i];
            int i6 = iArr[i];
            int i7 = i6 - i3;
            AbstractC0928h.m1900V(i4, i5, i5 + i7, bArr2[i], bArr);
            i4 += i7;
            i++;
            i3 = i6;
        }
        return bArr;
    }

    @Override // p062Q2.C0689k
    public final String toString() {
        return new C0689k(m1532l()).toString();
    }
}
