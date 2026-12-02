package p135l0;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import p055P.C0559o;

/* renamed from: l0.L */
/* loaded from: classes.dex */
public final class C1586L {

    /* renamed from: a */
    public final /* synthetic */ RecyclerView f5662a;

    public /* synthetic */ C1586L(RecyclerView recyclerView) {
        this.f5662a = recyclerView;
    }

    /* renamed from: a */
    public void m3544a(C1600a c1600a) {
        int i = c1600a.f5701a;
        RecyclerView recyclerView = this.f5662a;
        if (i == 1) {
            recyclerView.f3767o.mo2260Y(c1600a.f5702b, c1600a.f5704d);
            return;
        }
        if (i == 2) {
            recyclerView.f3767o.mo2263b0(c1600a.f5702b, c1600a.f5704d);
        } else if (i == 4) {
            recyclerView.f3767o.mo2264c0(c1600a.f5702b, c1600a.f5704d);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.f3767o.mo2262a0(c1600a.f5702b, c1600a.f5704d);
        }
    }

    /* renamed from: b */
    public AbstractC1623l0 m3545b(int i) {
        RecyclerView recyclerView = this.f5662a;
        int m3663h = recyclerView.f3751g.m3663h();
        int i3 = 0;
        AbstractC1623l0 abstractC1623l0 = null;
        while (true) {
            if (i3 >= m3663h) {
                break;
            }
            AbstractC1623l0 m2332L = RecyclerView.m2332L(recyclerView.f3751g.m3662g(i3));
            if (m2332L != null && !m2332L.m3679i() && m2332L.f5801c == i) {
                if (!recyclerView.f3751g.f5755c.contains(m2332L.f5799a)) {
                    abstractC1623l0 = m2332L;
                    break;
                }
                abstractC1623l0 = m2332L;
            }
            i3++;
        }
        if (abstractC1623l0 == null) {
            return null;
        }
        if (!recyclerView.f3751g.f5755c.contains(abstractC1623l0.f5799a)) {
            return abstractC1623l0;
        }
        if (RecyclerView.f3708B0) {
            Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
        }
        return null;
    }

    /* renamed from: c */
    public void m3546c(int i, int i3, Object obj) {
        int i4;
        int i5;
        RecyclerView recyclerView = this.f5662a;
        int m3663h = recyclerView.f3751g.m3663h();
        int i6 = i3 + i;
        for (int i7 = 0; i7 < m3663h; i7++) {
            View m3662g = recyclerView.f3751g.m3662g(i7);
            AbstractC1623l0 m2332L = RecyclerView.m2332L(m3662g);
            if (m2332L != null && !m2332L.m3686p() && (i5 = m2332L.f5801c) >= i && i5 < i6) {
                m2332L.m3671a(2);
                if (obj == null) {
                    m2332L.m3671a(1024);
                } else if ((1024 & m2332L.f5808j) == 0) {
                    if (m2332L.f5809k == null) {
                        ArrayList arrayList = new ArrayList();
                        m2332L.f5809k = arrayList;
                        m2332L.f5810l = Collections.unmodifiableList(arrayList);
                    }
                    m2332L.f5809k.add(obj);
                }
                ((C1596W) m3662g.getLayoutParams()).f5695c = true;
            }
        }
        C1603b0 c1603b0 = recyclerView.f3745d;
        ArrayList arrayList2 = c1603b0.f5716c;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) arrayList2.get(size);
            if (abstractC1623l0 != null && (i4 = abstractC1623l0.f5801c) >= i && i4 < i6) {
                abstractC1623l0.m3671a(2);
                c1603b0.m3627g(size);
            }
        }
        recyclerView.f3762l0 = true;
    }

    /* renamed from: d */
    public void m3547d(int i, int i3) {
        RecyclerView recyclerView = this.f5662a;
        int m3663h = recyclerView.f3751g.m3663h();
        for (int i4 = 0; i4 < m3663h; i4++) {
            AbstractC1623l0 m2332L = RecyclerView.m2332L(recyclerView.f3751g.m3662g(i4));
            if (m2332L != null && !m2332L.m3686p() && m2332L.f5801c >= i) {
                if (RecyclerView.f3708B0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert attached child " + i4 + " holder " + m2332L + " now at position " + (m2332L.f5801c + i3));
                }
                m2332L.m3683m(i3, false);
                recyclerView.f3754h0.f5763f = true;
            }
        }
        ArrayList arrayList = recyclerView.f3745d.f5716c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) arrayList.get(i5);
            if (abstractC1623l0 != null && abstractC1623l0.f5801c >= i) {
                if (RecyclerView.f3708B0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert cached " + i5 + " holder " + abstractC1623l0 + " now at position " + (abstractC1623l0.f5801c + i3));
                }
                abstractC1623l0.m3683m(i3, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f3760k0 = true;
    }

    /* renamed from: e */
    public void m3548e(int i, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        RecyclerView recyclerView = this.f5662a;
        int m3663h = recyclerView.f3751g.m3663h();
        if (i < i3) {
            i5 = i;
            i4 = i3;
            i6 = -1;
        } else {
            i4 = i;
            i5 = i3;
            i6 = 1;
        }
        boolean z2 = false;
        for (int i12 = 0; i12 < m3663h; i12++) {
            AbstractC1623l0 m2332L = RecyclerView.m2332L(recyclerView.f3751g.m3662g(i12));
            if (m2332L != null && (i11 = m2332L.f5801c) >= i5 && i11 <= i4) {
                if (RecyclerView.f3708B0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove attached child " + i12 + " holder " + m2332L);
                }
                if (m2332L.f5801c == i) {
                    m2332L.m3683m(i3 - i, false);
                } else {
                    m2332L.m3683m(i6, false);
                }
                recyclerView.f3754h0.f5763f = true;
            }
        }
        C1603b0 c1603b0 = recyclerView.f3745d;
        c1603b0.getClass();
        if (i < i3) {
            i8 = i;
            i7 = i3;
            i9 = -1;
        } else {
            i7 = i;
            i8 = i3;
            i9 = 1;
        }
        ArrayList arrayList = c1603b0.f5716c;
        int size = arrayList.size();
        int i13 = 0;
        while (i13 < size) {
            AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) arrayList.get(i13);
            if (abstractC1623l0 != null && (i10 = abstractC1623l0.f5801c) >= i8 && i10 <= i7) {
                if (i10 == i) {
                    abstractC1623l0.m3683m(i3 - i, z2);
                } else {
                    abstractC1623l0.m3683m(i9, z2);
                }
                if (RecyclerView.f3708B0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove cached child " + i13 + " holder " + abstractC1623l0);
                }
            }
            i13++;
            z2 = false;
        }
        recyclerView.requestLayout();
        recyclerView.f3760k0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3549f(AbstractC1623l0 abstractC1623l0, C0559o c0559o, C0559o c0559o2) {
        boolean z2;
        RecyclerView recyclerView = this.f5662a;
        recyclerView.getClass();
        abstractC1623l0.m3685o(false);
        C1628o c1628o = (C1628o) recyclerView.f3729M;
        if (c0559o != null) {
            c1628o.getClass();
            int i = c0559o.f1992a;
            int i3 = c0559o2.f1992a;
            if (i != i3 || c0559o.f1993b != c0559o2.f1993b) {
                z2 = c1628o.m3689g(abstractC1623l0, i, c0559o.f1993b, i3, c0559o2.f1993b);
                if (z2) {
                    return;
                }
                recyclerView.m2360V();
                return;
            }
        }
        c1628o.m3693l(abstractC1623l0);
        abstractC1623l0.f5799a.setAlpha(0.0f);
        c1628o.f5836i.add(abstractC1623l0);
        z2 = true;
        if (z2) {
        }
    }

    /* renamed from: g */
    public void m3550g(AbstractC1623l0 abstractC1623l0, C0559o c0559o, C0559o c0559o2) {
        boolean z2;
        RecyclerView recyclerView = this.f5662a;
        recyclerView.f3745d.m3632l(abstractC1623l0);
        recyclerView.m2372h(abstractC1623l0);
        abstractC1623l0.m3685o(false);
        C1628o c1628o = (C1628o) recyclerView.f3729M;
        c1628o.getClass();
        int i = c0559o.f1992a;
        int i3 = c0559o.f1993b;
        View view = abstractC1623l0.f5799a;
        int left = c0559o2 == null ? view.getLeft() : c0559o2.f1992a;
        int top = c0559o2 == null ? view.getTop() : c0559o2.f1993b;
        if (abstractC1623l0.m3679i() || (i == left && i3 == top)) {
            c1628o.m3693l(abstractC1623l0);
            c1628o.f5835h.add(abstractC1623l0);
            z2 = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            z2 = c1628o.m3689g(abstractC1623l0, i, i3, left, top);
        }
        if (z2) {
            recyclerView.m2360V();
        }
    }

    /* renamed from: h */
    public void m3551h(int i) {
        RecyclerView recyclerView = this.f5662a;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            RecyclerView.m2332L(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }
}
