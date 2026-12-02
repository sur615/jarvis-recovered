package p106d0;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.C1040h0;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.InterfaceC1042i0;
import p092a.AbstractC0979a;
import p096b.InterfaceC1105A;
import p120h.AbstractActivityC1430i;
import p139m0.C1685d;
import p139m0.InterfaceC1687f;

/* renamed from: d0.v */
/* loaded from: classes.dex */
public final class C1371v extends AbstractC0979a implements InterfaceC1042i0, InterfaceC1105A, InterfaceC1687f, InterfaceC1341M {

    /* renamed from: g */
    public final AbstractActivityC1430i f5060g;

    /* renamed from: h */
    public final AbstractActivityC1430i f5061h;

    /* renamed from: i */
    public final Handler f5062i;

    /* renamed from: j */
    public final C1337I f5063j;

    /* renamed from: k */
    public final /* synthetic */ AbstractActivityC1430i f5064k;

    public C1371v(AbstractActivityC1430i abstractActivityC1430i) {
        this.f5064k = abstractActivityC1430i;
        Handler handler = new Handler();
        this.f5063j = new C1337I();
        this.f5060g = abstractActivityC1430i;
        this.f5061h = abstractActivityC1430i;
        this.f5062i = handler;
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: H */
    public final View mo2063H(int i) {
        return this.f5064k.findViewById(i);
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: I */
    public final boolean mo2064I() {
        Window window = this.f5064k.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // p106d0.InterfaceC1341M
    /* renamed from: a */
    public final void mo3165a() {
    }

    @Override // p139m0.InterfaceC1687f
    /* renamed from: b */
    public final C1685d mo2469b() {
        return this.f5064k.f3873e.f6130b;
    }

    @Override // androidx.lifecycle.InterfaceC1042i0
    /* renamed from: d */
    public final C1040h0 mo2234d() {
        return this.f5064k.mo2234d();
    }

    @Override // androidx.lifecycle.InterfaceC1055v
    /* renamed from: e */
    public final C1057x mo2203e() {
        return this.f5064k.f5328w;
    }
}
