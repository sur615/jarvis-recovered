package p182x2;

import java.util.concurrent.atomic.AtomicInteger;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p175v2.C2216e;
import p178w2.InterfaceC2251d;

/* renamed from: x2.p */
/* loaded from: classes.dex */
public final class C2315p extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f7727b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC2251d[] f7728c;

    /* renamed from: d */
    public final /* synthetic */ int f7729d;

    /* renamed from: e */
    public final /* synthetic */ AtomicInteger f7730e;

    /* renamed from: f */
    public final /* synthetic */ C2216e f7731f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2315p(InterfaceC2251d[] interfaceC2251dArr, int i, AtomicInteger atomicInteger, C2216e c2216e, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f7728c = interfaceC2251dArr;
        this.f7729d = i;
        this.f7730e = atomicInteger;
        this.f7731f = c2216e;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C2315p(this.f7728c, this.f7729d, this.f7730e, this.f7731f, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C2315p) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f7727b;
        AtomicInteger atomicInteger = this.f7730e;
        C2216e c2216e = this.f7731f;
        try {
            if (i == 0) {
                AbstractC0730a.m1569P(obj);
                InterfaceC2251d[] interfaceC2251dArr = this.f7728c;
                int i3 = this.f7729d;
                InterfaceC2251d interfaceC2251d = interfaceC2251dArr[i3];
                C2314o c2314o = new C2314o(c2216e, i3);
                this.f7727b = 1;
                if (interfaceC2251d.mo1952h(c2314o, this) == enumC1187a) {
                    return enumC1187a;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0730a.m1569P(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                c2216e.m4620j(null, false);
            }
            return C0914j.f3069a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                c2216e.m4620j(null, false);
            }
        }
    }
}
