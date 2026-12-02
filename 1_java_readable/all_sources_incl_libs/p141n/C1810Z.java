package p141n;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p024G.AbstractC0232g;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p049N.AbstractC0477f;
import p049N.C0476e;
import p077V.AbstractC0788m;
import p077V.AbstractC0791p;
import p092a.AbstractC0979a;
import p135l0.C1602b;
import p135l0.C1606d;

/* renamed from: n.Z */
/* loaded from: classes.dex */
public class C1810Z extends TextView {

    /* renamed from: b */
    public final C1602b f6297b;

    /* renamed from: c */
    public final C1802V f6298c;

    /* renamed from: d */
    public final C1761A f6299d;

    /* renamed from: e */
    public C1862v f6300e;

    /* renamed from: f */
    public boolean f6301f;

    /* renamed from: g */
    public C1606d f6302g;

    /* renamed from: h */
    public Future f6303h;

    public C1810Z(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private C1862v getEmojiTextViewHelper() {
        if (this.f6300e == null) {
            this.f6300e = new C1862v(this);
        }
        return this.f6300e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1602b c1602b = this.f6297b;
        if (c1602b != null) {
            c1602b.m3600a();
        }
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    /* renamed from: g */
    public final void m4076g() {
        Future future = this.f6303h;
        if (future == null) {
            return;
        }
        try {
            this.f6303h = null;
            if (future.get() != null) {
                throw new ClassCastException();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            AbstractC0979a.m2062y(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC1835h1.f6351c) {
            return super.getAutoSizeMaxTextSize();
        }
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            return Math.round(c1802v.f6284i.f6335e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AbstractC1835h1.f6351c) {
            return super.getAutoSizeMinTextSize();
        }
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            return Math.round(c1802v.f6284i.f6334d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AbstractC1835h1.f6351c) {
            return super.getAutoSizeStepGranularity();
        }
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            return Math.round(c1802v.f6284i.f6333c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC1835h1.f6351c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C1802V c1802v = this.f6298c;
        return c1802v != null ? c1802v.f6284i.f6336f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC1835h1.f6351c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            return c1802v.f6284i.f6331a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0979a.m2041c0(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC1804W getSuperCaller() {
        if (this.f6302g == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                this.f6302g = new C1808Y(this);
            } else if (i >= 28) {
                this.f6302g = new C1806X(this);
            } else {
                this.f6302g = new C1606d(6, this);
            }
        }
        return this.f6302g;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1602b c1602b = this.f6297b;
        if (c1602b != null) {
            return c1602b.m3607h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1602b c1602b = this.f6297b;
        if (c1602b != null) {
            return c1602b.m3608i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6298c.m4059d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6298c.m4060e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m4076g();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C1761A c1761a;
        if (Build.VERSION.SDK_INT >= 28 || (c1761a = this.f6299d) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c1761a.f6168c;
        return textClassifier == null ? AbstractC1791P.m4042a((TextView) c1761a.f6167b) : textClassifier;
    }

    public C0476e getTextMetricsParamsCompat() {
        return AbstractC0979a.m2062y(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f6298c.getClass();
        C1802V.m4056h(editorInfo, onCreateInputConnection, this);
        AbstractC0407d.m869a0(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        super.onLayout(z2, i, i3, i4, i5);
        C1802V c1802v = this.f6298c;
        if (c1802v == null || AbstractC1835h1.f6351c) {
            return;
        }
        c1802v.f6284i.m4087a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i3) {
        m4076g();
        super.onMeasure(i, i3);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i3, int i4) {
        super.onTextChanged(charSequence, i, i3, i4);
        C1802V c1802v = this.f6298c;
        if (c1802v == null || AbstractC1835h1.f6351c) {
            return;
        }
        C1825e0 c1825e0 = c1802v.f6284i;
        if (c1825e0.m4089f()) {
            c1825e0.m4087a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().m4121c(z2);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i3, int i4, int i5) {
        if (AbstractC1835h1.f6351c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i3, i4, i5);
            return;
        }
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            c1802v.m4063i(i, i3, i4, i5);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (AbstractC1835h1.f6351c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            c1802v.m4064j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (AbstractC1835h1.f6351c) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            c1802v.m4065k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1602b c1602b = this.f6297b;
        if (c1602b != null) {
            c1602b.m3612m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1602b c1602b = this.f6297b;
        if (c1602b != null) {
            c1602b.m3613n(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0979a.m2042d0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().m4122d(z2);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m4119a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo3641f(i);
        } else {
            AbstractC0979a.m2032U(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo3640e(i);
        } else {
            AbstractC0979a.m2033V(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        AbstractC0979a.m2034W(this, i);
    }

    public void setPrecomputedText(AbstractC0477f abstractC0477f) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        AbstractC0979a.m2062y(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1602b c1602b = this.f6297b;
        if (c1602b != null) {
            c1602b.m3618s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1602b c1602b = this.f6297b;
        if (c1602b != null) {
            c1602b.m3619t(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1802V c1802v = this.f6298c;
        c1802v.m4066l(colorStateList);
        c1802v.m4058b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1802V c1802v = this.f6298c;
        c1802v.m4067m(mode);
        c1802v.m4058b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            c1802v.m4062g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C1761A c1761a;
        if (Build.VERSION.SDK_INT >= 28 || (c1761a = this.f6299d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c1761a.f6168c = textClassifier;
        }
    }

    public void setTextFuture(Future<AbstractC0477f> future) {
        this.f6303h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C0476e c0476e) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = c0476e.f1761b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(c0476e.f1760a);
        AbstractC0788m.m1694e(this, c0476e.f1762c);
        AbstractC0788m.m1697h(this, c0476e.f1763d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f3) {
        boolean z2 = AbstractC1835h1.f6351c;
        if (z2) {
            super.setTextSize(i, f3);
            return;
        }
        C1802V c1802v = this.f6298c;
        if (c1802v == null || z2) {
            return;
        }
        C1825e0 c1825e0 = c1802v.f6284i;
        if (c1825e0.m4089f()) {
            return;
        }
        c1825e0.m4090g(i, f3);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typeface2;
        if (this.f6301f) {
            return;
        }
        if (typeface == null || i <= 0) {
            typeface2 = null;
        } else {
            Context context = getContext();
            AbstractC0415l abstractC0415l = AbstractC0232g.f828a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typeface2 = Typeface.create(typeface, i);
        }
        this.f6301f = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.f6301f = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1810Z(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC1797S0.m4049a(context);
        this.f6301f = false;
        this.f6302g = null;
        AbstractC1795R0.m4043a(this, getContext());
        C1602b c1602b = new C1602b(this);
        this.f6297b = c1602b;
        c1602b.m3610k(attributeSet, i);
        C1802V c1802v = new C1802V(this);
        this.f6298c = c1802v;
        c1802v.m4061f(attributeSet, i);
        c1802v.m4058b();
        C1761A c1761a = new C1761A();
        c1761a.f6167b = this;
        this.f6299d = c1761a;
        getEmojiTextViewHelper().m4120b(attributeSet, i);
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i, float f3) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            getSuperCaller().mo3643j(i, f3);
        } else if (i3 >= 34) {
            AbstractC0791p.m1703a(this, i, f3);
        } else {
            AbstractC0979a.m2034W(this, Math.round(TypedValue.applyDimension(i, f3, getResources().getDisplayMetrics())));
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i3, int i4, int i5) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? AbstractC0415l.m962d0(context, i) : null, i3 != 0 ? AbstractC0415l.m962d0(context, i3) : null, i4 != 0 ? AbstractC0415l.m962d0(context, i4) : null, i5 != 0 ? AbstractC0415l.m962d0(context, i5) : null);
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i3, int i4, int i5) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? AbstractC0415l.m962d0(context, i) : null, i3 != 0 ? AbstractC0415l.m962d0(context, i3) : null, i4 != 0 ? AbstractC0415l.m962d0(context, i4) : null, i5 != 0 ? AbstractC0415l.m962d0(context, i5) : null);
        C1802V c1802v = this.f6298c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }
}
