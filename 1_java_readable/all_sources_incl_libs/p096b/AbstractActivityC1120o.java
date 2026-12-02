package p096b;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.AbstractC1016Q;
import androidx.lifecycle.AbstractC1023Y;
import androidx.lifecycle.C1034e0;
import androidx.lifecycle.C1040h0;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.FragmentC1018T;
import androidx.lifecycle.InterfaceC1042i0;
import androidx.lifecycle.InterfaceC1043j;
import androidx.lifecycle.InterfaceC1055v;
import com.jarvis.assistant.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AbstractC1547i;
import p012D.C0148i;
import p012D.C0160u;
import p026G1.C0247h;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p051O.InterfaceC0481a;
import p055P.InterfaceC0549j;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0911g;
import p092a.AbstractC0979a;
import p100c.C1178a;
import p100c.InterfaceC1179b;
import p105d.C1327h;
import p105d.InterfaceC1321b;
import p106d0.C1330B;
import p117g0.C1402c;
import p120h.AbstractActivityC1430i;
import p133k2.InterfaceC1517a;
import p139m0.C1682a;
import p139m0.C1685d;
import p139m0.C1686e;
import p139m0.InterfaceC1687f;

/* renamed from: b.o */
/* loaded from: classes.dex */
public abstract class AbstractActivityC1120o extends Activity implements InterfaceC1042i0, InterfaceC1043j, InterfaceC1687f, InterfaceC1105A, InterfaceC1055v, InterfaceC0549j {

    /* renamed from: u */
    public static final /* synthetic */ int f3869u = 0;

    /* renamed from: b */
    public final C1057x f3870b = new C1057x(this);

    /* renamed from: c */
    public final C1178a f3871c = new C1178a();

    /* renamed from: d */
    public final C0247h f3872d;

    /* renamed from: e */
    public final C1686e f3873e;

    /* renamed from: f */
    public C1040h0 f3874f;

    /* renamed from: g */
    public final ViewTreeObserverOnDrawListenerC1116k f3875g;

    /* renamed from: h */
    public final C0911g f3876h;

    /* renamed from: i */
    public final AtomicInteger f3877i;

    /* renamed from: j */
    public final C1118m f3878j;

    /* renamed from: k */
    public final CopyOnWriteArrayList f3879k;

    /* renamed from: l */
    public final CopyOnWriteArrayList f3880l;

    /* renamed from: m */
    public final CopyOnWriteArrayList f3881m;

    /* renamed from: n */
    public final CopyOnWriteArrayList f3882n;

    /* renamed from: o */
    public final CopyOnWriteArrayList f3883o;

    /* renamed from: p */
    public final CopyOnWriteArrayList f3884p;

    /* renamed from: q */
    public boolean f3885q;

    /* renamed from: r */
    public boolean f3886r;

    /* renamed from: s */
    public final C0911g f3887s;

    /* renamed from: t */
    public final C0911g f3888t;

    public AbstractActivityC1120o() {
        AbstractActivityC1430i abstractActivityC1430i = (AbstractActivityC1430i) this;
        this.f3872d = new C0247h(new RunnableC1109d(abstractActivityC1430i, 0));
        C1686e c1686e = new C1686e(this);
        this.f3873e = c1686e;
        this.f3875g = new ViewTreeObserverOnDrawListenerC1116k(abstractActivityC1430i);
        this.f3876h = new C0911g(new C1119n(abstractActivityC1430i, 2));
        this.f3877i = new AtomicInteger();
        this.f3878j = new C1118m(abstractActivityC1430i);
        this.f3879k = new CopyOnWriteArrayList();
        this.f3880l = new CopyOnWriteArrayList();
        this.f3881m = new CopyOnWriteArrayList();
        this.f3882n = new CopyOnWriteArrayList();
        this.f3883o = new CopyOnWriteArrayList();
        this.f3884p = new CopyOnWriteArrayList();
        C1057x c1057x = this.f3870b;
        if (c1057x == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        c1057x.m2241a(new C1110e(0, abstractActivityC1430i));
        this.f3870b.m2241a(new C1110e(1, abstractActivityC1430i));
        this.f3870b.m2241a(new C1682a(abstractActivityC1430i, 1));
        c1686e.m3786a();
        AbstractC1023Y.m2214d(this);
        c1686e.f6130b.m3784f("android:support:activity-result", new C1111f(abstractActivityC1430i, 0));
        int i = 0;
        m2471h(new C1112g(abstractActivityC1430i, i));
        this.f3887s = new C0911g(new C1119n(abstractActivityC1430i, i));
        this.f3888t = new C0911g(new C1119n(abstractActivityC1430i, 3));
    }

    @Override // androidx.lifecycle.InterfaceC1043j
    /* renamed from: a */
    public final C1402c mo2235a() {
        C1402c c1402c = new C1402c(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1402c.f5130a;
        if (application != null) {
            C0752e c0752e = C1034e0.f3649d;
            Application application2 = getApplication();
            AbstractC1547i.m3504d("application", application2);
            linkedHashMap.put(c0752e, application2);
        }
        linkedHashMap.put(AbstractC1023Y.f3621a, this);
        linkedHashMap.put(AbstractC1023Y.f3622b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(AbstractC1023Y.f3623c, extras);
        }
        return c1402c;
    }

    @Override // p139m0.InterfaceC1687f
    /* renamed from: b */
    public final C1685d mo2469b() {
        return this.f3873e.f6130b;
    }

    @Override // p055P.InterfaceC0549j
    /* renamed from: c */
    public final boolean mo1270c(KeyEvent keyEvent) {
        AbstractC1547i.m3505e("event", keyEvent);
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.lifecycle.InterfaceC1042i0
    /* renamed from: d */
    public final C1040h0 mo2234d() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f3874f == null) {
            C1115j c1115j = (C1115j) getLastNonConfigurationInstance();
            if (c1115j != null) {
                this.f3874f = c1115j.f3850a;
            }
            if (this.f3874f == null) {
                this.f3874f = new C1040h0();
            }
        }
        C1040h0 c1040h0 = this.f3874f;
        AbstractC1547i.m3502b(c1040h0);
        return c1040h0;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC1547i.m3505e("event", keyEvent);
        View decorView = getWindow().getDecorView();
        AbstractC1547i.m3504d("window.decorView", decorView);
        if (AbstractC0979a.m2055r(decorView, keyEvent)) {
            return true;
        }
        return AbstractC0979a.m2056s(this, decorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        AbstractC1547i.m3505e("event", keyEvent);
        View decorView = getWindow().getDecorView();
        AbstractC1547i.m3504d("window.decorView", decorView);
        if (AbstractC0979a.m2055r(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // androidx.lifecycle.InterfaceC1055v
    /* renamed from: e */
    public final C1057x mo2203e() {
        return this.f3870b;
    }

    /* renamed from: g */
    public final void m2470g(InterfaceC0481a interfaceC0481a) {
        AbstractC1547i.m3505e("listener", interfaceC0481a);
        this.f3879k.add(interfaceC0481a);
    }

    /* renamed from: h */
    public final void m2471h(InterfaceC1179b interfaceC1179b) {
        C1178a c1178a = this.f3871c;
        c1178a.getClass();
        AbstractActivityC1120o abstractActivityC1120o = c1178a.f4011b;
        if (abstractActivityC1120o != null) {
            interfaceC1179b.mo2460a(abstractActivityC1120o);
        }
        c1178a.f4010a.add(interfaceC1179b);
    }

    /* renamed from: i */
    public final C1131z m2472i() {
        return (C1131z) this.f3888t.getValue();
    }

    /* renamed from: j */
    public final void m2473j(Bundle bundle) {
        super.onCreate(bundle);
        int i = FragmentC1018T.f3608c;
        AbstractC1016Q.m2205b(this);
    }

    /* renamed from: k */
    public final void m2474k(Bundle bundle) {
        AbstractC1547i.m3505e("outState", bundle);
        this.f3870b.m2247g();
        super.onSaveInstanceState(bundle);
    }

    /* renamed from: l */
    public final C1327h m2475l(AbstractC0407d abstractC0407d, InterfaceC1321b interfaceC1321b) {
        C1118m c1118m = this.f3878j;
        AbstractC1547i.m3505e("registry", c1118m);
        return c1118m.m2465d("activity_rq#" + this.f3877i.getAndIncrement(), this, abstractC0407d, interfaceC1321b);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i3, Intent intent) {
        if (this.f3878j.m2462a(i, i3, intent)) {
            return;
        }
        super.onActivityResult(i, i3, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        m2472i().m2485c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        AbstractC1547i.m3505e("newConfig", configuration);
        super.onConfigurationChanged(configuration);
        Iterator it = this.f3879k.iterator();
        while (it.hasNext()) {
            ((InterfaceC0481a) it.next()).mo1040a(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f3873e.m3787b(bundle);
        C1178a c1178a = this.f3871c;
        c1178a.getClass();
        c1178a.f4011b = this;
        Iterator it = c1178a.f4010a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1179b) it.next()).mo2460a(this);
        }
        m2473j(bundle);
        int i = FragmentC1018T.f3608c;
        AbstractC1016Q.m2205b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        AbstractC1547i.m3505e("menu", menu);
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f3872d.f886c).iterator();
        while (it.hasNext()) {
            ((C1330B) it.next()).f4813a.m3204j();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        AbstractC1547i.m3505e("item", menuItem);
        boolean z2 = true;
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3872d.f886c).iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            if (((C1330B) it.next()).f4813a.m3209o()) {
                break;
            }
        }
        return z2;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z2) {
        if (this.f3885q) {
            return;
        }
        Iterator it = this.f3882n.iterator();
        while (it.hasNext()) {
            ((InterfaceC0481a) it.next()).mo1040a(new C0148i(z2));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        AbstractC1547i.m3505e("intent", intent);
        super.onNewIntent(intent);
        Iterator it = this.f3881m.iterator();
        while (it.hasNext()) {
            ((InterfaceC0481a) it.next()).mo1040a(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        AbstractC1547i.m3505e("menu", menu);
        Iterator it = ((CopyOnWriteArrayList) this.f3872d.f886c).iterator();
        while (it.hasNext()) {
            ((C1330B) it.next()).f4813a.m3210p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z2) {
        if (this.f3886r) {
            return;
        }
        Iterator it = this.f3883o.iterator();
        while (it.hasNext()) {
            ((InterfaceC0481a) it.next()).mo1040a(new C0160u(z2));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        AbstractC1547i.m3505e("menu", menu);
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f3872d.f886c).iterator();
        while (it.hasNext()) {
            ((C1330B) it.next()).f4813a.m3213s();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        AbstractC1547i.m3505e("permissions", strArr);
        AbstractC1547i.m3505e("grantResults", iArr);
        if (this.f3878j.m2462a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C1115j c1115j;
        C1040h0 c1040h0 = this.f3874f;
        if (c1040h0 == null && (c1115j = (C1115j) getLastNonConfigurationInstance()) != null) {
            c1040h0 = c1115j.f3850a;
        }
        if (c1040h0 == null) {
            return null;
        }
        C1115j c1115j2 = new C1115j();
        c1115j2.f3850a = c1040h0;
        return c1115j2;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        AbstractC1547i.m3505e("outState", bundle);
        C1057x c1057x = this.f3870b;
        if (c1057x != null) {
            c1057x.m2247g();
        }
        m2474k(bundle);
        this.f3873e.m3788c(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.f3880l.iterator();
        while (it.hasNext()) {
            ((InterfaceC0481a) it.next()).mo1040a(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f3884p.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (AbstractC0415l.m973m0()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            C1122q c1122q = (C1122q) this.f3876h.getValue();
            synchronized (c1122q.f3892a) {
                try {
                    c1122q.f3893b = true;
                    Iterator it = c1122q.f3894c.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1517a) it.next()).invoke();
                    }
                    c1122q.f3894c.clear();
                } finally {
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        View decorView = getWindow().getDecorView();
        AbstractC1547i.m3504d("window.decorView", decorView);
        AbstractC1023Y.m2219i(decorView, this);
        View decorView2 = getWindow().getDecorView();
        AbstractC1547i.m3504d("window.decorView", decorView2);
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        AbstractC1547i.m3504d("window.decorView", decorView3);
        AbstractC0730a.m1568O(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        AbstractC1547i.m3504d("window.decorView", decorView4);
        AbstractC0407d.m880l0(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        AbstractC1547i.m3504d("window.decorView", decorView5);
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        AbstractC1547i.m3504d("window.decorView", decorView6);
        ViewTreeObserverOnDrawListenerC1116k viewTreeObserverOnDrawListenerC1116k = this.f3875g;
        viewTreeObserverOnDrawListenerC1116k.getClass();
        if (!viewTreeObserverOnDrawListenerC1116k.f3853d) {
            viewTreeObserverOnDrawListenerC1116k.f3853d = true;
            decorView6.getViewTreeObserver().addOnDrawListener(viewTreeObserverOnDrawListenerC1116k);
        }
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        AbstractC1547i.m3505e("intent", intent);
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i3, int i4, int i5) {
        AbstractC1547i.m3505e("intent", intentSender);
        super.startIntentSenderForResult(intentSender, i, intent, i3, i4, i5);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        AbstractC1547i.m3505e("intent", intent);
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        AbstractC1547i.m3505e("intent", intentSender);
        super.startIntentSenderForResult(intentSender, i, intent, i3, i4, i5, bundle);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z2, Configuration configuration) {
        AbstractC1547i.m3505e("newConfig", configuration);
        this.f3885q = true;
        try {
            super.onMultiWindowModeChanged(z2, configuration);
            this.f3885q = false;
            Iterator it = this.f3882n.iterator();
            while (it.hasNext()) {
                ((InterfaceC0481a) it.next()).mo1040a(new C0148i(z2));
            }
        } catch (Throwable th) {
            this.f3885q = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z2, Configuration configuration) {
        AbstractC1547i.m3505e("newConfig", configuration);
        this.f3886r = true;
        try {
            super.onPictureInPictureModeChanged(z2, configuration);
            this.f3886r = false;
            Iterator it = this.f3883o.iterator();
            while (it.hasNext()) {
                ((InterfaceC0481a) it.next()).mo1040a(new C0160u(z2));
            }
        } catch (Throwable th) {
            this.f3886r = false;
            throw th;
        }
    }
}
