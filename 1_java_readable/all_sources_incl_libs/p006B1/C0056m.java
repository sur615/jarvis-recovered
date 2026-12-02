package p006B1;

import p108d2.AbstractC1379c;
import p133k2.InterfaceC1533q;

/* renamed from: B1.m */
/* loaded from: classes.dex */
public final class C0056m extends AbstractC1379c {

    /* renamed from: b */
    public C0057n f219b;

    /* renamed from: c */
    public InterfaceC1533q f220c;

    /* renamed from: d */
    public String f221d;

    /* renamed from: e */
    public int f222e;

    /* renamed from: f */
    public int f223f;

    /* renamed from: g */
    public /* synthetic */ Object f224g;

    /* renamed from: h */
    public final /* synthetic */ C0057n f225h;

    /* renamed from: i */
    public int f226i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0056m(C0057n c0057n, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f225h = c0057n;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f224g = obj;
        this.f226i |= Integer.MIN_VALUE;
        return this.f225h.m191w(0, null, this);
    }
}
