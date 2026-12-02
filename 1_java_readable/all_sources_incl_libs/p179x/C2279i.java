package p179x;

import p176w.C2240d;
import p176w.C2244h;

/* renamed from: x.i */
/* loaded from: classes.dex */
public final class C2279i extends AbstractC2285o {
    @Override // p179x.InterfaceC2274d
    /* renamed from: a */
    public final void mo4752a(InterfaceC2274d interfaceC2274d) {
        C2276f c2276f = this.f7641h;
        if (c2276f.f7611c && !c2276f.f7618j) {
            c2276f.mo4769d((int) ((((C2276f) c2276f.f7620l.get(0)).f7615g * ((C2244h) this.f7635b).f7504q0) + 0.5f));
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: d */
    public final void mo4753d() {
        C2240d c2240d = this.f7635b;
        C2244h c2244h = (C2244h) c2240d;
        int i = c2244h.f7505r0;
        int i3 = c2244h.f7506s0;
        int i4 = c2244h.f7508u0;
        C2276f c2276f = this.f7641h;
        if (i4 == 1) {
            if (i != -1) {
                c2276f.f7620l.add(c2240d.f7379T.f7392d.f7641h);
                this.f7635b.f7379T.f7392d.f7641h.f7619k.add(c2276f);
                c2276f.f7614f = i;
            } else if (i3 != -1) {
                c2276f.f7620l.add(c2240d.f7379T.f7392d.f7642i);
                this.f7635b.f7379T.f7392d.f7642i.f7619k.add(c2276f);
                c2276f.f7614f = -i3;
            } else {
                c2276f.f7610b = true;
                c2276f.f7620l.add(c2240d.f7379T.f7392d.f7642i);
                this.f7635b.f7379T.f7392d.f7642i.f7619k.add(c2276f);
            }
            m4779m(this.f7635b.f7392d.f7641h);
            m4779m(this.f7635b.f7392d.f7642i);
            return;
        }
        if (i != -1) {
            c2276f.f7620l.add(c2240d.f7379T.f7394e.f7641h);
            this.f7635b.f7379T.f7394e.f7641h.f7619k.add(c2276f);
            c2276f.f7614f = i;
        } else if (i3 != -1) {
            c2276f.f7620l.add(c2240d.f7379T.f7394e.f7642i);
            this.f7635b.f7379T.f7394e.f7642i.f7619k.add(c2276f);
            c2276f.f7614f = -i3;
        } else {
            c2276f.f7610b = true;
            c2276f.f7620l.add(c2240d.f7379T.f7394e.f7642i);
            this.f7635b.f7379T.f7394e.f7642i.f7619k.add(c2276f);
        }
        m4779m(this.f7635b.f7394e.f7641h);
        m4779m(this.f7635b.f7394e.f7642i);
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: e */
    public final void mo4754e() {
        C2240d c2240d = this.f7635b;
        int i = ((C2244h) c2240d).f7508u0;
        C2276f c2276f = this.f7641h;
        if (i == 1) {
            c2240d.f7384Y = c2276f.f7615g;
        } else {
            c2240d.f7385Z = c2276f.f7615g;
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: f */
    public final void mo4755f() {
        this.f7641h.m4768c();
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: k */
    public final boolean mo4757k() {
        return false;
    }

    /* renamed from: m */
    public final void m4779m(C2276f c2276f) {
        C2276f c2276f2 = this.f7641h;
        c2276f2.f7619k.add(c2276f);
        c2276f.f7620l.add(c2276f2);
    }
}
