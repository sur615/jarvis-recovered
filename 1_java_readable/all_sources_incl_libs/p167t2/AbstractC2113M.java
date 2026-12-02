package p167t2;

import p088Y1.C0927g;

/* renamed from: t2.M */
/* loaded from: classes.dex */
public abstract class AbstractC2113M extends AbstractC2160r {

    /* renamed from: g */
    public static final /* synthetic */ int f7015g = 0;

    /* renamed from: d */
    public long f7016d;

    /* renamed from: e */
    public boolean f7017e;

    /* renamed from: f */
    public C0927g f7018f;

    /* renamed from: n */
    public final void m4424n(boolean z2) {
        long j = this.f7016d - (z2 ? 4294967296L : 1L);
        this.f7016d = j;
        if (j <= 0 && this.f7017e) {
            mo4419v();
        }
    }

    /* renamed from: o */
    public final void m4425o(AbstractC2102B abstractC2102B) {
        C0927g c0927g = this.f7018f;
        if (c0927g == null) {
            c0927g = new C0927g();
            this.f7018f = c0927g;
        }
        c0927g.m1890h(abstractC2102B);
    }

    /* renamed from: p */
    public abstract Thread mo4426p();

    /* renamed from: q */
    public final void m4427q(boolean z2) {
        this.f7016d = (z2 ? 4294967296L : 1L) + this.f7016d;
        if (z2) {
            return;
        }
        this.f7017e = true;
    }

    /* renamed from: r */
    public final boolean m4428r() {
        return this.f7016d >= 4294967296L;
    }

    /* renamed from: s */
    public abstract long mo4418s();

    /* renamed from: t */
    public final boolean m4429t() {
        C0927g c0927g = this.f7018f;
        if (c0927g == null) {
            return false;
        }
        AbstractC2102B abstractC2102B = (AbstractC2102B) (c0927g.isEmpty() ? null : c0927g.m1898p());
        if (abstractC2102B == null) {
            return false;
        }
        abstractC2102B.run();
        return true;
    }

    /* renamed from: u */
    public void mo4430u(long j, AbstractRunnableC2110J abstractRunnableC2110J) {
        RunnableC2170w.f7102k.m4423z(j, abstractRunnableC2110J);
    }

    /* renamed from: v */
    public abstract void mo4419v();
}
