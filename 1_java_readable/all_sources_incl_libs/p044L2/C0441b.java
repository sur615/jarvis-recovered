package p044L2;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: L2.b */
/* loaded from: classes.dex */
public final class C0441b extends AbstractC0730a {

    /* renamed from: a */
    public final X509TrustManager f1683a;

    /* renamed from: b */
    public final X509TrustManagerExtensions f1684b;

    public C0441b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f1683a = x509TrustManager;
        this.f1684b = x509TrustManagerExtensions;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0441b) && ((C0441b) obj).f1683a == this.f1683a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f1683a);
    }

    @Override // p070S2.AbstractC0730a
    /* renamed from: k */
    public final List mo1035k(String str, List list) {
        AbstractC1547i.m3505e("chain", list);
        AbstractC1547i.m3505e("hostname", str);
        try {
            List<X509Certificate> checkServerTrusted = this.f1684b.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), "RSA", str);
            AbstractC1547i.m3504d("x509TrustManagerExtensio…ficates, \"RSA\", hostname)", checkServerTrusted);
            return checkServerTrusted;
        } catch (CertificateException e) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
            sSLPeerUnverifiedException.initCause(e);
            throw sSLPeerUnverifiedException;
        }
    }
}
