package p167t2;

import p085X1.C0914j;

/* renamed from: t2.F */
/* loaded from: classes.dex */
public final class C2106F extends AbstractC2131c0 {

    /* renamed from: f */
    public final /* synthetic */ int f7003f;

    /* renamed from: g */
    public final Object f7004g;

    public /* synthetic */ C2106F(int i, Object obj) {
        this.f7003f = i;
        this.f7004g = obj;
    }

    @Override // p167t2.InterfaceC2121V
    /* renamed from: d */
    public final void mo4411d(Throwable th) {
        switch (this.f7003f) {
            case 0:
                ((InterfaceC2105E) this.f7004g).mo4410a();
                break;
            case 1:
                ((InterfaceC2121V) this.f7004g).mo4411d(th);
                break;
            default:
                ((C2138g) this.f7004g).resumeWith(C0914j.f3069a);
                break;
        }
    }
}
