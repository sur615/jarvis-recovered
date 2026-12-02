package p165t0;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.FrameLayout;
import android.widget.ListView;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import p004B.C0040j;
import p009C0.C0079a;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p055P.C0536c0;
import p070S2.AbstractC0730a;
import p127j0.C1501d;
import p161s.AbstractC2014d;
import p161s.C2012b;
import p161s.C2015e;

/* renamed from: t0.l */
/* loaded from: classes.dex */
public abstract class AbstractC2085l implements Cloneable {

    /* renamed from: l */
    public ArrayList f6967l;

    /* renamed from: m */
    public ArrayList f6968m;

    /* renamed from: n */
    public InterfaceC2083j[] f6969n;

    /* renamed from: x */
    public static final Animator[] f6954x = new Animator[0];

    /* renamed from: y */
    public static final int[] f6955y = {2, 1, 3, 4};

    /* renamed from: z */
    public static final C1501d f6956z = new C1501d(22);

    /* renamed from: A */
    public static final ThreadLocal f6953A = new ThreadLocal();

    /* renamed from: b */
    public final String f6957b = getClass().getName();

    /* renamed from: c */
    public long f6958c = -1;

    /* renamed from: d */
    public long f6959d = -1;

    /* renamed from: e */
    public TimeInterpolator f6960e = null;

    /* renamed from: f */
    public final ArrayList f6961f = new ArrayList();

    /* renamed from: g */
    public final ArrayList f6962g = new ArrayList();

    /* renamed from: h */
    public C0040j f6963h = new C0040j(13);

    /* renamed from: i */
    public C0040j f6964i = new C0040j(13);

    /* renamed from: j */
    public C2074a f6965j = null;

    /* renamed from: k */
    public final int[] f6966k = f6955y;

    /* renamed from: o */
    public final ArrayList f6970o = new ArrayList();

    /* renamed from: p */
    public Animator[] f6971p = f6954x;

    /* renamed from: q */
    public int f6972q = 0;

    /* renamed from: r */
    public boolean f6973r = false;

    /* renamed from: s */
    public boolean f6974s = false;

    /* renamed from: t */
    public AbstractC2085l f6975t = null;

    /* renamed from: u */
    public ArrayList f6976u = null;

    /* renamed from: v */
    public ArrayList f6977v = new ArrayList();

    /* renamed from: w */
    public C1501d f6978w = f6956z;

    /* renamed from: b */
    public static void m4371b(C0040j c0040j, View view, C2093t c2093t) {
        ((C2012b) c0040j.f117b).put(view, c2093t);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) c0040j.f118c;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        String m1152k = AbstractC0510E.m1152k(view);
        if (m1152k != null) {
            C2012b c2012b = (C2012b) c0040j.f120e;
            if (c2012b.containsKey(m1152k)) {
                c2012b.put(m1152k, null);
            } else {
                c2012b.put(m1152k, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C2015e c2015e = (C2015e) c0040j.f119d;
                if (c2015e.f6742b) {
                    c2015e.m4241b();
                }
                if (AbstractC2014d.m4239b(c2015e.f6743c, c2015e.f6745e, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c2015e.m4244e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) c2015e.m4242c(itemIdAtPosition, null);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    c2015e.m4244e(itemIdAtPosition, null);
                }
            }
        }
    }

    /* renamed from: p */
    public static C2012b m4372p() {
        ThreadLocal threadLocal = f6953A;
        C2012b c2012b = (C2012b) threadLocal.get();
        if (c2012b != null) {
            return c2012b;
        }
        C2012b c2012b2 = new C2012b();
        threadLocal.set(c2012b2);
        return c2012b2;
    }

    /* renamed from: u */
    public static boolean m4373u(C2093t c2093t, C2093t c2093t2, String str) {
        Object obj = c2093t.f6989a.get(str);
        Object obj2 = c2093t2.f6989a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* renamed from: A */
    public void mo4343A(long j) {
        this.f6959d = j;
    }

    /* renamed from: B */
    public void mo4344B(AbstractC0730a abstractC0730a) {
    }

    /* renamed from: C */
    public void mo4345C(TimeInterpolator timeInterpolator) {
        this.f6960e = timeInterpolator;
    }

    /* renamed from: D */
    public void mo4346D(C1501d c1501d) {
        if (c1501d == null) {
            this.f6978w = f6956z;
        } else {
            this.f6978w = c1501d;
        }
    }

    /* renamed from: E */
    public void mo4347E() {
    }

    /* renamed from: F */
    public void mo4348F(long j) {
        this.f6958c = j;
    }

    /* renamed from: G */
    public final void m4374G() {
        if (this.f6972q == 0) {
            m4384v(this, InterfaceC2084k.f6948a);
            this.f6974s = false;
        }
        this.f6972q++;
    }

    /* renamed from: H */
    public String mo4349H(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f6959d != -1) {
            sb.append("dur(");
            sb.append(this.f6959d);
            sb.append(") ");
        }
        if (this.f6958c != -1) {
            sb.append("dly(");
            sb.append(this.f6958c);
            sb.append(") ");
        }
        if (this.f6960e != null) {
            sb.append("interp(");
            sb.append(this.f6960e);
            sb.append(") ");
        }
        ArrayList arrayList = this.f6961f;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6962g;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i3));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m4375a(InterfaceC2083j interfaceC2083j) {
        if (this.f6976u == null) {
            this.f6976u = new ArrayList();
        }
        this.f6976u.add(interfaceC2083j);
    }

    /* renamed from: c */
    public void mo4351c() {
        ArrayList arrayList = this.f6970o;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6971p);
        this.f6971p = f6954x;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.f6971p = animatorArr;
        m4384v(this, InterfaceC2084k.f6950c);
    }

    /* renamed from: d */
    public abstract void mo4352d(C2093t c2093t);

    /* renamed from: e */
    public final void m4376e(View view, boolean z2) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            C2093t c2093t = new C2093t(view);
            if (z2) {
                mo4354g(c2093t);
            } else {
                mo4352d(c2093t);
            }
            c2093t.f6991c.add(this);
            mo4353f(c2093t);
            if (z2) {
                m4371b(this.f6963h, view, c2093t);
            } else {
                m4371b(this.f6964i, view, c2093t);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m4376e(viewGroup.getChildAt(i), z2);
            }
        }
    }

    /* renamed from: f */
    public void mo4353f(C2093t c2093t) {
    }

    /* renamed from: g */
    public abstract void mo4354g(C2093t c2093t);

    /* renamed from: h */
    public final void m4377h(FrameLayout frameLayout, boolean z2) {
        m4378i(z2);
        ArrayList arrayList = this.f6961f;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6962g;
        if (size <= 0 && arrayList2.size() <= 0) {
            m4376e(frameLayout, z2);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View findViewById = frameLayout.findViewById(((Integer) arrayList.get(i)).intValue());
            if (findViewById != null) {
                C2093t c2093t = new C2093t(findViewById);
                if (z2) {
                    mo4354g(c2093t);
                } else {
                    mo4352d(c2093t);
                }
                c2093t.f6991c.add(this);
                mo4353f(c2093t);
                if (z2) {
                    m4371b(this.f6963h, findViewById, c2093t);
                } else {
                    m4371b(this.f6964i, findViewById, c2093t);
                }
            }
        }
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            View view = (View) arrayList2.get(i3);
            C2093t c2093t2 = new C2093t(view);
            if (z2) {
                mo4354g(c2093t2);
            } else {
                mo4352d(c2093t2);
            }
            c2093t2.f6991c.add(this);
            mo4353f(c2093t2);
            if (z2) {
                m4371b(this.f6963h, view, c2093t2);
            } else {
                m4371b(this.f6964i, view, c2093t2);
            }
        }
    }

    /* renamed from: i */
    public final void m4378i(boolean z2) {
        if (z2) {
            ((C2012b) this.f6963h.f117b).clear();
            ((SparseArray) this.f6963h.f118c).clear();
            ((C2015e) this.f6963h.f119d).m4240a();
        } else {
            ((C2012b) this.f6964i.f117b).clear();
            ((SparseArray) this.f6964i.f118c).clear();
            ((C2015e) this.f6964i.f119d).m4240a();
        }
    }

    @Override // 
    /* renamed from: j */
    public AbstractC2085l clone() {
        try {
            AbstractC2085l abstractC2085l = (AbstractC2085l) super.clone();
            abstractC2085l.f6977v = new ArrayList();
            abstractC2085l.f6963h = new C0040j(13);
            abstractC2085l.f6964i = new C0040j(13);
            abstractC2085l.f6967l = null;
            abstractC2085l.f6968m = null;
            abstractC2085l.f6975t = this;
            abstractC2085l.f6976u = null;
            return abstractC2085l;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: k */
    public Animator mo4362k(FrameLayout frameLayout, C2093t c2093t, C2093t c2093t2) {
        return null;
    }

    /* renamed from: l */
    public void mo4356l(FrameLayout frameLayout, C0040j c0040j, C0040j c0040j2, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        View view;
        C2093t c2093t;
        Animator animator;
        C2093t c2093t2;
        C2012b m4372p = m4372p();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        m4381o().getClass();
        int i3 = 0;
        while (i3 < size) {
            C2093t c2093t3 = (C2093t) arrayList.get(i3);
            C2093t c2093t4 = (C2093t) arrayList2.get(i3);
            if (c2093t3 != null && !c2093t3.f6991c.contains(this)) {
                c2093t3 = null;
            }
            if (c2093t4 != null && !c2093t4.f6991c.contains(this)) {
                c2093t4 = null;
            }
            if ((c2093t3 != null || c2093t4 != null) && (c2093t3 == null || c2093t4 == null || mo4369s(c2093t3, c2093t4))) {
                Animator mo4362k = mo4362k(frameLayout, c2093t3, c2093t4);
                if (mo4362k != null) {
                    String str = this.f6957b;
                    if (c2093t4 != null) {
                        String[] mo4363q = mo4363q();
                        view = c2093t4.f6990b;
                        if (mo4363q != null && mo4363q.length > 0) {
                            c2093t2 = new C2093t(view);
                            C2093t c2093t5 = (C2093t) ((C2012b) c0040j2.f117b).getOrDefault(view, null);
                            i = size;
                            if (c2093t5 != null) {
                                int i4 = 0;
                                while (i4 < mo4363q.length) {
                                    HashMap hashMap = c2093t2.f6989a;
                                    String str2 = mo4363q[i4];
                                    hashMap.put(str2, c2093t5.f6989a.get(str2));
                                    i4++;
                                    mo4363q = mo4363q;
                                }
                            }
                            int i5 = m4372p.f6769d;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= i5) {
                                    animator = mo4362k;
                                    break;
                                }
                                C2082i c2082i = (C2082i) m4372p.getOrDefault((Animator) m4372p.m4256h(i6), null);
                                if (c2082i.f6944c != null && c2082i.f6942a == view && c2082i.f6943b.equals(str) && c2082i.f6944c.equals(c2093t2)) {
                                    animator = null;
                                    break;
                                }
                                i6++;
                            }
                        } else {
                            i = size;
                            animator = mo4362k;
                            c2093t2 = null;
                        }
                        mo4362k = animator;
                        c2093t = c2093t2;
                    } else {
                        i = size;
                        view = c2093t3.f6990b;
                        c2093t = null;
                    }
                    if (mo4362k != null) {
                        WindowId windowId = frameLayout.getWindowId();
                        C2082i c2082i2 = new C2082i();
                        c2082i2.f6942a = view;
                        c2082i2.f6943b = str;
                        c2082i2.f6944c = c2093t;
                        c2082i2.f6945d = windowId;
                        c2082i2.f6946e = this;
                        c2082i2.f6947f = mo4362k;
                        m4372p.put(mo4362k, c2082i2);
                        this.f6977v.add(mo4362k);
                    }
                    i3++;
                    size = i;
                }
            }
            i = size;
            i3++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                C2082i c2082i3 = (C2082i) m4372p.getOrDefault((Animator) this.f6977v.get(sparseIntArray.keyAt(i7)), null);
                c2082i3.f6947f.setStartDelay(c2082i3.f6947f.getStartDelay() + (sparseIntArray.valueAt(i7) - Long.MAX_VALUE));
            }
        }
    }

    /* renamed from: m */
    public final void m4379m() {
        int i = this.f6972q - 1;
        this.f6972q = i;
        if (i == 0) {
            m4384v(this, InterfaceC2084k.f6949b);
            for (int i3 = 0; i3 < ((C2015e) this.f6963h.f119d).m4245f(); i3++) {
                View view = (View) ((C2015e) this.f6963h.f119d).m4246g(i3);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i4 = 0; i4 < ((C2015e) this.f6964i.f119d).m4245f(); i4++) {
                View view2 = (View) ((C2015e) this.f6964i.f119d).m4246g(i4);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f6974s = true;
        }
    }

    /* renamed from: n */
    public final C2093t m4380n(View view, boolean z2) {
        C2074a c2074a = this.f6965j;
        if (c2074a != null) {
            return c2074a.m4380n(view, z2);
        }
        ArrayList arrayList = z2 ? this.f6967l : this.f6968m;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            C2093t c2093t = (C2093t) arrayList.get(i);
            if (c2093t == null) {
                return null;
            }
            if (c2093t.f6990b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (C2093t) (z2 ? this.f6968m : this.f6967l).get(i);
        }
        return null;
    }

    /* renamed from: o */
    public final AbstractC2085l m4381o() {
        C2074a c2074a = this.f6965j;
        return c2074a != null ? c2074a.m4381o() : this;
    }

    /* renamed from: q */
    public String[] mo4363q() {
        return null;
    }

    /* renamed from: r */
    public final C2093t m4382r(View view, boolean z2) {
        C2074a c2074a = this.f6965j;
        if (c2074a != null) {
            return c2074a.m4382r(view, z2);
        }
        return (C2093t) ((C2012b) (z2 ? this.f6963h : this.f6964i).f117b).getOrDefault(view, null);
    }

    /* renamed from: s */
    public boolean mo4369s(C2093t c2093t, C2093t c2093t2) {
        if (c2093t == null || c2093t2 == null) {
            return false;
        }
        String[] mo4363q = mo4363q();
        if (mo4363q == null) {
            Iterator it = c2093t.f6989a.keySet().iterator();
            while (it.hasNext()) {
                if (m4373u(c2093t, c2093t2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : mo4363q) {
            if (!m4373u(c2093t, c2093t2, str)) {
            }
        }
        return false;
        return true;
    }

    /* renamed from: t */
    public final boolean m4383t(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f6961f;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6962g;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return mo4349H(GeminiConstants.RELEASE_API_KEY);
    }

    /* renamed from: v */
    public final void m4384v(AbstractC2085l abstractC2085l, InterfaceC2084k interfaceC2084k) {
        AbstractC2085l abstractC2085l2 = this.f6975t;
        if (abstractC2085l2 != null) {
            abstractC2085l2.m4384v(abstractC2085l, interfaceC2084k);
        }
        ArrayList arrayList = this.f6976u;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f6976u.size();
        InterfaceC2083j[] interfaceC2083jArr = this.f6969n;
        if (interfaceC2083jArr == null) {
            interfaceC2083jArr = new InterfaceC2083j[size];
        }
        this.f6969n = null;
        InterfaceC2083j[] interfaceC2083jArr2 = (InterfaceC2083j[]) this.f6976u.toArray(interfaceC2083jArr);
        for (int i = 0; i < size; i++) {
            interfaceC2084k.mo362a(interfaceC2083jArr2[i], abstractC2085l);
            interfaceC2083jArr2[i] = null;
        }
        this.f6969n = interfaceC2083jArr2;
    }

    /* renamed from: w */
    public void mo4357w(ViewGroup viewGroup) {
        if (this.f6974s) {
            return;
        }
        ArrayList arrayList = this.f6970o;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6971p);
        this.f6971p = f6954x;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.f6971p = animatorArr;
        m4384v(this, InterfaceC2084k.f6951d);
        this.f6973r = true;
    }

    /* renamed from: x */
    public AbstractC2085l mo4358x(InterfaceC2083j interfaceC2083j) {
        AbstractC2085l abstractC2085l;
        ArrayList arrayList = this.f6976u;
        if (arrayList == null) {
            return this;
        }
        if (!arrayList.remove(interfaceC2083j) && (abstractC2085l = this.f6975t) != null) {
            abstractC2085l.mo4358x(interfaceC2083j);
        }
        if (this.f6976u.size() == 0) {
            this.f6976u = null;
        }
        return this;
    }

    /* renamed from: y */
    public void mo4359y(FrameLayout frameLayout) {
        if (this.f6973r) {
            if (!this.f6974s) {
                ArrayList arrayList = this.f6970o;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6971p);
                this.f6971p = f6954x;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.f6971p = animatorArr;
                m4384v(this, InterfaceC2084k.f6952e);
            }
            this.f6973r = false;
        }
    }

    /* renamed from: z */
    public void mo4360z() {
        m4374G();
        C2012b m4372p = m4372p();
        Iterator it = this.f6977v.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (m4372p.containsKey(animator)) {
                m4374G();
                if (animator != null) {
                    animator.addListener(new C0536c0(this, m4372p));
                    long j = this.f6959d;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j3 = this.f6958c;
                    if (j3 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j3);
                    }
                    TimeInterpolator timeInterpolator = this.f6960e;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new C0079a(7, this));
                    animator.start();
                }
            }
        }
        this.f6977v.clear();
        m4379m();
    }
}
