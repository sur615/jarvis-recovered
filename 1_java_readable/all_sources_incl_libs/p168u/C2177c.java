package p168u;

import java.util.ArrayList;
import java.util.Arrays;
import p019E2.C0197c;
import p026G1.C0247h;
import p051O.C0483c;
import p176w.C2239c;

/* renamed from: u.c */
/* loaded from: classes.dex */
public final class C2177c {

    /* renamed from: p */
    public static boolean f7123p = false;

    /* renamed from: q */
    public static int f7124q = 1000;

    /* renamed from: c */
    public final C2178d f7127c;

    /* renamed from: f */
    public C2176b[] f7130f;

    /* renamed from: l */
    public final C0247h f7136l;

    /* renamed from: o */
    public C2176b f7139o;

    /* renamed from: a */
    public boolean f7125a = false;

    /* renamed from: b */
    public int f7126b = 0;

    /* renamed from: d */
    public int f7128d = 32;

    /* renamed from: e */
    public int f7129e = 32;

    /* renamed from: g */
    public boolean f7131g = false;

    /* renamed from: h */
    public boolean[] f7132h = new boolean[32];

    /* renamed from: i */
    public int f7133i = 1;

    /* renamed from: j */
    public int f7134j = 0;

    /* renamed from: k */
    public int f7135k = 32;

    /* renamed from: m */
    public C2180f[] f7137m = new C2180f[f7124q];

    /* renamed from: n */
    public int f7138n = 0;

    public C2177c() {
        this.f7130f = null;
        this.f7130f = new C2176b[32];
        m4560s();
        C0247h c0247h = new C0247h(17);
        c0247h.f885b = new C0483c();
        c0247h.f886c = new C0483c();
        c0247h.f887d = new C2180f[32];
        this.f7136l = c0247h;
        C2178d c2178d = new C2178d(c0247h);
        c2178d.f7140f = new C2180f[128];
        c2178d.f7141g = new C2180f[128];
        c2178d.f7142h = 0;
        c2178d.f7143i = new C0197c(23, c2178d);
        this.f7127c = c2178d;
        this.f7139o = new C2176b(c0247h);
    }

    /* renamed from: n */
    public static int m4542n(Object obj) {
        C2180f c2180f = ((C2239c) obj).f7359i;
        if (c2180f != null) {
            return (int) (c2180f.f7149f + 0.5f);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* renamed from: a */
    public final C2180f m4543a(int i) {
        C0483c c0483c = (C0483c) this.f7136l.f886c;
        int i3 = c0483c.f1778b;
        C2180f c2180f = null;
        if (i3 > 0) {
            int i4 = i3 - 1;
            ?? r3 = c0483c.f1777a;
            ?? r4 = r3[i4];
            r3[i4] = 0;
            c0483c.f1778b = i4;
            c2180f = r4;
        }
        C2180f c2180f2 = c2180f;
        if (c2180f2 == null) {
            c2180f2 = new C2180f(i);
            c2180f2.f7156m = i;
        } else {
            c2180f2.m4568c();
            c2180f2.f7156m = i;
        }
        int i5 = this.f7138n;
        int i6 = f7124q;
        if (i5 >= i6) {
            int i7 = i6 * 2;
            f7124q = i7;
            this.f7137m = (C2180f[]) Arrays.copyOf(this.f7137m, i7);
        }
        C2180f[] c2180fArr = this.f7137m;
        int i8 = this.f7138n;
        this.f7138n = i8 + 1;
        c2180fArr[i8] = c2180f2;
        return c2180f2;
    }

    /* renamed from: b */
    public final void m4544b(C2180f c2180f, C2180f c2180f2, int i, float f3, C2180f c2180f3, C2180f c2180f4, int i3, int i4) {
        C2176b m4554l = m4554l();
        if (c2180f2 == c2180f3) {
            m4554l.f7121d.m4531g(c2180f, 1.0f);
            m4554l.f7121d.m4531g(c2180f4, 1.0f);
            m4554l.f7121d.m4531g(c2180f2, -2.0f);
        } else if (f3 == 0.5f) {
            m4554l.f7121d.m4531g(c2180f, 1.0f);
            m4554l.f7121d.m4531g(c2180f2, -1.0f);
            m4554l.f7121d.m4531g(c2180f3, -1.0f);
            m4554l.f7121d.m4531g(c2180f4, 1.0f);
            if (i > 0 || i3 > 0) {
                m4554l.f7119b = (-i) + i3;
            }
        } else if (f3 <= 0.0f) {
            m4554l.f7121d.m4531g(c2180f, -1.0f);
            m4554l.f7121d.m4531g(c2180f2, 1.0f);
            m4554l.f7119b = i;
        } else if (f3 >= 1.0f) {
            m4554l.f7121d.m4531g(c2180f4, -1.0f);
            m4554l.f7121d.m4531g(c2180f3, 1.0f);
            m4554l.f7119b = -i3;
        } else {
            float f4 = 1.0f - f3;
            m4554l.f7121d.m4531g(c2180f, f4 * 1.0f);
            m4554l.f7121d.m4531g(c2180f2, f4 * (-1.0f));
            m4554l.f7121d.m4531g(c2180f3, (-1.0f) * f3);
            m4554l.f7121d.m4531g(c2180f4, 1.0f * f3);
            if (i > 0 || i3 > 0) {
                m4554l.f7119b = (i3 * f3) + ((-i) * f4);
            }
        }
        if (i4 != 8) {
            m4554l.m4533a(this, i4);
        }
        m4545c(m4554l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d0, code lost:
    
        if (r4.f7155l <= 1) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d3, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00dd, code lost:
    
        if (r4.f7155l <= 1) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00f2, code lost:
    
        if (r4.f7155l <= 1) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00f5, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00ff, code lost:
    
        if (r4.f7155l <= 1) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b9 A[ORIG_RETURN, RETURN] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4545c(C2176b c2176b) {
        boolean z2;
        boolean z3;
        C2180f c2180f;
        C2180f m4538f;
        ArrayList arrayList;
        if (this.f7134j + 1 >= this.f7135k || this.f7133i + 1 >= this.f7129e) {
            m4556o();
        }
        if (c2176b.f7122e) {
            z2 = false;
        } else {
            if (this.f7130f.length != 0) {
                boolean z4 = false;
                while (!z4) {
                    int m4528d = c2176b.f7121d.m4528d();
                    int i = 0;
                    while (true) {
                        arrayList = c2176b.f7120c;
                        if (i >= m4528d) {
                            break;
                        }
                        C2180f m4529e = c2176b.f7121d.m4529e(i);
                        if (m4529e.f7147d != -1 || m4529e.f7150g) {
                            arrayList.add(m4529e);
                        }
                        i++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i3 = 0; i3 < size; i3++) {
                            C2180f c2180f2 = (C2180f) arrayList.get(i3);
                            if (c2180f2.f7150g) {
                                c2176b.m4540h(this, c2180f2, true);
                            } else {
                                c2176b.mo4541i(this, this.f7130f[c2180f2.f7147d], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z4 = true;
                    }
                }
                if (c2176b.f7118a != null && c2176b.f7121d.m4528d() == 0) {
                    c2176b.f7122e = true;
                    this.f7125a = true;
                }
            }
            if (c2176b.mo4537e()) {
                return;
            }
            float f3 = c2176b.f7119b;
            if (f3 < 0.0f) {
                c2176b.f7119b = f3 * (-1.0f);
                C2175a c2175a = c2176b.f7121d;
                int i4 = c2175a.f7115h;
                for (int i5 = 0; i4 != -1 && i5 < c2175a.f7108a; i5++) {
                    float[] fArr = c2175a.f7114g;
                    fArr[i4] = fArr[i4] * (-1.0f);
                    i4 = c2175a.f7113f[i4];
                }
            }
            int m4528d2 = c2176b.f7121d.m4528d();
            float f4 = 0.0f;
            float f5 = 0.0f;
            C2180f c2180f3 = null;
            C2180f c2180f4 = null;
            boolean z5 = false;
            boolean z6 = false;
            for (int i6 = 0; i6 < m4528d2; i6++) {
                float m4530f = c2176b.f7121d.m4530f(i6);
                C2180f m4529e2 = c2176b.f7121d.m4529e(i6);
                if (m4529e2.f7156m == 1) {
                    if (c2180f3 != null) {
                        if (f4 <= m4530f) {
                            if (!z5) {
                                if (m4529e2.f7155l > 1) {
                                }
                            }
                        }
                        z5 = true;
                    }
                    c2180f3 = m4529e2;
                    f4 = m4530f;
                } else if (c2180f3 == null && m4530f < 0.0f) {
                    if (c2180f4 != null) {
                        if (f5 <= m4530f) {
                            if (!z6) {
                                if (m4529e2.f7155l > 1) {
                                }
                            }
                        }
                        z6 = true;
                    }
                    c2180f4 = m4529e2;
                    f5 = m4530f;
                }
            }
            if (c2180f3 == null) {
                c2180f3 = c2180f4;
            }
            if (c2180f3 == null) {
                z3 = true;
            } else {
                c2176b.m4539g(c2180f3);
                z3 = false;
            }
            if (c2176b.f7121d.m4528d() == 0) {
                c2176b.f7122e = true;
            }
            if (z3) {
                if (this.f7133i + 1 >= this.f7129e) {
                    m4556o();
                }
                C2180f m4543a = m4543a(3);
                int i7 = this.f7126b + 1;
                this.f7126b = i7;
                this.f7133i++;
                m4543a.f7146c = i7;
                C0247h c0247h = this.f7136l;
                ((C2180f[]) c0247h.f887d)[i7] = m4543a;
                c2176b.f7118a = m4543a;
                int i8 = this.f7134j;
                m4550h(c2176b);
                if (this.f7134j == i8 + 1) {
                    C2176b c2176b2 = this.f7139o;
                    c2176b2.f7118a = null;
                    c2176b2.f7121d.m4526b();
                    for (int i9 = 0; i9 < c2176b.f7121d.m4528d(); i9++) {
                        c2176b2.f7121d.m4525a(c2176b.f7121d.m4529e(i9), c2176b.f7121d.m4530f(i9), true);
                    }
                    m4559r(this.f7139o);
                    if (m4543a.f7147d == -1) {
                        if (c2176b.f7118a == m4543a && (m4538f = c2176b.m4538f(null, m4543a)) != null) {
                            c2176b.m4539g(m4538f);
                        }
                        if (!c2176b.f7122e) {
                            c2176b.f7118a.m4570e(this, c2176b);
                        }
                        ((C0483c) c0247h.f885b).m1090b(c2176b);
                        this.f7134j--;
                    }
                    z2 = true;
                    c2180f = c2176b.f7118a;
                    if (c2180f != null) {
                        return;
                    }
                    if (c2180f.f7156m != 1 && c2176b.f7119b < 0.0f) {
                        return;
                    }
                }
            }
            z2 = false;
            c2180f = c2176b.f7118a;
            if (c2180f != null) {
            }
        }
        if (z2) {
            return;
        }
        m4550h(c2176b);
    }

    /* renamed from: d */
    public final void m4546d(C2180f c2180f, int i) {
        int i3 = c2180f.f7147d;
        if (i3 == -1) {
            c2180f.m4569d(this, i);
            for (int i4 = 0; i4 < this.f7126b + 1; i4++) {
                C2180f c2180f2 = ((C2180f[]) this.f7136l.f887d)[i4];
            }
            return;
        }
        if (i3 == -1) {
            C2176b m4554l = m4554l();
            m4554l.f7118a = c2180f;
            float f3 = i;
            c2180f.f7149f = f3;
            m4554l.f7119b = f3;
            m4554l.f7122e = true;
            m4545c(m4554l);
            return;
        }
        C2176b c2176b = this.f7130f[i3];
        if (c2176b.f7122e) {
            c2176b.f7119b = i;
            return;
        }
        if (c2176b.f7121d.m4528d() == 0) {
            c2176b.f7122e = true;
            c2176b.f7119b = i;
            return;
        }
        C2176b m4554l2 = m4554l();
        if (i < 0) {
            m4554l2.f7119b = i * (-1);
            m4554l2.f7121d.m4531g(c2180f, 1.0f);
        } else {
            m4554l2.f7119b = i;
            m4554l2.f7121d.m4531g(c2180f, -1.0f);
        }
        m4545c(m4554l2);
    }

    /* renamed from: e */
    public final void m4547e(C2180f c2180f, C2180f c2180f2, int i, int i3) {
        if (i3 == 8 && c2180f2.f7150g && c2180f.f7147d == -1) {
            c2180f.m4569d(this, c2180f2.f7149f + i);
            return;
        }
        C2176b m4554l = m4554l();
        boolean z2 = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z2 = true;
            }
            m4554l.f7119b = i;
        }
        if (z2) {
            m4554l.f7121d.m4531g(c2180f, 1.0f);
            m4554l.f7121d.m4531g(c2180f2, -1.0f);
        } else {
            m4554l.f7121d.m4531g(c2180f, -1.0f);
            m4554l.f7121d.m4531g(c2180f2, 1.0f);
        }
        if (i3 != 8) {
            m4554l.m4533a(this, i3);
        }
        m4545c(m4554l);
    }

    /* renamed from: f */
    public final void m4548f(C2180f c2180f, C2180f c2180f2, int i, int i3) {
        C2176b m4554l = m4554l();
        C2180f m4555m = m4555m();
        m4555m.f7148e = 0;
        m4554l.m4534b(c2180f, c2180f2, m4555m, i);
        if (i3 != 8) {
            m4554l.f7121d.m4531g(m4552j(i3), (int) (m4554l.f7121d.m4527c(m4555m) * (-1.0f)));
        }
        m4545c(m4554l);
    }

    /* renamed from: g */
    public final void m4549g(C2180f c2180f, C2180f c2180f2, int i, int i3) {
        C2176b m4554l = m4554l();
        C2180f m4555m = m4555m();
        m4555m.f7148e = 0;
        m4554l.m4535c(c2180f, c2180f2, m4555m, i);
        if (i3 != 8) {
            m4554l.f7121d.m4531g(m4552j(i3), (int) (m4554l.f7121d.m4527c(m4555m) * (-1.0f)));
        }
        m4545c(m4554l);
    }

    /* renamed from: h */
    public final void m4550h(C2176b c2176b) {
        int i;
        if (c2176b.f7122e) {
            c2176b.f7118a.m4569d(this, c2176b.f7119b);
        } else {
            C2176b[] c2176bArr = this.f7130f;
            int i3 = this.f7134j;
            c2176bArr[i3] = c2176b;
            C2180f c2180f = c2176b.f7118a;
            c2180f.f7147d = i3;
            this.f7134j = i3 + 1;
            c2180f.m4570e(this, c2176b);
        }
        if (this.f7125a) {
            int i4 = 0;
            while (i4 < this.f7134j) {
                if (this.f7130f[i4] == null) {
                    System.out.println("WTF");
                }
                C2176b c2176b2 = this.f7130f[i4];
                if (c2176b2 != null && c2176b2.f7122e) {
                    c2176b2.f7118a.m4569d(this, c2176b2.f7119b);
                    ((C0483c) this.f7136l.f885b).m1090b(c2176b2);
                    this.f7130f[i4] = null;
                    int i5 = i4 + 1;
                    int i6 = i5;
                    while (true) {
                        i = this.f7134j;
                        if (i5 >= i) {
                            break;
                        }
                        C2176b[] c2176bArr2 = this.f7130f;
                        int i7 = i5 - 1;
                        C2176b c2176b3 = c2176bArr2[i5];
                        c2176bArr2[i7] = c2176b3;
                        C2180f c2180f2 = c2176b3.f7118a;
                        if (c2180f2.f7147d == i5) {
                            c2180f2.f7147d = i7;
                        }
                        i6 = i5;
                        i5++;
                    }
                    if (i6 < i) {
                        this.f7130f[i6] = null;
                    }
                    this.f7134j = i - 1;
                    i4--;
                }
                i4++;
            }
            this.f7125a = false;
        }
    }

    /* renamed from: i */
    public final void m4551i() {
        for (int i = 0; i < this.f7134j; i++) {
            C2176b c2176b = this.f7130f[i];
            c2176b.f7118a.f7149f = c2176b.f7119b;
        }
    }

    /* renamed from: j */
    public final C2180f m4552j(int i) {
        if (this.f7133i + 1 >= this.f7129e) {
            m4556o();
        }
        C2180f m4543a = m4543a(4);
        int i3 = this.f7126b + 1;
        this.f7126b = i3;
        this.f7133i++;
        m4543a.f7146c = i3;
        m4543a.f7148e = i;
        ((C2180f[]) this.f7136l.f887d)[i3] = m4543a;
        C2178d c2178d = this.f7127c;
        c2178d.f7143i.f709c = m4543a;
        float[] fArr = m4543a.f7152i;
        Arrays.fill(fArr, 0.0f);
        fArr[m4543a.f7148e] = 1.0f;
        c2178d.m4562j(m4543a);
        return m4543a;
    }

    /* renamed from: k */
    public final C2180f m4553k(Object obj) {
        C2180f c2180f = null;
        if (obj == null) {
            return null;
        }
        if (this.f7133i + 1 >= this.f7129e) {
            m4556o();
        }
        if (obj instanceof C2239c) {
            C2239c c2239c = (C2239c) obj;
            c2180f = c2239c.f7359i;
            if (c2180f == null) {
                c2239c.m4665k();
                c2180f = c2239c.f7359i;
            }
            int i = c2180f.f7146c;
            C0247h c0247h = this.f7136l;
            if (i == -1 || i > this.f7126b || ((C2180f[]) c0247h.f887d)[i] == null) {
                if (i != -1) {
                    c2180f.m4568c();
                }
                int i3 = this.f7126b + 1;
                this.f7126b = i3;
                this.f7133i++;
                c2180f.f7146c = i3;
                c2180f.f7156m = 1;
                ((C2180f[]) c0247h.f887d)[i3] = c2180f;
            }
        }
        return c2180f;
    }

    /* renamed from: l */
    public final C2176b m4554l() {
        Object obj;
        C0247h c0247h = this.f7136l;
        C0483c c0483c = (C0483c) c0247h.f885b;
        int i = c0483c.f1778b;
        if (i > 0) {
            int i3 = i - 1;
            Object[] objArr = c0483c.f1777a;
            obj = objArr[i3];
            objArr[i3] = null;
            c0483c.f1778b = i3;
        } else {
            obj = null;
        }
        C2176b c2176b = (C2176b) obj;
        if (c2176b == null) {
            return new C2176b(c0247h);
        }
        c2176b.f7118a = null;
        c2176b.f7121d.m4526b();
        c2176b.f7119b = 0.0f;
        c2176b.f7122e = false;
        return c2176b;
    }

    /* renamed from: m */
    public final C2180f m4555m() {
        if (this.f7133i + 1 >= this.f7129e) {
            m4556o();
        }
        C2180f m4543a = m4543a(3);
        int i = this.f7126b + 1;
        this.f7126b = i;
        this.f7133i++;
        m4543a.f7146c = i;
        ((C2180f[]) this.f7136l.f887d)[i] = m4543a;
        return m4543a;
    }

    /* renamed from: o */
    public final void m4556o() {
        int i = this.f7128d * 2;
        this.f7128d = i;
        this.f7130f = (C2176b[]) Arrays.copyOf(this.f7130f, i);
        C0247h c0247h = this.f7136l;
        c0247h.f887d = (C2180f[]) Arrays.copyOf((C2180f[]) c0247h.f887d, this.f7128d);
        int i3 = this.f7128d;
        this.f7132h = new boolean[i3];
        this.f7129e = i3;
        this.f7135k = i3;
    }

    /* renamed from: p */
    public final void m4557p() {
        C2178d c2178d = this.f7127c;
        if (c2178d.mo4537e()) {
            m4551i();
            return;
        }
        if (!this.f7131g) {
            m4558q(c2178d);
            return;
        }
        for (int i = 0; i < this.f7134j; i++) {
            if (!this.f7130f[i].f7122e) {
                m4558q(c2178d);
                return;
            }
        }
        m4551i();
    }

    /* renamed from: q */
    public final void m4558q(C2178d c2178d) {
        int i = 0;
        while (true) {
            if (i >= this.f7134j) {
                break;
            }
            C2176b c2176b = this.f7130f[i];
            int i3 = 1;
            if (c2176b.f7118a.f7156m != 1) {
                float f3 = 0.0f;
                if (c2176b.f7119b < 0.0f) {
                    boolean z2 = false;
                    int i4 = 0;
                    while (!z2) {
                        i4 += i3;
                        float f4 = Float.MAX_VALUE;
                        int i5 = -1;
                        int i6 = -1;
                        int i7 = 0;
                        int i8 = 0;
                        while (i7 < this.f7134j) {
                            C2176b c2176b2 = this.f7130f[i7];
                            if (c2176b2.f7118a.f7156m != i3 && !c2176b2.f7122e && c2176b2.f7119b < f3) {
                                int m4528d = c2176b2.f7121d.m4528d();
                                int i9 = 0;
                                while (i9 < m4528d) {
                                    C2180f m4529e = c2176b2.f7121d.m4529e(i9);
                                    float m4527c = c2176b2.f7121d.m4527c(m4529e);
                                    if (m4527c > f3) {
                                        for (int i10 = 0; i10 < 9; i10++) {
                                            float f5 = m4529e.f7151h[i10] / m4527c;
                                            if ((f5 < f4 && i10 == i8) || i10 > i8) {
                                                i8 = i10;
                                                i6 = m4529e.f7146c;
                                                i5 = i7;
                                                f4 = f5;
                                            }
                                        }
                                    }
                                    i9++;
                                    f3 = 0.0f;
                                }
                            }
                            i7++;
                            f3 = 0.0f;
                            i3 = 1;
                        }
                        if (i5 != -1) {
                            C2176b c2176b3 = this.f7130f[i5];
                            c2176b3.f7118a.f7147d = -1;
                            c2176b3.m4539g(((C2180f[]) this.f7136l.f887d)[i6]);
                            C2180f c2180f = c2176b3.f7118a;
                            c2180f.f7147d = i5;
                            c2180f.m4570e(this, c2176b3);
                        } else {
                            z2 = true;
                        }
                        if (i4 > this.f7133i / 2) {
                            z2 = true;
                        }
                        f3 = 0.0f;
                        i3 = 1;
                    }
                }
            }
            i++;
        }
        m4559r(c2178d);
        m4551i();
    }

    /* renamed from: r */
    public final void m4559r(C2176b c2176b) {
        boolean z2;
        int i = 0;
        for (int i3 = 0; i3 < this.f7133i; i3++) {
            this.f7132h[i3] = false;
        }
        boolean z3 = false;
        int i4 = 0;
        while (!z3) {
            int i5 = 1;
            i4++;
            if (i4 >= this.f7133i * 2) {
                return;
            }
            C2180f c2180f = c2176b.f7118a;
            if (c2180f != null) {
                this.f7132h[c2180f.f7146c] = true;
            }
            C2180f mo4536d = c2176b.mo4536d(this.f7132h);
            if (mo4536d != null) {
                boolean[] zArr = this.f7132h;
                int i6 = mo4536d.f7146c;
                if (zArr[i6]) {
                    return;
                } else {
                    zArr[i6] = true;
                }
            }
            if (mo4536d != null) {
                float f3 = Float.MAX_VALUE;
                int i7 = i;
                int i8 = -1;
                while (i7 < this.f7134j) {
                    C2176b c2176b2 = this.f7130f[i7];
                    if (c2176b2.f7118a.f7156m != i5 && !c2176b2.f7122e) {
                        C2175a c2175a = c2176b2.f7121d;
                        int i9 = c2175a.f7115h;
                        if (i9 != -1) {
                            for (int i10 = 0; i9 != -1 && i10 < c2175a.f7108a; i10++) {
                                if (c2175a.f7112e[i9] == mo4536d.f7146c) {
                                    z2 = true;
                                    break;
                                }
                                i9 = c2175a.f7113f[i9];
                            }
                        }
                        z2 = false;
                        if (z2) {
                            float m4527c = c2176b2.f7121d.m4527c(mo4536d);
                            if (m4527c < 0.0f) {
                                float f4 = (-c2176b2.f7119b) / m4527c;
                                if (f4 < f3) {
                                    f3 = f4;
                                    i8 = i7;
                                }
                            }
                        }
                    }
                    i7++;
                    i5 = 1;
                }
                if (i8 > -1) {
                    C2176b c2176b3 = this.f7130f[i8];
                    c2176b3.f7118a.f7147d = -1;
                    c2176b3.m4539g(mo4536d);
                    C2180f c2180f2 = c2176b3.f7118a;
                    c2180f2.f7147d = i8;
                    c2180f2.m4570e(this, c2176b3);
                }
            } else {
                z3 = true;
            }
            i = 0;
        }
    }

    /* renamed from: s */
    public final void m4560s() {
        for (int i = 0; i < this.f7134j; i++) {
            C2176b c2176b = this.f7130f[i];
            if (c2176b != null) {
                ((C0483c) this.f7136l.f885b).m1090b(c2176b);
            }
            this.f7130f[i] = null;
        }
    }

    /* renamed from: t */
    public final void m4561t() {
        C0247h c0247h;
        int i = 0;
        while (true) {
            c0247h = this.f7136l;
            C2180f[] c2180fArr = (C2180f[]) c0247h.f887d;
            if (i >= c2180fArr.length) {
                break;
            }
            C2180f c2180f = c2180fArr[i];
            if (c2180f != null) {
                c2180f.m4568c();
            }
            i++;
        }
        C0483c c0483c = (C0483c) c0247h.f886c;
        C2180f[] c2180fArr2 = this.f7137m;
        int i3 = this.f7138n;
        c0483c.getClass();
        if (i3 > c2180fArr2.length) {
            i3 = c2180fArr2.length;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            C2180f c2180f2 = c2180fArr2[i4];
            int i5 = c0483c.f1778b;
            Object[] objArr = c0483c.f1777a;
            if (i5 < objArr.length) {
                objArr[i5] = c2180f2;
                c0483c.f1778b = i5 + 1;
            }
        }
        this.f7138n = 0;
        Arrays.fill((C2180f[]) c0247h.f887d, (Object) null);
        this.f7126b = 0;
        C2178d c2178d = this.f7127c;
        c2178d.f7142h = 0;
        c2178d.f7119b = 0.0f;
        this.f7133i = 1;
        for (int i6 = 0; i6 < this.f7134j; i6++) {
            C2176b c2176b = this.f7130f[i6];
        }
        m4560s();
        this.f7134j = 0;
        this.f7139o = new C2176b(c0247h);
    }
}
