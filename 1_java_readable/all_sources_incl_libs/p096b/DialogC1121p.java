package p096b;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC1023Y;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.EnumC1047n;
import androidx.lifecycle.InterfaceC1055v;
import kotlin.jvm.internal.AbstractC1547i;
import p012D.RunnableC0140a;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p139m0.C1685d;
import p139m0.C1686e;
import p139m0.InterfaceC1687f;

/* renamed from: b.p */
/* loaded from: classes.dex */
public class DialogC1121p extends Dialog implements InterfaceC1055v, InterfaceC1105A, InterfaceC1687f {

    /* renamed from: b */
    public C1057x f3889b;

    /* renamed from: c */
    public final C1686e f3890c;

    /* renamed from: d */
    public final C1131z f3891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC1121p(Context context, int i) {
        super(context, i);
        AbstractC1547i.m3505e("context", context);
        this.f3890c = new C1686e(this);
        this.f3891d = new C1131z(new RunnableC0140a(15, this));
    }

    /* renamed from: a */
    public static void m2476a(DialogC1121p dialogC1121p) {
        AbstractC1547i.m3505e("this$0", dialogC1121p);
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        AbstractC1547i.m3505e("view", view);
        m2478d();
        super.addContentView(view, layoutParams);
    }

    @Override // p139m0.InterfaceC1687f
    /* renamed from: b */
    public final C1685d mo2469b() {
        return this.f3890c.f6130b;
    }

    /* renamed from: c */
    public final C1057x m2477c() {
        C1057x c1057x = this.f3889b;
        if (c1057x != null) {
            return c1057x;
        }
        C1057x c1057x2 = new C1057x(this);
        this.f3889b = c1057x2;
        return c1057x2;
    }

    /* renamed from: d */
    public final void m2478d() {
        Window window = getWindow();
        AbstractC1547i.m3502b(window);
        View decorView = window.getDecorView();
        AbstractC1547i.m3504d("window!!.decorView", decorView);
        AbstractC1023Y.m2219i(decorView, this);
        Window window2 = getWindow();
        AbstractC1547i.m3502b(window2);
        View decorView2 = window2.getDecorView();
        AbstractC1547i.m3504d("window!!.decorView", decorView2);
        AbstractC0407d.m880l0(decorView2, this);
        Window window3 = getWindow();
        AbstractC1547i.m3502b(window3);
        View decorView3 = window3.getDecorView();
        AbstractC1547i.m3504d("window!!.decorView", decorView3);
        AbstractC0730a.m1568O(decorView3, this);
    }

    @Override // androidx.lifecycle.InterfaceC1055v
    /* renamed from: e */
    public final C1057x mo2203e() {
        return m2477c();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f3891d.m2485c();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            AbstractC1547i.m3504d("onBackInvokedDispatcher", onBackInvokedDispatcher);
            C1131z c1131z = this.f3891d;
            c1131z.getClass();
            c1131z.f3916e = onBackInvokedDispatcher;
            c1131z.m2486d(c1131z.f3918g);
        }
        this.f3890c.m3787b(bundle);
        m2477c().m2244d(EnumC1047n.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        AbstractC1547i.m3504d("super.onSaveInstanceState()", onSaveInstanceState);
        this.f3890c.m3788c(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        m2477c().m2244d(EnumC1047n.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        m2477c().m2244d(EnumC1047n.ON_DESTROY);
        this.f3889b = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        m2478d();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        AbstractC1547i.m3505e("view", view);
        m2478d();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        AbstractC1547i.m3505e("view", view);
        m2478d();
        super.setContentView(view, layoutParams);
    }
}
