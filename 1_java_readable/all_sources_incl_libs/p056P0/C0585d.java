package p056P0;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.internal.AbstractC1547i;
import p120h.LayoutInflaterFactory2C1409B;
import p133k2.InterfaceC1517a;

/* renamed from: P0.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C0585d implements OnBackInvokedCallback {

    /* renamed from: a */
    public final /* synthetic */ int f2035a;

    /* renamed from: b */
    public final /* synthetic */ Object f2036b;

    public /* synthetic */ C0585d(int i, Object obj) {
        this.f2035a = i;
        this.f2036b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f2035a) {
            case 0:
                ((InterfaceC0583b) this.f2036b).mo1357b();
                break;
            case 1:
                InterfaceC1517a interfaceC1517a = (InterfaceC1517a) this.f2036b;
                AbstractC1547i.m3505e("$onBackInvoked", interfaceC1517a);
                interfaceC1517a.invoke();
                break;
            case 2:
                ((LayoutInflaterFactory2C1409B) this.f2036b).m3323C();
                break;
            default:
                ((Runnable) this.f2036b).run();
                break;
        }
    }
}
