package p040K2;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC1547i;
import p044L2.C0441b;
import p044L2.C0445f;
import p044L2.C0447h;
import p044L2.C0448i;
import p044L2.C0450k;
import p044L2.C0452m;
import p044L2.C0454o;
import p044L2.InterfaceC0453n;
import p054O2.C0502a;
import p054O2.InterfaceC0505d;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p088Y1.AbstractC0928h;

/* renamed from: K2.c */
/* loaded from: classes.dex */
public final class C0406c extends C0417n {

    /* renamed from: e */
    public static final boolean f1461e;

    /* renamed from: c */
    public final ArrayList f1462c;

    /* renamed from: d */
    public final C0448i f1463d;

    static {
        boolean z2 = false;
        if (C0752e.m1625w() && Build.VERSION.SDK_INT < 30) {
            z2 = true;
        }
        f1461e = z2;
    }

    public C0406c() {
        C0454o c0454o;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            c0454o = new C0454o(cls);
        } catch (Exception e) {
            C0417n.f1487a.getClass();
            C0417n.m1008i("unable to load android socket classes", 5, e);
            c0454o = null;
        }
        ArrayList m1905a0 = AbstractC0928h.m1905a0(new InterfaceC0453n[]{c0454o, new C0452m(C0445f.f1688f), new C0452m(C0450k.f1698a), new C0452m(C0447h.f1694a)});
        ArrayList arrayList = new ArrayList();
        Iterator it = m1905a0.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((InterfaceC0453n) next).mo1033c()) {
                arrayList.add(next);
            }
        }
        this.f1462c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.f1463d = new C0448i(method3, method2, method);
    }

    @Override // p040K2.C0417n
    /* renamed from: b */
    public final AbstractC0730a mo849b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        C0441b c0441b = x509TrustManagerExtensions != null ? new C0441b(x509TrustManager, x509TrustManagerExtensions) : null;
        return c0441b != null ? c0441b : new C0502a(mo854c(x509TrustManager));
    }

    @Override // p040K2.C0417n
    /* renamed from: c */
    public final InterfaceC0505d mo854c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new C0405b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo854c(x509TrustManager);
        }
    }

    @Override // p040K2.C0417n
    /* renamed from: d */
    public final void mo850d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        AbstractC1547i.m3505e("protocols", list);
        Iterator it = this.f1462c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((InterfaceC0453n) obj).mo1031a(sSLSocket)) {
                    break;
                }
            }
        }
        InterfaceC0453n interfaceC0453n = (InterfaceC0453n) obj;
        if (interfaceC0453n != null) {
            interfaceC0453n.mo1034d(sSLSocket, str, list);
        }
    }

    @Override // p040K2.C0417n
    /* renamed from: e */
    public final void mo855e(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        AbstractC1547i.m3505e("address", inetSocketAddress);
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e;
            }
            throw new IOException("Exception in connect", e);
        }
    }

    @Override // p040K2.C0417n
    /* renamed from: f */
    public final String mo851f(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.f1462c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((InterfaceC0453n) obj).mo1031a(sSLSocket)) {
                break;
            }
        }
        InterfaceC0453n interfaceC0453n = (InterfaceC0453n) obj;
        if (interfaceC0453n != null) {
            return interfaceC0453n.mo1032b(sSLSocket);
        }
        return null;
    }

    @Override // p040K2.C0417n
    /* renamed from: g */
    public final Object mo856g() {
        C0448i c0448i = this.f1463d;
        c0448i.getClass();
        Method method = c0448i.f1695a;
        if (method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(null, null);
            Method method2 = c0448i.f1696b;
            AbstractC1547i.m3502b(method2);
            method2.invoke(invoke, "response.body().close()");
            return invoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p040K2.C0417n
    /* renamed from: h */
    public final boolean mo852h(String str) {
        AbstractC1547i.m3505e("hostname", str);
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // p040K2.C0417n
    /* renamed from: j */
    public final void mo857j(String str, Object obj) {
        AbstractC1547i.m3505e("message", str);
        C0448i c0448i = this.f1463d;
        c0448i.getClass();
        if (obj != null) {
            try {
                Method method = c0448i.f1697c;
                AbstractC1547i.m3502b(method);
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        C0417n.m1008i(str, 5, null);
    }
}
