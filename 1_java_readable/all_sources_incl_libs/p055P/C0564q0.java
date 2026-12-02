package p055P;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* renamed from: P.q0 */
/* loaded from: classes.dex */
public class C0564q0 extends C0562p0 {
    public C0564q0(C0574v0 c0574v0, WindowInsets windowInsets) {
        super(c0574v0, windowInsets);
    }

    @Override // p055P.C0570t0
    /* renamed from: a */
    public C0574v0 mo1326a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.f1999c.consumeDisplayCutout();
        return C0574v0.m1338g(null, consumeDisplayCutout);
    }

    @Override // p055P.C0570t0
    /* renamed from: e */
    public C0547i mo1327e() {
        DisplayCutout displayCutout;
        displayCutout = this.f1999c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0547i(displayCutout);
    }

    @Override // p055P.AbstractC0560o0, p055P.C0570t0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0564q0)) {
            return false;
        }
        C0564q0 c0564q0 = (C0564q0) obj;
        return Objects.equals(this.f1999c, c0564q0.f1999c) && Objects.equals(this.f2003g, c0564q0.f2003g);
    }

    @Override // p055P.C0570t0
    public int hashCode() {
        return this.f1999c.hashCode();
    }
}
