package p084X0;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p075U0.C0754g;

/* renamed from: X0.g */
/* loaded from: classes.dex */
public final class C0885g extends C0754g {

    /* renamed from: z */
    public static final /* synthetic */ int f2944z = 0;

    /* renamed from: y */
    public C0884f f2945y;

    @Override // p075U0.C0754g
    /* renamed from: e */
    public final void mo1639e(Canvas canvas) {
        if (this.f2945y.f2943q.isEmpty()) {
            super.mo1639e(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.f2945y.f2943q);
        super.mo1639e(canvas);
        canvas.restore();
    }

    @Override // p075U0.C0754g, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f2945y = new C0884f(this.f2945y);
        return this;
    }

    /* renamed from: r */
    public final void m1796r(float f3, float f4, float f5, float f6) {
        RectF rectF = this.f2945y.f2943q;
        if (f3 == rectF.left && f4 == rectF.top && f5 == rectF.right && f6 == rectF.bottom) {
            return;
        }
        rectF.set(f3, f4, f5, f6);
        invalidateSelf();
    }
}
