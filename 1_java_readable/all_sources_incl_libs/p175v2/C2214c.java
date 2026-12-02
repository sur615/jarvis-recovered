package p175v2;

import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;

/* renamed from: v2.c */
/* loaded from: classes.dex */
public final class C2214c extends AbstractC1379c {

    /* renamed from: b */
    public /* synthetic */ Object f7278b;

    /* renamed from: c */
    public final /* synthetic */ C2216e f7279c;

    /* renamed from: d */
    public int f7280d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2214c(C2216e c2216e, AbstractC1379c abstractC1379c) {
        super(abstractC1379c);
        this.f7279c = c2216e;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f7278b = obj;
        this.f7280d |= Integer.MIN_VALUE;
        Object m4608y = C2216e.m4608y(this.f7279c, this);
        return m4608y == EnumC1187a.f4024b ? m4608y : new C2224m(m4608y);
    }
}
