package p011C2;

import java.io.Closeable;
import kotlin.jvm.internal.AbstractC1547i;
import p027G2.C0253e;
import p034I1.C0338g;

/* renamed from: C2.w */
/* loaded from: classes.dex */
public final class C0136w implements Closeable {

    /* renamed from: b */
    public final C0338g f571b;

    /* renamed from: c */
    public final EnumC0134u f572c;

    /* renamed from: d */
    public final String f573d;

    /* renamed from: e */
    public final int f574e;

    /* renamed from: f */
    public final C0125l f575f;

    /* renamed from: g */
    public final C0127n f576g;

    /* renamed from: h */
    public final C0137x f577h;

    /* renamed from: i */
    public final C0136w f578i;

    /* renamed from: j */
    public final C0136w f579j;

    /* renamed from: k */
    public final C0136w f580k;

    /* renamed from: l */
    public final long f581l;

    /* renamed from: m */
    public final long f582m;

    /* renamed from: n */
    public final C0253e f583n;

    public C0136w(C0338g c0338g, EnumC0134u enumC0134u, String str, int i, C0125l c0125l, C0127n c0127n, C0137x c0137x, C0136w c0136w, C0136w c0136w2, C0136w c0136w3, long j, long j3, C0253e c0253e) {
        AbstractC1547i.m3505e("request", c0338g);
        AbstractC1547i.m3505e("protocol", enumC0134u);
        AbstractC1547i.m3505e("message", str);
        this.f571b = c0338g;
        this.f572c = enumC0134u;
        this.f573d = str;
        this.f574e = i;
        this.f575f = c0125l;
        this.f576g = c0127n;
        this.f577h = c0137x;
        this.f578i = c0136w;
        this.f579j = c0136w2;
        this.f580k = c0136w3;
        this.f581l = j;
        this.f582m = j3;
        this.f583n = c0253e;
    }

    /* renamed from: a */
    public static String m297a(C0136w c0136w, String str) {
        c0136w.getClass();
        String m277f = c0136w.f576g.m277f(str);
        if (m277f == null) {
            return null;
        }
        return m277f;
    }

    /* renamed from: b */
    public final boolean m298b() {
        int i = this.f574e;
        return 200 <= i && i < 300;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C0137x c0137x = this.f577h;
        if (c0137x == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        c0137x.close();
    }

    /* renamed from: f */
    public final C0135v m299f() {
        C0135v c0135v = new C0135v();
        c0135v.f558a = this.f571b;
        c0135v.f559b = this.f572c;
        c0135v.f560c = this.f574e;
        c0135v.f561d = this.f573d;
        c0135v.f562e = this.f575f;
        c0135v.f563f = this.f576g.m279h();
        c0135v.f564g = this.f577h;
        c0135v.f565h = this.f578i;
        c0135v.f566i = this.f579j;
        c0135v.f567j = this.f580k;
        c0135v.f568k = this.f581l;
        c0135v.f569l = this.f582m;
        c0135v.f570m = this.f583n;
        return c0135v;
    }

    public final String toString() {
        return "Response{protocol=" + this.f572c + ", code=" + this.f574e + ", message=" + this.f573d + ", url=" + ((C0129p) this.f571b.f1171c) + '}';
    }
}
