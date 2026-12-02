package p120h;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1023Y;
import androidx.lifecycle.C1009J;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.EnumC1047n;
import androidx.lifecycle.EnumC1048o;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1559u;
import p004B.C0031a;
import p012D.AbstractC0145f;
import p020F.AbstractC0199b;
import p020F.AbstractC0213p;
import p040K2.AbstractC0407d;
import p041L.C0425h;
import p051O.InterfaceC0481a;
import p070S2.AbstractC0730a;
import p096b.AbstractActivityC1120o;
import p096b.C1111f;
import p096b.C1112g;
import p106d0.AbstractComponentCallbacksC1369t;
import p106d0.C1337I;
import p106d0.C1345Q;
import p106d0.C1371v;
import p120h.AbstractActivityC1430i;
import p124i0.C1472a;
import p134l.C1564c;
import p134l.C1569h;
import p134l.C1571j;
import p141n.AbstractC1826e1;
import p141n.C1784L0;
import p141n.C1820c1;
import p141n.C1856s;
import p161s.C2015e;
import p161s.C2022l;

/* renamed from: h.i */
/* loaded from: classes.dex */
public abstract class AbstractActivityC1430i extends AbstractActivityC1120o implements InterfaceC1431j {

    /* renamed from: A */
    public LayoutInflaterFactory2C1409B f5326A;

    /* renamed from: x */
    public boolean f5329x;

    /* renamed from: y */
    public boolean f5330y;

    /* renamed from: v */
    public final C0031a f5327v = new C0031a(24, new C1371v(this));

    /* renamed from: w */
    public final C1057x f5328w = new C1057x(this);

    /* renamed from: z */
    public boolean f5331z = true;

    public AbstractActivityC1430i() {
        this.f3873e.f6130b.m3784f("android:support:lifecycle", new C1111f(this, 1));
        final int i = 0;
        m2470g(new InterfaceC0481a(this) { // from class: d0.u

            /* renamed from: b */
            public final /* synthetic */ AbstractActivityC1430i f5059b;

            {
                this.f5059b = this;
            }

            @Override // p051O.InterfaceC0481a
            /* renamed from: a */
            public final void mo1040a(Object obj) {
                switch (i) {
                    case 0:
                        this.f5059b.f5327v.m101p();
                        break;
                    default:
                        this.f5059b.f5327v.m101p();
                        break;
                }
            }
        });
        final int i3 = 1;
        this.f3881m.add(new InterfaceC0481a(this) { // from class: d0.u

            /* renamed from: b */
            public final /* synthetic */ AbstractActivityC1430i f5059b;

            {
                this.f5059b = this;
            }

            @Override // p051O.InterfaceC0481a
            /* renamed from: a */
            public final void mo1040a(Object obj) {
                switch (i3) {
                    case 0:
                        this.f5059b.f5327v.m101p();
                        break;
                    default:
                        this.f5059b.f5327v.m101p();
                        break;
                }
            }
        });
        m2471h(new C1112g(this, 1));
        this.f3873e.f6130b.m3784f("androidx:appcompat", new C1428g(this));
        m2471h(new C1429h(this));
    }

    /* renamed from: p */
    public static boolean m3381p(C1337I c1337i) {
        boolean z2 = false;
        for (AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t : c1337i.f4837c.m152q()) {
            if (abstractComponentCallbacksC1369t != null) {
                C1371v c1371v = abstractComponentCallbacksC1369t.f5051t;
                if ((c1371v == null ? null : c1371v.f5064k) != null) {
                    z2 |= m3381p(abstractComponentCallbacksC1369t.m3283h());
                }
                C1345Q c1345q = abstractComponentCallbacksC1369t.f5027O;
                EnumC1048o enumC1048o = EnumC1048o.f3661e;
                if (c1345q != null) {
                    c1345q.m3242f();
                    if (c1345q.f4906d.f3674d.compareTo(enumC1048o) >= 0) {
                        abstractComponentCallbacksC1369t.f5027O.f4906d.m2247g();
                        z2 = true;
                    }
                }
                if (abstractComponentCallbacksC1369t.f5026N.f3674d.compareTo(enumC1048o) >= 0) {
                    abstractComponentCallbacksC1369t.f5026N.m2247g();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m3384o();
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3382m();
        layoutInflaterFactory2C1409B.m3346v();
        ((ViewGroup) layoutInflaterFactory2C1409B.f5164B.findViewById(R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C1409B.f5200n.m3407a(layoutInflaterFactory2C1409B.f5199m.getCallback());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        int i = 0;
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3382m();
        layoutInflaterFactory2C1409B.f5178P = true;
        int i3 = layoutInflaterFactory2C1409B.f5182T;
        if (i3 == -100) {
            i3 = AbstractC1437p.f5339c;
        }
        int m3322B = layoutInflaterFactory2C1409B.m3322B(context, i3);
        if (AbstractC1437p.m3394b(context) && AbstractC1437p.m3394b(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (AbstractC1437p.f5346j) {
                    try {
                        C0425h c0425h = AbstractC1437p.f5340d;
                        if (c0425h == null) {
                            if (AbstractC1437p.f5341e == null) {
                                AbstractC1437p.f5341e = C0425h.m1022a(AbstractC0145f.m312f(context));
                            }
                            if (!AbstractC1437p.f5341e.f1496a.f1497a.isEmpty()) {
                                AbstractC1437p.f5340d = AbstractC1437p.f5341e;
                            }
                        } else if (!c0425h.equals(AbstractC1437p.f5341e)) {
                            C0425h c0425h2 = AbstractC1437p.f5340d;
                            AbstractC1437p.f5341e = c0425h2;
                            AbstractC0145f.m311e(context, c0425h2.f1496a.f1497a.toLanguageTags());
                        }
                    } finally {
                    }
                }
            } else if (!AbstractC1437p.f5343g) {
                AbstractC1437p.f5338b.execute(new RunnableC1432k(context, i));
            }
        }
        C0425h m3319o = LayoutInflaterFactory2C1409B.m3319o(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(LayoutInflaterFactory2C1409B.m3320s(context, m3322B, m3319o, null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof C1564c) {
            try {
                ((C1564c) context).m3517a(LayoutInflaterFactory2C1409B.m3320s(context, m3322B, m3319o, null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (LayoutInflaterFactory2C1409B.f5162k0) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (configuration3.equals(configuration4)) {
                configuration = null;
            } else {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3.diff(configuration4) != 0) {
                    float f3 = configuration3.fontScale;
                    float f4 = configuration4.fontScale;
                    if (f3 != f4) {
                        configuration.fontScale = f4;
                    }
                    int i4 = configuration3.mcc;
                    int i5 = configuration4.mcc;
                    if (i4 != i5) {
                        configuration.mcc = i5;
                    }
                    int i6 = configuration3.mnc;
                    int i7 = configuration4.mnc;
                    if (i6 != i7) {
                        configuration.mnc = i7;
                    }
                    AbstractC1442u.m3400a(configuration3, configuration4, configuration);
                    int i8 = configuration3.touchscreen;
                    int i9 = configuration4.touchscreen;
                    if (i8 != i9) {
                        configuration.touchscreen = i9;
                    }
                    int i10 = configuration3.keyboard;
                    int i11 = configuration4.keyboard;
                    if (i10 != i11) {
                        configuration.keyboard = i11;
                    }
                    int i12 = configuration3.keyboardHidden;
                    int i13 = configuration4.keyboardHidden;
                    if (i12 != i13) {
                        configuration.keyboardHidden = i13;
                    }
                    int i14 = configuration3.navigation;
                    int i15 = configuration4.navigation;
                    if (i14 != i15) {
                        configuration.navigation = i15;
                    }
                    int i16 = configuration3.navigationHidden;
                    int i17 = configuration4.navigationHidden;
                    if (i16 != i17) {
                        configuration.navigationHidden = i17;
                    }
                    int i18 = configuration3.orientation;
                    int i19 = configuration4.orientation;
                    if (i18 != i19) {
                        configuration.orientation = i19;
                    }
                    int i20 = configuration3.screenLayout & 15;
                    int i21 = configuration4.screenLayout & 15;
                    if (i20 != i21) {
                        configuration.screenLayout |= i21;
                    }
                    int i22 = configuration3.screenLayout & 192;
                    int i23 = configuration4.screenLayout & 192;
                    if (i22 != i23) {
                        configuration.screenLayout |= i23;
                    }
                    int i24 = configuration3.screenLayout & 48;
                    int i25 = configuration4.screenLayout & 48;
                    if (i24 != i25) {
                        configuration.screenLayout |= i25;
                    }
                    int i26 = configuration3.screenLayout & 768;
                    int i27 = configuration4.screenLayout & 768;
                    if (i26 != i27) {
                        configuration.screenLayout |= i27;
                    }
                    int i28 = configuration3.colorMode & 3;
                    int i29 = configuration4.colorMode & 3;
                    if (i28 != i29) {
                        configuration.colorMode |= i29;
                    }
                    int i30 = configuration3.colorMode & 12;
                    int i31 = configuration4.colorMode & 12;
                    if (i30 != i31) {
                        configuration.colorMode |= i31;
                    }
                    int i32 = configuration3.uiMode & 15;
                    int i33 = configuration4.uiMode & 15;
                    if (i32 != i33) {
                        configuration.uiMode |= i33;
                    }
                    int i34 = configuration3.uiMode & 48;
                    int i35 = configuration4.uiMode & 48;
                    if (i34 != i35) {
                        configuration.uiMode |= i35;
                    }
                    int i36 = configuration3.screenWidthDp;
                    int i37 = configuration4.screenWidthDp;
                    if (i36 != i37) {
                        configuration.screenWidthDp = i37;
                    }
                    int i38 = configuration3.screenHeightDp;
                    int i39 = configuration4.screenHeightDp;
                    if (i38 != i39) {
                        configuration.screenHeightDp = i39;
                    }
                    int i40 = configuration3.smallestScreenWidthDp;
                    int i41 = configuration4.smallestScreenWidthDp;
                    if (i40 != i41) {
                        configuration.smallestScreenWidthDp = i41;
                    }
                    int i42 = configuration3.densityDpi;
                    int i43 = configuration4.densityDpi;
                    if (i42 != i43) {
                        configuration.densityDpi = i43;
                    }
                }
            }
            Configuration m3320s = LayoutInflaterFactory2C1409B.m3320s(context, m3322B, m3319o, configuration, true);
            C1564c c1564c = new C1564c(context, com.jarvis.assistant.R.style.Theme_AppCompat_Empty);
            c1564c.m3517a(m3320s);
            try {
                if (context.getTheme() != null) {
                    Resources.Theme theme = c1564c.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        AbstractC0213p.m521a(theme);
                    } else {
                        synchronized (AbstractC0199b.f721e) {
                            if (!AbstractC0199b.f723g) {
                                try {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    AbstractC0199b.f722f = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                } catch (NoSuchMethodException e) {
                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);
                                }
                                AbstractC0199b.f723g = true;
                            }
                            Method method = AbstractC0199b.f722f;
                            if (method != null) {
                                try {
                                    method.invoke(theme, null);
                                } catch (IllegalAccessException | InvocationTargetException e3) {
                                    Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e3);
                                    AbstractC0199b.f722f = null;
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused3) {
            }
            context = c1564c;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        ((LayoutInflaterFactory2C1409B) m3382m()).m3350z();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // p096b.AbstractActivityC1120o, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        ((LayoutInflaterFactory2C1409B) m3382m()).m3350z();
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r1.equals("--list-dumpables") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 33) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
    
        if (r1.equals("--dump-dumpable") == false) goto L34;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                        return;
                    }
                    break;
                case 100470631:
                    break;
                case 472614934:
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                        return;
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill")) {
                        return;
                    }
                    break;
            }
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.f5329x);
        printWriter.print(" mResumed=");
        printWriter.print(this.f5330y);
        printWriter.print(" mStopped=");
        printWriter.print(this.f5331z);
        if (getApplication() != null) {
            C2022l c2022l = ((C1472a) new C1009J(mo2234d(), C1472a.f5410c).m2201a(AbstractC1559u.m3511a(C1472a.class))).f5411b;
            if (c2022l.f6773d > 0) {
                printWriter.print(str3);
                printWriter.println("Loaders:");
                if (c2022l.f6773d > 0) {
                    if (c2022l.f6772c[0] != null) {
                        throw new ClassCastException();
                    }
                    printWriter.print(str3);
                    printWriter.print("  #");
                    printWriter.print(c2022l.f6771b[0]);
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        ((C1371v) this.f5327v.f95c).f5063j.m3216v(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Activity
    public final View findViewById(int i) {
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3382m();
        layoutInflaterFactory2C1409B.m3346v();
        return layoutInflaterFactory2C1409B.f5199m.findViewById(i);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3382m();
        if (layoutInflaterFactory2C1409B.f5203q == null) {
            layoutInflaterFactory2C1409B.m3350z();
            C1421N c1421n = layoutInflaterFactory2C1409B.f5202p;
            layoutInflaterFactory2C1409B.f5203q = new C1569h(c1421n != null ? c1421n.m3372f0() : layoutInflaterFactory2C1409B.f5198l);
        }
        return layoutInflaterFactory2C1409B.f5203q;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i = AbstractC1826e1.f6342a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3382m();
        if (layoutInflaterFactory2C1409B.f5202p != null) {
            layoutInflaterFactory2C1409B.m3350z();
            layoutInflaterFactory2C1409B.f5202p.getClass();
            layoutInflaterFactory2C1409B.m3321A(0);
        }
    }

    /* renamed from: m */
    public final AbstractC1437p m3382m() {
        if (this.f5326A == null) {
            ExecutorC1435n executorC1435n = AbstractC1437p.f5338b;
            this.f5326A = new LayoutInflaterFactory2C1409B(this, null, this, this);
        }
        return this.f5326A;
    }

    /* renamed from: n */
    public final C1337I m3383n() {
        return ((C1371v) this.f5327v.f95c).f5063j;
    }

    /* renamed from: o */
    public final void m3384o() {
        AbstractC1023Y.m2219i(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        AbstractC1547i.m3505e("<this>", decorView);
        decorView.setTag(com.jarvis.assistant.R.id.view_tree_view_model_store_owner, this);
        AbstractC0730a.m1568O(getWindow().getDecorView(), this);
        AbstractC0407d.m880l0(getWindow().getDecorView(), this);
    }

    @Override // p096b.AbstractActivityC1120o, android.app.Activity
    public final void onActivityResult(int i, int i3, Intent intent) {
        this.f5327v.m101p();
        super.onActivityResult(i, i3, intent);
    }

    @Override // p096b.AbstractActivityC1120o, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3382m();
        if (layoutInflaterFactory2C1409B.f5169G && layoutInflaterFactory2C1409B.f5163A) {
            layoutInflaterFactory2C1409B.m3350z();
            C1421N c1421n = layoutInflaterFactory2C1409B.f5202p;
            if (c1421n != null) {
                c1421n.m3375i0(c1421n.f5248g.getResources().getBoolean(com.jarvis.assistant.R.bool.abc_action_bar_embed_tabs));
            }
        }
        C1856s m4113a = C1856s.m4113a();
        Context context = layoutInflaterFactory2C1409B.f5198l;
        synchronized (m4113a) {
            C1784L0 c1784l0 = m4113a.f6429a;
            synchronized (c1784l0) {
                C2015e c2015e = (C2015e) c1784l0.f6239b.get(context);
                if (c2015e != null) {
                    c2015e.m4240a();
                }
            }
        }
        layoutInflaterFactory2C1409B.f5181S = new Configuration(layoutInflaterFactory2C1409B.f5198l.getResources().getConfiguration());
        layoutInflaterFactory2C1409B.m3339m(false, false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // p096b.AbstractActivityC1120o, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f5328w.m2244d(EnumC1047n.ON_CREATE);
        C1337I c1337i = ((C1371v) this.f5327v.f95c).f5063j;
        c1337i.f4826E = false;
        c1337i.f4827F = false;
        c1337i.f4833L.f4876g = false;
        c1337i.m3214t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((C1371v) this.f5327v.f95c).f5063j.f4840f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        m3385q();
        m3382m().mo3332e();
    }

    @Override // p096b.AbstractActivityC1120o, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Intent m307a;
        if (m3386r(i, menuItem)) {
            return true;
        }
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3382m();
        layoutInflaterFactory2C1409B.m3350z();
        C1421N c1421n = layoutInflaterFactory2C1409B.f5202p;
        if (menuItem.getItemId() == 16908332 && c1421n != null && (((C1820c1) c1421n.f5252k).f6315b & 4) != 0 && (m307a = AbstractC0145f.m307a(this)) != null) {
            if (!shouldUpRecreateTask(m307a)) {
                navigateUpTo(m307a);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent m307a2 = AbstractC0145f.m307a(this);
            if (m307a2 == null) {
                m307a2 = AbstractC0145f.m307a(this);
            }
            if (m307a2 != null) {
                ComponentName component = m307a2.getComponent();
                if (component == null) {
                    component = m307a2.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent m308b = AbstractC0145f.m308b(this, component);
                    while (m308b != null) {
                        arrayList.add(size, m308b);
                        m308b = AbstractC0145f.m308b(this, m308b.getComponent());
                    }
                    arrayList.add(m307a2);
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            startActivities(intentArr, null);
            try {
                finishAffinity();
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f5330y = false;
        ((C1371v) this.f5327v.f95c).f5063j.m3214t(5);
        this.f5328w.m2244d(EnumC1047n.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((LayoutInflaterFactory2C1409B) m3382m()).m3346v();
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        m3387s();
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3382m();
        layoutInflaterFactory2C1409B.m3350z();
        C1421N c1421n = layoutInflaterFactory2C1409B.f5202p;
        if (c1421n != null) {
            c1421n.f5267z = true;
        }
    }

    @Override // p096b.AbstractActivityC1120o, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.f5327v.m101p();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        C0031a c0031a = this.f5327v;
        c0031a.m101p();
        super.onResume();
        this.f5330y = true;
        ((C1371v) c0031a.f95c).f5063j.m3219y(true);
    }

    @Override // android.app.Activity
    public final void onStart() {
        m3388t();
        ((LayoutInflaterFactory2C1409B) m3382m()).m3339m(true, false);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f5327v.m101p();
    }

    @Override // android.app.Activity
    public final void onStop() {
        m3389u();
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = (LayoutInflaterFactory2C1409B) m3382m();
        layoutInflaterFactory2C1409B.m3350z();
        C1421N c1421n = layoutInflaterFactory2C1409B.f5202p;
        if (c1421n != null) {
            c1421n.f5267z = false;
            C1571j c1571j = c1421n.f5266y;
            if (c1571j != null) {
                c1571j.m3523a();
            }
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        m3382m().mo3338l(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        ((LayoutInflaterFactory2C1409B) m3382m()).m3350z();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    /* renamed from: q */
    public final void m3385q() {
        super.onDestroy();
        ((C1371v) this.f5327v.f95c).f5063j.m3205k();
        this.f5328w.m2244d(EnumC1047n.ON_DESTROY);
    }

    /* renamed from: r */
    public final boolean m3386r(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((C1371v) this.f5327v.f95c).f5063j.m3203i();
        }
        return false;
    }

    /* renamed from: s */
    public final void m3387s() {
        super.onPostResume();
        this.f5328w.m2244d(EnumC1047n.ON_RESUME);
        C1337I c1337i = ((C1371v) this.f5327v.f95c).f5063j;
        c1337i.f4826E = false;
        c1337i.f4827F = false;
        c1337i.f4833L.f4876g = false;
        c1337i.m3214t(7);
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        m3384o();
        m3382m().mo3334h(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((LayoutInflaterFactory2C1409B) m3382m()).f5183U = i;
    }

    /* renamed from: t */
    public final void m3388t() {
        C0031a c0031a = this.f5327v;
        c0031a.m101p();
        super.onStart();
        this.f5331z = false;
        boolean z2 = this.f5329x;
        C1371v c1371v = (C1371v) c0031a.f95c;
        if (!z2) {
            this.f5329x = true;
            C1337I c1337i = c1371v.f5063j;
            c1337i.f4826E = false;
            c1337i.f4827F = false;
            c1337i.f4833L.f4876g = false;
            c1337i.m3214t(4);
        }
        c1371v.f5063j.m3219y(true);
        this.f5328w.m2244d(EnumC1047n.ON_START);
        C1337I c1337i2 = c1371v.f5063j;
        c1337i2.f4826E = false;
        c1337i2.f4827F = false;
        c1337i2.f4833L.f4876g = false;
        c1337i2.m3214t(5);
    }

    /* renamed from: u */
    public final void m3389u() {
        super.onStop();
        this.f5331z = true;
        while (m3381p(m3383n())) {
        }
        C1337I c1337i = ((C1371v) this.f5327v.f95c).f5063j;
        c1337i.f4827F = true;
        c1337i.f4833L.f4876g = true;
        c1337i.m3214t(4);
        this.f5328w.m2244d(EnumC1047n.ON_STOP);
    }

    @Override // p096b.AbstractActivityC1120o, android.app.Activity
    public void setContentView(View view) {
        m3384o();
        m3382m().mo3335i(view);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((C1371v) this.f5327v.f95c).f5063j.f4840f.onCreateView(null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m3384o();
        m3382m().mo3336j(view, layoutParams);
    }
}
