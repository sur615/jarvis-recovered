package p143n1;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import p127j0.C1501d;

/* renamed from: n1.h */
/* loaded from: classes.dex */
public final class C1882h {

    /* renamed from: a */
    public final /* synthetic */ int f6509a;

    /* renamed from: b */
    public final C1501d f6510b;

    public /* synthetic */ C1882h(C1501d c1501d, int i) {
        this.f6509a = i;
        this.f6510b = c1501d;
    }

    /* renamed from: a */
    public final Object m4143a(String str) {
        switch (this.f6509a) {
            case 0:
                String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < 2; i++) {
                    Provider provider = Security.getProvider(strArr[i]);
                    if (provider != null) {
                        arrayList.add(provider);
                    }
                }
                Iterator it = arrayList.iterator();
                Exception exc = null;
                while (true) {
                    boolean hasNext = it.hasNext();
                    C1501d c1501d = this.f6510b;
                    if (!hasNext) {
                        return c1501d.m3469c(str, null);
                    }
                    try {
                        return c1501d.m3469c(str, (Provider) it.next());
                    } catch (Exception e) {
                        if (exc == null) {
                            exc = e;
                        }
                    }
                }
            case 1:
                return this.f6510b.m3469c(str, null);
            default:
                String[] strArr2 = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
                ArrayList arrayList2 = new ArrayList();
                for (int i3 = 0; i3 < 3; i3++) {
                    Provider provider2 = Security.getProvider(strArr2[i3]);
                    if (provider2 != null) {
                        arrayList2.add(provider2);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                Exception exc2 = null;
                while (it2.hasNext()) {
                    try {
                        return this.f6510b.m3469c(str, (Provider) it2.next());
                    } catch (Exception e3) {
                        if (exc2 == null) {
                            exc2 = e3;
                        }
                    }
                }
                throw new GeneralSecurityException("No good Provider found.", exc2);
        }
    }
}
