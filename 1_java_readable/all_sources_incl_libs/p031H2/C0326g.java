package p031H2;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0129p;
import p011C2.C0136w;
import p011C2.InterfaceC0130q;
import p027G2.C0253e;
import p027G2.C0258j;
import p034I1.C0338g;

/* renamed from: H2.g */
/* loaded from: classes.dex */
public final class C0326g {

    /* renamed from: a */
    public final C0258j f1123a;

    /* renamed from: b */
    public final ArrayList f1124b;

    /* renamed from: c */
    public final int f1125c;

    /* renamed from: d */
    public final C0253e f1126d;

    /* renamed from: e */
    public final C0338g f1127e;

    /* renamed from: f */
    public final int f1128f;

    /* renamed from: g */
    public final int f1129g;

    /* renamed from: h */
    public final int f1130h;

    /* renamed from: i */
    public int f1131i;

    public C0326g(C0258j c0258j, ArrayList arrayList, int i, C0253e c0253e, C0338g c0338g, int i3, int i4, int i5) {
        AbstractC1547i.m3505e("call", c0258j);
        this.f1123a = c0258j;
        this.f1124b = arrayList;
        this.f1125c = i;
        this.f1126d = c0253e;
        this.f1127e = c0338g;
        this.f1128f = i3;
        this.f1129g = i4;
        this.f1130h = i5;
    }

    /* renamed from: a */
    public static C0326g m712a(C0326g c0326g, int i, C0253e c0253e, C0338g c0338g, int i3) {
        if ((i3 & 1) != 0) {
            i = c0326g.f1125c;
        }
        int i4 = i;
        if ((i3 & 2) != 0) {
            c0253e = c0326g.f1126d;
        }
        C0253e c0253e2 = c0253e;
        if ((i3 & 4) != 0) {
            c0338g = c0326g.f1127e;
        }
        C0338g c0338g2 = c0338g;
        int i5 = c0326g.f1128f;
        int i6 = c0326g.f1129g;
        int i7 = c0326g.f1130h;
        c0326g.getClass();
        AbstractC1547i.m3505e("request", c0338g2);
        return new C0326g(c0326g.f1123a, c0326g.f1124b, i4, c0253e2, c0338g2, i5, i6, i7);
    }

    /* renamed from: b */
    public final C0136w m713b(C0338g c0338g) {
        AbstractC1547i.m3505e("request", c0338g);
        ArrayList arrayList = this.f1124b;
        int size = arrayList.size();
        int i = this.f1125c;
        if (i >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.f1131i++;
        C0253e c0253e = this.f1126d;
        if (c0253e != null) {
            if (!c0253e.f910b.m630b((C0129p) c0338g.f1171c)) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i - 1) + " must retain the same host and port").toString());
            }
            if (this.f1131i != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i3 = i + 1;
        C0326g m712a = m712a(this, i3, null, c0338g, 58);
        InterfaceC0130q interfaceC0130q = (InterfaceC0130q) arrayList.get(i);
        C0136w mo291a = interfaceC0130q.mo291a(m712a);
        if (mo291a == null) {
            throw new NullPointerException("interceptor " + interfaceC0130q + " returned null");
        }
        if (c0253e != null && i3 < arrayList.size() && m712a.f1131i != 1) {
            throw new IllegalStateException(("network interceptor " + interfaceC0130q + " must call proceed() exactly once").toString());
        }
        if (mo291a.f577h != null) {
            return mo291a;
        }
        throw new IllegalStateException(("interceptor " + interfaceC0130q + " returned a response with no body").toString());
    }
}
