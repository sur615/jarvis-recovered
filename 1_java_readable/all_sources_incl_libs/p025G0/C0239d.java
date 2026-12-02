package p025G0;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.card.MaterialCardView;
import com.jarvis.assistant.R;
import java.util.WeakHashMap;
import p001A0.AbstractC0001a;
import p019E2.C0197c;
import p028H.AbstractC0265a;
import p040K2.AbstractC0407d;
import p043L1.C0431b;
import p055P.AbstractC0521P;
import p068S0.AbstractC0726a;
import p075U0.C0748a;
import p075U0.C0751d;
import p075U0.C0754g;
import p075U0.C0756i;
import p075U0.C0757j;
import p157r.AbstractC1970a;
import p157r.AbstractC1972c;
import p157r.C1971b;
import p188z0.AbstractC2397a;

/* renamed from: G0.d */
/* loaded from: classes.dex */
public final class C0239d {

    /* renamed from: y */
    public static final double f844y = Math.cos(Math.toRadians(45.0d));

    /* renamed from: z */
    public static final ColorDrawable f845z;

    /* renamed from: a */
    public final MaterialCardView f846a;

    /* renamed from: c */
    public final C0754g f848c;

    /* renamed from: d */
    public final C0754g f849d;

    /* renamed from: e */
    public int f850e;

    /* renamed from: f */
    public int f851f;

    /* renamed from: g */
    public int f852g;

    /* renamed from: h */
    public int f853h;

    /* renamed from: i */
    public Drawable f854i;

    /* renamed from: j */
    public Drawable f855j;

    /* renamed from: k */
    public ColorStateList f856k;

    /* renamed from: l */
    public ColorStateList f857l;

    /* renamed from: m */
    public C0757j f858m;

    /* renamed from: n */
    public ColorStateList f859n;

    /* renamed from: o */
    public RippleDrawable f860o;

    /* renamed from: p */
    public LayerDrawable f861p;

    /* renamed from: q */
    public C0754g f862q;

    /* renamed from: s */
    public boolean f864s;

    /* renamed from: t */
    public ValueAnimator f865t;

    /* renamed from: u */
    public final TimeInterpolator f866u;

    /* renamed from: v */
    public final int f867v;

    /* renamed from: w */
    public final int f868w;

    /* renamed from: b */
    public final Rect f847b = new Rect();

    /* renamed from: r */
    public boolean f863r = false;

    /* renamed from: x */
    public float f869x = 0.0f;

    static {
        f845z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public C0239d(MaterialCardView materialCardView, AttributeSet attributeSet) {
        this.f846a = materialCardView;
        C0754g c0754g = new C0754g(materialCardView.getContext(), attributeSet, R.attr.materialCardViewStyle, R.style.Widget_MaterialComponents_CardView);
        this.f848c = c0754g;
        c0754g.m1643i(materialCardView.getContext());
        c0754g.m1648n();
        C0431b m1656e = c0754g.f2480b.f2463a.m1656e();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, AbstractC2397a.f8071b, R.attr.materialCardViewStyle, R.style.CardView);
        if (obtainStyledAttributes.hasValue(3)) {
            float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
            m1656e.f1525e = new C0748a(dimension);
            m1656e.f1526f = new C0748a(dimension);
            m1656e.f1527g = new C0748a(dimension);
            m1656e.f1528h = new C0748a(dimension);
        }
        this.f849d = new C0754g();
        m579h(m1656e.m1025a());
        this.f866u = AbstractC0407d.m878k0(materialCardView.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC0001a.f2a);
        this.f867v = AbstractC0407d.m876j0(materialCardView.getContext(), R.attr.motionDurationShort2, 300);
        this.f868w = AbstractC0407d.m876j0(materialCardView.getContext(), R.attr.motionDurationShort1, 300);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public static float m572b(AbstractC0407d abstractC0407d, float f3) {
        if (abstractC0407d instanceof C0756i) {
            return (float) ((1.0d - f844y) * f3);
        }
        if (abstractC0407d instanceof C0751d) {
            return f3 / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: a */
    public final float m573a() {
        AbstractC0407d abstractC0407d = this.f858m.f2503a;
        C0754g c0754g = this.f848c;
        return Math.max(Math.max(m572b(abstractC0407d, c0754g.m1641g()), m572b(this.f858m.f2504b, c0754g.f2480b.f2463a.f2508f.mo1604a(c0754g.m1640f()))), Math.max(m572b(this.f858m.f2505c, c0754g.f2480b.f2463a.f2509g.mo1604a(c0754g.m1640f())), m572b(this.f858m.f2506d, c0754g.f2480b.f2463a.f2510h.mo1604a(c0754g.m1640f()))));
    }

    /* renamed from: c */
    public final LayerDrawable m574c() {
        if (this.f860o == null) {
            int[] iArr = AbstractC0726a.f2409a;
            this.f862q = new C0754g(this.f858m);
            this.f860o = new RippleDrawable(this.f856k, null, this.f862q);
        }
        if (this.f861p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f860o, this.f849d, this.f855j});
            this.f861p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.f861p;
    }

    /* renamed from: d */
    public final C0238c m575d(Drawable drawable) {
        int i;
        int i3;
        if (this.f846a.getUseCompatPadding()) {
            int ceil = (int) Math.ceil((r0.getMaxCardElevation() * 1.5f) + (m580i() ? m573a() : 0.0f));
            i = (int) Math.ceil(r0.getMaxCardElevation() + (m580i() ? m573a() : 0.0f));
            i3 = ceil;
        } else {
            i = 0;
            i3 = 0;
        }
        return new C0238c(drawable, i, i3, i, i3);
    }

    /* renamed from: e */
    public final void m576e(int i, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.f861p != null) {
            MaterialCardView materialCardView = this.f846a;
            if (materialCardView.getUseCompatPadding()) {
                i4 = (int) Math.ceil(((materialCardView.getMaxCardElevation() * 1.5f) + (m580i() ? m573a() : 0.0f)) * 2.0f);
                i5 = (int) Math.ceil((materialCardView.getMaxCardElevation() + (m580i() ? m573a() : 0.0f)) * 2.0f);
            } else {
                i4 = 0;
                i5 = 0;
            }
            int i8 = this.f852g;
            int i9 = (i8 & 8388613) == 8388613 ? ((i - this.f850e) - this.f851f) - i5 : this.f850e;
            int i10 = (i8 & 80) == 80 ? this.f850e : ((i3 - this.f850e) - this.f851f) - i4;
            int i11 = (i8 & 8388613) == 8388613 ? this.f850e : ((i - this.f850e) - this.f851f) - i5;
            int i12 = (i8 & 80) == 80 ? ((i3 - this.f850e) - this.f851f) - i4 : this.f850e;
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            if (materialCardView.getLayoutDirection() == 1) {
                i7 = i11;
                i6 = i9;
            } else {
                i6 = i11;
                i7 = i9;
            }
            this.f861p.setLayerInset(2, i7, i12, i6, i10);
        }
    }

    /* renamed from: f */
    public final void m577f(boolean z2, boolean z3) {
        Drawable drawable = this.f855j;
        if (drawable != null) {
            if (!z3) {
                drawable.setAlpha(z2 ? 255 : 0);
                this.f869x = z2 ? 1.0f : 0.0f;
                return;
            }
            float f3 = z2 ? 1.0f : 0.0f;
            float f4 = z2 ? 1.0f - this.f869x : this.f869x;
            ValueAnimator valueAnimator = this.f865t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f865t = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f869x, f3);
            this.f865t = ofFloat;
            ofFloat.addUpdateListener(new C0237b(0, this));
            this.f865t.setInterpolator(this.f866u);
            this.f865t.setDuration((long) ((z2 ? this.f867v : this.f868w) * f4));
            this.f865t.start();
        }
    }

    /* renamed from: g */
    public final void m578g(Drawable drawable) {
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.f855j = mutate;
            AbstractC0265a.m675h(mutate, this.f857l);
            m577f(this.f846a.f4151k, false);
        } else {
            this.f855j = f845z;
        }
        LayerDrawable layerDrawable = this.f861p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.f855j);
        }
    }

    /* renamed from: h */
    public final void m579h(C0757j c0757j) {
        this.f858m = c0757j;
        C0754g c0754g = this.f848c;
        c0754g.setShapeAppearanceModel(c0757j);
        c0754g.f2501w = !c0754g.m1644j();
        C0754g c0754g2 = this.f849d;
        if (c0754g2 != null) {
            c0754g2.setShapeAppearanceModel(c0757j);
        }
        C0754g c0754g3 = this.f862q;
        if (c0754g3 != null) {
            c0754g3.setShapeAppearanceModel(c0757j);
        }
    }

    /* renamed from: i */
    public final boolean m580i() {
        MaterialCardView materialCardView = this.f846a;
        return materialCardView.getPreventCornerOverlap() && this.f848c.m1644j() && materialCardView.getUseCompatPadding();
    }

    /* renamed from: j */
    public final boolean m581j() {
        View view = this.f846a;
        if (view.isClickable()) {
            return true;
        }
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    /* renamed from: k */
    public final void m582k() {
        Drawable drawable = this.f854i;
        Drawable m574c = m581j() ? m574c() : this.f849d;
        this.f854i = m574c;
        if (drawable != m574c) {
            MaterialCardView materialCardView = this.f846a;
            if (materialCardView.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) materialCardView.getForeground()).setDrawable(m574c);
            } else {
                materialCardView.setForeground(m575d(m574c));
            }
        }
    }

    /* renamed from: l */
    public final void m583l() {
        MaterialCardView materialCardView = this.f846a;
        float f3 = 0.0f;
        float m573a = ((materialCardView.getPreventCornerOverlap() && !this.f848c.m1644j()) || m580i()) ? m573a() : 0.0f;
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            f3 = (float) ((1.0d - f844y) * materialCardView.getCardViewRadius());
        }
        int i = (int) (m573a - f3);
        Rect rect = this.f847b;
        materialCardView.f6632d.set(rect.left + i, rect.top + i, rect.right + i, rect.bottom + i);
        C0197c c0197c = materialCardView.f6634f;
        if (!((AbstractC1970a) c0197c.f710d).getUseCompatPadding()) {
            c0197c.m470O(0, 0, 0, 0);
            return;
        }
        C1971b c1971b = (C1971b) ((Drawable) c0197c.f709c);
        float f4 = c1971b.f6639e;
        float f5 = c1971b.f6635a;
        AbstractC1970a abstractC1970a = (AbstractC1970a) c0197c.f710d;
        int ceil = (int) Math.ceil(AbstractC1972c.m4201a(f4, f5, abstractC1970a.getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil(AbstractC1972c.m4202b(f4, f5, abstractC1970a.getPreventCornerOverlap()));
        c0197c.m470O(ceil, ceil2, ceil, ceil2);
    }

    /* renamed from: m */
    public final void m584m() {
        boolean z2 = this.f863r;
        MaterialCardView materialCardView = this.f846a;
        if (!z2) {
            materialCardView.setBackgroundInternal(m575d(this.f848c));
        }
        materialCardView.setForeground(m575d(this.f854i));
    }
}
