package com.jarvis.assistant.p104ui.home;

import android.app.Application;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AbstractC1023Y;
import com.demo.Timer;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.R;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.ConversationState;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.jarvis.assistant.p104ui.home.MainActivity;
import com.jarvis.assistant.p104ui.settings.SettingsFragment;
import com.jarvis.assistant.p104ui.widget.CurvedDockLineView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1559u;
import p016E.AbstractC0172b;
import p016E.AbstractC0173c;
import p026G1.C0241b;
import p030H1.C0297d;
import p034I1.C0338g;
import p038J1.C0373b;
import p040K2.AbstractC0415l;
import p043L1.C0432c;
import p043L1.C0437h;
import p057P1.C0596e;
import p061Q1.C0636G;
import p061Q1.C0637H;
import p061Q1.C0639J;
import p061Q1.C0646Q;
import p061Q1.C0647S;
import p061Q1.C0648T;
import p061Q1.C0649U;
import p061Q1.C0650V;
import p061Q1.C0652X;
import p061Q1.C0674v;
import p070S2.AbstractC0730a;
import p081W0.C0845j;
import p085X1.C0908d;
import p085X1.C0911g;
import p085X1.C0912h;
import p088Y1.AbstractC0930j;
import p105d.C1320a;
import p105d.C1327h;
import p105d.InterfaceC1321b;
import p106d0.AbstractComponentCallbacksC1369t;
import p106d0.C1333E;
import p106d0.C1337I;
import p106d0.C1350a;
import p120h.AbstractActivityC1430i;
import p163s2.AbstractC2049j;
import p164t.AbstractC2059a;
import p165t0.AbstractC2097x;
import p167t2.AbstractC2168v;
import p170u1.AbstractC2197a;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;
import p189z1.C2400c;

/* loaded from: classes.dex */
public final class MainActivity extends AbstractActivityC1430i {

    /* renamed from: P */
    public static final /* synthetic */ int f4723P = 0;

    /* renamed from: B */
    public C0432c f4724B;

    /* renamed from: D */
    public C0845j f4726D;

    /* renamed from: E */
    public int f4727E;

    /* renamed from: J */
    public final C1327h f4732J;

    /* renamed from: K */
    public final C1327h f4733K;

    /* renamed from: M */
    public final C1327h f4735M;

    /* renamed from: C */
    public final C0338g f4725C = new C0338g(AbstractC1559u.m3511a(C0650V.class), new C0639J(this, 1), new C0639J(this, 0), new C0639J(this, 2));

    /* renamed from: F */
    public final C0911g f4728F = new C0911g(new C0241b(3));

    /* renamed from: G */
    public final C0911g f4729G = new C0911g(new C0241b(4));

    /* renamed from: H */
    public final C0911g f4730H = new C0911g(new C0241b(5));

    /* renamed from: I */
    public final C0911g f4731I = new C0911g(new C0241b(6));

    /* renamed from: L */
    public final C0911g f4734L = new C0911g(new C0297d(this, 2));

    /* renamed from: N */
    public String f4736N = GeminiConstants.RELEASE_API_KEY;

    /* renamed from: O */
    public String f4737O = GeminiConstants.RELEASE_API_KEY;

    public MainActivity() {
        final int i = 0;
        this.f4732J = m2475l(new C1333E(2), new InterfaceC1321b(this) { // from class: Q1.A

            /* renamed from: b */
            public final /* synthetic */ MainActivity f2154b;

            {
                this.f2154b = this;
            }

            @Override // p105d.InterfaceC1321b
            /* renamed from: a */
            public final void mo1433a(Object obj) {
                switch (i) {
                    case 0:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        int i3 = MainActivity.f4723P;
                        MainActivity mainActivity = this.f2154b;
                        if (!booleanValue) {
                            Toast.makeText(mainActivity, "Microphone permission is required for voice conversation.", 1).show();
                            break;
                        } else {
                            mainActivity.m3128v();
                            break;
                        }
                    case 1:
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        int i4 = MainActivity.f4723P;
                        MainActivity mainActivity2 = this.f2154b;
                        if (!booleanValue2) {
                            Toast.makeText(mainActivity2, "Notification permission is required to run in the background.", 1).show();
                            break;
                        } else {
                            mainActivity2.m3128v();
                            break;
                        }
                    default:
                        MainActivity mainActivity3 = this.f2154b;
                        C1320a c1320a = (C1320a) obj;
                        int i5 = MainActivity.f4723P;
                        AbstractC1547i.m3505e("result", c1320a);
                        if (c1320a.f4792b != -1 || c1320a.f4793c == null) {
                            Toast.makeText(mainActivity3, "Screen capture permission denied.", 0).show();
                            break;
                        } else {
                            try {
                                if (((Boolean) ((C2269v) ((InterfaceC2261n) JarvisConversationService.f4622E0.f5726c)).m4750f()).booleanValue() && AbstractC1547i.m3501a(((C2269v) ((InterfaceC2261n) JarvisConversationService.f4630M0.f5726c)).m4750f(), "LIVE")) {
                                    JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                                    if (jarvisConversationService != null) {
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            try {
                                                jarvisConversationService.startForeground(41, jarvisConversationService.m3105O(), 162);
                                                Log.i("JarvisService", "Foreground service elevated to include MEDIA_PROJECTION");
                                            } catch (Exception e) {
                                                Log.w("JarvisService", "Failed to elevate to MEDIA_PROJECTION: " + e.getMessage());
                                            }
                                        }
                                        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) mainActivity3.f4734L.getValue();
                                        int i6 = c1320a.f4792b;
                                        Intent intent = c1320a.f4793c;
                                        AbstractC1547i.m3502b(intent);
                                        MediaProjection mediaProjection = mediaProjectionManager.getMediaProjection(i6, intent);
                                        DisplayMetrics displayMetrics = new DisplayMetrics();
                                        mainActivity3.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                                        AbstractC1547i.m3502b(mediaProjection);
                                        if (!AbstractC0415l.m939H0(mediaProjection, displayMetrics)) {
                                            JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                                            if (jarvisConversationService2 != null) {
                                                jarvisConversationService2.m3107R();
                                            }
                                            Toast.makeText(mainActivity3, "Android did not start screen capture. Please try again.", 1).show();
                                            break;
                                        } else {
                                            Toast.makeText(mainActivity3, "Checking screen capture…", 0).show();
                                            AbstractC2168v.m4514q(AbstractC1023Y.m2215e(mainActivity3), null, null, new C0638I(mainActivity3, null), 3);
                                            break;
                                        }
                                    }
                                    Toast.makeText(mainActivity3, "Could not start Android's screen-capture service.", 1).show();
                                    break;
                                }
                                Toast.makeText(mainActivity3, "Start Jarvis and wait for LIVE before sharing your screen.", 1).show();
                            } catch (Exception e3) {
                                AbstractC2059a.m4320d("Error starting MediaProjection: ", e3.getMessage(), "MainActivity", e3);
                                JarvisConversationService jarvisConversationService3 = JarvisConversationService.f4620C0;
                                JarvisConversationService jarvisConversationService4 = JarvisConversationService.f4620C0;
                                if (jarvisConversationService4 != null) {
                                    jarvisConversationService4.m3107R();
                                }
                                Toast.makeText(mainActivity3, "Screen capture failed: " + e3.getMessage(), 1).show();
                                return;
                            }
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        this.f4733K = m2475l(new C1333E(2), new InterfaceC1321b(this) { // from class: Q1.A

            /* renamed from: b */
            public final /* synthetic */ MainActivity f2154b;

            {
                this.f2154b = this;
            }

            @Override // p105d.InterfaceC1321b
            /* renamed from: a */
            public final void mo1433a(Object obj) {
                switch (i3) {
                    case 0:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        int i32 = MainActivity.f4723P;
                        MainActivity mainActivity = this.f2154b;
                        if (!booleanValue) {
                            Toast.makeText(mainActivity, "Microphone permission is required for voice conversation.", 1).show();
                            break;
                        } else {
                            mainActivity.m3128v();
                            break;
                        }
                    case 1:
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        int i4 = MainActivity.f4723P;
                        MainActivity mainActivity2 = this.f2154b;
                        if (!booleanValue2) {
                            Toast.makeText(mainActivity2, "Notification permission is required to run in the background.", 1).show();
                            break;
                        } else {
                            mainActivity2.m3128v();
                            break;
                        }
                    default:
                        MainActivity mainActivity3 = this.f2154b;
                        C1320a c1320a = (C1320a) obj;
                        int i5 = MainActivity.f4723P;
                        AbstractC1547i.m3505e("result", c1320a);
                        if (c1320a.f4792b != -1 || c1320a.f4793c == null) {
                            Toast.makeText(mainActivity3, "Screen capture permission denied.", 0).show();
                            break;
                        } else {
                            try {
                                if (((Boolean) ((C2269v) ((InterfaceC2261n) JarvisConversationService.f4622E0.f5726c)).m4750f()).booleanValue() && AbstractC1547i.m3501a(((C2269v) ((InterfaceC2261n) JarvisConversationService.f4630M0.f5726c)).m4750f(), "LIVE")) {
                                    JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                                    if (jarvisConversationService != null) {
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            try {
                                                jarvisConversationService.startForeground(41, jarvisConversationService.m3105O(), 162);
                                                Log.i("JarvisService", "Foreground service elevated to include MEDIA_PROJECTION");
                                            } catch (Exception e) {
                                                Log.w("JarvisService", "Failed to elevate to MEDIA_PROJECTION: " + e.getMessage());
                                            }
                                        }
                                        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) mainActivity3.f4734L.getValue();
                                        int i6 = c1320a.f4792b;
                                        Intent intent = c1320a.f4793c;
                                        AbstractC1547i.m3502b(intent);
                                        MediaProjection mediaProjection = mediaProjectionManager.getMediaProjection(i6, intent);
                                        DisplayMetrics displayMetrics = new DisplayMetrics();
                                        mainActivity3.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                                        AbstractC1547i.m3502b(mediaProjection);
                                        if (!AbstractC0415l.m939H0(mediaProjection, displayMetrics)) {
                                            JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                                            if (jarvisConversationService2 != null) {
                                                jarvisConversationService2.m3107R();
                                            }
                                            Toast.makeText(mainActivity3, "Android did not start screen capture. Please try again.", 1).show();
                                            break;
                                        } else {
                                            Toast.makeText(mainActivity3, "Checking screen capture…", 0).show();
                                            AbstractC2168v.m4514q(AbstractC1023Y.m2215e(mainActivity3), null, null, new C0638I(mainActivity3, null), 3);
                                            break;
                                        }
                                    }
                                    Toast.makeText(mainActivity3, "Could not start Android's screen-capture service.", 1).show();
                                    break;
                                }
                                Toast.makeText(mainActivity3, "Start Jarvis and wait for LIVE before sharing your screen.", 1).show();
                            } catch (Exception e3) {
                                AbstractC2059a.m4320d("Error starting MediaProjection: ", e3.getMessage(), "MainActivity", e3);
                                JarvisConversationService jarvisConversationService3 = JarvisConversationService.f4620C0;
                                JarvisConversationService jarvisConversationService4 = JarvisConversationService.f4620C0;
                                if (jarvisConversationService4 != null) {
                                    jarvisConversationService4.m3107R();
                                }
                                Toast.makeText(mainActivity3, "Screen capture failed: " + e3.getMessage(), 1).show();
                                return;
                            }
                        }
                        break;
                }
            }
        });
        final int i4 = 2;
        this.f4735M = m2475l(new C1333E(3), new InterfaceC1321b(this) { // from class: Q1.A

            /* renamed from: b */
            public final /* synthetic */ MainActivity f2154b;

            {
                this.f2154b = this;
            }

            @Override // p105d.InterfaceC1321b
            /* renamed from: a */
            public final void mo1433a(Object obj) {
                switch (i4) {
                    case 0:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        int i32 = MainActivity.f4723P;
                        MainActivity mainActivity = this.f2154b;
                        if (!booleanValue) {
                            Toast.makeText(mainActivity, "Microphone permission is required for voice conversation.", 1).show();
                            break;
                        } else {
                            mainActivity.m3128v();
                            break;
                        }
                    case 1:
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        int i42 = MainActivity.f4723P;
                        MainActivity mainActivity2 = this.f2154b;
                        if (!booleanValue2) {
                            Toast.makeText(mainActivity2, "Notification permission is required to run in the background.", 1).show();
                            break;
                        } else {
                            mainActivity2.m3128v();
                            break;
                        }
                    default:
                        MainActivity mainActivity3 = this.f2154b;
                        C1320a c1320a = (C1320a) obj;
                        int i5 = MainActivity.f4723P;
                        AbstractC1547i.m3505e("result", c1320a);
                        if (c1320a.f4792b != -1 || c1320a.f4793c == null) {
                            Toast.makeText(mainActivity3, "Screen capture permission denied.", 0).show();
                            break;
                        } else {
                            try {
                                if (((Boolean) ((C2269v) ((InterfaceC2261n) JarvisConversationService.f4622E0.f5726c)).m4750f()).booleanValue() && AbstractC1547i.m3501a(((C2269v) ((InterfaceC2261n) JarvisConversationService.f4630M0.f5726c)).m4750f(), "LIVE")) {
                                    JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                                    if (jarvisConversationService != null) {
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            try {
                                                jarvisConversationService.startForeground(41, jarvisConversationService.m3105O(), 162);
                                                Log.i("JarvisService", "Foreground service elevated to include MEDIA_PROJECTION");
                                            } catch (Exception e) {
                                                Log.w("JarvisService", "Failed to elevate to MEDIA_PROJECTION: " + e.getMessage());
                                            }
                                        }
                                        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) mainActivity3.f4734L.getValue();
                                        int i6 = c1320a.f4792b;
                                        Intent intent = c1320a.f4793c;
                                        AbstractC1547i.m3502b(intent);
                                        MediaProjection mediaProjection = mediaProjectionManager.getMediaProjection(i6, intent);
                                        DisplayMetrics displayMetrics = new DisplayMetrics();
                                        mainActivity3.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                                        AbstractC1547i.m3502b(mediaProjection);
                                        if (!AbstractC0415l.m939H0(mediaProjection, displayMetrics)) {
                                            JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                                            if (jarvisConversationService2 != null) {
                                                jarvisConversationService2.m3107R();
                                            }
                                            Toast.makeText(mainActivity3, "Android did not start screen capture. Please try again.", 1).show();
                                            break;
                                        } else {
                                            Toast.makeText(mainActivity3, "Checking screen capture…", 0).show();
                                            AbstractC2168v.m4514q(AbstractC1023Y.m2215e(mainActivity3), null, null, new C0638I(mainActivity3, null), 3);
                                            break;
                                        }
                                    }
                                    Toast.makeText(mainActivity3, "Could not start Android's screen-capture service.", 1).show();
                                    break;
                                }
                                Toast.makeText(mainActivity3, "Start Jarvis and wait for LIVE before sharing your screen.", 1).show();
                            } catch (Exception e3) {
                                AbstractC2059a.m4320d("Error starting MediaProjection: ", e3.getMessage(), "MainActivity", e3);
                                JarvisConversationService jarvisConversationService3 = JarvisConversationService.f4620C0;
                                JarvisConversationService jarvisConversationService4 = JarvisConversationService.f4620C0;
                                if (jarvisConversationService4 != null) {
                                    jarvisConversationService4.m3107R();
                                }
                                Toast.makeText(mainActivity3, "Screen capture failed: " + e3.getMessage(), 1).show();
                                return;
                            }
                        }
                        break;
                }
            }
        });
    }

    @Override // p120h.AbstractActivityC1430i, p096b.AbstractActivityC1120o, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final int i = 3;
        final int i3 = 2;
        final int i4 = 0;
        final int i5 = 1;
        AbstractC0730a.m1577d(this);
        C2269v c2269v = JarvisApp.f4580n;
        C0373b m3010d = AbstractC2097x.m4394a().m3010d();
        this.f4736N = m3010d.m780c();
        this.f4737O = m3010d.m781d();
        super.onCreate(bundle);
        Timer.check(this);
        View inflate = getLayoutInflater().inflate(R.layout.activity_main, (ViewGroup) null, false);
        int i6 = R.id.badgeUpdates;
        if (AbstractC2197a.m4578c(inflate, R.id.badgeUpdates) != null) {
            i6 = R.id.bottomDock;
            LinearLayout linearLayout = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.bottomDock);
            if (linearLayout != null) {
                i6 = R.id.dockCurvedLine;
                if (((CurvedDockLineView) AbstractC2197a.m4578c(inflate, R.id.dockCurvedLine)) != null) {
                    i6 = R.id.fragmentContainer;
                    if (((FrameLayout) AbstractC2197a.m4578c(inflate, R.id.fragmentContainer)) != null) {
                        int i7 = R.id.ivTabChat;
                        ImageView imageView = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivTabChat);
                        if (imageView != null) {
                            i7 = R.id.ivTabHome;
                            ImageView imageView2 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivTabHome);
                            if (imageView2 != null) {
                                i7 = R.id.ivTabMic;
                                ImageView imageView3 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivTabMic);
                                if (imageView3 != null) {
                                    i7 = R.id.ivTabSettings;
                                    ImageView imageView4 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivTabSettings);
                                    if (imageView4 != null) {
                                        i7 = R.id.ivTabUpdates;
                                        ImageView imageView5 = (ImageView) AbstractC2197a.m4578c(inflate, R.id.ivTabUpdates);
                                        if (imageView5 != null) {
                                            i7 = R.id.pillTabChat;
                                            LinearLayout linearLayout2 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.pillTabChat);
                                            if (linearLayout2 != null) {
                                                i7 = R.id.pillTabHome;
                                                LinearLayout linearLayout3 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.pillTabHome);
                                                if (linearLayout3 != null) {
                                                    i7 = R.id.pillTabMic;
                                                    LinearLayout linearLayout4 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.pillTabMic);
                                                    if (linearLayout4 != null) {
                                                        i7 = R.id.pillTabSettings;
                                                        LinearLayout linearLayout5 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.pillTabSettings);
                                                        if (linearLayout5 != null) {
                                                            i7 = R.id.pillTabUpdates;
                                                            LinearLayout linearLayout6 = (LinearLayout) AbstractC2197a.m4578c(inflate, R.id.pillTabUpdates);
                                                            if (linearLayout6 != null) {
                                                                ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                                int i8 = R.id.tabChat;
                                                                FrameLayout frameLayout = (FrameLayout) AbstractC2197a.m4578c(inflate, R.id.tabChat);
                                                                if (frameLayout != null) {
                                                                    i8 = R.id.tabHome;
                                                                    FrameLayout frameLayout2 = (FrameLayout) AbstractC2197a.m4578c(inflate, R.id.tabHome);
                                                                    if (frameLayout2 != null) {
                                                                        i8 = R.id.tabMic;
                                                                        FrameLayout frameLayout3 = (FrameLayout) AbstractC2197a.m4578c(inflate, R.id.tabMic);
                                                                        if (frameLayout3 != null) {
                                                                            i8 = R.id.tabSettings;
                                                                            FrameLayout frameLayout4 = (FrameLayout) AbstractC2197a.m4578c(inflate, R.id.tabSettings);
                                                                            if (frameLayout4 != null) {
                                                                                i8 = R.id.tabUpdates;
                                                                                FrameLayout frameLayout5 = (FrameLayout) AbstractC2197a.m4578c(inflate, R.id.tabUpdates);
                                                                                if (frameLayout5 != null) {
                                                                                    i8 = R.id.tvTabChat;
                                                                                    TextView textView = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvTabChat);
                                                                                    if (textView != null) {
                                                                                        i8 = R.id.tvTabHome;
                                                                                        TextView textView2 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvTabHome);
                                                                                        if (textView2 != null) {
                                                                                            i8 = R.id.tvTabMic;
                                                                                            TextView textView3 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvTabMic);
                                                                                            if (textView3 != null) {
                                                                                                i8 = R.id.tvTabSettings;
                                                                                                TextView textView4 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvTabSettings);
                                                                                                if (textView4 != null) {
                                                                                                    i8 = R.id.tvTabUpdates;
                                                                                                    TextView textView5 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvTabUpdates);
                                                                                                    if (textView5 != null) {
                                                                                                        this.f4724B = new C0432c(constraintLayout, linearLayout, imageView, imageView2, imageView3, imageView4, imageView5, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, constraintLayout, frameLayout, frameLayout2, frameLayout3, frameLayout4, frameLayout5, textView, textView2, textView3, textView4, textView5);
                                                                                                        setContentView(constraintLayout);
                                                                                                        C0432c c0432c = this.f4724B;
                                                                                                        if (c0432c == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) c0432c.f1549q;
                                                                                                        AbstractC1547i.m3504d("rootMainLayout", constraintLayout2);
                                                                                                        AbstractC0730a.m1576c(constraintLayout2);
                                                                                                        this.f4727E = bundle != null ? bundle.getInt("CURRENT_TAB", 0) : 0;
                                                                                                        List m152q = m3383n().f4837c.m152q();
                                                                                                        AbstractC1547i.m3504d("getFragments(...)", m152q);
                                                                                                        if (!m152q.isEmpty()) {
                                                                                                            C1337I m3383n = m3383n();
                                                                                                            m3383n.getClass();
                                                                                                            C1350a c1350a = new C1350a(m3383n);
                                                                                                            Iterator it = m152q.iterator();
                                                                                                            while (it.hasNext()) {
                                                                                                                c1350a.m3254h((AbstractComponentCallbacksC1369t) it.next());
                                                                                                            }
                                                                                                            if (c1350a.f4927g) {
                                                                                                                throw new IllegalStateException("This transaction is already being added to the back stack");
                                                                                                            }
                                                                                                            c1350a.f4936p.m3220z(c1350a, true);
                                                                                                        }
                                                                                                        C1337I m3383n2 = m3383n();
                                                                                                        m3383n2.getClass();
                                                                                                        C1350a c1350a2 = new C1350a(m3383n2);
                                                                                                        C0911g c0911g = this.f4728F;
                                                                                                        c1350a2.m3251e(R.id.fragmentContainer, (C0674v) c0911g.getValue(), "TAB_0", 1);
                                                                                                        C0911g c0911g2 = this.f4729G;
                                                                                                        c1350a2.m3251e(R.id.fragmentContainer, (C0596e) c0911g2.getValue(), "TAB_1", 1);
                                                                                                        C0911g c0911g3 = this.f4730H;
                                                                                                        c1350a2.m3251e(R.id.fragmentContainer, (SettingsFragment) c0911g3.getValue(), "TAB_2", 1);
                                                                                                        C0911g c0911g4 = this.f4731I;
                                                                                                        c1350a2.m3251e(R.id.fragmentContainer, (C0652X) c0911g4.getValue(), "TAB_3", 1);
                                                                                                        for (C0908d c0908d : AbstractC0930j.m1931g0(new C0908d(0, (C0674v) c0911g.getValue()), new C0908d(1, (C0596e) c0911g2.getValue()), new C0908d(2, (SettingsFragment) c0911g3.getValue()), new C0908d(3, (C0652X) c0911g4.getValue()))) {
                                                                                                            int intValue = ((Number) c0908d.f3059b).intValue();
                                                                                                            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = (AbstractComponentCallbacksC1369t) c0908d.f3060c;
                                                                                                            if (intValue == this.f4727E) {
                                                                                                                c1350a2.m3255i(abstractComponentCallbacksC1369t);
                                                                                                            } else {
                                                                                                                c1350a2.m3253g(abstractComponentCallbacksC1369t);
                                                                                                            }
                                                                                                        }
                                                                                                        if (c1350a2.f4927g) {
                                                                                                            throw new IllegalStateException("This transaction is already being added to the back stack");
                                                                                                        }
                                                                                                        c1350a2.f4936p.m3220z(c1350a2, false);
                                                                                                        C0432c c0432c2 = this.f4724B;
                                                                                                        if (c0432c2 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((FrameLayout) c0432c2.f1551s).setOnClickListener(new View.OnClickListener(this) { // from class: Q1.y

                                                                                                            /* renamed from: c */
                                                                                                            public final /* synthetic */ MainActivity f2280c;

                                                                                                            {
                                                                                                                this.f2280c = this;
                                                                                                            }

                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                            public final void onClick(View view) {
                                                                                                                MainActivity mainActivity = this.f2280c;
                                                                                                                switch (i4) {
                                                                                                                    case 0:
                                                                                                                        int i9 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(0);
                                                                                                                        break;
                                                                                                                    case 1:
                                                                                                                        int i10 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(1);
                                                                                                                        break;
                                                                                                                    case 2:
                                                                                                                        int i11 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(2);
                                                                                                                        break;
                                                                                                                    case 3:
                                                                                                                        int i12 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(3);
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        int i13 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3131y();
                                                                                                                        break;
                                                                                                                }
                                                                                                            }
                                                                                                        });
                                                                                                        C0432c c0432c3 = this.f4724B;
                                                                                                        if (c0432c3 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((FrameLayout) c0432c3.f1550r).setOnClickListener(new View.OnClickListener(this) { // from class: Q1.y

                                                                                                            /* renamed from: c */
                                                                                                            public final /* synthetic */ MainActivity f2280c;

                                                                                                            {
                                                                                                                this.f2280c = this;
                                                                                                            }

                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                            public final void onClick(View view) {
                                                                                                                MainActivity mainActivity = this.f2280c;
                                                                                                                switch (i5) {
                                                                                                                    case 0:
                                                                                                                        int i9 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(0);
                                                                                                                        break;
                                                                                                                    case 1:
                                                                                                                        int i10 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(1);
                                                                                                                        break;
                                                                                                                    case 2:
                                                                                                                        int i11 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(2);
                                                                                                                        break;
                                                                                                                    case 3:
                                                                                                                        int i12 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(3);
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        int i13 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3131y();
                                                                                                                        break;
                                                                                                                }
                                                                                                            }
                                                                                                        });
                                                                                                        C0432c c0432c4 = this.f4724B;
                                                                                                        if (c0432c4 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((FrameLayout) c0432c4.f1553u).setOnClickListener(new View.OnClickListener(this) { // from class: Q1.y

                                                                                                            /* renamed from: c */
                                                                                                            public final /* synthetic */ MainActivity f2280c;

                                                                                                            {
                                                                                                                this.f2280c = this;
                                                                                                            }

                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                            public final void onClick(View view) {
                                                                                                                MainActivity mainActivity = this.f2280c;
                                                                                                                switch (i3) {
                                                                                                                    case 0:
                                                                                                                        int i9 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(0);
                                                                                                                        break;
                                                                                                                    case 1:
                                                                                                                        int i10 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(1);
                                                                                                                        break;
                                                                                                                    case 2:
                                                                                                                        int i11 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(2);
                                                                                                                        break;
                                                                                                                    case 3:
                                                                                                                        int i12 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(3);
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        int i13 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3131y();
                                                                                                                        break;
                                                                                                                }
                                                                                                            }
                                                                                                        });
                                                                                                        C0432c c0432c5 = this.f4724B;
                                                                                                        if (c0432c5 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((FrameLayout) c0432c5.f1554v).setOnClickListener(new View.OnClickListener(this) { // from class: Q1.y

                                                                                                            /* renamed from: c */
                                                                                                            public final /* synthetic */ MainActivity f2280c;

                                                                                                            {
                                                                                                                this.f2280c = this;
                                                                                                            }

                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                            public final void onClick(View view) {
                                                                                                                MainActivity mainActivity = this.f2280c;
                                                                                                                switch (i) {
                                                                                                                    case 0:
                                                                                                                        int i9 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(0);
                                                                                                                        break;
                                                                                                                    case 1:
                                                                                                                        int i10 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(1);
                                                                                                                        break;
                                                                                                                    case 2:
                                                                                                                        int i11 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(2);
                                                                                                                        break;
                                                                                                                    case 3:
                                                                                                                        int i12 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(3);
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        int i13 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3131y();
                                                                                                                        break;
                                                                                                                }
                                                                                                            }
                                                                                                        });
                                                                                                        C0432c c0432c6 = this.f4724B;
                                                                                                        if (c0432c6 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        final int i9 = 4;
                                                                                                        ((FrameLayout) c0432c6.f1552t).setOnClickListener(new View.OnClickListener(this) { // from class: Q1.y

                                                                                                            /* renamed from: c */
                                                                                                            public final /* synthetic */ MainActivity f2280c;

                                                                                                            {
                                                                                                                this.f2280c = this;
                                                                                                            }

                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                            public final void onClick(View view) {
                                                                                                                MainActivity mainActivity = this.f2280c;
                                                                                                                switch (i9) {
                                                                                                                    case 0:
                                                                                                                        int i92 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(0);
                                                                                                                        break;
                                                                                                                    case 1:
                                                                                                                        int i10 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(1);
                                                                                                                        break;
                                                                                                                    case 2:
                                                                                                                        int i11 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(2);
                                                                                                                        break;
                                                                                                                    case 3:
                                                                                                                        int i12 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3132z(3);
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        int i13 = MainActivity.f4723P;
                                                                                                                        mainActivity.m3131y();
                                                                                                                        break;
                                                                                                                }
                                                                                                            }
                                                                                                        });
                                                                                                        C0432c c0432c7 = this.f4724B;
                                                                                                        if (c0432c7 == null) {
                                                                                                            AbstractC1547i.m3508h("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        ((FrameLayout) c0432c7.f1552t).setOnLongClickListener(new View.OnLongClickListener() { // from class: Q1.z
                                                                                                            @Override // android.view.View.OnLongClickListener
                                                                                                            public final boolean onLongClick(View view) {
                                                                                                                int i10 = MainActivity.f4723P;
                                                                                                                MainActivity.this.m3130x();
                                                                                                                return true;
                                                                                                            }
                                                                                                        });
                                                                                                        m3132z(this.f4727E);
                                                                                                        AbstractC2168v.m4514q(AbstractC1023Y.m2215e(this), null, null, new C0636G(this, null), 3);
                                                                                                        m2472i().m2483a(this, new C0637H(this));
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
                                                                }
                                                                i6 = i8;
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
                        i6 = i7;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    @Override // p120h.AbstractActivityC1430i, android.app.Activity
    public final void onResume() {
        C2400c c2400c;
        super.onResume();
        C0650V m3129w = m3129w();
        C2269v c2269v = m3129w.f2211n;
        C0373b c0373b = m3129w.f2200c;
        c2269v.m4751g(c0373b.m786i());
        m3129w.f2206i.m4751g(Boolean.valueOf(c0373b.f1314a.getBoolean("key_mic_muted", false)));
        JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
        boolean z2 = c0373b.f1314a.getBoolean("key_mic_muted", false);
        JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
        if (jarvisConversationService2 != null && (c2400c = jarvisConversationService2.f4679g) != null) {
            c2400c.f8116h.set(z2);
        }
        C2269v c2269v2 = JarvisApp.f4580n;
        C0373b m3010d = AbstractC2097x.m4394a().m3010d();
        if (AbstractC1547i.m3501a(this.f4736N, m3010d.m780c()) && AbstractC1547i.m3501a(this.f4737O, m3010d.m781d())) {
            return;
        }
        this.f4736N = m3010d.m780c();
        this.f4737O = m3010d.m781d();
        recreate();
    }

    @Override // p096b.AbstractActivityC1120o, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        AbstractC1547i.m3505e("outState", bundle);
        super.onSaveInstanceState(bundle);
        bundle.putInt("CURRENT_TAB", this.f4727E);
    }

    /* JADX WARN: Unreachable blocks removed: 14, instructions: 40 */
    /* renamed from: v */
    public final void m3128v() {
        C0650V m3129w = m3129w();
        boolean booleanValue = ((Boolean) ((C2269v) ((InterfaceC2261n) JarvisConversationService.f4622E0.f5726c)).m4750f()).booleanValue();
        Application application = m3129w.f3629b;
        if (booleanValue) {
            AbstractC1547i.m3503c("null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication", application);
            Intent action = new Intent(application, (Class<?>) JarvisConversationService.class).setAction("com.jarvis.assistant.STOP_ALL");
            AbstractC1547i.m3504d("setAction(...)", action);
            AbstractC0173c.m397b(application, action);
            AbstractC2168v.m4514q(AbstractC1023Y.m2217g(m3129w), null, null, new C0649U(m3129w, null), 3);
            return;
        }
        AbstractC1547i.m3503c("null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication", application);
        if (!AbstractC0415l.m971j0(application) || !AbstractC0415l.m969i0(application) || !AbstractC0415l.m967h0(application)) {
            AbstractC2168v.m4514q(AbstractC1023Y.m2217g(m3129w), null, null, new C0647S(m3129w, null), 3);
            return;
        }
        if (AbstractC2049j.m4286Q0(AbstractC2049j.m4303h1(m3129w.f2200c.m779b()).toString())) {
            AbstractC2168v.m4514q(AbstractC1023Y.m2217g(m3129w), null, null, new C0648T(m3129w, null), 3);
            return;
        }
        AbstractC1547i.m3503c("null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication", application);
        Intent action2 = new Intent(application, (Class<?>) JarvisConversationService.class).setAction("com.jarvis.assistant.START_CONVERSATION");
        AbstractC1547i.m3504d("setAction(...)", action2);
        AbstractC0173c.m397b(application, action2);
    }

    /* renamed from: w */
    public final C0650V m3129w() {
        return (C0650V) this.f4725C.getValue();
    }

    /* renamed from: x */
    public final void m3130x() {
        C0432c c0432c = this.f4724B;
        if (c0432c == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        ((FrameLayout) c0432c.f1552t).performHapticFeedback(0);
        if (!((Boolean) ((C2269v) ((InterfaceC2261n) JarvisConversationService.f4622E0.f5726c)).m4750f()).booleanValue()) {
            m3128v();
            return;
        }
        C0650V m3129w = m3129w();
        Application application = m3129w.f3629b;
        AbstractC1547i.m3503c("null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication", application);
        Intent action = new Intent(application, (Class<?>) JarvisConversationService.class).setAction("com.jarvis.assistant.STOP_ALL");
        AbstractC1547i.m3504d("setAction(...)", action);
        AbstractC0173c.m397b(application, action);
        AbstractC2168v.m4514q(AbstractC1023Y.m2217g(m3129w), null, null, new C0649U(m3129w, null), 3);
    }

    /* renamed from: y */
    public final void m3131y() {
        C2400c c2400c;
        if (!((Boolean) ((C2269v) ((InterfaceC2261n) JarvisConversationService.f4622E0.f5726c)).m4750f()).booleanValue()) {
            m3128v();
            return;
        }
        Object m4750f = ((C2269v) ((InterfaceC2261n) JarvisConversationService.f4628K0.f5726c)).m4750f();
        ConversationState conversationState = ConversationState.SPEAKING;
        if (m4750f != conversationState) {
            C0650V m3129w = m3129w();
            C2269v c2269v = m3129w.f2206i;
            boolean z2 = !((Boolean) c2269v.m4750f()).booleanValue();
            c2269v.m4751g(Boolean.valueOf(z2));
            m3129w.f2200c.f1314a.edit().putBoolean("key_mic_muted", z2).apply();
            JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
            if (jarvisConversationService != null && (c2400c = jarvisConversationService.f4679g) != null) {
                c2400c.f8116h.set(z2);
            }
            AbstractC2168v.m4514q(AbstractC1023Y.m2217g(m3129w), null, null, new C0646Q(m3129w, z2, null), 3);
            return;
        }
        JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
        if (jarvisConversationService2 != null) {
            C2269v c2269v2 = JarvisConversationService.f4627J0;
            if (c2269v2.m4750f() == conversationState) {
                Log.i("JarvisService", "Manual interruption: stopping audio playback");
                C0437h c0437h = jarvisConversationService2.f4681h;
                if (c0437h != null) {
                    c0437h.m1027b();
                }
                c2269v2.m4751g(ConversationState.LISTENING);
            }
        }
    }

    /* renamed from: z */
    public final void m3132z(int i) {
        int i3 = this.f4727E;
        this.f4727E = i;
        List<C0908d> m1931g0 = AbstractC0930j.m1931g0(new C0908d(0, (C0674v) this.f4728F.getValue()), new C0908d(1, (C0596e) this.f4729G.getValue()), new C0908d(2, (SettingsFragment) this.f4730H.getValue()), new C0908d(3, (C0652X) this.f4731I.getValue()));
        C1337I m3383n = m3383n();
        m3383n.getClass();
        C1350a c1350a = new C1350a(m3383n);
        for (C0908d c0908d : m1931g0) {
            int intValue = ((Number) c0908d.f3059b).intValue();
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = (AbstractComponentCallbacksC1369t) c0908d.f3060c;
            if (abstractComponentCallbacksC1369t.m3291p()) {
                if (intValue == i) {
                    c1350a.m3255i(abstractComponentCallbacksC1369t);
                } else {
                    c1350a.m3253g(abstractComponentCallbacksC1369t);
                }
            }
        }
        if (c1350a.f4927g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        c1350a.f4936p.m3220z(c1350a, true);
        for (C0908d c0908d2 : m1931g0) {
            int intValue2 = ((Number) c0908d2.f3059b).intValue();
            View view = ((AbstractComponentCallbacksC1369t) c0908d2.f3060c).f5018F;
            if (view != null) {
                if (intValue2 == i) {
                    view.setVisibility(0);
                    AbstractC0730a.m1576c(view);
                    if (i3 != i) {
                        view.setAlpha(0.0f);
                        view.setTranslationX(i > i3 ? 18.0f : -18.0f);
                        view.animate().cancel();
                        view.animate().alpha(1.0f).translationX(0.0f).setDuration(190L).setInterpolator(new DecelerateInterpolator()).start();
                    } else {
                        view.setAlpha(1.0f);
                        view.setTranslationX(0.0f);
                    }
                } else {
                    view.animate().cancel();
                    view.setVisibility(8);
                }
            }
        }
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(R.attr.themeAccent, typedValue, true);
        if (typedValue.data == 0) {
            AbstractC0172b.m393a(this, R.color.accent_sapphire);
        }
        TypedValue typedValue2 = new TypedValue();
        getTheme().resolveAttribute(R.attr.themeTextMuted, typedValue2, true);
        int i4 = typedValue2.data;
        if (i4 == 0) {
            i4 = AbstractC0172b.m393a(this, R.color.text_subtle);
        }
        TypedValue typedValue3 = new TypedValue();
        getTheme().resolveAttribute(R.attr.themeTextPrimary, typedValue3, true);
        int i5 = typedValue3.data;
        if (i5 == 0) {
            i5 = -1;
        }
        C0432c c0432c = this.f4724B;
        if (c0432c == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        C0912h c0912h = new C0912h(0, (LinearLayout) c0432c.f1540h, new C0908d((ImageView) c0432c.f1545m, c0432c.f1536d));
        C0432c c0432c2 = this.f4724B;
        if (c0432c2 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        C0912h c0912h2 = new C0912h(1, c0432c2.f1534b, new C0908d((ImageView) c0432c2.f1544l, c0432c2.f1535c));
        C0432c c0432c3 = this.f4724B;
        if (c0432c3 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        C0912h c0912h3 = new C0912h(2, (LinearLayout) c0432c3.f1542j, new C0908d((ImageView) c0432c3.f1547o, c0432c3.f1538f));
        C0432c c0432c4 = this.f4724B;
        if (c0432c4 == null) {
            AbstractC1547i.m3508h("binding");
            throw null;
        }
        for (C0912h c0912h4 : AbstractC0930j.m1931g0(c0912h, c0912h2, c0912h3, new C0912h(3, (LinearLayout) c0432c4.f1543k, new C0908d((ImageView) c0432c4.f1548p, c0432c4.f1539g)))) {
            int intValue3 = ((Number) c0912h4.f3065b).intValue();
            Object obj = c0912h4.f3066c;
            AbstractC1547i.m3504d("component2(...)", obj);
            LinearLayout linearLayout = (LinearLayout) obj;
            C0908d c0908d3 = (C0908d) c0912h4.f3067d;
            boolean z2 = intValue3 == i;
            Object obj2 = c0908d3.f3059b;
            AbstractC1547i.m3504d("component1(...)", obj2);
            ImageView imageView = (ImageView) obj2;
            Object obj3 = c0908d3.f3060c;
            AbstractC1547i.m3504d("component2(...)", obj3);
            TextView textView = (TextView) obj3;
            if (z2) {
                linearLayout.setBackgroundResource(R.drawable.bg_dock_item_active);
                linearLayout.setAlpha(0.0f);
                linearLayout.setScaleX(0.88f);
                linearLayout.setScaleY(0.88f);
                linearLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(new OvershootInterpolator(1.2f)).start();
                imageView.setImageTintList(ColorStateList.valueOf(i5));
                textView.setTextColor(i5);
                textView.setAlpha(1.0f);
            } else {
                linearLayout.animate().cancel();
                linearLayout.setBackgroundResource(0);
                linearLayout.setAlpha(1.0f);
                linearLayout.setScaleX(1.0f);
                linearLayout.setScaleY(1.0f);
                imageView.setImageTintList(ColorStateList.valueOf(i4));
                textView.setTextColor(i4);
                textView.setAlpha(0.75f);
            }
        }
    }
}
