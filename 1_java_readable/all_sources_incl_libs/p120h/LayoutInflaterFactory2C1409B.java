package p120h;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.EnumC1048o;
import androidx.lifecycle.InterfaceC1055v;
import com.sun.jna.Platform;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import p012D.AbstractC0145f;
import p012D.RunnableC0140a;
import p026G1.C0247h;
import p041L.AbstractC0424g;
import p041L.C0425h;
import p041L.C0426i;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p055P.C0529Y;
import p055P.C0581z;
import p055P.InterfaceC0549j;
import p092a.AbstractC0979a;
import p102c1.AbstractC1186f;
import p116g.AbstractC1399a;
import p134l.AbstractC1562a;
import p134l.C1564c;
import p134l.C1569h;
import p138m.C1663h;
import p138m.C1664i;
import p138m.C1670o;
import p138m.InterfaceC1666k;
import p138m.MenuC1668m;
import p141n.AbstractC1826e1;
import p141n.AbstractC1835h1;
import p141n.C1765C;
import p141n.C1769E;
import p141n.C1789O;
import p141n.C1807X0;
import p141n.C1820c1;
import p141n.C1828f0;
import p141n.C1830g;
import p141n.C1840k;
import p141n.C1854r;
import p141n.C1856s;
import p141n.C1860u;
import p141n.C1864w;
import p141n.C1866x;
import p141n.C1868y;
import p141n.InterfaceC1834h0;
import p141n.InterfaceC1837i0;
import p161s.C2021k;

/* renamed from: h.B */
/* loaded from: classes.dex */
public final class LayoutInflaterFactory2C1409B extends AbstractC1437p implements InterfaceC1666k, LayoutInflater.Factory2 {

    /* renamed from: i0 */
    public static final C2021k f5160i0 = new C2021k();

    /* renamed from: j0 */
    public static final int[] f5161j0 = {R.attr.windowBackground};

    /* renamed from: k0 */
    public static final boolean f5162k0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: A */
    public boolean f5163A;

    /* renamed from: B */
    public ViewGroup f5164B;

    /* renamed from: C */
    public TextView f5165C;

    /* renamed from: D */
    public View f5166D;

    /* renamed from: E */
    public boolean f5167E;

    /* renamed from: F */
    public boolean f5168F;

    /* renamed from: G */
    public boolean f5169G;

    /* renamed from: H */
    public boolean f5170H;

    /* renamed from: I */
    public boolean f5171I;

    /* renamed from: J */
    public boolean f5172J;

    /* renamed from: K */
    public boolean f5173K;

    /* renamed from: L */
    public boolean f5174L;

    /* renamed from: M */
    public C1408A[] f5175M;

    /* renamed from: N */
    public C1408A f5176N;

    /* renamed from: O */
    public boolean f5177O;

    /* renamed from: P */
    public boolean f5178P;

    /* renamed from: Q */
    public boolean f5179Q;

    /* renamed from: R */
    public boolean f5180R;

    /* renamed from: S */
    public Configuration f5181S;

    /* renamed from: T */
    public final int f5182T;

    /* renamed from: U */
    public int f5183U;

    /* renamed from: V */
    public int f5184V;

    /* renamed from: W */
    public boolean f5185W;

    /* renamed from: X */
    public C1445x f5186X;

    /* renamed from: Y */
    public C1445x f5187Y;

    /* renamed from: Z */
    public boolean f5188Z;

    /* renamed from: a0 */
    public int f5189a0;

    /* renamed from: c0 */
    public boolean f5191c0;

    /* renamed from: d0 */
    public Rect f5192d0;

    /* renamed from: e0 */
    public Rect f5193e0;

    /* renamed from: f0 */
    public C1414G f5194f0;

    /* renamed from: g0 */
    public OnBackInvokedDispatcher f5195g0;

    /* renamed from: h0 */
    public OnBackInvokedCallback f5196h0;

    /* renamed from: k */
    public final Object f5197k;

    /* renamed from: l */
    public final Context f5198l;

    /* renamed from: m */
    public Window f5199m;

    /* renamed from: n */
    public WindowCallbackC1444w f5200n;

    /* renamed from: o */
    public final Object f5201o;

    /* renamed from: p */
    public C1421N f5202p;

    /* renamed from: q */
    public C1569h f5203q;

    /* renamed from: r */
    public CharSequence f5204r;

    /* renamed from: s */
    public InterfaceC1834h0 f5205s;

    /* renamed from: t */
    public C1439r f5206t;

    /* renamed from: u */
    public C1439r f5207u;

    /* renamed from: v */
    public AbstractC1562a f5208v;

    /* renamed from: w */
    public ActionBarContextView f5209w;

    /* renamed from: x */
    public PopupWindow f5210x;

    /* renamed from: y */
    public RunnableC1438q f5211y;

    /* renamed from: z */
    public C0529Y f5212z = null;

    /* renamed from: b0 */
    public final RunnableC1438q f5190b0 = new RunnableC1438q(this, 0);

    public LayoutInflaterFactory2C1409B(Context context, Window window, InterfaceC1431j interfaceC1431j, Object obj) {
        AbstractActivityC1430i abstractActivityC1430i;
        this.f5182T = -100;
        this.f5198l = context;
        this.f5197k = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof AbstractActivityC1430i)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    abstractActivityC1430i = (AbstractActivityC1430i) context;
                    break;
                }
            }
            abstractActivityC1430i = null;
            if (abstractActivityC1430i != null) {
                this.f5182T = ((LayoutInflaterFactory2C1409B) abstractActivityC1430i.m3382m()).f5182T;
            }
        }
        if (this.f5182T == -100) {
            C2021k c2021k = f5160i0;
            Integer num = (Integer) c2021k.getOrDefault(this.f5197k.getClass().getName(), null);
            if (num != null) {
                this.f5182T = num.intValue();
                c2021k.remove(this.f5197k.getClass().getName());
            }
        }
        if (window != null) {
            m3340n(window);
        }
        C1856s.m4115d();
    }

    /* renamed from: o */
    public static C0425h m3319o(Context context) {
        C0425h c0425h;
        C0425h c0425h2;
        if (Build.VERSION.SDK_INT >= 33 || (c0425h = AbstractC1437p.f5340d) == null) {
            return null;
        }
        C0425h m3401b = AbstractC1442u.m3401b(context.getApplicationContext().getResources().getConfiguration());
        C0426i c0426i = c0425h.f1496a;
        if (c0426i.f1497a.isEmpty()) {
            c0425h2 = C0425h.f1495b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < m3401b.f1496a.f1497a.size() + c0426i.f1497a.size()) {
                Locale locale = i < c0426i.f1497a.size() ? c0426i.f1497a.get(i) : m3401b.f1496a.f1497a.get(i - c0426i.f1497a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            c0425h2 = new C0425h(new C0426i(AbstractC0424g.m1019a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return c0425h2.f1496a.f1497a.isEmpty() ? m3401b : c0425h2;
    }

    /* renamed from: s */
    public static Configuration m3320s(Context context, int i, C0425h c0425h, Configuration configuration, boolean z2) {
        int i3 = i != 1 ? i != 2 ? z2 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (c0425h != null) {
            AbstractC1442u.m3403d(configuration2, c0425h);
        }
        return configuration2;
    }

    /* renamed from: A */
    public final void m3321A(int i) {
        this.f5189a0 = (1 << i) | this.f5189a0;
        if (this.f5188Z) {
            return;
        }
        View decorView = this.f5199m.getDecorView();
        RunnableC1438q runnableC1438q = this.f5190b0;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        decorView.postOnAnimation(runnableC1438q);
        this.f5188Z = true;
    }

    /* renamed from: B */
    public final int m3322B(Context context, int i) {
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return m3348x(context).mo2549h();
            }
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.f5187Y == null) {
                    this.f5187Y = new C1445x(this, context);
                }
                return this.f5187Y.mo2549h();
            }
        }
        return i;
    }

    /* renamed from: C */
    public final boolean m3323C() {
        InterfaceC1837i0 interfaceC1837i0;
        C1807X0 c1807x0;
        boolean z2 = this.f5177O;
        this.f5177O = false;
        C1408A m3349y = m3349y(0);
        if (m3349y.f5156m) {
            if (!z2) {
                m3343r(m3349y, true);
            }
            return true;
        }
        AbstractC1562a abstractC1562a = this.f5208v;
        if (abstractC1562a != null) {
            abstractC1562a.mo3357a();
            return true;
        }
        m3350z();
        C1421N c1421n = this.f5202p;
        if (c1421n == null || (interfaceC1837i0 = c1421n.f5252k) == null || (c1807x0 = ((C1820c1) interfaceC1837i0).f6314a.f3438M) == null || c1807x0.f6292c == null) {
            return false;
        }
        C1807X0 c1807x02 = ((C1820c1) interfaceC1837i0).f6314a.f3438M;
        C1670o c1670o = c1807x02 == null ? null : c1807x02.f6292c;
        if (c1670o != null) {
            c1670o.collapseActionView();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0173, code lost:
    
        if (r3.f6034g.getCount() > 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0153, code lost:
    
        if (r3 != null) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3324D(C1408A c1408a, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (c1408a.f5156m || this.f5180R) {
            return;
        }
        int i3 = c1408a.f5144a;
        Context context = this.f5198l;
        if (i3 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f5199m.getCallback();
        if (callback != null && !callback.onMenuOpened(i3, c1408a.f5151h)) {
            m3343r(c1408a, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !m3326F(c1408a, keyEvent)) {
            return;
        }
        C1447z c1447z = c1408a.f5148e;
        if (c1447z == null || c1408a.f5157n) {
            if (c1447z == null) {
                m3350z();
                C1421N c1421n = this.f5202p;
                Context m3372f0 = c1421n != null ? c1421n.m3372f0() : null;
                if (m3372f0 != null) {
                    context = m3372f0;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme newTheme = context.getResources().newTheme();
                newTheme.setTo(context.getTheme());
                newTheme.resolveAttribute(com.jarvis.assistant.R.attr.actionBarPopupTheme, typedValue, true);
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    newTheme.applyStyle(i4, true);
                }
                newTheme.resolveAttribute(com.jarvis.assistant.R.attr.panelMenuListTheme, typedValue, true);
                int i5 = typedValue.resourceId;
                if (i5 != 0) {
                    newTheme.applyStyle(i5, true);
                } else {
                    newTheme.applyStyle(com.jarvis.assistant.R.style.Theme_AppCompat_CompactMenu, true);
                }
                C1564c c1564c = new C1564c(context, 0);
                c1564c.getTheme().setTo(newTheme);
                c1408a.f5153j = c1564c;
                TypedArray obtainStyledAttributes = c1564c.obtainStyledAttributes(AbstractC1399a.f5112j);
                c1408a.f5145b = obtainStyledAttributes.getResourceId(86, 0);
                c1408a.f5147d = obtainStyledAttributes.getResourceId(1, 0);
                obtainStyledAttributes.recycle();
                c1408a.f5148e = new C1447z(this, c1408a.f5153j);
                c1408a.f5146c = 81;
            } else if (c1408a.f5157n && c1447z.getChildCount() > 0) {
                c1408a.f5148e.removeAllViews();
            }
            View view = c1408a.f5150g;
            if (view == null) {
                if (c1408a.f5151h != null) {
                    if (this.f5207u == null) {
                        this.f5207u = new C1439r(this, 3);
                    }
                    C1439r c1439r = this.f5207u;
                    if (c1408a.f5152i == null) {
                        C1664i c1664i = new C1664i(c1408a.f5153j);
                        c1408a.f5152i = c1664i;
                        c1664i.f6033f = c1439r;
                        MenuC1668m menuC1668m = c1408a.f5151h;
                        menuC1668m.m3754b(c1664i, menuC1668m.f6042a);
                    }
                    C1664i c1664i2 = c1408a.f5152i;
                    C1447z c1447z2 = c1408a.f5148e;
                    if (c1664i2.f6032e == null) {
                        c1664i2.f6032e = (ExpandedMenuView) c1664i2.f6030c.inflate(com.jarvis.assistant.R.layout.abc_expanded_menu_layout, (ViewGroup) c1447z2, false);
                        if (c1664i2.f6034g == null) {
                            c1664i2.f6034g = new C1663h(c1664i2);
                        }
                        c1664i2.f6032e.setAdapter((ListAdapter) c1664i2.f6034g);
                        c1664i2.f6032e.setOnItemClickListener(c1664i2);
                    }
                    ExpandedMenuView expandedMenuView = c1664i2.f6032e;
                    c1408a.f5149f = expandedMenuView;
                }
                c1408a.f5157n = true;
                return;
            }
            c1408a.f5149f = view;
            if (c1408a.f5149f != null) {
                if (c1408a.f5150g == null) {
                    C1664i c1664i3 = c1408a.f5152i;
                    if (c1664i3.f6034g == null) {
                        c1664i3.f6034g = new C1663h(c1664i3);
                    }
                }
                ViewGroup.LayoutParams layoutParams2 = c1408a.f5149f.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                }
                c1408a.f5148e.setBackgroundResource(c1408a.f5145b);
                ViewParent parent = c1408a.f5149f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(c1408a.f5149f);
                }
                c1408a.f5148e.addView(c1408a.f5149f, layoutParams2);
                if (!c1408a.f5149f.hasFocus()) {
                    c1408a.f5149f.requestFocus();
                }
            }
            c1408a.f5157n = true;
            return;
        }
        View view2 = c1408a.f5150g;
        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null && layoutParams.width == -1) {
            i = -1;
            c1408a.f5155l = false;
            WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams3.gravity = c1408a.f5146c;
            layoutParams3.windowAnimations = c1408a.f5147d;
            windowManager.addView(c1408a.f5148e, layoutParams3);
            c1408a.f5156m = true;
            if (i3 != 0) {
                m3328H();
                return;
            }
            return;
        }
        i = -2;
        c1408a.f5155l = false;
        WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
        layoutParams32.gravity = c1408a.f5146c;
        layoutParams32.windowAnimations = c1408a.f5147d;
        windowManager.addView(c1408a.f5148e, layoutParams32);
        c1408a.f5156m = true;
        if (i3 != 0) {
        }
    }

    /* renamed from: E */
    public final boolean m3325E(C1408A c1408a, int i, KeyEvent keyEvent) {
        MenuC1668m menuC1668m;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c1408a.f5154k || m3326F(c1408a, keyEvent)) && (menuC1668m = c1408a.f5151h) != null) {
            return menuC1668m.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* renamed from: F */
    public final boolean m3326F(C1408A c1408a, KeyEvent keyEvent) {
        InterfaceC1834h0 interfaceC1834h0;
        InterfaceC1834h0 interfaceC1834h02;
        Resources.Theme theme;
        InterfaceC1834h0 interfaceC1834h03;
        InterfaceC1834h0 interfaceC1834h04;
        if (this.f5180R) {
            return false;
        }
        if (c1408a.f5154k) {
            return true;
        }
        C1408A c1408a2 = this.f5176N;
        if (c1408a2 != null && c1408a2 != c1408a) {
            m3343r(c1408a2, false);
        }
        Window.Callback callback = this.f5199m.getCallback();
        int i = c1408a.f5144a;
        if (callback != null) {
            c1408a.f5150g = callback.onCreatePanelView(i);
        }
        boolean z2 = i == 0 || i == 108;
        if (z2 && (interfaceC1834h04 = this.f5205s) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1834h04;
            actionBarOverlayLayout.m2112k();
            ((C1820c1) actionBarOverlayLayout.f3334f).f6325l = true;
        }
        if (c1408a.f5150g == null) {
            MenuC1668m menuC1668m = c1408a.f5151h;
            if (menuC1668m == null || c1408a.f5158o) {
                if (menuC1668m == null) {
                    Context context = this.f5198l;
                    if ((i == 0 || i == 108) && this.f5205s != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(com.jarvis.assistant.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(com.jarvis.assistant.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme2.resolveAttribute(com.jarvis.assistant.R.attr.actionBarWidgetTheme, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            C1564c c1564c = new C1564c(context, 0);
                            c1564c.getTheme().setTo(theme);
                            context = c1564c;
                        }
                    }
                    MenuC1668m menuC1668m2 = new MenuC1668m(context);
                    menuC1668m2.f6046e = this;
                    MenuC1668m menuC1668m3 = c1408a.f5151h;
                    if (menuC1668m2 != menuC1668m3) {
                        if (menuC1668m3 != null) {
                            menuC1668m3.m3762r(c1408a.f5152i);
                        }
                        c1408a.f5151h = menuC1668m2;
                        C1664i c1664i = c1408a.f5152i;
                        if (c1664i != null) {
                            menuC1668m2.m3754b(c1664i, menuC1668m2.f6042a);
                        }
                    }
                    if (c1408a.f5151h == null) {
                        return false;
                    }
                }
                if (z2 && (interfaceC1834h02 = this.f5205s) != null) {
                    if (this.f5206t == null) {
                        this.f5206t = new C1439r(this, 2);
                    }
                    ((ActionBarOverlayLayout) interfaceC1834h02).m2113l(c1408a.f5151h, this.f5206t);
                }
                c1408a.f5151h.m3767w();
                if (!callback.onCreatePanelMenu(i, c1408a.f5151h)) {
                    MenuC1668m menuC1668m4 = c1408a.f5151h;
                    if (menuC1668m4 != null) {
                        if (menuC1668m4 != null) {
                            menuC1668m4.m3762r(c1408a.f5152i);
                        }
                        c1408a.f5151h = null;
                    }
                    if (z2 && (interfaceC1834h0 = this.f5205s) != null) {
                        ((ActionBarOverlayLayout) interfaceC1834h0).m2113l(null, this.f5206t);
                    }
                    return false;
                }
                c1408a.f5158o = false;
            }
            c1408a.f5151h.m3767w();
            Bundle bundle = c1408a.f5159p;
            if (bundle != null) {
                c1408a.f5151h.m3763s(bundle);
                c1408a.f5159p = null;
            }
            if (!callback.onPreparePanel(0, c1408a.f5150g, c1408a.f5151h)) {
                if (z2 && (interfaceC1834h03 = this.f5205s) != null) {
                    ((ActionBarOverlayLayout) interfaceC1834h03).m2113l(null, this.f5206t);
                }
                c1408a.f5151h.m3766v();
                return false;
            }
            c1408a.f5151h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            c1408a.f5151h.m3766v();
        }
        c1408a.f5154k = true;
        c1408a.f5155l = false;
        this.f5176N = c1408a;
        return true;
    }

    /* renamed from: G */
    public final void m3327G() {
        if (this.f5163A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: H */
    public final void m3328H() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z2 = false;
            if (this.f5195g0 != null && (m3349y(0).f5156m || this.f5208v != null)) {
                z2 = true;
            }
            if (z2 && this.f5196h0 == null) {
                this.f5196h0 = AbstractC1443v.m3405b(this.f5195g0, this);
            } else {
                if (z2 || (onBackInvokedCallback = this.f5196h0) == null) {
                    return;
                }
                AbstractC1443v.m3406c(this.f5195g0, onBackInvokedCallback);
                this.f5196h0 = null;
            }
        }
    }

    @Override // p120h.AbstractC1437p
    /* renamed from: a */
    public final void mo3329a() {
        LayoutInflater from = LayoutInflater.from(this.f5198l);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else {
            if (from.getFactory2() instanceof LayoutInflaterFactory2C1409B) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // p138m.InterfaceC1666k
    /* renamed from: c */
    public final boolean mo3330c(MenuC1668m menuC1668m, MenuItem menuItem) {
        C1408A c1408a;
        Window.Callback callback = this.f5199m.getCallback();
        if (callback != null && !this.f5180R) {
            MenuC1668m mo3737k = menuC1668m.mo3737k();
            C1408A[] c1408aArr = this.f5175M;
            int length = c1408aArr != null ? c1408aArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    c1408a = c1408aArr[i];
                    if (c1408a != null && c1408a.f5151h == mo3737k) {
                        break;
                    }
                    i++;
                } else {
                    c1408a = null;
                    break;
                }
            }
            if (c1408a != null) {
                return callback.onMenuItemSelected(c1408a.f5144a, menuItem);
            }
        }
        return false;
    }

    @Override // p120h.AbstractC1437p
    /* renamed from: d */
    public final void mo3331d() {
        String str;
        this.f5178P = true;
        m3339m(false, true);
        m3347w();
        Object obj = this.f5197k;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = AbstractC0145f.m309c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                C1421N c1421n = this.f5202p;
                if (c1421n == null) {
                    this.f5191c0 = true;
                } else {
                    c1421n.m3374h0(true);
                }
            }
            synchronized (AbstractC1437p.f5345i) {
                AbstractC1437p.m3395f(this);
                AbstractC1437p.f5344h.add(new WeakReference(this));
            }
        }
        this.f5181S = new Configuration(this.f5198l.getResources().getConfiguration());
        this.f5179Q = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // p120h.AbstractC1437p
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3332e() {
        C1445x c1445x;
        C1445x c1445x2;
        if (this.f5197k instanceof Activity) {
            synchronized (AbstractC1437p.f5345i) {
                AbstractC1437p.m3395f(this);
            }
        }
        if (this.f5188Z) {
            this.f5199m.getDecorView().removeCallbacks(this.f5190b0);
        }
        this.f5180R = true;
        if (this.f5182T != -100) {
            Object obj = this.f5197k;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f5160i0.put(this.f5197k.getClass().getName(), Integer.valueOf(this.f5182T));
                c1445x = this.f5186X;
                if (c1445x != null) {
                    c1445x.m2544c();
                }
                c1445x2 = this.f5187Y;
                if (c1445x2 == null) {
                    c1445x2.m2544c();
                    return;
                }
                return;
            }
        }
        f5160i0.remove(this.f5197k.getClass().getName());
        c1445x = this.f5186X;
        if (c1445x != null) {
        }
        c1445x2 = this.f5187Y;
        if (c1445x2 == null) {
        }
    }

    @Override // p120h.AbstractC1437p
    /* renamed from: g */
    public final boolean mo3333g(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.f5173K && i == 108) {
            return false;
        }
        if (this.f5169G && i == 1) {
            this.f5169G = false;
        }
        if (i == 1) {
            m3327G();
            this.f5173K = true;
            return true;
        }
        if (i == 2) {
            m3327G();
            this.f5167E = true;
            return true;
        }
        if (i == 5) {
            m3327G();
            this.f5168F = true;
            return true;
        }
        if (i == 10) {
            m3327G();
            this.f5171I = true;
            return true;
        }
        if (i == 108) {
            m3327G();
            this.f5169G = true;
            return true;
        }
        if (i != 109) {
            return this.f5199m.requestFeature(i);
        }
        m3327G();
        this.f5170H = true;
        return true;
    }

    @Override // p120h.AbstractC1437p
    /* renamed from: h */
    public final void mo3334h(int i) {
        m3346v();
        ViewGroup viewGroup = (ViewGroup) this.f5164B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f5198l).inflate(i, viewGroup);
        this.f5200n.m3407a(this.f5199m.getCallback());
    }

    @Override // p120h.AbstractC1437p
    /* renamed from: i */
    public final void mo3335i(View view) {
        m3346v();
        ViewGroup viewGroup = (ViewGroup) this.f5164B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f5200n.m3407a(this.f5199m.getCallback());
    }

    @Override // p120h.AbstractC1437p
    /* renamed from: j */
    public final void mo3336j(View view, ViewGroup.LayoutParams layoutParams) {
        m3346v();
        ViewGroup viewGroup = (ViewGroup) this.f5164B.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f5200n.m3407a(this.f5199m.getCallback());
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r6.m4098j() != false) goto L20;
     */
    @Override // p138m.InterfaceC1666k
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3337k(MenuC1668m menuC1668m) {
        ActionMenuView actionMenuView;
        C1840k c1840k;
        C1840k c1840k2;
        C1840k c1840k3;
        InterfaceC1834h0 interfaceC1834h0 = this.f5205s;
        if (interfaceC1834h0 != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1834h0;
            actionBarOverlayLayout.m2112k();
            Toolbar toolbar = ((C1820c1) actionBarOverlayLayout.f3334f).f6314a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f3444b) != null && actionMenuView.f3359t) {
                if (ViewConfiguration.get(this.f5198l).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f5205s;
                    actionBarOverlayLayout2.m2112k();
                    ActionMenuView actionMenuView2 = ((C1820c1) actionBarOverlayLayout2.f3334f).f6314a.f3444b;
                    if (actionMenuView2 != null) {
                        C1840k c1840k4 = actionMenuView2.f3360u;
                        if (c1840k4 != null) {
                            if (c1840k4.f6381v == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f5199m.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f5205s;
                actionBarOverlayLayout3.m2112k();
                ActionMenuView actionMenuView3 = ((C1820c1) actionBarOverlayLayout3.f3334f).f6314a.f3444b;
                if ((actionMenuView3 == null || (c1840k3 = actionMenuView3.f3360u) == null || !c1840k3.m4098j()) ? false : true) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f5205s;
                    actionBarOverlayLayout4.m2112k();
                    ActionMenuView actionMenuView4 = ((C1820c1) actionBarOverlayLayout4.f3334f).f6314a.f3444b;
                    if (actionMenuView4 != null && (c1840k2 = actionMenuView4.f3360u) != null) {
                        c1840k2.m4097e();
                    }
                    if (this.f5180R) {
                        return;
                    }
                    callback.onPanelClosed(108, m3349y(0).f5151h);
                    return;
                }
                if (callback == null || this.f5180R) {
                    return;
                }
                if (this.f5188Z && (1 & this.f5189a0) != 0) {
                    View decorView = this.f5199m.getDecorView();
                    RunnableC1438q runnableC1438q = this.f5190b0;
                    decorView.removeCallbacks(runnableC1438q);
                    runnableC1438q.run();
                }
                C1408A m3349y = m3349y(0);
                MenuC1668m menuC1668m2 = m3349y.f5151h;
                if (menuC1668m2 == null || m3349y.f5158o || !callback.onPreparePanel(0, m3349y.f5150g, menuC1668m2)) {
                    return;
                }
                callback.onMenuOpened(108, m3349y.f5151h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) this.f5205s;
                actionBarOverlayLayout5.m2112k();
                ActionMenuView actionMenuView5 = ((C1820c1) actionBarOverlayLayout5.f3334f).f6314a.f3444b;
                if (actionMenuView5 == null || (c1840k = actionMenuView5.f3360u) == null) {
                    return;
                }
                c1840k.m4099l();
                return;
            }
        }
        C1408A m3349y2 = m3349y(0);
        m3349y2.f5157n = true;
        m3343r(m3349y2, false);
        m3324D(m3349y2, null);
    }

    @Override // p120h.AbstractC1437p
    /* renamed from: l */
    public final void mo3338l(CharSequence charSequence) {
        this.f5204r = charSequence;
        InterfaceC1834h0 interfaceC1834h0 = this.f5205s;
        if (interfaceC1834h0 != null) {
            interfaceC1834h0.setWindowTitle(charSequence);
            return;
        }
        C1421N c1421n = this.f5202p;
        if (c1421n == null) {
            TextView textView = this.f5165C;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        C1820c1 c1820c1 = (C1820c1) c1421n.f5252k;
        if (c1820c1.f6320g) {
            return;
        }
        c1820c1.f6321h = charSequence;
        if ((c1820c1.f6315b & 8) != 0) {
            Toolbar toolbar = c1820c1.f6314a;
            toolbar.setTitle(charSequence);
            if (c1820c1.f6320g) {
                AbstractC0521P.m1225m(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01aa  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m3339m(boolean z2, boolean z3) {
        int i;
        Configuration configuration;
        C0425h m3401b;
        int i3;
        boolean z4;
        Activity activity;
        if (this.f5180R) {
            return false;
        }
        int i4 = this.f5182T;
        if (i4 == -100) {
            i4 = AbstractC1437p.f5339c;
        }
        Context context = this.f5198l;
        int m3322B = m3322B(context, i4);
        int i5 = Build.VERSION.SDK_INT;
        C0425h m3319o = i5 < 33 ? m3319o(context) : null;
        if (!z3 && m3319o != null) {
            m3319o = AbstractC1442u.m3401b(context.getResources().getConfiguration());
        }
        Configuration m3320s = m3320s(context, m3322B, m3319o, null, false);
        boolean z5 = this.f5185W;
        Object obj = this.f5197k;
        boolean z6 = true;
        if (!z5 && (obj instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
                configuration = this.f5181S;
                if (configuration == null) {
                    configuration = context.getResources().getConfiguration();
                }
                int i6 = configuration.uiMode & 48;
                int i7 = m3320s.uiMode & 48;
                C0425h m3401b2 = AbstractC1442u.m3401b(configuration);
                m3401b = m3319o != null ? null : AbstractC1442u.m3401b(m3320s);
                i3 = i6 == i7 ? 512 : 0;
                if (m3401b != null && !m3401b2.equals(m3401b)) {
                    i3 |= 8196;
                }
                if (((~i) & i3) != 0 && z2 && this.f5178P && ((f5162k0 || this.f5179Q) && (obj instanceof Activity))) {
                    activity = (Activity) obj;
                    if (!activity.isChild()) {
                        int i8 = Build.VERSION.SDK_INT;
                        if (i8 >= 31 && (i3 & 8192) != 0) {
                            activity.getWindow().getDecorView().setLayoutDirection(m3320s.getLayoutDirection());
                        }
                        if (i8 >= 28) {
                            activity.recreate();
                        } else {
                            new Handler(activity.getMainLooper()).post(new RunnableC0140a(0, activity));
                        }
                        z4 = true;
                        if (!z4 || i3 == 0) {
                            z6 = z4;
                        } else {
                            boolean z7 = (i3 & i) == i3;
                            Resources resources = context.getResources();
                            Configuration configuration2 = new Configuration(resources.getConfiguration());
                            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i7;
                            if (m3401b != null) {
                                AbstractC1442u.m3403d(configuration2, m3401b);
                            }
                            resources.updateConfiguration(configuration2, null);
                            int i9 = this.f5183U;
                            if (i9 != 0) {
                                context.setTheme(i9);
                                context.getTheme().applyStyle(this.f5183U, true);
                            }
                            if (z7 && (obj instanceof Activity)) {
                                Activity activity2 = (Activity) obj;
                                if (activity2 instanceof InterfaceC1055v) {
                                    if (((InterfaceC1055v) activity2).mo2203e().f3674d.compareTo(EnumC1048o.f3660d) >= 0) {
                                        activity2.onConfigurationChanged(configuration2);
                                    }
                                } else if (this.f5179Q && !this.f5180R) {
                                    activity2.onConfigurationChanged(configuration2);
                                }
                            }
                        }
                        if (z6 && (obj instanceof AbstractActivityC1430i)) {
                            if ((i3 & 512) != 0) {
                            }
                            if ((i3 & 4) != 0) {
                            }
                        }
                        if (m3401b != null) {
                            AbstractC1442u.m3402c(AbstractC1442u.m3401b(context.getResources().getConfiguration()));
                        }
                        if (i4 == 0) {
                            m3348x(context).m2552m();
                        } else {
                            C1445x c1445x = this.f5186X;
                            if (c1445x != null) {
                                c1445x.m2544c();
                            }
                        }
                        if (i4 == 3) {
                            if (this.f5187Y == null) {
                                this.f5187Y = new C1445x(this, context);
                            }
                            this.f5187Y.m2552m();
                        } else {
                            C1445x c1445x2 = this.f5187Y;
                            if (c1445x2 != null) {
                                c1445x2.m2544c();
                            }
                        }
                        return z6;
                    }
                }
                z4 = false;
                if (z4) {
                }
                z6 = z4;
                if (z6) {
                    if ((i3 & 512) != 0) {
                    }
                    if ((i3 & 4) != 0) {
                    }
                }
                if (m3401b != null) {
                }
                if (i4 == 0) {
                }
                if (i4 == 3) {
                }
                return z6;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), i5 >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.f5184V = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                this.f5184V = 0;
            }
        }
        this.f5185W = true;
        i = this.f5184V;
        configuration = this.f5181S;
        if (configuration == null) {
        }
        int i62 = configuration.uiMode & 48;
        int i72 = m3320s.uiMode & 48;
        C0425h m3401b22 = AbstractC1442u.m3401b(configuration);
        if (m3319o != null) {
        }
        if (i62 == i72) {
        }
        if (m3401b != null) {
            i3 |= 8196;
        }
        if (((~i) & i3) != 0) {
            activity = (Activity) obj;
            if (!activity.isChild()) {
            }
        }
        z4 = false;
        if (z4) {
        }
        z6 = z4;
        if (z6) {
        }
        if (m3401b != null) {
        }
        if (i4 == 0) {
        }
        if (i4 == 3) {
        }
        return z6;
    }

    /* renamed from: n */
    public final void m3340n(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f5199m != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof WindowCallbackC1444w) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        WindowCallbackC1444w windowCallbackC1444w = new WindowCallbackC1444w(this, callback);
        this.f5200n = windowCallbackC1444w;
        window.setCallback(windowCallbackC1444w);
        int[] iArr = f5161j0;
        Context context = this.f5198l;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            C1856s m4113a = C1856s.m4113a();
            synchronized (m4113a) {
                drawable = m4113a.f6429a.m4037d(context, resourceId, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.f5199m = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f5195g0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f5196h0) != null) {
            AbstractC1443v.m3406c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f5196h0 = null;
        }
        Object obj = this.f5197k;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f5195g0 = AbstractC1443v.m3404a(activity);
                m3328H();
            }
        }
        this.f5195g0 = null;
        m3328H();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0115, code lost:
    
        if (r2.equals("ImageButton") == false) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v3 */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View c1765c;
        int i;
        String str2 = str;
        char c3 = 4;
        View view2 = null;
        if (this.f5194f0 == null) {
            int[] iArr = AbstractC1399a.f5112j;
            Context context2 = this.f5198l;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = obtainStyledAttributes.getString(116);
            obtainStyledAttributes.recycle();
            if (string == null) {
                this.f5194f0 = new C1414G();
            } else {
                try {
                    this.f5194f0 = (C1414G) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f5194f0 = new C1414G();
                }
            }
        }
        C1414G c1414g = this.f5194f0;
        int i3 = AbstractC1826e1.f6342a;
        c1414g.getClass();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC1399a.f5127y, 0, 0);
        int resourceId = obtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes2.recycle();
        Context c1564c = (resourceId == 0 || ((context instanceof C1564c) && ((C1564c) context).f5541a == resourceId)) ? context : new C1564c(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                if (str2.equals("RatingBar")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case -1455429095:
                if (str2.equals("CheckedTextView")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case -1346021293:
                if (str2.equals("MultiAutoCompleteTextView")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case -938935918:
                if (str2.equals("TextView")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case -937446323:
                break;
            case -658531749:
                if (str2.equals("SeekBar")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            case -339785223:
                if (str2.equals("Spinner")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case 776382189:
                if (str2.equals("RadioButton")) {
                    c3 = 7;
                    break;
                }
                c3 = 65535;
                break;
            case 799298502:
                if (str2.equals("ToggleButton")) {
                    c3 = '\b';
                    break;
                }
                c3 = 65535;
                break;
            case 1125864064:
                if (str2.equals("ImageView")) {
                    c3 = '\t';
                    break;
                }
                c3 = 65535;
                break;
            case 1413872058:
                if (str2.equals("AutoCompleteTextView")) {
                    c3 = '\n';
                    break;
                }
                c3 = 65535;
                break;
            case 1601505219:
                if (str2.equals("CheckBox")) {
                    c3 = 11;
                    break;
                }
                c3 = 65535;
                break;
            case 1666676343:
                if (str2.equals("EditText")) {
                    c3 = '\f';
                    break;
                }
                c3 = 65535;
                break;
            case 2001146706:
                if (str2.equals("Button")) {
                    c3 = '\r';
                    break;
                }
                c3 = 65535;
                break;
            default:
                c3 = 65535;
                break;
        }
        switch (c3) {
            case 0:
                c1765c = new C1765C(c1564c, attributeSet);
                break;
            case 1:
                c1765c = new C1854r(c1564c, attributeSet);
                break;
            case 2:
                c1765c = new C1868y(c1564c, attributeSet);
                break;
            case 3:
                c1765c = c1414g.mo2664e(c1564c, attributeSet);
                break;
            case 4:
                c1765c = new C1864w(c1564c, attributeSet, com.jarvis.assistant.R.attr.imageButtonStyle);
                break;
            case 5:
                c1765c = new C1769E(c1564c, attributeSet);
                break;
            case 6:
                c1765c = new C1789O(c1564c, attributeSet);
                break;
            case Platform.AIX /* 7 */:
                c1765c = c1414g.mo2663d(c1564c, attributeSet);
                break;
            case Platform.ANDROID /* 8 */:
                c1765c = new C1828f0(c1564c, attributeSet);
                break;
            case Platform.GNU /* 9 */:
                c1765c = new C1866x(c1564c, attributeSet, 0);
                break;
            case '\n':
                c1765c = c1414g.mo2660a(c1564c, attributeSet);
                break;
            case Platform.NETBSD /* 11 */:
                c1765c = c1414g.mo2662c(c1564c, attributeSet);
                break;
            case '\f':
                c1765c = new C1860u(c1564c, attributeSet);
                break;
            case '\r':
                c1765c = c1414g.mo2661b(c1564c, attributeSet);
                break;
            default:
                c1765c = null;
                break;
        }
        if (c1765c == null && context != c1564c) {
            Object[] objArr = c1414g.f5227a;
            if (str2.equals("view")) {
                str2 = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = c1564c;
                objArr[1] = attributeSet;
                if (-1 == str2.indexOf(46)) {
                    int i4 = 0;
                    while (true) {
                        String[] strArr = C1414G.f5225g;
                        if (i4 < 3) {
                            View m3354f = c1414g.m3354f(c1564c, str2, strArr[i4]);
                            if (m3354f != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = m3354f;
                            } else {
                                i4++;
                            }
                        }
                    }
                } else {
                    View m3354f2 = c1414g.m3354f(c1564c, str2, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = m3354f2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            c1765c = view2;
        }
        if (c1765c != null) {
            Context context3 = c1765c.getContext();
            if ((context3 instanceof ContextWrapper) && c1765c.hasOnClickListeners()) {
                TypedArray obtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, C1414G.f5221c);
                String string2 = obtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    c1765c.setOnClickListener(new ViewOnClickListenerC1413F(c1765c, string2));
                }
                obtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes4 = c1564c.obtainStyledAttributes(attributeSet, C1414G.f5222d);
                if (obtainStyledAttributes4.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    i = 0;
                    new C0581z(com.jarvis.assistant.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).m1137f(c1765c, Boolean.valueOf(z2));
                } else {
                    i = 0;
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = c1564c.obtainStyledAttributes(attributeSet, C1414G.f5223e);
                if (obtainStyledAttributes5.hasValue(i)) {
                    AbstractC0521P.m1225m(c1765c, obtainStyledAttributes5.getString(i));
                }
                obtainStyledAttributes5.recycle();
                TypedArray obtainStyledAttributes6 = c1564c.obtainStyledAttributes(attributeSet, C1414G.f5224f);
                if (obtainStyledAttributes6.hasValue(i)) {
                    boolean z3 = obtainStyledAttributes6.getBoolean(i, i);
                    WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                    new C0581z(com.jarvis.assistant.R.id.tag_screen_reader_focusable, Boolean.class, i, 28, 0).m1137f(c1765c, Boolean.valueOf(z3));
                }
                obtainStyledAttributes6.recycle();
            }
        }
        return c1765c;
    }

    /* renamed from: p */
    public final void m3341p(int i, C1408A c1408a, MenuC1668m menuC1668m) {
        if (menuC1668m == null) {
            if (c1408a == null && i >= 0) {
                C1408A[] c1408aArr = this.f5175M;
                if (i < c1408aArr.length) {
                    c1408a = c1408aArr[i];
                }
            }
            if (c1408a != null) {
                menuC1668m = c1408a.f5151h;
            }
        }
        if ((c1408a == null || c1408a.f5156m) && !this.f5180R) {
            WindowCallbackC1444w windowCallbackC1444w = this.f5200n;
            Window.Callback callback = this.f5199m.getCallback();
            windowCallbackC1444w.getClass();
            try {
                windowCallbackC1444w.f5356e = true;
                callback.onPanelClosed(i, menuC1668m);
            } finally {
                windowCallbackC1444w.f5356e = false;
            }
        }
    }

    /* renamed from: q */
    public final void m3342q(MenuC1668m menuC1668m) {
        C1840k c1840k;
        if (this.f5174L) {
            return;
        }
        this.f5174L = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f5205s;
        actionBarOverlayLayout.m2112k();
        ActionMenuView actionMenuView = ((C1820c1) actionBarOverlayLayout.f3334f).f6314a.f3444b;
        if (actionMenuView != null && (c1840k = actionMenuView.f3360u) != null) {
            c1840k.m4097e();
            C1830g c1830g = c1840k.f6380u;
            if (c1830g != null && c1830g.m3776b()) {
                c1830g.f6118i.dismiss();
            }
        }
        Window.Callback callback = this.f5199m.getCallback();
        if (callback != null && !this.f5180R) {
            callback.onPanelClosed(108, menuC1668m);
        }
        this.f5174L = false;
    }

    /* renamed from: r */
    public final void m3343r(C1408A c1408a, boolean z2) {
        C1447z c1447z;
        InterfaceC1834h0 interfaceC1834h0;
        C1840k c1840k;
        if (z2 && c1408a.f5144a == 0 && (interfaceC1834h0 = this.f5205s) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1834h0;
            actionBarOverlayLayout.m2112k();
            ActionMenuView actionMenuView = ((C1820c1) actionBarOverlayLayout.f3334f).f6314a.f3444b;
            if (actionMenuView != null && (c1840k = actionMenuView.f3360u) != null && c1840k.m4098j()) {
                m3342q(c1408a.f5151h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f5198l.getSystemService("window");
        if (windowManager != null && c1408a.f5156m && (c1447z = c1408a.f5148e) != null) {
            windowManager.removeView(c1447z);
            if (z2) {
                m3341p(c1408a.f5144a, c1408a, null);
            }
        }
        c1408a.f5154k = false;
        c1408a.f5155l = false;
        c1408a.f5156m = false;
        c1408a.f5149f = null;
        c1408a.f5157n = true;
        if (this.f5176N == c1408a) {
            this.f5176N = null;
        }
        if (c1408a.f5144a == 0) {
            m3328H();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00db, code lost:
    
        if (r7.m4097e() != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0101, code lost:
    
        if (r7.m4099l() != false) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m3344t(KeyEvent keyEvent) {
        View decorView;
        boolean z2;
        boolean z3;
        ActionMenuView actionMenuView;
        C1840k c1840k;
        Object obj = this.f5197k;
        if (((obj instanceof InterfaceC0549j) || (obj instanceof DialogC1411D)) && (decorView = this.f5199m.getDecorView()) != null && AbstractC0979a.m2055r(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82) {
            WindowCallbackC1444w windowCallbackC1444w = this.f5200n;
            Window.Callback callback = this.f5199m.getCallback();
            windowCallbackC1444w.getClass();
            try {
                windowCallbackC1444w.f5355d = true;
                if (callback.dispatchKeyEvent(keyEvent)) {
                    return true;
                }
            } finally {
                windowCallbackC1444w.f5355d = false;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.f5177O = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                C1408A m3349y = m3349y(0);
                if (m3349y.f5156m) {
                    return true;
                }
                m3326F(m3349y, keyEvent);
                return true;
            }
        } else if (keyCode != 4) {
            if (keyCode == 82) {
                if (this.f5208v != null) {
                    return true;
                }
                C1408A m3349y2 = m3349y(0);
                InterfaceC1834h0 interfaceC1834h0 = this.f5205s;
                Context context = this.f5198l;
                if (interfaceC1834h0 != null) {
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1834h0;
                    actionBarOverlayLayout.m2112k();
                    Toolbar toolbar = ((C1820c1) actionBarOverlayLayout.f3334f).f6314a;
                    if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f3444b) != null && actionMenuView.f3359t && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                        ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f5205s;
                        actionBarOverlayLayout2.m2112k();
                        ActionMenuView actionMenuView2 = ((C1820c1) actionBarOverlayLayout2.f3334f).f6314a.f3444b;
                        if (actionMenuView2 == null || (c1840k = actionMenuView2.f3360u) == null || !c1840k.m4098j()) {
                            if (!this.f5180R && m3326F(m3349y2, keyEvent)) {
                                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f5205s;
                                actionBarOverlayLayout3.m2112k();
                                ActionMenuView actionMenuView3 = ((C1820c1) actionBarOverlayLayout3.f3334f).f6314a.f3444b;
                                if (actionMenuView3 != null) {
                                    C1840k c1840k2 = actionMenuView3.f3360u;
                                    if (c1840k2 != null) {
                                    }
                                }
                            }
                            z2 = false;
                        } else {
                            ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f5205s;
                            actionBarOverlayLayout4.m2112k();
                            ActionMenuView actionMenuView4 = ((C1820c1) actionBarOverlayLayout4.f3334f).f6314a.f3444b;
                            if (actionMenuView4 != null) {
                                C1840k c1840k3 = actionMenuView4.f3360u;
                                if (c1840k3 != null) {
                                }
                            }
                            z2 = false;
                        }
                        if (z2) {
                            return true;
                        }
                        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                        if (audioManager != null) {
                            audioManager.playSoundEffect(0);
                            return true;
                        }
                        Log.w("AppCompatDelegate", "Couldn't get audio manager");
                        return true;
                    }
                }
                boolean z4 = m3349y2.f5156m;
                if (z4 || m3349y2.f5155l) {
                    m3343r(m3349y2, true);
                    z2 = z4;
                    if (z2) {
                    }
                } else {
                    if (m3349y2.f5154k) {
                        if (m3349y2.f5158o) {
                            m3349y2.f5154k = false;
                            z3 = m3326F(m3349y2, keyEvent);
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            m3324D(m3349y2, keyEvent);
                            z2 = true;
                            if (z2) {
                            }
                        }
                    }
                    z2 = false;
                    if (z2) {
                    }
                }
            }
        } else if (m3323C()) {
            return true;
        }
        return false;
    }

    /* renamed from: u */
    public final void m3345u(int i) {
        C1408A m3349y = m3349y(i);
        if (m3349y.f5151h != null) {
            Bundle bundle = new Bundle();
            m3349y.f5151h.m3764t(bundle);
            if (bundle.size() > 0) {
                m3349y.f5159p = bundle;
            }
            m3349y.f5151h.m3767w();
            m3349y.f5151h.clear();
        }
        m3349y.f5158o = true;
        m3349y.f5157n = true;
        if ((i == 108 || i == 0) && this.f5205s != null) {
            C1408A m3349y2 = m3349y(0);
            m3349y2.f5154k = false;
            m3326F(m3349y2, null);
        }
    }

    /* renamed from: v */
    public final void m3346v() {
        ViewGroup viewGroup;
        int i = 1;
        int i3 = 0;
        if (this.f5163A) {
            return;
        }
        int[] iArr = AbstractC1399a.f5112j;
        Context context = this.f5198l;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(117)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(126, false)) {
            mo3333g(1);
        } else if (obtainStyledAttributes.getBoolean(117, false)) {
            mo3333g(108);
        }
        if (obtainStyledAttributes.getBoolean(118, false)) {
            mo3333g(109);
        }
        if (obtainStyledAttributes.getBoolean(119, false)) {
            mo3333g(10);
        }
        this.f5172J = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        m3347w();
        this.f5199m.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        if (this.f5173K) {
            viewGroup = this.f5171I ? (ViewGroup) from.inflate(com.jarvis.assistant.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(com.jarvis.assistant.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f5172J) {
            viewGroup = (ViewGroup) from.inflate(com.jarvis.assistant.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f5170H = false;
            this.f5169G = false;
        } else if (this.f5169G) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.jarvis.assistant.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C1564c(context, typedValue.resourceId) : context).inflate(com.jarvis.assistant.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC1834h0 interfaceC1834h0 = (InterfaceC1834h0) viewGroup.findViewById(com.jarvis.assistant.R.id.decor_content_parent);
            this.f5205s = interfaceC1834h0;
            interfaceC1834h0.setWindowCallback(this.f5199m.getCallback());
            if (this.f5170H) {
                ((ActionBarOverlayLayout) this.f5205s).m2111j(109);
            }
            if (this.f5167E) {
                ((ActionBarOverlayLayout) this.f5205s).m2111j(2);
            }
            if (this.f5168F) {
                ((ActionBarOverlayLayout) this.f5205s).m2111j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f5169G + ", windowActionBarOverlay: " + this.f5170H + ", android:windowIsFloating: " + this.f5172J + ", windowActionModeOverlay: " + this.f5171I + ", windowNoTitle: " + this.f5173K + " }");
        }
        C1439r c1439r = new C1439r(this, i3);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        AbstractC0510E.m1162u(viewGroup, c1439r);
        if (this.f5205s == null) {
            this.f5165C = (TextView) viewGroup.findViewById(com.jarvis.assistant.R.id.title);
        }
        boolean z2 = AbstractC1835h1.f6349a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e3) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e3);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.jarvis.assistant.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f5199m.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f5199m.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C1439r(this, i));
        this.f5164B = viewGroup;
        Object obj = this.f5197k;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f5204r;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC1834h0 interfaceC1834h02 = this.f5205s;
            if (interfaceC1834h02 != null) {
                interfaceC1834h02.setWindowTitle(title);
            } else {
                C1421N c1421n = this.f5202p;
                if (c1421n != null) {
                    C1820c1 c1820c1 = (C1820c1) c1421n.f5252k;
                    if (!c1820c1.f6320g) {
                        c1820c1.f6321h = title;
                        if ((c1820c1.f6315b & 8) != 0) {
                            Toolbar toolbar = c1820c1.f6314a;
                            toolbar.setTitle(title);
                            if (c1820c1.f6320g) {
                                AbstractC0521P.m1225m(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.f5165C;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f5164B.findViewById(R.id.content);
        View decorView = this.f5199m.getDecorView();
        contentFrameLayout2.f3376h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(122)) {
            obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(120)) {
            obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(121)) {
            obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f5163A = true;
        C1408A m3349y = m3349y(0);
        if (this.f5180R || m3349y.f5151h != null) {
            return;
        }
        m3321A(108);
    }

    /* renamed from: w */
    public final void m3347w() {
        if (this.f5199m == null) {
            Object obj = this.f5197k;
            if (obj instanceof Activity) {
                m3340n(((Activity) obj).getWindow());
            }
        }
        if (this.f5199m == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* renamed from: x */
    public final AbstractC1186f m3348x(Context context) {
        if (this.f5186X == null) {
            if (C0247h.f883e == null) {
                Context applicationContext = context.getApplicationContext();
                C0247h.f883e = new C0247h(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f5186X = new C1445x(this, C0247h.f883e);
        }
        return this.f5186X;
    }

    /* renamed from: y */
    public final C1408A m3349y(int i) {
        C1408A[] c1408aArr = this.f5175M;
        if (c1408aArr == null || c1408aArr.length <= i) {
            C1408A[] c1408aArr2 = new C1408A[i + 1];
            if (c1408aArr != null) {
                System.arraycopy(c1408aArr, 0, c1408aArr2, 0, c1408aArr.length);
            }
            this.f5175M = c1408aArr2;
            c1408aArr = c1408aArr2;
        }
        C1408A c1408a = c1408aArr[i];
        if (c1408a != null) {
            return c1408a;
        }
        C1408A c1408a2 = new C1408A();
        c1408a2.f5144a = i;
        c1408a2.f5157n = false;
        c1408aArr[i] = c1408a2;
        return c1408a2;
    }

    /* renamed from: z */
    public final void m3350z() {
        m3346v();
        if (this.f5169G && this.f5202p == null) {
            Object obj = this.f5197k;
            if (obj instanceof Activity) {
                this.f5202p = new C1421N((Activity) obj, this.f5170H);
            } else if (obj instanceof Dialog) {
                this.f5202p = new C1421N((Dialog) obj);
            }
            C1421N c1421n = this.f5202p;
            if (c1421n != null) {
                c1421n.m3374h0(this.f5191c0);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
