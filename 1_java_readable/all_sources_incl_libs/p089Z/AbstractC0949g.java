package p089Z;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import p085X1.C0914j;
import p088Y1.AbstractC0929i;
import p099b2.C1176j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p135l0.AbstractC1595V;
import p135l0.C1583I;
import p167t2.AbstractC2168v;
import p175v2.EnumC2212a;
import p175v2.InterfaceC2232u;
import p178w2.InterfaceC2251d;
import p178w2.InterfaceC2252e;
import p182x2.C2304e;

/* renamed from: Z.g */
/* loaded from: classes.dex */
public abstract class AbstractC0949g implements InterfaceC2251d {

    /* renamed from: b */
    public final /* synthetic */ int f3136b;

    /* renamed from: c */
    public int f3137c;

    /* renamed from: d */
    public final Object f3138d;

    /* renamed from: e */
    public final Object f3139e;

    public AbstractC0949g(InterfaceC1175i interfaceC1175i, int i, EnumC2212a enumC2212a) {
        this.f3136b = 2;
        this.f3138d = interfaceC1175i;
        this.f3137c = i;
        this.f3139e = enumC2212a;
    }

    /* renamed from: b */
    public static AbstractC0949g m1945b(AbstractC1595V abstractC1595V, int i) {
        if (i == 0) {
            return new C1583I(abstractC1595V, 0);
        }
        if (i == 1) {
            return new C1583I(abstractC1595V, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: a */
    public abstract Object mo1946a(InterfaceC2232u interfaceC2232u, InterfaceC1170d interfaceC1170d);

    /* renamed from: c */
    public abstract int mo1947c(View view);

    /* renamed from: d */
    public abstract int mo1948d(View view);

    /* renamed from: e */
    public abstract int mo1949e(View view);

    /* renamed from: f */
    public abstract int mo1950f(View view);

    /* renamed from: g */
    public abstract int mo1951g();

    @Override // p178w2.InterfaceC2251d
    /* renamed from: h */
    public Object mo1952h(InterfaceC2252e interfaceC2252e, InterfaceC1170d interfaceC1170d) {
        Object m4503f = AbstractC2168v.m4503f(new C2304e(interfaceC2252e, this, null), (AbstractC1379c) interfaceC1170d);
        return m4503f == EnumC1187a.f4024b ? m4503f : C0914j.f3069a;
    }

    /* renamed from: i */
    public abstract int mo1953i();

    /* renamed from: j */
    public abstract int mo1954j();

    /* renamed from: k */
    public abstract int mo1955k();

    /* renamed from: l */
    public abstract int mo1956l();

    /* renamed from: m */
    public abstract int mo1957m();

    /* renamed from: n */
    public abstract int mo1958n();

    /* renamed from: o */
    public int m1959o() {
        if (Integer.MIN_VALUE == this.f3137c) {
            return 0;
        }
        return mo1958n() - this.f3137c;
    }

    /* renamed from: p */
    public abstract int mo1960p(View view);

    /* renamed from: q */
    public abstract int mo1961q(View view);

    /* renamed from: r */
    public abstract void mo1962r(int i);

    public String toString() {
        switch (this.f3136b) {
            case 2:
                ArrayList arrayList = new ArrayList(4);
                C1176j c1176j = C1176j.f4007b;
                InterfaceC1175i interfaceC1175i = (InterfaceC1175i) this.f3138d;
                if (interfaceC1175i != c1176j) {
                    arrayList.add("context=" + interfaceC1175i);
                }
                int i = this.f3137c;
                if (i != -3) {
                    arrayList.add("capacity=" + i);
                }
                EnumC2212a enumC2212a = EnumC2212a.f7271b;
                EnumC2212a enumC2212a2 = (EnumC2212a) this.f3139e;
                if (enumC2212a2 != enumC2212a) {
                    arrayList.add("onBufferOverflow=" + enumC2212a2);
                }
                return getClass().getSimpleName() + '[' + AbstractC0929i.m1923u0(arrayList, ", ", null, null, null, 62) + ']';
            default:
                return super.toString();
        }
    }

    public AbstractC0949g(AbstractC1595V abstractC1595V) {
        this.f3136b = 1;
        this.f3137c = Integer.MIN_VALUE;
        this.f3139e = new Rect();
        this.f3138d = abstractC1595V;
    }

    public AbstractC0949g(InterfaceC0951i interfaceC0951i) {
        this.f3136b = 0;
        this.f3137c = 0;
        this.f3139e = new C0946d();
        this.f3138d = interfaceC0951i;
    }
}
