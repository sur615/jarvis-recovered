package p141n;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import com.jarvis.assistant.R;
import p004B.C0031a;
import p040K2.AbstractC0407d;
import p055P.AbstractC0521P;
import p055P.C0537d;
import p055P.C0541f;
import p055P.InterfaceC0535c;
import p055P.InterfaceC0565r;
import p061Q1.C0654b;
import p074U.C0747b;
import p077V.C0793r;
import p092a.AbstractC0979a;
import p135l0.C1602b;

/* renamed from: n.u */
/* loaded from: classes.dex */
public class C1860u extends EditText implements InterfaceC0565r {

    /* renamed from: b */
    public final C1602b f6433b;

    /* renamed from: c */
    public final C1802V f6434c;

    /* renamed from: d */
    public final C1761A f6435d;

    /* renamed from: e */
    public final C0793r f6436e;

    /* renamed from: f */
    public final C1761A f6437f;

    /* renamed from: g */
    public C1858t f6438g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1860u(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        AbstractC1797S0.m4049a(context);
        AbstractC1795R0.m4043a(this, getContext());
        C1602b c1602b = new C1602b(this);
        this.f6433b = c1602b;
        c1602b.m3610k(attributeSet, R.attr.editTextStyle);
        C1802V c1802v = new C1802V(this);
        this.f6434c = c1802v;
        c1802v.m4061f(attributeSet, R.attr.editTextStyle);
        c1802v.m4058b();
        C1761A c1761a = new C1761A();
        c1761a.f6167b = this;
        this.f6435d = c1761a;
        this.f6436e = new C0793r();
        C1761A c1761a2 = new C1761A(this);
        this.f6437f = c1761a2;
        c1761a2.mo4000b(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener m3999a = c1761a2.m3999a(keyListener);
        if (m3999a == keyListener) {
            return;
        }
        super.setKeyListener(m3999a);
        super.setRawInputType(inputType);
        super.setFocusable(isFocusable);
        super.setClickable(isClickable);
        super.setLongClickable(isLongClickable);
    }

    private C1858t getSuperCaller() {
        if (this.f6438g == null) {
            this.f6438g = new C1858t(this);
        }
        return this.f6438g;
    }

    @Override // p055P.InterfaceC0565r
    /* renamed from: a */
    public final C0541f mo1328a(C0541f c0541f) {
        return this.f6436e.m1704a(this, c0541f);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1602b c1602b = this.f6433b;
        if (c1602b != null) {
            c1602b.m3600a();
        }
        C1802V c1802v = this.f6434c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0979a.m2041c0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1602b c1602b = this.f6433b;
        if (c1602b != null) {
            return c1602b.m3607h();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1602b c1602b = this.f6433b;
        if (c1602b != null) {
            return c1602b.m3608i();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6434c.m4059d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6434c.m4060e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C1761A c1761a;
        if (Build.VERSION.SDK_INT >= 28 || (c1761a = this.f6435d) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c1761a.f6168c;
        return textClassifier == null ? AbstractC1791P.m4042a((TextView) c1761a.f6167b) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] m1218f;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f6434c.getClass();
        C1802V.m4056h(editorInfo, onCreateInputConnection, this);
        AbstractC0407d.m869a0(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (m1218f = AbstractC0521P.m1218f(this)) != null) {
            editorInfo.contentMimeTypes = m1218f;
            onCreateInputConnection = new C0747b(onCreateInputConnection, new C0654b(1, this));
        }
        return this.f6437f.m4001c(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean z2 = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && AbstractC0521P.m1218f(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z2 = AbstractC1767D.m4004a(dragEvent, this, activity);
            }
        }
        if (z2) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        InterfaceC0535c interfaceC0535c;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31 || AbstractC0521P.m1218f(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i3 >= 31) {
                interfaceC0535c = new C0031a(primaryClip, 1);
            } else {
                C0537d c0537d = new C0537d();
                c0537d.f1944c = primaryClip;
                c0537d.f1945d = 1;
                interfaceC0535c = c0537d;
            }
            interfaceC0535c.mo98m(i == 16908322 ? 0 : 1);
            AbstractC0521P.m1220h(this, interfaceC0535c.mo89d());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1602b c1602b = this.f6433b;
        if (c1602b != null) {
            c1602b.m3612m();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1602b c1602b = this.f6433b;
        if (c1602b != null) {
            c1602b.m3613n(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6434c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1802V c1802v = this.f6434c;
        if (c1802v != null) {
            c1802v.m4058b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0979a.m2042d0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        this.f6437f.m4002d(z2);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f6437f.m3999a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1602b c1602b = this.f6433b;
        if (c1602b != null) {
            c1602b.m3618s(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1602b c1602b = this.f6433b;
        if (c1602b != null) {
            c1602b.m3619t(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1802V c1802v = this.f6434c;
        c1802v.m4066l(colorStateList);
        c1802v.m4058b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1802V c1802v = this.f6434c;
        c1802v.m4067m(mode);
        c1802v.m4058b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1802V c1802v = this.f6434c;
        if (c1802v != null) {
            c1802v.m4062g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C1761A c1761a;
        if (Build.VERSION.SDK_INT >= 28 || (c1761a = this.f6435d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c1761a.f6168c = textClassifier;
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}
