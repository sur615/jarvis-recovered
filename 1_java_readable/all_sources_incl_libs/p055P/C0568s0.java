package p055P;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;
import p024G.C0228c;

/* renamed from: P.s0 */
/* loaded from: classes.dex */
public final class C0568s0 extends C0566r0 {

    /* renamed from: q */
    public static final C0574v0 f2011q;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f2011q = C0574v0.m1338g(null, windowInsets);
    }

    public C0568s0(C0574v0 c0574v0, WindowInsets windowInsets) {
        super(c0574v0, windowInsets);
    }

    @Override // p055P.AbstractC0560o0, p055P.C0570t0
    /* renamed from: d */
    public final void mo1312d(View view) {
    }

    @Override // p055P.AbstractC0560o0, p055P.C0570t0
    /* renamed from: f */
    public C0228c mo1313f(int i) {
        Insets insets;
        insets = this.f1999c.getInsets(AbstractC0572u0.m1333a(i));
        return C0228c.m549c(insets);
    }
}
