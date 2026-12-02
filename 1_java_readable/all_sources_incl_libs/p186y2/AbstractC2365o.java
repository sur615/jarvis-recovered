package p186y2;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.C0936p;
import p160r2.AbstractC2005i;
import p160r2.C1997a;
import p171u2.AbstractC2205e;
import p171u2.C2201a;
import p171u2.C2204d;

/* renamed from: y2.o */
/* loaded from: classes.dex */
public abstract class AbstractC2365o {

    /* renamed from: a */
    public static final C2204d f7814a;

    static {
        String str;
        int i = AbstractC2373w.f7823a;
        Object obj = null;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        try {
            Iterator it = Arrays.asList(new C2201a()).iterator();
            AbstractC1547i.m3505e("<this>", it);
            Iterator it2 = AbstractC2005i.m4232v0(new C1997a(new C0936p(1, it))).iterator();
            if (it2.hasNext()) {
                obj = it2.next();
                if (it2.hasNext()) {
                    int m4588a = ((C2201a) obj).m4588a();
                    do {
                        Object next = it2.next();
                        int m4588a2 = ((C2201a) next).m4588a();
                        if (m4588a < m4588a2) {
                            obj = next;
                            m4588a = m4588a2;
                        }
                    } while (it2.hasNext());
                }
            }
            C2201a c2201a = (C2201a) obj;
            if (c2201a == null) {
                throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            }
            try {
                c2201a.getClass();
                Looper mainLooper = Looper.getMainLooper();
                if (mainLooper == null) {
                    throw new IllegalStateException("The main looper is not available");
                }
                f7814a = new C2204d(AbstractC2205e.m4591a(mainLooper));
            } catch (Throwable th) {
                c2201a.getClass();
                throw th;
            }
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
