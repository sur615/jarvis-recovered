package p135l0;

import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.C1275m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p010C1.AbstractC0087a;
import p035I2.C0352a;
import p041L.AbstractC0427j;
import p055P.AbstractC0521P;
import p055P.C0531a;
import p055P.C0533b;
import p055P.C0559o;
import p070S2.AbstractC0730a;

/* renamed from: l0.b0 */
/* loaded from: classes.dex */
public final class C1603b0 {

    /* renamed from: a */
    public final ArrayList f5714a;

    /* renamed from: b */
    public ArrayList f5715b;

    /* renamed from: c */
    public final ArrayList f5716c;

    /* renamed from: d */
    public final List f5717d;

    /* renamed from: e */
    public int f5718e;

    /* renamed from: f */
    public int f5719f;

    /* renamed from: g */
    public C1601a0 f5720g;

    /* renamed from: h */
    public final /* synthetic */ RecyclerView f5721h;

    public C1603b0(RecyclerView recyclerView) {
        this.f5721h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f5714a = arrayList;
        this.f5715b = null;
        this.f5716c = new ArrayList();
        this.f5717d = Collections.unmodifiableList(arrayList);
        this.f5718e = 2;
        this.f5719f = 2;
    }

    /* renamed from: a */
    public final void m3621a(AbstractC1623l0 abstractC1623l0, boolean z2) {
        RecyclerView.m2339l(abstractC1623l0);
        RecyclerView recyclerView = this.f5721h;
        C1627n0 c1627n0 = recyclerView.f3768o0;
        View view = abstractC1623l0.f5799a;
        if (c1627n0 != null) {
            C1625m0 c1625m0 = c1627n0.f5832e;
            AbstractC0521P.m1224l(view, c1625m0 != null ? (C0533b) c1625m0.f5825e.remove(view) : null);
        }
        if (z2) {
            ArrayList arrayList = recyclerView.f3769p;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
            if (recyclerView.f3754h0 != null) {
                recyclerView.f3753h.m469N(abstractC1623l0);
            }
            if (RecyclerView.f3708B0) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + abstractC1623l0);
            }
        }
        abstractC1623l0.f5817s = null;
        abstractC1623l0.f5816r = null;
        C1601a0 m3623c = m3623c();
        m3623c.getClass();
        int i = abstractC1623l0.f5804f;
        ArrayList arrayList2 = m3623c.m3599a(i).f5697a;
        if (((C1599Z) m3623c.f5705a.get(i)).f5698b <= arrayList2.size()) {
            AbstractC0730a.m1578e(view);
        } else {
            if (RecyclerView.f3707A0 && arrayList2.contains(abstractC1623l0)) {
                throw new IllegalArgumentException("this scrap item already exists");
            }
            abstractC1623l0.m3684n();
            arrayList2.add(abstractC1623l0);
        }
    }

    /* renamed from: b */
    public final int m3622b(int i) {
        RecyclerView recyclerView = this.f5721h;
        if (i >= 0 && i < recyclerView.f3754h0.m3667b()) {
            return !recyclerView.f3754h0.f5764g ? i : recyclerView.f3749f.m3606g(i, 0);
        }
        StringBuilder m245r = AbstractC0087a.m245r(i, "invalid position ", ". State item count is ");
        m245r.append(recyclerView.f3754h0.m3667b());
        m245r.append(recyclerView.m2342B());
        throw new IndexOutOfBoundsException(m245r.toString());
    }

    /* renamed from: c */
    public final C1601a0 m3623c() {
        if (this.f5720g == null) {
            C1601a0 c1601a0 = new C1601a0();
            c1601a0.f5705a = new SparseArray();
            c1601a0.f5706b = 0;
            c1601a0.f5707c = Collections.newSetFromMap(new IdentityHashMap());
            this.f5720g = c1601a0;
            m3624d();
        }
        return this.f5720g;
    }

    /* renamed from: d */
    public final void m3624d() {
        RecyclerView recyclerView;
        AbstractC1587M abstractC1587M;
        C1601a0 c1601a0 = this.f5720g;
        if (c1601a0 == null || (abstractC1587M = (recyclerView = this.f5721h).f3765n) == null || !recyclerView.f3777t) {
            return;
        }
        c1601a0.f5707c.add(abstractC1587M);
    }

    /* renamed from: e */
    public final void m3625e(AbstractC1587M abstractC1587M, boolean z2) {
        C1601a0 c1601a0 = this.f5720g;
        if (c1601a0 == null) {
            return;
        }
        Set set = c1601a0.f5707c;
        set.remove(abstractC1587M);
        if (set.size() != 0 || z2) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = c1601a0.f5705a;
            if (i >= sparseArray.size()) {
                return;
            }
            ArrayList arrayList = ((C1599Z) sparseArray.get(sparseArray.keyAt(i))).f5697a;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                AbstractC0730a.m1578e(((AbstractC1623l0) arrayList.get(i3)).f5799a);
            }
            i++;
        }
    }

    /* renamed from: f */
    public final void m3626f() {
        ArrayList arrayList = this.f5716c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m3627g(size);
        }
        arrayList.clear();
        if (RecyclerView.f3713G0) {
            C1275m c1275m = this.f5721h.f3752g0;
            int[] iArr = (int[]) c1275m.f4547d;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            c1275m.f4546c = 0;
        }
    }

    /* renamed from: g */
    public final void m3627g(int i) {
        if (RecyclerView.f3708B0) {
            Log.d("RecyclerView", "Recycling cached view at index " + i);
        }
        ArrayList arrayList = this.f5716c;
        AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) arrayList.get(i);
        if (RecyclerView.f3708B0) {
            Log.d("RecyclerView", "CachedViewHolder to be recycled: " + abstractC1623l0);
        }
        m3621a(abstractC1623l0, true);
        arrayList.remove(i);
    }

    /* renamed from: h */
    public final void m3628h(View view) {
        AbstractC1623l0 m2332L = RecyclerView.m2332L(view);
        boolean m3681k = m2332L.m3681k();
        RecyclerView recyclerView = this.f5721h;
        if (m3681k) {
            recyclerView.removeDetachedView(view, false);
        }
        if (m2332L.m3680j()) {
            m2332L.f5812n.m3632l(m2332L);
        } else if (m2332L.m3687q()) {
            m2332L.f5808j &= -33;
        }
        m3629i(m2332L);
        if (recyclerView.f3729M == null || m2332L.m3678h()) {
            return;
        }
        recyclerView.f3729M.mo3560d(m2332L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ba, code lost:
    
        r5 = r5 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3629i(AbstractC1623l0 abstractC1623l0) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean m3680j = abstractC1623l0.m3680j();
        boolean z5 = true;
        RecyclerView recyclerView = this.f5721h;
        View view = abstractC1623l0.f5799a;
        if (m3680j || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(abstractC1623l0.m3680j());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.m2342B());
            throw new IllegalArgumentException(sb.toString());
        }
        if (abstractC1623l0.m3681k()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(abstractC1623l0);
            throw new IllegalArgumentException(AbstractC0087a.m239l(recyclerView, sb2));
        }
        if (abstractC1623l0.m3686p()) {
            throw new IllegalArgumentException(AbstractC0087a.m239l(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
        if ((abstractC1623l0.f5808j & 16) == 0) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            if (view.hasTransientState()) {
                z2 = true;
                AbstractC1587M abstractC1587M = recyclerView.f3765n;
                z3 = RecyclerView.f3707A0;
                ArrayList arrayList = this.f5716c;
                if (!z3 && arrayList.contains(abstractC1623l0)) {
                    StringBuilder sb3 = new StringBuilder("cached view received recycle internal? ");
                    sb3.append(abstractC1623l0);
                    throw new IllegalArgumentException(AbstractC0087a.m239l(recyclerView, sb3));
                }
                if (abstractC1623l0.m3678h()) {
                    if (RecyclerView.f3708B0) {
                        Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + recyclerView.m2342B());
                    }
                    z5 = false;
                } else {
                    if (this.f5719f <= 0 || abstractC1623l0.m3674d(526)) {
                        z4 = false;
                    } else {
                        int size = arrayList.size();
                        if (size >= this.f5719f && size > 0) {
                            m3627g(0);
                            size--;
                        }
                        if (RecyclerView.f3713G0 && size > 0) {
                            C1275m c1275m = recyclerView.f3752g0;
                            int i = abstractC1623l0.f5801c;
                            if (((int[]) c1275m.f4547d) != null) {
                                int i3 = c1275m.f4546c * 2;
                                for (int i4 = 0; i4 < i3; i4 += 2) {
                                    if (((int[]) c1275m.f4547d)[i4] == i) {
                                        break;
                                    }
                                }
                            }
                            int i5 = size - 1;
                            loop1: while (i5 >= 0) {
                                int i6 = ((AbstractC1623l0) arrayList.get(i5)).f5801c;
                                C1275m c1275m2 = recyclerView.f3752g0;
                                if (((int[]) c1275m2.f4547d) == null) {
                                    break;
                                }
                                int i7 = c1275m2.f4546c * 2;
                                for (int i8 = 0; i8 < i7; i8 += 2) {
                                    if (((int[]) c1275m2.f4547d)[i8] == i6) {
                                        break;
                                    }
                                }
                                break loop1;
                            }
                            size = i5 + 1;
                        }
                        arrayList.add(size, abstractC1623l0);
                        z4 = true;
                    }
                    if (z4) {
                        z5 = false;
                    } else {
                        m3621a(abstractC1623l0, true);
                    }
                    r1 = z4;
                }
                recyclerView.f3753h.m469N(abstractC1623l0);
                if (r1 && !z5 && z2) {
                    AbstractC0730a.m1578e(view);
                    abstractC1623l0.f5817s = null;
                    abstractC1623l0.f5816r = null;
                    return;
                }
                return;
            }
        }
        z2 = false;
        AbstractC1587M abstractC1587M2 = recyclerView.f3765n;
        z3 = RecyclerView.f3707A0;
        ArrayList arrayList2 = this.f5716c;
        if (!z3) {
        }
        if (abstractC1623l0.m3678h()) {
        }
        recyclerView.f3753h.m469N(abstractC1623l0);
        if (r1) {
        }
    }

    /* renamed from: j */
    public final void m3630j(View view) {
        AbstractC1591Q abstractC1591Q;
        AbstractC1623l0 m2332L = RecyclerView.m2332L(view);
        boolean m3674d = m2332L.m3674d(12);
        RecyclerView recyclerView = this.f5721h;
        if (!m3674d && m2332L.m3682l() && (abstractC1591Q = recyclerView.f3729M) != null) {
            C1628o c1628o = (C1628o) abstractC1591Q;
            if (m2332L.m3673c().isEmpty() && c1628o.f5834g && !m2332L.m3677g()) {
                if (this.f5715b == null) {
                    this.f5715b = new ArrayList();
                }
                m2332L.f5812n = this;
                m2332L.f5813o = true;
                this.f5715b.add(m2332L);
                return;
            }
        }
        if (m2332L.m3677g() && !m2332L.m3679i() && !recyclerView.f3765n.f5664b) {
            throw new IllegalArgumentException(AbstractC0087a.m239l(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        m2332L.f5812n = this;
        m2332L.f5813o = false;
        this.f5714a.add(m2332L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x0463, code lost:
    
        if (r11.m3677g() == false) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x04ac, code lost:
    
        if ((r9 + r12) >= r27) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01f5, code lost:
    
        if (r11.f5804f != 0) goto L119;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013a  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC1623l0 m3631k(int i, long j) {
        boolean z2;
        AbstractC1623l0 abstractC1623l0;
        boolean z3;
        boolean z4;
        ViewGroup.LayoutParams layoutParams;
        C1596W c1596w;
        RecyclerView m2331G;
        AbstractC1623l0 abstractC1623l02;
        AbstractC1623l0 abstractC1623l03;
        View view;
        int m722b;
        boolean z5;
        int size;
        int m3606g;
        RecyclerView recyclerView = this.f5721h;
        if (i < 0 || i >= recyclerView.f3754h0.m3667b()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + recyclerView.f3754h0.m3667b() + recyclerView.m2342B());
        }
        C1615h0 c1615h0 = recyclerView.f3754h0;
        boolean z6 = false;
        if (c1615h0.f5764g) {
            ArrayList arrayList = this.f5715b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        abstractC1623l0 = (AbstractC1623l0) this.f5715b.get(i3);
                        if (!abstractC1623l0.m3687q() && abstractC1623l0.m3672b() == i) {
                            abstractC1623l0.m3671a(32);
                            break;
                        }
                        i3++;
                    } else if (recyclerView.f3765n.f5664b && (m3606g = recyclerView.f3749f.m3606g(i, 0)) > 0 && m3606g < recyclerView.f3765n.mo2621a()) {
                        long mo2622b = recyclerView.f3765n.mo2622b(m3606g);
                        for (int i4 = 0; i4 < size; i4++) {
                            AbstractC1623l0 abstractC1623l04 = (AbstractC1623l0) this.f5715b.get(i4);
                            if (!abstractC1623l04.m3687q() && abstractC1623l04.f5803e == mo2622b) {
                                abstractC1623l04.m3671a(32);
                                abstractC1623l0 = abstractC1623l04;
                                break;
                            }
                        }
                    }
                }
                z2 = abstractC1623l0 == null;
            }
            abstractC1623l0 = null;
            if (abstractC1623l0 == null) {
            }
        } else {
            z2 = false;
            abstractC1623l0 = null;
        }
        ArrayList arrayList2 = this.f5716c;
        ArrayList arrayList3 = this.f5714a;
        if (abstractC1623l0 == null) {
            int size2 = arrayList3.size();
            for (int i5 = 0; i5 < size2; i5++) {
                AbstractC1623l0 abstractC1623l05 = (AbstractC1623l0) arrayList3.get(i5);
                if (!abstractC1623l05.m3687q() && abstractC1623l05.m3672b() == i && !abstractC1623l05.m3677g() && (c1615h0.f5764g || !abstractC1623l05.m3679i())) {
                    abstractC1623l05.m3671a(32);
                    abstractC1623l0 = abstractC1623l05;
                    break;
                }
            }
            ArrayList arrayList4 = recyclerView.f3751g.f5755c;
            int size3 = arrayList4.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size3) {
                    view = null;
                    break;
                }
                view = (View) arrayList4.get(i6);
                AbstractC1623l0 m2332L = RecyclerView.m2332L(view);
                if (m2332L.m3672b() == i && !m2332L.m3677g() && !m2332L.m3679i()) {
                    break;
                }
                i6++;
            }
            if (view == null) {
                int size4 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size4) {
                        abstractC1623l0 = null;
                        break;
                    }
                    abstractC1623l0 = (AbstractC1623l0) arrayList2.get(i7);
                    if (abstractC1623l0.m3677g() || abstractC1623l0.m3672b() != i || abstractC1623l0.m3675e()) {
                        i7++;
                    } else {
                        arrayList2.remove(i7);
                        if (RecyclerView.f3708B0) {
                            Log.d("RecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + i + ") found match in cache: " + abstractC1623l0);
                        }
                    }
                }
            } else {
                AbstractC1623l0 m2332L2 = RecyclerView.m2332L(view);
                C1614h c1614h = recyclerView.f3751g;
                int indexOfChild = c1614h.f5753a.f5662a.indexOfChild(view);
                if (indexOfChild < 0) {
                    throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                }
                C0352a c0352a = c1614h.f5754b;
                if (!c0352a.m724d(indexOfChild)) {
                    throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                }
                c0352a.m721a(indexOfChild);
                c1614h.m3665j(view);
                C1614h c1614h2 = recyclerView.f3751g;
                int indexOfChild2 = c1614h2.f5753a.f5662a.indexOfChild(view);
                if (indexOfChild2 != -1) {
                    C0352a c0352a2 = c1614h2.f5754b;
                    if (!c0352a2.m724d(indexOfChild2)) {
                        m722b = indexOfChild2 - c0352a2.m722b(indexOfChild2);
                        if (m722b != -1) {
                            StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb.append(m2332L2);
                            throw new IllegalStateException(AbstractC0087a.m239l(recyclerView, sb));
                        }
                        recyclerView.f3751g.m3658c(m722b);
                        m3630j(view);
                        m2332L2.m3671a(8224);
                        abstractC1623l0 = m2332L2;
                    }
                }
                m722b = -1;
                if (m722b != -1) {
                }
            }
            if (abstractC1623l0 != null) {
                if (!abstractC1623l0.m3679i()) {
                    int i8 = abstractC1623l0.f5801c;
                    if (i8 < 0 || i8 >= recyclerView.f3765n.mo2621a()) {
                        StringBuilder sb2 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                        sb2.append(abstractC1623l0);
                        throw new IndexOutOfBoundsException(AbstractC0087a.m239l(recyclerView, sb2));
                    }
                    if (!c1615h0.f5764g) {
                        recyclerView.f3765n.getClass();
                    }
                    AbstractC1587M abstractC1587M = recyclerView.f3765n;
                    if (!abstractC1587M.f5664b || abstractC1623l0.f5803e == abstractC1587M.mo2622b(abstractC1623l0.f5801c)) {
                        z5 = true;
                    }
                    z5 = false;
                } else {
                    if (RecyclerView.f3707A0 && !c1615h0.f5764g) {
                        throw new IllegalStateException(AbstractC0087a.m239l(recyclerView, new StringBuilder("should not receive a removed view unless it is pre layout")));
                    }
                    z5 = c1615h0.f5764g;
                }
                if (z5) {
                    z2 = true;
                } else {
                    abstractC1623l0.m3671a(4);
                    if (abstractC1623l0.m3680j()) {
                        recyclerView.removeDetachedView(abstractC1623l0.f5799a, false);
                        abstractC1623l0.f5812n.m3632l(abstractC1623l0);
                    } else if (abstractC1623l0.m3687q()) {
                        abstractC1623l0.f5808j &= -33;
                    }
                    m3629i(abstractC1623l0);
                    abstractC1623l0 = null;
                }
            }
        }
        if (abstractC1623l0 == null) {
            int m3606g2 = recyclerView.f3749f.m3606g(i, 0);
            if (m3606g2 < 0 || m3606g2 >= recyclerView.f3765n.mo2621a()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + m3606g2 + ").state:" + c1615h0.m3667b() + recyclerView.m2342B());
            }
            recyclerView.f3765n.getClass();
            AbstractC1587M abstractC1587M2 = recyclerView.f3765n;
            if (abstractC1587M2.f5664b) {
                long mo2622b2 = abstractC1587M2.mo2622b(m3606g2);
                int size5 = arrayList3.size() - 1;
                while (true) {
                    if (size5 >= 0) {
                        AbstractC1623l0 abstractC1623l06 = (AbstractC1623l0) arrayList3.get(size5);
                        if (abstractC1623l06.f5803e == mo2622b2 && !abstractC1623l06.m3687q()) {
                            if (abstractC1623l06.f5804f == 0) {
                                abstractC1623l06.m3671a(32);
                                if (abstractC1623l06.m3679i() && !c1615h0.f5764g) {
                                    abstractC1623l06.f5808j = (abstractC1623l06.f5808j & (-15)) | 2;
                                }
                                abstractC1623l03 = abstractC1623l06;
                            } else {
                                arrayList3.remove(size5);
                                View view2 = abstractC1623l06.f5799a;
                                recyclerView.removeDetachedView(view2, false);
                                AbstractC1623l0 m2332L3 = RecyclerView.m2332L(view2);
                                m2332L3.f5812n = null;
                                m2332L3.f5813o = false;
                                m2332L3.f5808j &= -33;
                                m3629i(m2332L3);
                            }
                        }
                        size5--;
                    } else {
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 < 0) {
                                break;
                            }
                            abstractC1623l03 = (AbstractC1623l0) arrayList2.get(size6);
                            if (abstractC1623l03.f5803e != mo2622b2 || abstractC1623l03.m3675e()) {
                                size6--;
                            } else if (abstractC1623l03.f5804f == 0) {
                                arrayList2.remove(size6);
                            } else {
                                m3627g(size6);
                            }
                        }
                        abstractC1623l03 = null;
                    }
                }
                if (abstractC1623l03 != null) {
                    abstractC1623l03.f5801c = m3606g2;
                    abstractC1623l0 = abstractC1623l03;
                    z2 = true;
                } else {
                    abstractC1623l0 = abstractC1623l03;
                }
            }
            if (abstractC1623l0 == null) {
                if (RecyclerView.f3708B0) {
                    Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + i + ") fetching from shared pool");
                }
                C1599Z c1599z = (C1599Z) m3623c().f5705a.get(0);
                if (c1599z != null) {
                    ArrayList arrayList5 = c1599z.f5697a;
                    if (!arrayList5.isEmpty()) {
                        for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                            if (!((AbstractC1623l0) arrayList5.get(size7)).m3675e()) {
                                abstractC1623l02 = (AbstractC1623l0) arrayList5.remove(size7);
                                break;
                            }
                        }
                    }
                }
                abstractC1623l02 = null;
                if (abstractC1623l02 != null) {
                    abstractC1623l02.m3684n();
                    boolean z7 = RecyclerView.f3707A0;
                }
                abstractC1623l0 = abstractC1623l02;
            }
            if (abstractC1623l0 == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j3 = this.f5720g.m3599a(0).f5699c;
                    if (!(j3 == 0 || j3 + nanoTime < j)) {
                        return null;
                    }
                }
                AbstractC1587M abstractC1587M3 = recyclerView.f3765n;
                abstractC1587M3.getClass();
                try {
                    int i9 = AbstractC0427j.f1498a;
                    Trace.beginSection("RV CreateView");
                    abstractC1623l0 = abstractC1587M3.mo1383d(recyclerView);
                    View view3 = abstractC1623l0.f5799a;
                    if (view3.getParent() != null) {
                        throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                    }
                    abstractC1623l0.f5804f = 0;
                    Trace.endSection();
                    if (RecyclerView.f3713G0 && (m2331G = RecyclerView.m2331G(view3)) != null) {
                        abstractC1623l0.f5800b = new WeakReference(m2331G);
                    }
                    long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                    C1599Z m3599a = this.f5720g.m3599a(0);
                    long j4 = m3599a.f5699c;
                    if (j4 != 0) {
                        nanoTime2 = (nanoTime2 / 4) + ((j4 / 4) * 3);
                    }
                    m3599a.f5699c = nanoTime2;
                    if (RecyclerView.f3708B0) {
                        Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                    }
                } finally {
                    int i10 = AbstractC0427j.f1498a;
                    Trace.endSection();
                }
            }
        }
        if (z2 && !c1615h0.f5764g && abstractC1623l0.m3674d(8192)) {
            abstractC1623l0.f5808j &= -8193;
            if (c1615h0.f5767j) {
                AbstractC1591Q.m3557b(abstractC1623l0);
                AbstractC1591Q abstractC1591Q = recyclerView.f3729M;
                abstractC1623l0.m3673c();
                abstractC1591Q.getClass();
                C0559o c0559o = new C0559o();
                c0559o.m1307a(abstractC1623l0);
                recyclerView.m2362X(abstractC1623l0, c0559o);
            }
        }
        boolean z8 = c1615h0.f5764g;
        View view4 = abstractC1623l0.f5799a;
        if (!z8 || !abstractC1623l0.m3676f()) {
            if (abstractC1623l0.m3676f()) {
                if (!((abstractC1623l0.f5808j & 2) != 0)) {
                }
            }
            if (RecyclerView.f3707A0 && abstractC1623l0.m3679i()) {
                StringBuilder sb3 = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                sb3.append(abstractC1623l0);
                throw new IllegalStateException(AbstractC0087a.m239l(recyclerView, sb3));
            }
            int m3606g3 = recyclerView.f3749f.m3606g(i, 0);
            abstractC1623l0.f5817s = null;
            abstractC1623l0.f5816r = recyclerView;
            int i11 = abstractC1623l0.f5804f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                long j5 = this.f5720g.m3599a(i11).f5700d;
                if (j5 != 0) {
                }
            }
            if (abstractC1623l0.m3681k()) {
                recyclerView.attachViewToParent(view4, recyclerView.getChildCount(), view4.getLayoutParams());
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC1587M abstractC1587M4 = recyclerView.f3765n;
            abstractC1587M4.getClass();
            boolean z9 = abstractC1623l0.f5817s == null;
            if (z9) {
                abstractC1623l0.f5801c = m3606g3;
                if (abstractC1587M4.f5664b) {
                    abstractC1623l0.f5803e = abstractC1587M4.mo2622b(m3606g3);
                }
                abstractC1623l0.f5808j = (abstractC1623l0.f5808j & (-520)) | 1;
                int i12 = AbstractC0427j.f1498a;
                Trace.beginSection("RV OnBindView");
            }
            abstractC1623l0.f5817s = abstractC1587M4;
            if (RecyclerView.f3707A0) {
                if (view4.getParent() == null) {
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    if (view4.isAttachedToWindow() != abstractC1623l0.m3681k()) {
                        throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + abstractC1623l0.m3681k() + ", attached to window: " + view4.isAttachedToWindow() + ", holder: " + abstractC1623l0);
                    }
                }
                if (view4.getParent() == null) {
                    WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                    if (view4.isAttachedToWindow()) {
                        throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + abstractC1623l0);
                    }
                }
            }
            abstractC1623l0.m3673c();
            abstractC1587M4.mo1382c(abstractC1623l0, m3606g3);
            if (z9) {
                ArrayList arrayList6 = abstractC1623l0.f5809k;
                if (arrayList6 != null) {
                    arrayList6.clear();
                }
                abstractC1623l0.f5808j &= -1025;
                ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                if (layoutParams2 instanceof C1596W) {
                    ((C1596W) layoutParams2).f5695c = true;
                }
            }
            if (z3) {
                recyclerView.detachViewFromParent(view4);
            }
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            C1599Z m3599a2 = this.f5720g.m3599a(abstractC1623l0.f5804f);
            long j6 = m3599a2.f5700d;
            if (j6 != 0) {
                nanoTime4 = (nanoTime4 / 4) + ((j6 / 4) * 3);
            }
            m3599a2.f5700d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.f3719C;
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                WeakHashMap weakHashMap3 = AbstractC0521P.f1916a;
                if (view4.getImportantForAccessibility() == 0) {
                    z4 = true;
                    view4.setImportantForAccessibility(1);
                } else {
                    z4 = true;
                }
                C1627n0 c1627n0 = recyclerView.f3768o0;
                if (c1627n0 != null) {
                    C1625m0 c1625m0 = c1627n0.f5832e;
                    if (c1625m0 != null) {
                        View.AccessibilityDelegate m1215c = AbstractC0521P.m1215c(view4);
                        C0533b c0533b = m1215c == null ? null : m1215c instanceof C0531a ? ((C0531a) m1215c).f1931a : new C0533b(m1215c);
                        if (c0533b != null && c0533b != c1625m0) {
                            c1625m0.f5825e.put(view4, c0533b);
                        }
                    }
                    AbstractC0521P.m1224l(view4, c1625m0);
                }
            } else {
                z4 = true;
            }
            if (c1615h0.f5764g) {
                abstractC1623l0.f5805g = i;
            }
            z6 = z4;
            layoutParams = view4.getLayoutParams();
            if (layoutParams != null) {
                c1596w = (C1596W) recyclerView.generateDefaultLayoutParams();
                view4.setLayoutParams(c1596w);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                c1596w = (C1596W) layoutParams;
            } else {
                c1596w = (C1596W) recyclerView.generateLayoutParams(layoutParams);
                view4.setLayoutParams(c1596w);
            }
            c1596w.f5693a = abstractC1623l0;
            c1596w.f5696d = (z2 || !z6) ? false : z4;
            return abstractC1623l0;
        }
        abstractC1623l0.f5805g = i;
        z4 = true;
        layoutParams = view4.getLayoutParams();
        if (layoutParams != null) {
        }
        c1596w.f5693a = abstractC1623l0;
        c1596w.f5696d = (z2 || !z6) ? false : z4;
        return abstractC1623l0;
    }

    /* renamed from: l */
    public final void m3632l(AbstractC1623l0 abstractC1623l0) {
        if (abstractC1623l0.f5813o) {
            this.f5715b.remove(abstractC1623l0);
        } else {
            this.f5714a.remove(abstractC1623l0);
        }
        abstractC1623l0.f5812n = null;
        abstractC1623l0.f5813o = false;
        abstractC1623l0.f5808j &= -33;
    }

    /* renamed from: m */
    public final void m3633m() {
        AbstractC1595V abstractC1595V = this.f5721h.f3767o;
        this.f5719f = this.f5718e + (abstractC1595V != null ? abstractC1595V.f5687j : 0);
        ArrayList arrayList = this.f5716c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f5719f; size--) {
            m3627g(size);
        }
    }
}
