package p179x;

import p168u.AbstractC2179e;
import p176w.AbstractC2245i;
import p176w.C2239c;
import p176w.C2240d;

/* renamed from: x.m */
/* loaded from: classes.dex */
public final class C2283m extends AbstractC2285o {

    /* renamed from: k */
    public C2276f f7626k;

    /* renamed from: l */
    public C2271a f7627l;

    @Override // p179x.InterfaceC2274d
    /* renamed from: a */
    public final void mo4752a(InterfaceC2274d interfaceC2274d) {
        float f3;
        float f4;
        float f5;
        int i;
        if (AbstractC2179e.m4564a(this.f7643j) == 3) {
            C2240d c2240d = this.f7635b;
            m4794l(c2240d.f7369J, c2240d.f7371L, 1);
            return;
        }
        C2277g c2277g = this.f7638e;
        if (c2277g.f7611c && !c2277g.f7618j && this.f7637d == 3) {
            C2240d c2240d2 = this.f7635b;
            int i3 = c2240d2.f7420s;
            if (i3 == 2) {
                C2240d c2240d3 = c2240d2.f7379T;
                if (c2240d3 != null) {
                    if (c2240d3.f7394e.f7638e.f7618j) {
                        c2277g.mo4769d((int) ((r5.f7615g * c2240d2.f7427z) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                C2277g c2277g2 = c2240d2.f7392d.f7638e;
                if (c2277g2.f7618j) {
                    int i4 = c2240d2.f7383X;
                    if (i4 == -1) {
                        f3 = c2277g2.f7615g;
                        f4 = c2240d2.f7382W;
                    } else if (i4 == 0) {
                        f5 = c2277g2.f7615g * c2240d2.f7382W;
                        i = (int) (f5 + 0.5f);
                        c2277g.mo4769d(i);
                    } else if (i4 != 1) {
                        i = 0;
                        c2277g.mo4769d(i);
                    } else {
                        f3 = c2277g2.f7615g;
                        f4 = c2240d2.f7382W;
                    }
                    f5 = f3 / f4;
                    i = (int) (f5 + 0.5f);
                    c2277g.mo4769d(i);
                }
            }
        }
        C2276f c2276f = this.f7641h;
        if (c2276f.f7611c) {
            C2276f c2276f2 = this.f7642i;
            if (c2276f2.f7611c) {
                if (c2276f.f7618j && c2276f2.f7618j && c2277g.f7618j) {
                    return;
                }
                if (!c2277g.f7618j && this.f7637d == 3) {
                    C2240d c2240d4 = this.f7635b;
                    if (c2240d4.f7419r == 0 && !c2240d4.m4704y()) {
                        C2276f c2276f3 = (C2276f) c2276f.f7620l.get(0);
                        C2276f c2276f4 = (C2276f) c2276f2.f7620l.get(0);
                        int i5 = c2276f3.f7615g + c2276f.f7614f;
                        int i6 = c2276f4.f7615g + c2276f2.f7614f;
                        c2276f.mo4769d(i5);
                        c2276f2.mo4769d(i6);
                        c2277g.mo4769d(i6 - i5);
                        return;
                    }
                }
                if (!c2277g.f7618j && this.f7637d == 3 && this.f7634a == 1 && c2276f.f7620l.size() > 0 && c2276f2.f7620l.size() > 0) {
                    C2276f c2276f5 = (C2276f) c2276f.f7620l.get(0);
                    int i7 = (((C2276f) c2276f2.f7620l.get(0)).f7615g + c2276f2.f7614f) - (c2276f5.f7615g + c2276f.f7614f);
                    int i8 = c2277g.f7621m;
                    if (i7 < i8) {
                        c2277g.mo4769d(i7);
                    } else {
                        c2277g.mo4769d(i8);
                    }
                }
                if (c2277g.f7618j && c2276f.f7620l.size() > 0 && c2276f2.f7620l.size() > 0) {
                    C2276f c2276f6 = (C2276f) c2276f.f7620l.get(0);
                    C2276f c2276f7 = (C2276f) c2276f2.f7620l.get(0);
                    int i9 = c2276f6.f7615g;
                    int i10 = c2276f.f7614f + i9;
                    int i11 = c2276f7.f7615g;
                    int i12 = c2276f2.f7614f + i11;
                    float f6 = this.f7635b.f7395e0;
                    if (c2276f6 == c2276f7) {
                        f6 = 0.5f;
                    } else {
                        i9 = i10;
                        i11 = i12;
                    }
                    c2276f.mo4769d((int) ((((i11 - i9) - c2277g.f7615g) * f6) + i9 + 0.5f));
                    c2276f2.mo4769d(c2276f.f7615g + c2277g.f7615g);
                }
            }
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: d */
    public final void mo4753d() {
        C2240d c2240d;
        C2240d c2240d2;
        C2240d c2240d3;
        C2240d c2240d4;
        C2240d c2240d5 = this.f7635b;
        boolean z2 = c2240d5.f7386a;
        C2277g c2277g = this.f7638e;
        if (z2) {
            c2277g.mo4769d(c2240d5.m4692k());
        }
        boolean z3 = c2277g.f7618j;
        C2276f c2276f = this.f7642i;
        C2276f c2276f2 = this.f7641h;
        if (!z3) {
            C2240d c2240d6 = this.f7635b;
            this.f7637d = c2240d6.f7417p0[1];
            if (c2240d6.f7364E) {
                this.f7627l = new C2271a(this);
            }
            int i = this.f7637d;
            if (i != 3) {
                if (i == 4 && (c2240d4 = this.f7635b.f7379T) != null && c2240d4.f7417p0[1] == 1) {
                    int m4692k = (c2240d4.m4692k() - this.f7635b.f7369J.m4659e()) - this.f7635b.f7371L.m4659e();
                    AbstractC2285o.m4789b(c2276f2, c2240d4.f7394e.f7641h, this.f7635b.f7369J.m4659e());
                    AbstractC2285o.m4789b(c2276f, c2240d4.f7394e.f7642i, -this.f7635b.f7371L.m4659e());
                    c2277g.mo4769d(m4692k);
                    return;
                }
                if (i == 1) {
                    c2277g.mo4769d(this.f7635b.m4692k());
                }
            }
        } else if (this.f7637d == 4 && (c2240d2 = (c2240d = this.f7635b).f7379T) != null && c2240d2.f7417p0[1] == 1) {
            AbstractC2285o.m4789b(c2276f2, c2240d2.f7394e.f7641h, c2240d.f7369J.m4659e());
            AbstractC2285o.m4789b(c2276f, c2240d2.f7394e.f7642i, -this.f7635b.f7371L.m4659e());
            return;
        }
        boolean z4 = c2277g.f7618j;
        C2276f c2276f3 = this.f7626k;
        if (z4) {
            C2240d c2240d7 = this.f7635b;
            if (c2240d7.f7386a) {
                C2239c[] c2239cArr = c2240d7.f7376Q;
                C2239c c2239c = c2239cArr[2];
                C2239c c2239c2 = c2239c.f7356f;
                if (c2239c2 != null && c2239cArr[3].f7356f != null) {
                    if (c2240d7.m4704y()) {
                        c2276f2.f7614f = this.f7635b.f7376Q[2].m4659e();
                        c2276f.f7614f = -this.f7635b.f7376Q[3].m4659e();
                    } else {
                        C2276f m4790h = AbstractC2285o.m4790h(this.f7635b.f7376Q[2]);
                        if (m4790h != null) {
                            AbstractC2285o.m4789b(c2276f2, m4790h, this.f7635b.f7376Q[2].m4659e());
                        }
                        C2276f m4790h2 = AbstractC2285o.m4790h(this.f7635b.f7376Q[3]);
                        if (m4790h2 != null) {
                            AbstractC2285o.m4789b(c2276f, m4790h2, -this.f7635b.f7376Q[3].m4659e());
                        }
                        c2276f2.f7610b = true;
                        c2276f.f7610b = true;
                    }
                    C2240d c2240d8 = this.f7635b;
                    if (c2240d8.f7364E) {
                        AbstractC2285o.m4789b(c2276f3, c2276f2, c2240d8.f7387a0);
                        return;
                    }
                    return;
                }
                if (c2239c2 != null) {
                    C2276f m4790h3 = AbstractC2285o.m4790h(c2239c);
                    if (m4790h3 != null) {
                        AbstractC2285o.m4789b(c2276f2, m4790h3, this.f7635b.f7376Q[2].m4659e());
                        AbstractC2285o.m4789b(c2276f, c2276f2, c2277g.f7615g);
                        C2240d c2240d9 = this.f7635b;
                        if (c2240d9.f7364E) {
                            AbstractC2285o.m4789b(c2276f3, c2276f2, c2240d9.f7387a0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C2239c c2239c3 = c2239cArr[3];
                if (c2239c3.f7356f != null) {
                    C2276f m4790h4 = AbstractC2285o.m4790h(c2239c3);
                    if (m4790h4 != null) {
                        AbstractC2285o.m4789b(c2276f, m4790h4, -this.f7635b.f7376Q[3].m4659e());
                        AbstractC2285o.m4789b(c2276f2, c2276f, -c2277g.f7615g);
                    }
                    C2240d c2240d10 = this.f7635b;
                    if (c2240d10.f7364E) {
                        AbstractC2285o.m4789b(c2276f3, c2276f2, c2240d10.f7387a0);
                        return;
                    }
                    return;
                }
                C2239c c2239c4 = c2239cArr[4];
                if (c2239c4.f7356f != null) {
                    C2276f m4790h5 = AbstractC2285o.m4790h(c2239c4);
                    if (m4790h5 != null) {
                        AbstractC2285o.m4789b(c2276f3, m4790h5, 0);
                        AbstractC2285o.m4789b(c2276f2, c2276f3, -this.f7635b.f7387a0);
                        AbstractC2285o.m4789b(c2276f, c2276f2, c2277g.f7615g);
                        return;
                    }
                    return;
                }
                if ((c2240d7 instanceof AbstractC2245i) || c2240d7.f7379T == null || c2240d7.mo4690i(7).f7356f != null) {
                    return;
                }
                C2240d c2240d11 = this.f7635b;
                AbstractC2285o.m4789b(c2276f2, c2240d11.f7379T.f7394e.f7641h, c2240d11.m4698s());
                AbstractC2285o.m4789b(c2276f, c2276f2, c2277g.f7615g);
                C2240d c2240d12 = this.f7635b;
                if (c2240d12.f7364E) {
                    AbstractC2285o.m4789b(c2276f3, c2276f2, c2240d12.f7387a0);
                    return;
                }
                return;
            }
        }
        if (z4 || this.f7637d != 3) {
            c2277g.m4767b(this);
        } else {
            C2240d c2240d13 = this.f7635b;
            int i3 = c2240d13.f7420s;
            if (i3 == 2) {
                C2240d c2240d14 = c2240d13.f7379T;
                if (c2240d14 != null) {
                    C2277g c2277g2 = c2240d14.f7394e.f7638e;
                    c2277g.f7620l.add(c2277g2);
                    c2277g2.f7619k.add(c2277g);
                    c2277g.f7610b = true;
                    c2277g.f7619k.add(c2276f2);
                    c2277g.f7619k.add(c2276f);
                }
            } else if (i3 == 3 && !c2240d13.m4704y()) {
                C2240d c2240d15 = this.f7635b;
                if (c2240d15.f7419r != 3) {
                    C2277g c2277g3 = c2240d15.f7392d.f7638e;
                    c2277g.f7620l.add(c2277g3);
                    c2277g3.f7619k.add(c2277g);
                    c2277g.f7610b = true;
                    c2277g.f7619k.add(c2276f2);
                    c2277g.f7619k.add(c2276f);
                }
            }
        }
        C2240d c2240d16 = this.f7635b;
        C2239c[] c2239cArr2 = c2240d16.f7376Q;
        C2239c c2239c5 = c2239cArr2[2];
        C2239c c2239c6 = c2239c5.f7356f;
        if (c2239c6 != null && c2239cArr2[3].f7356f != null) {
            if (c2240d16.m4704y()) {
                c2276f2.f7614f = this.f7635b.f7376Q[2].m4659e();
                c2276f.f7614f = -this.f7635b.f7376Q[3].m4659e();
            } else {
                C2276f m4790h6 = AbstractC2285o.m4790h(this.f7635b.f7376Q[2]);
                C2276f m4790h7 = AbstractC2285o.m4790h(this.f7635b.f7376Q[3]);
                if (m4790h6 != null) {
                    m4790h6.m4767b(this);
                }
                if (m4790h7 != null) {
                    m4790h7.m4767b(this);
                }
                this.f7643j = 4;
            }
            if (this.f7635b.f7364E) {
                m4792c(c2276f3, c2276f2, 1, this.f7627l);
            }
        } else if (c2239c6 != null) {
            C2276f m4790h8 = AbstractC2285o.m4790h(c2239c5);
            if (m4790h8 != null) {
                AbstractC2285o.m4789b(c2276f2, m4790h8, this.f7635b.f7376Q[2].m4659e());
                m4792c(c2276f, c2276f2, 1, c2277g);
                if (this.f7635b.f7364E) {
                    m4792c(c2276f3, c2276f2, 1, this.f7627l);
                }
                if (this.f7637d == 3) {
                    C2240d c2240d17 = this.f7635b;
                    if (c2240d17.f7382W > 0.0f) {
                        C2281k c2281k = c2240d17.f7392d;
                        if (c2281k.f7637d == 3) {
                            c2281k.f7638e.f7619k.add(c2277g);
                            c2277g.f7620l.add(this.f7635b.f7392d.f7638e);
                            c2277g.f7609a = this;
                        }
                    }
                }
            }
        } else {
            C2239c c2239c7 = c2239cArr2[3];
            if (c2239c7.f7356f != null) {
                C2276f m4790h9 = AbstractC2285o.m4790h(c2239c7);
                if (m4790h9 != null) {
                    AbstractC2285o.m4789b(c2276f, m4790h9, -this.f7635b.f7376Q[3].m4659e());
                    m4792c(c2276f2, c2276f, -1, c2277g);
                    if (this.f7635b.f7364E) {
                        m4792c(c2276f3, c2276f2, 1, this.f7627l);
                    }
                }
            } else {
                C2239c c2239c8 = c2239cArr2[4];
                if (c2239c8.f7356f != null) {
                    C2276f m4790h10 = AbstractC2285o.m4790h(c2239c8);
                    if (m4790h10 != null) {
                        AbstractC2285o.m4789b(c2276f3, m4790h10, 0);
                        m4792c(c2276f2, c2276f3, -1, this.f7627l);
                        m4792c(c2276f, c2276f2, 1, c2277g);
                    }
                } else if (!(c2240d16 instanceof AbstractC2245i) && (c2240d3 = c2240d16.f7379T) != null) {
                    AbstractC2285o.m4789b(c2276f2, c2240d3.f7394e.f7641h, c2240d16.m4698s());
                    m4792c(c2276f, c2276f2, 1, c2277g);
                    if (this.f7635b.f7364E) {
                        m4792c(c2276f3, c2276f2, 1, this.f7627l);
                    }
                    if (this.f7637d == 3) {
                        C2240d c2240d18 = this.f7635b;
                        if (c2240d18.f7382W > 0.0f) {
                            C2281k c2281k2 = c2240d18.f7392d;
                            if (c2281k2.f7637d == 3) {
                                c2281k2.f7638e.f7619k.add(c2277g);
                                c2277g.f7620l.add(this.f7635b.f7392d.f7638e);
                                c2277g.f7609a = this;
                            }
                        }
                    }
                }
            }
        }
        if (c2277g.f7620l.size() == 0) {
            c2277g.f7611c = true;
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: e */
    public final void mo4754e() {
        C2276f c2276f = this.f7641h;
        if (c2276f.f7618j) {
            this.f7635b.f7385Z = c2276f.f7615g;
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: f */
    public final void mo4755f() {
        this.f7636c = null;
        this.f7641h.m4768c();
        this.f7642i.m4768c();
        this.f7626k.m4768c();
        this.f7638e.m4768c();
        this.f7640g = false;
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: k */
    public final boolean mo4757k() {
        return this.f7637d != 3 || this.f7635b.f7420s == 0;
    }

    /* renamed from: m */
    public final void m4785m() {
        this.f7640g = false;
        C2276f c2276f = this.f7641h;
        c2276f.m4768c();
        c2276f.f7618j = false;
        C2276f c2276f2 = this.f7642i;
        c2276f2.m4768c();
        c2276f2.f7618j = false;
        C2276f c2276f3 = this.f7626k;
        c2276f3.m4768c();
        c2276f3.f7618j = false;
        this.f7638e.f7618j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f7635b.f7401h0;
    }
}
