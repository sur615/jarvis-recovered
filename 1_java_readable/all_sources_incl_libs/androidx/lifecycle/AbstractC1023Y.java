package androidx.lifecycle;

import android.os.Bundle;
import android.view.View;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1559u;
import p003A2.C0021e;
import p026G1.C0247h;
import p061Q1.C0650V;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0914j;
import p099b2.C1176j;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p117g0.AbstractC1401b;
import p117g0.C1400a;
import p117g0.C1402c;
import p121h0.C1448a;
import p121h0.C1450c;
import p133k2.InterfaceC1532p;
import p139m0.C1685d;
import p139m0.InterfaceC1684c;
import p139m0.InterfaceC1687f;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.C2153n0;
import p186y2.AbstractC2365o;

/* renamed from: androidx.lifecycle.Y */
/* loaded from: classes.dex */
public abstract class AbstractC1023Y {

    /* renamed from: a */
    public static final C0752e f3621a = new C0752e();

    /* renamed from: b */
    public static final C0752e f3622b = new C0752e();

    /* renamed from: c */
    public static final C0752e f3623c = new C0752e();

    /* renamed from: d */
    public static final C1450c f3624d = new C1450c();

    /* renamed from: a */
    public static final void m2211a(AbstractC1032d0 abstractC1032d0, C1685d c1685d, C1057x c1057x) {
        AbstractC1547i.m3505e("registry", c1685d);
        AbstractC1547i.m3505e("lifecycle", c1057x);
        C1021W c1021w = (C1021W) abstractC1032d0.m2230c("androidx.lifecycle.savedstate.vm.tag");
        if (c1021w == null || c1021w.f3620d) {
            return;
        }
        c1021w.m2209b(c1685d, c1057x);
        EnumC1048o enumC1048o = c1057x.f3674d;
        if (enumC1048o == EnumC1048o.f3659c || enumC1048o.compareTo(EnumC1048o.f3661e) >= 0) {
            c1685d.m3785g();
        } else {
            c1057x.m2241a(new C1037g(c1057x, 1, c1685d));
        }
    }

    /* renamed from: b */
    public static C1020V m2212b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new C1020V();
            }
            HashMap hashMap = new HashMap();
            for (String str : bundle2.keySet()) {
                AbstractC1547i.m3504d("key", str);
                hashMap.put(str, bundle2.get(str));
            }
            return new C1020V(hashMap);
        }
        ClassLoader classLoader = C1020V.class.getClassLoader();
        AbstractC1547i.m3502b(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = parcelableArrayList.get(i);
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.String", obj);
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i));
        }
        return new C1020V(linkedHashMap);
    }

    /* renamed from: c */
    public static final C1020V m2213c(C1402c c1402c) {
        C0752e c0752e = f3621a;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1402c.f5130a;
        InterfaceC1687f interfaceC1687f = (InterfaceC1687f) linkedHashMap.get(c0752e);
        if (interfaceC1687f == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC1042i0 interfaceC1042i0 = (InterfaceC1042i0) linkedHashMap.get(f3622b);
        if (interfaceC1042i0 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f3623c);
        String str = (String) linkedHashMap.get(C1450c.f5369a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        InterfaceC1684c m3782d = interfaceC1687f.mo2469b().m3782d();
        C1024Z c1024z = m3782d instanceof C1024Z ? (C1024Z) m3782d : null;
        if (c1024z == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = m2216f(interfaceC1042i0).f3630b;
        C1020V c1020v = (C1020V) linkedHashMap2.get(str);
        if (c1020v != null) {
            return c1020v;
        }
        Class[] clsArr = C1020V.f3612f;
        c1024z.m2220b();
        Bundle bundle2 = c1024z.f3627c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = c1024z.f3627c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = c1024z.f3627c;
        if (bundle5 != null && bundle5.isEmpty()) {
            c1024z.f3627c = null;
        }
        C1020V m2212b = m2212b(bundle3, bundle);
        linkedHashMap2.put(str, m2212b);
        return m2212b;
    }

    /* renamed from: d */
    public static final void m2214d(InterfaceC1687f interfaceC1687f) {
        EnumC1048o enumC1048o = interfaceC1687f.mo2203e().f3674d;
        if (enumC1048o != EnumC1048o.f3659c && enumC1048o != EnumC1048o.f3660d) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (interfaceC1687f.mo2469b().m3782d() == null) {
            C1024Z c1024z = new C1024Z(interfaceC1687f.mo2469b(), (InterfaceC1042i0) interfaceC1687f);
            interfaceC1687f.mo2469b().m3784f("androidx.lifecycle.internal.SavedStateHandlesProvider", c1024z);
            interfaceC1687f.mo2203e().m2241a(new C1033e(1, c1024z));
        }
    }

    /* renamed from: e */
    public static final C1050q m2215e(InterfaceC1055v interfaceC1055v) {
        C1050q c1050q;
        AbstractC1547i.m3505e("<this>", interfaceC1055v);
        C1057x mo2203e = interfaceC1055v.mo2203e();
        AbstractC1547i.m3505e("<this>", mo2203e);
        loop0: while (true) {
            AtomicReference atomicReference = mo2203e.f3671a;
            c1050q = (C1050q) atomicReference.get();
            if (c1050q == null) {
                C2153n0 m4499b = AbstractC2168v.m4499b();
                C0021e c0021e = AbstractC2103C.f7000a;
                c1050q = new C1050q(mo2203e, AbstractC0730a.m1566M(m4499b, AbstractC2365o.f7814a.f7249g));
                while (!atomicReference.compareAndSet(null, c1050q)) {
                    if (atomicReference.get() != null) {
                        break;
                    }
                }
                C0021e c0021e2 = AbstractC2103C.f7000a;
                AbstractC2168v.m4514q(c1050q, AbstractC2365o.f7814a.f7249g, null, new C1049p(c1050q, null), 2);
                break loop0;
            }
            break;
        }
        return c1050q;
    }

    /* renamed from: f */
    public static final C1026a0 m2216f(InterfaceC1042i0 interfaceC1042i0) {
        C1022X c1022x = new C1022X();
        C1040h0 mo2234d = interfaceC1042i0.mo2234d();
        AbstractC1401b mo2235a = interfaceC1042i0 instanceof InterfaceC1043j ? ((InterfaceC1043j) interfaceC1042i0).mo2235a() : C1400a.f5129b;
        AbstractC1547i.m3505e("store", mo2234d);
        AbstractC1547i.m3505e("defaultCreationExtras", mo2235a);
        return (C1026a0) new C0247h(mo2234d, c1022x, mo2235a).m606q(AbstractC1559u.m3511a(C1026a0.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    /* renamed from: g */
    public static final C1448a m2217g(C0650V c0650v) {
        C1448a c1448a;
        InterfaceC1175i interfaceC1175i;
        synchronized (f3624d) {
            c1448a = (C1448a) c0650v.m2230c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c1448a == null) {
                try {
                    C0021e c0021e = AbstractC2103C.f7000a;
                    interfaceC1175i = AbstractC2365o.f7814a.f7249g;
                } catch (IllegalStateException unused) {
                    interfaceC1175i = C1176j.f4007b;
                }
                C1448a c1448a2 = new C1448a(interfaceC1175i.plus(AbstractC2168v.m4499b()));
                c0650v.m2228a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c1448a2);
                c1448a = c1448a2;
            }
        }
        return c1448a;
    }

    /* renamed from: h */
    public static final Object m2218h(InterfaceC1055v interfaceC1055v, InterfaceC1532p interfaceC1532p, AbstractC1384h abstractC1384h) {
        Object m4503f;
        C1057x mo2203e = interfaceC1055v.mo2203e();
        EnumC1048o enumC1048o = mo2203e.f3674d;
        EnumC1048o enumC1048o2 = EnumC1048o.f3658b;
        C0914j c0914j = C0914j.f3069a;
        if (enumC1048o == enumC1048o2 || (m4503f = AbstractC2168v.m4503f(new C1015P(mo2203e, interfaceC1532p, null), abstractC1384h)) != EnumC1187a.f4024b) {
            m4503f = c0914j;
        }
        return m4503f == EnumC1187a.f4024b ? m4503f : c0914j;
    }

    /* renamed from: i */
    public static final void m2219i(View view, InterfaceC1055v interfaceC1055v) {
        AbstractC1547i.m3505e("<this>", view);
        view.setTag(R.id.view_tree_lifecycle_owner, interfaceC1055v);
    }
}
