package p055P;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1559u;
import kotlin.jvm.internal.C1560v;
import kotlin.jvm.internal.InterfaceC1544f;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1383g;
import p133k2.InterfaceC1532p;
import p160r2.C2004h;

/* renamed from: P.W */
/* loaded from: classes.dex */
public final class C0527W extends AbstractC1383g implements InterfaceC1532p, InterfaceC1544f {

    /* renamed from: b */
    public final int f1926b;

    /* renamed from: c */
    public int f1927c;

    /* renamed from: d */
    public /* synthetic */ Object f1928d;

    /* renamed from: e */
    public final /* synthetic */ View f1929e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0527W(View view, InterfaceC1170d interfaceC1170d) {
        super(interfaceC1170d);
        this.f1929e = view;
        this.f1926b = 2;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0527W c0527w = new C0527W(this.f1929e, interfaceC1170d);
        c0527w.f1928d = obj;
        return c0527w;
    }

    @Override // kotlin.jvm.internal.InterfaceC1544f
    public final int getArity() {
        return this.f1926b;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0527W) create((C2004h) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3 = EnumC1187a.f4024b;
        int i = this.f1927c;
        View view = this.f1929e;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C2004h c2004h = (C2004h) this.f1928d;
            this.f1928d = c2004h;
            this.f1927c = 1;
            c2004h.f6717c = view;
            c2004h.f6716b = 3;
            c2004h.f6719e = this;
            return obj3;
        }
        Object obj4 = C0914j.f3069a;
        if (i == 1) {
            C2004h c2004h2 = (C2004h) this.f1928d;
            AbstractC0730a.m1569P(obj);
            if (view instanceof ViewGroup) {
                this.f1928d = null;
                this.f1927c = 2;
                c2004h2.getClass();
                C0571u c0571u = new C0571u(new C0526V(0, (ViewGroup) view));
                if (c0571u.f2015c.hasNext()) {
                    c2004h2.f6718d = c0571u;
                    c2004h2.f6716b = 2;
                    c2004h2.f6719e = this;
                    obj2 = obj3;
                } else {
                    obj2 = obj4;
                }
                if (obj2 != obj3) {
                    obj2 = obj4;
                }
                if (obj2 == obj3) {
                    return obj3;
                }
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return obj4;
    }

    @Override // p108d2.AbstractC1377a
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        AbstractC1559u.f5537a.getClass();
        String m3512a = C1560v.m3512a(this);
        AbstractC1547i.m3504d("renderLambdaToString(...)", m3512a);
        return m3512a;
    }
}
