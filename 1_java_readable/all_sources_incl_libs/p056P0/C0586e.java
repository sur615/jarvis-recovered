package p056P0;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* renamed from: P0.e */
/* loaded from: classes.dex */
public class C0586e {

    /* renamed from: a */
    public OnBackInvokedCallback f2037a;

    /* renamed from: a */
    public OnBackInvokedCallback mo1369a(InterfaceC0583b interfaceC0583b) {
        Objects.requireNonNull(interfaceC0583b);
        return new C0585d(0, interfaceC0583b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0005, code lost:
    
        r3 = r3.findOnBackInvokedDispatcher();
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1370b(InterfaceC0583b interfaceC0583b, View view, boolean z2) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (this.f2037a == null && findOnBackInvokedDispatcher != null) {
            OnBackInvokedCallback mo1369a = mo1369a(interfaceC0583b);
            this.f2037a = mo1369a;
            findOnBackInvokedDispatcher.registerOnBackInvokedCallback(z2 ? 1000000 : 0, mo1369a);
        }
    }

    /* renamed from: c */
    public void m1371c(View view) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        findOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher == null) {
            return;
        }
        findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f2037a);
        this.f2037a = null;
    }
}
