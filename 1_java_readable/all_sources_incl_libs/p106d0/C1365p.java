package p106d0;

import android.view.View;
import p092a.AbstractC0979a;

/* renamed from: d0.p */
/* loaded from: classes.dex */
public final class C1365p extends AbstractC0979a {

    /* renamed from: g */
    public final /* synthetic */ AbstractComponentCallbacksC1369t f4995g;

    public C1365p(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        this.f4995g = abstractComponentCallbacksC1369t;
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: H */
    public final View mo2063H(int i) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4995g;
        View view = abstractComponentCallbacksC1369t.f5018F;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + abstractComponentCallbacksC1369t + " does not have a view");
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: I */
    public final boolean mo2064I() {
        return this.f4995g.f5018F != null;
    }
}
