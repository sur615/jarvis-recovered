package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p089Z.C0953k;
import p145o.C1893a;
import p149p.C1915a;
import p149p.C1916b;
import p149p.C1917c;
import p149p.C1918d;
import p178w2.AbstractC2265r;
import p178w2.C2269v;

/* renamed from: androidx.lifecycle.x */
/* loaded from: classes.dex */
public final class C1057x {

    /* renamed from: a */
    public AtomicReference f3671a = new AtomicReference(null);

    /* renamed from: b */
    public final boolean f3672b = true;

    /* renamed from: c */
    public C1915a f3673c = new C1915a();

    /* renamed from: d */
    public EnumC1048o f3674d;

    /* renamed from: e */
    public final WeakReference f3675e;

    /* renamed from: f */
    public int f3676f;

    /* renamed from: g */
    public boolean f3677g;

    /* renamed from: h */
    public boolean f3678h;

    /* renamed from: i */
    public final ArrayList f3679i;

    /* renamed from: j */
    public final C2269v f3680j;

    public C1057x(InterfaceC1055v interfaceC1055v) {
        EnumC1048o enumC1048o = EnumC1048o.f3659c;
        this.f3674d = enumC1048o;
        this.f3679i = new ArrayList();
        this.f3675e = new WeakReference(interfaceC1055v);
        this.f3680j = AbstractC2265r.m4744b(enumC1048o);
    }

    /* renamed from: a */
    public final void m2241a(InterfaceC1054u interfaceC1054u) {
        InterfaceC1053t c1037g;
        InterfaceC1055v interfaceC1055v;
        ArrayList arrayList = this.f3679i;
        m2243c("addObserver");
        EnumC1048o enumC1048o = this.f3674d;
        EnumC1048o enumC1048o2 = EnumC1048o.f3658b;
        if (enumC1048o != enumC1048o2) {
            enumC1048o2 = EnumC1048o.f3659c;
        }
        C1056w c1056w = new C1056w();
        HashMap hashMap = AbstractC1058y.f3681a;
        boolean z2 = interfaceC1054u instanceof InterfaceC1053t;
        boolean z3 = interfaceC1054u instanceof C0953k;
        if (z2 && z3) {
            c1037g = new C1037g((C0953k) interfaceC1054u, r1, (InterfaceC1053t) interfaceC1054u);
        } else {
            Object obj = null;
            if (z3) {
                c1037g = new C1037g((C0953k) interfaceC1054u, r1, obj);
            } else if (z2) {
                c1037g = (InterfaceC1053t) interfaceC1054u;
            } else {
                Class<?> cls = interfaceC1054u.getClass();
                if (AbstractC1058y.m2250b(cls) == 2) {
                    Object obj2 = AbstractC1058y.f3682b.get(cls);
                    AbstractC1547i.m3502b(obj2);
                    List list = (List) obj2;
                    if (list.size() == 1) {
                        AbstractC1058y.m2249a((Constructor) list.get(0), interfaceC1054u);
                        throw null;
                    }
                    int size = list.size();
                    InterfaceC1041i[] interfaceC1041iArr = new InterfaceC1041i[size];
                    if (size > 0) {
                        AbstractC1058y.m2249a((Constructor) list.get(0), interfaceC1054u);
                        throw null;
                    }
                    c1037g = new C1033e(r1, interfaceC1041iArr);
                } else {
                    c1037g = new C1037g(interfaceC1054u);
                }
            }
        }
        c1056w.f3670b = c1037g;
        c1056w.f3669a = enumC1048o2;
        if (((C1056w) this.f3673c.mo4174g(interfaceC1054u, c1056w)) == null && (interfaceC1055v = (InterfaceC1055v) this.f3675e.get()) != null) {
            r1 = (this.f3676f != 0 || this.f3677g) ? 1 : 0;
            EnumC1048o m2242b = m2242b(interfaceC1054u);
            this.f3676f++;
            while (c1056w.f3669a.compareTo(m2242b) < 0 && this.f3673c.f6556f.containsKey(interfaceC1054u)) {
                arrayList.add(c1056w.f3669a);
                C1045l c1045l = EnumC1047n.Companion;
                EnumC1048o enumC1048o3 = c1056w.f3669a;
                c1045l.getClass();
                EnumC1047n m2237b = C1045l.m2237b(enumC1048o3);
                if (m2237b == null) {
                    throw new IllegalStateException("no event up from " + c1056w.f3669a);
                }
                c1056w.m2240a(interfaceC1055v, m2237b);
                arrayList.remove(arrayList.size() - 1);
                m2242b = m2242b(interfaceC1054u);
            }
            if (r1 == 0) {
                m2248h();
            }
            this.f3676f--;
        }
    }

    /* renamed from: b */
    public final EnumC1048o m2242b(InterfaceC1054u interfaceC1054u) {
        C1056w c1056w;
        HashMap hashMap = this.f3673c.f6556f;
        C1917c c1917c = hashMap.containsKey(interfaceC1054u) ? ((C1917c) hashMap.get(interfaceC1054u)).f6563e : null;
        EnumC1048o enumC1048o = (c1917c == null || (c1056w = (C1056w) c1917c.f6561c) == null) ? null : c1056w.f3669a;
        ArrayList arrayList = this.f3679i;
        EnumC1048o enumC1048o2 = arrayList.isEmpty() ? null : (EnumC1048o) arrayList.get(arrayList.size() - 1);
        EnumC1048o enumC1048o3 = this.f3674d;
        AbstractC1547i.m3505e("state1", enumC1048o3);
        if (enumC1048o == null || enumC1048o.compareTo(enumC1048o3) >= 0) {
            enumC1048o = enumC1048o3;
        }
        return (enumC1048o2 == null || enumC1048o2.compareTo(enumC1048o) >= 0) ? enumC1048o : enumC1048o2;
    }

    /* renamed from: c */
    public final void m2243c(String str) {
        if (this.f3672b) {
            C1893a.m4149u0().f6523f.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(AbstractC0087a.m241n("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    /* renamed from: d */
    public final void m2244d(EnumC1047n enumC1047n) {
        AbstractC1547i.m3505e("event", enumC1047n);
        m2243c("handleLifecycleEvent");
        m2245e(enumC1047n.m2238a());
    }

    /* renamed from: e */
    public final void m2245e(EnumC1048o enumC1048o) {
        EnumC1048o enumC1048o2 = this.f3674d;
        if (enumC1048o2 == enumC1048o) {
            return;
        }
        EnumC1048o enumC1048o3 = EnumC1048o.f3659c;
        EnumC1048o enumC1048o4 = EnumC1048o.f3658b;
        if (enumC1048o2 == enumC1048o3 && enumC1048o == enumC1048o4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + enumC1048o + ", but was " + this.f3674d + " in component " + this.f3675e.get()).toString());
        }
        this.f3674d = enumC1048o;
        if (this.f3677g || this.f3676f != 0) {
            this.f3678h = true;
            return;
        }
        this.f3677g = true;
        m2248h();
        this.f3677g = false;
        if (this.f3674d == enumC1048o4) {
            this.f3673c = new C1915a();
        }
    }

    /* renamed from: f */
    public final void m2246f(InterfaceC1054u interfaceC1054u) {
        AbstractC1547i.m3505e("observer", interfaceC1054u);
        m2243c("removeObserver");
        this.f3673c.mo4175h(interfaceC1054u);
    }

    /* renamed from: g */
    public final void m2247g() {
        EnumC1048o enumC1048o = EnumC1048o.f3660d;
        m2243c("setCurrentState");
        m2245e(enumC1048o);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r7.f3678h = false;
        r7.f3680j.m4751g(r7.f3674d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2248h() {
        InterfaceC1055v interfaceC1055v = (InterfaceC1055v) this.f3675e.get();
        if (interfaceC1055v == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C1915a c1915a = this.f3673c;
            if (c1915a.f6570e != 0) {
                C1917c c1917c = c1915a.f6567b;
                AbstractC1547i.m3502b(c1917c);
                EnumC1048o enumC1048o = ((C1056w) c1917c.f6561c).f3669a;
                C1917c c1917c2 = this.f3673c.f6568c;
                AbstractC1547i.m3502b(c1917c2);
                EnumC1048o enumC1048o2 = ((C1056w) c1917c2.f6561c).f3669a;
                if (enumC1048o == enumC1048o2 && this.f3674d == enumC1048o2) {
                    break;
                }
                this.f3678h = false;
                EnumC1048o enumC1048o3 = this.f3674d;
                C1917c c1917c3 = this.f3673c.f6567b;
                AbstractC1547i.m3502b(c1917c3);
                if (enumC1048o3.compareTo(((C1056w) c1917c3.f6561c).f3669a) < 0) {
                    C1915a c1915a2 = this.f3673c;
                    C1916b c1916b = new C1916b(c1915a2.f6568c, c1915a2.f6567b, 1);
                    c1915a2.f6569d.put(c1916b, Boolean.FALSE);
                    while (c1916b.hasNext() && !this.f3678h) {
                        Map.Entry entry = (Map.Entry) c1916b.next();
                        AbstractC1547i.m3504d("next()", entry);
                        InterfaceC1054u interfaceC1054u = (InterfaceC1054u) entry.getKey();
                        C1056w c1056w = (C1056w) entry.getValue();
                        while (c1056w.f3669a.compareTo(this.f3674d) > 0 && !this.f3678h && this.f3673c.f6556f.containsKey(interfaceC1054u)) {
                            C1045l c1045l = EnumC1047n.Companion;
                            EnumC1048o enumC1048o4 = c1056w.f3669a;
                            c1045l.getClass();
                            EnumC1047n m2236a = C1045l.m2236a(enumC1048o4);
                            if (m2236a == null) {
                                throw new IllegalStateException("no event down from " + c1056w.f3669a);
                            }
                            this.f3679i.add(m2236a.m2238a());
                            c1056w.m2240a(interfaceC1055v, m2236a);
                            this.f3679i.remove(r4.size() - 1);
                        }
                    }
                }
                C1917c c1917c4 = this.f3673c.f6568c;
                if (!this.f3678h && c1917c4 != null && this.f3674d.compareTo(((C1056w) c1917c4.f6561c).f3669a) > 0) {
                    C1915a c1915a3 = this.f3673c;
                    c1915a3.getClass();
                    C1918d c1918d = new C1918d(c1915a3);
                    c1915a3.f6569d.put(c1918d, Boolean.FALSE);
                    while (c1918d.hasNext() && !this.f3678h) {
                        Map.Entry entry2 = (Map.Entry) c1918d.next();
                        InterfaceC1054u interfaceC1054u2 = (InterfaceC1054u) entry2.getKey();
                        C1056w c1056w2 = (C1056w) entry2.getValue();
                        while (c1056w2.f3669a.compareTo(this.f3674d) < 0 && !this.f3678h && this.f3673c.f6556f.containsKey(interfaceC1054u2)) {
                            this.f3679i.add(c1056w2.f3669a);
                            C1045l c1045l2 = EnumC1047n.Companion;
                            EnumC1048o enumC1048o5 = c1056w2.f3669a;
                            c1045l2.getClass();
                            EnumC1047n m2237b = C1045l.m2237b(enumC1048o5);
                            if (m2237b == null) {
                                throw new IllegalStateException("no event up from " + c1056w2.f3669a);
                            }
                            c1056w2.m2240a(interfaceC1055v, m2237b);
                            this.f3679i.remove(r4.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
    }
}
