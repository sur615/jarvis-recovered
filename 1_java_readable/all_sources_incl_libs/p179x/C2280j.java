package p179x;

import java.util.Iterator;
import p176w.C2237a;
import p176w.C2240d;

/* renamed from: x.j */
/* loaded from: classes.dex */
public final class C2280j extends AbstractC2285o {
    @Override // p179x.InterfaceC2274d
    /* renamed from: a */
    public final void mo4752a(InterfaceC2274d interfaceC2274d) {
        C2237a c2237a = (C2237a) this.f7635b;
        int i = c2237a.f7330s0;
        C2276f c2276f = this.f7641h;
        Iterator it = c2276f.f7620l.iterator();
        int i3 = 0;
        int i4 = -1;
        while (it.hasNext()) {
            int i5 = ((C2276f) it.next()).f7615g;
            if (i4 == -1 || i5 < i4) {
                i4 = i5;
            }
            if (i3 < i5) {
                i3 = i5;
            }
        }
        if (i == 0 || i == 2) {
            c2276f.mo4769d(i4 + c2237a.f7332u0);
        } else {
            c2276f.mo4769d(i3 + c2237a.f7332u0);
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: d */
    public final void mo4753d() {
        C2240d c2240d = this.f7635b;
        if (c2240d instanceof C2237a) {
            C2276f c2276f = this.f7641h;
            c2276f.f7610b = true;
            C2237a c2237a = (C2237a) c2240d;
            int i = c2237a.f7330s0;
            boolean z2 = c2237a.f7331t0;
            int i3 = 0;
            if (i == 0) {
                c2276f.f7613e = 4;
                while (i3 < c2237a.f7511r0) {
                    C2240d c2240d2 = c2237a.f7510q0[i3];
                    if (z2 || c2240d2.f7399g0 != 8) {
                        C2276f c2276f2 = c2240d2.f7392d.f7641h;
                        c2276f2.f7619k.add(c2276f);
                        c2276f.f7620l.add(c2276f2);
                    }
                    i3++;
                }
                m4780m(this.f7635b.f7392d.f7641h);
                m4780m(this.f7635b.f7392d.f7642i);
                return;
            }
            if (i == 1) {
                c2276f.f7613e = 5;
                while (i3 < c2237a.f7511r0) {
                    C2240d c2240d3 = c2237a.f7510q0[i3];
                    if (z2 || c2240d3.f7399g0 != 8) {
                        C2276f c2276f3 = c2240d3.f7392d.f7642i;
                        c2276f3.f7619k.add(c2276f);
                        c2276f.f7620l.add(c2276f3);
                    }
                    i3++;
                }
                m4780m(this.f7635b.f7392d.f7641h);
                m4780m(this.f7635b.f7392d.f7642i);
                return;
            }
            if (i == 2) {
                c2276f.f7613e = 6;
                while (i3 < c2237a.f7511r0) {
                    C2240d c2240d4 = c2237a.f7510q0[i3];
                    if (z2 || c2240d4.f7399g0 != 8) {
                        C2276f c2276f4 = c2240d4.f7394e.f7641h;
                        c2276f4.f7619k.add(c2276f);
                        c2276f.f7620l.add(c2276f4);
                    }
                    i3++;
                }
                m4780m(this.f7635b.f7394e.f7641h);
                m4780m(this.f7635b.f7394e.f7642i);
                return;
            }
            if (i != 3) {
                return;
            }
            c2276f.f7613e = 7;
            while (i3 < c2237a.f7511r0) {
                C2240d c2240d5 = c2237a.f7510q0[i3];
                if (z2 || c2240d5.f7399g0 != 8) {
                    C2276f c2276f5 = c2240d5.f7394e.f7642i;
                    c2276f5.f7619k.add(c2276f);
                    c2276f.f7620l.add(c2276f5);
                }
                i3++;
            }
            m4780m(this.f7635b.f7394e.f7641h);
            m4780m(this.f7635b.f7394e.f7642i);
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: e */
    public final void mo4754e() {
        C2240d c2240d = this.f7635b;
        if (c2240d instanceof C2237a) {
            int i = ((C2237a) c2240d).f7330s0;
            C2276f c2276f = this.f7641h;
            if (i == 0 || i == 1) {
                c2240d.f7384Y = c2276f.f7615g;
            } else {
                c2240d.f7385Z = c2276f.f7615g;
            }
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: f */
    public final void mo4755f() {
        this.f7636c = null;
        this.f7641h.m4768c();
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: k */
    public final boolean mo4757k() {
        return false;
    }

    /* renamed from: m */
    public final void m4780m(C2276f c2276f) {
        C2276f c2276f2 = this.f7641h;
        c2276f2.f7619k.add(c2276f);
        c2276f.f7620l.add(c2276f2);
    }
}
