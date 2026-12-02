package p149p;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: p.f */
/* loaded from: classes.dex */
public class C1920f implements Iterable {

    /* renamed from: b */
    public C1917c f6567b;

    /* renamed from: c */
    public C1917c f6568c;

    /* renamed from: d */
    public final WeakHashMap f6569d = new WeakHashMap();

    /* renamed from: e */
    public int f6570e = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((p149p.C1916b) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0054, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1920f)) {
            return false;
        }
        C1920f c1920f = (C1920f) obj;
        if (this.f6570e != c1920f.f6570e) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c1920f.iterator();
        while (true) {
            C1916b c1916b = (C1916b) it;
            if (!c1916b.hasNext()) {
                break;
            }
            C1916b c1916b2 = (C1916b) it2;
            if (!c1916b2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c1916b.next();
            Object next = c1916b2.next();
            if ((entry != null || next == null) && (entry == null || entry.equals(next))) {
            }
        }
        return false;
    }

    /* renamed from: f */
    public C1917c mo4173f(Object obj) {
        C1917c c1917c = this.f6567b;
        while (c1917c != null && !c1917c.f6560b.equals(obj)) {
            c1917c = c1917c.f6562d;
        }
        return c1917c;
    }

    /* renamed from: g */
    public Object mo4174g(Object obj, Object obj2) {
        C1917c mo4173f = mo4173f(obj);
        if (mo4173f != null) {
            return mo4173f.f6561c;
        }
        C1917c c1917c = new C1917c(obj, obj2);
        this.f6570e++;
        C1917c c1917c2 = this.f6568c;
        if (c1917c2 == null) {
            this.f6567b = c1917c;
            this.f6568c = c1917c;
            return null;
        }
        c1917c2.f6562d = c1917c;
        c1917c.f6563e = c1917c2;
        this.f6568c = c1917c;
        return null;
    }

    /* renamed from: h */
    public Object mo4175h(Object obj) {
        C1917c mo4173f = mo4173f(obj);
        if (mo4173f == null) {
            return null;
        }
        this.f6570e--;
        WeakHashMap weakHashMap = this.f6569d;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC1919e) it.next()).mo4176a(mo4173f);
            }
        }
        C1917c c1917c = mo4173f.f6563e;
        if (c1917c != null) {
            c1917c.f6562d = mo4173f.f6562d;
        } else {
            this.f6567b = mo4173f.f6562d;
        }
        C1917c c1917c2 = mo4173f.f6562d;
        if (c1917c2 != null) {
            c1917c2.f6563e = c1917c;
        } else {
            this.f6568c = c1917c;
        }
        mo4173f.f6562d = null;
        mo4173f.f6563e = null;
        return mo4173f.f6561c;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            C1916b c1916b = (C1916b) it;
            if (!c1916b.hasNext()) {
                return i;
            }
            i += ((Map.Entry) c1916b.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C1916b c1916b = new C1916b(this.f6567b, this.f6568c, 0);
        this.f6569d.put(c1916b, Boolean.FALSE);
        return c1916b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C1916b c1916b = (C1916b) it;
            if (!c1916b.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c1916b.next()).toString());
            if (c1916b.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
