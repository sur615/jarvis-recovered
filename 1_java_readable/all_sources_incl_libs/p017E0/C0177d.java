package p017E0;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p004B.AbstractC0032b;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;

/* renamed from: E0.d */
/* loaded from: classes.dex */
public final class C0177d extends AbstractC0407d {

    /* renamed from: f */
    public final /* synthetic */ int f651f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC0032b f652g;

    public /* synthetic */ C0177d(AbstractC0032b abstractC0032b, int i) {
        this.f651f = i;
        this.f652g = abstractC0032b;
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: Q */
    public int mo215Q(View view) {
        switch (this.f651f) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f652g;
                return sideSheetBehavior.f4305l + sideSheetBehavior.f4308o;
            default:
                return super.mo215Q(view);
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: R */
    public int mo420R() {
        switch (this.f651f) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f652g;
                return bottomSheetBehavior.f4070I ? bottomSheetBehavior.f4081T : bottomSheetBehavior.f4068G;
            default:
                return super.mo420R();
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: c0 */
    public final void mo217c0(int i) {
        switch (this.f651f) {
            case 0:
                if (i == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f652g;
                    if (bottomSheetBehavior.f4072K) {
                        bottomSheetBehavior.m2565I(1);
                        break;
                    }
                }
                break;
            default:
                if (i == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f652g;
                    if (sideSheetBehavior.f4300g) {
                        sideSheetBehavior.m2631w(1);
                        break;
                    }
                }
                break;
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: d0 */
    public final void mo218d0(View view, int i, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f651f) {
            case 0:
                ((BottomSheetBehavior) this.f652g).m2575y(i3);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f652g;
                WeakReference weakReference = sideSheetBehavior.f4310q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.f4294a.mo919s0(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f4315v;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.f4294a.mo914g(i);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r0.f4294a.mo909X(r6) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        if (java.lang.Math.abs(r7 - r0.f4294a.mo900H()) < java.lang.Math.abs(r7 - r0.f4294a.mo901I())) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
    
        if (r7 > r4.f4066E) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d0, code lost:
    
        if (java.lang.Math.abs(r6.getTop() - r4.m2559C()) < java.lang.Math.abs(r6.getTop() - r4.f4066E)) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x011b, code lost:
    
        if (java.lang.Math.abs(r7 - r4.f4065D) < java.lang.Math.abs(r7 - r4.f4068G)) goto L27;
     */
    @Override // p040K2.AbstractC0407d
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo219e0(View view, float f3, float f4) {
        switch (this.f651f) {
            case 0:
                int i = 6;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f652g;
                if (f4 < 0.0f) {
                    if (!bottomSheetBehavior.f4090b) {
                        int top = view.getTop();
                        System.currentTimeMillis();
                        bottomSheetBehavior.getClass();
                        break;
                    }
                    i = 3;
                    bottomSheetBehavior.getClass();
                    bottomSheetBehavior.m2567K(view, i, true);
                    break;
                } else if (bottomSheetBehavior.f4070I && bottomSheetBehavior.m2566J(view, f4)) {
                    if (Math.abs(f3) >= Math.abs(f4) || f4 <= bottomSheetBehavior.f4094d) {
                        if (view.getTop() <= (bottomSheetBehavior.m2559C() + bottomSheetBehavior.f4081T) / 2) {
                            if (!bottomSheetBehavior.f4090b) {
                                break;
                            }
                            i = 3;
                            bottomSheetBehavior.getClass();
                            bottomSheetBehavior.m2567K(view, i, true);
                        }
                    }
                    i = 5;
                    bottomSheetBehavior.getClass();
                    bottomSheetBehavior.m2567K(view, i, true);
                } else {
                    if (f4 == 0.0f || Math.abs(f3) > Math.abs(f4)) {
                        int top2 = view.getTop();
                        if (bottomSheetBehavior.f4090b) {
                            break;
                        } else {
                            int i3 = bottomSheetBehavior.f4066E;
                            if (top2 < i3) {
                                if (top2 >= Math.abs(top2 - bottomSheetBehavior.f4068G)) {
                                    bottomSheetBehavior.getClass();
                                }
                                i = 3;
                            } else {
                                if (Math.abs(top2 - i3) < Math.abs(top2 - bottomSheetBehavior.f4068G)) {
                                    bottomSheetBehavior.getClass();
                                }
                                i = 4;
                            }
                        }
                    } else {
                        if (!bottomSheetBehavior.f4090b) {
                            int top3 = view.getTop();
                            if (Math.abs(top3 - bottomSheetBehavior.f4066E) < Math.abs(top3 - bottomSheetBehavior.f4068G)) {
                                bottomSheetBehavior.getClass();
                            }
                        }
                        i = 4;
                    }
                    bottomSheetBehavior.getClass();
                    bottomSheetBehavior.m2567K(view, i, true);
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f652g;
                int i4 = 3;
                if (!sideSheetBehavior.f4294a.mo908T(f3)) {
                    if (sideSheetBehavior.f4294a.mo916o0(view, f3)) {
                        if (!sideSheetBehavior.f4294a.mo910Z(f3, f4)) {
                            break;
                        }
                        i4 = 5;
                    } else {
                        if (f3 == 0.0f || Math.abs(f3) <= Math.abs(f4)) {
                            int left = view.getLeft();
                            break;
                        }
                        i4 = 5;
                    }
                }
                sideSheetBehavior.m2633y(view, i4, true);
                break;
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: i */
    public final int mo220i(View view, int i) {
        switch (this.f651f) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f652g;
                return AbstractC0415l.m968i(i, sideSheetBehavior.f4294a.mo903L(), sideSheetBehavior.f4294a.mo902K());
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: j */
    public final int mo221j(View view, int i) {
        switch (this.f651f) {
            case 0:
                return AbstractC0415l.m968i(i, ((BottomSheetBehavior) this.f652g).m2559C(), mo420R());
            default:
                return view.getTop();
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: q0 */
    public final boolean mo222q0(View view, int i) {
        WeakReference weakReference;
        switch (this.f651f) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f652g;
                int i3 = bottomSheetBehavior.f4073L;
                if (i3 != 1 && !bottomSheetBehavior.f4091b0) {
                    if (i3 == 3 && bottomSheetBehavior.f4087Z == i) {
                        WeakReference weakReference2 = bottomSheetBehavior.f4083V;
                        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
                        if (view2 != null && view2.canScrollVertically(-1)) {
                        }
                    }
                    System.currentTimeMillis();
                    WeakReference weakReference3 = bottomSheetBehavior.f4082U;
                    if (weakReference3 != null && weakReference3.get() == view) {
                        break;
                    }
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f652g;
                if (sideSheetBehavior.f4301h != 1 && (weakReference = sideSheetBehavior.f4309p) != null && weakReference.get() == view) {
                    break;
                }
                break;
        }
        return true;
    }
}
