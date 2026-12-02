package p061Q1;

import android.content.Context;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0133t;
import p043L1.C0438i;
import p070S2.AbstractC0730a;
import p079V1.C0825q;
import p079V1.C0829u;
import p079V1.C0830v;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: Q1.g */
/* loaded from: classes.dex */
public final class C0659g extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2237b;

    /* renamed from: c */
    public final /* synthetic */ C0674v f2238c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0659g(C0674v c0674v, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2238c = c0674v;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0659g(this.f2238c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0659g) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2237b;
        C0674v c0674v = this.f2238c;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0133t c0133t = C0829u.f2665a;
            Context m3275K = c0674v.m3275K();
            this.f2237b = 1;
            obj = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0825q(m3275K, null), this);
            if (obj == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        C0830v c0830v = (C0830v) obj;
        C0438i c0438i = c0674v.f2263V;
        if (c0438i != null && c0830v != null) {
            c0438i.f1650v.setText(c0830v.f2666a);
            C0438i c0438i2 = c0674v.f2263V;
            AbstractC1547i.m3502b(c0438i2);
            c0438i2.f1651w.setText(c0830v.f2667b);
            C0438i c0438i3 = c0674v.f2263V;
            AbstractC1547i.m3502b(c0438i3);
            c0438i3.f1652x.setText(c0830v.f2668c);
            C0438i c0438i4 = c0674v.f2263V;
            AbstractC1547i.m3502b(c0438i4);
            c0438i4.f1641m.setImageResource(c0830v.f2669d);
            c0674v.m1440S().f1314a.edit().putString("key_user_location", AbstractC2049j.m4303h1(c0830v.f2670e).toString()).commit();
        } else if (c0438i != null) {
            c0438i.f1651w.setText("Live Weather • Tap to retry");
        }
        return C0914j.f3069a;
    }
}
