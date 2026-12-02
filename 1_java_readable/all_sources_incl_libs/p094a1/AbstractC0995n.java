package p094a1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1251a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.C1231F;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.sun.jna.Platform;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import p010C1.AbstractC0087a;
import p019E2.C0197c;
import p122h1.AbstractC1454d;
import p122h1.C1453c;
import p122h1.C1458h;
import p122h1.C1462l;
import p122h1.C1463m;
import p122h1.C1464n;
import p128j1.C1511a;
import p140m1.C1711Y;
import p140m1.C1714a0;
import p140m1.C1716b0;
import p140m1.EnumC1748r0;
import p168u.AbstractC2179e;

/* renamed from: a1.n */
/* loaded from: classes.dex */
public abstract class AbstractC0995n {

    /* renamed from: a */
    public static final AtomicReference f3253a;

    /* renamed from: b */
    public static final ConcurrentHashMap f3254b;

    /* renamed from: c */
    public static final ConcurrentHashMap f3255c;

    /* renamed from: d */
    public static final ConcurrentHashMap f3256d;

    static {
        Logger.getLogger(AbstractC0995n.class.getName());
        f3253a = new AtomicReference(new C0986e());
        f3254b = new ConcurrentHashMap();
        f3255c = new ConcurrentHashMap();
        new ConcurrentHashMap();
        f3256d = new ConcurrentHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0051, code lost:
    
        r6 = (java.util.Map.Entry) r5.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
    
        if (p094a1.AbstractC0995n.f3256d.containsKey(r6.getKey()) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0088, code lost:
    
        throw new java.security.GeneralSecurityException("Attempted to register a new key template " + ((java.lang.String) r6.getKey()) + " from an existing key manager of type " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0089, code lost:
    
        r4 = r5.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0095, code lost:
    
        if (r4.hasNext() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0097, code lost:
    
        r5 = (java.util.Map.Entry) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a7, code lost:
    
        if (p094a1.AbstractC0995n.f3256d.containsKey(r5.getKey()) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c6, code lost:
    
        throw new java.security.GeneralSecurityException("Attempted overwrite of a registered key template " + ((java.lang.String) r5.getKey()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0041, code lost:
    
        if (((p094a1.C0986e) p094a1.AbstractC0995n.f3253a.get()).f3235a.containsKey(r4) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0043, code lost:
    
        r5 = r5.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004f, code lost:
    
        if (r5.hasNext() == false) goto L39;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void m2084a(String str, Map map, boolean z2) {
        synchronized (AbstractC0995n.class) {
            if (z2) {
                try {
                    ConcurrentHashMap concurrentHashMap = f3255c;
                    if (concurrentHashMap.containsKey(str) && !((Boolean) concurrentHashMap.get(str)).booleanValue()) {
                        throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: b */
    public static Object m2085b(AbstractC0983b abstractC0983b, Class cls) {
        C1511a c1511a;
        C1464n c1464n = (C1464n) C1458h.f5381b.f5382a.get();
        c1464n.getClass();
        C1463m c1463m = new C1463m(abstractC0983b.getClass(), cls);
        HashMap hashMap = c1464n.f5391a;
        if (!hashMap.containsKey(c1463m)) {
            throw new GeneralSecurityException("No PrimitiveConstructor for " + c1463m + " available");
        }
        switch (((C1462l) hashMap.get(c1463m)).f5388b.f637f) {
            case Platform.GNU /* 9 */:
                c1511a = new C1511a();
                if (!AbstractC0087a.m231d(1)) {
                    throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
                }
                return c1511a;
            default:
                c1511a = new C1511a();
                if (!AbstractC0087a.m232e(2)) {
                    throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
                }
                return c1511a;
        }
    }

    /* renamed from: c */
    public static Object m2086c(String str, AbstractC1269j abstractC1269j, Class cls) {
        C0986e c0986e = (C0986e) f3253a.get();
        c0986e.getClass();
        C0985d m2070a = c0986e.m2070a(str);
        boolean contains = ((Map) m2070a.f3233a.f5377c).keySet().contains(cls);
        AbstractC1454d abstractC1454d = m2070a.f3233a;
        if (!contains) {
            StringBuilder sb = new StringBuilder("Primitive type ");
            sb.append(cls.getName());
            sb.append(" not supported by key manager of type ");
            sb.append(abstractC1454d.getClass());
            sb.append(", supported primitives: ");
            Set<Class> keySet = ((Map) abstractC1454d.f5377c).keySet();
            StringBuilder sb2 = new StringBuilder();
            boolean z2 = true;
            for (Class cls2 : keySet) {
                if (!z2) {
                    sb2.append(", ");
                }
                sb2.append(cls2.getCanonicalName());
                z2 = false;
            }
            sb.append(sb2.toString());
            throw new GeneralSecurityException(sb.toString());
        }
        try {
            if (!((Map) abstractC1454d.f5377c).keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + abstractC1454d.toString() + " does not support primitive class " + cls.getName());
            }
            try {
                AbstractC1251a mo2503p = abstractC1454d.mo2503p(abstractC1269j);
                if (Void.class.equals(cls)) {
                    throw new GeneralSecurityException("Cannot create a primitive for Void");
                }
                abstractC1454d.mo2504r(mo2503p);
                return abstractC1454d.m3422m(mo2503p, cls);
            } catch (C1231F e) {
                throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) abstractC1454d.f5375a).getName()), e);
            }
        } catch (IllegalArgumentException e3) {
            throw new GeneralSecurityException("Primitive type not supported", e3);
        }
    }

    /* renamed from: d */
    public static synchronized C1711Y m2087d(C1716b0 c1716b0) {
        C1711Y m2077e;
        synchronized (AbstractC0995n.class) {
            AbstractC1454d abstractC1454d = ((C0986e) f3253a.get()).m2070a(c1716b0.m3868D()).f3233a;
            C0987f c0987f = new C0987f(abstractC1454d, (Class) abstractC1454d.f5376b);
            if (!((Boolean) f3255c.get(c1716b0.m3868D())).booleanValue()) {
                throw new GeneralSecurityException("newKey-operation not permitted for key type " + c1716b0.m3868D());
            }
            m2077e = c0987f.m2077e(c1716b0.m3869E());
        }
        return m2077e;
    }

    /* renamed from: e */
    public static synchronized void m2088e(AbstractC1454d abstractC1454d, boolean z2) {
        synchronized (AbstractC0995n.class) {
            try {
                AtomicReference atomicReference = f3253a;
                C0986e c0986e = new C0986e((C0986e) atomicReference.get());
                c0986e.m2071b(abstractC1454d);
                String mo2500l = abstractC1454d.mo2500l();
                m2084a(mo2500l, z2 ? abstractC1454d.mo2501n().mo2492b() : Collections.emptyMap(), z2);
                if (!((C0986e) atomicReference.get()).f3235a.containsKey(mo2500l)) {
                    f3254b.put(mo2500l, new C0996o());
                    if (z2) {
                        m2089f(mo2500l, abstractC1454d.mo2501n().mo2492b());
                    }
                }
                f3255c.put(mo2500l, Boolean.valueOf(z2));
                atomicReference.set(c0986e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public static void m2089f(String str, Map map) {
        EnumC1748r0 enumC1748r0;
        for (Map.Entry entry : map.entrySet()) {
            ConcurrentHashMap concurrentHashMap = f3256d;
            String str2 = (String) entry.getKey();
            byte[] m2780e = ((C1453c) entry.getValue()).f5373a.m2780e();
            int i = ((C1453c) entry.getValue()).f5374b;
            C1714a0 m3864F = C1716b0.m3864F();
            m3864F.m2988e();
            C1716b0.m3865y((C1716b0) m3864F.f4579c, str);
            C1267i m2849h = AbstractC1269j.m2849h(0, m2780e.length, m2780e);
            m3864F.m2988e();
            C1716b0.m3866z((C1716b0) m3864F.f4579c, m2849h);
            int m4564a = AbstractC2179e.m4564a(i);
            if (m4564a == 0) {
                enumC1748r0 = EnumC1748r0.TINK;
            } else if (m4564a == 1) {
                enumC1748r0 = EnumC1748r0.LEGACY;
            } else if (m4564a == 2) {
                enumC1748r0 = EnumC1748r0.RAW;
            } else {
                if (m4564a != 3) {
                    throw new IllegalArgumentException("Unknown output prefix type");
                }
                enumC1748r0 = EnumC1748r0.CRUNCHY;
            }
            m3864F.m2988e();
            C1716b0.m3862A((C1716b0) m3864F.f4579c, enumC1748r0);
            concurrentHashMap.put(str2, new C0988g((C1716b0) m3864F.m2985b()));
        }
    }

    /* renamed from: g */
    public static synchronized void m2090g(InterfaceC0994m interfaceC0994m) {
        synchronized (AbstractC0995n.class) {
            C1458h c1458h = C1458h.f5381b;
            synchronized (c1458h) {
                C0197c c0197c = new C0197c((C1464n) c1458h.f5382a.get());
                c0197c.m467L(interfaceC0994m);
                c1458h.f5382a.set(new C1464n(c0197c));
            }
        }
    }
}
