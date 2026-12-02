package p061Q1;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.provider.Settings;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AbstractC1023Y;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.jarvis.assistant.p104ui.home.MainActivity;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p006B1.C0044a;
import p006B1.C0057n;
import p006B1.C0058o;
import p006B1.C0064u;
import p020F.RunnableC0211n;
import p026G1.C0241b;
import p038J1.C0373b;
import p040K2.AbstractC0415l;
import p043L1.C0438i;
import p070S2.AbstractC0730a;
import p085X1.C0911g;
import p088Y1.AbstractC0929i;
import p106d0.AbstractComponentCallbacksC1369t;
import p106d0.C1333E;
import p106d0.C1363n;
import p106d0.C1366q;
import p120h.AbstractActivityC1430i;
import p133k2.InterfaceC1517a;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p167t2.AbstractC2168v;
import p170u1.AbstractC2197a;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;
import p187z.C2381e;

/* renamed from: Q1.v */
/* loaded from: classes.dex */
public final class C0674v extends AbstractComponentCallbacksC1369t {

    /* renamed from: V */
    public C0438i f2263V;

    /* renamed from: W */
    public final C0911g f2264W = new C0911g(new C0241b(2));

    /* renamed from: X */
    public boolean f2265X;

    /* renamed from: Y */
    public String f2266Y;

    /* renamed from: Z */
    public String f2267Z;

    /* renamed from: a0 */
    public String f2268a0;

    /* renamed from: b0 */
    public long f2269b0;

    /* renamed from: c0 */
    public LinearLayout f2270c0;

    /* renamed from: d0 */
    public TextView f2271d0;

    /* renamed from: e0 */
    public final C1363n f2272e0;

    public C0674v() {
        C1333E c1333e = new C1333E(1);
        C0654b c0654b = new C0654b(0, this);
        C0031a c0031a = new C0031a(23, this);
        if (this.f5033b > 1) {
            throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
        }
        AtomicReference atomicReference = new AtomicReference();
        C1366q c1366q = new C1366q(this, c0031a, atomicReference, c1333e, c0654b);
        if (this.f5033b >= 0) {
            c1366q.mo3273a();
        } else {
            this.f5031S.add(c1366q);
        }
        this.f2272e0 = new C1363n(atomicReference);
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: A */
    public final void mo1375A(boolean z2) {
        C0438i c0438i;
        C0438i c0438i2;
        if (z2 || (c0438i2 = this.f2263V) == null) {
            if (!z2 || (c0438i = this.f2263V) == null) {
                return;
            }
            c0438i.f1642n.onPause();
            C0438i c0438i3 = this.f2263V;
            AbstractC1547i.m3502b(c0438i3);
            c0438i3.f1642n.pauseTimers();
            C0438i c0438i4 = this.f2263V;
            AbstractC1547i.m3502b(c0438i4);
            c0438i4.f1642n.setVisibility(8);
            C0438i c0438i5 = this.f2263V;
            AbstractC1547i.m3502b(c0438i5);
            c0438i5.f1629a.setVisibility(8);
            return;
        }
        c0438i2.f1629a.setVisibility(0);
        C0438i c0438i6 = this.f2263V;
        AbstractC1547i.m3502b(c0438i6);
        c0438i6.f1642n.setVisibility(0);
        C0438i c0438i7 = this.f2263V;
        AbstractC1547i.m3502b(c0438i7);
        c0438i7.f1642n.onResume();
        C0438i c0438i8 = this.f2263V;
        AbstractC1547i.m3502b(c0438i8);
        c0438i8.f1642n.resumeTimers();
        C0438i c0438i9 = this.f2263V;
        AbstractC1547i.m3502b(c0438i9);
        ConstraintLayout constraintLayout = c0438i9.f1629a;
        AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
        AbstractC0730a.m1576c(constraintLayout);
        m1445X(m1440S().m780c(), m1440S().m781d());
        m1446Y();
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: B */
    public final void mo1437B() {
        this.f5016D = true;
        C0438i c0438i = this.f2263V;
        AbstractC1547i.m3502b(c0438i);
        c0438i.f1642n.onPause();
        C0438i c0438i2 = this.f2263V;
        AbstractC1547i.m3502b(c0438i2);
        c0438i2.f1642n.pauseTimers();
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: C */
    public final void mo1376C() {
        this.f5016D = true;
        C0438i c0438i = this.f2263V;
        AbstractC1547i.m3502b(c0438i);
        ConstraintLayout constraintLayout = c0438i.f1629a;
        AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
        AbstractC0730a.m1576c(constraintLayout);
        C0438i c0438i2 = this.f2263V;
        AbstractC1547i.m3502b(c0438i2);
        c0438i2.f1642n.onResume();
        C0438i c0438i3 = this.f2263V;
        AbstractC1547i.m3502b(c0438i3);
        c0438i3.f1642n.resumeTimers();
        m1443V((C0058o) ((C2269v) ((InterfaceC2261n) C0057n.f230d.f5726c)).m4750f());
        m1445X(m1440S().m780c(), m1440S().m781d());
        m1446Y();
        Context m3275K = m3275K();
        if (AbstractC0415l.m966h(m3275K, "android.permission.ACCESS_FINE_LOCATION") == 0 || AbstractC0415l.m966h(m3275K, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            m1439R();
        }
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: G */
    public final void mo1377G(View view) {
        AbstractC1547i.m3505e("view", view);
        C0438i c0438i = this.f2263V;
        AbstractC1547i.m3502b(c0438i);
        ConstraintLayout constraintLayout = c0438i.f1629a;
        AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
        AbstractC0730a.m1576c(constraintLayout);
        C0438i c0438i2 = this.f2263V;
        AbstractC1547i.m3502b(c0438i2);
        ConstraintLayout constraintLayout2 = c0438i2.f1629a;
        if (constraintLayout2 == null) {
            constraintLayout2 = null;
        }
        if (constraintLayout2 != null) {
            LinearLayout linearLayout = new LinearLayout(m3275K());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(m1438Q(14), m1438Q(10), m1438Q(14), m1438Q(10));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.rgb(12, 20, 35));
            gradientDrawable.setCornerRadius(m1438Q(16));
            gradientDrawable.setStroke(m1438Q(1), Color.rgb(34, 211, 238));
            linearLayout.setBackground(gradientDrawable);
            linearLayout.setElevation(m1438Q(8));
            linearLayout.setVisibility(8);
            TextView textView = new TextView(m3275K());
            textView.setText("JARVIS AGENT PROGRESS");
            textView.setTextSize(11.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setTextColor(Color.rgb(103, 232, 249));
            linearLayout.addView(textView);
            TextView textView2 = new TextView(m3275K());
            textView2.setTextSize(12.0f);
            textView2.setTextColor(-1);
            textView2.setMaxLines(4);
            textView2.setPadding(0, m1438Q(5), 0, m1438Q(2));
            linearLayout.addView(textView2);
            Button button = new Button(m3275K());
            button.setText("Enable floating overlay");
            button.setAllCaps(false);
            button.setOnClickListener(new ViewOnClickListenerC0658f(this, 0));
            linearLayout.addView(button, new LinearLayout.LayoutParams(-2, m1438Q(44)));
            C2381e c2381e = new C2381e(0);
            c2381e.f7911t = 0;
            c2381e.f7913v = 0;
            c2381e.f7892i = 0;
            ((ViewGroup.MarginLayoutParams) c2381e).topMargin = m1438Q(70);
            c2381e.setMarginStart(m1438Q(16));
            c2381e.setMarginEnd(m1438Q(16));
            constraintLayout2.addView(linearLayout, c2381e);
            this.f2270c0 = linearLayout;
            this.f2271d0 = textView2;
        }
        C0438i c0438i3 = this.f2263V;
        AbstractC1547i.m3502b(c0438i3);
        c0438i3.f1635g.setOnClickListener(new ViewOnClickListenerC0658f(this, 1));
        C0438i c0438i4 = this.f2263V;
        AbstractC1547i.m3502b(c0438i4);
        c0438i4.f1636h.setOnClickListener(new ViewOnClickListenerC0658f(this, 2));
        C0438i c0438i5 = this.f2263V;
        AbstractC1547i.m3502b(c0438i5);
        c0438i5.f1631c.setOnClickListener(new ViewOnClickListenerC0658f(this, 3));
        C0438i c0438i6 = this.f2263V;
        AbstractC1547i.m3502b(c0438i6);
        WebView webView = c0438i6.f1642n;
        webView.setBackgroundColor(0);
        webView.setLayerType(2, null);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setCacheMode(-1);
        webView.setWebViewClient(new C0672t(this));
        webView.setOnTouchListener(new ViewOnTouchListenerC0655c(0, new GestureDetector(m3275K(), new C0673u(this))));
        webView.loadUrl("file:///android_asset/orb.html?embedded=1");
        C0438i c0438i7 = this.f2263V;
        AbstractC1547i.m3502b(c0438i7);
        c0438i7.f1634f.setOnClickListener(new ViewOnClickListenerC0658f(this, 4));
        C0438i c0438i8 = this.f2263V;
        AbstractC1547i.m3502b(c0438i8);
        c0438i8.f1633e.setOnClickListener(new ViewOnClickListenerC0658f(this, 5));
        C0438i c0438i9 = this.f2263V;
        AbstractC1547i.m3502b(c0438i9);
        c0438i9.f1630b.setOnClickListener(new ViewOnClickListenerC0658f(this, 6));
        C0438i c0438i10 = this.f2263V;
        AbstractC1547i.m3502b(c0438i10);
        c0438i10.f1638j.setOnClickListener(new ViewOnClickListenerC0658f(this, 7));
        m1446Y();
        AbstractC2168v.m4514q(AbstractC1023Y.m2215e(m3288m()), null, null, new C0670r(this, null), 3);
        Context m3275K = m3275K();
        if (AbstractC0415l.m966h(m3275K, "android.permission.ACCESS_FINE_LOCATION") == 0 || AbstractC0415l.m966h(m3275K, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            m1439R();
        } else {
            this.f2272e0.mo3160a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
        }
    }

    /* renamed from: Q */
    public final int m1438Q(int i) {
        return (int) (i * m3287l().getDisplayMetrics().density);
    }

    /* renamed from: R */
    public final void m1439R() {
        C0438i c0438i = this.f2263V;
        AbstractC1547i.m3502b(c0438i);
        c0438i.f1651w.setText("Locating • Fetching weather...");
        AbstractC2168v.m4514q(AbstractC1023Y.m2215e(m3288m()), null, null, new C0659g(this, null), 3);
    }

    /* renamed from: S */
    public final C0373b m1440S() {
        return (C0373b) this.f2264W.getValue();
    }

    /* renamed from: T */
    public final C0650V m1441T() {
        return ((MainActivity) m3274J()).m3129w();
    }

    /* renamed from: U */
    public final void m1442U(InterfaceC1517a interfaceC1517a) {
        C0438i c0438i = this.f2263V;
        if (c0438i == null) {
            if (interfaceC1517a != null) {
                interfaceC1517a.invoke();
                return;
            }
            return;
        }
        LinearLayout linearLayout = c0438i.f1637i;
        if (linearLayout.getVisibility() == 0) {
            linearLayout.animate().alpha(0.0f).scaleX(0.85f).scaleY(0.85f).setDuration(180L).withEndAction(new RunnableC0653a(this, linearLayout, interfaceC1517a)).start();
        } else if (interfaceC1517a != null) {
            interfaceC1517a.invoke();
        }
    }

    /* renamed from: V */
    public final void m1443V(C0058o c0058o) {
        Object obj;
        String str;
        LinearLayout linearLayout = this.f2270c0;
        if (linearLayout == null) {
            return;
        }
        boolean z2 = (c0058o == null || Settings.canDrawOverlays(m3275K())) ? false : true;
        linearLayout.setVisibility(z2 ? 0 : 8);
        if (!z2 || c0058o == null) {
            return;
        }
        List list = c0058o.f240f;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (AbstractC1547i.m3501a(((C0064u) obj).f282a, c0058o.f239e)) {
                    break;
                }
            }
        }
        C0064u c0064u = (C0064u) obj;
        String str2 = c0058o.f247m;
        if (c0064u == null || (str = c0064u.f283b) == null) {
            str = str2;
        }
        String m1923u0 = AbstractC0929i.m1923u0(AbstractC0929i.m1909A0(list, 4), "\n", null, null, new C0044a(7), 30);
        TextView textView = this.f2271d0;
        if (textView != null) {
            textView.setText(c0058o.f236b + "\n" + c0058o.f248n + "% · " + AbstractC2057r.m4310B0(str2, '_', ' ') + "\nCurrent: " + str + "\n" + m1923u0);
        }
    }

    /* renamed from: W */
    public final void m1444W(String str) {
        AbstractActivityC1430i m3282g;
        this.f2266Y = str;
        if (this.f2265X && (m3282g = m3282g()) != null) {
            m3282g.runOnUiThread(new RunnableC0211n(this, 2, str));
        }
    }

    /* renamed from: X */
    public final void m1445X(String str, String str2) {
        AbstractActivityC1430i m3282g;
        this.f2267Z = str;
        this.f2268a0 = str2;
        if (this.f2265X && (m3282g = m3282g()) != null) {
            m3282g.runOnUiThread(new RunnableC0653a(str, str2, this, 0));
        }
    }

    /* renamed from: Y */
    public final void m1446Y() {
        if (this.f2263V == null) {
            return;
        }
        String m791n = m1440S().m791n();
        if (AbstractC2049j.m4286Q0(m791n)) {
            m791n = "jarvisxali";
        }
        int i = Calendar.getInstance().get(11);
        String str = (4 > i || i >= 12) ? (12 > i || i >= 17) ? (17 > i || i >= 22) ? "Welcome back" : "Good evening" : "Good afternoon" : "Good morning";
        C0438i c0438i = this.f2263V;
        AbstractC1547i.m3502b(c0438i);
        c0438i.f1643o.setText(str + ", " + m791n);
        String m784g = m1440S().m784g();
        boolean m4286Q0 = AbstractC2049j.m4286Q0(m784g);
        String str2 = GeminiConstants.DEFAULT_LANGUAGE;
        if (m4286Q0) {
            m784g = GeminiConstants.DEFAULT_LANGUAGE;
        }
        C0438i c0438i2 = this.f2263V;
        AbstractC1547i.m3502b(c0438i2);
        if (!AbstractC2049j.m4276G0(m784g, GeminiConstants.DEFAULT_LANGUAGE, true)) {
            str2 = m784g;
        }
        c0438i2.f1648t.setText(str2);
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: w */
    public final View mo1378w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        AbstractC1547i.m3505e("inflater", layoutInflater);
        View inflate = layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
        int i = R.id.btnConversationLanguageQuick;
        LinearLayout linearLayout = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.btnConversationLanguageQuick);
        if (linearLayout != null) {
            i = R.id.btnDismissLiveError;
            ImageButton imageButton = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnDismissLiveError);
            if (imageButton != null) {
                i = R.id.btnFixLiveError;
                Button button = (Button) AbstractC2197a.m4578c(inflate, R.id.btnFixLiveError);
                if (button != null) {
                    i = R.id.btnSavedMemories;
                    LinearLayout linearLayout2 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.btnSavedMemories);
                    if (linearLayout2 != null) {
                        i = R.id.btnScreenShareQuick;
                        LinearLayout linearLayout3 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.btnScreenShareQuick);
                        if (linearLayout3 != null) {
                            i = R.id.btnTopChat;
                            ImageButton imageButton2 = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnTopChat);
                            if (imageButton2 != null) {
                                i = R.id.btnTopSettings;
                                ImageButton imageButton3 = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnTopSettings);
                                if (imageButton3 != null) {
                                    i = R.id.cardLiveError;
                                    LinearLayout linearLayout4 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardLiveError);
                                    if (linearLayout4 != null) {
                                        i = R.id.cardWeather;
                                        LinearLayout linearLayout5 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardWeather);
                                        if (linearLayout5 != null) {
                                            i = R.id.dotStatusGlow;
                                            View m4578c = AbstractC2197a.m4578c(inflate, R.id.dotStatusGlow);
                                            if (m4578c != null) {
                                                i = R.id.glowOrbBottom;
                                                if (AbstractC2197a.m4578c(inflate, R.id.glowOrbBottom) != null) {
                                                    i = R.id.glowOrbCenterLeft;
                                                    if (AbstractC2197a.m4578c(inflate, R.id.glowOrbCenterLeft) != null) {
                                                        i = R.id.glowOrbTopRight;
                                                        if (AbstractC2197a.m4578c(inflate, R.id.glowOrbTopRight) != null) {
                                                            i = R.id.ivHeaderJarvisLogo;
                                                            if (((ImageView) AbstractC2197a.m4578c(inflate, R.id.ivHeaderJarvisLogo)) != null) {
                                                                i = R.id.ivLiveErrorIcon;
                                                                ImageView imageView = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivLiveErrorIcon);
                                                                if (imageView != null) {
                                                                    i = R.id.ivWeatherIcon;
                                                                    ImageView imageView2 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivWeatherIcon);
                                                                    if (imageView2 != null) {
                                                                        i = R.id.layoutActionGrid;
                                                                        if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutActionGrid)) != null) {
                                                                            i = R.id.layoutStatusIndicator;
                                                                            if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutStatusIndicator)) != null) {
                                                                                i = R.id.layoutTitle;
                                                                                if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.layoutTitle)) != null) {
                                                                                    i = R.id.orbContainer;
                                                                                    if (((FrameLayout) AbstractC2197a.m4578c(inflate, R.id.orbContainer)) != null) {
                                                                                        i = R.id.orbHaloRing;
                                                                                        if (AbstractC2197a.m4578c(inflate, R.id.orbHaloRing) != null) {
                                                                                            i = R.id.orbWebView;
                                                                                            WebView webView = (WebView) AbstractC2197a.m4578c(inflate, R.id.orbWebView);
                                                                                            if (webView != null) {
                                                                                                i = R.id.tvGreeting;
                                                                                                TextView textView = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvGreeting);
                                                                                                if (textView != null) {
                                                                                                    i = R.id.tvHoldHint;
                                                                                                    TextView textView2 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvHoldHint);
                                                                                                    if (textView2 != null) {
                                                                                                        i = R.id.tvListeningStatus;
                                                                                                        TextView textView3 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvListeningStatus);
                                                                                                        if (textView3 != null) {
                                                                                                            i = R.id.tvLiveErrorMessage;
                                                                                                            TextView textView4 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvLiveErrorMessage);
                                                                                                            if (textView4 != null) {
                                                                                                                i = R.id.tvLiveErrorTitle;
                                                                                                                TextView textView5 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvLiveErrorTitle);
                                                                                                                if (textView5 != null) {
                                                                                                                    i = R.id.tvQuickLanguageStatus;
                                                                                                                    TextView textView6 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvQuickLanguageStatus);
                                                                                                                    if (textView6 != null) {
                                                                                                                        i = R.id.tvQuickScreenShareStatus;
                                                                                                                        TextView textView7 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvQuickScreenShareStatus);
                                                                                                                        if (textView7 != null) {
                                                                                                                            i = R.id.tvTemperature;
                                                                                                                            TextView textView8 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvTemperature);
                                                                                                                            if (textView8 != null) {
                                                                                                                                i = R.id.tvWeatherCondition;
                                                                                                                                TextView textView9 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvWeatherCondition);
                                                                                                                                if (textView9 != null) {
                                                                                                                                    i = R.id.tvWeatherDetails;
                                                                                                                                    TextView textView10 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvWeatherDetails);
                                                                                                                                    if (textView10 != null) {
                                                                                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                                                                                                        this.f2263V = new C0438i(constraintLayout, linearLayout, imageButton, button, linearLayout2, linearLayout3, imageButton2, imageButton3, linearLayout4, linearLayout5, m4578c, imageView, imageView2, webView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10);
                                                                                                                                        AbstractC1547i.m3504d("getRoot(...)", constraintLayout);
                                                                                                                                        return constraintLayout;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: x */
    public final void mo1379x() {
        this.f5016D = true;
        this.f2263V = null;
    }
}
