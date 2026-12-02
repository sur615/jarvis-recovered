package p161s;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: s.f */
/* loaded from: classes.dex */
public class C2016f {

    /* renamed from: a */
    public final LinkedHashMap f6746a;

    /* renamed from: b */
    public int f6747b;

    /* renamed from: c */
    public final int f6748c;

    /* renamed from: d */
    public int f6749d;

    /* renamed from: e */
    public int f6750e;

    public C2016f(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f6748c = i;
        this.f6746a = new LinkedHashMap(0, 0.75f, true);
    }

    /* renamed from: a */
    public final Object m4247a(Object obj) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = this.f6746a.get(obj);
                if (obj2 != null) {
                    this.f6749d++;
                    return obj2;
                }
                this.f6750e++;
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0082, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4248b(Object obj, Object obj2) {
        Object put;
        if (obj == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f6747b++;
                put = this.f6746a.put(obj, obj2);
                if (put != null) {
                    this.f6747b--;
                }
            } finally {
            }
        }
        int i = this.f6748c;
        while (true) {
            synchronized (this) {
                try {
                    if (this.f6747b < 0 || (this.f6746a.isEmpty() && this.f6747b != 0)) {
                        break;
                    }
                    if (this.f6747b <= i || this.f6746a.isEmpty()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) this.f6746a.entrySet().iterator().next();
                    Object key = entry.getKey();
                    entry.getValue();
                    this.f6746a.remove(key);
                    this.f6747b--;
                } finally {
                }
            }
        }
        return put;
    }

    public final synchronized String toString() {
        int i;
        int i3;
        int i4;
        try {
            i = this.f6749d;
            i3 = this.f6750e;
            int i5 = i + i3;
            i4 = i5 != 0 ? (i * 100) / i5 : 0;
            Locale locale = Locale.US;
        } catch (Throwable th) {
            throw th;
        }
        return "LruCache[maxSize=" + this.f6748c + ",hits=" + i + ",misses=" + i3 + ",hitRate=" + i4 + "%]";
    }
}
