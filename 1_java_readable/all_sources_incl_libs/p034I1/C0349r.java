package p034I1;

import p108d2.AbstractC1379c;
import p122h1.C1465o;

/* renamed from: I1.r */
/* loaded from: classes.dex */
public final class C0349r extends AbstractC1379c {

    /* renamed from: b */
    public C1465o f1211b;

    /* renamed from: c */
    public String f1212c;

    /* renamed from: d */
    public String f1213d;

    /* renamed from: e */
    public /* synthetic */ Object f1214e;

    /* renamed from: f */
    public final /* synthetic */ C1465o f1215f;

    /* renamed from: g */
    public int f1216g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0349r(C1465o c1465o, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f1215f = c1465o;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f1214e = obj;
        this.f1216g |= Integer.MIN_VALUE;
        return this.f1215f.m3444m(null, this);
    }
}
