package p006B1;

import p108d2.AbstractC1379c;

/* renamed from: B1.i */
/* loaded from: classes.dex */
public final class C0052i extends AbstractC1379c {

    /* renamed from: b */
    public C0057n f204b;

    /* renamed from: c */
    public /* synthetic */ Object f205c;

    /* renamed from: d */
    public final /* synthetic */ C0057n f206d;

    /* renamed from: e */
    public int f207e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0052i(C0057n c0057n, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f206d = c0057n;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f205c = obj;
        this.f207e |= Integer.MIN_VALUE;
        return this.f206d.m178a(this);
    }
}
