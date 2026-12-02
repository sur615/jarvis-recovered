package p002A1;

import p075U0.C0752e;
import p108d2.AbstractC1379c;

/* renamed from: A1.h */
/* loaded from: classes.dex */
public final class C0011h extends AbstractC1379c {

    /* renamed from: b */
    public int f27b;

    /* renamed from: c */
    public /* synthetic */ Object f28c;

    /* renamed from: d */
    public final /* synthetic */ C0752e f29d;

    /* renamed from: e */
    public int f30e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0011h(C0752e c0752e, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f29d = c0752e;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f28c = obj;
        this.f30e |= Integer.MIN_VALUE;
        return this.f29d.m1630d(0, this);
    }
}
