package p176w;

import java.util.ArrayList;
import p168u.AbstractC2179e;
import p168u.C2176b;
import p168u.C2177c;
import p168u.C2180f;

/* renamed from: w.h */
/* loaded from: classes.dex */
public final class C2244h extends C2240d {

    /* renamed from: q0 */
    public float f7504q0 = -1.0f;

    /* renamed from: r0 */
    public int f7505r0 = -1;

    /* renamed from: s0 */
    public int f7506s0 = -1;

    /* renamed from: t0 */
    public C2239c f7507t0 = this.f7369J;

    /* renamed from: u0 */
    public int f7508u0 = 0;

    /* renamed from: v0 */
    public boolean f7509v0;

    public C2244h() {
        this.f7377R.clear();
        this.f7377R.add(this.f7507t0);
        int length = this.f7376Q.length;
        for (int i = 0; i < length; i++) {
            this.f7376Q[i] = this.f7507t0;
        }
    }

    @Override // p176w.C2240d
    /* renamed from: A */
    public final boolean mo4649A() {
        return this.f7509v0;
    }

    @Override // p176w.C2240d
    /* renamed from: B */
    public final boolean mo4650B() {
        return this.f7509v0;
    }

    @Override // p176w.C2240d
    /* renamed from: Q */
    public final void mo4683Q(C2177c c2177c, boolean z2) {
        if (this.f7379T == null) {
            return;
        }
        C2239c c2239c = this.f7507t0;
        c2177c.getClass();
        int m4542n = C2177c.m4542n(c2239c);
        if (this.f7508u0 == 1) {
            this.f7384Y = m4542n;
            this.f7385Z = 0;
            m4678L(this.f7379T.m4692k());
            m4681O(0);
            return;
        }
        this.f7384Y = 0;
        this.f7385Z = m4542n;
        m4681O(this.f7379T.m4696q());
        m4678L(0);
    }

    /* renamed from: R */
    public final void m4722R(int i) {
        this.f7507t0.m4666l(i);
        this.f7509v0 = true;
    }

    /* renamed from: S */
    public final void m4723S(int i) {
        if (this.f7508u0 == i) {
            return;
        }
        this.f7508u0 = i;
        ArrayList arrayList = this.f7377R;
        arrayList.clear();
        if (this.f7508u0 == 1) {
            this.f7507t0 = this.f7368I;
        } else {
            this.f7507t0 = this.f7369J;
        }
        arrayList.add(this.f7507t0);
        C2239c[] c2239cArr = this.f7376Q;
        int length = c2239cArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            c2239cArr[i3] = this.f7507t0;
        }
    }

    @Override // p176w.C2240d
    /* renamed from: b */
    public final void mo4653b(C2177c c2177c, boolean z2) {
        C2241e c2241e = (C2241e) this.f7379T;
        if (c2241e == null) {
            return;
        }
        Object mo4690i = c2241e.mo4690i(2);
        Object mo4690i2 = c2241e.mo4690i(4);
        C2240d c2240d = this.f7379T;
        boolean z3 = c2240d != null && c2240d.f7417p0[0] == 2;
        if (this.f7508u0 == 0) {
            mo4690i = c2241e.mo4690i(3);
            mo4690i2 = c2241e.mo4690i(5);
            C2240d c2240d2 = this.f7379T;
            z3 = c2240d2 != null && c2240d2.f7417p0[1] == 2;
        }
        if (this.f7509v0) {
            C2239c c2239c = this.f7507t0;
            if (c2239c.f7353c) {
                C2180f m4553k = c2177c.m4553k(c2239c);
                c2177c.m4546d(m4553k, this.f7507t0.m4658d());
                if (this.f7505r0 != -1) {
                    if (z3) {
                        c2177c.m4548f(c2177c.m4553k(mo4690i2), m4553k, 0, 5);
                    }
                } else if (this.f7506s0 != -1 && z3) {
                    C2180f m4553k2 = c2177c.m4553k(mo4690i2);
                    c2177c.m4548f(m4553k, c2177c.m4553k(mo4690i), 0, 5);
                    c2177c.m4548f(m4553k2, m4553k, 0, 5);
                }
                this.f7509v0 = false;
                return;
            }
        }
        if (this.f7505r0 != -1) {
            C2180f m4553k3 = c2177c.m4553k(this.f7507t0);
            c2177c.m4547e(m4553k3, c2177c.m4553k(mo4690i), this.f7505r0, 8);
            if (z3) {
                c2177c.m4548f(c2177c.m4553k(mo4690i2), m4553k3, 0, 5);
                return;
            }
            return;
        }
        if (this.f7506s0 != -1) {
            C2180f m4553k4 = c2177c.m4553k(this.f7507t0);
            C2180f m4553k5 = c2177c.m4553k(mo4690i2);
            c2177c.m4547e(m4553k4, m4553k5, -this.f7506s0, 8);
            if (z3) {
                c2177c.m4548f(m4553k4, c2177c.m4553k(mo4690i), 0, 5);
                c2177c.m4548f(m4553k5, m4553k4, 0, 5);
                return;
            }
            return;
        }
        if (this.f7504q0 != -1.0f) {
            C2180f m4553k6 = c2177c.m4553k(this.f7507t0);
            C2180f m4553k7 = c2177c.m4553k(mo4690i2);
            float f3 = this.f7504q0;
            C2176b m4554l = c2177c.m4554l();
            m4554l.f7121d.m4531g(m4553k6, -1.0f);
            m4554l.f7121d.m4531g(m4553k7, f3);
            c2177c.m4545c(m4554l);
        }
    }

    @Override // p176w.C2240d
    /* renamed from: c */
    public final boolean mo4654c() {
        return true;
    }

    @Override // p176w.C2240d
    /* renamed from: i */
    public final C2239c mo4690i(int i) {
        int m4564a = AbstractC2179e.m4564a(i);
        if (m4564a != 1) {
            if (m4564a != 2) {
                if (m4564a != 3) {
                    if (m4564a != 4) {
                        return null;
                    }
                }
            }
            if (this.f7508u0 == 0) {
                return this.f7507t0;
            }
            return null;
        }
        if (this.f7508u0 == 1) {
            return this.f7507t0;
        }
        return null;
    }
}
