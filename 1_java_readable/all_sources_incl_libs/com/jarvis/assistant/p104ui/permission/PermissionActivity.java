package com.jarvis.assistant.p104ui.permission;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.button.MaterialButton;
import com.jarvis.assistant.R;
import com.jarvis.assistant.p104ui.permission.PermissionActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import p016E.AbstractC0171a;
import p040K2.AbstractC0415l;
import p043L1.C0434e;
import p057P1.ViewOnClickListenerC0599h;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p088Y1.AbstractC0930j;
import p092a.AbstractC0979a;
import p105d.C1327h;
import p105d.InterfaceC1321b;
import p106d0.C1333E;
import p120h.AbstractActivityC1430i;
import p133k2.InterfaceC1517a;
import p152p2.C1950b;
import p170u1.AbstractC2197a;

/* loaded from: classes.dex */
public final class PermissionActivity extends AbstractActivityC1430i {

    /* renamed from: M */
    public static final /* synthetic */ int f4745M = 0;

    /* renamed from: B */
    public C0434e f4746B;

    /* renamed from: C */
    public final C1327h f4747C;

    /* renamed from: D */
    public final C1327h f4748D;

    /* renamed from: E */
    public final C1327h f4749E;

    /* renamed from: F */
    public final C1327h f4750F;

    /* renamed from: G */
    public final C1327h f4751G;

    /* renamed from: H */
    public final C1327h f4752H;

    /* renamed from: I */
    public final C1327h f4753I;

    /* renamed from: J */
    public final C1327h f4754J;

    /* renamed from: K */
    public final LinkedHashMap f4755K = new LinkedHashMap();

    /* renamed from: L */
    public final LinkedHashMap f4756L = new LinkedHashMap();

    public PermissionActivity() {
        final int i = 6;
        this.f4747C = m2475l(new C1333E(2), new InterfaceC1321b(this) { // from class: S1.b

            /* renamed from: b */
            public final /* synthetic */ PermissionActivity f2414b;

            {
                this.f2414b = this;
            }

            @Override // p105d.InterfaceC1321b
            /* renamed from: a */
            public final void mo1433a(Object obj) {
                PermissionActivity permissionActivity = this.f2414b;
                switch (i) {
                    case 0:
                        ((Boolean) obj).booleanValue();
                        int i3 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 1:
                        int i4 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                    case 2:
                        ((Boolean) obj).booleanValue();
                        int i5 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 3:
                        ((Boolean) obj).booleanValue();
                        int i6 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 4:
                        ((Boolean) obj).booleanValue();
                        int i7 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 5:
                        ((Boolean) obj).booleanValue();
                        int i8 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 6:
                        ((Boolean) obj).booleanValue();
                        int i9 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    default:
                        int i10 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                }
            }
        });
        final int i3 = 7;
        this.f4748D = m2475l(new C1333E(1), new InterfaceC1321b(this) { // from class: S1.b

            /* renamed from: b */
            public final /* synthetic */ PermissionActivity f2414b;

            {
                this.f2414b = this;
            }

            @Override // p105d.InterfaceC1321b
            /* renamed from: a */
            public final void mo1433a(Object obj) {
                PermissionActivity permissionActivity = this.f2414b;
                switch (i3) {
                    case 0:
                        ((Boolean) obj).booleanValue();
                        int i32 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 1:
                        int i4 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                    case 2:
                        ((Boolean) obj).booleanValue();
                        int i5 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 3:
                        ((Boolean) obj).booleanValue();
                        int i6 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 4:
                        ((Boolean) obj).booleanValue();
                        int i7 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 5:
                        ((Boolean) obj).booleanValue();
                        int i8 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 6:
                        ((Boolean) obj).booleanValue();
                        int i9 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    default:
                        int i10 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                }
            }
        });
        final int i4 = 0;
        this.f4749E = m2475l(new C1333E(2), new InterfaceC1321b(this) { // from class: S1.b

            /* renamed from: b */
            public final /* synthetic */ PermissionActivity f2414b;

            {
                this.f2414b = this;
            }

            @Override // p105d.InterfaceC1321b
            /* renamed from: a */
            public final void mo1433a(Object obj) {
                PermissionActivity permissionActivity = this.f2414b;
                switch (i4) {
                    case 0:
                        ((Boolean) obj).booleanValue();
                        int i32 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 1:
                        int i42 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                    case 2:
                        ((Boolean) obj).booleanValue();
                        int i5 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 3:
                        ((Boolean) obj).booleanValue();
                        int i6 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 4:
                        ((Boolean) obj).booleanValue();
                        int i7 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 5:
                        ((Boolean) obj).booleanValue();
                        int i8 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 6:
                        ((Boolean) obj).booleanValue();
                        int i9 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    default:
                        int i10 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                }
            }
        });
        final int i5 = 1;
        this.f4750F = m2475l(new C1333E(1), new InterfaceC1321b(this) { // from class: S1.b

            /* renamed from: b */
            public final /* synthetic */ PermissionActivity f2414b;

            {
                this.f2414b = this;
            }

            @Override // p105d.InterfaceC1321b
            /* renamed from: a */
            public final void mo1433a(Object obj) {
                PermissionActivity permissionActivity = this.f2414b;
                switch (i5) {
                    case 0:
                        ((Boolean) obj).booleanValue();
                        int i32 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 1:
                        int i42 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                    case 2:
                        ((Boolean) obj).booleanValue();
                        int i52 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 3:
                        ((Boolean) obj).booleanValue();
                        int i6 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 4:
                        ((Boolean) obj).booleanValue();
                        int i7 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 5:
                        ((Boolean) obj).booleanValue();
                        int i8 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 6:
                        ((Boolean) obj).booleanValue();
                        int i9 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    default:
                        int i10 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                }
            }
        });
        final int i6 = 2;
        this.f4751G = m2475l(new C1333E(2), new InterfaceC1321b(this) { // from class: S1.b

            /* renamed from: b */
            public final /* synthetic */ PermissionActivity f2414b;

            {
                this.f2414b = this;
            }

            @Override // p105d.InterfaceC1321b
            /* renamed from: a */
            public final void mo1433a(Object obj) {
                PermissionActivity permissionActivity = this.f2414b;
                switch (i6) {
                    case 0:
                        ((Boolean) obj).booleanValue();
                        int i32 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 1:
                        int i42 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                    case 2:
                        ((Boolean) obj).booleanValue();
                        int i52 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 3:
                        ((Boolean) obj).booleanValue();
                        int i62 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 4:
                        ((Boolean) obj).booleanValue();
                        int i7 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 5:
                        ((Boolean) obj).booleanValue();
                        int i8 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 6:
                        ((Boolean) obj).booleanValue();
                        int i9 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    default:
                        int i10 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                }
            }
        });
        final int i7 = 3;
        this.f4752H = m2475l(new C1333E(2), new InterfaceC1321b(this) { // from class: S1.b

            /* renamed from: b */
            public final /* synthetic */ PermissionActivity f2414b;

            {
                this.f2414b = this;
            }

            @Override // p105d.InterfaceC1321b
            /* renamed from: a */
            public final void mo1433a(Object obj) {
                PermissionActivity permissionActivity = this.f2414b;
                switch (i7) {
                    case 0:
                        ((Boolean) obj).booleanValue();
                        int i32 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 1:
                        int i42 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                    case 2:
                        ((Boolean) obj).booleanValue();
                        int i52 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 3:
                        ((Boolean) obj).booleanValue();
                        int i62 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 4:
                        ((Boolean) obj).booleanValue();
                        int i72 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 5:
                        ((Boolean) obj).booleanValue();
                        int i8 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 6:
                        ((Boolean) obj).booleanValue();
                        int i9 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    default:
                        int i10 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                }
            }
        });
        final int i8 = 4;
        this.f4753I = m2475l(new C1333E(2), new InterfaceC1321b(this) { // from class: S1.b

            /* renamed from: b */
            public final /* synthetic */ PermissionActivity f2414b;

            {
                this.f2414b = this;
            }

            @Override // p105d.InterfaceC1321b
            /* renamed from: a */
            public final void mo1433a(Object obj) {
                PermissionActivity permissionActivity = this.f2414b;
                switch (i8) {
                    case 0:
                        ((Boolean) obj).booleanValue();
                        int i32 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 1:
                        int i42 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                    case 2:
                        ((Boolean) obj).booleanValue();
                        int i52 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 3:
                        ((Boolean) obj).booleanValue();
                        int i62 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 4:
                        ((Boolean) obj).booleanValue();
                        int i72 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 5:
                        ((Boolean) obj).booleanValue();
                        int i82 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 6:
                        ((Boolean) obj).booleanValue();
                        int i9 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    default:
                        int i10 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                }
            }
        });
        final int i9 = 5;
        this.f4754J = m2475l(new C1333E(2), new InterfaceC1321b(this) { // from class: S1.b

            /* renamed from: b */
            public final /* synthetic */ PermissionActivity f2414b;

            {
                this.f2414b = this;
            }

            @Override // p105d.InterfaceC1321b
            /* renamed from: a */
            public final void mo1433a(Object obj) {
                PermissionActivity permissionActivity = this.f2414b;
                switch (i9) {
                    case 0:
                        ((Boolean) obj).booleanValue();
                        int i32 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 1:
                        int i42 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                    case 2:
                        ((Boolean) obj).booleanValue();
                        int i52 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 3:
                        ((Boolean) obj).booleanValue();
                        int i62 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 4:
                        ((Boolean) obj).booleanValue();
                        int i72 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 5:
                        ((Boolean) obj).booleanValue();
                        int i82 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    case 6:
                        ((Boolean) obj).booleanValue();
                        int i92 = PermissionActivity.f4745M;
                        permissionActivity.m3136A();
                        break;
                    default:
                        int i10 = PermissionActivity.f4745M;
                        AbstractC1547i.m3505e("it", (Map) obj);
                        permissionActivity.m3136A();
                        break;
                }
            }
        });
    }

    /* renamed from: v */
    public static final void m3134v(PermissionActivity permissionActivity, LinearLayout linearLayout, String str, String str2, String str3, int i, InterfaceC1517a interfaceC1517a) {
        LinearLayout linearLayout2 = new LinearLayout(permissionActivity);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackground(AbstractC0171a.m391b(permissionActivity, R.drawable.bg_jarvis_card));
        linearLayout2.setPadding(permissionActivity.m3137w(18), permissionActivity.m3137w(18), permissionActivity.m3137w(18), permissionActivity.m3137w(18));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = permissionActivity.m3137w(14);
        linearLayout2.setLayoutParams(layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(permissionActivity);
        linearLayout3.setGravity(16);
        linearLayout3.setOrientation(0);
        ImageView imageView = new ImageView(permissionActivity);
        imageView.setImageResource(i);
        imageView.setImageTintList(ColorStateList.valueOf(permissionActivity.m3138x(R.attr.themeAccent)));
        imageView.setBackground(AbstractC0171a.m391b(permissionActivity, R.drawable.bg_jarvis_avatar));
        imageView.setPadding(permissionActivity.m3137w(8), permissionActivity.m3137w(8), permissionActivity.m3137w(8), permissionActivity.m3137w(8));
        imageView.setContentDescription(null);
        linearLayout3.addView(imageView, new LinearLayout.LayoutParams(permissionActivity.m3137w(40), permissionActivity.m3137w(40)));
        LinearLayout linearLayout4 = new LinearLayout(permissionActivity);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(permissionActivity.m3137w(14), 0, permissionActivity.m3137w(8), 0);
        TextView textView = new TextView(permissionActivity);
        textView.setText(str2);
        textView.setTextColor(permissionActivity.m3138x(R.attr.themeTextPrimary));
        textView.setTextSize(15.0f);
        textView.setTypeface(textView.getTypeface(), 1);
        TextView textView2 = new TextView(permissionActivity);
        textView2.setText("Checking…");
        textView2.setTextColor(permissionActivity.m3138x(R.attr.themeTextMuted));
        textView2.setTextSize(12.0f);
        linearLayout4.addView(textView);
        linearLayout4.addView(textView2);
        linearLayout3.addView(linearLayout4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        Button button = new Button(permissionActivity);
        button.setText("Grant");
        button.setTextSize(12.0f);
        button.setTypeface(button.getTypeface(), 1);
        button.setTextColor(-1);
        button.setBackground(AbstractC0171a.m391b(permissionActivity, R.drawable.bg_jarvis_pill_button));
        button.setPadding(permissionActivity.m3137w(12), 0, permissionActivity.m3137w(12), 0);
        button.setOnClickListener(new ViewOnClickListenerC0599h(1, interfaceC1517a));
        linearLayout3.addView(button, new LinearLayout.LayoutParams(-2, permissionActivity.m3137w(36)));
        TextView textView3 = new TextView(permissionActivity);
        textView3.setText(str3);
        textView3.setTextColor(permissionActivity.m3138x(R.attr.themeTextMuted));
        textView3.setTextSize(12.0f);
        textView3.setPadding(0, permissionActivity.m3137w(10), 0, 0);
        linearLayout2.addView(linearLayout3);
        linearLayout2.addView(textView3);
        linearLayout.addView(linearLayout2);
        permissionActivity.f4755K.put(str, textView2);
        permissionActivity.f4756L.put(str, button);
    }

    /* renamed from: y */
    public static void m3135y(boolean z2, TextView textView, Button button) {
        if (z2) {
            textView.setText("Active & Granted ✓");
            textView.setTextColor(Color.parseColor("#10B981"));
            button.setText("Manage");
            button.setAlpha(1.0f);
            button.setEnabled(true);
            return;
        }
        textView.setText("Action Required • Tap Grant");
        textView.setTextColor(Color.parseColor("#F59E0B"));
        button.setText("Grant");
        button.setAlpha(1.0f);
        button.setEnabled(true);
    }

    /* renamed from: A */
    public final void m3136A() {
        boolean m971j0 = AbstractC0415l.m971j0(this);
        boolean z2 = AbstractC0415l.m966h(this, "android.permission.ACCESS_FINE_LOCATION") == 0 || AbstractC0415l.m966h(this, "android.permission.ACCESS_COARSE_LOCATION") == 0;
        boolean m969i0 = AbstractC0415l.m969i0(this);
        boolean canDrawOverlays = Settings.canDrawOverlays(this);
        boolean m972k0 = AbstractC0415l.m972k0(this);
        C0434e c0434e = this.f4746B;
        if (c0434e == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        TextView textView = c0434e.f1579l;
        if (c0434e == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        m3135y(m971j0, textView, c0434e.f1573f);
        C0434e c0434e2 = this.f4746B;
        if (c0434e2 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        TextView textView2 = c0434e2.f1578k;
        if (c0434e2 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        m3135y(z2, textView2, c0434e2.f1572e);
        C0434e c0434e3 = this.f4746B;
        if (c0434e3 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        TextView textView3 = c0434e3.f1580m;
        if (c0434e3 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        m3135y(m969i0, textView3, c0434e3.f1574g);
        C0434e c0434e4 = this.f4746B;
        if (c0434e4 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        TextView textView4 = c0434e4.f1581n;
        if (c0434e4 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        m3135y(canDrawOverlays, textView4, c0434e4.f1575h);
        C0434e c0434e5 = this.f4746B;
        if (c0434e5 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        TextView textView5 = c0434e5.f1577j;
        if (c0434e5 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        m3135y(m972k0, textView5, c0434e5.f1570c);
        m3139z("contacts", AbstractC0415l.m966h(this, "android.permission.READ_CONTACTS") == 0);
        m3139z("phone", AbstractC0415l.m966h(this, "android.permission.CALL_PHONE") == 0);
        m3139z("camera", AbstractC0415l.m966h(this, "android.permission.CAMERA") == 0);
        m3139z("bluetooth", Build.VERSION.SDK_INT < 31 || AbstractC0415l.m966h(this, "android.permission.BLUETOOTH_CONNECT") == 0);
        m3139z("battery", AbstractC0415l.m967h0(this));
        m3139z("brightness", Settings.System.canWrite(this));
        if (m971j0 && z2 && m969i0 && m972k0) {
            C0434e c0434e6 = this.f4746B;
            if (c0434e6 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0434e6.f1571d.setText("ALL ESSENTIAL PERMISSIONS GRANTED ✓");
            C0434e c0434e7 = this.f4746B;
            if (c0434e7 == null) {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
            c0434e7.f1571d.setAlpha(0.7f);
            C0434e c0434e8 = this.f4746B;
            if (c0434e8 != null) {
                c0434e8.f1571d.setEnabled(false);
                return;
            } else {
                AbstractC1547i.m3508h("binding");
                throw null;
            }
        }
        C0434e c0434e9 = this.f4746B;
        if (c0434e9 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        c0434e9.f1571d.setText("GRANT ALL PERMISSIONS");
        C0434e c0434e10 = this.f4746B;
        if (c0434e10 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        c0434e10.f1571d.setAlpha(1.0f);
        C0434e c0434e11 = this.f4746B;
        if (c0434e11 != null) {
            c0434e11.f1571d.setEnabled(true);
        } else {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
    }

    @Override // p120h.AbstractActivityC1430i, p096b.AbstractActivityC1120o, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object obj;
        int i;
        AbstractC0730a.m1577d(this);
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_permission, (ViewGroup) null, false);
        int i3 = R.id.btnBack;
        ImageButton imageButton = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnBack);
        if (imageButton != null) {
            i3 = R.id.btnGrantAccessibility;
            Button button = (Button) AbstractC2197a.m4578c(inflate, R.id.btnGrantAccessibility);
            if (button != null) {
                i3 = R.id.btnGrantAll;
                Button button2 = (Button) AbstractC2197a.m4578c(inflate, R.id.btnGrantAll);
                if (button2 != null) {
                    i3 = R.id.btnGrantLocation;
                    Button button3 = (Button) AbstractC2197a.m4578c(inflate, R.id.btnGrantLocation);
                    if (button3 != null) {
                        i3 = R.id.btnGrantMic;
                        Button button4 = (Button) AbstractC2197a.m4578c(inflate, R.id.btnGrantMic);
                        if (button4 != null) {
                            i3 = R.id.btnGrantNotification;
                            Button button5 = (Button) AbstractC2197a.m4578c(inflate, R.id.btnGrantNotification);
                            if (button5 != null) {
                                i3 = R.id.btnGrantOverlay;
                                Button button6 = (Button) AbstractC2197a.m4578c(inflate, R.id.btnGrantOverlay);
                                if (button6 != null) {
                                    i3 = R.id.btnOpenSettings;
                                    MaterialButton materialButton = (MaterialButton) AbstractC2197a.m4578c(inflate, R.id.btnOpenSettings);
                                    if (materialButton != null) {
                                        i3 = R.id.cardAccessibilityPermission;
                                        if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardAccessibilityPermission)) != null) {
                                            int i4 = R.id.cardLocationPermission;
                                            if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardLocationPermission)) != null) {
                                                i4 = R.id.cardMicPermission;
                                                if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardMicPermission)) != null) {
                                                    i4 = R.id.cardNotificationPermission;
                                                    if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardNotificationPermission)) != null) {
                                                        i4 = R.id.cardOverlayPermission;
                                                        if (((LinearLayout) AbstractC2197a.m4578c(inflate, R.id.cardOverlayPermission)) != null) {
                                                            i4 = R.id.tvStatusAccessibility;
                                                            TextView textView = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvStatusAccessibility);
                                                            if (textView != null) {
                                                                i4 = R.id.tvStatusLocation;
                                                                TextView textView2 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvStatusLocation);
                                                                if (textView2 != null) {
                                                                    i4 = R.id.tvStatusMic;
                                                                    TextView textView3 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvStatusMic);
                                                                    if (textView3 != null) {
                                                                        i4 = R.id.tvStatusNotification;
                                                                        TextView textView4 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvStatusNotification);
                                                                        if (textView4 != null) {
                                                                            i4 = R.id.tvStatusOverlay;
                                                                            TextView textView5 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvStatusOverlay);
                                                                            if (textView5 != null) {
                                                                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) inflate;
                                                                                this.f4746B = new C0434e(coordinatorLayout, imageButton, button, button2, button3, button4, button5, button6, materialButton, textView, textView2, textView3, textView4, textView5);
                                                                                setContentView(coordinatorLayout);
                                                                                C0434e c0434e = this.f4746B;
                                                                                if (c0434e == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                CoordinatorLayout coordinatorLayout2 = c0434e.f1568a;
                                                                                AbstractC1547i.m3504d("getRoot(...)", coordinatorLayout2);
                                                                                AbstractC0730a.m1576c(coordinatorLayout2);
                                                                                C0434e c0434e2 = this.f4746B;
                                                                                if (c0434e2 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i5 = 0;
                                                                                c0434e2.f1569b.setOnClickListener(new View.OnClickListener(this) { // from class: S1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ PermissionActivity f2412c;

                                                                                    {
                                                                                        this.f2412c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        PermissionActivity permissionActivity = this.f2412c;
                                                                                        switch (i5) {
                                                                                            case 0:
                                                                                                int i6 = PermissionActivity.f4745M;
                                                                                                permissionActivity.finish();
                                                                                                break;
                                                                                            case 1:
                                                                                                int i7 = PermissionActivity.f4745M;
                                                                                                if (AbstractC0415l.m971j0(permissionActivity)) {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    permissionActivity.f4747C.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                    break;
                                                                                                }
                                                                                            case 2:
                                                                                                int i8 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    permissionActivity.f4748D.mo3160a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            case 3:
                                                                                                int i9 = PermissionActivity.f4745M;
                                                                                                if (Build.VERSION.SDK_INT >= 33) {
                                                                                                    if (AbstractC0415l.m969i0(permissionActivity)) {
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    } else {
                                                                                                        permissionActivity.f4749E.mo3160a("android.permission.POST_NOTIFICATIONS");
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.m3136A();
                                                                                                    break;
                                                                                                }
                                                                                            case 4:
                                                                                                int i10 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (Settings.canDrawOverlays(permissionActivity)) {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                            case 5:
                                                                                                int i11 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                try {
                                                                                                    Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                    intent.addFlags(268435456);
                                                                                                    permissionActivity.startActivity(intent);
                                                                                                    break;
                                                                                                } catch (Exception unused) {
                                                                                                    return;
                                                                                                }
                                                                                            case 6:
                                                                                                int i12 = PermissionActivity.f4745M;
                                                                                                permissionActivity.getClass();
                                                                                                ArrayList arrayList = new ArrayList();
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                    arrayList.add("android.permission.RECORD_AUDIO");
                                                                                                }
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                                                                                                    arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                                                                                                }
                                                                                                int i13 = Build.VERSION.SDK_INT;
                                                                                                if (i13 >= 33 && i13 >= 33 && AbstractC0415l.m966h(permissionActivity, "android.permission.POST_NOTIFICATIONS") != 0) {
                                                                                                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                                                                }
                                                                                                for (String str : AbstractC0930j.m1931g0("android.permission.READ_CONTACTS", "android.permission.CALL_PHONE", "android.permission.CAMERA")) {
                                                                                                    if (AbstractC0415l.m966h(permissionActivity, str) != 0) {
                                                                                                        arrayList.add(str);
                                                                                                    }
                                                                                                }
                                                                                                if (Build.VERSION.SDK_INT >= 31 && AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                    arrayList.add("android.permission.BLUETOOTH_CONNECT");
                                                                                                }
                                                                                                if (arrayList.isEmpty()) {
                                                                                                    if (AbstractC0415l.m972k0(permissionActivity)) {
                                                                                                        if (!Settings.canDrawOverlays(permissionActivity)) {
                                                                                                            AbstractC0415l.m994z0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        } catch (Exception unused2) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.f4750F.mo3160a(arrayList.toArray(new String[0]));
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            default:
                                                                                                int i14 = PermissionActivity.f4745M;
                                                                                                AbstractC0415l.m983s0(permissionActivity);
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                C0434e c0434e3 = this.f4746B;
                                                                                if (c0434e3 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                CoordinatorLayout coordinatorLayout3 = c0434e3.f1568a;
                                                                                AbstractC1547i.m3503c("null cannot be cast to non-null type android.view.ViewGroup", coordinatorLayout3);
                                                                                View childAt = coordinatorLayout3.getChildAt(0);
                                                                                NestedScrollView nestedScrollView = childAt instanceof NestedScrollView ? (NestedScrollView) childAt : null;
                                                                                if (nestedScrollView != null) {
                                                                                    View childAt2 = nestedScrollView.getChildAt(0);
                                                                                    ViewGroup viewGroup = childAt2 instanceof LinearLayout ? (LinearLayout) childAt2 : null;
                                                                                    if (viewGroup != null) {
                                                                                        Iterator it = AbstractC0979a.m2039b0(0, viewGroup.getChildCount()).iterator();
                                                                                        while (true) {
                                                                                            C1950b c1950b = (C1950b) it;
                                                                                            if (!c1950b.f6618d) {
                                                                                                obj = null;
                                                                                                break;
                                                                                            } else {
                                                                                                obj = c1950b.next();
                                                                                                if (viewGroup.getChildAt(((Number) obj).intValue()).getId() == R.id.cardAccessibilityPermission) {
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        Integer num = (Integer) obj;
                                                                                        if (num != null) {
                                                                                            i = num.intValue() + 1;
                                                                                        } else {
                                                                                            int childCount = viewGroup.getChildCount() - 2;
                                                                                            i = childCount >= 0 ? childCount : 0;
                                                                                        }
                                                                                        LinearLayout linearLayout = new LinearLayout(this);
                                                                                        linearLayout.setOrientation(1);
                                                                                        final int i6 = 0;
                                                                                        m3134v(this, linearLayout, "contacts", "Contacts", "Lets WhatsApp and calling features resolve saved contact names.", R.drawable.ic_nav_chat, new InterfaceC1517a(this) { // from class: S1.c

                                                                                            /* renamed from: c */
                                                                                            public final /* synthetic */ PermissionActivity f2416c;

                                                                                            {
                                                                                                this.f2416c = this;
                                                                                            }

                                                                                            @Override // p133k2.InterfaceC1517a
                                                                                            public final Object invoke() {
                                                                                                C0914j c0914j = C0914j.f3069a;
                                                                                                PermissionActivity permissionActivity = this.f2416c;
                                                                                                switch (i6) {
                                                                                                    case 0:
                                                                                                        int i7 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.READ_CONTACTS") != 0) {
                                                                                                            permissionActivity.f4751G.mo3160a("android.permission.READ_CONTACTS");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 1:
                                                                                                        int i8 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CALL_PHONE") != 0) {
                                                                                                            permissionActivity.f4752H.mo3160a("android.permission.CALL_PHONE");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 2:
                                                                                                        int i9 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CAMERA") != 0) {
                                                                                                            permissionActivity.f4753I.mo3160a("android.permission.CAMERA");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 3:
                                                                                                        int i10 = PermissionActivity.f4745M;
                                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                                            permissionActivity.getClass();
                                                                                                            if (AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                                permissionActivity.f4754J.mo3160a("android.permission.BLUETOOTH_CONNECT");
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    case 4:
                                                                                                        int i11 = PermissionActivity.f4745M;
                                                                                                        AbstractC0415l.m992y0(permissionActivity);
                                                                                                        break;
                                                                                                    default:
                                                                                                        int i12 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        try {
                                                                                                            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent.setData(Uri.parse("package:" + permissionActivity.getPackageName()));
                                                                                                            intent.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent);
                                                                                                            break;
                                                                                                        } catch (Exception unused) {
                                                                                                            Intent intent2 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        }
                                                                                                }
                                                                                                return c0914j;
                                                                                            }
                                                                                        });
                                                                                        final int i7 = 1;
                                                                                        m3134v(this, linearLayout, "phone", "Phone calls", "Needed only when you ask JARVIS to place a normal phone call.", R.drawable.ic_settings_voice, new InterfaceC1517a(this) { // from class: S1.c

                                                                                            /* renamed from: c */
                                                                                            public final /* synthetic */ PermissionActivity f2416c;

                                                                                            {
                                                                                                this.f2416c = this;
                                                                                            }

                                                                                            @Override // p133k2.InterfaceC1517a
                                                                                            public final Object invoke() {
                                                                                                C0914j c0914j = C0914j.f3069a;
                                                                                                PermissionActivity permissionActivity = this.f2416c;
                                                                                                switch (i7) {
                                                                                                    case 0:
                                                                                                        int i72 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.READ_CONTACTS") != 0) {
                                                                                                            permissionActivity.f4751G.mo3160a("android.permission.READ_CONTACTS");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 1:
                                                                                                        int i8 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CALL_PHONE") != 0) {
                                                                                                            permissionActivity.f4752H.mo3160a("android.permission.CALL_PHONE");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 2:
                                                                                                        int i9 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CAMERA") != 0) {
                                                                                                            permissionActivity.f4753I.mo3160a("android.permission.CAMERA");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 3:
                                                                                                        int i10 = PermissionActivity.f4745M;
                                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                                            permissionActivity.getClass();
                                                                                                            if (AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                                permissionActivity.f4754J.mo3160a("android.permission.BLUETOOTH_CONNECT");
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    case 4:
                                                                                                        int i11 = PermissionActivity.f4745M;
                                                                                                        AbstractC0415l.m992y0(permissionActivity);
                                                                                                        break;
                                                                                                    default:
                                                                                                        int i12 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        try {
                                                                                                            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent.setData(Uri.parse("package:" + permissionActivity.getPackageName()));
                                                                                                            intent.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent);
                                                                                                            break;
                                                                                                        } catch (Exception unused) {
                                                                                                            Intent intent2 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        }
                                                                                                }
                                                                                                return c0914j;
                                                                                            }
                                                                                        });
                                                                                        final int i8 = 2;
                                                                                        m3134v(this, linearLayout, "camera", "Camera and flashlight", "Camera access is used only for the flashlight control.", R.drawable.ic_settings_orb, new InterfaceC1517a(this) { // from class: S1.c

                                                                                            /* renamed from: c */
                                                                                            public final /* synthetic */ PermissionActivity f2416c;

                                                                                            {
                                                                                                this.f2416c = this;
                                                                                            }

                                                                                            @Override // p133k2.InterfaceC1517a
                                                                                            public final Object invoke() {
                                                                                                C0914j c0914j = C0914j.f3069a;
                                                                                                PermissionActivity permissionActivity = this.f2416c;
                                                                                                switch (i8) {
                                                                                                    case 0:
                                                                                                        int i72 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.READ_CONTACTS") != 0) {
                                                                                                            permissionActivity.f4751G.mo3160a("android.permission.READ_CONTACTS");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 1:
                                                                                                        int i82 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CALL_PHONE") != 0) {
                                                                                                            permissionActivity.f4752H.mo3160a("android.permission.CALL_PHONE");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 2:
                                                                                                        int i9 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CAMERA") != 0) {
                                                                                                            permissionActivity.f4753I.mo3160a("android.permission.CAMERA");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 3:
                                                                                                        int i10 = PermissionActivity.f4745M;
                                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                                            permissionActivity.getClass();
                                                                                                            if (AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                                permissionActivity.f4754J.mo3160a("android.permission.BLUETOOTH_CONNECT");
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    case 4:
                                                                                                        int i11 = PermissionActivity.f4745M;
                                                                                                        AbstractC0415l.m992y0(permissionActivity);
                                                                                                        break;
                                                                                                    default:
                                                                                                        int i12 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        try {
                                                                                                            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent.setData(Uri.parse("package:" + permissionActivity.getPackageName()));
                                                                                                            intent.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent);
                                                                                                            break;
                                                                                                        } catch (Exception unused) {
                                                                                                            Intent intent2 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        }
                                                                                                }
                                                                                                return c0914j;
                                                                                            }
                                                                                        });
                                                                                        final int i9 = 3;
                                                                                        m3134v(this, linearLayout, "bluetooth", "Nearby Bluetooth devices", "Optional: allows JARVIS to detect and route audio to a connected headset.", R.drawable.ic_settings_plug, new InterfaceC1517a(this) { // from class: S1.c

                                                                                            /* renamed from: c */
                                                                                            public final /* synthetic */ PermissionActivity f2416c;

                                                                                            {
                                                                                                this.f2416c = this;
                                                                                            }

                                                                                            @Override // p133k2.InterfaceC1517a
                                                                                            public final Object invoke() {
                                                                                                C0914j c0914j = C0914j.f3069a;
                                                                                                PermissionActivity permissionActivity = this.f2416c;
                                                                                                switch (i9) {
                                                                                                    case 0:
                                                                                                        int i72 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.READ_CONTACTS") != 0) {
                                                                                                            permissionActivity.f4751G.mo3160a("android.permission.READ_CONTACTS");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 1:
                                                                                                        int i82 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CALL_PHONE") != 0) {
                                                                                                            permissionActivity.f4752H.mo3160a("android.permission.CALL_PHONE");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 2:
                                                                                                        int i92 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CAMERA") != 0) {
                                                                                                            permissionActivity.f4753I.mo3160a("android.permission.CAMERA");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 3:
                                                                                                        int i10 = PermissionActivity.f4745M;
                                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                                            permissionActivity.getClass();
                                                                                                            if (AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                                permissionActivity.f4754J.mo3160a("android.permission.BLUETOOTH_CONNECT");
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    case 4:
                                                                                                        int i11 = PermissionActivity.f4745M;
                                                                                                        AbstractC0415l.m992y0(permissionActivity);
                                                                                                        break;
                                                                                                    default:
                                                                                                        int i12 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        try {
                                                                                                            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent.setData(Uri.parse("package:" + permissionActivity.getPackageName()));
                                                                                                            intent.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent);
                                                                                                            break;
                                                                                                        } catch (Exception unused) {
                                                                                                            Intent intent2 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        }
                                                                                                }
                                                                                                return c0914j;
                                                                                            }
                                                                                        });
                                                                                        final int i10 = 4;
                                                                                        m3134v(this, linearLayout, "battery", "Background battery access", "Recommended on Vivo devices so voice service and overlay can stay active in the background.", R.drawable.ic_settings_silent, new InterfaceC1517a(this) { // from class: S1.c

                                                                                            /* renamed from: c */
                                                                                            public final /* synthetic */ PermissionActivity f2416c;

                                                                                            {
                                                                                                this.f2416c = this;
                                                                                            }

                                                                                            @Override // p133k2.InterfaceC1517a
                                                                                            public final Object invoke() {
                                                                                                C0914j c0914j = C0914j.f3069a;
                                                                                                PermissionActivity permissionActivity = this.f2416c;
                                                                                                switch (i10) {
                                                                                                    case 0:
                                                                                                        int i72 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.READ_CONTACTS") != 0) {
                                                                                                            permissionActivity.f4751G.mo3160a("android.permission.READ_CONTACTS");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 1:
                                                                                                        int i82 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CALL_PHONE") != 0) {
                                                                                                            permissionActivity.f4752H.mo3160a("android.permission.CALL_PHONE");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 2:
                                                                                                        int i92 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CAMERA") != 0) {
                                                                                                            permissionActivity.f4753I.mo3160a("android.permission.CAMERA");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 3:
                                                                                                        int i102 = PermissionActivity.f4745M;
                                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                                            permissionActivity.getClass();
                                                                                                            if (AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                                permissionActivity.f4754J.mo3160a("android.permission.BLUETOOTH_CONNECT");
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    case 4:
                                                                                                        int i11 = PermissionActivity.f4745M;
                                                                                                        AbstractC0415l.m992y0(permissionActivity);
                                                                                                        break;
                                                                                                    default:
                                                                                                        int i12 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        try {
                                                                                                            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent.setData(Uri.parse("package:" + permissionActivity.getPackageName()));
                                                                                                            intent.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent);
                                                                                                            break;
                                                                                                        } catch (Exception unused) {
                                                                                                            Intent intent2 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        }
                                                                                                }
                                                                                                return c0914j;
                                                                                            }
                                                                                        });
                                                                                        final int i11 = 5;
                                                                                        m3134v(this, linearLayout, "brightness", "Modify system settings", "Optional: lets JARVIS adjust screen brightness when you ask.", R.drawable.ic_settings_palette, new InterfaceC1517a(this) { // from class: S1.c

                                                                                            /* renamed from: c */
                                                                                            public final /* synthetic */ PermissionActivity f2416c;

                                                                                            {
                                                                                                this.f2416c = this;
                                                                                            }

                                                                                            @Override // p133k2.InterfaceC1517a
                                                                                            public final Object invoke() {
                                                                                                C0914j c0914j = C0914j.f3069a;
                                                                                                PermissionActivity permissionActivity = this.f2416c;
                                                                                                switch (i11) {
                                                                                                    case 0:
                                                                                                        int i72 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.READ_CONTACTS") != 0) {
                                                                                                            permissionActivity.f4751G.mo3160a("android.permission.READ_CONTACTS");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 1:
                                                                                                        int i82 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CALL_PHONE") != 0) {
                                                                                                            permissionActivity.f4752H.mo3160a("android.permission.CALL_PHONE");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 2:
                                                                                                        int i92 = PermissionActivity.f4745M;
                                                                                                        permissionActivity.getClass();
                                                                                                        if (AbstractC0415l.m966h(permissionActivity, "android.permission.CAMERA") != 0) {
                                                                                                            permissionActivity.f4753I.mo3160a("android.permission.CAMERA");
                                                                                                            break;
                                                                                                        } else {
                                                                                                            AbstractC0415l.m983s0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    case 3:
                                                                                                        int i102 = PermissionActivity.f4745M;
                                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                                            permissionActivity.getClass();
                                                                                                            if (AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                                permissionActivity.f4754J.mo3160a("android.permission.BLUETOOTH_CONNECT");
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    case 4:
                                                                                                        int i112 = PermissionActivity.f4745M;
                                                                                                        AbstractC0415l.m992y0(permissionActivity);
                                                                                                        break;
                                                                                                    default:
                                                                                                        int i12 = PermissionActivity.f4745M;
                                                                                                        AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                        try {
                                                                                                            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent.setData(Uri.parse("package:" + permissionActivity.getPackageName()));
                                                                                                            intent.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent);
                                                                                                            break;
                                                                                                        } catch (Exception unused) {
                                                                                                            Intent intent2 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        }
                                                                                                }
                                                                                                return c0914j;
                                                                                            }
                                                                                        });
                                                                                        TextView textView6 = new TextView(this);
                                                                                        textView6.setText("Screen sharing uses Android’s one-time screen-capture confirmation when you start sharing. Internet, network, notifications, and foreground-service access are managed by Android.");
                                                                                        textView6.setTextColor(m3138x(R.attr.themeTextMuted));
                                                                                        textView6.setTextSize(11.0f);
                                                                                        textView6.setPadding(m3137w(4), m3137w(4), m3137w(4), m3137w(16));
                                                                                        linearLayout.addView(textView6);
                                                                                        viewGroup.addView(linearLayout, i);
                                                                                    }
                                                                                }
                                                                                C0434e c0434e4 = this.f4746B;
                                                                                if (c0434e4 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i12 = 1;
                                                                                c0434e4.f1573f.setOnClickListener(new View.OnClickListener(this) { // from class: S1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ PermissionActivity f2412c;

                                                                                    {
                                                                                        this.f2412c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        PermissionActivity permissionActivity = this.f2412c;
                                                                                        switch (i12) {
                                                                                            case 0:
                                                                                                int i62 = PermissionActivity.f4745M;
                                                                                                permissionActivity.finish();
                                                                                                break;
                                                                                            case 1:
                                                                                                int i72 = PermissionActivity.f4745M;
                                                                                                if (AbstractC0415l.m971j0(permissionActivity)) {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    permissionActivity.f4747C.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                    break;
                                                                                                }
                                                                                            case 2:
                                                                                                int i82 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    permissionActivity.f4748D.mo3160a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            case 3:
                                                                                                int i92 = PermissionActivity.f4745M;
                                                                                                if (Build.VERSION.SDK_INT >= 33) {
                                                                                                    if (AbstractC0415l.m969i0(permissionActivity)) {
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    } else {
                                                                                                        permissionActivity.f4749E.mo3160a("android.permission.POST_NOTIFICATIONS");
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.m3136A();
                                                                                                    break;
                                                                                                }
                                                                                            case 4:
                                                                                                int i102 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (Settings.canDrawOverlays(permissionActivity)) {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                            case 5:
                                                                                                int i112 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                try {
                                                                                                    Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                    intent.addFlags(268435456);
                                                                                                    permissionActivity.startActivity(intent);
                                                                                                    break;
                                                                                                } catch (Exception unused) {
                                                                                                    return;
                                                                                                }
                                                                                            case 6:
                                                                                                int i122 = PermissionActivity.f4745M;
                                                                                                permissionActivity.getClass();
                                                                                                ArrayList arrayList = new ArrayList();
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                    arrayList.add("android.permission.RECORD_AUDIO");
                                                                                                }
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                                                                                                    arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                                                                                                }
                                                                                                int i13 = Build.VERSION.SDK_INT;
                                                                                                if (i13 >= 33 && i13 >= 33 && AbstractC0415l.m966h(permissionActivity, "android.permission.POST_NOTIFICATIONS") != 0) {
                                                                                                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                                                                }
                                                                                                for (String str : AbstractC0930j.m1931g0("android.permission.READ_CONTACTS", "android.permission.CALL_PHONE", "android.permission.CAMERA")) {
                                                                                                    if (AbstractC0415l.m966h(permissionActivity, str) != 0) {
                                                                                                        arrayList.add(str);
                                                                                                    }
                                                                                                }
                                                                                                if (Build.VERSION.SDK_INT >= 31 && AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                    arrayList.add("android.permission.BLUETOOTH_CONNECT");
                                                                                                }
                                                                                                if (arrayList.isEmpty()) {
                                                                                                    if (AbstractC0415l.m972k0(permissionActivity)) {
                                                                                                        if (!Settings.canDrawOverlays(permissionActivity)) {
                                                                                                            AbstractC0415l.m994z0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        } catch (Exception unused2) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.f4750F.mo3160a(arrayList.toArray(new String[0]));
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            default:
                                                                                                int i14 = PermissionActivity.f4745M;
                                                                                                AbstractC0415l.m983s0(permissionActivity);
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                C0434e c0434e5 = this.f4746B;
                                                                                if (c0434e5 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i13 = 2;
                                                                                c0434e5.f1572e.setOnClickListener(new View.OnClickListener(this) { // from class: S1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ PermissionActivity f2412c;

                                                                                    {
                                                                                        this.f2412c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        PermissionActivity permissionActivity = this.f2412c;
                                                                                        switch (i13) {
                                                                                            case 0:
                                                                                                int i62 = PermissionActivity.f4745M;
                                                                                                permissionActivity.finish();
                                                                                                break;
                                                                                            case 1:
                                                                                                int i72 = PermissionActivity.f4745M;
                                                                                                if (AbstractC0415l.m971j0(permissionActivity)) {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    permissionActivity.f4747C.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                    break;
                                                                                                }
                                                                                            case 2:
                                                                                                int i82 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    permissionActivity.f4748D.mo3160a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            case 3:
                                                                                                int i92 = PermissionActivity.f4745M;
                                                                                                if (Build.VERSION.SDK_INT >= 33) {
                                                                                                    if (AbstractC0415l.m969i0(permissionActivity)) {
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    } else {
                                                                                                        permissionActivity.f4749E.mo3160a("android.permission.POST_NOTIFICATIONS");
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.m3136A();
                                                                                                    break;
                                                                                                }
                                                                                            case 4:
                                                                                                int i102 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (Settings.canDrawOverlays(permissionActivity)) {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                            case 5:
                                                                                                int i112 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                try {
                                                                                                    Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                    intent.addFlags(268435456);
                                                                                                    permissionActivity.startActivity(intent);
                                                                                                    break;
                                                                                                } catch (Exception unused) {
                                                                                                    return;
                                                                                                }
                                                                                            case 6:
                                                                                                int i122 = PermissionActivity.f4745M;
                                                                                                permissionActivity.getClass();
                                                                                                ArrayList arrayList = new ArrayList();
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                    arrayList.add("android.permission.RECORD_AUDIO");
                                                                                                }
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                                                                                                    arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                                                                                                }
                                                                                                int i132 = Build.VERSION.SDK_INT;
                                                                                                if (i132 >= 33 && i132 >= 33 && AbstractC0415l.m966h(permissionActivity, "android.permission.POST_NOTIFICATIONS") != 0) {
                                                                                                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                                                                }
                                                                                                for (String str : AbstractC0930j.m1931g0("android.permission.READ_CONTACTS", "android.permission.CALL_PHONE", "android.permission.CAMERA")) {
                                                                                                    if (AbstractC0415l.m966h(permissionActivity, str) != 0) {
                                                                                                        arrayList.add(str);
                                                                                                    }
                                                                                                }
                                                                                                if (Build.VERSION.SDK_INT >= 31 && AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                    arrayList.add("android.permission.BLUETOOTH_CONNECT");
                                                                                                }
                                                                                                if (arrayList.isEmpty()) {
                                                                                                    if (AbstractC0415l.m972k0(permissionActivity)) {
                                                                                                        if (!Settings.canDrawOverlays(permissionActivity)) {
                                                                                                            AbstractC0415l.m994z0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        } catch (Exception unused2) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.f4750F.mo3160a(arrayList.toArray(new String[0]));
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            default:
                                                                                                int i14 = PermissionActivity.f4745M;
                                                                                                AbstractC0415l.m983s0(permissionActivity);
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                C0434e c0434e6 = this.f4746B;
                                                                                if (c0434e6 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i14 = 3;
                                                                                c0434e6.f1574g.setOnClickListener(new View.OnClickListener(this) { // from class: S1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ PermissionActivity f2412c;

                                                                                    {
                                                                                        this.f2412c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        PermissionActivity permissionActivity = this.f2412c;
                                                                                        switch (i14) {
                                                                                            case 0:
                                                                                                int i62 = PermissionActivity.f4745M;
                                                                                                permissionActivity.finish();
                                                                                                break;
                                                                                            case 1:
                                                                                                int i72 = PermissionActivity.f4745M;
                                                                                                if (AbstractC0415l.m971j0(permissionActivity)) {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    permissionActivity.f4747C.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                    break;
                                                                                                }
                                                                                            case 2:
                                                                                                int i82 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    permissionActivity.f4748D.mo3160a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            case 3:
                                                                                                int i92 = PermissionActivity.f4745M;
                                                                                                if (Build.VERSION.SDK_INT >= 33) {
                                                                                                    if (AbstractC0415l.m969i0(permissionActivity)) {
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    } else {
                                                                                                        permissionActivity.f4749E.mo3160a("android.permission.POST_NOTIFICATIONS");
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.m3136A();
                                                                                                    break;
                                                                                                }
                                                                                            case 4:
                                                                                                int i102 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (Settings.canDrawOverlays(permissionActivity)) {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                            case 5:
                                                                                                int i112 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                try {
                                                                                                    Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                    intent.addFlags(268435456);
                                                                                                    permissionActivity.startActivity(intent);
                                                                                                    break;
                                                                                                } catch (Exception unused) {
                                                                                                    return;
                                                                                                }
                                                                                            case 6:
                                                                                                int i122 = PermissionActivity.f4745M;
                                                                                                permissionActivity.getClass();
                                                                                                ArrayList arrayList = new ArrayList();
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                    arrayList.add("android.permission.RECORD_AUDIO");
                                                                                                }
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                                                                                                    arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                                                                                                }
                                                                                                int i132 = Build.VERSION.SDK_INT;
                                                                                                if (i132 >= 33 && i132 >= 33 && AbstractC0415l.m966h(permissionActivity, "android.permission.POST_NOTIFICATIONS") != 0) {
                                                                                                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                                                                }
                                                                                                for (String str : AbstractC0930j.m1931g0("android.permission.READ_CONTACTS", "android.permission.CALL_PHONE", "android.permission.CAMERA")) {
                                                                                                    if (AbstractC0415l.m966h(permissionActivity, str) != 0) {
                                                                                                        arrayList.add(str);
                                                                                                    }
                                                                                                }
                                                                                                if (Build.VERSION.SDK_INT >= 31 && AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                    arrayList.add("android.permission.BLUETOOTH_CONNECT");
                                                                                                }
                                                                                                if (arrayList.isEmpty()) {
                                                                                                    if (AbstractC0415l.m972k0(permissionActivity)) {
                                                                                                        if (!Settings.canDrawOverlays(permissionActivity)) {
                                                                                                            AbstractC0415l.m994z0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        } catch (Exception unused2) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.f4750F.mo3160a(arrayList.toArray(new String[0]));
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            default:
                                                                                                int i142 = PermissionActivity.f4745M;
                                                                                                AbstractC0415l.m983s0(permissionActivity);
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                C0434e c0434e7 = this.f4746B;
                                                                                if (c0434e7 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i15 = 4;
                                                                                c0434e7.f1575h.setOnClickListener(new View.OnClickListener(this) { // from class: S1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ PermissionActivity f2412c;

                                                                                    {
                                                                                        this.f2412c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        PermissionActivity permissionActivity = this.f2412c;
                                                                                        switch (i15) {
                                                                                            case 0:
                                                                                                int i62 = PermissionActivity.f4745M;
                                                                                                permissionActivity.finish();
                                                                                                break;
                                                                                            case 1:
                                                                                                int i72 = PermissionActivity.f4745M;
                                                                                                if (AbstractC0415l.m971j0(permissionActivity)) {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    permissionActivity.f4747C.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                    break;
                                                                                                }
                                                                                            case 2:
                                                                                                int i82 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    permissionActivity.f4748D.mo3160a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            case 3:
                                                                                                int i92 = PermissionActivity.f4745M;
                                                                                                if (Build.VERSION.SDK_INT >= 33) {
                                                                                                    if (AbstractC0415l.m969i0(permissionActivity)) {
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    } else {
                                                                                                        permissionActivity.f4749E.mo3160a("android.permission.POST_NOTIFICATIONS");
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.m3136A();
                                                                                                    break;
                                                                                                }
                                                                                            case 4:
                                                                                                int i102 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (Settings.canDrawOverlays(permissionActivity)) {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                            case 5:
                                                                                                int i112 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                try {
                                                                                                    Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                    intent.addFlags(268435456);
                                                                                                    permissionActivity.startActivity(intent);
                                                                                                    break;
                                                                                                } catch (Exception unused) {
                                                                                                    return;
                                                                                                }
                                                                                            case 6:
                                                                                                int i122 = PermissionActivity.f4745M;
                                                                                                permissionActivity.getClass();
                                                                                                ArrayList arrayList = new ArrayList();
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                    arrayList.add("android.permission.RECORD_AUDIO");
                                                                                                }
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                                                                                                    arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                                                                                                }
                                                                                                int i132 = Build.VERSION.SDK_INT;
                                                                                                if (i132 >= 33 && i132 >= 33 && AbstractC0415l.m966h(permissionActivity, "android.permission.POST_NOTIFICATIONS") != 0) {
                                                                                                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                                                                }
                                                                                                for (String str : AbstractC0930j.m1931g0("android.permission.READ_CONTACTS", "android.permission.CALL_PHONE", "android.permission.CAMERA")) {
                                                                                                    if (AbstractC0415l.m966h(permissionActivity, str) != 0) {
                                                                                                        arrayList.add(str);
                                                                                                    }
                                                                                                }
                                                                                                if (Build.VERSION.SDK_INT >= 31 && AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                    arrayList.add("android.permission.BLUETOOTH_CONNECT");
                                                                                                }
                                                                                                if (arrayList.isEmpty()) {
                                                                                                    if (AbstractC0415l.m972k0(permissionActivity)) {
                                                                                                        if (!Settings.canDrawOverlays(permissionActivity)) {
                                                                                                            AbstractC0415l.m994z0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        } catch (Exception unused2) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.f4750F.mo3160a(arrayList.toArray(new String[0]));
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            default:
                                                                                                int i142 = PermissionActivity.f4745M;
                                                                                                AbstractC0415l.m983s0(permissionActivity);
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                C0434e c0434e8 = this.f4746B;
                                                                                if (c0434e8 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i16 = 5;
                                                                                c0434e8.f1570c.setOnClickListener(new View.OnClickListener(this) { // from class: S1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ PermissionActivity f2412c;

                                                                                    {
                                                                                        this.f2412c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        PermissionActivity permissionActivity = this.f2412c;
                                                                                        switch (i16) {
                                                                                            case 0:
                                                                                                int i62 = PermissionActivity.f4745M;
                                                                                                permissionActivity.finish();
                                                                                                break;
                                                                                            case 1:
                                                                                                int i72 = PermissionActivity.f4745M;
                                                                                                if (AbstractC0415l.m971j0(permissionActivity)) {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    permissionActivity.f4747C.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                    break;
                                                                                                }
                                                                                            case 2:
                                                                                                int i82 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    permissionActivity.f4748D.mo3160a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            case 3:
                                                                                                int i92 = PermissionActivity.f4745M;
                                                                                                if (Build.VERSION.SDK_INT >= 33) {
                                                                                                    if (AbstractC0415l.m969i0(permissionActivity)) {
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    } else {
                                                                                                        permissionActivity.f4749E.mo3160a("android.permission.POST_NOTIFICATIONS");
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.m3136A();
                                                                                                    break;
                                                                                                }
                                                                                            case 4:
                                                                                                int i102 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (Settings.canDrawOverlays(permissionActivity)) {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                            case 5:
                                                                                                int i112 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                try {
                                                                                                    Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                    intent.addFlags(268435456);
                                                                                                    permissionActivity.startActivity(intent);
                                                                                                    break;
                                                                                                } catch (Exception unused) {
                                                                                                    return;
                                                                                                }
                                                                                            case 6:
                                                                                                int i122 = PermissionActivity.f4745M;
                                                                                                permissionActivity.getClass();
                                                                                                ArrayList arrayList = new ArrayList();
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                    arrayList.add("android.permission.RECORD_AUDIO");
                                                                                                }
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                                                                                                    arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                                                                                                }
                                                                                                int i132 = Build.VERSION.SDK_INT;
                                                                                                if (i132 >= 33 && i132 >= 33 && AbstractC0415l.m966h(permissionActivity, "android.permission.POST_NOTIFICATIONS") != 0) {
                                                                                                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                                                                }
                                                                                                for (String str : AbstractC0930j.m1931g0("android.permission.READ_CONTACTS", "android.permission.CALL_PHONE", "android.permission.CAMERA")) {
                                                                                                    if (AbstractC0415l.m966h(permissionActivity, str) != 0) {
                                                                                                        arrayList.add(str);
                                                                                                    }
                                                                                                }
                                                                                                if (Build.VERSION.SDK_INT >= 31 && AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                    arrayList.add("android.permission.BLUETOOTH_CONNECT");
                                                                                                }
                                                                                                if (arrayList.isEmpty()) {
                                                                                                    if (AbstractC0415l.m972k0(permissionActivity)) {
                                                                                                        if (!Settings.canDrawOverlays(permissionActivity)) {
                                                                                                            AbstractC0415l.m994z0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        } catch (Exception unused2) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.f4750F.mo3160a(arrayList.toArray(new String[0]));
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            default:
                                                                                                int i142 = PermissionActivity.f4745M;
                                                                                                AbstractC0415l.m983s0(permissionActivity);
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                C0434e c0434e9 = this.f4746B;
                                                                                if (c0434e9 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i17 = 6;
                                                                                c0434e9.f1571d.setOnClickListener(new View.OnClickListener(this) { // from class: S1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ PermissionActivity f2412c;

                                                                                    {
                                                                                        this.f2412c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        PermissionActivity permissionActivity = this.f2412c;
                                                                                        switch (i17) {
                                                                                            case 0:
                                                                                                int i62 = PermissionActivity.f4745M;
                                                                                                permissionActivity.finish();
                                                                                                break;
                                                                                            case 1:
                                                                                                int i72 = PermissionActivity.f4745M;
                                                                                                if (AbstractC0415l.m971j0(permissionActivity)) {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    permissionActivity.f4747C.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                    break;
                                                                                                }
                                                                                            case 2:
                                                                                                int i82 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    permissionActivity.f4748D.mo3160a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            case 3:
                                                                                                int i92 = PermissionActivity.f4745M;
                                                                                                if (Build.VERSION.SDK_INT >= 33) {
                                                                                                    if (AbstractC0415l.m969i0(permissionActivity)) {
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    } else {
                                                                                                        permissionActivity.f4749E.mo3160a("android.permission.POST_NOTIFICATIONS");
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.m3136A();
                                                                                                    break;
                                                                                                }
                                                                                            case 4:
                                                                                                int i102 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (Settings.canDrawOverlays(permissionActivity)) {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                            case 5:
                                                                                                int i112 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                try {
                                                                                                    Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                    intent.addFlags(268435456);
                                                                                                    permissionActivity.startActivity(intent);
                                                                                                    break;
                                                                                                } catch (Exception unused) {
                                                                                                    return;
                                                                                                }
                                                                                            case 6:
                                                                                                int i122 = PermissionActivity.f4745M;
                                                                                                permissionActivity.getClass();
                                                                                                ArrayList arrayList = new ArrayList();
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                    arrayList.add("android.permission.RECORD_AUDIO");
                                                                                                }
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                                                                                                    arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                                                                                                }
                                                                                                int i132 = Build.VERSION.SDK_INT;
                                                                                                if (i132 >= 33 && i132 >= 33 && AbstractC0415l.m966h(permissionActivity, "android.permission.POST_NOTIFICATIONS") != 0) {
                                                                                                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                                                                }
                                                                                                for (String str : AbstractC0930j.m1931g0("android.permission.READ_CONTACTS", "android.permission.CALL_PHONE", "android.permission.CAMERA")) {
                                                                                                    if (AbstractC0415l.m966h(permissionActivity, str) != 0) {
                                                                                                        arrayList.add(str);
                                                                                                    }
                                                                                                }
                                                                                                if (Build.VERSION.SDK_INT >= 31 && AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                    arrayList.add("android.permission.BLUETOOTH_CONNECT");
                                                                                                }
                                                                                                if (arrayList.isEmpty()) {
                                                                                                    if (AbstractC0415l.m972k0(permissionActivity)) {
                                                                                                        if (!Settings.canDrawOverlays(permissionActivity)) {
                                                                                                            AbstractC0415l.m994z0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        } catch (Exception unused2) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.f4750F.mo3160a(arrayList.toArray(new String[0]));
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            default:
                                                                                                int i142 = PermissionActivity.f4745M;
                                                                                                AbstractC0415l.m983s0(permissionActivity);
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                C0434e c0434e10 = this.f4746B;
                                                                                if (c0434e10 == null) {
                                                                                    AbstractC1547i.m3508h("binding");
                                                                                    throw null;
                                                                                }
                                                                                final int i18 = 7;
                                                                                c0434e10.f1576i.setOnClickListener(new View.OnClickListener(this) { // from class: S1.a

                                                                                    /* renamed from: c */
                                                                                    public final /* synthetic */ PermissionActivity f2412c;

                                                                                    {
                                                                                        this.f2412c = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        PermissionActivity permissionActivity = this.f2412c;
                                                                                        switch (i18) {
                                                                                            case 0:
                                                                                                int i62 = PermissionActivity.f4745M;
                                                                                                permissionActivity.finish();
                                                                                                break;
                                                                                            case 1:
                                                                                                int i72 = PermissionActivity.f4745M;
                                                                                                if (AbstractC0415l.m971j0(permissionActivity)) {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    permissionActivity.f4747C.mo3160a("android.permission.RECORD_AUDIO");
                                                                                                    break;
                                                                                                }
                                                                                            case 2:
                                                                                                int i82 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    permissionActivity.f4748D.mo3160a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m983s0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            case 3:
                                                                                                int i92 = PermissionActivity.f4745M;
                                                                                                if (Build.VERSION.SDK_INT >= 33) {
                                                                                                    if (AbstractC0415l.m969i0(permissionActivity)) {
                                                                                                        AbstractC0415l.m983s0(permissionActivity);
                                                                                                        break;
                                                                                                    } else {
                                                                                                        permissionActivity.f4749E.mo3160a("android.permission.POST_NOTIFICATIONS");
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.m3136A();
                                                                                                    break;
                                                                                                }
                                                                                            case 4:
                                                                                                int i102 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                if (Settings.canDrawOverlays(permissionActivity)) {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                } else {
                                                                                                    AbstractC0415l.m994z0(permissionActivity);
                                                                                                    break;
                                                                                                }
                                                                                            case 5:
                                                                                                int i112 = PermissionActivity.f4745M;
                                                                                                AbstractC1547i.m3505e("context", permissionActivity);
                                                                                                try {
                                                                                                    Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                    intent.addFlags(268435456);
                                                                                                    permissionActivity.startActivity(intent);
                                                                                                    break;
                                                                                                } catch (Exception unused) {
                                                                                                    return;
                                                                                                }
                                                                                            case 6:
                                                                                                int i122 = PermissionActivity.f4745M;
                                                                                                permissionActivity.getClass();
                                                                                                ArrayList arrayList = new ArrayList();
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.RECORD_AUDIO") != 0) {
                                                                                                    arrayList.add("android.permission.RECORD_AUDIO");
                                                                                                }
                                                                                                if (AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(permissionActivity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                                                                                    arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                                                                                                    arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                                                                                                }
                                                                                                int i132 = Build.VERSION.SDK_INT;
                                                                                                if (i132 >= 33 && i132 >= 33 && AbstractC0415l.m966h(permissionActivity, "android.permission.POST_NOTIFICATIONS") != 0) {
                                                                                                    arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                                                                }
                                                                                                for (String str : AbstractC0930j.m1931g0("android.permission.READ_CONTACTS", "android.permission.CALL_PHONE", "android.permission.CAMERA")) {
                                                                                                    if (AbstractC0415l.m966h(permissionActivity, str) != 0) {
                                                                                                        arrayList.add(str);
                                                                                                    }
                                                                                                }
                                                                                                if (Build.VERSION.SDK_INT >= 31 && AbstractC0415l.m966h(permissionActivity, "android.permission.BLUETOOTH_CONNECT") != 0) {
                                                                                                    arrayList.add("android.permission.BLUETOOTH_CONNECT");
                                                                                                }
                                                                                                if (arrayList.isEmpty()) {
                                                                                                    if (AbstractC0415l.m972k0(permissionActivity)) {
                                                                                                        if (!Settings.canDrawOverlays(permissionActivity)) {
                                                                                                            AbstractC0415l.m994z0(permissionActivity);
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            Intent intent2 = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                                                                                                            intent2.addFlags(268435456);
                                                                                                            permissionActivity.startActivity(intent2);
                                                                                                            break;
                                                                                                        } catch (Exception unused2) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    permissionActivity.f4750F.mo3160a(arrayList.toArray(new String[0]));
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            default:
                                                                                                int i142 = PermissionActivity.f4745M;
                                                                                                AbstractC0415l.m983s0(permissionActivity);
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i3 = i4;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i3)));
    }

    @Override // p120h.AbstractActivityC1430i, android.app.Activity
    public final void onResume() {
        super.onResume();
        m3136A();
    }

    /* renamed from: w */
    public final int m3137w(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    /* renamed from: x */
    public final int m3138x(int i) {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }

    /* renamed from: z */
    public final void m3139z(String str, boolean z2) {
        TextView textView = (TextView) this.f4755K.get(str);
        if (textView == null) {
            return;
        }
        textView.setText(z2 ? "Granted ✓" : "Not granted");
        textView.setTextColor(Color.parseColor(z2 ? "#10B981" : "#F59E0B"));
        Button button = (Button) this.f4756L.get(str);
        if (button != null) {
            button.setText(z2 ? "Manage" : "Grant");
        }
    }
}
