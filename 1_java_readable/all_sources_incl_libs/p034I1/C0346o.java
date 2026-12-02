package p034I1;

import p108d2.AbstractC1379c;
import p122h1.C1465o;

/* renamed from: I1.o */
/* loaded from: classes.dex */
public final class C0346o extends AbstractC1379c {

    /* renamed from: b */
    public C1465o f1198b;

    /* renamed from: c */
    public /* synthetic */ Object f1199c;

    /* renamed from: d */
    public final /* synthetic */ C1465o f1200d;

    /* renamed from: e */
    public int f1201e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0346o(C1465o c1465o, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f1200d = c1465o;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f1199c = obj;
        this.f1201e |= Integer.MIN_VALUE;
        return this.f1200d.m3440i(this);
    }
}
