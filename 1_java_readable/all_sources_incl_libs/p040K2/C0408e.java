package p040K2;

import java.security.KeyStore;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC1547i;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;

/* renamed from: K2.e */
/* loaded from: classes.dex */
public final class C0408e extends C0417n {

    /* renamed from: d */
    public static final boolean f1469d;

    /* renamed from: c */
    public final Provider f1470c = new BouncyCastleJsseProvider();

    static {
        boolean z2 = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, AbstractC0407d.class.getClassLoader());
            z2 = true;
        } catch (ClassNotFoundException unused) {
        }
        f1469d = z2;
    }

    @Override // p040K2.C0417n
    /* renamed from: d */
    public final void mo850d(SSLSocket sSLSocket, String str, List list) {
        AbstractC1547i.m3505e("protocols", list);
        super.mo850d(sSLSocket, str, list);
    }

    @Override // p040K2.C0417n
    /* renamed from: f */
    public final String mo851f(SSLSocket sSLSocket) {
        return null;
    }

    @Override // p040K2.C0417n
    /* renamed from: k */
    public final SSLContext mo920k() {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f1470c);
        AbstractC1547i.m3504d("getInstance(\"TLS\", provider)", sSLContext);
        return sSLContext;
    }

    @Override // p040K2.C0417n
    /* renamed from: m */
    public final X509TrustManager mo921m() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        AbstractC1547i.m3502b(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                AbstractC1547i.m3503c("null cannot be cast to non-null type javax.net.ssl.X509TrustManager", trustManager);
                return (X509TrustManager) trustManager;
            }
        }
        String arrays = Arrays.toString(trustManagers);
        AbstractC1547i.m3504d("toString(this)", arrays);
        throw new IllegalStateException("Unexpected default trust managers: ".concat(arrays).toString());
    }
}
