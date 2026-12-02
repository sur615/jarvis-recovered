package p096b;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.sun.jna.Callback;
import kotlin.jvm.internal.AbstractC1547i;
import p056P0.C0585d;
import p133k2.InterfaceC1517a;

/* renamed from: b.t */
/* loaded from: classes.dex */
public final class C1125t {

    /* renamed from: a */
    public static final C1125t f3899a = new C1125t();

    /* renamed from: a */
    public final OnBackInvokedCallback m2479a(InterfaceC1517a interfaceC1517a) {
        AbstractC1547i.m3505e("onBackInvoked", interfaceC1517a);
        return new C0585d(1, interfaceC1517a);
    }

    /* renamed from: b */
    public final void m2480b(Object obj, int i, Object obj2) {
        AbstractC1547i.m3505e("dispatcher", obj);
        AbstractC1547i.m3505e(Callback.METHOD_NAME, obj2);
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
    }

    /* renamed from: c */
    public final void m2481c(Object obj, Object obj2) {
        AbstractC1547i.m3505e("dispatcher", obj);
        AbstractC1547i.m3505e(Callback.METHOD_NAME, obj2);
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
