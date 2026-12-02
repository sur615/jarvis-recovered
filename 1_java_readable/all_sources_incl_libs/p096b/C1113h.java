package p096b;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC1047n;
import androidx.lifecycle.InterfaceC1053t;
import androidx.lifecycle.InterfaceC1055v;
import kotlin.jvm.internal.AbstractC1547i;
import p120h.AbstractActivityC1430i;

/* renamed from: b.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C1113h implements InterfaceC1053t {

    /* renamed from: b */
    public final /* synthetic */ C1131z f3847b;

    /* renamed from: c */
    public final /* synthetic */ AbstractActivityC1430i f3848c;

    public /* synthetic */ C1113h(C1131z c1131z, AbstractActivityC1430i abstractActivityC1430i) {
        this.f3847b = c1131z;
        this.f3848c = abstractActivityC1430i;
    }

    @Override // androidx.lifecycle.InterfaceC1053t
    /* renamed from: a */
    public final void mo2195a(InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n) {
        C1131z c1131z = this.f3847b;
        AbstractActivityC1430i abstractActivityC1430i = this.f3848c;
        if (enumC1047n == EnumC1047n.ON_CREATE) {
            OnBackInvokedDispatcher m2461a = C1114i.f3849a.m2461a(abstractActivityC1430i);
            AbstractC1547i.m3505e("invoker", m2461a);
            c1131z.f3916e = m2461a;
            c1131z.m2486d(c1131z.f3918g);
        }
    }
}
