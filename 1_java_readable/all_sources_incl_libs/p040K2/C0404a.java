package p040K2;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC1547i;
import p044L2.C0440a;
import p044L2.C0441b;
import p044L2.C0445f;
import p044L2.C0447h;
import p044L2.C0450k;
import p044L2.C0452m;
import p044L2.InterfaceC0453n;
import p054O2.C0502a;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p088Y1.AbstractC0928h;

/* renamed from: K2.a */
/* loaded from: classes.dex */
public final class C0404a extends C0417n {

    /* renamed from: d */
    public static final boolean f1457d;

    /* renamed from: c */
    public final ArrayList f1458c;

    static {
        f1457d = C0752e.m1625w() && Build.VERSION.SDK_INT >= 29;
    }

    public C0404a() {
        ArrayList m1905a0 = AbstractC0928h.m1905a0(new InterfaceC0453n[]{(!C0752e.m1625w() || Build.VERSION.SDK_INT < 29) ? null : new C0440a(), new C0452m(C0445f.f1688f), new C0452m(C0450k.f1698a), new C0452m(C0447h.f1694a)});
        ArrayList arrayList = new ArrayList();
        Iterator it = m1905a0.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((InterfaceC0453n) next).mo1033c()) {
                arrayList.add(next);
            }
        }
        this.f1458c = arrayList;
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
    /* renamed from: d */
    public final void mo850d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        AbstractC1547i.m3505e("protocols", list);
        Iterator it = this.f1458c.iterator();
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
    /* renamed from: f */
    public final String mo851f(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.f1458c.iterator();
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
    /* renamed from: h */
    public final boolean mo852h(String str) {
        AbstractC1547i.m3505e("hostname", str);
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
