package p141n;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import p092a.AbstractC0979a;
import p135l0.C1602b;

/* renamed from: n.p */
/* loaded from: classes.dex */
public class C1850p extends Button {

    /* renamed from: b */
    public final C1602b f6401b;

    /* renamed from: c */
    public final C1802V f6402c;

    /* renamed from: d */
    public C1862v f6403d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850p(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC1797S0.m4049a(context);
        AbstractC1795R0.m4043a(this, getContext());
        C1602b c1602b = new C1602b(this);
        this.f6401b = c1602b;
        c1602b.m3610k(attributeSet, i);
        C1802V c1802v = new C1802V(this);
        this.f6402c = c1802v;
        c1802v.m4061f(attributeSet, i);
        c1802v.m4058b();
        getEmojiTextViewHelper().m4120b(attributeSet, i);
    }

    private C1862v getEmojiTextViewHelper() {
        if (this.f6403d == null) {
            this.f6403d = new C1862v(this);
        }
        return this.f6403d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1602b c1602b = this.f6401b;
        if (c1602b != null) {
            c1602b.m3600a();
        }
        C1802V c1802v = this.f6402c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC1835h1.f6351c) {
            return super.getAutoSizeMaxTextSize();
        }
        C1802V c1802v = this.f6402c;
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
        C1802V c1802v = this.f6402c;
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
        C1802V c1802v = this.f6402c;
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
        C1802V c1802v = this.f6402c;
        return c1802v != null ? c1802v.f6284i.f6336f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC1835h1.f6351c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1802V c1802v = this.f6402c;
        if (c1802v != null) {
            return c1802v.f6284i.f6331a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0979a.m2041c0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1602b c1602b = this.f6401b;
        if (c1602b != null) {
            return c1602b.m3607h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1602b c1602b = this.f6401b;
        if (c1602b != null) {
            return c1602b.m3608i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6402c.m4059d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6402c.m4060e();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        super.onLayout(z2, i, i3, i4, i5);
        C1802V c1802v = this.f6402c;
        if (c1802v == null || AbstractC1835h1.f6351c) {
            return;
        }
        c1802v.f6284i.m4087a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i3, int i4) {
        super.onTextChanged(charSequence, i, i3, i4);
        C1802V c1802v = this.f6402c;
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
        C1802V c1802v = this.f6402c;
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
        C1802V c1802v = this.f6402c;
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
        C1802V c1802v = this.f6402c;
        if (c1802v != null) {
            c1802v.m4065k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1602b c1602b = this.f6401b;
        if (c1602b != null) {
            c1602b.m3612m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1602b c1602b = this.f6401b;
        if (c1602b != null) {
            c1602b.m3613n(i);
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

    public void setSupportAllCaps(boolean z2) {
        C1802V c1802v = this.f6402c;
        if (c1802v != null) {
            c1802v.f6276a.setAllCaps(z2);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1602b c1602b = this.f6401b;
        if (c1602b != null) {
            c1602b.m3618s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1602b c1602b = this.f6401b;
        if (c1602b != null) {
            c1602b.m3619t(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1802V c1802v = this.f6402c;
        c1802v.m4066l(colorStateList);
        c1802v.m4058b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1802V c1802v = this.f6402c;
        c1802v.m4067m(mode);
        c1802v.m4058b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1802V c1802v = this.f6402c;
        if (c1802v != null) {
            c1802v.m4062g(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f3) {
        boolean z2 = AbstractC1835h1.f6351c;
        if (z2) {
            super.setTextSize(i, f3);
            return;
        }
        C1802V c1802v = this.f6402c;
        if (c1802v == null || z2) {
            return;
        }
        C1825e0 c1825e0 = c1802v.f6284i;
        if (c1825e0.m4089f()) {
            return;
        }
        c1825e0.m4090g(i, f3);
    }
}
