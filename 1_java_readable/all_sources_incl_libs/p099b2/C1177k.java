package p099b2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p085X1.C0909e;
import p103c2.EnumC1187a;
import p108d2.InterfaceC1380d;

/* renamed from: b2.k */
/* loaded from: classes.dex */
public final class C1177k implements InterfaceC1170d, InterfaceC1380d {

    /* renamed from: c */
    public static final AtomicReferenceFieldUpdater f4008c = AtomicReferenceFieldUpdater.newUpdater(C1177k.class, Object.class, "result");

    /* renamed from: b */
    public final InterfaceC1170d f4009b;
    private volatile Object result;

    public C1177k(InterfaceC1170d interfaceC1170d) {
        EnumC1187a enumC1187a = EnumC1187a.f4025c;
        this.f4009b = interfaceC1170d;
        this.result = enumC1187a;
    }

    /* renamed from: a */
    public final Object m2507a() {
        Object obj = this.result;
        EnumC1187a enumC1187a = EnumC1187a.f4025c;
        if (obj == enumC1187a) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4008c;
            EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC1187a, enumC1187a2)) {
                if (atomicReferenceFieldUpdater.get(this) != enumC1187a) {
                    obj = this.result;
                }
            }
            return EnumC1187a.f4024b;
        }
        if (obj == EnumC1187a.f4026d) {
            return EnumC1187a.f4024b;
        }
        if (obj instanceof C0909e) {
            throw ((C0909e) obj).f3061b;
        }
        return obj;
    }

    @Override // p108d2.InterfaceC1380d
    public final InterfaceC1380d getCallerFrame() {
        InterfaceC1170d interfaceC1170d = this.f4009b;
        if (interfaceC1170d instanceof InterfaceC1380d) {
            return (InterfaceC1380d) interfaceC1170d;
        }
        return null;
    }

    @Override // p099b2.InterfaceC1170d
    public final InterfaceC1175i getContext() {
        return this.f4009b.getContext();
    }

    @Override // p099b2.InterfaceC1170d
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC1187a enumC1187a = EnumC1187a.f4025c;
            if (obj2 == enumC1187a) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4008c;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC1187a, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != enumC1187a) {
                        break;
                    }
                }
                return;
            }
            EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
            if (obj2 != enumC1187a2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4008c;
            EnumC1187a enumC1187a3 = EnumC1187a.f4026d;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, enumC1187a2, enumC1187a3)) {
                if (atomicReferenceFieldUpdater2.get(this) != enumC1187a2) {
                    break;
                }
            }
            this.f4009b.resumeWith(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f4009b;
    }
}
