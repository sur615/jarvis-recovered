package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0124k;
import p085X1.C0911g;
import p139m0.C1685d;
import p139m0.InterfaceC1684c;

/* renamed from: androidx.lifecycle.Z */
/* loaded from: classes.dex */
public final class C1024Z implements InterfaceC1684c {

    /* renamed from: a */
    public final C1685d f3625a;

    /* renamed from: b */
    public boolean f3626b;

    /* renamed from: c */
    public Bundle f3627c;

    /* renamed from: d */
    public final C0911g f3628d;

    public C1024Z(C1685d c1685d, InterfaceC1042i0 interfaceC1042i0) {
        AbstractC1547i.m3505e("savedStateRegistry", c1685d);
        this.f3625a = c1685d;
        this.f3628d = new C0911g(new C0124k(3, interfaceC1042i0));
    }

    @Override // p139m0.InterfaceC1684c
    /* renamed from: a */
    public final Bundle mo2207a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3627c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((C1026a0) this.f3628d.getValue()).f3630b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle mo2207a = ((C1020V) entry.getValue()).f3617e.mo2207a();
            if (!AbstractC1547i.m3501a(mo2207a, Bundle.EMPTY)) {
                bundle.putBundle(str, mo2207a);
            }
        }
        this.f3626b = false;
        return bundle;
    }

    /* renamed from: b */
    public final void m2220b() {
        if (this.f3626b) {
            return;
        }
        Bundle m3781c = this.f3625a.m3781c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3627c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (m3781c != null) {
            bundle.putAll(m3781c);
        }
        this.f3627c = bundle;
        this.f3626b = true;
    }
}
