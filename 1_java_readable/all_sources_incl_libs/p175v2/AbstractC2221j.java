package p175v2;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2126a;
import p184y0.AbstractC2329c;
import p184y0.AbstractC2344r;
import p184y0.C2328b;
import p184y0.InterfaceC2339m;
import p186y2.AbstractC2351a;

/* renamed from: v2.j */
/* loaded from: classes.dex */
public abstract class AbstractC2221j {
    /* renamed from: a */
    public static C2216e m4636a(int i, int i3, EnumC2212a enumC2212a) {
        C2216e c2228q;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            enumC2212a = EnumC2212a.f7271b;
        }
        if (i != -2) {
            if (i == -1) {
                if (enumC2212a == EnumC2212a.f7271b) {
                    return new C2228q(1, EnumC2212a.f7272c, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
            if (i == 0) {
                c2228q = enumC2212a == EnumC2212a.f7271b ? new C2216e(0, null) : new C2228q(1, enumC2212a, null);
            } else {
                if (i != Integer.MAX_VALUE) {
                    return enumC2212a == EnumC2212a.f7271b ? new C2216e(i, null) : new C2228q(i, enumC2212a, null);
                }
                c2228q = new C2216e(Integer.MAX_VALUE, null);
            }
        } else if (enumC2212a == EnumC2212a.f7271b) {
            InterfaceC2220i.f7317a.getClass();
            c2228q = new C2216e(C2219h.f7316b, null);
        } else {
            c2228q = new C2228q(1, enumC2212a, null);
        }
        return c2228q;
    }

    /* renamed from: b */
    public static boolean m4637b(String str) {
        C2328b c2328b = AbstractC2344r.f7764a;
        Set<InterfaceC2339m> unmodifiableSet = Collections.unmodifiableSet(AbstractC2329c.f7757c);
        HashSet hashSet = new HashSet();
        for (InterfaceC2339m interfaceC2339m : unmodifiableSet) {
            if (((AbstractC2329c) interfaceC2339m).f7758a.equals(str)) {
                hashSet.add(interfaceC2339m);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            AbstractC2329c abstractC2329c = (AbstractC2329c) ((InterfaceC2339m) it.next());
            if (abstractC2329c.mo4847a() || abstractC2329c.mo4848b()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static void m4638c(InterfaceC1532p interfaceC1532p, AbstractC2126a abstractC2126a, AbstractC2126a abstractC2126a2) {
        try {
            AbstractC2351a.m4902h(AbstractC0407d.m864S(AbstractC0407d.m886p(abstractC2126a, abstractC2126a2, interfaceC1532p)), C0914j.f3069a, null);
        } catch (Throwable th) {
            abstractC2126a2.resumeWith(AbstractC0730a.m1591s(th));
            throw th;
        }
    }
}
