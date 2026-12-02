package p178w2;

import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p167t2.InterfaceC2123X;

/* renamed from: w2.p */
/* loaded from: classes.dex */
public final class C2263p extends AbstractC1379c {

    /* renamed from: b */
    public C2264q f7558b;

    /* renamed from: c */
    public InterfaceC2252e f7559c;

    /* renamed from: d */
    public C2266s f7560d;

    /* renamed from: e */
    public InterfaceC2123X f7561e;

    /* renamed from: f */
    public /* synthetic */ Object f7562f;

    /* renamed from: g */
    public final /* synthetic */ C2264q f7563g;

    /* renamed from: h */
    public int f7564h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2263p(C2264q c2264q, InterfaceC1170d interfaceC1170d) {
        super(interfaceC1170d);
        this.f7563g = c2264q;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f7562f = obj;
        this.f7564h |= Integer.MIN_VALUE;
        C2264q.m4728i(this.f7563g, null, this);
        return EnumC1187a.f4024b;
    }
}
