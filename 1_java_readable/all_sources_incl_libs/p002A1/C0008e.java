package p002A1;

import p075U0.C0752e;
import p108d2.AbstractC1379c;

/* renamed from: A1.e */
/* loaded from: classes.dex */
public final class C0008e extends AbstractC1379c {

    /* renamed from: b */
    public /* synthetic */ Object f21b;

    /* renamed from: c */
    public final /* synthetic */ C0752e f22c;

    /* renamed from: d */
    public int f23d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0008e(C0752e c0752e, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f22c = c0752e;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f21b = obj;
        this.f23d |= Integer.MIN_VALUE;
        return this.f22c.m1629c(this);
    }
}
