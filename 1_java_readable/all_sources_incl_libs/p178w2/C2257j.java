package p178w2;

import kotlin.jvm.internal.C1558t;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p182x2.C2300a;

/* renamed from: w2.j */
/* loaded from: classes.dex */
public final class C2257j implements InterfaceC2252e {

    /* renamed from: b */
    public final /* synthetic */ AbstractC1384h f7542b;

    /* renamed from: c */
    public final /* synthetic */ C1558t f7543c;

    /* JADX WARN: Multi-variable type inference failed */
    public C2257j(InterfaceC1532p interfaceC1532p, C1558t c1558t) {
        this.f7542b = (AbstractC1384h) interfaceC1532p;
        this.f7543c = c1558t;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r6v2, types: [d2.h, k2.p] */
    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        C2256i c2256i;
        Object obj2;
        int i;
        C2257j c2257j;
        if (interfaceC1170d instanceof C2256i) {
            c2256i = (C2256i) interfaceC1170d;
            int i3 = c2256i.f7539d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2256i.f7539d = i3 - Integer.MIN_VALUE;
                obj2 = c2256i.f7538c;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c2256i.f7539d;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj2);
                    c2256i.f7537b = this;
                    c2256i.f7541f = obj;
                    c2256i.f7539d = 1;
                    obj2 = this.f7542b.invoke(obj, c2256i);
                    if (obj2 == enumC1187a) {
                        return enumC1187a;
                    }
                    c2257j = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c2256i.f7541f;
                    c2257j = c2256i.f7537b;
                    AbstractC0730a.m1569P(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return C0914j.f3069a;
                }
                c2257j.f7543c.f5536b = obj;
                throw new C2300a(c2257j);
            }
        }
        c2256i = new C2256i(this, interfaceC1170d);
        obj2 = c2256i.f7538c;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c2256i.f7539d;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
