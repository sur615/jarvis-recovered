package com.jarvis.assistant.p104ui.settings;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.webkit.WebView;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import androidx.appcompat.widget.SwitchCompat;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.R;
import com.jarvis.assistant.p104ui.settings.OverlayAvatarActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1555q;
import p011C2.C0126m;
import p012D.RunnableC0140a;
import p038J1.C0373b;
import p051O.C0482b;
import p053O1.C0500b;
import p057P1.ViewOnClickListenerC0599h;
import p070S2.AbstractC0730a;
import p073T1.C0737e;
import p073T1.C0739g;
import p073T1.C0740h;
import p088Y1.AbstractC0930j;
import p120h.AbstractActivityC1430i;
import p165t0.AbstractC2097x;
import p178w2.C2269v;
import p180x0.C2289d;
import p180x0.C2290e;

/* loaded from: classes.dex */
public final class OverlayAvatarActivity extends AbstractActivityC1430i {

    /* renamed from: E */
    public static final /* synthetic */ int f4763E = 0;

    /* renamed from: B */
    public WebView f4764B;

    /* renamed from: C */
    public SwitchCompat f4765C;

    /* renamed from: D */
    public C0126m f4766D;

    /* renamed from: v */
    public static final void m3142v(OverlayAvatarActivity overlayAvatarActivity, String str) {
        WebView webView = overlayAvatarActivity.f4764B;
        if (webView == null) {
            AbstractC1547i.m3508h("avatarGallery");
            throw null;
        }
        webView.evaluateJavascript("window.setSelectedAvatar && window.setSelectedAvatar('" + str + "')", null);
    }

    /* renamed from: w */
    public static final String m3143w(OverlayAvatarActivity overlayAvatarActivity, int i) {
        overlayAvatarActivity.getClass();
        TypedValue typedValue = new TypedValue();
        overlayAvatarActivity.getTheme().resolveAttribute(i, typedValue, true);
        return String.format(Locale.US, "%06X", Arrays.copyOf(new Object[]{Integer.valueOf(16777215 & typedValue.data)}, 1));
    }

    /* renamed from: x */
    public static C0373b m3144x() {
        C2269v c2269v = JarvisApp.f4580n;
        return AbstractC2097x.m4394a().m3010d();
    }

    @Override // p120h.AbstractActivityC1430i, p096b.AbstractActivityC1120o, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC0730a.m1577d(this);
        super.onCreate(bundle);
        setContentView(R.layout.activity_overlay_avatar);
        View findViewById = findViewById(R.id.overlayAvatarRoot);
        AbstractC1547i.m3504d("findViewById(...)", findViewById);
        AbstractC0730a.m1576c(findViewById);
        findViewById(R.id.btnBack).setOnClickListener(new ViewOnClickListenerC0599h(2, this));
        SwitchCompat switchCompat = (SwitchCompat) findViewById(R.id.switchOverlayEnabled);
        this.f4765C = switchCompat;
        if (switchCompat == null) {
            AbstractC1547i.m3508h("overlaySwitch");
            throw null;
        }
        switchCompat.setChecked(m3144x().m795r());
        final RadioGroup radioGroup = (RadioGroup) findViewById(R.id.radioOverlayMode);
        radioGroup.check(m3144x().m790m().equals("working") ? R.id.rbOverlayWorking : R.id.rbOverlayAlways);
        radioGroup.setOnCheckedChangeListener(new C0737e(this, 0));
        final Spinner spinner = (Spinner) findViewById(R.id.spinnerOverlayEdge);
        List m1931g0 = AbstractC0930j.m1931g0("right", "left", "top", "bottom");
        C1555q c1555q = new C1555q();
        int indexOf = m1931g0.indexOf(m3144x().m789l());
        if (indexOf < 0) {
            indexOf = 0;
        }
        spinner.setSelection(indexOf);
        spinner.post(new RunnableC0140a(3, c1555q));
        radioGroup.setEnabled(m3144x().m795r());
        spinner.setEnabled(m3144x().m795r());
        int childCount = radioGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            radioGroup.getChildAt(i).setEnabled(m3144x().m795r());
        }
        spinner.setOnItemSelectedListener(new C0740h(c1555q, m1931g0, this));
        SwitchCompat switchCompat2 = this.f4765C;
        if (switchCompat2 == null) {
            AbstractC1547i.m3508h("overlaySwitch");
            throw null;
        }
        switchCompat2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: T1.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                int i3 = OverlayAvatarActivity.f4763E;
                OverlayAvatarActivity.this.getClass();
                OverlayAvatarActivity.m3144x().f1314a.edit().putBoolean("key_task_overlay_enabled", z2).apply();
                RadioGroup radioGroup2 = radioGroup;
                radioGroup2.setEnabled(z2);
                spinner.setEnabled(z2);
                int childCount2 = radioGroup2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    radioGroup2.getChildAt(i4).setEnabled(z2);
                }
            }
        });
        this.f4764B = (WebView) findViewById(R.id.avatarGallery);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0482b("/assets/", new C2289d(this)));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0482b c0482b = (C0482b) it.next();
            arrayList2.add(new C2290e((String) c0482b.f1775a, (C2289d) c0482b.f1776b));
        }
        this.f4766D = new C0126m(arrayList2);
        WebView webView = this.f4764B;
        if (webView == null) {
            AbstractC1547i.m3508h("avatarGallery");
            throw null;
        }
        webView.setBackgroundColor(0);
        WebView webView2 = this.f4764B;
        if (webView2 == null) {
            AbstractC1547i.m3508h("avatarGallery");
            throw null;
        }
        webView2.getSettings().setJavaScriptEnabled(true);
        WebView webView3 = this.f4764B;
        if (webView3 == null) {
            AbstractC1547i.m3508h("avatarGallery");
            throw null;
        }
        webView3.getSettings().setDomStorageEnabled(true);
        WebView webView4 = this.f4764B;
        if (webView4 == null) {
            AbstractC1547i.m3508h("avatarGallery");
            throw null;
        }
        webView4.getSettings().setAllowFileAccess(false);
        WebView webView5 = this.f4764B;
        if (webView5 == null) {
            AbstractC1547i.m3508h("avatarGallery");
            throw null;
        }
        webView5.addJavascriptInterface(new C0739g(this), "JarvisAvatarPicker");
        WebView webView6 = this.f4764B;
        if (webView6 == null) {
            AbstractC1547i.m3508h("avatarGallery");
            throw null;
        }
        webView6.setWebViewClient(new C0500b(1, this));
        WebView webView7 = this.f4764B;
        if (webView7 == null) {
            AbstractC1547i.m3508h("avatarGallery");
            throw null;
        }
        webView7.loadUrl("https://appassets.androidplatform.net/assets/overlay-toys/gallery.html");
    }

    @Override // p120h.AbstractActivityC1430i, android.app.Activity
    public final void onDestroy() {
        WebView webView = this.f4764B;
        if (webView != null) {
            if (webView == null) {
                AbstractC1547i.m3508h("avatarGallery");
                throw null;
            }
            webView.removeJavascriptInterface("JarvisAvatarPicker");
            WebView webView2 = this.f4764B;
            if (webView2 == null) {
                AbstractC1547i.m3508h("avatarGallery");
                throw null;
            }
            webView2.stopLoading();
            WebView webView3 = this.f4764B;
            if (webView3 == null) {
                AbstractC1547i.m3508h("avatarGallery");
                throw null;
            }
            webView3.destroy();
        }
        super.onDestroy();
    }
}
