package p106d0;

import android.animation.Animator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import p004B.C0040j;
import p010C1.AbstractC0087a;
import p019E2.C0197c;
import p041L.C0421d;
import p045M.RunnableC0465k;
import p055P.AbstractC0521P;
import p075U0.C0752e;
import p168u.AbstractC2179e;

/* renamed from: d0.h */
/* loaded from: classes.dex */
public final class C1357h {

    /* renamed from: a */
    public final ViewGroup f4967a;

    /* renamed from: b */
    public final ArrayList f4968b = new ArrayList();

    /* renamed from: c */
    public final ArrayList f4969c = new ArrayList();

    /* renamed from: d */
    public boolean f4970d = false;

    /* renamed from: e */
    public boolean f4971e = false;

    public C1357h(ViewGroup viewGroup) {
        this.f4967a = viewGroup;
    }

    /* renamed from: f */
    public static C1357h m3257f(ViewGroup viewGroup, C0752e c0752e) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C1357h) {
            return (C1357h) tag;
        }
        c0752e.getClass();
        C1357h c1357h = new C1357h(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, c1357h);
        return c1357h;
    }

    /* renamed from: a */
    public final void m3258a(int i, int i3, C1343O c1343o) {
        synchronized (this.f4968b) {
            try {
                C0421d c0421d = new C0421d();
                C1348U m3261d = m3261d(c1343o.f4892c);
                if (m3261d != null) {
                    m3261d.m3246c(i, i3);
                    return;
                }
                C1348U c1348u = new C1348U(i, i3, c1343o, c0421d);
                this.f4968b.add(c1348u);
                c1348u.f4916d.add(new RunnableC1347T(this, c1348u, 0));
                c1348u.f4916d.add(new RunnableC1347T(this, c1348u, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m3259b(ArrayList arrayList, boolean z2) {
        C1348U c1348u;
        Iterator it;
        Iterator it2 = arrayList.iterator();
        C1348U c1348u2 = null;
        C1348U c1348u3 = null;
        while (it2.hasNext()) {
            C1348U c1348u4 = (C1348U) it2.next();
            int m230c = AbstractC0087a.m230c(c1348u4.f4915c.f5018F);
            int m4564a = AbstractC2179e.m4564a(c1348u4.f4913a);
            if (m4564a != 0) {
                if (m4564a != 1) {
                    if (m4564a != 2 && m4564a != 3) {
                    }
                } else if (m230c != 2) {
                    c1348u3 = c1348u4;
                }
            }
            if (m230c == 2 && c1348u2 == null) {
                c1348u2 = c1348u4;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Executing operations from " + c1348u2 + " to " + c1348u3);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList(arrayList);
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = ((C1348U) arrayList.get(arrayList.size() - 1)).f4915c;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C1367r c1367r = ((C1348U) it3.next()).f4915c.f5021I;
            C1367r c1367r2 = abstractComponentCallbacksC1369t.f5021I;
            c1367r.f5002b = c1367r2.f5002b;
            c1367r.f5003c = c1367r2.f5003c;
            c1367r.f5004d = c1367r2.f5004d;
            c1367r.f5005e = c1367r2.f5005e;
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            boolean z3 = false;
            if (!it4.hasNext()) {
                break;
            }
            C1348U c1348u5 = (C1348U) it4.next();
            C0421d c0421d = new C0421d();
            c1348u5.m3247d();
            HashSet hashSet = c1348u5.f4917e;
            hashSet.add(c0421d);
            C1355f c1355f = new C1355f(c1348u5, c0421d);
            c1355f.f4965d = false;
            c1355f.f4964c = z2;
            arrayList2.add(c1355f);
            C0421d c0421d2 = new C0421d();
            c1348u5.m3247d();
            hashSet.add(c0421d2);
            if (!z2 ? c1348u5 == c1348u3 : c1348u5 == c1348u2) {
                z3 = true;
            }
            C1356g c1356g = new C1356g(c1348u5, c0421d2);
            int i = c1348u5.f4913a;
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t2 = c1348u5.f4915c;
            if (i == 2) {
                if (z2) {
                    C1367r c1367r3 = abstractComponentCallbacksC1369t2.f5021I;
                } else {
                    abstractComponentCallbacksC1369t2.getClass();
                }
                if (z2) {
                    C1367r c1367r4 = abstractComponentCallbacksC1369t2.f5021I;
                } else {
                    C1367r c1367r5 = abstractComponentCallbacksC1369t2.f5021I;
                }
            } else if (z2) {
                C1367r c1367r6 = abstractComponentCallbacksC1369t2.f5021I;
            } else {
                abstractComponentCallbacksC1369t2.getClass();
            }
            if (z3) {
                if (z2) {
                    C1367r c1367r7 = abstractComponentCallbacksC1369t2.f5021I;
                } else {
                    abstractComponentCallbacksC1369t2.getClass();
                }
            }
            arrayList3.add(c1356g);
            c1348u5.f4916d.add(new RunnableC0465k(this, arrayList4, c1348u5));
        }
        HashMap hashMap = new HashMap();
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            C1348U c1348u6 = (C1348U) ((C1356g) it5.next()).f4022a;
            AbstractC0087a.m230c(c1348u6.f4915c.f5018F);
            int i3 = c1348u6.f4913a;
        }
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            C1356g c1356g2 = (C1356g) it6.next();
            hashMap.put((C1348U) c1356g2.f4022a, Boolean.FALSE);
            c1356g2.m2545d();
        }
        boolean containsValue = hashMap.containsValue(Boolean.TRUE);
        ViewGroup viewGroup = this.f4967a;
        Context context = viewGroup.getContext();
        ArrayList arrayList5 = new ArrayList();
        Iterator it7 = arrayList2.iterator();
        boolean z4 = false;
        while (it7.hasNext()) {
            C1355f c1355f2 = (C1355f) it7.next();
            C1348U c1348u7 = (C1348U) c1355f2.f4022a;
            int m230c2 = AbstractC0087a.m230c(c1348u7.f4915c.f5018F);
            int i4 = c1348u7.f4913a;
            if (m230c2 != i4) {
                it = it7;
                if (m230c2 == 2 || i4 == 2) {
                    C0197c m3256n = c1355f2.m3256n(context);
                    if (m3256n == null) {
                        c1355f2.m2545d();
                    } else {
                        Animator animator = (Animator) m3256n.f710d;
                        if (animator == null) {
                            arrayList5.add(c1355f2);
                        } else {
                            C1348U c1348u8 = (C1348U) c1355f2.f4022a;
                            c1348u = c1348u3;
                            boolean equals = Boolean.TRUE.equals(hashMap.get(c1348u8));
                            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t3 = c1348u8.f4915c;
                            if (equals) {
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "Ignoring Animator set on " + abstractComponentCallbacksC1369t3 + " as this Fragment was involved in a Transition.");
                                }
                                c1355f2.m2545d();
                                it7 = it;
                                c1348u3 = c1348u;
                            } else {
                                boolean z5 = c1348u8.f4913a == 3;
                                if (z5) {
                                    arrayList4.remove(c1348u8);
                                }
                                View view = abstractComponentCallbacksC1369t3.f5018F;
                                viewGroup.startViewTransition(view);
                                animator.addListener(new C1353d(viewGroup, view, z5, c1348u8, c1355f2));
                                animator.setTarget(view);
                                animator.start();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Log.v("FragmentManager", "Animator from operation " + c1348u8 + " has started.");
                                }
                                ((C0421d) c1355f2.f4023b).m1016a(new C0197c(animator, 10, c1348u8));
                                it7 = it;
                                c1348u3 = c1348u;
                                z4 = true;
                            }
                        }
                    }
                    c1348u = c1348u3;
                    it7 = it;
                    c1348u3 = c1348u;
                } else {
                    c1348u = c1348u3;
                }
            } else {
                c1348u = c1348u3;
                it = it7;
            }
            c1355f2.m2545d();
            it7 = it;
            c1348u3 = c1348u;
        }
        C1348U c1348u9 = c1348u3;
        Iterator it8 = arrayList5.iterator();
        while (it8.hasNext()) {
            C1355f c1355f3 = (C1355f) it8.next();
            C1348U c1348u10 = (C1348U) c1355f3.f4022a;
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t4 = c1348u10.f4915c;
            if (containsValue) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + abstractComponentCallbacksC1369t4 + " as Animations cannot run alongside Transitions.");
                }
                c1355f3.m2545d();
            } else if (z4) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + abstractComponentCallbacksC1369t4 + " as Animations cannot run alongside Animators.");
                }
                c1355f3.m2545d();
            } else {
                View view2 = abstractComponentCallbacksC1369t4.f5018F;
                C0197c m3256n2 = c1355f3.m3256n(context);
                m3256n2.getClass();
                Animation animation = (Animation) m3256n2.f709c;
                animation.getClass();
                if (c1348u10.f4913a != 1) {
                    view2.startAnimation(animation);
                    c1355f3.m2545d();
                } else {
                    viewGroup.startViewTransition(view2);
                    RunnableC1372w runnableC1372w = new RunnableC1372w(animation, viewGroup, view2);
                    runnableC1372w.setAnimationListener(new AnimationAnimationListenerC1354e(c1348u10, viewGroup, view2, c1355f3));
                    view2.startAnimation(runnableC1372w);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Animation from operation " + c1348u10 + " has started.");
                    }
                }
                ((C0421d) c1355f3.f4023b).m1016a(new C0040j(view2, viewGroup, c1355f3, c1348u10));
            }
        }
        Iterator it9 = arrayList4.iterator();
        while (it9.hasNext()) {
            C1348U c1348u11 = (C1348U) it9.next();
            AbstractC0087a.m228a(c1348u11.f4915c.f5018F, c1348u11.f4913a);
        }
        arrayList4.clear();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Completed executing operations from " + c1348u2 + " to " + c1348u9);
        }
    }

    /* renamed from: c */
    public final void m3260c() {
        if (this.f4971e) {
            return;
        }
        ViewGroup viewGroup = this.f4967a;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (!viewGroup.isAttachedToWindow()) {
            m3262e();
            this.f4970d = false;
            return;
        }
        synchronized (this.f4968b) {
            try {
                if (!this.f4968b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f4969c);
                    this.f4969c.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C1348U c1348u = (C1348U) it.next();
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + c1348u);
                        }
                        c1348u.m3244a();
                        if (!c1348u.f4919g) {
                            this.f4969c.add(c1348u);
                        }
                    }
                    m3263g();
                    ArrayList arrayList2 = new ArrayList(this.f4968b);
                    this.f4968b.clear();
                    this.f4969c.addAll(arrayList2);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ((C1348U) it2.next()).m3247d();
                    }
                    m3259b(arrayList2, this.f4970d);
                    this.f4970d = false;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final C1348U m3261d(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        Iterator it = this.f4968b.iterator();
        while (it.hasNext()) {
            C1348U c1348u = (C1348U) it.next();
            if (c1348u.f4915c.equals(abstractComponentCallbacksC1369t) && !c1348u.f4918f) {
                return c1348u;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m3262e() {
        String str;
        String str2;
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.f4967a;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        boolean isAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f4968b) {
            try {
                m3263g();
                Iterator it = this.f4968b.iterator();
                while (it.hasNext()) {
                    ((C1348U) it.next()).m3247d();
                }
                Iterator it2 = new ArrayList(this.f4969c).iterator();
                while (it2.hasNext()) {
                    C1348U c1348u = (C1348U) it2.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (isAttachedToWindow) {
                            str2 = GeminiConstants.RELEASE_API_KEY;
                        } else {
                            str2 = "Container " + this.f4967a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(c1348u);
                        Log.v("FragmentManager", sb.toString());
                    }
                    c1348u.m3244a();
                }
                Iterator it3 = new ArrayList(this.f4968b).iterator();
                while (it3.hasNext()) {
                    C1348U c1348u2 = (C1348U) it3.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (isAttachedToWindow) {
                            str = GeminiConstants.RELEASE_API_KEY;
                        } else {
                            str = "Container " + this.f4967a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(c1348u2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    c1348u2.m3244a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public final void m3263g() {
        Iterator it = this.f4968b.iterator();
        while (it.hasNext()) {
            C1348U c1348u = (C1348U) it.next();
            if (c1348u.f4914b == 2) {
                c1348u.m3246c(AbstractC0087a.m229b(c1348u.f4915c.m3276L().getVisibility()), 1);
            }
        }
    }
}
