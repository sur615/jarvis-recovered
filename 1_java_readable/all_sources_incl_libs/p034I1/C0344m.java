package p034I1;

import p108d2.AbstractC1379c;
import p122h1.C1465o;

/* renamed from: I1.m */
/* loaded from: classes.dex */
public final class C0344m extends AbstractC1379c {

    /* renamed from: b */
    public C1465o f1190b;

    /* renamed from: c */
    public /* synthetic */ Object f1191c;

    /* renamed from: d */
    public final /* synthetic */ C1465o f1192d;

    /* renamed from: e */
    public int f1193e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0344m(C1465o c1465o, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f1192d = c1465o;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f1191c = obj;
        this.f1193e |= Integer.MIN_VALUE;
        return this.f1192d.m3438f(this);
    }
}
