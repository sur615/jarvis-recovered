package p158r0;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.jarvis.assistant.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p040K2.AbstractC0415l;
import p085X1.C0906b;

/* renamed from: r0.a */
/* loaded from: classes.dex */
public final class C1973a {

    /* renamed from: d */
    public static volatile C1973a f6647d;

    /* renamed from: e */
    public static final Object f6648e = new Object();

    /* renamed from: c */
    public final Context f6651c;

    /* renamed from: b */
    public final HashSet f6650b = new HashSet();

    /* renamed from: a */
    public final HashMap f6649a = new HashMap();

    public C1973a(Context context) {
        this.f6651c = context.getApplicationContext();
    }

    /* renamed from: c */
    public static C1973a m4203c(Context context) {
        if (f6647d == null) {
            synchronized (f6648e) {
                try {
                    if (f6647d == null) {
                        f6647d = new C1973a(context);
                    }
                } finally {
                }
            }
        }
        return f6647d;
    }

    /* renamed from: a */
    public final void m4204a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f6651c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f6650b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC1974b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    m4205b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new C0906b(e);
            }
        }
    }

    /* renamed from: b */
    public final Object m4205b(Class cls, HashSet hashSet) {
        Object obj;
        if (AbstractC0415l.m973m0()) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap hashMap = this.f6649a;
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC1974b interfaceC1974b = (InterfaceC1974b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> mo2191a = interfaceC1974b.mo2191a();
                if (!mo2191a.isEmpty()) {
                    for (Class cls2 : mo2191a) {
                        if (!hashMap.containsKey(cls2)) {
                            m4205b(cls2, hashSet);
                        }
                    }
                }
                obj = interfaceC1974b.mo2192b(this.f6651c);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th2) {
                throw new C0906b(th2);
            }
        }
        Trace.endSection();
        return obj;
    }
}
