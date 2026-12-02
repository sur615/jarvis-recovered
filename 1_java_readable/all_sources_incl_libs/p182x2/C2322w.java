package p182x2;

import kotlin.jvm.internal.AbstractC1547i;
import p085X1.AbstractC0910f;
import p085X1.C0914j;
import p099b2.C1176j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p108d2.InterfaceC1380d;
import p163s2.AbstractC2050k;
import p167t2.AbstractC2168v;
import p178w2.InterfaceC2252e;

/* renamed from: x2.w */
/* loaded from: classes.dex */
public final class C2322w extends AbstractC1379c implements InterfaceC2252e {

    /* renamed from: b */
    public final InterfaceC2252e f7746b;

    /* renamed from: c */
    public final InterfaceC1175i f7747c;

    /* renamed from: d */
    public final int f7748d;

    /* renamed from: e */
    public InterfaceC1175i f7749e;

    /* renamed from: f */
    public InterfaceC1170d f7750f;

    public C2322w(InterfaceC2252e interfaceC2252e, InterfaceC1175i interfaceC1175i) {
        super(C2319t.f7743b, C1176j.f4007b);
        this.f7746b = interfaceC2252e;
        this.f7747c = interfaceC1175i;
        this.f7748d = ((Number) interfaceC1175i.fold(0, C2321v.f7745b)).intValue();
    }

    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        try {
            Object m4846b = m4846b(interfaceC1170d, obj);
            return m4846b == EnumC1187a.f4024b ? m4846b : C0914j.f3069a;
        } catch (Throwable th) {
            this.f7749e = new C2317r(interfaceC1170d.getContext(), th);
            throw th;
        }
    }

    /* renamed from: b */
    public final Object m4846b(InterfaceC1170d interfaceC1170d, Object obj) {
        InterfaceC1175i context = interfaceC1170d.getContext();
        AbstractC2168v.m4505h(context);
        InterfaceC1175i interfaceC1175i = this.f7749e;
        if (interfaceC1175i != context) {
            if (interfaceC1175i instanceof C2317r) {
                throw new IllegalStateException(AbstractC2050k.m4305u0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((C2317r) interfaceC1175i).f7741b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new C2325z(this))).intValue() != this.f7748d) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f7747c + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f7749e = context;
        }
        this.f7750f = interfaceC1170d;
        C2323x c2323x = AbstractC2324y.f7752a;
        InterfaceC2252e interfaceC2252e = this.f7746b;
        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>", interfaceC2252e);
        c2323x.getClass();
        Object mo698a = interfaceC2252e.mo698a(obj, this);
        if (!AbstractC1547i.m3501a(mo698a, EnumC1187a.f4024b)) {
            this.f7750f = null;
        }
        return mo698a;
    }

    @Override // p108d2.AbstractC1377a, p108d2.InterfaceC1380d
    public final InterfaceC1380d getCallerFrame() {
        InterfaceC1170d interfaceC1170d = this.f7750f;
        if (interfaceC1170d instanceof InterfaceC1380d) {
            return (InterfaceC1380d) interfaceC1170d;
        }
        return null;
    }

    @Override // p108d2.AbstractC1379c, p099b2.InterfaceC1170d
    public final InterfaceC1175i getContext() {
        InterfaceC1175i interfaceC1175i = this.f7749e;
        return interfaceC1175i == null ? C1176j.f4007b : interfaceC1175i;
    }

    @Override // p108d2.AbstractC1377a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        Throwable m1862a = AbstractC0910f.m1862a(obj);
        if (m1862a != null) {
            this.f7749e = new C2317r(getContext(), m1862a);
        }
        InterfaceC1170d interfaceC1170d = this.f7750f;
        if (interfaceC1170d != null) {
            interfaceC1170d.resumeWith(obj);
        }
        return EnumC1187a.f4024b;
    }
}
