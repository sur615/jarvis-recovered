package com.google.crypto.tink.shaded.protobuf;

import p010C1.AbstractC0087a;

/* renamed from: com.google.crypto.tink.shaded.protobuf.X */
/* loaded from: classes.dex */
public final class C1248X implements InterfaceC1262f0 {

    /* renamed from: a */
    public final AbstractC1251a f4486a;

    /* renamed from: b */
    public final C1270j0 f4487b;

    /* renamed from: c */
    public final C1287s f4488c;

    public C1248X(C1270j0 c1270j0, C1287s c1287s, AbstractC1251a abstractC1251a) {
        this.f4487b = c1270j0;
        c1287s.getClass();
        this.f4488c = c1287s;
        this.f4486a = abstractC1251a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: a */
    public final int mo2754a(AbstractC1297z abstractC1297z) {
        this.f4487b.getClass();
        C1268i0 c1268i0 = abstractC1297z.unknownFields;
        int i = c1268i0.f4522d;
        if (i != -1) {
            return i;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < c1268i0.f4519a; i4++) {
            int i5 = c1268i0.f4520b[i4] >>> 3;
            i3 += C1277n.m2899V(3, (AbstractC1269j) c1268i0.f4521c[i4]) + C1277n.m2917n0(2, i5) + (C1277n.m2916m0(1) * 2);
        }
        c1268i0.f4522d = i3;
        return i3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: b */
    public final boolean mo2755b(Object obj) {
        this.f4488c.getClass();
        AbstractC0087a.m253z(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: c */
    public final void mo2756c(Object obj, C1275m c1275m, C1285r c1285r) {
        this.f4487b.getClass();
        C1270j0.m2851a(obj);
        this.f4488c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: d */
    public final void mo2757d(Object obj, Object obj2) {
        AbstractC1264g0.m2793B(this.f4487b, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: e */
    public final boolean mo2758e(AbstractC1297z abstractC1297z, Object obj) {
        this.f4487b.getClass();
        return abstractC1297z.unknownFields.equals(((AbstractC1297z) obj).unknownFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: f */
    public final void mo2759f(Object obj, byte[] bArr, int i, int i3, C1257d c1257d) {
        AbstractC1297z abstractC1297z = (AbstractC1297z) obj;
        if (abstractC1297z.unknownFields == C1268i0.f4518f) {
            abstractC1297z.unknownFields = C1268i0.m2843c();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: g */
    public final void mo2760g(Object obj, C1240O c1240o) {
        this.f4488c.getClass();
        AbstractC0087a.m253z(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: h */
    public final Object mo2761h() {
        AbstractC1251a abstractC1251a = this.f4486a;
        return abstractC1251a instanceof AbstractC1297z ? ((AbstractC1297z) abstractC1251a).m3004s() : abstractC1251a.mo2779d().m2986c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: i */
    public final int mo2762i(AbstractC1297z abstractC1297z) {
        this.f4487b.getClass();
        return abstractC1297z.unknownFields.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0
    /* renamed from: j */
    public final void mo2763j(Object obj) {
        this.f4487b.getClass();
        C1270j0.m2852b(obj);
        this.f4488c.getClass();
        AbstractC0087a.m253z(obj);
        throw null;
    }
}
