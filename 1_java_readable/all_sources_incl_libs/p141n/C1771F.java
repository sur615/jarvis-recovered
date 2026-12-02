package p141n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.jarvis.assistant.R;
import p026G1.C0247h;
import p028H.AbstractC0265a;
import p028H.AbstractC0266b;
import p055P.AbstractC0521P;
import p116g.AbstractC1399a;

/* renamed from: n.F */
/* loaded from: classes.dex */
public final class C1771F extends C1761A {

    /* renamed from: e */
    public final C1769E f6208e;

    /* renamed from: f */
    public Drawable f6209f;

    /* renamed from: g */
    public ColorStateList f6210g;

    /* renamed from: h */
    public PorterDuff.Mode f6211h;

    /* renamed from: i */
    public boolean f6212i;

    /* renamed from: j */
    public boolean f6213j;

    public C1771F(C1769E c1769e) {
        super(c1769e);
        this.f6210g = null;
        this.f6211h = null;
        this.f6212i = false;
        this.f6213j = false;
        this.f6208e = c1769e;
    }

    @Override // p141n.C1761A
    /* renamed from: b */
    public final void mo4000b(AttributeSet attributeSet, int i) {
        super.mo4000b(attributeSet, R.attr.seekBarStyle);
        C1769E c1769e = this.f6208e;
        Context context = c1769e.getContext();
        int[] iArr = AbstractC1399a.f5109g;
        C0247h m589t = C0247h.m589t(context, attributeSet, iArr, R.attr.seekBarStyle);
        AbstractC0521P.m1223k(c1769e, c1769e.getContext(), iArr, attributeSet, (TypedArray) m589t.f886c, R.attr.seekBarStyle);
        Drawable m602m = m589t.m602m(0);
        if (m602m != null) {
            c1769e.setThumb(m602m);
        }
        Drawable m601l = m589t.m601l(1);
        Drawable drawable = this.f6209f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f6209f = m601l;
        if (m601l != null) {
            m601l.setCallback(c1769e);
            AbstractC0266b.m678b(m601l, c1769e.getLayoutDirection());
            if (m601l.isStateful()) {
                m601l.setState(c1769e.getDrawableState());
            }
            m4015f();
        }
        c1769e.invalidate();
        TypedArray typedArray = (TypedArray) m589t.f886c;
        if (typedArray.hasValue(3)) {
            this.f6211h = AbstractC1843l0.m4103c(typedArray.getInt(3, -1), this.f6211h);
            this.f6213j = true;
        }
        if (typedArray.hasValue(2)) {
            this.f6210g = m589t.m600k(2);
            this.f6212i = true;
        }
        m589t.m610w();
        m4015f();
    }

    /* renamed from: f */
    public final void m4015f() {
        Drawable drawable = this.f6209f;
        if (drawable != null) {
            if (this.f6212i || this.f6213j) {
                Drawable mutate = drawable.mutate();
                this.f6209f = mutate;
                if (this.f6212i) {
                    AbstractC0265a.m675h(mutate, this.f6210g);
                }
                if (this.f6213j) {
                    AbstractC0265a.m676i(this.f6209f, this.f6211h);
                }
                if (this.f6209f.isStateful()) {
                    this.f6209f.setState(this.f6208e.getDrawableState());
                }
            }
        }
    }

    /* renamed from: g */
    public final void m4016g(Canvas canvas) {
        if (this.f6209f != null) {
            int max = this.f6208e.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f6209f.getIntrinsicWidth();
                int intrinsicHeight = this.f6209f.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i3 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f6209f.setBounds(-i, -i3, i, i3);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i4 = 0; i4 <= max; i4++) {
                    this.f6209f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
