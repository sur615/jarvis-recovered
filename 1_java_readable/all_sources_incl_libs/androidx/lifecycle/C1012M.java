package androidx.lifecycle;

import p007B2.C0070d;
import p007B2.InterfaceC0067a;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: androidx.lifecycle.M */
/* loaded from: classes.dex */
public final class C1012M extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public InterfaceC0067a f3586b;

    /* renamed from: c */
    public AbstractC1384h f3587c;

    /* renamed from: d */
    public int f3588d;

    /* renamed from: e */
    public final /* synthetic */ C0070d f3589e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC1384h f3590f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1012M(C0070d c0070d, InterfaceC1532p interfaceC1532p, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f3589e = c0070d;
        this.f3590f = (AbstractC1384h) interfaceC1532p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [d2.h, k2.p] */
    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C1012M(this.f3589e, this.f3590f, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1012M) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [k2.p] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [B2.a] */
    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        C0070d c0070d;
        ?? r12;
        InterfaceC0067a interfaceC0067a;
        Throwable th;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f3588d;
        try {
            if (i == 0) {
                AbstractC0730a.m1569P(obj);
                c0070d = this.f3589e;
                this.f3586b = c0070d;
                AbstractC1384h abstractC1384h = this.f3590f;
                this.f3587c = abstractC1384h;
                this.f3588d = 1;
                r12 = abstractC1384h;
                if (c0070d.m207c(this) == enumC1187a) {
                    return enumC1187a;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0067a = this.f3586b;
                    try {
                        AbstractC0730a.m1569P(obj);
                        ((C0070d) interfaceC0067a).m209e(null);
                        return C0914j.f3069a;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0070d) interfaceC0067a).m209e(null);
                        throw th;
                    }
                }
                InterfaceC1532p interfaceC1532p = (InterfaceC1532p) this.f3587c;
                ?? r3 = this.f3586b;
                AbstractC0730a.m1569P(obj);
                c0070d = r3;
                r12 = interfaceC1532p;
            }
            C1011L c1011l = new C1011L(r12, null);
            this.f3586b = c0070d;
            this.f3587c = null;
            this.f3588d = 2;
            if (AbstractC2168v.m4503f(c1011l, this) == enumC1187a) {
                return enumC1187a;
            }
            interfaceC0067a = c0070d;
            ((C0070d) interfaceC0067a).m209e(null);
            return C0914j.f3069a;
        } catch (Throwable th3) {
            interfaceC0067a = c0070d;
            th = th3;
            ((C0070d) interfaceC0067a).m209e(null);
            throw th;
        }
    }
}
