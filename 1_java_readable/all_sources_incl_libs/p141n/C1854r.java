package p141n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.jarvis.assistant.R;
import p026G1.C0247h;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p055P.AbstractC0521P;
import p092a.AbstractC0979a;
import p116g.AbstractC1399a;
import p135l0.C1602b;
import p139m0.C1685d;

/* renamed from: n.r */
/* loaded from: classes.dex */
public final class C1854r extends CheckedTextView {

    /* renamed from: b */
    public final C1685d f6411b;

    /* renamed from: c */
    public final C1602b f6412c;

    /* renamed from: d */
    public final C1802V f6413d;

    /* renamed from: e */
    public C1862v f6414e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0086 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x004d, B:5:0x0054, B:8:0x005a, B:9:0x007f, B:11:0x0086, B:12:0x008d, B:14:0x0094, B:21:0x0068, B:23:0x006e, B:25:0x0074), top: B:2:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0094 A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x004d, B:5:0x0054, B:8:0x005a, B:9:0x007f, B:11:0x0086, B:12:0x008d, B:14:0x0094, B:21:0x0068, B:23:0x006e, B:25:0x0074), top: B:2:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1854r(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        int resourceId;
        int resourceId2;
        AbstractC1797S0.m4049a(context);
        AbstractC1795R0.m4043a(this, getContext());
        C1802V c1802v = new C1802V(this);
        this.f6413d = c1802v;
        c1802v.m4061f(attributeSet, R.attr.checkedTextViewStyle);
        c1802v.m4058b();
        C1602b c1602b = new C1602b(this);
        this.f6412c = c1602b;
        c1602b.m3610k(attributeSet, R.attr.checkedTextViewStyle);
        this.f6411b = new C1685d(this);
        Context context2 = getContext();
        int[] iArr = AbstractC1399a.f5114l;
        C0247h m589t = C0247h.m589t(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) m589t.f886c;
        AbstractC0521P.m1223k(this, getContext(), iArr, attributeSet, (TypedArray) m589t.f886c, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(AbstractC0415l.m962d0(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    setCheckMarkTintList(m589t.m600k(2));
                }
                if (typedArray.hasValue(3)) {
                    setCheckMarkTintMode(AbstractC1843l0.m4103c(typedArray.getInt(3, -1), null));
                }
                m589t.m610w();
                getEmojiTextViewHelper().m4120b(attributeSet, R.attr.checkedTextViewStyle);
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(AbstractC0415l.m962d0(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            m589t.m610w();
            getEmojiTextViewHelper().m4120b(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            m589t.m610w();
            throw th;
        }
    }

    private C1862v getEmojiTextViewHelper() {
        if (this.f6414e == null) {
            this.f6414e = new C1862v(this);
        }
        return this.f6414e;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1802V c1802v = this.f6413d;
        if (c1802v != null) {
            c1802v.m4058b();
        }
        C1602b c1602b = this.f6412c;
        if (c1602b != null) {
            c1602b.m3600a();
        }
        C1685d c1685d = this.f6411b;
        if (c1685d != null) {
            c1685d.m3780b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0979a.m2041c0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1602b c1602b = this.f6412c;
        if (c1602b != null) {
            return c1602b.m3607h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1602b c1602b = this.f6412c;
        if (c1602b != null) {
            return c1602b.m3608i();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C1685d c1685d = this.f6411b;
        if (c1685d != null) {
            return (ColorStateList) c1685d.f6127e;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C1685d c1685d = this.f6411b;
        if (c1685d != null) {
            return (PorterDuff.Mode) c1685d.f6128f;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6413d.m4059d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6413d.m4060e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC0407d.m869a0(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().m4121c(z2);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1602b c1602b = this.f6412c;
        if (c1602b != null) {
            c1602b.m3612m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1602b c1602b = this.f6412c;
        if (c1602b != null) {
            c1602b.m3613n(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C1685d c1685d = this.f6411b;
        if (c1685d != null) {
            if (c1685d.f6125c) {
                c1685d.f6125c = false;
            } else {
                c1685d.f6125c = true;
                c1685d.m3780b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6413d;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6413d;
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

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1602b c1602b = this.f6412c;
        if (c1602b != null) {
            c1602b.m3618s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1602b c1602b = this.f6412c;
        if (c1602b != null) {
            c1602b.m3619t(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C1685d c1685d = this.f6411b;
        if (c1685d != null) {
            c1685d.f6127e = colorStateList;
            c1685d.f6123a = true;
            c1685d.m3780b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C1685d c1685d = this.f6411b;
        if (c1685d != null) {
            c1685d.f6128f = mode;
            c1685d.f6124b = true;
            c1685d.m3780b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1802V c1802v = this.f6413d;
        c1802v.m4066l(colorStateList);
        c1802v.m4058b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1802V c1802v = this.f6413d;
        c1802v.m4067m(mode);
        c1802v.m4058b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1802V c1802v = this.f6413d;
        if (c1802v != null) {
            c1802v.m4062g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(AbstractC0415l.m962d0(getContext(), i));
    }
}
