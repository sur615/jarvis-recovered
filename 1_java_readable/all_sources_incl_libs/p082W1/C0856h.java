package p082W1;

import p108d2.AbstractC1379c;

/* renamed from: W1.h */
/* loaded from: classes.dex */
public final class C0856h extends AbstractC1379c {

    /* renamed from: b */
    public C0848A f2792b;

    /* renamed from: c */
    public /* synthetic */ Object f2793c;

    /* renamed from: d */
    public final /* synthetic */ C0848A f2794d;

    /* renamed from: e */
    public int f2795e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0856h(C0848A c0848a, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f2794d = c0848a;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f2793c = obj;
        this.f2795e |= Integer.MIN_VALUE;
        return C0848A.m1739b(this.f2794d, this);
    }
}
