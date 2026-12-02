package p011C2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0929i;
import p133k2.InterfaceC1517a;

/* renamed from: C2.e */
/* loaded from: classes.dex */
public final class C0118e {

    /* renamed from: c */
    public static final C0118e f418c = new C0118e(AbstractC0929i.m1915G0(new ArrayList()), null);

    /* renamed from: a */
    public final Set f419a;

    /* renamed from: b */
    public final AbstractC0730a f420b;

    public C0118e(Set set, AbstractC0730a abstractC0730a) {
        this.f419a = set;
        this.f420b = abstractC0730a;
    }

    /* renamed from: a */
    public final void m263a(String str, InterfaceC1517a interfaceC1517a) {
        AbstractC1547i.m3505e("hostname", str);
        Iterator it = this.f419a.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0118e) {
            C0118e c0118e = (C0118e) obj;
            if (AbstractC1547i.m3501a(c0118e.f419a, this.f419a) && AbstractC1547i.m3501a(c0118e.f420b, this.f420b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f419a.hashCode() + 1517) * 41;
        AbstractC0730a abstractC0730a = this.f420b;
        return hashCode + (abstractC0730a != null ? abstractC0730a.hashCode() : 0);
    }
}
