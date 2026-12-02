package p019E2;

import p011C2.C0135v;
import p011C2.C0136w;

/* renamed from: E2.a */
/* loaded from: classes.dex */
public final class C0195a {
    /* renamed from: a */
    public static final C0136w m452a(C0136w c0136w) {
        if ((c0136w != null ? c0136w.f577h : null) == null) {
            return c0136w;
        }
        C0135v m299f = c0136w.m299f();
        m299f.f564g = null;
        return m299f.m296a();
    }

    /* renamed from: b */
    public static boolean m453b(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }
}
