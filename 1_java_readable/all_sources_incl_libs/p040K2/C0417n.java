package p040K2;

import android.util.Log;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0133t;
import p044L2.AbstractC0442c;
import p044L2.C0443d;
import p054O2.C0502a;
import p054O2.C0503b;
import p054O2.InterfaceC0505d;
import p070S2.AbstractC0730a;
import p075U0.C0752e;

/* renamed from: K2.n */
/* loaded from: classes.dex */
public class C0417n {

    /* renamed from: a */
    public static volatile C0417n f1487a;

    /* renamed from: b */
    public static final Logger f1488b;

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        if (r0 != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b2, code lost:
    
        if (r0 != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d3, code lost:
    
        if (r0 != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00fb, code lost:
    
        if (java.lang.Integer.parseInt(r2) >= 9) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0159  */
    static {
        C0417n c0414k;
        if (C0752e.m1625w()) {
            for (Map.Entry entry : AbstractC0442c.f1686b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (AbstractC0442c.f1685a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(C0443d.f1687a);
                }
            }
            c0414k = C0404a.f1457d ? new C0404a() : null;
            if (c0414k == null) {
                r1 = C0406c.f1461e ? new C0406c() : null;
                AbstractC1547i.m3502b(r1);
                c0414k = r1;
            }
        } else {
            if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
                c0414k = C0411h.f1472d ? new C0411h() : null;
            }
            if ("BC".equals(Security.getProviders()[0].getName())) {
                c0414k = C0408e.f1469d ? new C0408e() : null;
            }
            if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                c0414k = C0416m.f1485d ? new C0416m() : null;
            }
            c0414k = C0414k.f1482c ? new C0414k() : null;
            if (c0414k == null) {
                String property = System.getProperty("java.specification.version", "unknown");
                try {
                    AbstractC1547i.m3504d("jvmVersion", property);
                } catch (NumberFormatException unused) {
                }
            }
        }
        f1487a = c0414k;
        f1488b = Logger.getLogger(C0133t.class.getName());
        if (r1 == null) {
            c0414k = new C0417n();
            f1487a = c0414k;
            f1488b = Logger.getLogger(C0133t.class.getName());
        }
        c0414k = r1;
        f1487a = c0414k;
        f1488b = Logger.getLogger(C0133t.class.getName());
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
            Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
            Method method = cls.getMethod("put", SSLSocket.class, cls2);
            Method method2 = cls.getMethod("get", SSLSocket.class);
            Method method3 = cls.getMethod("remove", SSLSocket.class);
            AbstractC1547i.m3504d("putMethod", method);
            AbstractC1547i.m3504d("getMethod", method2);
            AbstractC1547i.m3504d("removeMethod", method3);
            AbstractC1547i.m3504d("clientProviderClass", cls3);
            AbstractC1547i.m3504d("serverProviderClass", cls4);
            r1 = new C0413j(method, method2, method3, cls3, cls4);
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
        }
        if (r1 == null) {
        }
        c0414k = r1;
        f1487a = c0414k;
        f1488b = Logger.getLogger(C0133t.class.getName());
    }

    /* renamed from: i */
    public static void m1008i(String str, int i, Throwable th) {
        AbstractC1547i.m3505e("message", str);
        f1488b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* renamed from: a */
    public void mo925a(SSLSocket sSLSocket) {
    }

    /* renamed from: b */
    public AbstractC0730a mo849b(X509TrustManager x509TrustManager) {
        return new C0502a(mo854c(x509TrustManager));
    }

    /* renamed from: c */
    public InterfaceC0505d mo854c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        AbstractC1547i.m3504d("trustManager.acceptedIssuers", acceptedIssuers);
        return new C0503b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* renamed from: d */
    public void mo850d(SSLSocket sSLSocket, String str, List list) {
        AbstractC1547i.m3505e("protocols", list);
    }

    /* renamed from: e */
    public void mo855e(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        AbstractC1547i.m3505e("address", inetSocketAddress);
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: f */
    public String mo851f(SSLSocket sSLSocket) {
        return null;
    }

    /* renamed from: g */
    public Object mo856g() {
        if (f1488b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    /* renamed from: h */
    public boolean mo852h(String str) {
        AbstractC1547i.m3505e("hostname", str);
        return true;
    }

    /* renamed from: j */
    public void mo857j(String str, Object obj) {
        AbstractC1547i.m3505e("message", str);
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        m1008i(str, 5, (Throwable) obj);
    }

    /* renamed from: k */
    public SSLContext mo920k() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        AbstractC1547i.m3504d("getInstance(\"TLS\")", sSLContext);
        return sSLContext;
    }

    /* renamed from: l */
    public SSLSocketFactory mo924l(X509TrustManager x509TrustManager) {
        try {
            SSLContext mo920k = mo920k();
            mo920k.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = mo920k.getSocketFactory();
            AbstractC1547i.m3504d("newSSLContext().apply {\n…ll)\n      }.socketFactory", socketFactory);
            return socketFactory;
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS: " + e, e);
        }
    }

    /* renamed from: m */
    public X509TrustManager mo921m() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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

    public final String toString() {
        return getClass().getSimpleName();
    }
}
