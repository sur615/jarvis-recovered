package p018E1;

import java.util.List;
import p108d2.AbstractC1379c;

/* renamed from: E1.c */
/* loaded from: classes.dex */
public final class C0192c extends AbstractC1379c {

    /* renamed from: b */
    public List f690b;

    /* renamed from: c */
    public /* synthetic */ Object f691c;

    /* renamed from: d */
    public final /* synthetic */ C0194e f692d;

    /* renamed from: e */
    public int f693e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0192c(C0194e c0194e, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f692d = c0194e;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f691c = obj;
        this.f693e |= Integer.MIN_VALUE;
        return this.f692d.m445e(null, this);
    }
}
