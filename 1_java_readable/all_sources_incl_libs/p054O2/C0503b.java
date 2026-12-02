package p054O2;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: O2.b */
/* loaded from: classes.dex */
public final class C0503b implements InterfaceC0505d {

    /* renamed from: a */
    public final LinkedHashMap f1901a;

    public C0503b(X509Certificate... x509CertificateArr) {
        AbstractC1547i.m3505e("caCerts", x509CertificateArr);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            AbstractC1547i.m3504d("caCert.subjectX500Principal", subjectX500Principal);
            Object obj = linkedHashMap.get(subjectX500Principal);
            if (obj == null) {
                obj = new LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, obj);
            }
            ((Set) obj).add(x509Certificate);
        }
        this.f1901a = linkedHashMap;
    }

    @Override // p054O2.InterfaceC0505d
    /* renamed from: a */
    public final X509Certificate mo853a(X509Certificate x509Certificate) {
        Set set = (Set) this.f1901a.get(x509Certificate.getIssuerX500Principal());
        Object obj = null;
        if (set == null) {
            return null;
        }
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            try {
                x509Certificate.verify(((X509Certificate) next).getPublicKey());
                obj = next;
                break;
            } catch (Exception unused) {
            }
        }
        return (X509Certificate) obj;
    }

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof C0503b) && AbstractC1547i.m3501a(((C0503b) obj).f1901a, this.f1901a));
    }

    public final int hashCode() {
        return this.f1901a.hashCode();
    }
}
