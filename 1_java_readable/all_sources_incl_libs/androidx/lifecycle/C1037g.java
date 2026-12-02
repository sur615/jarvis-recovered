package androidx.lifecycle;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
import p089Z.AbstractC0944b;
import p089Z.C0953k;
import p089Z.RunnableC0955m;
import p139m0.C1685d;

/* renamed from: androidx.lifecycle.g */
/* loaded from: classes.dex */
public final class C1037g implements InterfaceC1053t {

    /* renamed from: b */
    public final /* synthetic */ int f3652b;

    /* renamed from: c */
    public final Object f3653c;

    /* renamed from: d */
    public final Object f3654d;

    public /* synthetic */ C1037g(Object obj, int i, Object obj2) {
        this.f3652b = i;
        this.f3653c = obj;
        this.f3654d = obj2;
    }

    @Override // androidx.lifecycle.InterfaceC1053t
    /* renamed from: a */
    public final void mo2195a(InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n) {
        switch (this.f3652b) {
            case 0:
                int i = AbstractC1035f.f3651a[enumC1047n.ordinal()];
                C0953k c0953k = (C0953k) this.f3653c;
                if (i == 3) {
                    c0953k.f3152c.getClass();
                    (Build.VERSION.SDK_INT >= 28 ? AbstractC0944b.m1942a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC0955m(), 500L);
                    c0953k.f3151b.m2246f(c0953k);
                } else if (i == 7) {
                    throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                InterfaceC1053t interfaceC1053t = (InterfaceC1053t) this.f3654d;
                if (interfaceC1053t != null) {
                    interfaceC1053t.mo2195a(interfaceC1055v, enumC1047n);
                    return;
                }
                return;
            case 1:
                if (enumC1047n == EnumC1047n.ON_START) {
                    ((C1057x) this.f3653c).m2246f(this);
                    ((C1685d) this.f3654d).m3785g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((C1027b) this.f3654d).f3631a;
                List list = (List) hashMap.get(enumC1047n);
                InterfaceC1054u interfaceC1054u = (InterfaceC1054u) this.f3653c;
                C1027b.m2221a(list, interfaceC1055v, enumC1047n, interfaceC1054u);
                C1027b.m2221a((List) hashMap.get(EnumC1047n.ON_ANY), interfaceC1055v, enumC1047n, interfaceC1054u);
                return;
        }
    }

    public C1037g(InterfaceC1054u interfaceC1054u) {
        this.f3652b = 2;
        this.f3653c = interfaceC1054u;
        C1031d c1031d = C1031d.f3642c;
        Class<?> cls = interfaceC1054u.getClass();
        C1027b c1027b = (C1027b) c1031d.f3643a.get(cls);
        this.f3654d = c1027b == null ? c1031d.m2227a(cls, null) : c1027b;
    }
}
