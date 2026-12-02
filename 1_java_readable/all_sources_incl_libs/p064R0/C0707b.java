package p064R0;

import android.graphics.Typeface;
import p020F.AbstractC0199b;
import p040K2.AbstractC0415l;

/* renamed from: R0.b */
/* loaded from: classes.dex */
public final class C0707b extends AbstractC0199b {

    /* renamed from: h */
    public final /* synthetic */ AbstractC0415l f2350h;

    /* renamed from: i */
    public final /* synthetic */ C0709d f2351i;

    public C0707b(C0709d c0709d, AbstractC0415l abstractC0415l) {
        this.f2351i = c0709d;
        this.f2350h = abstractC0415l;
    }

    @Override // p020F.AbstractC0199b
    /* renamed from: g */
    public final void mo506g(int i) {
        this.f2351i.f2368m = true;
        this.f2350h.mo740q0(i);
    }

    @Override // p020F.AbstractC0199b
    /* renamed from: h */
    public final void mo507h(Typeface typeface) {
        C0709d c0709d = this.f2351i;
        c0709d.f2369n = Typeface.create(typeface, c0709d.f2358c);
        c0709d.f2368m = true;
        this.f2350h.mo741r0(c0709d.f2369n, false);
    }
}
