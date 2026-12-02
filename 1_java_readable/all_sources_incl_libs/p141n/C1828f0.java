package p141n;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import p135l0.C1602b;

/* renamed from: n.f0 */
/* loaded from: classes.dex */
public final class C1828f0 extends ToggleButton {

    /* renamed from: b */
    public final C1602b f6343b;

    /* renamed from: c */
    public final C1802V f6344c;

    /* renamed from: d */
    public C1862v f6345d;

    public C1828f0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        AbstractC1795R0.m4043a(this, getContext());
        C1602b c1602b = new C1602b(this);
        this.f6343b = c1602b;
        c1602b.m3610k(attributeSet, R.attr.buttonStyleToggle);
        C1802V c1802v = new C1802V(this);
        this.f6344c = c1802v;
        c1802v.m4061f(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().m4120b(attributeSet, R.attr.buttonStyleToggle);
    }

    private C1862v getEmojiTextViewHelper() {
        if (this.f6345d == null) {
            this.f6345d = new C1862v(this);
        }
        return this.f6345d;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1602b c1602b = this.f6343b;
        if (c1602b != null) {
            c1602b.m3600a();
        }
        C1802V c1802v = this.f6344c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1602b c1602b = this.f6343b;
        if (c1602b != null) {
            return c1602b.m3607h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1602b c1602b = this.f6343b;
        if (c1602b != null) {
            return c1602b.m3608i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6344c.m4059d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6344c.m4060e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().m4121c(z2);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1602b c1602b = this.f6343b;
        if (c1602b != null) {
            c1602b.m3612m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1602b c1602b = this.f6343b;
        if (c1602b != null) {
            c1602b.m3613n(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6344c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6344c;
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
        C1602b c1602b = this.f6343b;
        if (c1602b != null) {
            c1602b.m3618s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1602b c1602b = this.f6343b;
        if (c1602b != null) {
            c1602b.m3619t(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1802V c1802v = this.f6344c;
        c1802v.m4066l(colorStateList);
        c1802v.m4058b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1802V c1802v = this.f6344c;
        c1802v.m4067m(mode);
        c1802v.m4058b();
    }
}
