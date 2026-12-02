package p094a1;

import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import p010C1.AbstractC0087a;
import p122h1.AbstractC1454d;

/* renamed from: a1.e */
/* loaded from: classes.dex */
public final class C0986e {

    /* renamed from: b */
    public static final Logger f3234b = Logger.getLogger(C0986e.class.getName());

    /* renamed from: a */
    public final ConcurrentHashMap f3235a;

    public C0986e(C0986e c0986e) {
        this.f3235a = new ConcurrentHashMap(c0986e.f3235a);
    }

    /* renamed from: a */
    public final synchronized C0985d m2070a(String str) {
        if (!this.f3235a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (C0985d) this.f3235a.get(str);
    }

    /* renamed from: b */
    public final synchronized void m2071b(AbstractC1454d abstractC1454d) {
        int mo2499k = abstractC1454d.mo2499k();
        if (!(mo2499k != 1 ? AbstractC0087a.m232e(mo2499k) : AbstractC0087a.m231d(mo2499k))) {
            throw new GeneralSecurityException("failed to register key manager " + abstractC1454d.getClass() + " as it is not FIPS compatible.");
        }
        m2072c(new C0985d(abstractC1454d));
    }

    /* renamed from: c */
    public final synchronized void m2072c(C0985d c0985d) {
        try {
            AbstractC1454d abstractC1454d = c0985d.f3233a;
            Class cls = (Class) abstractC1454d.f5376b;
            if (!((Map) abstractC1454d.f5377c).keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + abstractC1454d.toString() + " does not support primitive class " + cls.getName());
            }
            String mo2500l = abstractC1454d.mo2500l();
            C0985d c0985d2 = (C0985d) this.f3235a.get(mo2500l);
            if (c0985d2 != null && !c0985d2.f3233a.getClass().equals(c0985d.f3233a.getClass())) {
                f3234b.warning("Attempted overwrite of a registered key manager for key type ".concat(mo2500l));
                throw new GeneralSecurityException("typeUrl (" + mo2500l + ") is already registered with " + c0985d2.f3233a.getClass().getName() + ", cannot be re-registered with " + c0985d.f3233a.getClass().getName());
            }
            this.f3235a.putIfAbsent(mo2500l, c0985d);
        } catch (Throwable th) {
            throw th;
        }
    }

    public C0986e() {
        this.f3235a = new ConcurrentHashMap();
    }
}
