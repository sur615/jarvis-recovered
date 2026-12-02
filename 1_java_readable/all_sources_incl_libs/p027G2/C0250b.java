package p027G2;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0119f;
import p011C2.C0120g;
import p011C2.C0121h;
import p011C2.C0122i;
import p015D2.AbstractC0170c;
import p095a2.C0999b;

/* renamed from: G2.b */
/* loaded from: classes.dex */
public final class C0250b {

    /* renamed from: a */
    public final List f892a;

    /* renamed from: b */
    public int f893b;

    /* renamed from: c */
    public boolean f894c;

    /* renamed from: d */
    public boolean f895d;

    public C0250b(List list) {
        AbstractC1547i.m3505e("connectionSpecs", list);
        this.f892a = list;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.Serializable, java.lang.String[]] */
    /* renamed from: a */
    public final C0122i m614a(SSLSocket sSLSocket) {
        C0122i c0122i;
        int i;
        boolean z2;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i3 = this.f893b;
        List list = this.f892a;
        int size = list.size();
        while (true) {
            if (i3 >= size) {
                c0122i = null;
                break;
            }
            c0122i = (C0122i) list.get(i3);
            if (c0122i.m270b(sSLSocket)) {
                this.f893b = i3 + 1;
                break;
            }
            i3++;
        }
        if (c0122i == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.f895d);
            sb.append(", modes=");
            sb.append(list);
            sb.append(", supported protocols=");
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            AbstractC1547i.m3502b(enabledProtocols2);
            String arrays = Arrays.toString(enabledProtocols2);
            AbstractC1547i.m3504d("toString(this)", arrays);
            sb.append(arrays);
            throw new UnknownServiceException(sb.toString());
        }
        int i4 = this.f893b;
        int size2 = list.size();
        while (true) {
            i = 0;
            if (i4 >= size2) {
                z2 = false;
                break;
            }
            if (((C0122i) list.get(i4)).m270b(sSLSocket)) {
                z2 = true;
                break;
            }
            i4++;
        }
        this.f894c = z2;
        boolean z3 = this.f895d;
        String[] strArr = c0122i.f449c;
        if (strArr != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            AbstractC1547i.m3504d("sslSocket.enabledCipherSuites", enabledCipherSuites2);
            enabledCipherSuites = AbstractC0170c.m379p(enabledCipherSuites2, strArr, C0120g.f422c);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        ?? r6 = c0122i.f450d;
        if (r6 != 0) {
            String[] enabledProtocols3 = sSLSocket.getEnabledProtocols();
            AbstractC1547i.m3504d("sslSocket.enabledProtocols", enabledProtocols3);
            enabledProtocols = AbstractC0170c.m379p(enabledProtocols3, r6, C0999b.f3260b);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        AbstractC1547i.m3504d("supportedCipherSuites", supportedCipherSuites);
        C0119f c0119f = C0120g.f422c;
        byte[] bArr = AbstractC0170c.f640a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (c0119f.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i++;
        }
        if (z3 && i != -1) {
            AbstractC1547i.m3504d("cipherSuitesIntersection", enabledCipherSuites);
            String str = supportedCipherSuites[i];
            AbstractC1547i.m3504d("supportedCipherSuites[indexOfFallbackScsv]", str);
            Object[] copyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            AbstractC1547i.m3504d("copyOf(this, newSize)", copyOf);
            enabledCipherSuites = (String[]) copyOf;
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        C0121h c0121h = new C0121h();
        c0121h.f441a = c0122i.f447a;
        c0121h.f443c = strArr;
        c0121h.f444d = r6;
        c0121h.f442b = c0122i.f448b;
        AbstractC1547i.m3504d("cipherSuitesIntersection", enabledCipherSuites);
        c0121h.m266c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        AbstractC1547i.m3504d("tlsVersionsIntersection", enabledProtocols);
        c0121h.m268e((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        C0122i m264a = c0121h.m264a();
        if (m264a.m271c() != null) {
            sSLSocket.setEnabledProtocols(m264a.f450d);
        }
        if (m264a.m269a() != null) {
            sSLSocket.setEnabledCipherSuites(m264a.f449c);
        }
        return c0122i;
    }
}
