package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC1547i;
import p117g0.C1402c;
import p120h.AbstractActivityC1430i;
import p121h0.C1450c;
import p139m0.C1685d;

/* renamed from: androidx.lifecycle.b0 */
/* loaded from: classes.dex */
public final class C1028b0 implements InterfaceC1036f0 {

    /* renamed from: a */
    public final Application f3633a;

    /* renamed from: b */
    public final C1034e0 f3634b;

    /* renamed from: c */
    public final Bundle f3635c;

    /* renamed from: d */
    public final C1057x f3636d;

    /* renamed from: e */
    public final C1685d f3637e;

    public C1028b0(Application application, AbstractActivityC1430i abstractActivityC1430i, Bundle bundle) {
        C1034e0 c1034e0;
        this.f3637e = abstractActivityC1430i.f3873e.f6130b;
        this.f3636d = abstractActivityC1430i.f3870b;
        this.f3635c = bundle;
        this.f3633a = application;
        if (application != null) {
            if (C1034e0.f3648c == null) {
                C1034e0.f3648c = new C1034e0(application);
            }
            c1034e0 = C1034e0.f3648c;
            AbstractC1547i.m3502b(c1034e0);
        } else {
            c1034e0 = new C1034e0(null);
        }
        this.f3634b = c1034e0;
    }

    @Override // androidx.lifecycle.InterfaceC1036f0
    /* renamed from: a */
    public final AbstractC1032d0 mo2222a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return m2223d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.InterfaceC1036f0
    /* renamed from: b */
    public final AbstractC1032d0 mo2210b(Class cls, C1402c c1402c) {
        C1450c c1450c = C1450c.f5369a;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1402c.f5130a;
        String str = (String) linkedHashMap.get(c1450c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(AbstractC1023Y.f3621a) == null || linkedHashMap.get(AbstractC1023Y.f3622b) == null) {
            if (this.f3636d != null) {
                return m2223d(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(C1034e0.f3649d);
        boolean isAssignableFrom = AbstractC1025a.class.isAssignableFrom(cls);
        Constructor m2224a = (!isAssignableFrom || application == null) ? AbstractC1030c0.m2224a(cls, AbstractC1030c0.f3641b) : AbstractC1030c0.m2224a(cls, AbstractC1030c0.f3640a);
        return m2224a == null ? this.f3634b.mo2210b(cls, c1402c) : (!isAssignableFrom || application == null) ? AbstractC1030c0.m2225b(cls, m2224a, AbstractC1023Y.m2213c(c1402c)) : AbstractC1030c0.m2225b(cls, m2224a, application, AbstractC1023Y.m2213c(c1402c));
    }

    /* renamed from: d */
    public final AbstractC1032d0 m2223d(Class cls, String str) {
        C1057x c1057x = this.f3636d;
        if (c1057x == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = AbstractC1025a.class.isAssignableFrom(cls);
        Application application = this.f3633a;
        Constructor m2224a = (!isAssignableFrom || application == null) ? AbstractC1030c0.m2224a(cls, AbstractC1030c0.f3641b) : AbstractC1030c0.m2224a(cls, AbstractC1030c0.f3640a);
        if (m2224a == null) {
            if (application != null) {
                return this.f3634b.mo2222a(cls);
            }
            if (C1038g0.f3655a == null) {
                C1038g0.f3655a = new C1038g0();
            }
            C1038g0 c1038g0 = C1038g0.f3655a;
            AbstractC1547i.m3502b(c1038g0);
            return c1038g0.mo2222a(cls);
        }
        C1685d c1685d = this.f3637e;
        AbstractC1547i.m3502b(c1685d);
        Bundle m3781c = c1685d.m3781c(str);
        Class[] clsArr = C1020V.f3612f;
        C1020V m2212b = AbstractC1023Y.m2212b(m3781c, this.f3635c);
        C1021W c1021w = new C1021W(str, m2212b);
        c1021w.m2209b(c1685d, c1057x);
        EnumC1048o enumC1048o = c1057x.f3674d;
        if (enumC1048o == EnumC1048o.f3659c || enumC1048o.compareTo(EnumC1048o.f3661e) >= 0) {
            c1685d.m3785g();
        } else {
            c1057x.m2241a(new C1037g(c1057x, 1, c1685d));
        }
        AbstractC1032d0 m2225b = (!isAssignableFrom || application == null) ? AbstractC1030c0.m2225b(cls, m2224a, m2212b) : AbstractC1030c0.m2225b(cls, m2224a, application, m2212b);
        m2225b.m2228a("androidx.lifecycle.savedstate.vm.tag", c1021w);
        return m2225b;
    }
}
