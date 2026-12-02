package p055P;

import android.graphics.Insets;
import android.view.WindowInsets;
import p024G.C0228c;

/* renamed from: P.r0 */
/* loaded from: classes.dex */
public class C0566r0 extends C0564q0 {

    /* renamed from: n */
    public C0228c f2005n;

    /* renamed from: o */
    public C0228c f2006o;

    /* renamed from: p */
    public C0228c f2007p;

    public C0566r0(C0574v0 c0574v0, WindowInsets windowInsets) {
        super(c0574v0, windowInsets);
        this.f2005n = null;
        this.f2006o = null;
        this.f2007p = null;
    }

    @Override // p055P.C0570t0
    /* renamed from: g */
    public C0228c mo1329g() {
        Insets mandatorySystemGestureInsets;
        if (this.f2006o == null) {
            mandatorySystemGestureInsets = this.f1999c.getMandatorySystemGestureInsets();
            this.f2006o = C0228c.m549c(mandatorySystemGestureInsets);
        }
        return this.f2006o;
    }

    @Override // p055P.C0570t0
    /* renamed from: i */
    public C0228c mo1330i() {
        Insets systemGestureInsets;
        if (this.f2005n == null) {
            systemGestureInsets = this.f1999c.getSystemGestureInsets();
            this.f2005n = C0228c.m549c(systemGestureInsets);
        }
        return this.f2005n;
    }

    @Override // p055P.C0570t0
    /* renamed from: k */
    public C0228c mo1331k() {
        Insets tappableElementInsets;
        if (this.f2007p == null) {
            tappableElementInsets = this.f1999c.getTappableElementInsets();
            this.f2007p = C0228c.m549c(tappableElementInsets);
        }
        return this.f2007p;
    }

    @Override // p055P.AbstractC0560o0, p055P.C0570t0
    /* renamed from: l */
    public C0574v0 mo1315l(int i, int i3, int i4, int i5) {
        WindowInsets inset;
        inset = this.f1999c.inset(i, i3, i4, i5);
        return C0574v0.m1338g(null, inset);
    }

    @Override // p055P.C0562p0, p055P.C0570t0
    /* renamed from: q */
    public void mo1325q(C0228c c0228c) {
    }
}
