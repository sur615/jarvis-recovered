package p178w2;

import p108d2.AbstractC1379c;
import p135l0.C1606d;
import p182x2.C2322w;

/* renamed from: w2.a */
/* loaded from: classes.dex */
public final class C2248a extends AbstractC1379c {

    /* renamed from: b */
    public C2322w f7516b;

    /* renamed from: c */
    public /* synthetic */ Object f7517c;

    /* renamed from: d */
    public final /* synthetic */ C1606d f7518d;

    /* renamed from: e */
    public int f7519e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2248a(C1606d c1606d, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f7518d = c1606d;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f7517c = obj;
        this.f7519e |= Integer.MIN_VALUE;
        return this.f7518d.mo1952h(null, this);
    }
}
