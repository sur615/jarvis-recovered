package p106d0;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.C1009J;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.EnumC1047n;
import androidx.lifecycle.EnumC1048o;
import com.jarvis.assistant.R;
import com.sun.jna.Platform;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC1559u;
import p004B.C0040j;
import p010C1.AbstractC0087a;
import p019E2.C0197c;
import p055P.AbstractC0508C;
import p055P.AbstractC0521P;
import p084X0.ViewOnAttachStateChangeListenerC0890l;
import p109e0.AbstractC1388d;
import p109e0.C1385a;
import p109e0.C1387c;
import p124i0.C1472a;
import p139m0.C1682a;
import p161s.C2022l;

/* renamed from: d0.O */
/* loaded from: classes.dex */
public final class C1343O {

    /* renamed from: a */
    public final C0197c f4890a;

    /* renamed from: b */
    public final C0040j f4891b;

    /* renamed from: c */
    public final AbstractComponentCallbacksC1369t f4892c;

    /* renamed from: d */
    public boolean f4893d = false;

    /* renamed from: e */
    public int f4894e = -1;

    public C1343O(C0197c c0197c, C0040j c0040j, AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        this.f4890a = c0197c;
        this.f4891b = c0040j;
        this.f4892c = abstractComponentCallbacksC1369t;
    }

    /* renamed from: a */
    public final void m3224a() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + abstractComponentCallbacksC1369t);
        }
        Bundle bundle = abstractComponentCallbacksC1369t.f5034c;
        abstractComponentCallbacksC1369t.f5052u.m3179L();
        abstractComponentCallbacksC1369t.f5033b = 3;
        abstractComponentCallbacksC1369t.f5016D = false;
        abstractComponentCallbacksC1369t.mo3269s();
        if (!abstractComponentCallbacksC1369t.f5016D) {
            throw new C1349V("Fragment " + abstractComponentCallbacksC1369t + " did not call through to super.onActivityCreated()");
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + abstractComponentCallbacksC1369t);
        }
        View view = abstractComponentCallbacksC1369t.f5018F;
        if (view != null) {
            Bundle bundle2 = abstractComponentCallbacksC1369t.f5034c;
            SparseArray<Parcelable> sparseArray = abstractComponentCallbacksC1369t.f5035d;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                abstractComponentCallbacksC1369t.f5035d = null;
            }
            if (abstractComponentCallbacksC1369t.f5018F != null) {
                abstractComponentCallbacksC1369t.f5027O.f4907e.m3787b(abstractComponentCallbacksC1369t.f5036e);
                abstractComponentCallbacksC1369t.f5036e = null;
            }
            abstractComponentCallbacksC1369t.f5016D = false;
            abstractComponentCallbacksC1369t.mo3264H(bundle2);
            if (!abstractComponentCallbacksC1369t.f5016D) {
                throw new C1349V("Fragment " + abstractComponentCallbacksC1369t + " did not call through to super.onViewStateRestored()");
            }
            if (abstractComponentCallbacksC1369t.f5018F != null) {
                abstractComponentCallbacksC1369t.f5027O.m3241c(EnumC1047n.ON_CREATE);
            }
        }
        abstractComponentCallbacksC1369t.f5034c = null;
        C1337I c1337i = abstractComponentCallbacksC1369t.f5052u;
        c1337i.f4826E = false;
        c1337i.f4827F = false;
        c1337i.f4833L.f4876g = false;
        c1337i.m3214t(4);
        this.f4890a.m475g(false);
    }

    /* renamed from: b */
    public final void m3225b() {
        View view;
        View view2;
        C0040j c0040j = this.f4891b;
        c0040j.getClass();
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        ViewGroup viewGroup = abstractComponentCallbacksC1369t.f5017E;
        int i = -1;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) c0040j.f119d;
            int indexOf = arrayList.indexOf(abstractComponentCallbacksC1369t);
            int i3 = indexOf - 1;
            while (true) {
                if (i3 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = (AbstractComponentCallbacksC1369t) arrayList.get(indexOf);
                        if (abstractComponentCallbacksC1369t2.f5017E == viewGroup && (view = abstractComponentCallbacksC1369t2.f5018F) != null) {
                            i = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t3 = (AbstractComponentCallbacksC1369t) arrayList.get(i3);
                    if (abstractComponentCallbacksC1369t3.f5017E == viewGroup && (view2 = abstractComponentCallbacksC1369t3.f5018F) != null) {
                        i = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i3--;
                }
            }
        }
        abstractComponentCallbacksC1369t.f5017E.addView(abstractComponentCallbacksC1369t.f5018F, i);
    }

    /* renamed from: c */
    public final void m3226c() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto ATTACHED: " + abstractComponentCallbacksC1369t);
        }
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = abstractComponentCallbacksC1369t.f5039h;
        C1343O c1343o = null;
        C0040j c0040j = this.f4891b;
        if (abstractComponentCallbacksC1369t2 != null) {
            C1343O c1343o2 = (C1343O) ((HashMap) c0040j.f117b).get(abstractComponentCallbacksC1369t2.f5037f);
            if (c1343o2 == null) {
                throw new IllegalStateException("Fragment " + abstractComponentCallbacksC1369t + " declared target fragment " + abstractComponentCallbacksC1369t.f5039h + " that does not belong to this FragmentManager!");
            }
            abstractComponentCallbacksC1369t.f5040i = abstractComponentCallbacksC1369t.f5039h.f5037f;
            abstractComponentCallbacksC1369t.f5039h = null;
            c1343o = c1343o2;
        } else {
            String str = abstractComponentCallbacksC1369t.f5040i;
            if (str != null && (c1343o = (C1343O) ((HashMap) c0040j.f117b).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(abstractComponentCallbacksC1369t);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(AbstractC0087a.m243p(sb, abstractComponentCallbacksC1369t.f5040i, " that does not belong to this FragmentManager!"));
            }
        }
        if (c1343o != null) {
            c1343o.m3234k();
        }
        C1337I c1337i = abstractComponentCallbacksC1369t.f5050s;
        abstractComponentCallbacksC1369t.f5051t = c1337i.f4854t;
        abstractComponentCallbacksC1369t.f5053v = c1337i.f4856v;
        C0197c c0197c = this.f4890a;
        c0197c.m481n(false);
        ArrayList arrayList = abstractComponentCallbacksC1369t.f5031S;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC1368s) it.next()).mo3273a();
        }
        arrayList.clear();
        abstractComponentCallbacksC1369t.f5052u.m3195b(abstractComponentCallbacksC1369t.f5051t, abstractComponentCallbacksC1369t.mo3268c(), abstractComponentCallbacksC1369t);
        abstractComponentCallbacksC1369t.f5033b = 0;
        abstractComponentCallbacksC1369t.f5016D = false;
        abstractComponentCallbacksC1369t.mo3270u(abstractComponentCallbacksC1369t.f5051t.f5061h);
        if (!abstractComponentCallbacksC1369t.f5016D) {
            throw new C1349V("Fragment " + abstractComponentCallbacksC1369t + " did not call through to super.onAttach()");
        }
        Iterator it2 = abstractComponentCallbacksC1369t.f5050s.f4847m.iterator();
        while (it2.hasNext()) {
            ((InterfaceC1341M) it2.next()).mo3165a();
        }
        C1337I c1337i2 = abstractComponentCallbacksC1369t.f5052u;
        c1337i2.f4826E = false;
        c1337i2.f4827F = false;
        c1337i2.f4833L.f4876g = false;
        c1337i2.m3214t(0);
        c0197c.m476h(false);
    }

    /* renamed from: d */
    public final int m3227d() {
        C1348U c1348u;
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (abstractComponentCallbacksC1369t.f5050s == null) {
            return abstractComponentCallbacksC1369t.f5033b;
        }
        int i = this.f4894e;
        int ordinal = abstractComponentCallbacksC1369t.f5025M.ordinal();
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        if (abstractComponentCallbacksC1369t.f5045n) {
            if (abstractComponentCallbacksC1369t.f5046o) {
                i = Math.max(this.f4894e, 2);
                View view = abstractComponentCallbacksC1369t.f5018F;
                if (view != null && view.getParent() == null) {
                    i = Math.min(i, 2);
                }
            } else {
                i = this.f4894e < 4 ? Math.min(i, abstractComponentCallbacksC1369t.f5033b) : Math.min(i, 1);
            }
        }
        if (!abstractComponentCallbacksC1369t.f5043l) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC1369t.f5017E;
        if (viewGroup != null) {
            C1357h m3257f = C1357h.m3257f(viewGroup, abstractComponentCallbacksC1369t.m3286k().m3175E());
            m3257f.getClass();
            C1348U m3261d = m3257f.m3261d(abstractComponentCallbacksC1369t);
            r6 = m3261d != null ? m3261d.f4914b : 0;
            Iterator it = m3257f.f4969c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c1348u = null;
                    break;
                }
                c1348u = (C1348U) it.next();
                if (c1348u.f4915c.equals(abstractComponentCallbacksC1369t) && !c1348u.f4918f) {
                    break;
                }
            }
            if (c1348u != null && (r6 == 0 || r6 == 1)) {
                r6 = c1348u.f4914b;
            }
        }
        if (r6 == 2) {
            i = Math.min(i, 6);
        } else if (r6 == 3) {
            i = Math.max(i, 3);
        } else if (abstractComponentCallbacksC1369t.f5044m) {
            i = abstractComponentCallbacksC1369t.m3293r() ? Math.min(i, 1) : Math.min(i, -1);
        }
        if (abstractComponentCallbacksC1369t.f5019G && abstractComponentCallbacksC1369t.f5033b < 5) {
            i = Math.min(i, 4);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + abstractComponentCallbacksC1369t);
        }
        return i;
    }

    /* renamed from: e */
    public final void m3228e() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto CREATED: " + abstractComponentCallbacksC1369t);
        }
        if (abstractComponentCallbacksC1369t.f5023K) {
            abstractComponentCallbacksC1369t.m3277M(abstractComponentCallbacksC1369t.f5034c);
            abstractComponentCallbacksC1369t.f5033b = 1;
            return;
        }
        C0197c c0197c = this.f4890a;
        c0197c.m482o(false);
        Bundle bundle = abstractComponentCallbacksC1369t.f5034c;
        abstractComponentCallbacksC1369t.f5052u.m3179L();
        abstractComponentCallbacksC1369t.f5033b = 1;
        abstractComponentCallbacksC1369t.f5016D = false;
        abstractComponentCallbacksC1369t.f5026N.m2241a(new C1682a(abstractComponentCallbacksC1369t, 2));
        abstractComponentCallbacksC1369t.f5029Q.m3787b(bundle);
        abstractComponentCallbacksC1369t.mo2608v(bundle);
        abstractComponentCallbacksC1369t.f5023K = true;
        if (abstractComponentCallbacksC1369t.f5016D) {
            abstractComponentCallbacksC1369t.f5026N.m2244d(EnumC1047n.ON_CREATE);
            c0197c.m477i(false);
        } else {
            throw new C1349V("Fragment " + abstractComponentCallbacksC1369t + " did not call through to super.onCreate()");
        }
    }

    /* renamed from: f */
    public final void m3229f() {
        String str;
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (abstractComponentCallbacksC1369t.f5045n) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC1369t);
        }
        LayoutInflater mo3272z = abstractComponentCallbacksC1369t.mo3272z(abstractComponentCallbacksC1369t.f5034c);
        ViewGroup viewGroup = abstractComponentCallbacksC1369t.f5017E;
        if (viewGroup == null) {
            int i = abstractComponentCallbacksC1369t.f5055x;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + abstractComponentCallbacksC1369t + " for a container view with no id");
                }
                viewGroup = (ViewGroup) abstractComponentCallbacksC1369t.f5050s.f4855u.mo2063H(i);
                if (viewGroup == null) {
                    if (!abstractComponentCallbacksC1369t.f5047p) {
                        try {
                            str = abstractComponentCallbacksC1369t.m3287l().getResourceName(abstractComponentCallbacksC1369t.f5055x);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(abstractComponentCallbacksC1369t.f5055x) + " (" + str + ") for fragment " + abstractComponentCallbacksC1369t);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    C1387c c1387c = AbstractC1388d.f5086a;
                    AbstractC1388d.m3305b(new C1385a(abstractComponentCallbacksC1369t, "Attempting to add fragment " + abstractComponentCallbacksC1369t + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    AbstractC1388d.m3304a(abstractComponentCallbacksC1369t).getClass();
                }
            }
        }
        abstractComponentCallbacksC1369t.f5017E = viewGroup;
        abstractComponentCallbacksC1369t.mo3265I(mo3272z, viewGroup, abstractComponentCallbacksC1369t.f5034c);
        View view = abstractComponentCallbacksC1369t.f5018F;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            abstractComponentCallbacksC1369t.f5018F.setTag(R.id.fragment_container_view_tag, abstractComponentCallbacksC1369t);
            if (viewGroup != null) {
                m3225b();
            }
            if (abstractComponentCallbacksC1369t.f5057z) {
                abstractComponentCallbacksC1369t.f5018F.setVisibility(8);
            }
            View view2 = abstractComponentCallbacksC1369t.f5018F;
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            if (view2.isAttachedToWindow()) {
                AbstractC0508C.m1141c(abstractComponentCallbacksC1369t.f5018F);
            } else {
                View view3 = abstractComponentCallbacksC1369t.f5018F;
                view3.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0890l(1, view3));
            }
            abstractComponentCallbacksC1369t.mo1377G(abstractComponentCallbacksC1369t.f5018F);
            abstractComponentCallbacksC1369t.f5052u.m3214t(2);
            this.f4890a.m487t(false);
            int visibility = abstractComponentCallbacksC1369t.f5018F.getVisibility();
            abstractComponentCallbacksC1369t.m3281f().f5010j = abstractComponentCallbacksC1369t.f5018F.getAlpha();
            if (abstractComponentCallbacksC1369t.f5017E != null && visibility == 0) {
                View findFocus = abstractComponentCallbacksC1369t.f5018F.findFocus();
                if (findFocus != null) {
                    abstractComponentCallbacksC1369t.m3281f().f5011k = findFocus;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + abstractComponentCallbacksC1369t);
                    }
                }
                abstractComponentCallbacksC1369t.f5018F.setAlpha(0.0f);
            }
        }
        abstractComponentCallbacksC1369t.f5033b = 2;
    }

    /* renamed from: g */
    public final void m3230g() {
        boolean z2;
        AbstractComponentCallbacksC1369t m145i;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom CREATED: " + abstractComponentCallbacksC1369t);
        }
        boolean z3 = abstractComponentCallbacksC1369t.f5044m && !abstractComponentCallbacksC1369t.m3293r();
        C0040j c0040j = this.f4891b;
        if (z3) {
        }
        if (!z3) {
            C1340L c1340l = (C1340L) c0040j.f120e;
            if (!((c1340l.f4871b.containsKey(abstractComponentCallbacksC1369t.f5037f) && c1340l.f4874e) ? c1340l.f4875f : true)) {
                String str = abstractComponentCallbacksC1369t.f5040i;
                if (str != null && (m145i = c0040j.m145i(str)) != null && m145i.f5014B) {
                    abstractComponentCallbacksC1369t.f5039h = m145i;
                }
                abstractComponentCallbacksC1369t.f5033b = 0;
                return;
            }
        }
        C1371v c1371v = abstractComponentCallbacksC1369t.f5051t;
        if (c1371v != null) {
            z2 = ((C1340L) c0040j.f120e).f4875f;
        } else {
            z2 = c1371v.f5061h != null ? !r5.isChangingConfigurations() : true;
        }
        if (z3 || z2) {
            ((C1340L) c0040j.f120e).m3221e(abstractComponentCallbacksC1369t);
        }
        abstractComponentCallbacksC1369t.f5052u.m3205k();
        abstractComponentCallbacksC1369t.f5026N.m2244d(EnumC1047n.ON_DESTROY);
        abstractComponentCallbacksC1369t.f5033b = 0;
        abstractComponentCallbacksC1369t.f5023K = false;
        abstractComponentCallbacksC1369t.f5016D = true;
        this.f4890a.m478j(false);
        Iterator it = c0040j.m150o().iterator();
        while (it.hasNext()) {
            C1343O c1343o = (C1343O) it.next();
            if (c1343o != null) {
                String str2 = abstractComponentCallbacksC1369t.f5037f;
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = c1343o.f4892c;
                if (str2.equals(abstractComponentCallbacksC1369t2.f5040i)) {
                    abstractComponentCallbacksC1369t2.f5039h = abstractComponentCallbacksC1369t;
                    abstractComponentCallbacksC1369t2.f5040i = null;
                }
            }
        }
        String str3 = abstractComponentCallbacksC1369t.f5040i;
        if (str3 != null) {
            abstractComponentCallbacksC1369t.f5039h = c0040j.m145i(str3);
        }
        c0040j.m157w(this);
    }

    /* renamed from: h */
    public final void m3231h() {
        View view;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + abstractComponentCallbacksC1369t);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC1369t.f5017E;
        if (viewGroup != null && (view = abstractComponentCallbacksC1369t.f5018F) != null) {
            viewGroup.removeView(view);
        }
        abstractComponentCallbacksC1369t.f5052u.m3214t(1);
        if (abstractComponentCallbacksC1369t.f5018F != null) {
            C1345Q c1345q = abstractComponentCallbacksC1369t.f5027O;
            c1345q.m3242f();
            if (c1345q.f4906d.f3674d.compareTo(EnumC1048o.f3660d) >= 0) {
                abstractComponentCallbacksC1369t.f5027O.m3241c(EnumC1047n.ON_DESTROY);
            }
        }
        abstractComponentCallbacksC1369t.f5033b = 1;
        abstractComponentCallbacksC1369t.f5016D = false;
        abstractComponentCallbacksC1369t.mo1379x();
        if (!abstractComponentCallbacksC1369t.f5016D) {
            throw new C1349V("Fragment " + abstractComponentCallbacksC1369t + " did not call through to super.onDestroyView()");
        }
        C2022l c2022l = ((C1472a) new C1009J(abstractComponentCallbacksC1369t.mo2234d(), C1472a.f5410c).m2201a(AbstractC1559u.m3511a(C1472a.class))).f5411b;
        if (c2022l.f6773d > 0) {
            c2022l.f6772c[0].getClass();
            throw new ClassCastException();
        }
        abstractComponentCallbacksC1369t.f5048q = false;
        this.f4890a.m488u(false);
        abstractComponentCallbacksC1369t.f5017E = null;
        abstractComponentCallbacksC1369t.f5018F = null;
        abstractComponentCallbacksC1369t.f5027O = null;
        abstractComponentCallbacksC1369t.f5028P.setValue(null);
        abstractComponentCallbacksC1369t.f5046o = false;
    }

    /* renamed from: i */
    public final void m3232i() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + abstractComponentCallbacksC1369t);
        }
        abstractComponentCallbacksC1369t.f5033b = -1;
        abstractComponentCallbacksC1369t.f5016D = false;
        abstractComponentCallbacksC1369t.mo3271y();
        if (!abstractComponentCallbacksC1369t.f5016D) {
            throw new C1349V("Fragment " + abstractComponentCallbacksC1369t + " did not call through to super.onDetach()");
        }
        C1337I c1337i = abstractComponentCallbacksC1369t.f5052u;
        if (!c1337i.f4828G) {
            c1337i.m3205k();
            abstractComponentCallbacksC1369t.f5052u = new C1337I();
        }
        this.f4890a.m479k(false);
        abstractComponentCallbacksC1369t.f5033b = -1;
        abstractComponentCallbacksC1369t.f5051t = null;
        abstractComponentCallbacksC1369t.f5053v = null;
        abstractComponentCallbacksC1369t.f5050s = null;
        if (!abstractComponentCallbacksC1369t.f5044m || abstractComponentCallbacksC1369t.m3293r()) {
            C1340L c1340l = (C1340L) this.f4891b.f120e;
            boolean z2 = true;
            if (c1340l.f4871b.containsKey(abstractComponentCallbacksC1369t.f5037f) && c1340l.f4874e) {
                z2 = c1340l.f4875f;
            }
            if (!z2) {
                return;
            }
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "initState called for fragment: " + abstractComponentCallbacksC1369t);
        }
        abstractComponentCallbacksC1369t.m3290o();
    }

    /* renamed from: j */
    public final void m3233j() {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (abstractComponentCallbacksC1369t.f5045n && abstractComponentCallbacksC1369t.f5046o && !abstractComponentCallbacksC1369t.f5048q) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC1369t);
            }
            abstractComponentCallbacksC1369t.mo3265I(abstractComponentCallbacksC1369t.mo3272z(abstractComponentCallbacksC1369t.f5034c), null, abstractComponentCallbacksC1369t.f5034c);
            View view = abstractComponentCallbacksC1369t.f5018F;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                abstractComponentCallbacksC1369t.f5018F.setTag(R.id.fragment_container_view_tag, abstractComponentCallbacksC1369t);
                if (abstractComponentCallbacksC1369t.f5057z) {
                    abstractComponentCallbacksC1369t.f5018F.setVisibility(8);
                }
                abstractComponentCallbacksC1369t.mo1377G(abstractComponentCallbacksC1369t.f5018F);
                abstractComponentCallbacksC1369t.f5052u.m3214t(2);
                this.f4890a.m487t(false);
                abstractComponentCallbacksC1369t.f5033b = 2;
            }
        }
    }

    /* renamed from: k */
    public final void m3234k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        C0040j c0040j = this.f4891b;
        boolean z2 = this.f4893d;
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (z2) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + abstractComponentCallbacksC1369t);
                return;
            }
            return;
        }
        try {
            this.f4893d = true;
            boolean z3 = false;
            while (true) {
                int m3227d = m3227d();
                int i = abstractComponentCallbacksC1369t.f5033b;
                if (m3227d == i) {
                    if (!z3 && i == -1 && abstractComponentCallbacksC1369t.f5044m && !abstractComponentCallbacksC1369t.m3293r()) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + abstractComponentCallbacksC1369t);
                        }
                        ((C1340L) c0040j.f120e).m3221e(abstractComponentCallbacksC1369t);
                        c0040j.m157w(this);
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + abstractComponentCallbacksC1369t);
                        }
                        abstractComponentCallbacksC1369t.m3290o();
                    }
                    if (abstractComponentCallbacksC1369t.f5022J) {
                        if (abstractComponentCallbacksC1369t.f5018F != null && (viewGroup = abstractComponentCallbacksC1369t.f5017E) != null) {
                            C1357h m3257f = C1357h.m3257f(viewGroup, abstractComponentCallbacksC1369t.m3286k().m3175E());
                            if (abstractComponentCallbacksC1369t.f5057z) {
                                m3257f.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + abstractComponentCallbacksC1369t);
                                }
                                m3257f.m3258a(3, 1, this);
                            } else {
                                m3257f.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + abstractComponentCallbacksC1369t);
                                }
                                m3257f.m3258a(2, 1, this);
                            }
                        }
                        C1337I c1337i = abstractComponentCallbacksC1369t.f5050s;
                        if (c1337i != null && abstractComponentCallbacksC1369t.f5043l && C1337I.m3167G(abstractComponentCallbacksC1369t)) {
                            c1337i.f4825D = true;
                        }
                        abstractComponentCallbacksC1369t.f5022J = false;
                        abstractComponentCallbacksC1369t.mo1375A(abstractComponentCallbacksC1369t.f5057z);
                        abstractComponentCallbacksC1369t.f5052u.m3208n();
                    }
                    this.f4893d = false;
                    return;
                }
                if (m3227d <= i) {
                    switch (i - 1) {
                        case Platform.UNSPECIFIED /* -1 */:
                            m3232i();
                            break;
                        case 0:
                            m3230g();
                            break;
                        case 1:
                            m3231h();
                            abstractComponentCallbacksC1369t.f5033b = 1;
                            break;
                        case 2:
                            abstractComponentCallbacksC1369t.f5046o = false;
                            abstractComponentCallbacksC1369t.f5033b = 2;
                            break;
                        case 3:
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + abstractComponentCallbacksC1369t);
                            }
                            if (abstractComponentCallbacksC1369t.f5018F != null && abstractComponentCallbacksC1369t.f5035d == null) {
                                m3238o();
                            }
                            if (abstractComponentCallbacksC1369t.f5018F != null && (viewGroup2 = abstractComponentCallbacksC1369t.f5017E) != null) {
                                C1357h m3257f2 = C1357h.m3257f(viewGroup2, abstractComponentCallbacksC1369t.m3286k().m3175E());
                                m3257f2.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + abstractComponentCallbacksC1369t);
                                }
                                m3257f2.m3258a(1, 3, this);
                            }
                            abstractComponentCallbacksC1369t.f5033b = 3;
                            break;
                        case 4:
                            m3240q();
                            break;
                        case 5:
                            abstractComponentCallbacksC1369t.f5033b = 5;
                            break;
                        case 6:
                            m3235l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            m3226c();
                            break;
                        case 1:
                            m3228e();
                            break;
                        case 2:
                            m3233j();
                            m3229f();
                            break;
                        case 3:
                            m3224a();
                            break;
                        case 4:
                            if (abstractComponentCallbacksC1369t.f5018F != null && (viewGroup3 = abstractComponentCallbacksC1369t.f5017E) != null) {
                                C1357h m3257f3 = C1357h.m3257f(viewGroup3, abstractComponentCallbacksC1369t.m3286k().m3175E());
                                int m229b = AbstractC0087a.m229b(abstractComponentCallbacksC1369t.f5018F.getVisibility());
                                m3257f3.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + abstractComponentCallbacksC1369t);
                                }
                                m3257f3.m3258a(m229b, 2, this);
                            }
                            abstractComponentCallbacksC1369t.f5033b = 4;
                            break;
                        case 5:
                            m3239p();
                            break;
                        case 6:
                            abstractComponentCallbacksC1369t.f5033b = 6;
                            break;
                        case Platform.AIX /* 7 */:
                            m3237n();
                            break;
                    }
                }
                z3 = true;
            }
        } catch (Throwable th) {
            this.f4893d = false;
            throw th;
        }
    }

    /* renamed from: l */
    public final void m3235l() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom RESUMED: " + abstractComponentCallbacksC1369t);
        }
        abstractComponentCallbacksC1369t.f5052u.m3214t(5);
        if (abstractComponentCallbacksC1369t.f5018F != null) {
            abstractComponentCallbacksC1369t.f5027O.m3241c(EnumC1047n.ON_PAUSE);
        }
        abstractComponentCallbacksC1369t.f5026N.m2244d(EnumC1047n.ON_PAUSE);
        abstractComponentCallbacksC1369t.f5033b = 6;
        abstractComponentCallbacksC1369t.f5016D = false;
        abstractComponentCallbacksC1369t.mo1437B();
        if (abstractComponentCallbacksC1369t.f5016D) {
            this.f4890a.m480m(false);
            return;
        }
        throw new C1349V("Fragment " + abstractComponentCallbacksC1369t + " did not call through to super.onPause()");
    }

    /* renamed from: m */
    public final void m3236m(ClassLoader classLoader) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        Bundle bundle = abstractComponentCallbacksC1369t.f5034c;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        abstractComponentCallbacksC1369t.f5035d = abstractComponentCallbacksC1369t.f5034c.getSparseParcelableArray("android:view_state");
        abstractComponentCallbacksC1369t.f5036e = abstractComponentCallbacksC1369t.f5034c.getBundle("android:view_registry_state");
        String string = abstractComponentCallbacksC1369t.f5034c.getString("android:target_state");
        abstractComponentCallbacksC1369t.f5040i = string;
        if (string != null) {
            abstractComponentCallbacksC1369t.f5041j = abstractComponentCallbacksC1369t.f5034c.getInt("android:target_req_state", 0);
        }
        boolean z2 = abstractComponentCallbacksC1369t.f5034c.getBoolean("android:user_visible_hint", true);
        abstractComponentCallbacksC1369t.f5020H = z2;
        if (z2) {
            return;
        }
        abstractComponentCallbacksC1369t.f5019G = true;
    }

    /* renamed from: n */
    public final void m3237n() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto RESUMED: " + abstractComponentCallbacksC1369t);
        }
        C1367r c1367r = abstractComponentCallbacksC1369t.f5021I;
        View view = c1367r == null ? null : c1367r.f5011k;
        if (view != null) {
            if (view != abstractComponentCallbacksC1369t.f5018F) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != abstractComponentCallbacksC1369t.f5018F) {
                    }
                }
            }
            boolean requestFocus = view.requestFocus();
            if (Log.isLoggable("FragmentManager", 2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(view);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(abstractComponentCallbacksC1369t);
                sb.append(" resulting in focused view ");
                sb.append(abstractComponentCallbacksC1369t.f5018F.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        abstractComponentCallbacksC1369t.m3281f().f5011k = null;
        abstractComponentCallbacksC1369t.f5052u.m3179L();
        abstractComponentCallbacksC1369t.f5052u.m3219y(true);
        abstractComponentCallbacksC1369t.f5033b = 7;
        abstractComponentCallbacksC1369t.f5016D = false;
        abstractComponentCallbacksC1369t.mo1376C();
        if (!abstractComponentCallbacksC1369t.f5016D) {
            throw new C1349V("Fragment " + abstractComponentCallbacksC1369t + " did not call through to super.onResume()");
        }
        C1057x c1057x = abstractComponentCallbacksC1369t.f5026N;
        EnumC1047n enumC1047n = EnumC1047n.ON_RESUME;
        c1057x.m2244d(enumC1047n);
        if (abstractComponentCallbacksC1369t.f5018F != null) {
            abstractComponentCallbacksC1369t.f5027O.f4906d.m2244d(enumC1047n);
        }
        C1337I c1337i = abstractComponentCallbacksC1369t.f5052u;
        c1337i.f4826E = false;
        c1337i.f4827F = false;
        c1337i.f4833L.f4876g = false;
        c1337i.m3214t(7);
        this.f4890a.m483p(false);
        abstractComponentCallbacksC1369t.f5034c = null;
        abstractComponentCallbacksC1369t.f5035d = null;
        abstractComponentCallbacksC1369t.f5036e = null;
    }

    /* renamed from: o */
    public final void m3238o() {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (abstractComponentCallbacksC1369t.f5018F == null) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + abstractComponentCallbacksC1369t + " with view " + abstractComponentCallbacksC1369t.f5018F);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        abstractComponentCallbacksC1369t.f5018F.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            abstractComponentCallbacksC1369t.f5035d = sparseArray;
        }
        Bundle bundle = new Bundle();
        abstractComponentCallbacksC1369t.f5027O.f4907e.m3788c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        abstractComponentCallbacksC1369t.f5036e = bundle;
    }

    /* renamed from: p */
    public final void m3239p() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto STARTED: " + abstractComponentCallbacksC1369t);
        }
        abstractComponentCallbacksC1369t.f5052u.m3179L();
        abstractComponentCallbacksC1369t.f5052u.m3219y(true);
        abstractComponentCallbacksC1369t.f5033b = 5;
        abstractComponentCallbacksC1369t.f5016D = false;
        abstractComponentCallbacksC1369t.mo2611E();
        if (!abstractComponentCallbacksC1369t.f5016D) {
            throw new C1349V("Fragment " + abstractComponentCallbacksC1369t + " did not call through to super.onStart()");
        }
        C1057x c1057x = abstractComponentCallbacksC1369t.f5026N;
        EnumC1047n enumC1047n = EnumC1047n.ON_START;
        c1057x.m2244d(enumC1047n);
        if (abstractComponentCallbacksC1369t.f5018F != null) {
            abstractComponentCallbacksC1369t.f5027O.f4906d.m2244d(enumC1047n);
        }
        C1337I c1337i = abstractComponentCallbacksC1369t.f5052u;
        c1337i.f4826E = false;
        c1337i.f4827F = false;
        c1337i.f4833L.f4876g = false;
        c1337i.m3214t(5);
        this.f4890a.m485r(false);
    }

    /* renamed from: q */
    public final void m3240q() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f4892c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom STARTED: " + abstractComponentCallbacksC1369t);
        }
        C1337I c1337i = abstractComponentCallbacksC1369t.f5052u;
        c1337i.f4827F = true;
        c1337i.f4833L.f4876g = true;
        c1337i.m3214t(4);
        if (abstractComponentCallbacksC1369t.f5018F != null) {
            abstractComponentCallbacksC1369t.f5027O.m3241c(EnumC1047n.ON_STOP);
        }
        abstractComponentCallbacksC1369t.f5026N.m2244d(EnumC1047n.ON_STOP);
        abstractComponentCallbacksC1369t.f5033b = 4;
        abstractComponentCallbacksC1369t.f5016D = false;
        abstractComponentCallbacksC1369t.mo2612F();
        if (abstractComponentCallbacksC1369t.f5016D) {
            this.f4890a.m486s(false);
            return;
        }
        throw new C1349V("Fragment " + abstractComponentCallbacksC1369t + " did not call through to super.onStop()");
    }

    public C1343O(C0197c c0197c, C0040j c0040j, ClassLoader classLoader, C1331C c1331c, C1342N c1342n) {
        this.f4890a = c0197c;
        this.f4891b = c0040j;
        AbstractComponentCallbacksC1369t m3164a = c1331c.m3164a(c1342n.f4877b);
        Bundle bundle = c1342n.f4886k;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        m3164a.m3279O(bundle);
        m3164a.f5037f = c1342n.f4878c;
        m3164a.f5045n = c1342n.f4879d;
        m3164a.f5047p = true;
        m3164a.f5054w = c1342n.f4880e;
        m3164a.f5055x = c1342n.f4881f;
        m3164a.f5056y = c1342n.f4882g;
        m3164a.f5014B = c1342n.f4883h;
        m3164a.f5044m = c1342n.f4884i;
        m3164a.f5013A = c1342n.f4885j;
        m3164a.f5057z = c1342n.f4887l;
        m3164a.f5025M = EnumC1048o.values()[c1342n.f4888m];
        Bundle bundle2 = c1342n.f4889n;
        if (bundle2 != null) {
            m3164a.f5034c = bundle2;
        } else {
            m3164a.f5034c = new Bundle();
        }
        this.f4892c = m3164a;
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Instantiated fragment " + m3164a);
        }
    }

    public C1343O(C0197c c0197c, C0040j c0040j, AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t, C1342N c1342n) {
        this.f4890a = c0197c;
        this.f4891b = c0040j;
        this.f4892c = abstractComponentCallbacksC1369t;
        abstractComponentCallbacksC1369t.f5035d = null;
        abstractComponentCallbacksC1369t.f5036e = null;
        abstractComponentCallbacksC1369t.f5049r = 0;
        abstractComponentCallbacksC1369t.f5046o = false;
        abstractComponentCallbacksC1369t.f5043l = false;
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = abstractComponentCallbacksC1369t.f5039h;
        abstractComponentCallbacksC1369t.f5040i = abstractComponentCallbacksC1369t2 != null ? abstractComponentCallbacksC1369t2.f5037f : null;
        abstractComponentCallbacksC1369t.f5039h = null;
        Bundle bundle = c1342n.f4889n;
        if (bundle != null) {
            abstractComponentCallbacksC1369t.f5034c = bundle;
        } else {
            abstractComponentCallbacksC1369t.f5034c = new Bundle();
        }
    }
}
