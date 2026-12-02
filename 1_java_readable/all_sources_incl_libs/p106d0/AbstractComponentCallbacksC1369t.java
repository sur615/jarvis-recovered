package p106d0;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1023Y;
import androidx.lifecycle.C1004E;
import androidx.lifecycle.C1034e0;
import androidx.lifecycle.C1040h0;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.EnumC1048o;
import androidx.lifecycle.InterfaceC1042i0;
import androidx.lifecycle.InterfaceC1043j;
import androidx.lifecycle.InterfaceC1055v;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p092a.AbstractC0979a;
import p117g0.C1402c;
import p120h.AbstractActivityC1430i;
import p139m0.C1685d;
import p139m0.C1686e;
import p139m0.InterfaceC1687f;

/* renamed from: d0.t */
/* loaded from: classes.dex */
public abstract class AbstractComponentCallbacksC1369t implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC1055v, InterfaceC1042i0, InterfaceC1043j, InterfaceC1687f {

    /* renamed from: U */
    public static final Object f5012U = new Object();

    /* renamed from: A */
    public boolean f5013A;

    /* renamed from: B */
    public boolean f5014B;

    /* renamed from: D */
    public boolean f5016D;

    /* renamed from: E */
    public ViewGroup f5017E;

    /* renamed from: F */
    public View f5018F;

    /* renamed from: G */
    public boolean f5019G;

    /* renamed from: I */
    public C1367r f5021I;

    /* renamed from: J */
    public boolean f5022J;

    /* renamed from: K */
    public boolean f5023K;

    /* renamed from: L */
    public String f5024L;

    /* renamed from: N */
    public C1057x f5026N;

    /* renamed from: O */
    public C1345Q f5027O;

    /* renamed from: Q */
    public C1686e f5029Q;

    /* renamed from: c */
    public Bundle f5034c;

    /* renamed from: d */
    public SparseArray f5035d;

    /* renamed from: e */
    public Bundle f5036e;

    /* renamed from: g */
    public Bundle f5038g;

    /* renamed from: h */
    public AbstractComponentCallbacksC1369t f5039h;

    /* renamed from: j */
    public int f5041j;

    /* renamed from: l */
    public boolean f5043l;

    /* renamed from: m */
    public boolean f5044m;

    /* renamed from: n */
    public boolean f5045n;

    /* renamed from: o */
    public boolean f5046o;

    /* renamed from: p */
    public boolean f5047p;

    /* renamed from: q */
    public boolean f5048q;

    /* renamed from: r */
    public int f5049r;

    /* renamed from: s */
    public C1337I f5050s;

    /* renamed from: t */
    public C1371v f5051t;

    /* renamed from: v */
    public AbstractComponentCallbacksC1369t f5053v;

    /* renamed from: w */
    public int f5054w;

    /* renamed from: x */
    public int f5055x;

    /* renamed from: y */
    public String f5056y;

    /* renamed from: z */
    public boolean f5057z;

    /* renamed from: b */
    public int f5033b = -1;

    /* renamed from: f */
    public String f5037f = UUID.randomUUID().toString();

    /* renamed from: i */
    public String f5040i = null;

    /* renamed from: k */
    public Boolean f5042k = null;

    /* renamed from: u */
    public C1337I f5052u = new C1337I();

    /* renamed from: C */
    public final boolean f5015C = true;

    /* renamed from: H */
    public boolean f5020H = true;

    /* renamed from: M */
    public EnumC1048o f5025M = EnumC1048o.f3662f;

    /* renamed from: P */
    public final C1004E f5028P = new C1004E();

    /* renamed from: R */
    public final AtomicInteger f5030R = new AtomicInteger();

    /* renamed from: S */
    public final ArrayList f5031S = new ArrayList();

    /* renamed from: T */
    public final C1364o f5032T = new C1364o(this);

    public AbstractComponentCallbacksC1369t() {
        m3289n();
    }

    /* renamed from: A */
    public void mo1375A(boolean z2) {
    }

    /* renamed from: B */
    public void mo1437B() {
        this.f5016D = true;
    }

    /* renamed from: C */
    public void mo1376C() {
        this.f5016D = true;
    }

    /* renamed from: D */
    public void mo2605D(Bundle bundle) {
    }

    /* renamed from: E */
    public void mo2611E() {
        this.f5016D = true;
    }

    /* renamed from: F */
    public void mo2612F() {
        this.f5016D = true;
    }

    /* renamed from: G */
    public void mo1377G(View view) {
    }

    /* renamed from: H */
    public void mo3264H(Bundle bundle) {
        this.f5016D = true;
    }

    /* renamed from: I */
    public void mo3265I(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f5052u.m3179L();
        this.f5048q = true;
        this.f5027O = new C1345Q(this, mo2234d());
        View mo1378w = mo1378w(layoutInflater, viewGroup);
        this.f5018F = mo1378w;
        if (mo1378w == null) {
            if (this.f5027O.f4906d != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f5027O = null;
            return;
        }
        this.f5027O.m3242f();
        AbstractC1023Y.m2219i(this.f5018F, this.f5027O);
        View view = this.f5018F;
        C1345Q c1345q = this.f5027O;
        AbstractC1547i.m3505e("<this>", view);
        view.setTag(R.id.view_tree_view_model_store_owner, c1345q);
        AbstractC0730a.m1568O(this.f5018F, this.f5027O);
        this.f5028P.setValue(this.f5027O);
    }

    /* renamed from: J */
    public final AbstractActivityC1430i m3274J() {
        AbstractActivityC1430i m3282g = m3282g();
        if (m3282g != null) {
            return m3282g;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    /* renamed from: K */
    public final Context m3275K() {
        Context m3284i = m3284i();
        if (m3284i != null) {
            return m3284i;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    /* renamed from: L */
    public final View m3276L() {
        View view = this.f5018F;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    /* renamed from: M */
    public final void m3277M(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.f5052u.m3185R(parcelable);
        C1337I c1337i = this.f5052u;
        c1337i.f4826E = false;
        c1337i.f4827F = false;
        c1337i.f4833L.f4876g = false;
        c1337i.m3214t(1);
    }

    /* renamed from: N */
    public final void m3278N(int i, int i3, int i4, int i5) {
        if (this.f5021I == null && i == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            return;
        }
        m3281f().f5002b = i;
        m3281f().f5003c = i3;
        m3281f().f5004d = i4;
        m3281f().f5005e = i5;
    }

    /* renamed from: O */
    public final void m3279O(Bundle bundle) {
        C1337I c1337i = this.f5050s;
        if (c1337i != null && (c1337i.f4826E || c1337i.f4827F)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f5038g = bundle;
    }

    /* renamed from: P */
    public final void m3280P(Intent intent) {
        C1371v c1371v = this.f5051t;
        if (c1371v != null) {
            c1371v.f5061h.startActivity(intent, null);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Override // androidx.lifecycle.InterfaceC1043j
    /* renamed from: a */
    public final C1402c mo2235a() {
        Application application;
        Context applicationContext = m3275K().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + m3275K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C1402c c1402c = new C1402c(0);
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1402c.f5130a;
        if (application != null) {
            linkedHashMap.put(C1034e0.f3649d, application);
        }
        linkedHashMap.put(AbstractC1023Y.f3621a, this);
        linkedHashMap.put(AbstractC1023Y.f3622b, this);
        Bundle bundle = this.f5038g;
        if (bundle != null) {
            linkedHashMap.put(AbstractC1023Y.f3623c, bundle);
        }
        return c1402c;
    }

    @Override // p139m0.InterfaceC1687f
    /* renamed from: b */
    public final C1685d mo2469b() {
        return this.f5029Q.f6130b;
    }

    /* renamed from: c */
    public AbstractC0979a mo3268c() {
        return new C1365p(this);
    }

    @Override // androidx.lifecycle.InterfaceC1042i0
    /* renamed from: d */
    public final C1040h0 mo2234d() {
        if (this.f5050s == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (m3285j() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap hashMap = this.f5050s.f4833L.f4873d;
        C1040h0 c1040h0 = (C1040h0) hashMap.get(this.f5037f);
        if (c1040h0 != null) {
            return c1040h0;
        }
        C1040h0 c1040h02 = new C1040h0();
        hashMap.put(this.f5037f, c1040h02);
        return c1040h02;
    }

    @Override // androidx.lifecycle.InterfaceC1055v
    /* renamed from: e */
    public final C1057x mo2203e() {
        return this.f5026N;
    }

    /* renamed from: f */
    public final C1367r m3281f() {
        if (this.f5021I == null) {
            C1367r c1367r = new C1367r();
            Object obj = f5012U;
            c1367r.f5007g = obj;
            c1367r.f5008h = obj;
            c1367r.f5009i = obj;
            c1367r.f5010j = 1.0f;
            c1367r.f5011k = null;
            this.f5021I = c1367r;
        }
        return this.f5021I;
    }

    /* renamed from: g */
    public final AbstractActivityC1430i m3282g() {
        C1371v c1371v = this.f5051t;
        if (c1371v == null) {
            return null;
        }
        return c1371v.f5060g;
    }

    /* renamed from: h */
    public final C1337I m3283h() {
        if (this.f5051t != null) {
            return this.f5052u;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    /* renamed from: i */
    public final Context m3284i() {
        C1371v c1371v = this.f5051t;
        if (c1371v == null) {
            return null;
        }
        return c1371v.f5061h;
    }

    /* renamed from: j */
    public final int m3285j() {
        EnumC1048o enumC1048o = this.f5025M;
        return (enumC1048o == EnumC1048o.f3659c || this.f5053v == null) ? enumC1048o.ordinal() : Math.min(enumC1048o.ordinal(), this.f5053v.m3285j());
    }

    /* renamed from: k */
    public final C1337I m3286k() {
        C1337I c1337i = this.f5050s;
        if (c1337i != null) {
            return c1337i;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    /* renamed from: l */
    public final Resources m3287l() {
        return m3275K().getResources();
    }

    /* renamed from: m */
    public final C1345Q m3288m() {
        C1345Q c1345q = this.f5027O;
        if (c1345q != null) {
            return c1345q;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    /* renamed from: n */
    public final void m3289n() {
        this.f5026N = new C1057x(this);
        this.f5029Q = new C1686e(this);
        ArrayList arrayList = this.f5031S;
        C1364o c1364o = this.f5032T;
        if (arrayList.contains(c1364o)) {
            return;
        }
        if (this.f5033b >= 0) {
            c1364o.mo3273a();
        } else {
            arrayList.add(c1364o);
        }
    }

    /* renamed from: o */
    public final void m3290o() {
        m3289n();
        this.f5024L = this.f5037f;
        this.f5037f = UUID.randomUUID().toString();
        this.f5043l = false;
        this.f5044m = false;
        this.f5045n = false;
        this.f5046o = false;
        this.f5047p = false;
        this.f5049r = 0;
        this.f5050s = null;
        this.f5052u = new C1337I();
        this.f5051t = null;
        this.f5054w = 0;
        this.f5055x = 0;
        this.f5056y = null;
        this.f5057z = false;
        this.f5013A = false;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f5016D = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m3274J().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f5016D = true;
    }

    /* renamed from: p */
    public final boolean m3291p() {
        return this.f5051t != null && this.f5043l;
    }

    /* renamed from: q */
    public final boolean m3292q() {
        if (!this.f5057z) {
            C1337I c1337i = this.f5050s;
            if (c1337i == null) {
                return false;
            }
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = this.f5053v;
            c1337i.getClass();
            if (!(abstractComponentCallbacksC1369t == null ? false : abstractComponentCallbacksC1369t.m3292q())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public final boolean m3293r() {
        return this.f5049r > 0;
    }

    /* renamed from: s */
    public void mo3269s() {
        this.f5016D = true;
    }

    /* renamed from: t */
    public final void m3294t(int i, int i3, Intent intent) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i3 + " data: " + intent);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f5037f);
        if (this.f5054w != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f5054w));
        }
        if (this.f5056y != null) {
            sb.append(" tag=");
            sb.append(this.f5056y);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public void mo3270u(AbstractActivityC1430i abstractActivityC1430i) {
        this.f5016D = true;
        C1371v c1371v = this.f5051t;
        if ((c1371v == null ? null : c1371v.f5060g) != null) {
            this.f5016D = true;
        }
    }

    /* renamed from: v */
    public void mo2608v(Bundle bundle) {
        this.f5016D = true;
        m3277M(bundle);
        C1337I c1337i = this.f5052u;
        if (c1337i.f4853s >= 1) {
            return;
        }
        c1337i.f4826E = false;
        c1337i.f4827F = false;
        c1337i.f4833L.f4876g = false;
        c1337i.m3214t(1);
    }

    /* renamed from: w */
    public View mo1378w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    /* renamed from: x */
    public void mo1379x() {
        this.f5016D = true;
    }

    /* renamed from: y */
    public void mo3271y() {
        this.f5016D = true;
    }

    /* renamed from: z */
    public LayoutInflater mo3272z(Bundle bundle) {
        C1371v c1371v = this.f5051t;
        if (c1371v == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        AbstractActivityC1430i abstractActivityC1430i = c1371v.f5064k;
        LayoutInflater cloneInContext = abstractActivityC1430i.getLayoutInflater().cloneInContext(abstractActivityC1430i);
        cloneInContext.setFactory2(this.f5052u.f4840f);
        return cloneInContext;
    }
}
