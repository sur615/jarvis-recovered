package p182x2;

import p099b2.InterfaceC1170d;
import p108d2.AbstractC1379c;

/* renamed from: x2.n */
/* loaded from: classes.dex */
public final class C2313n extends AbstractC1379c {

    /* renamed from: b */
    public /* synthetic */ Object f7722b;

    /* renamed from: c */
    public final /* synthetic */ C2314o f7723c;

    /* renamed from: d */
    public int f7724d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2313n(C2314o c2314o, InterfaceC1170d interfaceC1170d) {
        super(interfaceC1170d);
        this.f7723c = c2314o;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f7722b = obj;
        this.f7724d |= Integer.MIN_VALUE;
        return this.f7723c.mo698a(null, this);
    }
}
