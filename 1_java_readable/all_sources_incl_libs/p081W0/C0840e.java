package p081W0;

import android.view.View;
import p055P.C0574v0;
import p055P.InterfaceC0561p;

/* renamed from: W0.e */
/* loaded from: classes.dex */
public final class C0840e implements InterfaceC0561p {

    /* renamed from: b */
    public final /* synthetic */ AbstractC0844i f2683b;

    public /* synthetic */ C0840e(AbstractC0844i abstractC0844i) {
        this.f2683b = abstractC0844i;
    }

    /* renamed from: a */
    public void m1727a(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        this.f2683b.m1730a(0);
    }

    @Override // p055P.InterfaceC0561p
    /* renamed from: f */
    public C0574v0 mo91f(View view, C0574v0 c0574v0) {
        int m1339a = c0574v0.m1339a();
        AbstractC0844i abstractC0844i = this.f2683b;
        abstractC0844i.f2718n = m1339a;
        abstractC0844i.f2719o = c0574v0.m1340b();
        abstractC0844i.f2720p = c0574v0.m1341c();
        abstractC0844i.m1735f();
        return c0574v0;
    }
}
