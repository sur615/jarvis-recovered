package p178w2;

import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p167t2.InterfaceC2123X;

/* renamed from: w2.u */
/* loaded from: classes.dex */
public final class C2268u extends AbstractC1379c {

    /* renamed from: b */
    public C2269v f7578b;

    /* renamed from: c */
    public InterfaceC2252e f7579c;

    /* renamed from: d */
    public C2270w f7580d;

    /* renamed from: e */
    public InterfaceC2123X f7581e;

    /* renamed from: f */
    public Object f7582f;

    /* renamed from: g */
    public /* synthetic */ Object f7583g;

    /* renamed from: h */
    public final /* synthetic */ C2269v f7584h;

    /* renamed from: i */
    public int f7585i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2268u(C2269v c2269v, InterfaceC1170d interfaceC1170d) {
        super(interfaceC1170d);
        this.f7584h = c2269v;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        this.f7583g = obj;
        this.f7585i |= Integer.MIN_VALUE;
        this.f7584h.mo1952h(null, this);
        return EnumC1187a.f4024b;
    }
}
