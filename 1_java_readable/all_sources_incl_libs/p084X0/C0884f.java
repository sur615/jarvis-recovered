package p084X0;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p075U0.C0753f;
import p075U0.C0757j;

/* renamed from: X0.f */
/* loaded from: classes.dex */
public final class C0884f extends C0753f {

    /* renamed from: q */
    public final RectF f2943q;

    public C0884f(C0757j c0757j, RectF rectF) {
        super(c0757j);
        this.f2943q = rectF;
    }

    @Override // p075U0.C0753f, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C0885g c0885g = new C0885g(this);
        c0885g.f2945y = this;
        c0885g.invalidateSelf();
        return c0885g;
    }

    public C0884f(C0884f c0884f) {
        super(c0884f);
        this.f2943q = c0884f.f2943q;
    }
}
