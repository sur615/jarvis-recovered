package p061Q1;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: Q1.P */
/* loaded from: classes.dex */
public final class C0645P extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public SimpleDateFormat f2187b;

    /* renamed from: c */
    public int f2188c;

    /* renamed from: d */
    public /* synthetic */ Object f2189d;

    /* renamed from: e */
    public final /* synthetic */ C0650V f2190e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0645P(C0650V c0650v, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2190e = c0650v;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0645P c0645p = new C0645P(this.f2190e, interfaceC1170d);
        c0645p.f2189d = obj;
        return c0645p;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0645P) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        SimpleDateFormat simpleDateFormat;
        InterfaceC2164t interfaceC2164t;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2188c;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            InterfaceC2164t interfaceC2164t2 = (InterfaceC2164t) this.f2189d;
            simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
            interfaceC2164t = interfaceC2164t2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            simpleDateFormat = this.f2187b;
            interfaceC2164t = (InterfaceC2164t) this.f2189d;
            AbstractC0730a.m1569P(obj);
        }
        while (AbstractC2168v.m4512o(interfaceC2164t)) {
            this.f2190e.f2210m.m4751g(simpleDateFormat.format(new Date()));
            this.f2189d = interfaceC2164t;
            this.f2187b = simpleDateFormat;
            this.f2188c = 1;
            if (AbstractC2168v.m4504g(1000L, this) == enumC1187a) {
                return enumC1187a;
            }
        }
        return C0914j.f3069a;
    }
}
