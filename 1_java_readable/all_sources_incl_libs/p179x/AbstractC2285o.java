package p179x;

import p168u.AbstractC2179e;
import p176w.C2239c;
import p176w.C2240d;

/* renamed from: x.o */
/* loaded from: classes.dex */
public abstract class AbstractC2285o implements InterfaceC2274d {

    /* renamed from: a */
    public int f7634a;

    /* renamed from: b */
    public C2240d f7635b;

    /* renamed from: c */
    public C2282l f7636c;

    /* renamed from: d */
    public int f7637d;

    /* renamed from: e */
    public final C2277g f7638e = new C2277g(this);

    /* renamed from: f */
    public int f7639f = 0;

    /* renamed from: g */
    public boolean f7640g = false;

    /* renamed from: h */
    public final C2276f f7641h = new C2276f(this);

    /* renamed from: i */
    public final C2276f f7642i = new C2276f(this);

    /* renamed from: j */
    public int f7643j = 1;

    public AbstractC2285o(C2240d c2240d) {
        this.f7635b = c2240d;
    }

    /* renamed from: b */
    public static void m4789b(C2276f c2276f, C2276f c2276f2, int i) {
        c2276f.f7620l.add(c2276f2);
        c2276f.f7614f = i;
        c2276f2.f7619k.add(c2276f);
    }

    /* renamed from: h */
    public static C2276f m4790h(C2239c c2239c) {
        C2239c c2239c2 = c2239c.f7356f;
        if (c2239c2 == null) {
            return null;
        }
        int m4564a = AbstractC2179e.m4564a(c2239c2.f7355e);
        C2240d c2240d = c2239c2.f7354d;
        if (m4564a == 1) {
            return c2240d.f7392d.f7641h;
        }
        if (m4564a == 2) {
            return c2240d.f7394e.f7641h;
        }
        if (m4564a == 3) {
            return c2240d.f7392d.f7642i;
        }
        if (m4564a == 4) {
            return c2240d.f7394e.f7642i;
        }
        if (m4564a != 5) {
            return null;
        }
        return c2240d.f7394e.f7626k;
    }

    /* renamed from: i */
    public static C2276f m4791i(C2239c c2239c, int i) {
        C2239c c2239c2 = c2239c.f7356f;
        if (c2239c2 == null) {
            return null;
        }
        C2240d c2240d = c2239c2.f7354d;
        AbstractC2285o abstractC2285o = i == 0 ? c2240d.f7392d : c2240d.f7394e;
        int m4564a = AbstractC2179e.m4564a(c2239c2.f7355e);
        if (m4564a == 1 || m4564a == 2) {
            return abstractC2285o.f7641h;
        }
        if (m4564a == 3 || m4564a == 4) {
            return abstractC2285o.f7642i;
        }
        return null;
    }

    /* renamed from: c */
    public final void m4792c(C2276f c2276f, C2276f c2276f2, int i, C2277g c2277g) {
        c2276f.f7620l.add(c2276f2);
        c2276f.f7620l.add(this.f7638e);
        c2276f.f7616h = i;
        c2276f.f7617i = c2277g;
        c2276f2.f7619k.add(c2276f);
        c2277g.f7619k.add(c2276f);
    }

    /* renamed from: d */
    public abstract void mo4753d();

    /* renamed from: e */
    public abstract void mo4754e();

    /* renamed from: f */
    public abstract void mo4755f();

    /* renamed from: g */
    public final int m4793g(int i, int i3) {
        int max;
        if (i3 == 0) {
            C2240d c2240d = this.f7635b;
            int i4 = c2240d.f7423v;
            max = Math.max(c2240d.f7422u, i);
            if (i4 > 0) {
                max = Math.min(i4, i);
            }
            if (max == i) {
                return i;
            }
        } else {
            C2240d c2240d2 = this.f7635b;
            int i5 = c2240d2.f7426y;
            max = Math.max(c2240d2.f7425x, i);
            if (i5 > 0) {
                max = Math.min(i5, i);
            }
            if (max == i) {
                return i;
            }
        }
        return max;
    }

    /* renamed from: j */
    public long mo4756j() {
        if (this.f7638e.f7618j) {
            return r0.f7615g;
        }
        return 0L;
    }

    /* renamed from: k */
    public abstract boolean mo4757k();

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r9.f7634a == 3) goto L50;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4794l(C2239c c2239c, C2239c c2239c2, int i) {
        C2276f m4790h = m4790h(c2239c);
        C2276f m4790h2 = m4790h(c2239c2);
        if (m4790h.f7618j && m4790h2.f7618j) {
            int m4659e = c2239c.m4659e() + m4790h.f7615g;
            int m4659e2 = m4790h2.f7615g - c2239c2.m4659e();
            int i3 = m4659e2 - m4659e;
            C2277g c2277g = this.f7638e;
            if (!c2277g.f7618j && this.f7637d == 3) {
                int i4 = this.f7634a;
                if (i4 == 0) {
                    c2277g.mo4769d(m4793g(i3, i));
                } else if (i4 == 1) {
                    c2277g.mo4769d(Math.min(m4793g(c2277g.f7621m, i), i3));
                } else if (i4 == 2) {
                    C2240d c2240d = this.f7635b;
                    C2240d c2240d2 = c2240d.f7379T;
                    if (c2240d2 != null) {
                        if ((i == 0 ? c2240d2.f7392d : c2240d2.f7394e).f7638e.f7618j) {
                            c2277g.mo4769d(m4793g((int) ((r6.f7615g * (i == 0 ? c2240d.f7424w : c2240d.f7427z)) + 0.5f), i));
                        }
                    }
                } else if (i4 == 3) {
                    C2240d c2240d3 = this.f7635b;
                    AbstractC2285o abstractC2285o = c2240d3.f7392d;
                    if (abstractC2285o.f7637d == 3 && abstractC2285o.f7634a == 3) {
                        C2283m c2283m = c2240d3.f7394e;
                        if (c2283m.f7637d == 3) {
                        }
                    }
                    if (i == 0) {
                        abstractC2285o = c2240d3.f7394e;
                    }
                    if (abstractC2285o.f7638e.f7618j) {
                        float f3 = c2240d3.f7382W;
                        c2277g.mo4769d(i == 1 ? (int) ((r6.f7615g / f3) + 0.5f) : (int) ((f3 * r6.f7615g) + 0.5f));
                    }
                }
            }
            if (c2277g.f7618j) {
                int i5 = c2277g.f7615g;
                C2276f c2276f = this.f7642i;
                C2276f c2276f2 = this.f7641h;
                if (i5 == i3) {
                    c2276f2.mo4769d(m4659e);
                    c2276f.mo4769d(m4659e2);
                    return;
                }
                C2240d c2240d4 = this.f7635b;
                float f4 = i == 0 ? c2240d4.f7393d0 : c2240d4.f7395e0;
                if (m4790h == m4790h2) {
                    m4659e = m4790h.f7615g;
                    m4659e2 = m4790h2.f7615g;
                    f4 = 0.5f;
                }
                c2276f2.mo4769d((int) ((((m4659e2 - m4659e) - i5) * f4) + m4659e + 0.5f));
                c2276f.mo4769d(c2276f2.f7615g + c2277g.f7615g);
            }
        }
    }
}
