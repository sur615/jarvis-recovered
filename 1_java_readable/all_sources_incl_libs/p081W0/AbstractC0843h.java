package p081W0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.jarvis.assistant.R;
import java.util.WeakHashMap;
import p004B.C0040j;
import p017E0.ViewOnTouchListenerC0185l;
import p028H.AbstractC0265a;
import p040K2.AbstractC0407d;
import p052O0.AbstractC0496k;
import p055P.AbstractC0508C;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p070S2.AbstractC0730a;
import p075U0.C0754g;
import p075U0.C0757j;
import p090Z0.AbstractC0969a;
import p113f0.C1393a;
import p188z0.AbstractC2397a;

/* renamed from: W0.h */
/* loaded from: classes.dex */
public abstract class AbstractC0843h extends FrameLayout {

    /* renamed from: m */
    public static final ViewOnTouchListenerC0185l f2687m = new ViewOnTouchListenerC0185l(1);

    /* renamed from: b */
    public AbstractC0844i f2688b;

    /* renamed from: c */
    public final C0757j f2689c;

    /* renamed from: d */
    public int f2690d;

    /* renamed from: e */
    public final float f2691e;

    /* renamed from: f */
    public final float f2692f;

    /* renamed from: g */
    public final int f2693g;

    /* renamed from: h */
    public final int f2694h;

    /* renamed from: i */
    public ColorStateList f2695i;

    /* renamed from: j */
    public PorterDuff.Mode f2696j;

    /* renamed from: k */
    public Rect f2697k;

    /* renamed from: l */
    public boolean f2698l;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC0843h(Context context, AttributeSet attributeSet) {
        super(AbstractC0969a.m1987a(context, attributeSet, 0, 0), attributeSet);
        GradientDrawable gradientDrawable;
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC2397a.f8065B);
        if (obtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            AbstractC0510E.m1160s(this, dimensionPixelSize);
        }
        this.f2690d = obtainStyledAttributes.getInt(2, 0);
        if (obtainStyledAttributes.hasValue(8) || obtainStyledAttributes.hasValue(9)) {
            this.f2689c = C0757j.m1653b(context2, attributeSet, 0, 0).m1025a();
        }
        this.f2691e = obtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(AbstractC0407d.m859B(context2, obtainStyledAttributes, 4));
        setBackgroundTintMode(AbstractC0496k.m1121g(obtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f2692f = obtainStyledAttributes.getFloat(1, 1.0f);
        this.f2693g = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f2694h = obtainStyledAttributes.getDimensionPixelSize(7, -1);
        obtainStyledAttributes.recycle();
        setOnTouchListener(f2687m);
        setFocusable(true);
        if (getBackground() == null) {
            int m1559F = AbstractC0730a.m1559F(AbstractC0730a.m1596x(this, R.attr.colorSurface), AbstractC0730a.m1596x(this, R.attr.colorOnSurface), getBackgroundOverlayColorAlpha());
            C0757j c0757j = this.f2689c;
            if (c0757j != null) {
                C1393a c1393a = AbstractC0844i.f2701w;
                C0754g c0754g = new C0754g(c0757j);
                c0754g.m1646l(ColorStateList.valueOf(m1559F));
                gradientDrawable = c0754g;
            } else {
                Resources resources = getResources();
                C1393a c1393a2 = AbstractC0844i.f2701w;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(dimension);
                gradientDrawable2.setColor(m1559F);
                gradientDrawable = gradientDrawable2;
            }
            ColorStateList colorStateList = this.f2695i;
            if (colorStateList != null) {
                AbstractC0265a.m675h(gradientDrawable, colorStateList);
            }
            WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
            setBackground(gradientDrawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaseTransientBottomBar(AbstractC0844i abstractC0844i) {
        this.f2688b = abstractC0844i;
    }

    public float getActionTextColorAlpha() {
        return this.f2692f;
    }

    public int getAnimationMode() {
        return this.f2690d;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f2691e;
    }

    public int getMaxInlineActionWidth() {
        return this.f2694h;
    }

    public int getMaxWidth() {
        return this.f2693g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        WindowInsets rootWindowInsets;
        Insets mandatorySystemGestureInsets;
        int i;
        super.onAttachedToWindow();
        AbstractC0844i abstractC0844i = this.f2688b;
        if (abstractC0844i != null && Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = abstractC0844i.f2713i.getRootWindowInsets()) != null) {
            mandatorySystemGestureInsets = rootWindowInsets.getMandatorySystemGestureInsets();
            i = mandatorySystemGestureInsets.bottom;
            abstractC0844i.f2722r = i;
            abstractC0844i.m1735f();
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        AbstractC0508C.m1141c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        boolean z2;
        super.onDetachedFromWindow();
        AbstractC0844i abstractC0844i = this.f2688b;
        if (abstractC0844i != null) {
            C0040j m126r = C0040j.m126r();
            C0841f c0841f = abstractC0844i.f2726v;
            synchronized (m126r.f117b) {
                z2 = true;
                if (!m126r.m155u(c0841f)) {
                    C0847l c0847l = (C0847l) m126r.f120e;
                    if (!(c0847l != null && c0847l.f2730a.get() == c0841f)) {
                        z2 = false;
                    }
                }
            }
            if (z2) {
                AbstractC0844i.f2704z.post(new RunnableC0839d(abstractC0844i, 1));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        super.onLayout(z2, i, i3, i4, i5);
        AbstractC0844i abstractC0844i = this.f2688b;
        if (abstractC0844i == null || !abstractC0844i.f2724t) {
            return;
        }
        abstractC0844i.m1734e();
        abstractC0844i.f2724t = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i3) {
        super.onMeasure(i, i3);
        int i4 = this.f2693g;
        if (i4 <= 0 || getMeasuredWidth() <= i4) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), i3);
    }

    public void setAnimationMode(int i) {
        this.f2690d = i;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f2695i != null) {
            drawable = drawable.mutate();
            AbstractC0265a.m675h(drawable, this.f2695i);
            AbstractC0265a.m676i(drawable, this.f2696j);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f2695i = colorStateList;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            AbstractC0265a.m675h(mutate, colorStateList);
            AbstractC0265a.m676i(mutate, this.f2696j);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f2696j = mode;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            AbstractC0265a.m676i(mutate, mode);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (this.f2698l || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.f2697k = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        AbstractC0844i abstractC0844i = this.f2688b;
        if (abstractC0844i != null) {
            C1393a c1393a = AbstractC0844i.f2701w;
            abstractC0844i.m1735f();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f2687m);
        super.setOnClickListener(onClickListener);
    }
}
