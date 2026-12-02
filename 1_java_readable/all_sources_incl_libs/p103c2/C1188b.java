package p103c2;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1561w;
import p070S2.AbstractC0730a;
import p099b2.InterfaceC1170d;
import p108d2.AbstractC1383g;
import p133k2.InterfaceC1532p;

/* renamed from: c2.b */
/* loaded from: classes.dex */
public final class C1188b extends AbstractC1383g {

    /* renamed from: b */
    public int f4028b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC1532p f4029c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC1170d f4030d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1188b(InterfaceC1170d interfaceC1170d, InterfaceC1170d interfaceC1170d2, InterfaceC1532p interfaceC1532p) {
        super(interfaceC1170d);
        this.f4029c = interfaceC1532p;
        this.f4030d = interfaceC1170d2;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        int i = this.f4028b;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f4028b = 2;
            AbstractC0730a.m1569P(obj);
            return obj;
        }
        this.f4028b = 1;
        AbstractC0730a.m1569P(obj);
        InterfaceC1532p interfaceC1532p = this.f4029c;
        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>", interfaceC1532p);
        AbstractC1561w.m3513a(2, interfaceC1532p);
        return interfaceC1532p.invoke(this.f4030d, this);
    }
}
