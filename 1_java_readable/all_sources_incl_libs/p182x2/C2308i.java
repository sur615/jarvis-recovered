package p182x2;

import p099b2.InterfaceC1170d;
import p108d2.AbstractC1379c;

/* renamed from: x2.i */
/* loaded from: classes.dex */
public final class C2308i extends AbstractC1379c {

    /* renamed from: b */
    public C2309j f7707b;

    /* renamed from: c */
    public Object f7708c;

    /* renamed from: d */
    public /* synthetic */ Object f7709d;

    /* renamed from: e */
    public final /* synthetic */ C2309j f7710e;

    /* renamed from: f */
    public int f7711f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2308i(C2309j c2309j, InterfaceC1170d interfaceC1170d) {
        super(interfaceC1170d);
        this.f7710e = c2309j;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f7709d = obj;
        this.f7711f |= Integer.MIN_VALUE;
        return this.f7710e.mo698a(null, this);
    }
}
