package p061Q1;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import com.jarvis.assistant.R;
import kotlin.jvm.internal.AbstractC1547i;
import p006B1.C0058o;
import p016E.AbstractC0172b;
import p030H1.C0293O;
import p043L1.C0438i;
import p085X1.C0906b;
import p085X1.C0908d;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p120h.AbstractActivityC1430i;
import p163s2.AbstractC2057r;
import p178w2.InterfaceC2252e;
import p189z1.C2398a;

/* renamed from: Q1.h */
/* loaded from: classes.dex */
public final class C0660h implements InterfaceC2252e {

    /* renamed from: b */
    public final /* synthetic */ int f2239b;

    /* renamed from: c */
    public final /* synthetic */ C0674v f2240c;

    public /* synthetic */ C0660h(C0674v c0674v, int i) {
        this.f2239b = i;
        this.f2240c = c0674v;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cc, code lost:
    
        if (r8.equals("API_KEY_INVALID") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x011f, code lost:
    
        r8 = r9.f2263V;
        kotlin.jvm.internal.AbstractC1547i.m3502b(r8);
        r8.f1640l.setImageResource(com.jarvis.assistant.R.drawable.ic_warning);
        r8 = r9.f2263V;
        kotlin.jvm.internal.AbstractC1547i.m3502b(r8);
        r8.f1640l.setImageTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#EF4444")));
        r8 = r9.f2263V;
        kotlin.jvm.internal.AbstractC1547i.m3502b(r8);
        r8.f1647s.setTextColor(android.graphics.Color.parseColor("#EF4444"));
        r8 = r9.f2263V;
        kotlin.jvm.internal.AbstractC1547i.m3502b(r8);
        r8.f1632d.setOnClickListener(new p061Q1.ViewOnClickListenerC0658f(r9, 8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x011d, code lost:
    
        if (r8.equals("API_KEY_MISSING") != false) goto L33;
     */
    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        switch (this.f2239b) {
            case 0:
                this.f2240c.m1443V((C0058o) obj);
                return C0914j.f3069a;
            case 1:
                C0908d c0908d = (C0908d) obj;
                boolean booleanValue = ((Boolean) c0908d.f3059b).booleanValue();
                boolean booleanValue2 = ((Boolean) c0908d.f3060c).booleanValue();
                C0674v c0674v = this.f2240c;
                C0438i c0438i = c0674v.f2263V;
                AbstractC1547i.m3502b(c0438i);
                c0438i.f1649u.setText(!booleanValue ? "Share screen" : !booleanValue2 ? "Starting…" : "Stop sharing");
                C0438i c0438i2 = c0674v.f2263V;
                AbstractC1547i.m3502b(c0438i2);
                c0438i2.f1649u.setTextColor((booleanValue && booleanValue2) ? Color.parseColor("#10B981") : AbstractC0172b.m393a(c0674v.m3275K(), R.color.text_subtle));
                return C0914j.f3069a;
            case 2:
                C0675w c0675w = (C0675w) obj;
                boolean z2 = c0675w.f2273a;
                C0674v c0674v2 = this.f2240c;
                if (!z2) {
                    c0674v2.m1444W("idle");
                    C0438i c0438i3 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i3);
                    c0438i3.f1645q.setText("JARVIS OFF • TAP TO START");
                    C0438i c0438i4 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i4);
                    c0438i4.f1645q.setTextColor(AbstractC0172b.m393a(c0674v2.m3275K(), R.color.text_subtle));
                    C0438i c0438i5 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i5);
                    c0438i5.f1644p.setText("Tap mic or orb to power on");
                    C0438i c0438i6 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i6);
                    c0438i6.f1644p.setVisibility(0);
                    C0438i c0438i7 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i7);
                    c0438i7.f1639k.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#64748B")));
                } else if (c0675w.f2274b) {
                    c0674v2.m1444W("idle");
                    C0438i c0438i8 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i8);
                    c0438i8.f1645q.setText("MIC MUTED (OFF) • TAP TO TALK");
                    C0438i c0438i9 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i9);
                    c0438i9.f1645q.setTextColor(Color.parseColor("#EF4444"));
                    C0438i c0438i10 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i10);
                    c0438i10.f1644p.setText("Microphone is muted • Tap mic to unmute");
                    C0438i c0438i11 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i11);
                    c0438i11.f1644p.setVisibility(0);
                    C0438i c0438i12 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i12);
                    c0438i12.f1639k.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#EF4444")));
                } else if (c0675w.f2276d) {
                    c0674v2.m1444W("idle");
                    C0438i c0438i13 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i13);
                    c0438i13.f1645q.setText("STANDBY • SAY 'HEY JARVIS'");
                    C0438i c0438i14 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i14);
                    c0438i14.f1645q.setTextColor(Color.parseColor("#3B82F6"));
                    C0438i c0438i15 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i15);
                    c0438i15.f1644p.setText("Listening for wake word • Hold mic to power off");
                    C0438i c0438i16 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i16);
                    c0438i16.f1644p.setVisibility(0);
                    C0438i c0438i17 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i17);
                    c0438i17.f1639k.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#3B82F6")));
                } else {
                    C0438i c0438i18 = c0674v2.f2263V;
                    AbstractC1547i.m3502b(c0438i18);
                    c0438i18.f1644p.setVisibility(0);
                    int i = AbstractC0664l.f2247a[c0675w.f2275c.ordinal()];
                    if (i == 1) {
                        c0674v2.m1444W("listening");
                        C0438i c0438i19 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i19);
                        c0438i19.f1645q.setText("MIC ON • LISTENING...");
                        C0438i c0438i20 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i20);
                        c0438i20.f1645q.setTextColor(Color.parseColor("#10B981"));
                        C0438i c0438i21 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i21);
                        c0438i21.f1644p.setText("Speak now • Tap to mute • Hold to power off");
                        C0438i c0438i22 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i22);
                        c0438i22.f1639k.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#10B981")));
                    } else if (i == 2) {
                        c0674v2.m1444W("speaking");
                        C0438i c0438i23 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i23);
                        c0438i23.f1645q.setText("JARVIS SPEAKING...");
                        C0438i c0438i24 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i24);
                        c0438i24.f1645q.setTextColor(Color.parseColor("#06B6D4"));
                        C0438i c0438i25 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i25);
                        c0438i25.f1644p.setText("Tap mic to interrupt");
                        C0438i c0438i26 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i26);
                        c0438i26.f1639k.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#06B6D4")));
                    } else if (i == 3) {
                        c0674v2.m1444W("thinking");
                        C0438i c0438i27 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i27);
                        c0438i27.f1645q.setText("THINKING...");
                        C0438i c0438i28 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i28);
                        c0438i28.f1645q.setTextColor(Color.parseColor("#F59E0B"));
                        C0438i c0438i29 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i29);
                        c0438i29.f1644p.setText("Processing request...");
                        C0438i c0438i30 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i30);
                        c0438i30.f1639k.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#F59E0B")));
                    } else {
                        if (i != 4) {
                            throw new C0906b();
                        }
                        c0674v2.m1444W("idle");
                        C0438i c0438i31 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i31);
                        c0438i31.f1645q.setText("MIC ON • READY");
                        C0438i c0438i32 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i32);
                        c0438i32.f1645q.setTextColor(Color.parseColor("#10B981"));
                        C0438i c0438i33 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i33);
                        c0438i33.f1644p.setText("Tap to mute • Hold to power off");
                        C0438i c0438i34 = c0674v2.f2263V;
                        AbstractC1547i.m3502b(c0438i34);
                        c0438i34.f1639k.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#10B981")));
                    }
                }
                return C0914j.f3069a;
            case 3:
                C2398a c2398a = (C2398a) obj;
                final float f3 = c2398a.f8096a;
                final C0674v c0674v3 = this.f2240c;
                if (c0674v3.f2265X) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - c0674v3.f2269b0 >= 33) {
                        c0674v3.f2269b0 = currentTimeMillis;
                        AbstractActivityC1430i m3282g = c0674v3.m3282g();
                        if (m3282g != null) {
                            final float f4 = c2398a.f8098c;
                            final float f5 = c2398a.f8100e;
                            m3282g.runOnUiThread(new Runnable() { // from class: Q1.d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C0438i c0438i35 = C0674v.this.f2263V;
                                    AbstractC1547i.m3502b(c0438i35);
                                    c0438i35.f1642n.evaluateJavascript("window.JarvisOrb && window.JarvisOrb.setExternalAudio(" + f3 + ", " + f4 + ", " + f5 + ");", null);
                                }
                            });
                        }
                    }
                }
                return C0914j.f3069a;
            case 4:
                C0293O c0293o = (C0293O) obj;
                C0674v c0674v4 = this.f2240c;
                if (c0293o != null) {
                    C0438i c0438i35 = c0674v4.f2263V;
                    if (c0438i35 != null) {
                        LinearLayout linearLayout = c0438i35.f1637i;
                        if (linearLayout.getVisibility() != 0 || linearLayout.getAlpha() != 1.0f) {
                            linearLayout.setAlpha(0.0f);
                            linearLayout.setScaleX(0.85f);
                            linearLayout.setScaleY(0.85f);
                            linearLayout.setVisibility(0);
                            linearLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(new OvershootInterpolator(1.15f)).start();
                        }
                    }
                    C0438i c0438i36 = c0674v4.f2263V;
                    AbstractC1547i.m3502b(c0438i36);
                    c0438i36.f1647s.setText(c0293o.f1045a);
                    C0438i c0438i37 = c0674v4.f2263V;
                    AbstractC1547i.m3502b(c0438i37);
                    c0438i37.f1646r.setText(c0293o.f1046b);
                    C0438i c0438i38 = c0674v4.f2263V;
                    AbstractC1547i.m3502b(c0438i38);
                    c0438i38.f1632d.setText(c0293o.f1048d);
                    String str = c0293o.f1047c;
                    switch (str.hashCode()) {
                        case -1162635157:
                            if (str.equals("PERMISSIONS_MISSING")) {
                                C0438i c0438i39 = c0674v4.f2263V;
                                AbstractC1547i.m3502b(c0438i39);
                                c0438i39.f1640l.setImageResource(R.drawable.ic_settings_shield);
                                C0438i c0438i40 = c0674v4.f2263V;
                                AbstractC1547i.m3502b(c0438i40);
                                c0438i40.f1640l.setImageTintList(ColorStateList.valueOf(Color.parseColor("#F59E0B")));
                                C0438i c0438i41 = c0674v4.f2263V;
                                AbstractC1547i.m3502b(c0438i41);
                                c0438i41.f1647s.setTextColor(Color.parseColor("#F59E0B"));
                                C0438i c0438i42 = c0674v4.f2263V;
                                AbstractC1547i.m3502b(c0438i42);
                                c0438i42.f1632d.setOnClickListener(new ViewOnClickListenerC0658f(c0674v4, 10));
                                break;
                            }
                            C0438i c0438i43 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i43);
                            c0438i43.f1640l.setImageResource(R.drawable.ic_warning);
                            C0438i c0438i44 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i44);
                            c0438i44.f1640l.setImageTintList(ColorStateList.valueOf(Color.parseColor("#EF4444")));
                            C0438i c0438i45 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i45);
                            c0438i45.f1647s.setTextColor(Color.parseColor("#EF4444"));
                            C0438i c0438i46 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i46);
                            c0438i46.f1632d.setOnClickListener(new ViewOnClickListenerC0658f(c0674v4, 11));
                            break;
                        case 1040080001:
                            break;
                        case 1465775725:
                            if (str.equals("ACCESSIBILITY_DISABLED")) {
                                C0438i c0438i47 = c0674v4.f2263V;
                                AbstractC1547i.m3502b(c0438i47);
                                c0438i47.f1640l.setImageResource(R.drawable.ic_settings_shield);
                                C0438i c0438i48 = c0674v4.f2263V;
                                AbstractC1547i.m3502b(c0438i48);
                                c0438i48.f1640l.setImageTintList(ColorStateList.valueOf(Color.parseColor("#F59E0B")));
                                C0438i c0438i49 = c0674v4.f2263V;
                                AbstractC1547i.m3502b(c0438i49);
                                c0438i49.f1647s.setTextColor(Color.parseColor("#F59E0B"));
                                C0438i c0438i50 = c0674v4.f2263V;
                                AbstractC1547i.m3502b(c0438i50);
                                c0438i50.f1632d.setOnClickListener(new ViewOnClickListenerC0658f(c0674v4, 9));
                                break;
                            }
                            C0438i c0438i432 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i432);
                            c0438i432.f1640l.setImageResource(R.drawable.ic_warning);
                            C0438i c0438i442 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i442);
                            c0438i442.f1640l.setImageTintList(ColorStateList.valueOf(Color.parseColor("#EF4444")));
                            C0438i c0438i452 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i452);
                            c0438i452.f1647s.setTextColor(Color.parseColor("#EF4444"));
                            C0438i c0438i462 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i462);
                            c0438i462.f1632d.setOnClickListener(new ViewOnClickListenerC0658f(c0674v4, 11));
                            break;
                        case 1930415378:
                            break;
                        default:
                            C0438i c0438i4322 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i4322);
                            c0438i4322.f1640l.setImageResource(R.drawable.ic_warning);
                            C0438i c0438i4422 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i4422);
                            c0438i4422.f1640l.setImageTintList(ColorStateList.valueOf(Color.parseColor("#EF4444")));
                            C0438i c0438i4522 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i4522);
                            c0438i4522.f1647s.setTextColor(Color.parseColor("#EF4444"));
                            C0438i c0438i4622 = c0674v4.f2263V;
                            AbstractC1547i.m3502b(c0438i4622);
                            c0438i4622.f1632d.setOnClickListener(new ViewOnClickListenerC0658f(c0674v4, 11));
                            break;
                    }
                } else {
                    c0674v4.m1442U(null);
                }
                return C0914j.f3069a;
            default:
                String str2 = (String) obj;
                if (AbstractC2057r.m4312D0(str2, "ERROR", false)) {
                    C0674v c0674v5 = this.f2240c;
                    C0438i c0438i51 = c0674v5.f2263V;
                    AbstractC1547i.m3502b(c0438i51);
                    c0438i51.f1645q.setText(str2);
                    C0438i c0438i52 = c0674v5.f2263V;
                    AbstractC1547i.m3502b(c0438i52);
                    c0438i52.f1639k.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#EF4444")));
                }
                return C0914j.f3069a;
        }
    }
}
