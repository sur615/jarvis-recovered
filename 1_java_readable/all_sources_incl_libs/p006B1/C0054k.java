package p006B1;

import p108d2.AbstractC1379c;

/* renamed from: B1.k */
/* loaded from: classes.dex */
public final class C0054k extends AbstractC1379c {

    /* renamed from: b */
    public C0057n f210b;

    /* renamed from: c */
    public String f211c;

    /* renamed from: d */
    public Object f212d;

    /* renamed from: e */
    public C0048e f213e;

    /* renamed from: f */
    public /* synthetic */ Object f214f;

    /* renamed from: g */
    public final /* synthetic */ C0057n f215g;

    /* renamed from: h */
    public int f216h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0054k(C0057n c0057n, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f215g = c0057n;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f214f = obj;
        this.f216h |= Integer.MIN_VALUE;
        return this.f215g.m181e(null, null, this);
    }
}
