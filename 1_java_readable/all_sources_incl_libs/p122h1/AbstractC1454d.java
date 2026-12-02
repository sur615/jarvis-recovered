package p122h1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1251a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p010C1.AbstractC0087a;
import p098b1.C1147f;
import p117g0.AbstractC1401b;
import p140m1.EnumC1710X;

/* renamed from: h1.d */
/* loaded from: classes.dex */
public abstract class AbstractC1454d {

    /* renamed from: a */
    public Object f5375a;

    /* renamed from: b */
    public Object f5376b;

    /* renamed from: c */
    public Object f5377c;

    public AbstractC1454d(Class cls, C1147f... c1147fArr) {
        this.f5375a = cls;
        HashMap hashMap = new HashMap();
        for (C1147f c1147f : c1147fArr) {
            boolean containsKey = hashMap.containsKey(c1147f.f3945a);
            Class cls2 = c1147f.f3945a;
            if (containsKey) {
                throw new IllegalArgumentException(AbstractC0087a.m240m(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            hashMap.put(cls2, c1147f);
        }
        if (c1147fArr.length > 0) {
            this.f5376b = c1147fArr[0].f3945a;
        } else {
            this.f5376b = Void.class;
        }
        this.f5377c = Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: j */
    public static boolean m3412j(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public abstract void mo3413a();

    /* renamed from: b */
    public abstract Object mo3414b(int i, int i3);

    /* renamed from: c */
    public abstract Map mo3415c();

    /* renamed from: d */
    public abstract int mo3416d();

    /* renamed from: e */
    public abstract int mo3417e(Object obj);

    /* renamed from: f */
    public abstract int mo3418f(Object obj);

    /* renamed from: g */
    public abstract void mo3419g(Object obj, Object obj2);

    /* renamed from: h */
    public abstract void mo3420h(int i);

    /* renamed from: i */
    public abstract Object mo3421i(int i, Object obj);

    /* renamed from: k */
    public int mo2499k() {
        return 1;
    }

    /* renamed from: l */
    public abstract String mo2500l();

    /* renamed from: m */
    public Object m3422m(AbstractC1251a abstractC1251a, Class cls) {
        C1147f c1147f = (C1147f) ((Map) this.f5377c).get(cls);
        if (c1147f != null) {
            return c1147f.m2490a(abstractC1251a);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    /* renamed from: n */
    public abstract AbstractC1401b mo2501n();

    /* renamed from: o */
    public abstract EnumC1710X mo2502o();

    /* renamed from: p */
    public abstract AbstractC1251a mo2503p(AbstractC1269j abstractC1269j);

    /* renamed from: q */
    public Object[] m3423q(int i, Object[] objArr) {
        int mo3416d = mo3416d();
        if (objArr.length < mo3416d) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), mo3416d);
        }
        for (int i3 = 0; i3 < mo3416d; i3++) {
            objArr[i3] = mo3414b(i3, i);
        }
        if (objArr.length > mo3416d) {
            objArr[mo3416d] = null;
        }
        return objArr;
    }

    /* renamed from: r */
    public abstract void mo2504r(AbstractC1251a abstractC1251a);
}
