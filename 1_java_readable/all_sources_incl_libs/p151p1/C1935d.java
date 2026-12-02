package p151p1;

import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p019E2.C0197c;
import p159r1.C1981g;
import p159r1.C1983i;
import p162s1.AbstractC2039q;
import p162s1.C2024b;
import p162s1.C2025c;
import p162s1.C2026d;
import p162s1.C2029g;
import p162s1.C2030h;
import p162s1.C2035m;
import p162s1.C2037o;
import p174v1.AbstractC2211b;
import p177w1.C2247a;
import p181x1.C2293a;
import p181x1.C2294b;
import p181x1.C2295c;

/* renamed from: p1.d */
/* loaded from: classes.dex */
public final class C1935d {

    /* renamed from: a */
    public final ThreadLocal f6601a;

    /* renamed from: b */
    public final ConcurrentHashMap f6602b;

    /* renamed from: c */
    public final C0197c f6603c;

    /* renamed from: d */
    public final C2025c f6604d;

    /* renamed from: e */
    public final List f6605e;

    /* renamed from: f */
    public final boolean f6606f;

    public C1935d() {
        C1981g c1981g = C1981g.f6667d;
        Map emptyMap = Collections.emptyMap();
        Collections.emptyList();
        Collections.emptyList();
        List emptyList = Collections.emptyList();
        List emptyList2 = Collections.emptyList();
        this.f6601a = new ThreadLocal();
        this.f6602b = new ConcurrentHashMap();
        C0197c c0197c = new C0197c(emptyMap, 22, emptyList2);
        this.f6603c = c0197c;
        this.f6606f = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(AbstractC2039q.f6850z);
        arrayList.add(C2030h.f6791b);
        arrayList.add(c1981g);
        arrayList.addAll(emptyList);
        arrayList.add(AbstractC2039q.f6840p);
        arrayList.add(AbstractC2039q.f6831g);
        arrayList.add(AbstractC2039q.f6828d);
        arrayList.add(AbstractC2039q.f6829e);
        arrayList.add(AbstractC2039q.f6830f);
        C2029g c2029g = AbstractC2039q.f6835k;
        arrayList.add(new C2035m(Long.TYPE, Long.class, c2029g));
        arrayList.add(new C2035m(Double.TYPE, Double.class, new C1932a(0)));
        arrayList.add(new C2035m(Float.TYPE, Float.class, new C1932a(1)));
        arrayList.add(C2029g.f6789b);
        arrayList.add(AbstractC2039q.f6832h);
        arrayList.add(AbstractC2039q.f6833i);
        arrayList.add(new C2037o(AtomicLong.class, new C1933b(new C1933b(c2029g, 0), 2), 0));
        arrayList.add(new C2037o(AtomicLongArray.class, new C1933b(new C1933b(c2029g, 1), 2), 0));
        arrayList.add(AbstractC2039q.f6834j);
        arrayList.add(AbstractC2039q.f6836l);
        arrayList.add(AbstractC2039q.f6841q);
        arrayList.add(AbstractC2039q.f6842r);
        arrayList.add(new C2037o(BigDecimal.class, AbstractC2039q.f6837m, 0));
        arrayList.add(new C2037o(BigInteger.class, AbstractC2039q.f6838n, 0));
        arrayList.add(new C2037o(C1983i.class, AbstractC2039q.f6839o, 0));
        arrayList.add(AbstractC2039q.f6843s);
        arrayList.add(AbstractC2039q.f6844t);
        arrayList.add(AbstractC2039q.f6846v);
        arrayList.add(AbstractC2039q.f6847w);
        arrayList.add(AbstractC2039q.f6849y);
        arrayList.add(AbstractC2039q.f6845u);
        arrayList.add(AbstractC2039q.f6826b);
        arrayList.add(C2026d.f6781b);
        arrayList.add(AbstractC2039q.f6848x);
        if (AbstractC2211b.f7267a) {
            arrayList.add(AbstractC2211b.f7269c);
            arrayList.add(AbstractC2211b.f7268b);
            arrayList.add(AbstractC2211b.f7270d);
        }
        arrayList.add(C2024b.f6775d);
        arrayList.add(AbstractC2039q.f6825a);
        arrayList.add(new C2025c(c0197c, 0));
        arrayList.add(new C2025c(c0197c, 2));
        C2025c c2025c = new C2025c(c0197c, 1);
        this.f6604d = c2025c;
        arrayList.add(c2025c);
        arrayList.add(AbstractC2039q.f6824A);
        arrayList.add(new C2035m(c0197c, c1981g, c2025c, emptyList2));
        this.f6605e = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public static void m4185a(double d3) {
        if (Double.isNaN(d3) || Double.isInfinite(d3)) {
            throw new IllegalArgumentException(d3 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4186b(String str, Type type) {
        Object obj;
        C2247a c2247a = new C2247a(type);
        C2293a c2293a = new C2293a(new StringReader(str));
        boolean z2 = true;
        c2293a.f7652c = true;
        try {
            try {
                try {
                    try {
                        c2293a.m4796B();
                    } finally {
                        c2293a.f7652c = false;
                    }
                } catch (EOFException e) {
                    e = e;
                }
                try {
                    obj = m4187c(c2247a).mo4183a(c2293a);
                } catch (EOFException e3) {
                    e = e3;
                    z2 = false;
                    if (!z2) {
                        throw new C1938g(e);
                    }
                    c2293a.f7652c = false;
                    obj = null;
                    if (obj != null) {
                    }
                    return obj;
                }
                if (obj != null) {
                    try {
                        if (c2293a.m4796B() != 10) {
                            throw new C1938g("JSON document was not fully consumed.");
                        }
                    } catch (C2295c e4) {
                        throw new C1938g(e4);
                    } catch (IOException e5) {
                        throw new C1938g(e5);
                    }
                }
                return obj;
            } catch (AssertionError e6) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e6.getMessage(), e6);
            }
        } catch (IOException e7) {
            throw new C1938g(e7);
        } catch (IllegalStateException e8) {
            throw new C1938g(e8);
        }
    }

    /* renamed from: c */
    public final AbstractC1947p m4187c(C2247a c2247a) {
        boolean z2;
        ConcurrentHashMap concurrentHashMap = this.f6602b;
        AbstractC1947p abstractC1947p = (AbstractC1947p) concurrentHashMap.get(c2247a);
        if (abstractC1947p != null) {
            return abstractC1947p;
        }
        ThreadLocal threadLocal = this.f6601a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z2 = true;
        } else {
            AbstractC1947p abstractC1947p2 = (AbstractC1947p) map.get(c2247a);
            if (abstractC1947p2 != null) {
                return abstractC1947p2;
            }
            z2 = false;
        }
        try {
            C1934c c1934c = new C1934c();
            AbstractC1947p abstractC1947p3 = null;
            c1934c.f6600a = null;
            map.put(c2247a, c1934c);
            Iterator it = this.f6605e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                abstractC1947p3 = ((InterfaceC1948q) it.next()).mo4193a(this, c2247a);
                if (abstractC1947p3 != null) {
                    if (c1934c.f6600a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    c1934c.f6600a = abstractC1947p3;
                    map.put(c2247a, abstractC1947p3);
                }
            }
            if (z2) {
                threadLocal.remove();
            }
            if (abstractC1947p3 != null) {
                if (z2) {
                    concurrentHashMap.putAll(map);
                }
                return abstractC1947p3;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + c2247a);
        } catch (Throwable th) {
            if (z2) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    /* renamed from: d */
    public final String m4188d(Object obj) {
        Class<?> cls = obj.getClass();
        StringWriter stringWriter = new StringWriter();
        try {
            C2294b c2294b = new C2294b(stringWriter);
            c2294b.f7674g = this.f6606f;
            c2294b.f7673f = false;
            c2294b.f7676i = false;
            m4189e(obj, cls, c2294b);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new C1938g(e);
        }
    }

    /* renamed from: e */
    public final void m4189e(Object obj, Class cls, C2294b c2294b) {
        AbstractC1947p m4187c = m4187c(new C2247a(cls));
        boolean z2 = c2294b.f7673f;
        c2294b.f7673f = true;
        boolean z3 = c2294b.f7674g;
        c2294b.f7674g = this.f6606f;
        boolean z4 = c2294b.f7676i;
        c2294b.f7676i = false;
        try {
            try {
                try {
                    m4187c.mo4184b(c2294b, obj);
                } catch (IOException e) {
                    throw new C1938g(e);
                }
            } catch (AssertionError e3) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e3.getMessage(), e3);
            }
        } finally {
            c2294b.f7673f = z2;
            c2294b.f7674g = z3;
            c2294b.f7676i = z4;
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.f6605e + ",instanceCreators:" + this.f6603c + "}";
    }
}
