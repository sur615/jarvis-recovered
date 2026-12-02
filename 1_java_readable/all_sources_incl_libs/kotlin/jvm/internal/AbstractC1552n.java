package kotlin.jvm.internal;

import p156q2.InterfaceC1957b;
import p156q2.InterfaceC1964i;
import p156q2.InterfaceC1965j;
import p156q2.InterfaceC1966k;

/* renamed from: kotlin.jvm.internal.n */
/* loaded from: classes.dex */
public abstract class AbstractC1552n extends AbstractC1554p implements InterfaceC1966k {
    @Override // kotlin.jvm.internal.AbstractC1540b
    public InterfaceC1957b computeReflected() {
        AbstractC1559u.f5537a.getClass();
        return this;
    }

    @Override // p156q2.InterfaceC1966k
    public Object getDelegate(Object obj) {
        return ((InterfaceC1966k) getReflected()).getDelegate(obj);
    }

    public /* bridge */ /* synthetic */ InterfaceC1964i getGetter() {
        mo4974getGetter();
        return null;
    }

    @Override // p133k2.InterfaceC1528l
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // p156q2.InterfaceC1966k
    /* renamed from: getGetter */
    public InterfaceC1965j mo4974getGetter() {
        ((InterfaceC1966k) getReflected()).mo4974getGetter();
        return null;
    }
}
