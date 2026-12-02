package p094a1;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: a1.b */
/* loaded from: classes.dex */
public abstract class AbstractC0983b {

    /* renamed from: a */
    public static final byte[] f3232a = new byte[0];

    /* renamed from: a */
    public static C0988g m2067a(String str) {
        Map unmodifiableMap;
        AtomicReference atomicReference = AbstractC0995n.f3253a;
        synchronized (AbstractC0995n.class) {
            unmodifiableMap = Collections.unmodifiableMap(AbstractC0995n.f3256d);
        }
        C0988g c0988g = (C0988g) unmodifiableMap.get(str);
        if (c0988g != null) {
            return c0988g;
        }
        throw new GeneralSecurityException("cannot find key template: ".concat(str));
    }
}
