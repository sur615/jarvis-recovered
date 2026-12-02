package p034I1;

import p108d2.AbstractC1379c;
import p122h1.C1465o;

/* renamed from: I1.p */
/* loaded from: classes.dex */
public final class C0347p extends AbstractC1379c {

    /* renamed from: b */
    public C1465o f1202b;

    /* renamed from: c */
    public /* synthetic */ Object f1203c;

    /* renamed from: d */
    public final /* synthetic */ C1465o f1204d;

    /* renamed from: e */
    public int f1205e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0347p(C1465o c1465o, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f1204d = c1465o;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f1203c = obj;
        this.f1205e |= Integer.MIN_VALUE;
        return this.f1204d.m3442k(this);
    }
}
