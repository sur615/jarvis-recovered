package p167t2;

/* renamed from: t2.d0 */
/* loaded from: classes.dex */
public final class C2133d0 extends AbstractC2131c0 {

    /* renamed from: f */
    public final C2139g0 f7034f;

    /* renamed from: g */
    public final C2135e0 f7035g;

    /* renamed from: h */
    public final C2146k f7036h;

    /* renamed from: i */
    public final Object f7037i;

    public C2133d0(C2139g0 c2139g0, C2135e0 c2135e0, C2146k c2146k, Object obj) {
        this.f7034f = c2139g0;
        this.f7035g = c2135e0;
        this.f7036h = c2146k;
        this.f7037i = obj;
    }

    @Override // p167t2.InterfaceC2121V
    /* renamed from: d */
    public final void mo4411d(Throwable th) {
        C2146k c2146k = this.f7036h;
        C2139g0 c2139g0 = this.f7034f;
        c2139g0.getClass();
        C2146k m4465J = C2139g0.m4465J(c2146k);
        C2135e0 c2135e0 = this.f7035g;
        Object obj = this.f7037i;
        if (m4465J != null) {
            while (AbstractC2168v.m4511n(m4465J.f7059f, false, new C2133d0(c2139g0, c2135e0, m4465J, obj), 1) == C2145j0.f7058b) {
                m4465J = C2139g0.m4465J(m4465J);
                if (m4465J == null) {
                }
            }
            return;
        }
        c2139g0.mo4402m(c2139g0.m4487v(c2135e0, obj));
    }
}
