package p096b;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.EnumC1047n;
import androidx.lifecycle.InterfaceC1053t;
import androidx.lifecycle.InterfaceC1055v;
import kotlin.jvm.internal.AbstractC1547i;
import p120h.AbstractActivityC1430i;
import p139m0.C1685d;

/* renamed from: b.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C1110e implements InterfaceC1053t {

    /* renamed from: b */
    public final /* synthetic */ int f3841b;

    /* renamed from: c */
    public final /* synthetic */ Object f3842c;

    public /* synthetic */ C1110e(int i, Object obj) {
        this.f3841b = i;
        this.f3842c = obj;
    }

    @Override // androidx.lifecycle.InterfaceC1053t
    /* renamed from: a */
    public final void mo2195a(InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n) {
        Window window;
        View peekDecorView;
        switch (this.f3841b) {
            case 0:
                AbstractActivityC1430i abstractActivityC1430i = (AbstractActivityC1430i) this.f3842c;
                if (enumC1047n == EnumC1047n.ON_STOP && (window = abstractActivityC1430i.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                    peekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                AbstractActivityC1430i abstractActivityC1430i2 = (AbstractActivityC1430i) this.f3842c;
                if (enumC1047n == EnumC1047n.ON_DESTROY) {
                    abstractActivityC1430i2.f3871c.f4011b = null;
                    if (!abstractActivityC1430i2.isChangingConfigurations()) {
                        abstractActivityC1430i2.mo2234d().m2233a();
                    }
                    ViewTreeObserverOnDrawListenerC1116k viewTreeObserverOnDrawListenerC1116k = abstractActivityC1430i2.f3875g;
                    AbstractActivityC1430i abstractActivityC1430i3 = viewTreeObserverOnDrawListenerC1116k.f3854e;
                    abstractActivityC1430i3.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC1116k);
                    abstractActivityC1430i3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC1116k);
                    break;
                }
                break;
            default:
                C1685d c1685d = (C1685d) this.f3842c;
                AbstractC1547i.m3505e("this$0", c1685d);
                if (enumC1047n != EnumC1047n.ON_START) {
                    if (enumC1047n == EnumC1047n.ON_STOP) {
                        c1685d.f6125c = false;
                        break;
                    }
                } else {
                    c1685d.f6125c = true;
                    break;
                }
                break;
        }
    }
}
