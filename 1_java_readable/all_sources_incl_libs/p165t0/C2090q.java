package p165t0;

/* renamed from: t0.q */
/* loaded from: classes.dex */
public final class C2090q extends AbstractC2086m {

    /* renamed from: a */
    public final /* synthetic */ int f6986a = 1;

    /* renamed from: b */
    public AbstractC2085l f6987b;

    public /* synthetic */ C2090q() {
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: a */
    public final void mo4336a(AbstractC2085l abstractC2085l) {
        switch (this.f6986a) {
            case 0:
                this.f6987b.mo4360z();
                abstractC2085l.mo4358x(this);
                break;
            default:
                C2074a c2074a = (C2074a) this.f6987b;
                int i = c2074a.f6920D - 1;
                c2074a.f6920D = i;
                if (i == 0) {
                    c2074a.f6921E = false;
                    c2074a.m4379m();
                }
                abstractC2085l.mo4358x(this);
                break;
        }
    }

    @Override // p165t0.AbstractC2086m, p165t0.InterfaceC2083j
    /* renamed from: f */
    public void mo4340f(AbstractC2085l abstractC2085l) {
        switch (this.f6986a) {
            case 1:
                C2074a c2074a = (C2074a) this.f6987b;
                if (!c2074a.f6921E) {
                    c2074a.m4374G();
                    c2074a.f6921E = true;
                    break;
                }
                break;
        }
    }

    public C2090q(AbstractC2085l abstractC2085l) {
        this.f6987b = abstractC2085l;
    }
}
