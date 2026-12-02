package p055P;

import android.os.Build;
import android.view.View;
import java.util.Objects;
import p024G.C0228c;

/* renamed from: P.t0 */
/* loaded from: classes.dex */
public class C0570t0 {

    /* renamed from: b */
    public static final C0574v0 f2012b;

    /* renamed from: a */
    public final C0574v0 f2013a;

    static {
        int i = Build.VERSION.SDK_INT;
        f2012b = (i >= 30 ? new C0556m0() : i >= 29 ? new C0554l0() : new C0552k0()).mo1285b().f2018a.mo1326a().f2018a.mo1321b().f2018a.mo1322c();
    }

    public C0570t0(C0574v0 c0574v0) {
        this.f2013a = c0574v0;
    }

    /* renamed from: a */
    public C0574v0 mo1326a() {
        return this.f2013a;
    }

    /* renamed from: b */
    public C0574v0 mo1321b() {
        return this.f2013a;
    }

    /* renamed from: c */
    public C0574v0 mo1322c() {
        return this.f2013a;
    }

    /* renamed from: d */
    public void mo1312d(View view) {
    }

    /* renamed from: e */
    public C0547i mo1327e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0570t0)) {
            return false;
        }
        C0570t0 c0570t0 = (C0570t0) obj;
        return mo1316n() == c0570t0.mo1316n() && mo1324m() == c0570t0.mo1324m() && Objects.equals(mo1314j(), c0570t0.mo1314j()) && Objects.equals(mo1323h(), c0570t0.mo1323h()) && Objects.equals(mo1327e(), c0570t0.mo1327e());
    }

    /* renamed from: f */
    public C0228c mo1313f(int i) {
        return C0228c.f820e;
    }

    /* renamed from: g */
    public C0228c mo1329g() {
        return mo1314j();
    }

    /* renamed from: h */
    public C0228c mo1323h() {
        return C0228c.f820e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(mo1316n()), Boolean.valueOf(mo1324m()), mo1314j(), mo1323h(), mo1327e());
    }

    /* renamed from: i */
    public C0228c mo1330i() {
        return mo1314j();
    }

    /* renamed from: j */
    public C0228c mo1314j() {
        return C0228c.f820e;
    }

    /* renamed from: k */
    public C0228c mo1331k() {
        return mo1314j();
    }

    /* renamed from: l */
    public C0574v0 mo1315l(int i, int i3, int i4, int i5) {
        return f2012b;
    }

    /* renamed from: m */
    public boolean mo1324m() {
        return false;
    }

    /* renamed from: n */
    public boolean mo1316n() {
        return false;
    }

    /* renamed from: o */
    public void mo1317o(C0228c[] c0228cArr) {
    }

    /* renamed from: p */
    public void mo1318p(C0574v0 c0574v0) {
    }

    /* renamed from: q */
    public void mo1325q(C0228c c0228c) {
    }
}
