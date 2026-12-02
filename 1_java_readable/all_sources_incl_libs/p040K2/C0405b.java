package p040K2;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC1547i;
import p054O2.InterfaceC0505d;

/* renamed from: K2.b */
/* loaded from: classes.dex */
public final class C0405b implements InterfaceC0505d {

    /* renamed from: a */
    public final X509TrustManager f1459a;

    /* renamed from: b */
    public final Method f1460b;

    public C0405b(X509TrustManager x509TrustManager, Method method) {
        this.f1459a = x509TrustManager;
        this.f1460b = method;
    }

    @Override // p054O2.InterfaceC0505d
    /* renamed from: a */
    public final X509Certificate mo853a(X509Certificate x509Certificate) {
        try {
            Object invoke = this.f1460b.invoke(this.f1459a, x509Certificate);
            AbstractC1547i.m3503c("null cannot be cast to non-null type java.security.cert.TrustAnchor", invoke);
            return ((TrustAnchor) invoke).getTrustedCert();
        } catch (IllegalAccessException e) {
            throw new AssertionError("unable to get issues and signature", e);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0405b)) {
            return false;
        }
        C0405b c0405b = (C0405b) obj;
        return AbstractC1547i.m3501a(this.f1459a, c0405b.f1459a) && AbstractC1547i.m3501a(this.f1460b, c0405b.f1460b);
    }

    public final int hashCode() {
        return this.f1460b.hashCode() + (this.f1459a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f1459a + ", findByIssuerAndSignatureMethod=" + this.f1460b + ')';
    }
}
