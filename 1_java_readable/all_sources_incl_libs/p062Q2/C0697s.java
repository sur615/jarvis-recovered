package p062Q2;

import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.AbstractC0928h;

/* renamed from: Q2.s */
/* loaded from: classes.dex */
public final class C0697s {

    /* renamed from: a */
    public final byte[] f2330a;

    /* renamed from: b */
    public int f2331b;

    /* renamed from: c */
    public int f2332c;

    /* renamed from: d */
    public boolean f2333d;

    /* renamed from: e */
    public final boolean f2334e;

    /* renamed from: f */
    public C0697s f2335f;

    /* renamed from: g */
    public C0697s f2336g;

    public C0697s() {
        this.f2330a = new byte[8192];
        this.f2334e = true;
        this.f2333d = false;
    }

    /* renamed from: a */
    public final C0697s m1526a() {
        C0697s c0697s = this.f2335f;
        if (c0697s == this) {
            c0697s = null;
        }
        C0697s c0697s2 = this.f2336g;
        AbstractC1547i.m3502b(c0697s2);
        c0697s2.f2335f = this.f2335f;
        C0697s c0697s3 = this.f2335f;
        AbstractC1547i.m3502b(c0697s3);
        c0697s3.f2336g = this.f2336g;
        this.f2335f = null;
        this.f2336g = null;
        return c0697s;
    }

    /* renamed from: b */
    public final void m1527b(C0697s c0697s) {
        AbstractC1547i.m3505e("segment", c0697s);
        c0697s.f2336g = this;
        c0697s.f2335f = this.f2335f;
        C0697s c0697s2 = this.f2335f;
        AbstractC1547i.m3502b(c0697s2);
        c0697s2.f2336g = c0697s;
        this.f2335f = c0697s;
    }

    /* renamed from: c */
    public final C0697s m1528c() {
        this.f2333d = true;
        return new C0697s(this.f2330a, this.f2331b, this.f2332c, true, false);
    }

    /* renamed from: d */
    public final void m1529d(C0697s c0697s, int i) {
        AbstractC1547i.m3505e("sink", c0697s);
        if (!c0697s.f2334e) {
            throw new IllegalStateException("only owner can write");
        }
        int i3 = c0697s.f2332c;
        int i4 = i3 + i;
        byte[] bArr = c0697s.f2330a;
        if (i4 > 8192) {
            if (c0697s.f2333d) {
                throw new IllegalArgumentException();
            }
            int i5 = c0697s.f2331b;
            if (i4 - i5 > 8192) {
                throw new IllegalArgumentException();
            }
            AbstractC0928h.m1900V(0, i5, i3, bArr, bArr);
            c0697s.f2332c -= c0697s.f2331b;
            c0697s.f2331b = 0;
        }
        int i6 = c0697s.f2332c;
        int i7 = this.f2331b;
        AbstractC0928h.m1900V(i6, i7, i7 + i, this.f2330a, bArr);
        c0697s.f2332c += i;
        this.f2331b += i;
    }

    public C0697s(byte[] bArr, int i, int i3, boolean z2, boolean z3) {
        AbstractC1547i.m3505e("data", bArr);
        this.f2330a = bArr;
        this.f2331b = i;
        this.f2332c = i3;
        this.f2333d = z2;
        this.f2334e = z3;
    }
}
