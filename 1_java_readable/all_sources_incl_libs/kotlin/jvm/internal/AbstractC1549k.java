package kotlin.jvm.internal;

import p156q2.InterfaceC1957b;
import p156q2.InterfaceC1961f;
import p156q2.InterfaceC1962g;
import p156q2.InterfaceC1963h;
import p156q2.InterfaceC1964i;
import p156q2.InterfaceC1965j;

/* renamed from: kotlin.jvm.internal.k */
/* loaded from: classes.dex */
public abstract class AbstractC1549k extends AbstractC1554p implements InterfaceC1963h {
    @Override // kotlin.jvm.internal.AbstractC1540b
    public InterfaceC1957b computeReflected() {
        AbstractC1559u.f5537a.getClass();
        return this;
    }

    @Override // p156q2.InterfaceC1966k
    public Object getDelegate(Object obj) {
        return ((InterfaceC1963h) getReflected()).getDelegate(obj);
    }

    public /* bridge */ /* synthetic */ InterfaceC1964i getGetter() {
        mo4974getGetter();
        return null;
    }

    public /* bridge */ /* synthetic */ InterfaceC1961f getSetter() {
        mo4975getSetter();
        return null;
    }

    @Override // p133k2.InterfaceC1528l
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // p156q2.InterfaceC1966k
    /* renamed from: getGetter, reason: collision with other method in class */
    public InterfaceC1965j mo4974getGetter() {
        ((InterfaceC1963h) getReflected()).mo4974getGetter();
        return null;
    }

    @Override // p156q2.InterfaceC1963h
    /* renamed from: getSetter, reason: collision with other method in class */
    public InterfaceC1962g mo4975getSetter() {
        ((InterfaceC1963h) getReflected()).mo4975getSetter();
        return null;
    }
}
