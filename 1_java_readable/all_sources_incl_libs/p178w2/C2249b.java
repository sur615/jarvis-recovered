package p178w2;

import p108d2.AbstractC1379c;
import p175v2.InterfaceC2232u;

/* renamed from: w2.b */
/* loaded from: classes.dex */
public final class C2249b extends AbstractC1379c {

    /* renamed from: b */
    public InterfaceC2232u f7520b;

    /* renamed from: c */
    public /* synthetic */ Object f7521c;

    /* renamed from: d */
    public final /* synthetic */ C2250c f7522d;

    /* renamed from: e */
    public int f7523e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2249b(C2250c c2250c, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f7522d = c2250c;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f7521c = obj;
        this.f7523e |= Integer.MIN_VALUE;
        return this.f7522d.mo1946a(null, this);
    }
}
