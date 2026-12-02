package p054O2;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: O2.a */
/* loaded from: classes.dex */
public final class C0502a extends AbstractC0730a {

    /* renamed from: a */
    public final InterfaceC0505d f1900a;

    public C0502a(InterfaceC0505d interfaceC0505d) {
        AbstractC1547i.m3505e("trustRootIndex", interfaceC0505d);
        this.f1900a = interfaceC0505d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C0502a) && AbstractC1547i.m3501a(((C0502a) obj).f1900a, this.f1900a);
    }

    public final int hashCode() {
        return this.f1900a.hashCode();
    }

    @Override // p070S2.AbstractC0730a
    /* renamed from: k */
    public final List mo1035k(String str, List list) {
        AbstractC1547i.m3505e("chain", list);
        AbstractC1547i.m3505e("hostname", str);
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object removeFirst = arrayDeque.removeFirst();
        AbstractC1547i.m3504d("queue.removeFirst()", removeFirst);
        arrayList.add(removeFirst);
        boolean z2 = false;
        for (int i = 0; i < 9; i++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            AbstractC1547i.m3503c("null cannot be cast to non-null type java.security.cert.X509Certificate", obj);
            X509Certificate x509Certificate = (X509Certificate) obj;
            X509Certificate mo853a = this.f1900a.mo853a(x509Certificate);
            if (mo853a == null) {
                Iterator it = arrayDeque.iterator();
                AbstractC1547i.m3504d("queue.iterator()", it);
                while (it.hasNext()) {
                    Object next = it.next();
                    AbstractC1547i.m3503c("null cannot be cast to non-null type java.security.cert.X509Certificate", next);
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (AbstractC1547i.m3501a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
                        try {
                            x509Certificate.verify(x509Certificate2.getPublicKey());
                            it.remove();
                            arrayList.add(x509Certificate2);
                        } catch (GeneralSecurityException unused) {
                            continue;
                        }
                    }
                }
                if (z2) {
                    return arrayList;
                }
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
            }
            if (arrayList.size() > 1 || !x509Certificate.equals(mo853a)) {
                arrayList.add(mo853a);
            }
            if (AbstractC1547i.m3501a(mo853a.getIssuerDN(), mo853a.getSubjectDN())) {
                try {
                    mo853a.verify(mo853a.getPublicKey());
                    return arrayList;
                } catch (GeneralSecurityException unused2) {
                }
            }
            z2 = true;
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }
}
