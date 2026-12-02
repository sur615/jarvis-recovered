package p186y2;

import p070S2.AbstractC0730a;
import p099b2.C1176j;
import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1174h;
import p099b2.InterfaceC1175i;
import p133k2.InterfaceC1532p;

/* renamed from: y2.y */
/* loaded from: classes.dex */
public final class C2375y implements InterfaceC1173g {

    /* renamed from: b */
    public final Integer f7828b;

    /* renamed from: c */
    public final ThreadLocal f7829c;

    /* renamed from: d */
    public final C2376z f7830d;

    public C2375y(Integer num, ThreadLocal threadLocal) {
        this.f7828b = num;
        this.f7829c = threadLocal;
        this.f7830d = new C2376z(threadLocal);
    }

    /* renamed from: c */
    public final void m4933c(Object obj) {
        this.f7829c.set(obj);
    }

    /* renamed from: d */
    public final Object m4934d(InterfaceC1175i interfaceC1175i) {
        ThreadLocal threadLocal = this.f7829c;
        Object obj = threadLocal.get();
        threadLocal.set(this.f7828b);
        return obj;
    }

    @Override // p099b2.InterfaceC1175i
    public final Object fold(Object obj, InterfaceC1532p interfaceC1532p) {
        return interfaceC1532p.invoke(obj, this);
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1173g get(InterfaceC1174h interfaceC1174h) {
        if (this.f7830d.equals(interfaceC1174h)) {
            return this;
        }
        return null;
    }

    @Override // p099b2.InterfaceC1173g
    public final InterfaceC1174h getKey() {
        return this.f7830d;
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i minusKey(InterfaceC1174h interfaceC1174h) {
        return this.f7830d.equals(interfaceC1174h) ? C1176j.f4007b : this;
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i plus(InterfaceC1175i interfaceC1175i) {
        return AbstractC0730a.m1566M(this, interfaceC1175i);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f7828b + ", threadLocal = " + this.f7829c + ')';
    }
}
