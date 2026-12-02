package p167t2;

import kotlin.jvm.internal.AbstractC1547i;
import p133k2.InterfaceC1528l;

/* renamed from: t2.n */
/* loaded from: classes.dex */
public final class C2152n {

    /* renamed from: a */
    public final Object f7067a;

    /* renamed from: b */
    public final InterfaceC1528l f7068b;

    public C2152n(Object obj, InterfaceC1528l interfaceC1528l) {
        this.f7067a = obj;
        this.f7068b = interfaceC1528l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2152n)) {
            return false;
        }
        C2152n c2152n = (C2152n) obj;
        return AbstractC1547i.m3501a(this.f7067a, c2152n.f7067a) && AbstractC1547i.m3501a(this.f7068b, c2152n.f7068b);
    }

    public final int hashCode() {
        Object obj = this.f7067a;
        return this.f7068b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f7067a + ", onCancellation=" + this.f7068b + ')';
    }
}
