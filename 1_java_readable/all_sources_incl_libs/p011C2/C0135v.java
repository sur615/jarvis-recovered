package p011C2;

import p027G2.C0253e;
import p034I1.C0338g;

/* renamed from: C2.v */
/* loaded from: classes.dex */
public final class C0135v {

    /* renamed from: a */
    public C0338g f558a;

    /* renamed from: b */
    public EnumC0134u f559b;

    /* renamed from: d */
    public String f561d;

    /* renamed from: e */
    public C0125l f562e;

    /* renamed from: g */
    public C0137x f564g;

    /* renamed from: h */
    public C0136w f565h;

    /* renamed from: i */
    public C0136w f566i;

    /* renamed from: j */
    public C0136w f567j;

    /* renamed from: k */
    public long f568k;

    /* renamed from: l */
    public long f569l;

    /* renamed from: m */
    public C0253e f570m;

    /* renamed from: c */
    public int f560c = -1;

    /* renamed from: f */
    public C0126m f563f = new C0126m();

    /* renamed from: b */
    public static void m295b(C0136w c0136w, String str) {
        if (c0136w != null) {
            if (c0136w.f577h != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (c0136w.f578i != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (c0136w.f579j != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (c0136w.f580k != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    /* renamed from: a */
    public final C0136w m296a() {
        int i = this.f560c;
        if (i < 0) {
            throw new IllegalStateException(("code < 0: " + this.f560c).toString());
        }
        C0338g c0338g = this.f558a;
        if (c0338g == null) {
            throw new IllegalStateException("request == null");
        }
        EnumC0134u enumC0134u = this.f559b;
        if (enumC0134u == null) {
            throw new IllegalStateException("protocol == null");
        }
        String str = this.f561d;
        if (str != null) {
            return new C0136w(c0338g, enumC0134u, str, i, this.f562e, this.f563f.m274b(), this.f564g, this.f565h, this.f566i, this.f567j, this.f568k, this.f569l, this.f570m);
        }
        throw new IllegalStateException("message == null");
    }
}
