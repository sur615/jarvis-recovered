package p106d0;

import android.util.Log;
import androidx.lifecycle.AbstractC1032d0;
import androidx.lifecycle.C1040h0;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: d0.L */
/* loaded from: classes.dex */
public final class C1340L extends AbstractC1032d0 {

    /* renamed from: h */
    public static final C1339K f4870h = new C1339K(0);

    /* renamed from: e */
    public final boolean f4874e;

    /* renamed from: b */
    public final HashMap f4871b = new HashMap();

    /* renamed from: c */
    public final HashMap f4872c = new HashMap();

    /* renamed from: d */
    public final HashMap f4873d = new HashMap();

    /* renamed from: f */
    public boolean f4875f = false;

    /* renamed from: g */
    public boolean f4876g = false;

    public C1340L(boolean z2) {
        this.f4874e = z2;
    }

    @Override // androidx.lifecycle.AbstractC1032d0
    /* renamed from: d */
    public final void mo1434d() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f4875f = true;
    }

    /* renamed from: e */
    public final void m3221e(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + abstractComponentCallbacksC1369t);
        }
        m3222f(abstractComponentCallbacksC1369t.f5037f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1340L.class != obj.getClass()) {
            return false;
        }
        C1340L c1340l = (C1340L) obj;
        return this.f4871b.equals(c1340l.f4871b) && this.f4872c.equals(c1340l.f4872c) && this.f4873d.equals(c1340l.f4873d);
    }

    /* renamed from: f */
    public final void m3222f(String str) {
        HashMap hashMap = this.f4872c;
        C1340L c1340l = (C1340L) hashMap.get(str);
        if (c1340l != null) {
            c1340l.mo1434d();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f4873d;
        C1040h0 c1040h0 = (C1040h0) hashMap2.get(str);
        if (c1040h0 != null) {
            c1040h0.m2233a();
            hashMap2.remove(str);
        }
    }

    /* renamed from: g */
    public final void m3223g(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (this.f4876g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f4871b.remove(abstractComponentCallbacksC1369t.f5037f) == null || !Log.isLoggable("FragmentManager", 2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + abstractComponentCallbacksC1369t);
        }
    }

    public final int hashCode() {
        return this.f4873d.hashCode() + ((this.f4872c.hashCode() + (this.f4871b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f4871b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f4872c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f4873d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
