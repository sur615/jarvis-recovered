package p053O1;

import android.R;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p006B1.C0058o;
import p006B1.C0064u;
import p006B1.EnumC0065v;
import p011C2.C0126m;
import p038J1.C0373b;
import p051O.C0482b;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p092a.AbstractC0979a;
import p165t0.AbstractC2097x;
import p178w2.C2269v;
import p180x0.C2289d;
import p180x0.C2290e;

/* renamed from: O1.c */
/* loaded from: classes.dex */
public final class C0501c {

    /* renamed from: a */
    public final JarvisConversationService f1877a;

    /* renamed from: b */
    public final WindowManager f1878b;

    /* renamed from: c */
    public final C0126m f1879c;

    /* renamed from: d */
    public final FrameLayout f1880d;

    /* renamed from: e */
    public final LinearLayout f1881e;

    /* renamed from: f */
    public final TextView f1882f;

    /* renamed from: g */
    public final TextView f1883g;

    /* renamed from: h */
    public final LinearLayout f1884h;

    /* renamed from: i */
    public final ProgressBar f1885i;

    /* renamed from: j */
    public final WebView f1886j;

    /* renamed from: k */
    public final WindowManager.LayoutParams f1887k;

    /* renamed from: l */
    public boolean f1888l;

    /* renamed from: m */
    public boolean f1889m;

    /* renamed from: n */
    public String f1890n;

    /* renamed from: o */
    public String f1891o;

    /* renamed from: p */
    public float f1892p;

    /* renamed from: q */
    public float f1893q;

    /* renamed from: r */
    public int f1894r;

    /* renamed from: s */
    public int f1895s;

    /* renamed from: t */
    public String f1896t;

    /* renamed from: u */
    public boolean f1897u;

    /* renamed from: v */
    public long f1898v;

    /* renamed from: w */
    public final int f1899w;

    public C0501c(JarvisConversationService jarvisConversationService) {
        this.f1877a = jarvisConversationService;
        Object systemService = jarvisConversationService.getSystemService("window");
        AbstractC1547i.m3503c("null cannot be cast to non-null type android.view.WindowManager", systemService);
        this.f1878b = (WindowManager) systemService;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0482b("/assets/", new C2289d(jarvisConversationService)));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0482b c0482b = (C0482b) it.next();
            arrayList2.add(new C2290e((String) c0482b.f1775a, (C2289d) c0482b.f1776b));
        }
        this.f1879c = new C0126m(arrayList2);
        FrameLayout frameLayout = new FrameLayout(jarvisConversationService);
        frameLayout.setBackgroundColor(0);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        this.f1880d = frameLayout;
        LinearLayout linearLayout = new LinearLayout(jarvisConversationService);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(m1124c(10), m1124c(7), m1124c(10), m1124c(7));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.argb(146, 8, 9, 12));
        gradientDrawable.setCornerRadius(m1124c(13));
        gradientDrawable.setStroke(m1124c(1), Color.argb(65, 225, 230, 238));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setElevation(m1124c(12));
        this.f1881e = linearLayout;
        TextView textView = new TextView(jarvisConversationService);
        textView.setText("JARVIS  ⋮⋮");
        textView.setTextColor(Color.rgb(215, 220, 228));
        textView.setTextSize(10.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setPadding(0, 0, 0, m1124c(5));
        textView.setContentDescription("Drag JARVIS task overlay anywhere on screen");
        TextView m1126e = m1126e(11.0f, true);
        m1126e.setMaxLines(1);
        this.f1882f = m1126e;
        TextView m1126e2 = m1126e(11.0f, true);
        m1126e2.setTextColor(Color.rgb(190, 196, 206));
        m1126e2.setTextSize(9.0f);
        m1126e2.setPadding(0, m1124c(2), 0, 0);
        this.f1883g = m1126e2;
        LinearLayout linearLayout2 = new LinearLayout(jarvisConversationService);
        linearLayout2.setOrientation(1);
        this.f1884h = linearLayout2;
        ProgressBar progressBar = new ProgressBar(jarvisConversationService, null, R.attr.progressBarStyleHorizontal);
        progressBar.setMax(100);
        progressBar.setProgressTintList(ColorStateList.valueOf(Color.rgb(8, 9, 12)));
        progressBar.setProgressBackgroundTintList(ColorStateList.valueOf(Color.argb(55, 230, 234, 240)));
        this.f1885i = progressBar;
        WebView webView = new WebView(jarvisConversationService);
        webView.setBackgroundColor(0);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(-1);
        settings.setAllowFileAccess(false);
        webView.setWebViewClient(new C0500b(0, this));
        webView.setVisibility(0);
        this.f1886j = webView;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(Math.min(m1124c(236), jarvisConversationService.getResources().getDisplayMetrics().widthPixels - m1124c(16)), -2, 2038, 264, -3);
        layoutParams.gravity = 21;
        layoutParams.x = m1124c(8);
        layoutParams.y = m1124c(90);
        this.f1887k = layoutParams;
        this.f1889m = true;
        this.f1890n = GeminiConstants.RELEASE_API_KEY;
        this.f1896t = GeminiConstants.RELEASE_API_KEY;
        this.f1899w = ViewConfiguration.get(jarvisConversationService).getScaledTouchSlop();
        linearLayout.setVisibility(8);
        webView.setVisibility(0);
        linearLayout.addView(textView);
        linearLayout.addView(m1126e, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, m1124c(3));
        layoutParams2.topMargin = m1124c(4);
        layoutParams2.bottomMargin = m1124c(1);
        linearLayout.addView(progressBar, layoutParams2);
        linearLayout.addView(m1126e2, new LinearLayout.LayoutParams(-1, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(webView, new FrameLayout.LayoutParams(m1124c(88), m1124c(88), 17));
        linearLayout.setClickable(true);
        final int i = 0;
        linearLayout.setOnTouchListener(new View.OnTouchListener(this) { // from class: O1.a

            /* renamed from: c */
            public final /* synthetic */ C0501c f1874c;

            {
                this.f1874c = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                switch (i) {
                    case 0:
                        AbstractC1547i.m3502b(motionEvent);
                        break;
                    default:
                        AbstractC1547i.m3502b(motionEvent);
                        break;
                }
                return this.f1874c.m1125d(motionEvent);
            }
        });
        final int i3 = 1;
        webView.setOnTouchListener(new View.OnTouchListener(this) { // from class: O1.a

            /* renamed from: c */
            public final /* synthetic */ C0501c f1874c;

            {
                this.f1874c = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                switch (i3) {
                    case 0:
                        AbstractC1547i.m3502b(motionEvent);
                        break;
                    default:
                        AbstractC1547i.m3502b(motionEvent);
                        break;
                }
                return this.f1874c.m1125d(motionEvent);
            }
        });
    }

    /* renamed from: a */
    public final void m1122a() {
        this.f1881e.setVisibility(this.f1889m ? 8 : 0);
        this.f1886j.setVisibility(this.f1889m ? 0 : 8);
        WindowManager.LayoutParams layoutParams = this.f1887k;
        layoutParams.width = this.f1889m ? m1124c(88) : Math.min(m1124c(236), this.f1877a.getResources().getDisplayMetrics().widthPixels - m1124c(16));
        layoutParams.height = this.f1889m ? m1124c(88) : -2;
        C2269v c2269v = JarvisApp.f4580n;
        if (AbstractC2097x.m4394a().m3010d().f1314a.getBoolean("key_task_overlay_free_position", false)) {
            m1123b();
        }
        try {
            this.f1878b.updateViewLayout(this.f1880d, layoutParams);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public final void m1123b() {
        int intValue;
        int intValue2;
        DisplayMetrics displayMetrics = this.f1877a.getResources().getDisplayMetrics();
        FrameLayout frameLayout = this.f1880d;
        int width = frameLayout.getWidth();
        Integer valueOf = Integer.valueOf(width);
        if (width <= 0) {
            valueOf = null;
        }
        WindowManager.LayoutParams layoutParams = this.f1887k;
        if (valueOf != null) {
            intValue = valueOf.intValue();
        } else {
            int i = layoutParams.width;
            Integer valueOf2 = Integer.valueOf(i);
            if (i <= 0) {
                valueOf2 = null;
            }
            intValue = valueOf2 != null ? valueOf2.intValue() : m1124c(88);
        }
        int height = frameLayout.getHeight();
        Integer valueOf3 = Integer.valueOf(height);
        if (height <= 0) {
            valueOf3 = null;
        }
        if (valueOf3 != null) {
            intValue2 = valueOf3.intValue();
        } else {
            int i3 = layoutParams.height;
            Integer valueOf4 = i3 > 0 ? Integer.valueOf(i3) : null;
            intValue2 = valueOf4 != null ? valueOf4.intValue() : m1124c(88);
        }
        layoutParams.gravity = 51;
        int i4 = layoutParams.x;
        int i5 = displayMetrics.widthPixels - intValue;
        if (i5 < 0) {
            i5 = 0;
        }
        layoutParams.x = AbstractC0979a.m2050m(i4, 0, i5);
        int i6 = layoutParams.y;
        int m1124c = m1124c(24);
        int i7 = displayMetrics.heightPixels - intValue2;
        int m1124c2 = m1124c(24);
        if (i7 < m1124c2) {
            i7 = m1124c2;
        }
        layoutParams.y = AbstractC0979a.m2050m(i6, m1124c, i7);
    }

    /* renamed from: c */
    public final int m1124c(int i) {
        return (int) (i * this.f1877a.getResources().getDisplayMetrics().density);
    }

    /* renamed from: d */
    public final boolean m1125d(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        FrameLayout frameLayout = this.f1880d;
        if (action == 0) {
            this.f1892p = motionEvent.getRawX();
            this.f1893q = motionEvent.getRawY();
            int[] iArr = new int[2];
            frameLayout.getLocationOnScreen(iArr);
            this.f1894r = iArr[0];
            this.f1895s = iArr[1];
            this.f1897u = false;
            return true;
        }
        WindowManager.LayoutParams layoutParams = this.f1887k;
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    return false;
                }
                this.f1897u = false;
                return false;
            }
            float rawX = motionEvent.getRawX() - this.f1892p;
            float rawY = motionEvent.getRawY() - this.f1893q;
            if (!this.f1897u) {
                float abs = Math.abs(rawX);
                float f3 = this.f1899w;
                if (abs <= f3 && Math.abs(rawY) <= f3) {
                    return false;
                }
            }
            this.f1897u = true;
            layoutParams.gravity = 51;
            layoutParams.x = this.f1894r + ((int) rawX);
            layoutParams.y = this.f1895s + ((int) rawY);
            m1123b();
            try {
                this.f1878b.updateViewLayout(frameLayout, layoutParams);
            } catch (Exception unused) {
            }
            return true;
        }
        if (!this.f1897u) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (uptimeMillis - this.f1898v > 360) {
                this.f1898v = uptimeMillis;
                return false;
            }
            this.f1898v = 0L;
            this.f1889m = !this.f1889m;
            m1122a();
            return true;
        }
        this.f1897u = false;
        m1123b();
        C2269v c2269v = JarvisApp.f4580n;
        SharedPreferences sharedPreferences = AbstractC2097x.m4394a().m3010d().f1314a;
        sharedPreferences.edit().putBoolean("key_task_overlay_free_position", true).apply();
        int i = layoutParams.x;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (i < 0) {
            i = 0;
        }
        edit.putInt("key_task_overlay_x", i).apply();
        int i3 = layoutParams.y;
        sharedPreferences.edit().putInt("key_task_overlay_y", i3 >= 0 ? i3 : 0).apply();
        return true;
    }

    /* renamed from: e */
    public final TextView m1126e(float f3, boolean z2) {
        TextView textView = new TextView(this.f1877a);
        textView.setTextColor(Color.rgb(226, 232, 240));
        textView.setTextSize(f3);
        if (z2) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return textView;
    }

    /* renamed from: f */
    public final void m1127f() {
        if (this.f1888l) {
            try {
                this.f1878b.removeView(this.f1880d);
            } catch (Exception unused) {
            }
            this.f1888l = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final boolean m1128g(C0058o c0058o, boolean z2) {
        int i;
        TextView textView;
        boolean z3 = true;
        JarvisConversationService jarvisConversationService = this.f1877a;
        int i3 = 0;
        if (!Settings.canDrawOverlays(jarvisConversationService)) {
            m1127f();
            return false;
        }
        C2269v c2269v = JarvisApp.f4580n;
        C0373b m3010d = AbstractC2097x.m4394a().m3010d();
        SharedPreferences sharedPreferences = m3010d.f1314a;
        AttributeSet attributeSet = null;
        if (c0058o == null && !z2 && !m3010d.m790m().equals("always")) {
            m1127f();
            this.f1891o = null;
            return true;
        }
        if (!m3010d.m795r()) {
            m1127f();
            return true;
        }
        String m788k = m3010d.m788k();
        if (!m788k.equals(this.f1890n)) {
            this.f1890n = m788k;
            this.f1886j.loadUrl("https://appassets.androidplatform.net/assets/overlay-toys/" + m788k + ".html");
        }
        String str = c0058o != null ? c0058o.f235a : null;
        if (!AbstractC1547i.m3501a(this.f1891o, str)) {
            this.f1891o = str;
            this.f1889m = true;
        }
        boolean z4 = this.f1888l;
        FrameLayout frameLayout = this.f1880d;
        WindowManager.LayoutParams layoutParams = this.f1887k;
        WindowManager windowManager = this.f1878b;
        if (!z4) {
            try {
                if (sharedPreferences.getBoolean("key_task_overlay_free_position", false) && sharedPreferences.getInt("key_task_overlay_x", -1) >= 0 && sharedPreferences.getInt("key_task_overlay_y", -1) >= 0) {
                    layoutParams.gravity = 51;
                    layoutParams.x = sharedPreferences.getInt("key_task_overlay_x", -1);
                    layoutParams.y = sharedPreferences.getInt("key_task_overlay_y", -1);
                    m1123b();
                    this.f1896t = m3010d.m789l();
                }
                windowManager.addView(frameLayout, layoutParams);
                this.f1888l = true;
            } catch (Exception unused) {
                this.f1888l = false;
                return false;
            }
        }
        if (!AbstractC1547i.m3501a(this.f1896t, m3010d.m789l())) {
            String m789l = m3010d.m789l();
            this.f1896t = m789l;
            int hashCode = m789l.hashCode();
            if (hashCode == -1383228885) {
                if (m789l.equals("bottom")) {
                    layoutParams.gravity = 81;
                    layoutParams.x = 0;
                    layoutParams.y = m1124c(90);
                }
                layoutParams.gravity = 21;
                layoutParams.x = m1124c(8);
                layoutParams.y = 0;
            } else if (hashCode != 115029) {
                if (hashCode == 3317767 && m789l.equals("left")) {
                    layoutParams.gravity = 19;
                    layoutParams.x = m1124c(8);
                    layoutParams.y = 0;
                }
                layoutParams.gravity = 21;
                layoutParams.x = m1124c(8);
                layoutParams.y = 0;
            } else {
                if (m789l.equals("top")) {
                    layoutParams.gravity = 49;
                    layoutParams.x = 0;
                    layoutParams.y = m1124c(90);
                }
                layoutParams.gravity = 21;
                layoutParams.x = m1124c(8);
                layoutParams.y = 0;
            }
            try {
                if (this.f1888l) {
                    windowManager.updateViewLayout(frameLayout, layoutParams);
                }
            } catch (Exception unused2) {
            }
        }
        TextView textView2 = this.f1883g;
        ProgressBar progressBar = this.f1885i;
        LinearLayout linearLayout = this.f1884h;
        TextView textView3 = this.f1882f;
        try {
            if (c0058o == null) {
                textView3.setText("JARVIS");
                linearLayout.removeAllViews();
                TextView m1126e = m1126e(9.0f, false);
                m1126e.setText("Ready · Double-tap for task status");
                linearLayout.addView(m1126e, new LinearLayout.LayoutParams(-1, -2));
                progressBar.setVisibility(8);
                textView2.setText("Double-tap for status");
                windowManager.updateViewLayout(frameLayout, layoutParams);
            } else {
                progressBar.setVisibility(0);
                textView3.setText(c0058o.f236b);
                int i4 = c0058o.f248n;
                progressBar.setProgress(AbstractC0979a.m2050m(i4, 0, 100));
                List list = c0058o.f240f;
                if (list.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = list.iterator();
                    int i5 = 0;
                    while (it.hasNext()) {
                        if (((C0064u) it.next()).f285d == EnumC0065v.f298g && (i5 = i5 + 1) < 0) {
                            AbstractC0930j.m1933i0();
                            throw null;
                        }
                    }
                    i = i5;
                }
                textView2.setText(i + "/" + list.size() + " done  ·  " + i4 + "%");
                linearLayout.removeAllViews();
                Iterator it2 = list.iterator();
                int i6 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i6 = -1;
                        break;
                    }
                    if (AbstractC1547i.m3501a(((C0064u) it2.next()).f282a, c0058o.f239e)) {
                        break;
                    }
                    i6++;
                }
                if (i6 < 0) {
                    i6 = 0;
                }
                int i7 = i6 - 2;
                if (i7 < 0) {
                    i7 = 0;
                }
                for (C0064u c0064u : AbstractC0929i.m1909A0(AbstractC0929i.m1917o0(list, i7), 4)) {
                    LinearLayout linearLayout2 = new LinearLayout(jarvisConversationService);
                    linearLayout2.setOrientation(i3);
                    linearLayout2.setGravity(16);
                    boolean contains = AbstractC0928h.m1908d0(new EnumC0065v[]{EnumC0065v.f295d, EnumC0065v.f297f, EnumC0065v.f296e, EnumC0065v.f299h}).contains(c0064u.f285d);
                    EnumC0065v enumC0065v = c0064u.f285d;
                    if (contains) {
                        ProgressBar progressBar2 = new ProgressBar(jarvisConversationService, attributeSet, R.attr.progressBarStyleSmall);
                        progressBar2.setIndeterminate(z3);
                        progressBar2.setIndeterminateTintList(ColorStateList.valueOf(Color.rgb(205, 210, 218)));
                        textView = progressBar2;
                    } else {
                        TextView textView4 = new TextView(jarvisConversationService);
                        EnumC0065v enumC0065v2 = EnumC0065v.f298g;
                        textView4.setText(enumC0065v == enumC0065v2 ? "✓" : AbstractC0928h.m1908d0(new EnumC0065v[]{EnumC0065v.f301j, EnumC0065v.f300i}).contains(enumC0065v) ? "!" : "·");
                        textView4.setTextColor(enumC0065v == enumC0065v2 ? Color.rgb(175, 210, 188) : Color.rgb(165, 171, 181));
                        textView4.setTextSize(10.0f);
                        textView4.setGravity(17);
                        textView = textView4;
                    }
                    linearLayout2.addView(textView, new LinearLayout.LayoutParams(m1124c(12), m1124c(12)));
                    TextView m1126e2 = m1126e(9.0f, contains);
                    m1126e2.setText(c0064u.f283b);
                    m1126e2.setMaxLines(1);
                    m1126e2.setEllipsize(TextUtils.TruncateAt.END);
                    m1126e2.setAlpha(enumC0065v == EnumC0065v.f298g ? 0.72f : 1.0f);
                    m1126e2.setPadding(m1124c(5), 0, 0, 0);
                    linearLayout2.addView(m1126e2, new LinearLayout.LayoutParams(0, m1124c(14), 1.0f));
                    linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, m1124c(15)));
                    i3 = 0;
                    z3 = true;
                    attributeSet = null;
                }
                windowManager.updateViewLayout(frameLayout, layoutParams);
            }
        } catch (Exception unused3) {
        }
        m1122a();
        return true;
    }
}
