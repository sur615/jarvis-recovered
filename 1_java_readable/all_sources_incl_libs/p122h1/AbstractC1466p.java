package p122h1;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p026G1.C0247h;
import p075U0.C0752e;
import p094a1.C0987f;
import p094a1.C0992k;
import p132k1.C1515a;
import p132k1.C1516b;

/* renamed from: h1.p */
/* loaded from: classes.dex */
public abstract class AbstractC1466p {

    /* renamed from: a */
    public static final C0752e f5399a = new C0752e();

    /* renamed from: a */
    public static void m3447a(C0247h c0247h) {
        C0987f c0987f;
        ArrayList arrayList = new ArrayList();
        C1515a c1515a = C1515a.f5520b;
        Iterator it = ((ConcurrentHashMap) c0247h.f885b).values().iterator();
        while (it.hasNext()) {
            for (C0992k c0992k : (List) it.next()) {
                int ordinal = c0992k.f3247d.ordinal();
                if (ordinal == 1) {
                    c0987f = C0987f.f3236c;
                } else if (ordinal == 2) {
                    c0987f = C0987f.f3237d;
                } else {
                    if (ordinal != 3) {
                        throw new IllegalStateException("Unknown key status");
                    }
                    c0987f = C0987f.f3238e;
                }
                String str = c0992k.f3250g;
                if (str.startsWith("type.googleapis.com/google.crypto.")) {
                    str = str.substring(34);
                }
                arrayList.add(new C1516b(c0987f, c0992k.f3249f, str, c0992k.f3248e.name()));
            }
        }
        C0992k c0992k2 = (C0992k) c0247h.f886c;
        Integer valueOf = c0992k2 != null ? Integer.valueOf(c0992k2.f3249f) : null;
        if (valueOf != null) {
            try {
                int intValue = valueOf.intValue();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((C1516b) it2.next()).f5523b == intValue) {
                    }
                }
                throw new GeneralSecurityException("primary key ID is not present in entries");
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException(e);
            }
        }
        Collections.unmodifiableList(arrayList);
    }
}
