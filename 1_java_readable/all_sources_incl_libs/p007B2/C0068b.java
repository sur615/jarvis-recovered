package p007B2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1548j;
import p012D.RunnableC0142c;
import p085X1.C0914j;
import p133k2.InterfaceC1528l;
import p171u2.C2204d;

/* renamed from: B2.b */
/* loaded from: classes.dex */
public final class C0068b extends AbstractC1548j implements InterfaceC1528l {

    /* renamed from: b */
    public final /* synthetic */ int f309b;

    /* renamed from: c */
    public final /* synthetic */ Object f310c;

    /* renamed from: d */
    public final /* synthetic */ Object f311d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0068b(Object obj, int i, Object obj2) {
        super(1);
        this.f309b = i;
        this.f310c = obj;
        this.f311d = obj2;
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        switch (this.f309b) {
            case 0:
                ((C0069c) this.f311d).getClass();
                ((C0070d) this.f310c).m209e(null);
                break;
            case 1:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0070d.f314g;
                ((C0069c) this.f311d).getClass();
                C0070d c0070d = (C0070d) this.f310c;
                atomicReferenceFieldUpdater.set(c0070d, null);
                c0070d.m209e(null);
                break;
            default:
                ((C2204d) this.f310c).f7246d.removeCallbacks((RunnableC0142c) this.f311d);
                break;
        }
        return C0914j.f3069a;
    }
}
