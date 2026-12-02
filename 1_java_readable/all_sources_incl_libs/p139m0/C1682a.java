package p139m0;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.AbstractC1023Y;
import androidx.lifecycle.AbstractC1032d0;
import androidx.lifecycle.C1040h0;
import androidx.lifecycle.EnumC1047n;
import androidx.lifecycle.InterfaceC1042i0;
import androidx.lifecycle.InterfaceC1053t;
import androidx.lifecycle.InterfaceC1055v;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p096b.C1115j;
import p106d0.AbstractComponentCallbacksC1369t;
import p120h.AbstractActivityC1430i;
import p164t.AbstractC2059a;

/* renamed from: m0.a */
/* loaded from: classes.dex */
public final class C1682a implements InterfaceC1053t {

    /* renamed from: b */
    public final /* synthetic */ int f6121b;

    /* renamed from: c */
    public final InterfaceC1687f f6122c;

    public /* synthetic */ C1682a(InterfaceC1687f interfaceC1687f, int i) {
        this.f6121b = i;
        this.f6122c = interfaceC1687f;
    }

    @Override // androidx.lifecycle.InterfaceC1053t
    /* renamed from: a */
    public final void mo2195a(InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n) {
        View view;
        switch (this.f6121b) {
            case 0:
                if (enumC1047n != EnumC1047n.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC1055v.mo2203e().m2246f(this);
                InterfaceC1687f interfaceC1687f = this.f6122c;
                Bundle m3781c = interfaceC1687f.mo2469b().m3781c("androidx.savedstate.Restarter");
                if (m3781c == null) {
                    return;
                }
                ArrayList<String> stringArrayList = m3781c.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> asSubclass = Class.forName(str, false, C1682a.class.getClassLoader()).asSubclass(InterfaceC1683b.class);
                        AbstractC1547i.m3504d("{\n                Class.…class.java)\n            }", asSubclass);
                        try {
                            Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object newInstance = declaredConstructor.newInstance(null);
                                AbstractC1547i.m3504d("{\n                constr…wInstance()\n            }", newInstance);
                                if (!(interfaceC1687f instanceof InterfaceC1042i0)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                }
                                C1040h0 mo2234d = ((InterfaceC1042i0) interfaceC1687f).mo2234d();
                                C1685d mo2469b = interfaceC1687f.mo2469b();
                                mo2234d.getClass();
                                LinkedHashMap linkedHashMap = mo2234d.f3656a;
                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    String str2 = (String) it.next();
                                    AbstractC1547i.m3505e("key", str2);
                                    AbstractC1032d0 abstractC1032d0 = (AbstractC1032d0) linkedHashMap.get(str2);
                                    AbstractC1547i.m3502b(abstractC1032d0);
                                    AbstractC1023Y.m2211a(abstractC1032d0, mo2469b, interfaceC1687f.mo2203e());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    mo2469b.m3785g();
                                }
                            } catch (Exception e) {
                                throw new RuntimeException(AbstractC2059a.m4321e("Failed to instantiate ", str), e);
                            }
                        } catch (NoSuchMethodException e3) {
                            throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                        }
                    } catch (ClassNotFoundException e4) {
                        throw new RuntimeException(AbstractC0087a.m241n("Class ", str, " wasn't found"), e4);
                    }
                }
                return;
            case 1:
                AbstractActivityC1430i abstractActivityC1430i = (AbstractActivityC1430i) this.f6122c;
                if (abstractActivityC1430i.f3874f == null) {
                    C1115j c1115j = (C1115j) abstractActivityC1430i.getLastNonConfigurationInstance();
                    if (c1115j != null) {
                        abstractActivityC1430i.f3874f = c1115j.f3850a;
                    }
                    if (abstractActivityC1430i.f3874f == null) {
                        abstractActivityC1430i.f3874f = new C1040h0();
                    }
                }
                abstractActivityC1430i.f3870b.m2246f(this);
                return;
            default:
                if (enumC1047n != EnumC1047n.ON_STOP || (view = ((AbstractComponentCallbacksC1369t) this.f6122c).f5018F) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
        }
    }
}
