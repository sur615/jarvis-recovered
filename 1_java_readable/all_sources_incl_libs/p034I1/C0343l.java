package p034I1;

import p108d2.AbstractC1379c;
import p122h1.C1465o;

/* renamed from: I1.l */
/* loaded from: classes.dex */
public final class C0343l extends AbstractC1379c {

    /* renamed from: b */
    public C1465o f1185b;

    /* renamed from: c */
    public String f1186c;

    /* renamed from: d */
    public /* synthetic */ Object f1187d;

    /* renamed from: e */
    public final /* synthetic */ C1465o f1188e;

    /* renamed from: f */
    public int f1189f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0343l(C1465o c1465o, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f1188e = c1465o;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f1187d = obj;
        this.f1189f |= Integer.MIN_VALUE;
        return this.f1188e.m3437e(null, this);
    }
}
