package p039J2;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC1547i;
import p015D2.AbstractC0170c;
import p062Q2.C0686h;
import p062Q2.C0689k;
import p088Y1.AbstractC0928h;

/* renamed from: J2.d */
/* loaded from: classes.dex */
public final class C0381d {

    /* renamed from: b */
    public final C0686h f1341b;

    /* renamed from: d */
    public boolean f1343d;

    /* renamed from: h */
    public int f1347h;

    /* renamed from: i */
    public int f1348i;

    /* renamed from: a */
    public final boolean f1340a = true;

    /* renamed from: c */
    public int f1342c = Integer.MAX_VALUE;

    /* renamed from: e */
    public int f1344e = 4096;

    /* renamed from: f */
    public C0379b[] f1345f = new C0379b[8];

    /* renamed from: g */
    public int f1346g = 7;

    public C0381d(C0686h c0686h) {
        this.f1341b = c0686h;
    }

    /* renamed from: a */
    public final void m807a(int i) {
        int i3;
        if (i > 0) {
            int length = this.f1345f.length - 1;
            int i4 = 0;
            while (true) {
                i3 = this.f1346g;
                if (length < i3 || i <= 0) {
                    break;
                }
                C0379b c0379b = this.f1345f[length];
                AbstractC1547i.m3502b(c0379b);
                i -= c0379b.f1332c;
                int i5 = this.f1348i;
                C0379b c0379b2 = this.f1345f[length];
                AbstractC1547i.m3502b(c0379b2);
                this.f1348i = i5 - c0379b2.f1332c;
                this.f1347h--;
                i4++;
                length--;
            }
            C0379b[] c0379bArr = this.f1345f;
            int i6 = i3 + 1;
            System.arraycopy(c0379bArr, i6, c0379bArr, i6 + i4, this.f1347h);
            C0379b[] c0379bArr2 = this.f1345f;
            int i7 = this.f1346g + 1;
            Arrays.fill(c0379bArr2, i7, i7 + i4, (Object) null);
            this.f1346g += i4;
        }
    }

    /* renamed from: b */
    public final void m808b(C0379b c0379b) {
        int i = this.f1344e;
        int i3 = c0379b.f1332c;
        if (i3 > i) {
            C0379b[] c0379bArr = this.f1345f;
            AbstractC0928h.m1903Y(c0379bArr, null, 0, c0379bArr.length);
            this.f1346g = this.f1345f.length - 1;
            this.f1347h = 0;
            this.f1348i = 0;
            return;
        }
        m807a((this.f1348i + i3) - i);
        int i4 = this.f1347h + 1;
        C0379b[] c0379bArr2 = this.f1345f;
        if (i4 > c0379bArr2.length) {
            C0379b[] c0379bArr3 = new C0379b[c0379bArr2.length * 2];
            System.arraycopy(c0379bArr2, 0, c0379bArr3, c0379bArr2.length, c0379bArr2.length);
            this.f1346g = this.f1345f.length - 1;
            this.f1345f = c0379bArr3;
        }
        int i5 = this.f1346g;
        this.f1346g = i5 - 1;
        this.f1345f[i5] = c0379b;
        this.f1347h++;
        this.f1348i += i3;
    }

    /* renamed from: c */
    public final void m809c(C0689k c0689k) {
        AbstractC1547i.m3505e("data", c0689k);
        C0686h c0686h = this.f1341b;
        if (this.f1340a) {
            int[] iArr = AbstractC0374A.f1317a;
            int mo1489c = c0689k.mo1489c();
            long j = 0;
            for (int i = 0; i < mo1489c; i++) {
                byte mo1492f = c0689k.mo1492f(i);
                byte[] bArr = AbstractC0170c.f640a;
                j += AbstractC0374A.f1318b[mo1492f & 255];
            }
            if (((int) ((j + 7) >> 3)) < c0689k.mo1489c()) {
                C0686h c0686h2 = new C0686h();
                int[] iArr2 = AbstractC0374A.f1317a;
                int mo1489c2 = c0689k.mo1489c();
                long j3 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < mo1489c2; i4++) {
                    byte mo1492f2 = c0689k.mo1492f(i4);
                    byte[] bArr2 = AbstractC0170c.f640a;
                    int i5 = mo1492f2 & 255;
                    int i6 = AbstractC0374A.f1317a[i5];
                    byte b3 = AbstractC0374A.f1318b[i5];
                    j3 = (j3 << b3) | i6;
                    i3 += b3;
                    while (i3 >= 8) {
                        i3 -= 8;
                        c0686h2.m1486z((int) (j3 >> i3));
                    }
                }
                if (i3 > 0) {
                    c0686h2.m1486z((int) ((255 >>> i3) | (j3 << (8 - i3))));
                }
                C0689k m1473m = c0686h2.m1473m(c0686h2.f2306c);
                m811e(m1473m.mo1489c(), 127, 128);
                c0686h.m1483w(m1473m);
                return;
            }
        }
        m811e(c0689k.mo1489c(), 127, 0);
        c0686h.m1483w(c0689k);
    }

    /* renamed from: d */
    public final void m810d(ArrayList arrayList) {
        int i;
        int i3;
        if (this.f1343d) {
            int i4 = this.f1342c;
            if (i4 < this.f1344e) {
                m811e(i4, 31, 32);
            }
            this.f1343d = false;
            this.f1342c = Integer.MAX_VALUE;
            m811e(this.f1344e, 31, 32);
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            C0379b c0379b = (C0379b) arrayList.get(i5);
            C0689k mo1495i = c0379b.f1330a.mo1495i();
            Integer num = (Integer) AbstractC0382e.f1350b.get(mo1495i);
            C0689k c0689k = c0379b.f1331b;
            if (num != null) {
                int intValue = num.intValue();
                i3 = intValue + 1;
                if (2 <= i3 && i3 < 8) {
                    C0379b[] c0379bArr = AbstractC0382e.f1349a;
                    if (AbstractC1547i.m3501a(c0379bArr[intValue].f1331b, c0689k)) {
                        i = i3;
                    } else if (AbstractC1547i.m3501a(c0379bArr[i3].f1331b, c0689k)) {
                        i3 = intValue + 2;
                        i = i3;
                    }
                }
                i = i3;
                i3 = -1;
            } else {
                i = -1;
                i3 = -1;
            }
            if (i3 == -1) {
                int i6 = this.f1346g + 1;
                int length = this.f1345f.length;
                while (true) {
                    if (i6 >= length) {
                        break;
                    }
                    C0379b c0379b2 = this.f1345f[i6];
                    AbstractC1547i.m3502b(c0379b2);
                    if (AbstractC1547i.m3501a(c0379b2.f1330a, mo1495i)) {
                        C0379b c0379b3 = this.f1345f[i6];
                        AbstractC1547i.m3502b(c0379b3);
                        if (AbstractC1547i.m3501a(c0379b3.f1331b, c0689k)) {
                            i3 = AbstractC0382e.f1349a.length + (i6 - this.f1346g);
                            break;
                        } else if (i == -1) {
                            i = (i6 - this.f1346g) + AbstractC0382e.f1349a.length;
                        }
                    }
                    i6++;
                }
            }
            if (i3 != -1) {
                m811e(i3, 127, 128);
            } else if (i == -1) {
                this.f1341b.m1486z(64);
                m809c(mo1495i);
                m809c(c0689k);
                m808b(c0379b);
            } else {
                C0689k c0689k2 = C0379b.f1324d;
                mo1495i.getClass();
                AbstractC1547i.m3505e("prefix", c0689k2);
                if (!mo1495i.mo1493g(c0689k2.mo1489c(), c0689k2) || AbstractC1547i.m3501a(C0379b.f1329i, mo1495i)) {
                    m811e(i, 63, 64);
                    m809c(c0689k);
                    m808b(c0379b);
                } else {
                    m811e(i, 15, 0);
                    m809c(c0689k);
                }
            }
        }
    }

    /* renamed from: e */
    public final void m811e(int i, int i3, int i4) {
        C0686h c0686h = this.f1341b;
        if (i < i3) {
            c0686h.m1486z(i | i4);
            return;
        }
        c0686h.m1486z(i4 | i3);
        int i5 = i - i3;
        while (i5 >= 128) {
            c0686h.m1486z(128 | (i5 & 127));
            i5 >>>= 7;
        }
        c0686h.m1486z(i5);
    }
}
