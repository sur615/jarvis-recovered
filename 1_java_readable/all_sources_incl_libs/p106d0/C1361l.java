package p106d0;

import android.app.Dialog;
import android.view.View;
import p092a.AbstractC0979a;

/* renamed from: d0.l */
/* loaded from: classes.dex */
public final class C1361l extends AbstractC0979a {

    /* renamed from: g */
    public final /* synthetic */ C1365p f4975g;

    /* renamed from: h */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1362m f4976h;

    public C1361l(DialogInterfaceOnCancelListenerC1362m dialogInterfaceOnCancelListenerC1362m, C1365p c1365p) {
        this.f4976h = dialogInterfaceOnCancelListenerC1362m;
        this.f4975g = c1365p;
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: H */
    public final View mo2063H(int i) {
        C1365p c1365p = this.f4975g;
        if (c1365p.mo2064I()) {
            return c1365p.mo2063H(i);
        }
        Dialog dialog = this.f4976h.f4988g0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: I */
    public final boolean mo2064I() {
        return this.f4975g.mo2064I() || this.f4976h.f4992k0;
    }
}
