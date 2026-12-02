package p141n;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import p026G1.C0247h;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p092a.AbstractC0979a;
import p135l0.C1602b;

/* renamed from: n.o */
/* loaded from: classes.dex */
public class C1848o extends AutoCompleteTextView {

    /* renamed from: e */
    public static final int[] f6397e = {R.attr.popupBackground};

    /* renamed from: b */
    public final C1602b f6398b;

    /* renamed from: c */
    public final C1802V f6399c;

    /* renamed from: d */
    public final C1761A f6400d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1848o(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.jarvis.assistant.R.attr.autoCompleteTextViewStyle);
        AbstractC1797S0.m4049a(context);
        AbstractC1795R0.m4043a(this, getContext());
        C0247h m589t = C0247h.m589t(getContext(), attributeSet, f6397e, com.jarvis.assistant.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) m589t.f886c).hasValue(0)) {
            setDropDownBackgroundDrawable(m589t.m601l(0));
        }
        m589t.m610w();
        C1602b c1602b = new C1602b(this);
        this.f6398b = c1602b;
        c1602b.m3610k(attributeSet, com.jarvis.assistant.R.attr.autoCompleteTextViewStyle);
        C1802V c1802v = new C1802V(this);
        this.f6399c = c1802v;
        c1802v.m4061f(attributeSet, com.jarvis.assistant.R.attr.autoCompleteTextViewStyle);
        c1802v.m4058b();
        C1761A c1761a = new C1761A(this);
        this.f6400d = c1761a;
        c1761a.mo4000b(attributeSet, com.jarvis.assistant.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener m3999a = c1761a.m3999a(keyListener);
        if (m3999a == keyListener) {
            return;
        }
        super.setKeyListener(m3999a);
        super.setRawInputType(inputType);
        super.setFocusable(isFocusable);
        super.setClickable(isClickable);
        super.setLongClickable(isLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1602b c1602b = this.f6398b;
        if (c1602b != null) {
            c1602b.m3600a();
        }
        C1802V c1802v = this.f6399c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0979a.m2041c0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1602b c1602b = this.f6398b;
        if (c1602b != null) {
            return c1602b.m3607h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1602b c1602b = this.f6398b;
        if (c1602b != null) {
            return c1602b.m3608i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6399c.m4059d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6399c.m4060e();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC0407d.m869a0(editorInfo, onCreateInputConnection, this);
        return this.f6400d.m4001c(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1602b c1602b = this.f6398b;
        if (c1602b != null) {
            c1602b.m3612m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1602b c1602b = this.f6398b;
        if (c1602b != null) {
            c1602b.m3613n(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6399c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6399c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0979a.m2042d0(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(AbstractC0415l.m962d0(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        this.f6400d.m4002d(z2);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f6400d.m3999a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1602b c1602b = this.f6398b;
        if (c1602b != null) {
            c1602b.m3618s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1602b c1602b = this.f6398b;
        if (c1602b != null) {
            c1602b.m3619t(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1802V c1802v = this.f6399c;
        c1802v.m4066l(colorStateList);
        c1802v.m4058b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1802V c1802v = this.f6399c;
        c1802v.m4067m(mode);
        c1802v.m4058b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1802V c1802v = this.f6399c;
        if (c1802v != null) {
            c1802v.m4062g(context, i);
        }
    }
}
