package p168u;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import p026G1.C0247h;
import p164t.AbstractC2059a;

/* renamed from: u.b */
/* loaded from: classes.dex */
public class C2176b {

    /* renamed from: d */
    public final C2175a f7121d;

    /* renamed from: a */
    public C2180f f7118a = null;

    /* renamed from: b */
    public float f7119b = 0.0f;

    /* renamed from: c */
    public final ArrayList f7120c = new ArrayList();

    /* renamed from: e */
    public boolean f7122e = false;

    public C2176b(C0247h c0247h) {
        this.f7121d = new C2175a(this, c0247h);
    }

    /* renamed from: a */
    public final void m4533a(C2177c c2177c, int i) {
        this.f7121d.m4531g(c2177c.m4552j(i), 1.0f);
        this.f7121d.m4531g(c2177c.m4552j(i), -1.0f);
    }

    /* renamed from: b */
    public final void m4534b(C2180f c2180f, C2180f c2180f2, C2180f c2180f3, int i) {
        boolean z2 = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z2 = true;
            }
            this.f7119b = i;
        }
        if (z2) {
            this.f7121d.m4531g(c2180f, 1.0f);
            this.f7121d.m4531g(c2180f2, -1.0f);
            this.f7121d.m4531g(c2180f3, -1.0f);
        } else {
            this.f7121d.m4531g(c2180f, -1.0f);
            this.f7121d.m4531g(c2180f2, 1.0f);
            this.f7121d.m4531g(c2180f3, 1.0f);
        }
    }

    /* renamed from: c */
    public final void m4535c(C2180f c2180f, C2180f c2180f2, C2180f c2180f3, int i) {
        boolean z2 = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z2 = true;
            }
            this.f7119b = i;
        }
        if (z2) {
            this.f7121d.m4531g(c2180f, 1.0f);
            this.f7121d.m4531g(c2180f2, -1.0f);
            this.f7121d.m4531g(c2180f3, 1.0f);
        } else {
            this.f7121d.m4531g(c2180f, -1.0f);
            this.f7121d.m4531g(c2180f2, 1.0f);
            this.f7121d.m4531g(c2180f3, -1.0f);
        }
    }

    /* renamed from: d */
    public C2180f mo4536d(boolean[] zArr) {
        return m4538f(zArr, null);
    }

    /* renamed from: e */
    public boolean mo4537e() {
        return this.f7118a == null && this.f7119b == 0.0f && this.f7121d.m4528d() == 0;
    }

    /* renamed from: f */
    public final C2180f m4538f(boolean[] zArr, C2180f c2180f) {
        int i;
        int m4528d = this.f7121d.m4528d();
        C2180f c2180f2 = null;
        float f3 = 0.0f;
        for (int i3 = 0; i3 < m4528d; i3++) {
            float m4530f = this.f7121d.m4530f(i3);
            if (m4530f < 0.0f) {
                C2180f m4529e = this.f7121d.m4529e(i3);
                if ((zArr == null || !zArr[m4529e.f7146c]) && m4529e != c2180f && (((i = m4529e.f7156m) == 3 || i == 4) && m4530f < f3)) {
                    f3 = m4530f;
                    c2180f2 = m4529e;
                }
            }
        }
        return c2180f2;
    }

    /* renamed from: g */
    public final void m4539g(C2180f c2180f) {
        C2180f c2180f2 = this.f7118a;
        if (c2180f2 != null) {
            this.f7121d.m4531g(c2180f2, -1.0f);
            this.f7118a.f7147d = -1;
            this.f7118a = null;
        }
        float m4532h = this.f7121d.m4532h(c2180f, true) * (-1.0f);
        this.f7118a = c2180f;
        if (m4532h == 1.0f) {
            return;
        }
        this.f7119b /= m4532h;
        C2175a c2175a = this.f7121d;
        int i = c2175a.f7115h;
        for (int i3 = 0; i != -1 && i3 < c2175a.f7108a; i3++) {
            float[] fArr = c2175a.f7114g;
            fArr[i] = fArr[i] / m4532h;
            i = c2175a.f7113f[i];
        }
    }

    /* renamed from: h */
    public final void m4540h(C2177c c2177c, C2180f c2180f, boolean z2) {
        if (c2180f == null || !c2180f.f7150g) {
            return;
        }
        float m4527c = this.f7121d.m4527c(c2180f);
        this.f7119b = (c2180f.f7149f * m4527c) + this.f7119b;
        this.f7121d.m4532h(c2180f, z2);
        if (z2) {
            c2180f.m4567b(this);
        }
        if (this.f7121d.m4528d() == 0) {
            this.f7122e = true;
            c2177c.f7125a = true;
        }
    }

    /* renamed from: i */
    public void mo4541i(C2177c c2177c, C2176b c2176b, boolean z2) {
        C2175a c2175a = this.f7121d;
        c2175a.getClass();
        float m4527c = c2175a.m4527c(c2176b.f7118a);
        c2175a.m4532h(c2176b.f7118a, z2);
        C2175a c2175a2 = c2176b.f7121d;
        int m4528d = c2175a2.m4528d();
        for (int i = 0; i < m4528d; i++) {
            C2180f m4529e = c2175a2.m4529e(i);
            c2175a.m4525a(m4529e, c2175a2.m4527c(m4529e) * m4527c, z2);
        }
        this.f7119b = (c2176b.f7119b * m4527c) + this.f7119b;
        if (z2) {
            c2176b.f7118a.m4567b(this);
        }
        if (this.f7118a == null || this.f7121d.m4528d() != 0) {
            return;
        }
        this.f7122e = true;
        c2177c.f7125a = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z2;
        String m4317a = AbstractC2059a.m4317a(this.f7118a == null ? "0" : GeminiConstants.RELEASE_API_KEY + this.f7118a, " = ");
        if (this.f7119b != 0.0f) {
            m4317a = m4317a + this.f7119b;
            z2 = true;
        } else {
            z2 = false;
        }
        int m4528d = this.f7121d.m4528d();
        for (int i = 0; i < m4528d; i++) {
            C2180f m4529e = this.f7121d.m4529e(i);
            if (m4529e != null) {
                float m4530f = this.f7121d.m4530f(i);
                if (m4530f != 0.0f) {
                    String c2180f = m4529e.toString();
                    if (!z2) {
                        if (m4530f < 0.0f) {
                            m4317a = AbstractC2059a.m4317a(m4317a, "- ");
                            m4530f *= -1.0f;
                        }
                        m4317a = m4530f == 1.0f ? AbstractC2059a.m4317a(m4317a, c2180f) : m4317a + m4530f + " " + c2180f;
                        z2 = true;
                    } else if (m4530f > 0.0f) {
                        m4317a = AbstractC2059a.m4317a(m4317a, " + ");
                        if (m4530f == 1.0f) {
                        }
                        z2 = true;
                    } else {
                        m4317a = AbstractC2059a.m4317a(m4317a, " - ");
                        m4530f *= -1.0f;
                        if (m4530f == 1.0f) {
                        }
                        z2 = true;
                    }
                }
            }
        }
        return !z2 ? AbstractC2059a.m4317a(m4317a, "0.0") : m4317a;
    }
}
