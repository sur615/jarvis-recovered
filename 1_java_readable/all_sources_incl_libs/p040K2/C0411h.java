package p040K2;

import java.security.KeyStore;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC1547i;
import org.conscrypt.Conscrypt;
import p075U0.C0752e;

/* renamed from: K2.h */
/* loaded from: classes.dex */
public final class C0411h extends C0417n {

    /* renamed from: d */
    public static final boolean f1472d;

    /* renamed from: c */
    public final Provider f1473c;

    static {
        boolean z2 = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, AbstractC0409f.class.getClassLoader());
            if (Conscrypt.isAvailable()) {
                if (AbstractC0409f.m922a()) {
                    z2 = true;
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f1472d = z2;
    }

    public C0411h() {
        Provider newProvider = Conscrypt.newProvider();
        AbstractC1547i.m3504d("newProvider()", newProvider);
        this.f1473c = newProvider;
    }

    @Override // p040K2.C0417n
    /* renamed from: d */
    public final void mo850d(SSLSocket sSLSocket, String str, List list) {
        AbstractC1547i.m3505e("protocols", list);
        if (!Conscrypt.isConscrypt(sSLSocket)) {
            super.mo850d(sSLSocket, str, list);
        } else {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) C0752e.m1611b(list).toArray(new String[0]));
        }
    }

    @Override // p040K2.C0417n
    /* renamed from: f */
    public final String mo851f(SSLSocket sSLSocket) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // p040K2.C0417n
    /* renamed from: k */
    public final SSLContext mo920k() {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f1473c);
        AbstractC1547i.m3504d("getInstance(\"TLS\", provider)", sSLContext);
        return sSLContext;
    }

    @Override // p040K2.C0417n
    /* renamed from: l */
    public final SSLSocketFactory mo924l(X509TrustManager x509TrustManager) {
        SSLContext mo920k = mo920k();
        mo920k.init(null, new TrustManager[]{x509TrustManager}, null);
        SSLSocketFactory socketFactory = mo920k.getSocketFactory();
        AbstractC1547i.m3504d("newSSLContext().apply {\n…null)\n    }.socketFactory", socketFactory);
        return socketFactory;
    }

    @Override // p040K2.C0417n
    /* renamed from: m */
    public final X509TrustManager mo921m() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        AbstractC1547i.m3502b(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                AbstractC1547i.m3503c("null cannot be cast to non-null type javax.net.ssl.X509TrustManager", trustManager);
                X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                Conscrypt.setHostnameVerifier(x509TrustManager, C0410g.f1471a);
                return x509TrustManager;
            }
        }
        String arrays = Arrays.toString(trustManagers);
        AbstractC1547i.m3504d("toString(this)", arrays);
        throw new IllegalStateException("Unexpected default trust managers: ".concat(arrays).toString());
    }
}
