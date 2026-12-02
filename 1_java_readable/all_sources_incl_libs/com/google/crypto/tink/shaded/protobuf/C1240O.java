package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;

/* renamed from: com.google.crypto.tink.shaded.protobuf.O */
/* loaded from: classes.dex */
public final class C1240O {

    /* renamed from: b */
    public static final C1294w f4463b = new C1294w(1);

    /* renamed from: a */
    public final Object f4464a;

    public C1240O(C1277n c1277n) {
        AbstractC1229D.m2674a("output", c1277n);
        this.f4464a = c1277n;
        c1277n.f4551a = this;
    }

    /* renamed from: a */
    public void m2695a(int i, boolean z2) {
        C1277n c1277n = (C1277n) this.f4464a;
        c1277n.m2930y0(i, 0);
        c1277n.m2923r0(z2 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: b */
    public void m2696b(int i, AbstractC1269j abstractC1269j) {
        C1277n c1277n = (C1277n) this.f4464a;
        c1277n.m2930y0(i, 2);
        c1277n.m2931z0(abstractC1269j.size());
        C1267i c1267i = (C1267i) abstractC1269j;
        c1277n.m2924s0(c1267i.mo2841k(), c1267i.size(), c1267i.f4517e);
    }

    /* renamed from: c */
    public void m2697c(int i, double d3) {
        C1277n c1277n = (C1277n) this.f4464a;
        c1277n.getClass();
        c1277n.m2927v0(i, Double.doubleToRawLongBits(d3));
    }

    /* renamed from: d */
    public void m2698d(int i, int i3) {
        C1277n c1277n = (C1277n) this.f4464a;
        c1277n.m2930y0(i, 0);
        c1277n.m2929x0(i3);
    }

    /* renamed from: e */
    public void m2699e(int i, int i3) {
        ((C1277n) this.f4464a).m2925t0(i, i3);
    }

    /* renamed from: f */
    public void m2700f(int i, long j) {
        ((C1277n) this.f4464a).m2927v0(i, j);
    }

    /* renamed from: g */
    public void m2701g(int i, float f3) {
        C1277n c1277n = (C1277n) this.f4464a;
        c1277n.getClass();
        c1277n.m2925t0(i, Float.floatToRawIntBits(f3));
    }

    /* renamed from: h */
    public void m2702h(int i, Object obj, InterfaceC1262f0 interfaceC1262f0) {
        C1277n c1277n = (C1277n) this.f4464a;
        c1277n.m2930y0(i, 3);
        interfaceC1262f0.mo2760g((AbstractC1251a) obj, c1277n.f4551a);
        c1277n.m2930y0(i, 4);
    }

    /* renamed from: i */
    public void m2703i(int i, int i3) {
        C1277n c1277n = (C1277n) this.f4464a;
        c1277n.m2930y0(i, 0);
        c1277n.m2929x0(i3);
    }

    /* renamed from: j */
    public void m2704j(int i, long j) {
        ((C1277n) this.f4464a).m2921A0(i, j);
    }

    /* renamed from: k */
    public void m2705k(int i, Object obj, InterfaceC1262f0 interfaceC1262f0) {
        AbstractC1251a abstractC1251a = (AbstractC1251a) obj;
        C1277n c1277n = (C1277n) this.f4464a;
        c1277n.m2930y0(i, 2);
        c1277n.m2931z0(abstractC1251a.mo2777b(interfaceC1262f0));
        interfaceC1262f0.mo2760g(abstractC1251a, c1277n.f4551a);
    }

    /* renamed from: l */
    public void m2706l(int i, int i3) {
        ((C1277n) this.f4464a).m2925t0(i, i3);
    }

    /* renamed from: m */
    public void m2707m(int i, long j) {
        ((C1277n) this.f4464a).m2927v0(i, j);
    }

    /* renamed from: n */
    public void m2708n(int i, int i3) {
        C1277n c1277n = (C1277n) this.f4464a;
        c1277n.m2930y0(i, 0);
        c1277n.m2931z0((i3 >> 31) ^ (i3 << 1));
    }

    /* renamed from: o */
    public void m2709o(int i, long j) {
        ((C1277n) this.f4464a).m2921A0(i, (j >> 63) ^ (j << 1));
    }

    /* renamed from: p */
    public void m2710p(int i, int i3) {
        C1277n c1277n = (C1277n) this.f4464a;
        c1277n.m2930y0(i, 0);
        c1277n.m2931z0(i3);
    }

    /* renamed from: q */
    public void m2711q(int i, long j) {
        ((C1277n) this.f4464a).m2921A0(i, j);
    }

    public C1240O() {
        InterfaceC1244T interfaceC1244T;
        try {
            interfaceC1244T = (InterfaceC1244T) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            interfaceC1244T = f4463b;
        }
        InterfaceC1244T[] interfaceC1244TArr = {C1294w.f4576b, interfaceC1244T};
        C1239N c1239n = new C1239N();
        c1239n.f4462a = interfaceC1244TArr;
        Charset charset = AbstractC1229D.f4444a;
        this.f4464a = c1239n;
    }
}
