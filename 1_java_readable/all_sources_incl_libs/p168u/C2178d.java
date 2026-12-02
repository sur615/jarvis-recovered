package p168u;

import java.util.Arrays;
import p004B.C0039i;
import p019E2.C0197c;

/* renamed from: u.d */
/* loaded from: classes.dex */
public final class C2178d extends C2176b {

    /* renamed from: f */
    public C2180f[] f7140f;

    /* renamed from: g */
    public C2180f[] f7141g;

    /* renamed from: h */
    public int f7142h;

    /* renamed from: i */
    public C0197c f7143i;

    @Override // p168u.C2176b
    /* renamed from: d */
    public final C2180f mo4536d(boolean[] zArr) {
        int i = -1;
        for (int i3 = 0; i3 < this.f7142h; i3++) {
            C2180f[] c2180fArr = this.f7140f;
            C2180f c2180f = c2180fArr[i3];
            if (!zArr[c2180f.f7146c]) {
                C0197c c0197c = this.f7143i;
                c0197c.f709c = c2180f;
                int i4 = 8;
                if (i == -1) {
                    while (i4 >= 0) {
                        float f3 = ((C2180f) c0197c.f709c).f7152i[i4];
                        if (f3 <= 0.0f) {
                            if (f3 < 0.0f) {
                                i = i3;
                                break;
                            }
                            i4--;
                        }
                    }
                } else {
                    C2180f c2180f2 = c2180fArr[i];
                    while (true) {
                        if (i4 >= 0) {
                            float f4 = c2180f2.f7152i[i4];
                            float f5 = ((C2180f) c0197c.f709c).f7152i[i4];
                            if (f5 == f4) {
                                i4--;
                            } else if (f5 >= f4) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f7140f[i];
    }

    @Override // p168u.C2176b
    /* renamed from: e */
    public final boolean mo4537e() {
        return this.f7142h == 0;
    }

    @Override // p168u.C2176b
    /* renamed from: i */
    public final void mo4541i(C2177c c2177c, C2176b c2176b, boolean z2) {
        C2180f c2180f = c2176b.f7118a;
        if (c2180f == null) {
            return;
        }
        C2175a c2175a = c2176b.f7121d;
        int m4528d = c2175a.m4528d();
        for (int i = 0; i < m4528d; i++) {
            C2180f m4529e = c2175a.m4529e(i);
            float m4530f = c2175a.m4530f(i);
            C0197c c0197c = this.f7143i;
            c0197c.f709c = m4529e;
            boolean z3 = m4529e.f7145b;
            float[] fArr = c2180f.f7152i;
            if (z3) {
                boolean z4 = true;
                for (int i3 = 0; i3 < 9; i3++) {
                    float[] fArr2 = ((C2180f) c0197c.f709c).f7152i;
                    float f3 = (fArr[i3] * m4530f) + fArr2[i3];
                    fArr2[i3] = f3;
                    if (Math.abs(f3) < 1.0E-4f) {
                        ((C2180f) c0197c.f709c).f7152i[i3] = 0.0f;
                    } else {
                        z4 = false;
                    }
                }
                if (z4) {
                    ((C2178d) c0197c.f710d).m4563k((C2180f) c0197c.f709c);
                }
            } else {
                for (int i4 = 0; i4 < 9; i4++) {
                    float f4 = fArr[i4];
                    if (f4 != 0.0f) {
                        float f5 = f4 * m4530f;
                        if (Math.abs(f5) < 1.0E-4f) {
                            f5 = 0.0f;
                        }
                        ((C2180f) c0197c.f709c).f7152i[i4] = f5;
                    } else {
                        ((C2180f) c0197c.f709c).f7152i[i4] = 0.0f;
                    }
                }
                m4562j(m4529e);
            }
            this.f7119b = (c2176b.f7119b * m4530f) + this.f7119b;
        }
        m4563k(c2180f);
    }

    /* renamed from: j */
    public final void m4562j(C2180f c2180f) {
        int i;
        int i3 = this.f7142h + 1;
        C2180f[] c2180fArr = this.f7140f;
        if (i3 > c2180fArr.length) {
            C2180f[] c2180fArr2 = (C2180f[]) Arrays.copyOf(c2180fArr, c2180fArr.length * 2);
            this.f7140f = c2180fArr2;
            this.f7141g = (C2180f[]) Arrays.copyOf(c2180fArr2, c2180fArr2.length * 2);
        }
        C2180f[] c2180fArr3 = this.f7140f;
        int i4 = this.f7142h;
        c2180fArr3[i4] = c2180f;
        int i5 = i4 + 1;
        this.f7142h = i5;
        if (i5 > 1 && c2180fArr3[i4].f7146c > c2180f.f7146c) {
            int i6 = 0;
            while (true) {
                i = this.f7142h;
                if (i6 >= i) {
                    break;
                }
                this.f7141g[i6] = this.f7140f[i6];
                i6++;
            }
            Arrays.sort(this.f7141g, 0, i, new C0039i(7));
            for (int i7 = 0; i7 < this.f7142h; i7++) {
                this.f7140f[i7] = this.f7141g[i7];
            }
        }
        c2180f.f7145b = true;
        c2180f.m4566a(this);
    }

    /* renamed from: k */
    public final void m4563k(C2180f c2180f) {
        int i = 0;
        while (i < this.f7142h) {
            if (this.f7140f[i] == c2180f) {
                while (true) {
                    int i3 = this.f7142h;
                    if (i >= i3 - 1) {
                        this.f7142h = i3 - 1;
                        c2180f.f7145b = false;
                        return;
                    } else {
                        C2180f[] c2180fArr = this.f7140f;
                        int i4 = i + 1;
                        c2180fArr[i] = c2180fArr[i4];
                        i = i4;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // p168u.C2176b
    public final String toString() {
        String str = " goal -> (" + this.f7119b + ") : ";
        for (int i = 0; i < this.f7142h; i++) {
            C2180f c2180f = this.f7140f[i];
            C0197c c0197c = this.f7143i;
            c0197c.f709c = c2180f;
            str = str + c0197c + " ";
        }
        return str;
    }
}
