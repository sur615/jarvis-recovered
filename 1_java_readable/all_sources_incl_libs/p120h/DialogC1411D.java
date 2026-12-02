package p120h;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1023Y;
import com.jarvis.assistant.R;
import p040K2.AbstractC0407d;
import p055P.InterfaceC0549j;
import p070S2.AbstractC0730a;
import p092a.AbstractC0979a;
import p096b.DialogC1121p;
import p134l.C1571j;

/* renamed from: h.D */
/* loaded from: classes.dex */
public class DialogC1411D extends DialogC1121p implements InterfaceC1431j {

    /* renamed from: e */
    public LayoutInflaterFactory2C1409B f5214e;

    /* renamed from: f */
    public final C1410C f5215f;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [h.C] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DialogC1411D(Context context, int i) {
        super(context, r2);
        int i3;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i3 = typedValue.resourceId;
        } else {
            i3 = i;
        }
        this.f5215f = new InterfaceC0549j() { // from class: h.C
            @Override // p055P.InterfaceC0549j
            /* renamed from: c */
            public final boolean mo1270c(KeyEvent keyEvent) {
                return DialogC1411D.this.m3353h(keyEvent);
            }
        };
        AbstractC1437p m3351f = m3351f();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((LayoutInflaterFactory2C1409B) m3351f).f5183U = i;
        m3351f.mo3331d();
    }

    @Override // p096b.DialogC1121p, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3351f();
        layoutInflaterFactory2C1409B.m3346v();
        ((ViewGroup) layoutInflaterFactory2C1409B.f5164B.findViewById(android.R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C1409B.f5200n.m3407a(layoutInflaterFactory2C1409B.f5199m.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        m3351f().mo3332e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC0979a.m2056s(this.f5215f, getWindow().getDecorView(), this, keyEvent);
    }

    /* renamed from: f */
    public final AbstractC1437p m3351f() {
        if (this.f5214e == null) {
            ExecutorC1435n executorC1435n = AbstractC1437p.f5338b;
            this.f5214e = new LayoutInflaterFactory2C1409B(getContext(), getWindow(), this, this);
        }
        return this.f5214e;
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3351f();
        layoutInflaterFactory2C1409B.m3346v();
        return layoutInflaterFactory2C1409B.f5199m.findViewById(i);
    }

    /* renamed from: g */
    public final void m3352g() {
        AbstractC1023Y.m2219i(getWindow().getDecorView(), this);
        AbstractC0730a.m1568O(getWindow().getDecorView(), this);
        AbstractC0407d.m880l0(getWindow().getDecorView(), this);
    }

    /* renamed from: h */
    public final boolean m3353h(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3351f();
        if (layoutInflaterFactory2C1409B.f5202p != null) {
            layoutInflaterFactory2C1409B.m3350z();
            layoutInflaterFactory2C1409B.f5202p.getClass();
            layoutInflaterFactory2C1409B.m3321A(0);
        }
    }

    @Override // p096b.DialogC1121p, android.app.Dialog
    public void onCreate(Bundle bundle) {
        m3351f().mo3329a();
        super.onCreate(bundle);
        m3351f().mo3331d();
    }

    @Override // p096b.DialogC1121p, android.app.Dialog
    public final void onStop() {
        super.onStop();
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3351f();
        layoutInflaterFactory2C1409B.m3350z();
        C1421N c1421n = layoutInflaterFactory2C1409B.f5202p;
        if (c1421n != null) {
            c1421n.f5267z = false;
            C1571j c1571j = c1421n.f5266y;
            if (c1571j != null) {
                c1571j.m3523a();
            }
        }
    }

    @Override // p096b.DialogC1121p, android.app.Dialog
    public void setContentView(int i) {
        m3352g();
        m3351f().mo3334h(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m3351f().mo3338l(charSequence);
    }

    @Override // p096b.DialogC1121p, android.app.Dialog
    public void setContentView(View view) {
        m3352g();
        m3351f().mo3335i(view);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        m3351f().mo3338l(getContext().getString(i));
    }

    @Override // p096b.DialogC1121p, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m3352g();
        m3351f().mo3336j(view, layoutParams);
    }
}
