package p044L2;

import javax.net.ssl.SSLSocket;
import p163s2.AbstractC2057r;

/* renamed from: L2.e */
/* loaded from: classes.dex */
public final class C0444e implements InterfaceC0451l {
    @Override // p044L2.InterfaceC0451l
    /* renamed from: a */
    public final boolean mo1036a(SSLSocket sSLSocket) {
        return AbstractC2057r.m4312D0(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // p044L2.InterfaceC0451l
    /* renamed from: b */
    public final InterfaceC0453n mo1037b(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> cls2 = cls;
        while (!cls2.getSimpleName().equals("OpenSSLSocketImpl")) {
            cls2 = cls2.getSuperclass();
            if (cls2 == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new C0445f(cls2);
    }
}
