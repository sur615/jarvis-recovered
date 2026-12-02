package p011C2;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p085X1.C0911g;
import p088Y1.AbstractC0931k;
import p133k2.InterfaceC1517a;

/* renamed from: C2.l */
/* loaded from: classes.dex */
public final class C0125l {

    /* renamed from: a */
    public final EnumC0139z f466a;

    /* renamed from: b */
    public final C0120g f467b;

    /* renamed from: c */
    public final List f468c;

    /* renamed from: d */
    public final C0911g f469d;

    public C0125l(EnumC0139z enumC0139z, C0120g c0120g, List list, InterfaceC1517a interfaceC1517a) {
        this.f466a = enumC0139z;
        this.f467b = c0120g;
        this.f468c = list;
        this.f469d = new C0911g(new C0124k(interfaceC1517a));
    }

    /* renamed from: a */
    public final List m272a() {
        return (List) this.f469d.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0125l) {
            C0125l c0125l = (C0125l) obj;
            if (c0125l.f466a == this.f466a && AbstractC1547i.m3501a(c0125l.f467b, this.f467b) && AbstractC1547i.m3501a(c0125l.m272a(), m272a()) && AbstractC1547i.m3501a(c0125l.f468c, this.f468c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f468c.hashCode() + ((m272a().hashCode() + ((this.f467b.hashCode() + ((this.f466a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> m272a = m272a();
        ArrayList arrayList = new ArrayList(AbstractC0931k.m1935k0(m272a));
        for (Certificate certificate : m272a) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                AbstractC1547i.m3504d("type", type2);
            }
            arrayList.add(type2);
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.f466a);
        sb.append(" cipherSuite=");
        sb.append(this.f467b);
        sb.append(" peerCertificates=");
        sb.append(obj);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f468c;
        ArrayList arrayList2 = new ArrayList(AbstractC0931k.m1935k0(list));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                AbstractC1547i.m3504d("type", type);
            }
            arrayList2.add(type);
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
