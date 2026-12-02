package p094a1;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p118g1.C1406d;
import p164t.AbstractC2059a;

/* renamed from: a1.i */
/* loaded from: classes.dex */
public abstract class AbstractC0990i {

    /* renamed from: a */
    public static final CopyOnWriteArrayList f3243a = new CopyOnWriteArrayList();

    /* renamed from: a */
    public static C1406d m2078a(String str) {
        boolean startsWith;
        Iterator it = f3243a.iterator();
        while (it.hasNext()) {
            C1406d c1406d = (C1406d) it.next();
            synchronized (c1406d) {
                startsWith = str.toLowerCase(Locale.US).startsWith("android-keystore://");
            }
            if (startsWith) {
                return c1406d;
            }
        }
        throw new GeneralSecurityException(AbstractC2059a.m4321e("No KMS client does support: ", str));
    }
}
