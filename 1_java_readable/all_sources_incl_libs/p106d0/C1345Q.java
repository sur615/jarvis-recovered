package p106d0;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.AbstractC1023Y;
import androidx.lifecycle.C1034e0;
import androidx.lifecycle.C1040h0;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.EnumC1047n;
import androidx.lifecycle.InterfaceC1042i0;
import androidx.lifecycle.InterfaceC1043j;
import java.util.LinkedHashMap;
import p117g0.C1402c;
import p139m0.C1685d;
import p139m0.C1686e;
import p139m0.InterfaceC1687f;

/* renamed from: d0.Q */
/* loaded from: classes.dex */
public final class C1345Q implements InterfaceC1043j, InterfaceC1687f, InterfaceC1042i0 {

    /* renamed from: b */
    public final AbstractComponentCallbacksC1369t f4904b;

    /* renamed from: c */
    public final C1040h0 f4905c;

    /* renamed from: d */
    public C1057x f4906d = null;

    /* renamed from: e */
    public C1686e f4907e = null;

    public C1345Q(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t, C1040h0 c1040h0) {
        this.f4904b = abstractComponentCallbacksC1369t;
        this.f4905c = c1040h0;
    }

    @Override // androidx.lifecycle.InterfaceC1043j
    /* renamed from: a */
    public final C1402c mo2235a() {
        Application application;
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4904b;
        Context applicationContext = abstractComponentCallbacksC1369t.m3275K().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C1402c c1402c = new C1402c(0);
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1402c.f5130a;
        if (application != null) {
            linkedHashMap.put(C1034e0.f3649d, application);
        }
        linkedHashMap.put(AbstractC1023Y.f3621a, this);
        linkedHashMap.put(AbstractC1023Y.f3622b, this);
        Bundle bundle = abstractComponentCallbacksC1369t.f5038g;
        if (bundle != null) {
            linkedHashMap.put(AbstractC1023Y.f3623c, bundle);
        }
        return c1402c;
    }

    @Override // p139m0.InterfaceC1687f
    /* renamed from: b */
    public final C1685d mo2469b() {
        m3242f();
        return this.f4907e.f6130b;
    }

    /* renamed from: c */
    public final void m3241c(EnumC1047n enumC1047n) {
        this.f4906d.m2244d(enumC1047n);
    }

    @Override // androidx.lifecycle.InterfaceC1042i0
    /* renamed from: d */
    public final C1040h0 mo2234d() {
        m3242f();
        return this.f4905c;
    }

    @Override // androidx.lifecycle.InterfaceC1055v
    /* renamed from: e */
    public final C1057x mo2203e() {
        m3242f();
        return this.f4906d;
    }

    /* renamed from: f */
    public final void m3242f() {
        if (this.f4906d == null) {
            this.f4906d = new C1057x(this);
            C1686e c1686e = new C1686e(this);
            this.f4907e = c1686e;
            c1686e.m3786a();
            AbstractC1023Y.m2214d(this);
        }
    }
}
