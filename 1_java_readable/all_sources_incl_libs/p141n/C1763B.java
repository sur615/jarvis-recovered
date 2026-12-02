package p141n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.jarvis.assistant.R;
import p040K2.AbstractC0415l;
import p077V.InterfaceC0794s;
import p135l0.C1602b;
import p139m0.C1685d;

/* renamed from: n.B */
/* loaded from: classes.dex */
public class C1763B extends RadioButton implements InterfaceC0794s {

    /* renamed from: b */
    public final C1685d f6171b;

    /* renamed from: c */
    public final C1602b f6172c;

    /* renamed from: d */
    public final C1802V f6173d;

    /* renamed from: e */
    public C1862v f6174e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1763B(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        AbstractC1797S0.m4049a(context);
        AbstractC1795R0.m4043a(this, getContext());
        C1685d c1685d = new C1685d(this);
        this.f6171b = c1685d;
        c1685d.m3783e(attributeSet, R.attr.radioButtonStyle);
        C1602b c1602b = new C1602b(this);
        this.f6172c = c1602b;
        c1602b.m3610k(attributeSet, R.attr.radioButtonStyle);
        C1802V c1802v = new C1802V(this);
        this.f6173d = c1802v;
        c1802v.m4061f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().m4120b(attributeSet, R.attr.radioButtonStyle);
    }

    private C1862v getEmojiTextViewHelper() {
        if (this.f6174e == null) {
            this.f6174e = new C1862v(this);
        }
        return this.f6174e;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1602b c1602b = this.f6172c;
        if (c1602b != null) {
            c1602b.m3600a();
        }
        C1802V c1802v = this.f6173d;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1602b c1602b = this.f6172c;
        if (c1602b != null) {
            return c1602b.m3607h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1602b c1602b = this.f6172c;
        if (c1602b != null) {
            return c1602b.m3608i();
        }
        return null;
    }

    @Override // p077V.InterfaceC0794s
    public ColorStateList getSupportButtonTintList() {
        C1685d c1685d = this.f6171b;
        if (c1685d != null) {
            return (ColorStateList) c1685d.f6127e;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C1685d c1685d = this.f6171b;
        if (c1685d != null) {
            return (PorterDuff.Mode) c1685d.f6128f;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6173d.m4059d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6173d.m4060e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().m4121c(z2);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1602b c1602b = this.f6172c;
        if (c1602b != null) {
            c1602b.m3612m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1602b c1602b = this.f6172c;
        if (c1602b != null) {
            c1602b.m3613n(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C1685d c1685d = this.f6171b;
        if (c1685d != null) {
            if (c1685d.f6125c) {
                c1685d.f6125c = false;
            } else {
                c1685d.f6125c = true;
                c1685d.m3779a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6173d;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6173d;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().m4122d(z2);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m4119a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1602b c1602b = this.f6172c;
        if (c1602b != null) {
            c1602b.m3618s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1602b c1602b = this.f6172c;
        if (c1602b != null) {
            c1602b.m3619t(mode);
        }
    }

    @Override // p077V.InterfaceC0794s
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C1685d c1685d = this.f6171b;
        if (c1685d != null) {
            c1685d.f6127e = colorStateList;
            c1685d.f6123a = true;
            c1685d.m3779a();
        }
    }

    @Override // p077V.InterfaceC0794s
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C1685d c1685d = this.f6171b;
        if (c1685d != null) {
            c1685d.f6128f = mode;
            c1685d.f6124b = true;
            c1685d.m3779a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1802V c1802v = this.f6173d;
        c1802v.m4066l(colorStateList);
        c1802v.m4058b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1802V c1802v = this.f6173d;
        c1802v.m4067m(mode);
        c1802v.m4058b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(AbstractC0415l.m962d0(getContext(), i));
    }
}
