package p055P;

import android.view.WindowInsets;
import p024G.C0228c;

/* renamed from: P.p0 */
/* loaded from: classes.dex */
public class C0562p0 extends AbstractC0560o0 {

    /* renamed from: m */
    public C0228c f2004m;

    public C0562p0(C0574v0 c0574v0, WindowInsets windowInsets) {
        super(c0574v0, windowInsets);
        this.f2004m = null;
    }

    @Override // p055P.C0570t0
    /* renamed from: b */
    public C0574v0 mo1321b() {
        return C0574v0.m1338g(null, this.f1999c.consumeStableInsets());
    }

    @Override // p055P.C0570t0
    /* renamed from: c */
    public C0574v0 mo1322c() {
        return C0574v0.m1338g(null, this.f1999c.consumeSystemWindowInsets());
    }

    @Override // p055P.C0570t0
    /* renamed from: h */
    public final C0228c mo1323h() {
        if (this.f2004m == null) {
            WindowInsets windowInsets = this.f1999c;
            this.f2004m = C0228c.m548b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f2004m;
    }

    @Override // p055P.C0570t0
    /* renamed from: m */
    public boolean mo1324m() {
        return this.f1999c.isConsumed();
    }

    @Override // p055P.C0570t0
    /* renamed from: q */
    public void mo1325q(C0228c c0228c) {
        this.f2004m = c0228c;
    }
}
