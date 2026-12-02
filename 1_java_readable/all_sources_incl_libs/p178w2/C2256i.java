package p178w2;

import p099b2.InterfaceC1170d;
import p108d2.AbstractC1379c;

/* renamed from: w2.i */
/* loaded from: classes.dex */
public final class C2256i extends AbstractC1379c {

    /* renamed from: b */
    public C2257j f7537b;

    /* renamed from: c */
    public /* synthetic */ Object f7538c;

    /* renamed from: d */
    public int f7539d;

    /* renamed from: e */
    public final /* synthetic */ C2257j f7540e;

    /* renamed from: f */
    public Object f7541f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2256i(C2257j c2257j, InterfaceC1170d interfaceC1170d) {
        super(interfaceC1170d);
        this.f7540e = c2257j;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f7538c = obj;
        this.f7539d |= Integer.MIN_VALUE;
        return this.f7540e.mo698a(null, this);
    }
}
