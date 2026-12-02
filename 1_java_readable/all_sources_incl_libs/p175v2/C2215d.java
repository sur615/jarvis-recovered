package p175v2;

import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;

/* renamed from: v2.d */
/* loaded from: classes.dex */
public final class C2215d extends AbstractC1379c {

    /* renamed from: b */
    public /* synthetic */ Object f7281b;

    /* renamed from: c */
    public final /* synthetic */ C2216e f7282c;

    /* renamed from: d */
    public int f7283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2215d(C2216e c2216e, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f7282c = c2216e;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f7281b = obj;
        this.f7283d |= Integer.MIN_VALUE;
        Object m4634z = this.f7282c.m4634z(null, 0, 0L, this);
        return m4634z == EnumC1187a.f4024b ? m4634z : new C2224m(m4634z);
    }
}
