package com.jarvis.assistant.background;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.speech.tts.TextToSpeech;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.graphics.drawable.IconCompat;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.ConversationState;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.jarvis.assistant.p104ui.home.MainActivity;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1558t;
import org.json.JSONArray;
import org.json.JSONObject;
import org.vosk.Model;
import org.vosk.Recognizer;
import org.vosk.SpeakerModel;
import org.vosk.android.SpeechService;
import p003A2.C0021e;
import p004B.C0031a;
import p006B1.C0044a;
import p006B1.C0048e;
import p006B1.C0057n;
import p006B1.C0059p;
import p006B1.C0062s;
import p006B1.C0063t;
import p006B1.EnumC0047d;
import p007B2.AbstractC0071e;
import p007B2.C0070d;
import p010C1.AbstractC0087a;
import p010C1.C0083B;
import p010C1.C0084C;
import p010C1.C0085D;
import p010C1.C0090d;
import p010C1.C0093g;
import p010C1.C0095i;
import p010C1.C0097k;
import p010C1.C0098l;
import p010C1.C0100n;
import p010C1.C0101o;
import p010C1.C0108v;
import p010C1.C0110x;
import p010C1.C0111y;
import p010C1.C0112z;
import p012D.AbstractC0145f;
import p012D.AbstractC0150k;
import p012D.AbstractC0151l;
import p012D.AbstractC0152m;
import p012D.AbstractC0153n;
import p012D.AbstractC0154o;
import p012D.AbstractC0155p;
import p012D.AbstractC0156q;
import p012D.AbstractC0157r;
import p012D.C0149j;
import p012D.RunnableC0140a;
import p017E0.AbstractC0174a;
import p018E1.AbstractC0190a;
import p028H.AbstractC0267c;
import p030H1.C0280B;
import p030H1.C0284F;
import p030H1.C0286H;
import p030H1.C0287I;
import p030H1.C0288J;
import p030H1.C0289K;
import p030H1.C0290L;
import p030H1.C0292N;
import p030H1.C0293O;
import p030H1.C0294a;
import p030H1.C0296c;
import p030H1.C0297d;
import p030H1.C0298e;
import p030H1.C0300g;
import p030H1.C0301h;
import p030H1.C0308o;
import p030H1.C0312s;
import p030H1.C0313t;
import p038J1.C0373b;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p043L1.C0437h;
import p047M1.C0470c;
import p053O1.C0501c;
import p058P2.C0607f;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p082W1.C0848A;
import p082W1.C0852d;
import p082W1.C0854f;
import p085X1.C0908d;
import p085X1.C0911g;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0935o;
import p092a.AbstractC0979a;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p122h1.C1465o;
import p135l0.C1606d;
import p161s.C2013c;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2053n;
import p163s2.AbstractC2056q;
import p163s2.AbstractC2057r;
import p163s2.C2043d;
import p163s2.C2044e;
import p163s2.EnumC2048i;
import p164t.AbstractC2059a;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.C2151m0;
import p167t2.C2162s;
import p167t2.InterfaceC2123X;
import p171u2.C2204d;
import p178w2.AbstractC2265r;
import p178w2.C2264q;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;
import p186y2.AbstractC2365o;
import p186y2.C2355e;
import p189z1.AbstractC2403f;
import p189z1.AbstractC2407j;
import p189z1.C2398a;
import p189z1.C2399b;
import p189z1.C2400c;
import p189z1.C2401d;
import p189z1.C2402e;
import p189z1.C2404g;
import p189z1.C2405h;

/* loaded from: classes.dex */
public final class JarvisConversationService extends Service {

    /* renamed from: C0 */
    public static volatile JarvisConversationService f4620C0;

    /* renamed from: D0 */
    public static final C2269v f4621D0;

    /* renamed from: E0 */
    public static final C1606d f4622E0;

    /* renamed from: F0 */
    public static final C2269v f4623F0;

    /* renamed from: G0 */
    public static final C1606d f4624G0;

    /* renamed from: H0 */
    public static final C2269v f4625H0;

    /* renamed from: I0 */
    public static final C1606d f4626I0;

    /* renamed from: J0 */
    public static final C2269v f4627J0;

    /* renamed from: K0 */
    public static final C1606d f4628K0;

    /* renamed from: L0 */
    public static final C2269v f4629L0;

    /* renamed from: M0 */
    public static final C1606d f4630M0;

    /* renamed from: N0 */
    public static final C2269v f4631N0;

    /* renamed from: O0 */
    public static final C2269v f4632O0;

    /* renamed from: P0 */
    public static final C1606d f4633P0;

    /* renamed from: Q0 */
    public static final C2269v f4634Q0;

    /* renamed from: R0 */
    public static final C2269v f4635R0;

    /* renamed from: S0 */
    public static final C2264q f4636S0;

    /* renamed from: T0 */
    public static final C1606d f4637T0;

    /* renamed from: U0 */
    public static final C2264q f4638U0;

    /* renamed from: V0 */
    public static final C1606d f4639V0;

    /* renamed from: A */
    public volatile String f4640A;

    /* renamed from: B */
    public volatile long f4642B;

    /* renamed from: B0 */
    public AudioFocusRequest f4643B0;

    /* renamed from: C */
    public volatile String f4644C;

    /* renamed from: D */
    public volatile long f4645D;

    /* renamed from: E */
    public volatile boolean f4646E;

    /* renamed from: G */
    public volatile boolean f4648G;

    /* renamed from: H */
    public volatile int f4649H;

    /* renamed from: I */
    public C0059p f4650I;

    /* renamed from: J */
    public volatile int f4651J;

    /* renamed from: K */
    public volatile int f4652K;

    /* renamed from: L */
    public volatile boolean f4653L;

    /* renamed from: M */
    public volatile boolean f4654M;

    /* renamed from: N */
    public volatile boolean f4655N;

    /* renamed from: Q */
    public int f4658Q;

    /* renamed from: S */
    public int f4660S;

    /* renamed from: T */
    public volatile boolean f4661T;

    /* renamed from: U */
    public volatile boolean f4662U;

    /* renamed from: V */
    public volatile boolean f4663V;

    /* renamed from: W */
    public volatile boolean f4664W;

    /* renamed from: Y */
    public C2151m0 f4666Y;

    /* renamed from: c */
    public C0501c f4671c;

    /* renamed from: d */
    public C2151m0 f4673d;

    /* renamed from: e */
    public String f4675e;

    /* renamed from: e0 */
    public volatile boolean f4676e0;

    /* renamed from: f0 */
    public volatile int f4678f0;

    /* renamed from: g */
    public C2400c f4679g;

    /* renamed from: h */
    public C0437h f4681h;

    /* renamed from: i */
    public C0470c f4683i;

    /* renamed from: i0 */
    public int f4684i0;

    /* renamed from: j */
    public C2151m0 f4685j;

    /* renamed from: l0 */
    public C2151m0 f4690l0;

    /* renamed from: m */
    public long f4691m;

    /* renamed from: n */
    public long f4693n;

    /* renamed from: n0 */
    public SpeechService f4694n0;

    /* renamed from: o */
    public boolean f4695o;

    /* renamed from: o0 */
    public TextToSpeech f4696o0;

    /* renamed from: p */
    public boolean f4697p;

    /* renamed from: p0 */
    public PowerManager.WakeLock f4698p0;

    /* renamed from: q */
    public int f4699q;

    /* renamed from: q0 */
    public WifiManager.WifiLock f4700q0;

    /* renamed from: r */
    public int f4701r;

    /* renamed from: r0 */
    public long f4702r0;

    /* renamed from: s0 */
    public volatile boolean f4704s0;

    /* renamed from: t */
    public C2151m0 f4705t;

    /* renamed from: t0 */
    public C2402e f4706t0;

    /* renamed from: u */
    public volatile boolean f4707u;

    /* renamed from: w */
    public volatile boolean f4711w;

    /* renamed from: w0 */
    public volatile boolean f4712w0;

    /* renamed from: x */
    public volatile long f4713x;

    /* renamed from: x0 */
    public volatile long f4714x0;

    /* renamed from: y0 */
    public volatile AbstractC0730a f4716y0;

    /* renamed from: b */
    public final C2355e f4669b = AbstractC2168v.m4498a(AbstractC0730a.m1566M(AbstractC2168v.m4499b(), AbstractC2103C.f7000a));

    /* renamed from: f */
    public final C0911g f4677f = new C0911g(new C0297d(this, 0));

    /* renamed from: k */
    public final StringBuilder f4687k = new StringBuilder();

    /* renamed from: l */
    public final StringBuilder f4689l = new StringBuilder();

    /* renamed from: s */
    public float f4703s = 0.03f;

    /* renamed from: v */
    public final ByteArrayOutputStream f4709v = new ByteArrayOutputStream();

    /* renamed from: y */
    public final ArrayDeque f4715y = new ArrayDeque(12);

    /* renamed from: z */
    public final ConcurrentLinkedQueue f4717z = new ConcurrentLinkedQueue();

    /* renamed from: F */
    public volatile String f4647F = GeminiConstants.RELEASE_API_KEY;

    /* renamed from: O */
    public final Object f4656O = new Object();

    /* renamed from: P */
    public final ArrayList f4657P = new ArrayList();

    /* renamed from: R */
    public final ArrayList f4659R = new ArrayList();

    /* renamed from: X */
    public volatile String f4665X = GeminiConstants.RELEASE_API_KEY;

    /* renamed from: Z */
    public final int f4667Z = 25;

    /* renamed from: a0 */
    public final float f4668a0 = 0.05f;

    /* renamed from: b0 */
    public final float f4670b0 = 2.0f;

    /* renamed from: c0 */
    public final int f4672c0 = 5;

    /* renamed from: d0 */
    public final int f4674d0 = 10;

    /* renamed from: g0 */
    public final int f4680g0 = 4;

    /* renamed from: h0 */
    public String f4682h0 = GeminiConstants.RELEASE_API_KEY;

    /* renamed from: j0 */
    public final C0070d f4686j0 = AbstractC0071e.m210a();

    /* renamed from: k0 */
    public final CopyOnWriteArrayList f4688k0 = new CopyOnWriteArrayList();

    /* renamed from: m0 */
    public final ConcurrentLinkedQueue f4692m0 = new ConcurrentLinkedQueue();

    /* renamed from: u0 */
    public String f4708u0 = GeminiConstants.RELEASE_API_KEY;

    /* renamed from: v0 */
    public String f4710v0 = GeminiConstants.RELEASE_API_KEY;

    /* renamed from: z0 */
    public final C0031a f4718z0 = new C0031a(8, this);

    /* renamed from: A0 */
    public final Set f4641A0 = AbstractC0928h.m1908d0(new String[]{"jarvis", "hey jarvis", "hi jarvis", "hello jarvis", "ok jarvis", "okay jarvis", "wake up jarvis", "sun jarvis", "suno jarvis", "jarvis jarvis"});

    static {
        Boolean bool = Boolean.FALSE;
        C2269v m4744b = AbstractC2265r.m4744b(bool);
        f4621D0 = m4744b;
        f4622E0 = new C1606d(11, m4744b);
        C2269v m4744b2 = AbstractC2265r.m4744b(bool);
        f4623F0 = m4744b2;
        f4624G0 = new C1606d(11, m4744b2);
        C2269v m4744b3 = AbstractC2265r.m4744b(null);
        f4625H0 = m4744b3;
        f4626I0 = new C1606d(11, m4744b3);
        C2269v m4744b4 = AbstractC2265r.m4744b(ConversationState.IDLE);
        f4627J0 = m4744b4;
        f4628K0 = new C1606d(11, m4744b4);
        C2269v m4744b5 = AbstractC2265r.m4744b("READY");
        f4629L0 = m4744b5;
        f4630M0 = new C1606d(11, m4744b5);
        C2269v m4744b6 = AbstractC2265r.m4744b(Float.valueOf(0.0f));
        f4631N0 = m4744b6;
        new C1606d(11, m4744b6);
        C2269v m4744b7 = AbstractC2265r.m4744b(new C2398a(31, 0.0f));
        f4632O0 = m4744b7;
        f4633P0 = new C1606d(11, m4744b7);
        C2269v m4744b8 = AbstractC2265r.m4744b(GeminiConstants.RELEASE_API_KEY);
        f4634Q0 = m4744b8;
        new C1606d(11, m4744b8);
        C2269v m4744b9 = AbstractC2265r.m4744b(GeminiConstants.RELEASE_API_KEY);
        f4635R0 = m4744b9;
        new C1606d(11, m4744b9);
        C2264q m4743a = AbstractC2265r.m4743a(8, 5);
        f4636S0 = m4743a;
        f4637T0 = new C1606d(10, m4743a);
        C2264q m4743a2 = AbstractC2265r.m4743a(4, 5);
        f4638U0 = m4743a2;
        f4639V0 = new C1606d(10, m4743a2);
        C0852d.f2749s.m1631p();
    }

    /* renamed from: G */
    public static final void m3069G(JarvisConversationService jarvisConversationService) {
        jarvisConversationService.getClass();
        if (((Boolean) f4623F0.m4750f()).booleanValue() && jarvisConversationService.f4694n0 == null) {
            C2269v c2269v = AbstractC2407j.f8134a;
            Model model = AbstractC2407j.f8137d;
            if (model == null) {
                Log.i("JarvisService", "Vosk model still loading; triggering init and will start once ready");
                Context applicationContext = jarvisConversationService.getApplicationContext();
                AbstractC1547i.m3504d("getApplicationContext(...)", applicationContext);
                AbstractC2407j.m4972b(applicationContext, jarvisConversationService.f4669b);
                AbstractC2168v.m4514q(jarvisConversationService.f4669b, null, null, new C0289K(jarvisConversationService, null), 3);
                return;
            }
            try {
                jarvisConversationService.f4702r0 = System.currentTimeMillis();
                Recognizer recognizer = new Recognizer(model, 16000.0f, "[\"jarvis\", \"hey jarvis\", \"hi jarvis\", \"hello jarvis\", \"ok jarvis\", \"okay jarvis\", \"wake up jarvis\", \"sun jarvis\", \"suno jarvis\", \"jarvis jarvis\", \"[unk]\"]");
                recognizer.setWords(true);
                SpeakerModel speakerModel = AbstractC2407j.f8138e;
                if (speakerModel != null) {
                    recognizer.setSpeakerModel(speakerModel);
                    Log.i("JarvisService", "Attached SpeakerModel to Vosk wake recognizer for owner voice gating");
                }
                SpeechService speechService = new SpeechService(recognizer, 16000.0f);
                speechService.startListening(jarvisConversationService.f4718z0);
                jarvisConversationService.f4694n0 = speechService;
                Log.i("JarvisService", "Vosk wake-word listening active (strict multi-syllable phrase grammar)");
            } catch (Exception e) {
                AbstractC2059a.m4320d("Failed to start Vosk SpeechService: ", e.getMessage(), "JarvisService", e);
                try {
                    SpeechService speechService2 = jarvisConversationService.f4694n0;
                    if (speechService2 != null) {
                        speechService2.stop();
                    }
                } catch (Exception unused) {
                }
                jarvisConversationService.f4694n0 = null;
                AbstractC2168v.m4514q(jarvisConversationService.f4669b, null, null, new C0290L(e, null), 3);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0201  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0908d m3070H(JarvisConversationService jarvisConversationService, String str) {
        boolean z2;
        Set m933E0;
        Matcher matcher;
        List list;
        ArrayList arrayList;
        Iterator it;
        Matcher matcher2;
        List list2;
        Iterator it2;
        List m1931g0;
        List m1931g02;
        boolean z3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str2;
        String str3;
        Set set;
        boolean z4 = false;
        if (jarvisConversationService.f4662U) {
            if (jarvisConversationService.f4663V && jarvisConversationService.f4664W) {
                z4 = true;
            }
            return new C0908d(Boolean.valueOf(z4), (jarvisConversationService.f4663V && jarvisConversationService.f4664W) ? "Flow prompt and generated/processing item were verified" : "Flow output evidence is incomplete");
        }
        C0752e c0752e = JarvisAccessibilityService.f4595v;
        JarvisAccessibilityService jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
        if (jarvisAccessibilityService == null) {
            return new C0908d(Boolean.FALSE, "Accessibility service is unavailable");
        }
        AccessibilityNodeInfo m3034D = jarvisAccessibilityService.m3034D();
        if (m3034D == null) {
            return new C0908d(Boolean.FALSE, "The active application screen is unavailable");
        }
        CharSequence packageName = m3034D.getPackageName();
        String str4 = null;
        String obj = packageName != null ? packageName.toString() : null;
        String str5 = GeminiConstants.RELEASE_API_KEY;
        if (obj == null) {
            obj = GeminiConstants.RELEASE_API_KEY;
        }
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", obj, locale, "toLowerCase(...)");
        List<C0854f> m1628B = new C0752e().m1628B(m3034D);
        C0057n.f227a.m184k(AbstractC0407d.m881m(m3034D), m244q, C0752e.m1620o(m3034D, m1628B));
        if (C0057n.m170i()) {
            return new C0908d(Boolean.FALSE, "The task was cancelled");
        }
        String m171j = C0057n.m171j(str);
        List list3 = C0063t.f276f;
        if (AbstractC0415l.m957a0(str).f278b) {
            C0048e c0048e = C0057n.f228b;
            boolean z5 = (c0048e != null ? c0048e.f152H : null) == EnumC0047d.f140e;
            int size = (c0048e == null || (set = c0048e.f172r) == null) ? 0 : set.size();
            if (z5 && size > 0) {
                z4 = true;
            }
            Boolean valueOf = Boolean.valueOf(z4);
            if (!z5 || size <= 0) {
                str2 = "Bulk completion lacks verified per-item outcomes and end-of-list evidence (tracked items: ";
                str3 = ")";
            } else {
                str2 = "Reached list end after verifying ";
                str3 = " unique items";
            }
            return new C0908d(valueOf, AbstractC0087a.m238k(size, str2, str3));
        }
        String m3076W = m3076W(str);
        if (m3076W != null) {
            str4 = m3076W.toLowerCase(locale);
            AbstractC1547i.m3504d("toLowerCase(...)", str4);
        }
        if (str4 != null && !AbstractC2049j.m4276G0(m244q, str4, false)) {
            return new C0908d(Boolean.FALSE, AbstractC0087a.m225C("Foreground app is '", m244q, "'; expected an app matching '", str4, "'"));
        }
        List m1931g03 = AbstractC0930j.m1931g0("open", "launch", "start", "kholo", "khol do", "app kholo");
        if (!m1931g03.isEmpty()) {
            Iterator it3 = m1931g03.iterator();
            while (it3.hasNext()) {
                if (AbstractC2049j.m4276G0(m171j, (CharSequence) it3.next(), false)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (str4 != null) {
            switch (str4.hashCode()) {
                case -1998723398:
                    if (str4.equals("spotify")) {
                        m933E0 = AbstractC0415l.m933E0("spotify");
                        break;
                    }
                    break;
                case -1361128838:
                    if (str4.equals("chrome")) {
                        m933E0 = AbstractC0928h.m1908d0(new String[]{"chrome", "browser", "google"});
                        break;
                    }
                    break;
                case -543674259:
                    if (str4.equals("com.google.android.gm")) {
                        m933E0 = AbstractC0928h.m1908d0(new String[]{"gmail", "email"});
                        break;
                    }
                    break;
                case 28903346:
                    if (str4.equals("instagram")) {
                        m933E0 = AbstractC0928h.m1908d0(new String[]{"instagram", "insta"});
                        break;
                    }
                    break;
            }
            Pattern compile = Pattern.compile("[^\\p{L}\\p{N}]+");
            AbstractC1547i.m3504d("compile(...)", compile);
            AbstractC2049j.m4294Y0(0);
            matcher = compile.matcher(m171j);
            if (matcher.find()) {
                list = AbstractC0979a.m2020C(m171j.toString());
            } else {
                ArrayList arrayList4 = new ArrayList(10);
                int i = 0;
                do {
                    i = AbstractC0087a.m235h(matcher, m171j, i, arrayList4);
                } while (matcher.find());
                AbstractC0087a.m223A(m171j, i, arrayList4);
                list = arrayList4;
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : list) {
                if (((String) obj2).length() >= 3) {
                    arrayList5.add(obj2);
                }
            }
            arrayList = new ArrayList();
            it = arrayList5.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                String str6 = (String) next;
                if (!m933E0.contains(str6) && !AbstractC0928h.m1908d0(new String[]{"jarvis", "please", "open", "launch", "start", "app", "the", "khol", "kholo", "do"}).contains(str6)) {
                    arrayList.add(next);
                }
            }
            if (str4 != null && z2) {
                if (!arrayList.isEmpty()) {
                    return new C0908d(Boolean.TRUE, "Expected application is foreground: ".concat(m244q));
                }
                if (!m1628B.isEmpty()) {
                    for (C0854f c0854f : m1628B) {
                        if (!c0854f.f2784j && c0854f.m1773d()) {
                            if (!arrayList.isEmpty()) {
                                Iterator it4 = arrayList.iterator();
                                while (it4.hasNext()) {
                                    String str7 = (String) it4.next();
                                    String m1775f = c0854f.m1775f();
                                    arrayList3 = arrayList;
                                    Locale locale2 = Locale.ROOT;
                                    if (!AbstractC2049j.m4276G0(AbstractC0087a.m244q(locale2, "ROOT", m1775f, locale2, "toLowerCase(...)"), str7, false)) {
                                        break;
                                    }
                                    arrayList = arrayList3;
                                }
                            }
                            return new C0908d(Boolean.TRUE, "Expected app is foreground and requested destination is visible");
                        }
                        arrayList3 = arrayList;
                        arrayList = arrayList3;
                    }
                }
            }
            Pattern compile2 = Pattern.compile("[^\\p{L}\\p{N}]+");
            AbstractC1547i.m3504d("compile(...)", compile2);
            AbstractC2049j.m4294Y0(0);
            matcher2 = compile2.matcher(m171j);
            if (matcher2.find()) {
                list2 = AbstractC0979a.m2020C(m171j.toString());
            } else {
                ArrayList arrayList6 = new ArrayList(10);
                int i3 = 0;
                do {
                    i3 = AbstractC0087a.m235h(matcher2, m171j, i3, arrayList6);
                } while (matcher2.find());
                AbstractC0087a.m223A(m171j, i3, arrayList6);
                list2 = arrayList6;
            }
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : list2) {
                if (((String) obj3).length() >= 3) {
                    arrayList7.add(obj3);
                }
            }
            ArrayList arrayList8 = new ArrayList();
            it2 = arrayList7.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (!AbstractC0928h.m1908d0(new String[]{"jarvis", "please", "open", "launch", "start", "spotify", "youtube", "instagram", "playlist", "meri", "mera", "par", "mein", "find", "search", "look", "song", "track", "play", "karo", "kar", "do", "dhundo", "dhoondh", "liked", "reels", "posts", "unlike", "all", "every", "the", "for", "and", "with", "aur", "ko", "pe", "se", "ke", "ki", "ka", "bajao", "wale", "wali"}).contains((String) next2)) {
                    arrayList8.add(next2);
                }
            }
            ArrayList arrayList9 = new ArrayList();
            for (Object obj4 : m1628B) {
                C0854f c0854f2 = (C0854f) obj4;
                if (c0854f2.f2784j || !c0854f2.m1773d() || arrayList8.isEmpty()) {
                    arrayList2 = arrayList8;
                } else {
                    if (!arrayList8.isEmpty()) {
                        Iterator it5 = arrayList8.iterator();
                        while (it5.hasNext()) {
                            String str8 = (String) it5.next();
                            String m1775f2 = c0854f2.m1775f();
                            arrayList2 = arrayList8;
                            Locale locale3 = Locale.ROOT;
                            if (!AbstractC2049j.m4276G0(AbstractC0087a.m244q(locale3, "ROOT", m1775f2, locale3, "toLowerCase(...)"), str8, false)) {
                                break;
                            }
                            arrayList8 = arrayList2;
                        }
                    }
                    arrayList2 = arrayList8;
                    arrayList9.add(obj4);
                }
                arrayList8 = arrayList2;
            }
            m1931g0 = AbstractC0930j.m1931g0("play", "play karo", "play it", "bajao");
            if (!m1931g0.isEmpty()) {
                Iterator it6 = m1931g0.iterator();
                while (it6.hasNext()) {
                    if (AbstractC2049j.m4276G0(m171j, (CharSequence) it6.next(), false)) {
                        if ((!AbstractC2049j.m4276G0(m244q, "spotify", false) && !AbstractC2049j.m4276G0(m244q, "youtube", false)) || arrayList9.size() != 1) {
                            return new C0908d(Boolean.FALSE, "Could not uniquely match the requested track in the active player");
                        }
                        if (!m1628B.isEmpty()) {
                            Iterator it7 = m1628B.iterator();
                            while (it7.hasNext()) {
                                String m1775f3 = ((C0854f) it7.next()).m1775f();
                                Locale locale4 = Locale.ROOT;
                                String m244q2 = AbstractC0087a.m244q(locale4, "ROOT", m1775f3, locale4, "toLowerCase(...)");
                                if (AbstractC2049j.m4276G0(m244q2, "pause", false) || AbstractC2049j.m4276G0(m244q2, "now playing", false) || AbstractC2049j.m4276G0(m244q2, "currently playing", false)) {
                                    z3 = true;
                                    return new C0908d(Boolean.valueOf(z3), !z3 ? "Unique requested track is visible and player exposes a pause/playing state" : "Requested track is visible, but active playback is not confirmed");
                                }
                            }
                        }
                        z3 = false;
                        return new C0908d(Boolean.valueOf(z3), !z3 ? "Unique requested track is visible and player exposes a pause/playing state" : "Requested track is visible, but active playback is not confirmed");
                    }
                }
            }
            m1931g02 = AbstractC0930j.m1931g0("search", "find", "look for", "dhundo", "dhoondh", "talaash");
            if (!m1931g02.isEmpty()) {
                Iterator it8 = m1931g02.iterator();
                while (true) {
                    if (it8.hasNext()) {
                        if (AbstractC2049j.m4276G0(m171j, (CharSequence) it8.next(), false)) {
                            if (arrayList9.size() == 1) {
                                return new C0908d(Boolean.TRUE, "One visible, non-editable result matches the requested terms");
                            }
                        }
                    }
                }
            }
            return (z2 || str4 == null) ? new C0908d(Boolean.FALSE, "No local verifier is available for this goal type") : new C0908d(Boolean.FALSE, "The app is foreground, but the requested destination is not verified");
        }
        if (str4 != null) {
            str5 = str4;
        }
        m933E0 = AbstractC0415l.m933E0(AbstractC2049j.m4300e1(str5));
        Pattern compile3 = Pattern.compile("[^\\p{L}\\p{N}]+");
        AbstractC1547i.m3504d("compile(...)", compile3);
        AbstractC2049j.m4294Y0(0);
        matcher = compile3.matcher(m171j);
        if (matcher.find()) {
        }
        ArrayList arrayList52 = new ArrayList();
        while (r12.hasNext()) {
        }
        arrayList = new ArrayList();
        it = arrayList52.iterator();
        while (it.hasNext()) {
        }
        if (str4 != null) {
            if (!arrayList.isEmpty()) {
            }
        }
        Pattern compile22 = Pattern.compile("[^\\p{L}\\p{N}]+");
        AbstractC1547i.m3504d("compile(...)", compile22);
        AbstractC2049j.m4294Y0(0);
        matcher2 = compile22.matcher(m171j);
        if (matcher2.find()) {
        }
        ArrayList arrayList72 = new ArrayList();
        while (r2.hasNext()) {
        }
        ArrayList arrayList82 = new ArrayList();
        it2 = arrayList72.iterator();
        while (it2.hasNext()) {
        }
        ArrayList arrayList92 = new ArrayList();
        while (r5.hasNext()) {
        }
        m1931g0 = AbstractC0930j.m1931g0("play", "play karo", "play it", "bajao");
        if (!m1931g0.isEmpty()) {
        }
        m1931g02 = AbstractC0930j.m1931g0("search", "find", "look for", "dhundo", "dhoondh", "talaash");
        if (!m1931g02.isEmpty()) {
        }
        if (z2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0194, code lost:
    
        if (p163s2.AbstractC2049j.m4276G0(r13, r1, r9) != false) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00f6 -> B:17:0x019e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0119 -> B:11:0x011c). Please report as a decompilation issue!!! */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m3071I(JarvisConversationService jarvisConversationService, C0848A c0848a, String str, AbstractC1379c abstractC1379c) {
        C0292N c0292n;
        int i;
        String str2;
        int i3;
        int i4;
        C1558t c1558t;
        int i5;
        C0292N c0292n2;
        String str3;
        C0848A c0848a2;
        String str4;
        C1558t c1558t2;
        int i6;
        int i7;
        C0848A c0848a3;
        int i8;
        ?? obj;
        Object m1758t;
        boolean z2;
        boolean z3;
        C0292N c0292n3;
        CharSequence packageName;
        String str5;
        String substring;
        boolean z4 = false;
        if (abstractC1379c instanceof C0292N) {
            c0292n = (C0292N) abstractC1379c;
            int i9 = c0292n.f1044k;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0292n.f1044k = i9 - Integer.MIN_VALUE;
                Object obj2 = c0292n.f1042i;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c0292n.f1044k;
                boolean z5 = true;
                z5 = true;
                C1558t c1558t3 = null;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj2);
                    String host = Uri.parse(str).getHost();
                    if (host != null) {
                        Locale locale = Locale.ROOT;
                        str2 = AbstractC0087a.m244q(locale, "ROOT", host, locale, "toLowerCase(...)");
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = GeminiConstants.RELEASE_API_KEY;
                    }
                    int i10 = (AbstractC2049j.m4276G0(str2, "flow.google", false) || AbstractC2049j.m4276G0(str, "flow.google", true)) ? 1 : 0;
                    C1558t c1558t4 = new C1558t();
                    c1558t4.f5536b = GeminiConstants.RELEASE_API_KEY;
                    i3 = 0;
                    i4 = 12;
                    c1558t = c1558t4;
                    i5 = i10;
                    c0292n2 = c0292n;
                    str3 = str2;
                    c0848a2 = c0848a;
                    if (i3 >= i4) {
                    }
                } else if (i == 1) {
                    i8 = c0292n.f1041h;
                    int i11 = c0292n.f1040g;
                    int i12 = c0292n.f1039f;
                    C1558t c1558t5 = c0292n.f1037d;
                    String str6 = c0292n.f1036c;
                    C0848A c0848a4 = c0292n.f1035b;
                    AbstractC0730a.m1569P(obj2);
                    str4 = str6;
                    c1558t2 = c1558t5;
                    i6 = i12;
                    i7 = i11;
                    c0848a3 = c0848a4;
                    C0752e c0752e = JarvisAccessibilityService.f4595v;
                    JarvisAccessibilityService jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
                    if (jarvisAccessibilityService == null) {
                    }
                    if (r0 != 0) {
                    }
                    if (obj == 0) {
                    }
                    if (AbstractC2049j.m4276G0(obj, "chrome", z5)) {
                    }
                    c0292n.f1035b = c0848a3;
                    c0292n.f1036c = str4;
                    c0292n.f1037d = c1558t2;
                    c0292n.f1038e = c1558t2;
                    c0292n.f1039f = i6;
                    c0292n.f1040g = i7;
                    c0292n.f1041h = i8;
                    c0292n.f1044k = 2;
                    m1758t = c0848a3.m1758t(c0292n);
                    if (m1758t != enumC1187a) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c0292n.f1041h;
                    i7 = c0292n.f1040g;
                    i6 = c0292n.f1039f;
                    c1558t2 = c0292n.f1038e;
                    C1558t c1558t6 = c0292n.f1037d;
                    String str7 = c0292n.f1036c;
                    c0848a3 = c0292n.f1035b;
                    AbstractC0730a.m1569P(obj2);
                    String str8 = str7;
                    C1558t c1558t7 = c1558t6;
                    m1758t = obj2;
                    c1558t2.f5536b = m1758t;
                    String str9 = (String) c1558t7.f5536b;
                    Locale locale2 = Locale.ROOT;
                    String m244q = AbstractC0087a.m244q(locale2, "ROOT", str9, locale2, "toLowerCase(...)");
                    if (i6 != 0) {
                        z3 = z4;
                        if (!AbstractC2049j.m4286Q0(str8)) {
                            str5 = str8;
                            if (!AbstractC2049j.m4276G0(m244q, str5, z3)) {
                                AbstractC1547i.m3505e("<this>", str5);
                                AbstractC1547i.m3505e("missingDelimiterValue", str5);
                                int m4283N0 = AbstractC2049j.m4283N0(str5, '.', z3 ? 1 : 0, z3, 6);
                                if (m4283N0 == -1) {
                                    substring = str5;
                                } else {
                                    substring = str5.substring(z3 ? 1 : 0, m4283N0);
                                    AbstractC1547i.m3504d("substring(...)", substring);
                                }
                            }
                        }
                        return new C0908d(Boolean.TRUE, c1558t7.f5536b);
                    }
                    List m1931g0 = AbstractC0930j.m1931g0("what do you want to create", "start creating or drop media", "long live the process", "google flow can make mistakes", "new project");
                    if (m1931g0.isEmpty()) {
                        str5 = str8;
                        z3 = false;
                    } else {
                        Iterator it = m1931g0.iterator();
                        while (it.hasNext()) {
                            if (AbstractC2049j.m4276G0(m244q, (CharSequence) it.next(), false)) {
                                break;
                            }
                        }
                        z3 = false;
                        str5 = str8;
                    }
                    c0292n3 = c0292n;
                    z2 = true;
                    str3 = str5;
                    c0848a2 = c0848a3;
                    i5 = i6;
                    i4 = i7;
                    c1558t = c1558t7;
                    i3 = i8 + 1;
                    c0292n2 = c0292n3;
                    z4 = z3;
                    z5 = z2;
                    c1558t3 = null;
                    if (i3 >= i4) {
                        c0292n2.f1035b = c0848a2;
                        c0292n2.f1036c = str3;
                        c0292n2.f1037d = c1558t;
                        c0292n2.f1038e = c1558t3;
                        c0292n2.f1039f = i5;
                        c0292n2.f1040g = i4;
                        c0292n2.f1041h = i3;
                        c0292n2.f1044k = z5 ? 1 : 0;
                        if (AbstractC2168v.m4504g(300L, c0292n2) == enumC1187a) {
                            return enumC1187a;
                        }
                        str4 = str3;
                        c0292n = c0292n2;
                        i8 = i3;
                        c1558t2 = c1558t;
                        i7 = i4;
                        i6 = i5;
                        c0848a3 = c0848a2;
                        C0752e c0752e2 = JarvisAccessibilityService.f4595v;
                        JarvisAccessibilityService jarvisAccessibilityService2 = JarvisAccessibilityService.f4598y;
                        ?? m3034D = jarvisAccessibilityService2 == null ? jarvisAccessibilityService2.m3034D() : c1558t3;
                        obj = (m3034D != 0 || (packageName = m3034D.getPackageName()) == null) ? c1558t3 : packageName.toString();
                        if (obj == 0) {
                            obj = GeminiConstants.RELEASE_API_KEY;
                        }
                        if (!AbstractC2049j.m4276G0(obj, "chrome", z5) || AbstractC2049j.m4276G0(obj, "browser", z5)) {
                            c0292n.f1035b = c0848a3;
                            c0292n.f1036c = str4;
                            c0292n.f1037d = c1558t2;
                            c0292n.f1038e = c1558t2;
                            c0292n.f1039f = i6;
                            c0292n.f1040g = i7;
                            c0292n.f1041h = i8;
                            c0292n.f1044k = 2;
                            m1758t = c0848a3.m1758t(c0292n);
                            if (m1758t != enumC1187a) {
                                return enumC1187a;
                            }
                            str8 = str4;
                            c1558t7 = c1558t2;
                            c1558t2.f5536b = m1758t;
                            String str92 = (String) c1558t7.f5536b;
                            Locale locale22 = Locale.ROOT;
                            String m244q2 = AbstractC0087a.m244q(locale22, "ROOT", str92, locale22, "toLowerCase(...)");
                            if (i6 != 0) {
                            }
                            i3 = i8 + 1;
                            c0292n2 = c0292n3;
                            z4 = z3;
                            z5 = z2;
                            c1558t3 = null;
                            if (i3 >= i4) {
                                return new C0908d(Boolean.FALSE, c1558t.f5536b);
                            }
                        } else {
                            c0848a2 = c0848a3;
                            z2 = z5;
                            i5 = i6;
                            z3 = z4;
                            c0292n3 = c0292n;
                            i4 = i7;
                            c1558t = c1558t2;
                            str3 = str4;
                            i3 = i8 + 1;
                            c0292n2 = c0292n3;
                            z4 = z3;
                            z5 = z2;
                            c1558t3 = null;
                            if (i3 >= i4) {
                            }
                        }
                    }
                }
            }
        }
        c0292n = new C0292N(jarvisConversationService, abstractC1379c);
        Object obj22 = c0292n.f1042i;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0292n.f1044k;
        boolean z52 = true;
        z52 = true;
        C1558t c1558t32 = null;
        if (i != 0) {
        }
    }

    /* renamed from: K */
    public static boolean m3072K(String str, String str2) {
        if (AbstractC1547i.m3501a(str, str2)) {
            return true;
        }
        List m4296a1 = AbstractC2049j.m4296a1(str, new char[]{' '});
        ArrayList arrayList = new ArrayList();
        for (Object obj : m4296a1) {
            if (!AbstractC2049j.m4286Q0((String) obj)) {
                arrayList.add(obj);
            }
        }
        Set m1915G0 = AbstractC0929i.m1915G0(arrayList);
        List m4296a12 = AbstractC2049j.m4296a1(str2, new char[]{' '});
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : m4296a12) {
            if (!AbstractC2049j.m4286Q0((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        Set m1915G02 = AbstractC0929i.m1915G0(arrayList2);
        if (m1915G0.isEmpty() || m1915G02.isEmpty()) {
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(m1915G0);
        linkedHashSet.retainAll(m1915G02);
        float size = linkedHashSet.size();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(m1915G0);
        AbstractC0935o.m1936l0(linkedHashSet2, m1915G02);
        return size / ((float) linkedHashSet2.size()) >= 0.62f;
    }

    /* renamed from: L */
    public static boolean m3073L(String str) {
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", str, locale, "toLowerCase(...)");
        List m1931g0 = AbstractC0930j.m1931g0("need your permission", "need permission", "please confirm", "please provide", "which account", "which one", "what should i", "enter the code", "enter otp", "verification code", "approve this");
        if (m1931g0.isEmpty()) {
            return false;
        }
        Iterator it = m1931g0.iterator();
        while (it.hasNext()) {
            if (AbstractC2049j.m4276G0(m244q, (CharSequence) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: M */
    public static String m3074M(String str) {
        Locale locale = Locale.ROOT;
        String m242o = AbstractC0087a.m242o("[^\\p{L}\\p{N} ]+", "compile(...)", AbstractC0087a.m244q(locale, "ROOT", str, locale, "toLowerCase(...)"), " ", "replaceAll(...)");
        Pattern compile = Pattern.compile("\\s+");
        AbstractC1547i.m3504d("compile(...)", compile);
        String replaceAll = compile.matcher(m242o).replaceAll(" ");
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        String obj = AbstractC2049j.m4303h1(replaceAll).toString();
        if (AbstractC2049j.m4286Q0(obj)) {
            return GeminiConstants.RELEASE_API_KEY;
        }
        if (AbstractC2049j.m4276G0(obj, "screen", false) && (AbstractC2049j.m4276G0(obj, "share", false) || AbstractC2049j.m4276G0(obj, "sharing", false))) {
            return "screen share status";
        }
        if (AbstractC2049j.m4276G0(obj, "accessibility", false) || AbstractC2049j.m4276G0(obj, "permission", false)) {
            return "permission status";
        }
        if (AbstractC2049j.m4276G0(obj, "not visible", false) || AbstractC2049j.m4276G0(obj, "can't see", false) || AbstractC2049j.m4276G0(obj, "cannot see", false) || AbstractC2049j.m4276G0(obj, "nothing is showing", false)) {
            return "screen visibility status";
        }
        Set m1908d0 = AbstractC0928h.m1908d0(new String[]{"the", "a", "an", "i", "am", "is", "are", "it", "to", "and", "now", "just", "please", "your", "this", "that", "on", "in", "for", "with"});
        List m4296a1 = AbstractC2049j.m4296a1(obj, new char[]{' '});
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : m4296a1) {
            String str2 = (String) obj2;
            if (str2.length() > 2 && !m1908d0.contains(str2)) {
                arrayList.add(obj2);
            }
        }
        return AbstractC0929i.m1923u0(AbstractC0929i.m1927y0(AbstractC0929i.m1916n0(arrayList)), " ", null, null, null, 62);
    }

    /* renamed from: Q */
    public static boolean m3075Q(String str, String str2) {
        AbstractC1547i.m3505e("literal", str2);
        String quote = Pattern.quote(str2);
        AbstractC1547i.m3504d("quote(...)", quote);
        String str3 = "(?<![\\p{L}\\p{N}])" + quote + "(?![\\p{L}\\p{N}])";
        AbstractC1547i.m3505e("pattern", str3);
        Pattern compile = Pattern.compile(str3);
        AbstractC1547i.m3504d("compile(...)", compile);
        AbstractC1547i.m3505e("input", str);
        return compile.matcher(str).find();
    }

    /* renamed from: W */
    public static String m3076W(String str) {
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", str, locale, "toLowerCase(...)");
        if (AbstractC2049j.m4276G0(m244q, "instagram", false)) {
            return "instagram";
        }
        if (AbstractC2049j.m4276G0(m244q, "spotify", false)) {
            return "spotify";
        }
        if (AbstractC2049j.m4276G0(m244q, "youtube", false)) {
            return "youtube";
        }
        if (AbstractC2049j.m4276G0(m244q, "amazon", false)) {
            return "amazon";
        }
        if (AbstractC2049j.m4276G0(m244q, "gmail", false) || AbstractC2049j.m4276G0(m244q, "email", false)) {
            return "com.google.android.gm";
        }
        if (AbstractC2049j.m4276G0(m244q, "whatsapp", false)) {
            return "whatsapp";
        }
        if (AbstractC2049j.m4276G0(m244q, "where is my train", false) || (AbstractC2049j.m4276G0(m244q, "train", false) && (AbstractC2049j.m4276G0(m244q, "station", false) || AbstractC2049j.m4276G0(m244q, "route", false) || AbstractC2049j.m4276G0(m244q, "secunderabad", false) || AbstractC2049j.m4276G0(m244q, "kagaznagar", false)))) {
            return "whereismytrain";
        }
        if (AbstractC2049j.m4276G0(m244q, "google photos", false) || AbstractC2049j.m4276G0(m244q, "photos app", false)) {
            return "photos";
        }
        if (AbstractC2049j.m4276G0(m244q, "chrome", false) || AbstractC2049j.m4276G0(m244q, "browser", false) || AbstractC2049j.m4276G0(m244q, "github", false) || AbstractC2049j.m4276G0(m244q, "repository", false) || AbstractC2049j.m4276G0(m244q, "google search", false)) {
            return "chrome";
        }
        return null;
    }

    /* renamed from: a */
    public static final long m3077a(JarvisConversationService jarvisConversationService) {
        String str = jarvisConversationService.f4647F;
        if (AbstractC2049j.m4286Q0(str)) {
            str = jarvisConversationService.f4689l.toString();
            AbstractC1547i.m3504d("toString(...)", str);
        }
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", str, locale, "toLowerCase(...)");
        List list = C0063t.f276f;
        if (AbstractC0415l.m957a0(m244q).f278b && AbstractC2049j.m4276G0(m244q, "instagram", false)) {
            return 480000L;
        }
        if (AbstractC2049j.m4276G0(m244q, "spotify", false)) {
            List m1931g0 = AbstractC0930j.m1931g0("play", "bajao", "chalao");
            if (!m1931g0.isEmpty()) {
                Iterator it = m1931g0.iterator();
                while (it.hasNext()) {
                    if (AbstractC2049j.m4276G0(m244q, (CharSequence) it.next(), false)) {
                        return 120000L;
                    }
                }
            }
        }
        return 25000L;
    }

    /* renamed from: b */
    public static final void m3078b(JarvisConversationService jarvisConversationService, String str) {
        String str2;
        String str3;
        String obj;
        String m3445n;
        if (jarvisConversationService.f4712w0 || System.currentTimeMillis() - jarvisConversationService.f4714x0 < 3500) {
            return;
        }
        String obj2 = AbstractC2049j.m4303h1(str).toString();
        Locale locale = Locale.ROOT;
        String m4304i1 = AbstractC2049j.m4304i1(AbstractC0087a.m244q(locale, "ROOT", obj2, locale, "toLowerCase(...)"), '.', '!', '?', ',', ' ');
        if (AbstractC2049j.m4286Q0(m4304i1) || m4304i1.equals(jarvisConversationService.f4710v0)) {
            return;
        }
        Application application = jarvisConversationService.getApplication();
        AbstractC0730a abstractC0730a = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        String str4 = null;
        JarvisApp jarvisApp = application instanceof JarvisApp ? (JarvisApp) application : null;
        boolean z2 = jarvisApp != null ? jarvisApp.m3009c().f707e : false;
        if ((AbstractC2049j.m4276G0(m4304i1, "turning on", false) || AbstractC2049j.m4276G0(m4304i1, "turned on", false) || AbstractC2049j.m4276G0(m4304i1, "torch on", false) || AbstractC2049j.m4276G0(m4304i1, "flash on", false) || ((AbstractC2049j.m4276G0(m4304i1, "already on", false) || AbstractC2049j.m4276G0(m4304i1, "already turned on", false)) && !z2)) && (AbstractC2049j.m4276G0(m4304i1, "flash", false) || AbstractC2049j.m4276G0(m4304i1, "torch", false) || AbstractC2049j.m4276G0(m4304i1, "it", false))) {
            abstractC0730a = new C0093g(true);
            str2 = "ASSISTANT_FLASH_ON";
        } else if ((AbstractC2049j.m4276G0(m4304i1, "turning off", false) || AbstractC2049j.m4276G0(m4304i1, "turned off", false) || AbstractC2049j.m4276G0(m4304i1, "torch off", false) || AbstractC2049j.m4276G0(m4304i1, "flash off", false) || ((AbstractC2049j.m4276G0(m4304i1, "already off", false) || AbstractC2049j.m4276G0(m4304i1, "already turned off", false)) && z2)) && (AbstractC2049j.m4276G0(m4304i1, "flash", false) || AbstractC2049j.m4276G0(m4304i1, "torch", false) || AbstractC2049j.m4276G0(m4304i1, "it", false))) {
            abstractC0730a = new C0093g(false);
            str2 = "ASSISTANT_FLASH_OFF";
        } else {
            if (AbstractC2057r.m4312D0(m4304i1, "setting brightness", false) || AbstractC2057r.m4312D0(m4304i1, "adjusting brightness", false) || AbstractC2057r.m4312D0(m4304i1, "increasing brightness", false) || AbstractC2057r.m4312D0(m4304i1, "decreasing brightness", false)) {
                C2044e m2040c = AbstractC0979a.m2040c(AbstractC0087a.m247t("(\\d{1,3})\\s*(?:%|percent)?\\b", "compile(...)", m4304i1, "matcher(...)"), 0, m4304i1);
                if (m2040c != null) {
                    Integer m4308x0 = AbstractC2056q.m4308x0((String) ((C2043d) m2040c.m4274a()).get(1));
                    abstractC0730a = new C0090d(m4308x0 != null ? m4308x0.intValue() : 50, 0, false);
                    str2 = "ASSISTANT_BRIGHTNESS_SET";
                } else if (AbstractC2049j.m4276G0(m4304i1, "increas", false)) {
                    abstractC0730a = new C0090d(0, 20, true);
                    str2 = "ASSISTANT_BRIGHTNESS_UP";
                } else {
                    if (AbstractC2049j.m4276G0(m4304i1, "decreas", false)) {
                        abstractC0730a = new C0090d(0, -20, true);
                        str2 = "ASSISTANT_BRIGHTNESS_DOWN";
                    }
                    str2 = GeminiConstants.RELEASE_API_KEY;
                }
            } else if (AbstractC2057r.m4312D0(m4304i1, "setting volume", false) || AbstractC2057r.m4312D0(m4304i1, "adjusting volume", false) || AbstractC2057r.m4312D0(m4304i1, "increasing volume", false) || AbstractC2057r.m4312D0(m4304i1, "decreasing volume", false) || AbstractC2057r.m4312D0(m4304i1, "muting", false)) {
                C2044e m2040c2 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(\\d{1,3})\\s*(?:%|percent)?\\b", "compile(...)", m4304i1, "matcher(...)"), 0, m4304i1);
                if (m2040c2 != null) {
                    Integer m4308x02 = AbstractC2056q.m4308x0((String) ((C2043d) m2040c2.m4274a()).get(1));
                    abstractC0730a = new C0112z(m4308x02 != null ? m4308x02.intValue() : 50, 0, false);
                    str2 = "ASSISTANT_VOLUME_SET";
                } else if (AbstractC2049j.m4276G0(m4304i1, "increas", false)) {
                    abstractC0730a = new C0112z(0, 1, true);
                    str2 = "ASSISTANT_VOLUME_UP";
                } else if (AbstractC2049j.m4276G0(m4304i1, "decreas", false)) {
                    abstractC0730a = new C0112z(0, -1, true);
                    str2 = "ASSISTANT_VOLUME_DOWN";
                } else {
                    if (AbstractC2049j.m4276G0(m4304i1, "mut", false)) {
                        abstractC0730a = new C0112z(0, 0, false);
                        str2 = "ASSISTANT_VOLUME_MUTE";
                    }
                    str2 = GeminiConstants.RELEASE_API_KEY;
                }
            } else if (AbstractC2057r.m4312D0(m4304i1, "searching for ", false) || AbstractC2057r.m4312D0(m4304i1, "searching google for ", false)) {
                C2044e m2040c3 = AbstractC0979a.m2040c(AbstractC0087a.m247t("^(?:searching\\s+for\\s+|searching\\s+google\\s+for\\s+)(.+?)(?:\\s+(?:on\\s+google|in\\s+browser))?$", "compile(...)", m4304i1, "matcher(...)"), 0, m4304i1);
                if (m2040c3 != null) {
                    String obj3 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c3.m4274a()).get(1)).toString();
                    if (!AbstractC2049j.m4286Q0(obj3) && obj3.length() > 1) {
                        abstractC0730a = new C0108v(obj3);
                        str2 = "ASSISTANT_WEB_SEARCH";
                    }
                }
                str2 = GeminiConstants.RELEASE_API_KEY;
            } else if (AbstractC2057r.m4312D0(m4304i1, "playing ", false)) {
                C2044e m2040c4 = AbstractC0979a.m2040c(AbstractC0087a.m247t("^(?:playing\\s+(?:your\\s+favou?rite\\s+song,\\s+)?)(.+?)(?:\\s*,?\\s*on\\s+youtube)?$", "compile(...)", m4304i1, "matcher(...)"), 0, m4304i1);
                if (m2040c4 != null) {
                    String m4304i12 = AbstractC2049j.m4304i1(AbstractC2049j.m4303h1((String) ((C2043d) m2040c4.m4274a()).get(1)).toString(), ',', '!');
                    if (!AbstractC2049j.m4286Q0(m4304i12)) {
                        if (m4304i12.equalsIgnoreCase("music") || m4304i12.equalsIgnoreCase("video") || m4304i12.equalsIgnoreCase("a video") || m4304i12.equalsIgnoreCase("a song")) {
                            Application application2 = jarvisConversationService.getApplication();
                            JarvisApp jarvisApp2 = application2 instanceof JarvisApp ? (JarvisApp) application2 : null;
                            m4304i12 = "my favorite song";
                            if (jarvisApp2 != null && (m3445n = jarvisApp2.m3008b().m3445n("my favorite song")) != null) {
                                m4304i12 = m3445n;
                            }
                        }
                        abstractC0730a = new C0101o(m4304i12);
                        str2 = "ASSISTANT_YOUTUBE_PLAY";
                    }
                }
                str2 = GeminiConstants.RELEASE_API_KEY;
            } else if (AbstractC2057r.m4312D0(m4304i1, "subscribing", false)) {
                abstractC0730a = C0110x.f382a;
                str2 = "ASSISTANT_YOUTUBE_SUBSCRIBE";
            } else if (AbstractC2049j.m4276G0(m4304i1, "full screen", false) || AbstractC2049j.m4276G0(m4304i1, "fullscreen", false)) {
                abstractC0730a = C0111y.f383a;
                str2 = "ASSISTANT_YOUTUBE_FULLSCREEN";
            } else if (AbstractC2057r.m4312D0(m4304i1, "deleting", false)) {
                boolean m4276G0 = AbstractC2049j.m4276G0(m4304i1, "everyone", false);
                C2044e m2040c5 = AbstractC0979a.m2040c(AbstractC0087a.m247t("(?:to|for|from)\\s+([a-zA-Z0-9\\s]+?)(?:\\s+(?:for|from)\\s+everyone)?$", "compile(...)", m4304i1, "matcher(...)"), 0, m4304i1);
                if (m2040c5 != null && (str3 = (String) AbstractC0929i.m1920r0(m2040c5.m4274a(), 1)) != null && (obj = AbstractC2049j.m4303h1(str3).toString()) != null && !AbstractC2049j.m4286Q0(obj) && !obj.equals("everyone") && !obj.equals("me")) {
                    str4 = obj;
                }
                abstractC0730a = new C0084C(str4, m4276G0);
                str2 = "ASSISTANT_WHATSAPP_DELETE";
            } else if (AbstractC2057r.m4312D0(m4304i1, "sending whatsapp message to ", false) || AbstractC2057r.m4312D0(m4304i1, "sending message to ", false)) {
                EnumC2048i[] enumC2048iArr = EnumC2048i.f6873b;
                Pattern compile = Pattern.compile("^(?:sending\\s+whatsapp\\s+message\\s+to\\s+|sending\\s+message\\s+to\\s+)([a-zA-Z0-9\\s]+?):\\s*(.+)$", 66);
                AbstractC1547i.m3504d("compile(...)", compile);
                Matcher matcher = compile.matcher(obj2);
                AbstractC1547i.m3504d("matcher(...)", matcher);
                C2044e m2040c6 = AbstractC0979a.m2040c(matcher, 0, obj2);
                if (m2040c6 != null) {
                    String obj4 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c6.m4274a()).get(1)).toString();
                    String obj5 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c6.m4274a()).get(2)).toString();
                    if (!AbstractC2049j.m4286Q0(obj4) && !AbstractC2049j.m4286Q0(obj5)) {
                        abstractC0730a = new C0085D(obj4, obj5);
                        str2 = "ASSISTANT_WHATSAPP_SEND";
                    }
                }
                str2 = GeminiConstants.RELEASE_API_KEY;
            } else if (AbstractC2057r.m4312D0(m4304i1, "opening ", false) && (AbstractC2049j.m4276G0(m4304i1, "in browser", false) || AbstractC2049j.m4276G0(m4304i1, "in chrome", false) || AbstractC2049j.m4276G0(m4304i1, "website", false) || AbstractC2049j.m4276G0(m4304i1, ".com", false) || AbstractC2049j.m4276G0(m4304i1, ".org", false) || AbstractC2049j.m4276G0(m4304i1, ".dev", false) || AbstractC2049j.m4276G0(m4304i1, ".in", false) || AbstractC2049j.m4276G0(m4304i1, ".net", false) || AbstractC2049j.m4276G0(m4304i1, ".io", false))) {
                C2044e m2040c7 = AbstractC0979a.m2040c(AbstractC0087a.m247t("^(?:opening\\s+website\\s+|opening\\s+)(.+?)(?:\\s+in\\s+browser|\\s+in\\s+chrome|\\s+website)?$", "compile(...)", m4304i1, "matcher(...)"), 0, m4304i1);
                if (m2040c7 != null) {
                    abstractC0730a = new C0098l(AbstractC0979a.m2020C(AbstractC0190a.m439d(AbstractC2049j.m4303h1((String) ((C2043d) m2040c7.m4274a()).get(1)).toString())));
                    str2 = "ASSISTANT_OPEN_WEBSITE";
                }
                str2 = GeminiConstants.RELEASE_API_KEY;
            } else if (AbstractC2057r.m4312D0(m4304i1, "calling ", false)) {
                C2044e m2040c8 = AbstractC0979a.m2040c(AbstractC0087a.m247t("^calling\\s+([a-zA-Z0-9\\s+]+?)(?:\\s+on\\s+whatsapp)?$", "compile(...)", m4304i1, "matcher(...)"), 0, m4304i1);
                if (m2040c8 != null) {
                    String obj6 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c8.m4274a()).get(1)).toString();
                    if (!AbstractC2049j.m4286Q0(obj6) && obj6.length() >= 2 && !AbstractC0930j.m1931g0("it", "that", "you", "someone").contains(obj6)) {
                        abstractC0730a = AbstractC2049j.m4276G0(m4304i1, "whatsapp", false) ? new C0083B(obj6, false) : new C0100n(obj6);
                        str2 = "ASSISTANT_CALL";
                    }
                }
                str2 = GeminiConstants.RELEASE_API_KEY;
            } else if (AbstractC2057r.m4312D0(m4304i1, "opening ", false)) {
                C2044e m2040c9 = AbstractC0979a.m2040c(AbstractC0087a.m247t("^opening\\s+([a-zA-Z0-9\\s]+?)(?:\\s+app)?$", "compile(...)", m4304i1, "matcher(...)"), 0, m4304i1);
                if (m2040c9 != null) {
                    String obj7 = AbstractC2049j.m4303h1((String) ((C2043d) m2040c9.m4274a()).get(1)).toString();
                    if (!AbstractC2049j.m4286Q0(obj7) && !AbstractC0930j.m1931g0("website", "tab", "browser", "chrome").contains(obj7)) {
                        abstractC0730a = new C0097k(obj7);
                        str2 = "ASSISTANT_OPEN_APP";
                    }
                }
                str2 = GeminiConstants.RELEASE_API_KEY;
            } else {
                if (AbstractC2049j.m4276G0(m4304i1, "going to the background", false) || AbstractC2049j.m4276G0(m4304i1, "going in the background", false) || AbstractC2049j.m4276G0(m4304i1, "going to background", false)) {
                    abstractC0730a = C0095i.f367a;
                    str2 = "ASSISTANT_BACKGROUND";
                }
                str2 = GeminiConstants.RELEASE_API_KEY;
            }
        }
        if (abstractC0730a != null) {
            jarvisConversationService.f4710v0 = m4304i1;
            Log.i("JarvisService", "ASSISTANT TEXT → Detected hardware command [" + str2 + "]: " + abstractC0730a);
            jarvisConversationService.m3110U(abstractC0730a, "assistant: ".concat(m4304i1));
        }
    }

    /* renamed from: c */
    public static final void m3079c(JarvisConversationService jarvisConversationService, String str) {
        String str2;
        double d3;
        int i;
        JSONArray optJSONArray;
        String str3;
        double d4;
        jarvisConversationService.getClass();
        String str4 = "[unk]";
        if (str == null || AbstractC2049j.m4286Q0(str) || !((Boolean) f4623F0.m4750f()).booleanValue()) {
            return;
        }
        Object systemService = jarvisConversationService.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        if (audioManager != null) {
            if (audioManager.getMode() == 2) {
                return;
            }
            try {
                Object systemService2 = jarvisConversationService.getSystemService("phone");
                TelephonyManager telephonyManager = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
                if (telephonyManager != null) {
                    if (telephonyManager.getCallState() != 0) {
                        return;
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (System.currentTimeMillis() - jarvisConversationService.f4702r0 < 800) {
            Log.d("JarvisService", "Ignored hypothesis during standby cooldown");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("text", GeminiConstants.RELEASE_API_KEY);
            AbstractC1547i.m3504d("optString(...)", optString);
            String obj = AbstractC2049j.m4303h1(optString).toString();
            Locale locale = Locale.ROOT;
            AbstractC1547i.m3504d("ROOT", locale);
            String lowerCase = obj.toLowerCase(locale);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
            if (lowerCase.length() != 0 && !lowerCase.equals("[unk]")) {
                JSONArray optJSONArray2 = jSONObject.optJSONArray("result");
                if (optJSONArray2 != null && optJSONArray2.length() != 0) {
                    ArrayList arrayList = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int length = optJSONArray2.length();
                    double d5 = 0.0d;
                    double d6 = 0.0d;
                    int i3 = 0;
                    while (i3 < length) {
                        JSONObject jSONObject2 = optJSONArray2.getJSONObject(i3);
                        int i4 = length;
                        JSONArray jSONArray = optJSONArray2;
                        double optDouble = jSONObject2.optDouble("conf", d5);
                        String optString2 = jSONObject2.optString("word", GeminiConstants.RELEASE_API_KEY);
                        AbstractC1547i.m3504d("optString(...)", optString2);
                        String obj2 = AbstractC2049j.m4303h1(optString2).toString();
                        Locale locale2 = Locale.ROOT;
                        AbstractC1547i.m3504d("ROOT", locale2);
                        String lowerCase2 = obj2.toLowerCase(locale2);
                        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                        if (lowerCase2.length() <= 0 || lowerCase2.equals(str4)) {
                            str3 = str4;
                        } else {
                            d6 += optDouble;
                            arrayList.add(lowerCase2);
                            Double d7 = (Double) linkedHashMap.get(lowerCase2);
                            if (d7 != null) {
                                str3 = str4;
                                d4 = d7.doubleValue();
                            } else {
                                str3 = str4;
                                d4 = 0.0d;
                            }
                            linkedHashMap.put(lowerCase2, Double.valueOf(Math.max(d4, optDouble)));
                        }
                        i3++;
                        str4 = str3;
                        length = i4;
                        optJSONArray2 = jSONArray;
                        d5 = 0.0d;
                    }
                    JSONArray jSONArray2 = optJSONArray2;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    String m1923u0 = AbstractC0929i.m1923u0(arrayList, " ", null, null, null, 62);
                    if (!jarvisConversationService.f4641A0.contains(m1923u0)) {
                        Set set = jarvisConversationService.f4641A0;
                        if (set == null || !set.isEmpty()) {
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                if (AbstractC2049j.m4276G0(m1923u0, (String) it.next(), false)) {
                                    break;
                                }
                            }
                        }
                        if (!arrayList.contains("jarvis")) {
                            Log.d("JarvisService", "WAKE REJECTED: '" + m1923u0 + "' is not an exact valid wake phrase.");
                            return;
                        }
                    }
                    double size = d6 / arrayList.size();
                    double optDouble2 = jSONArray2.getJSONObject(jSONArray2.length() - 1).optDouble("end", 0.0d) - jSONArray2.getJSONObject(0).optDouble("start", 0.0d);
                    Log.i("JarvisService", "Vosk candidate hypothesis: '" + m1923u0 + "' (words=" + arrayList + ", avgConf=" + size + ", duration=" + optDouble2 + "s)");
                    Double d8 = (Double) linkedHashMap.get("jarvis");
                    if (d8 != null) {
                        double doubleValue = d8.doubleValue();
                        str2 = m1923u0;
                        d3 = doubleValue;
                    } else {
                        str2 = m1923u0;
                        d3 = 0.0d;
                    }
                    if (d3 < 0.7d) {
                        Log.w("JarvisService", "WAKE REJECTED: 'jarvis' word confidence too low (" + d3 + " < 0.70). Ignored.");
                        return;
                    }
                    if (arrayList.size() == 1) {
                        i = 0;
                        if (AbstractC1547i.m3501a(arrayList.get(0), "jarvis")) {
                            if (size < 0.75d) {
                                Log.w("JarvisService", "WAKE REJECTED: Standalone 'jarvis' failed checks (conf=" + size + "). Ignored.");
                                return;
                            }
                            if (jarvisConversationService.m3114Z().m793p() && jarvisConversationService.m3114Z().m792o()) {
                                optJSONArray = jSONObject.optJSONArray("spk");
                                if (optJSONArray != null || optJSONArray.length() <= 0) {
                                    Log.w("JarvisService", "WAKE REJECTED: No speaker vector found in hypothesis for '" + str2 + "' while owner voice is enabled. Non-owner ignored!");
                                    return;
                                }
                                int length2 = optJSONArray.length();
                                float[] fArr = new float[length2];
                                while (i < length2) {
                                    fArr[i] = (float) optJSONArray.getDouble(i);
                                    i++;
                                }
                                C2405h m4968d = C2404g.m4968d(fArr, jarvisConversationService.m3114Z());
                                if (!m4968d.f8128a) {
                                    Log.w("JarvisService", "WAKE REJECTED: Heard '" + str2 + "', but speaker distance (" + m4968d.f8129b + ") > threshold (" + m4968d.f8131d + "). Non-owner ignored!");
                                    return;
                                }
                                jarvisConversationService.f4713x = System.currentTimeMillis();
                                jarvisConversationService.f4711w = true;
                                Log.i("JarvisService", "WAKE VERIFIED: Owner voice confirmed for '" + str2 + "'! (Distance: " + m4968d.f8129b + ", Similarity: " + m4968d.f8130c + "%)");
                            }
                            Log.i("JarvisService", "Vosk confirmed wake word: '" + str2 + "' (conf=" + size + ", duration=" + optDouble2 + "s)");
                            jarvisConversationService.m3117c0();
                            return;
                        }
                    } else {
                        i = 0;
                    }
                    if (size < 0.65d) {
                        Log.w("JarvisService", "WAKE REJECTED: Wake phrase failed checks (conf=" + size + "). Ignored.");
                        return;
                    }
                    if (jarvisConversationService.m3114Z().m793p()) {
                        optJSONArray = jSONObject.optJSONArray("spk");
                        if (optJSONArray != null) {
                        }
                        Log.w("JarvisService", "WAKE REJECTED: No speaker vector found in hypothesis for '" + str2 + "' while owner voice is enabled. Non-owner ignored!");
                        return;
                    }
                    Log.i("JarvisService", "Vosk confirmed wake word: '" + str2 + "' (conf=" + size + ", duration=" + optDouble2 + "s)");
                    jarvisConversationService.m3117c0();
                    return;
                }
                Log.d("JarvisService", "WAKE REJECTED: No word-level result array for '" + lowerCase + "'. Ignored.");
            }
        } catch (Exception e) {
            AbstractC2059a.m4319c("Error in checkVoskHypothesis: ", e.getMessage(), "JarvisService");
        }
    }

    /* renamed from: q */
    public static final boolean m3093q(JarvisConversationService jarvisConversationService, String str) {
        boolean z2;
        boolean z3;
        jarvisConversationService.getClass();
        Locale locale = Locale.ROOT;
        String m242o = AbstractC0087a.m242o("[^\\p{L}\\p{N} ]+", "compile(...)", AbstractC0087a.m244q(locale, "ROOT", str, locale, "toLowerCase(...)"), " ", "replaceAll(...)");
        Pattern compile = Pattern.compile("\\s+");
        AbstractC1547i.m3504d("compile(...)", compile);
        String replaceAll = compile.matcher(m242o).replaceAll(" ");
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        String obj = AbstractC2049j.m4303h1(replaceAll).toString();
        if (AbstractC0928h.m1908d0(new String[]{"yes", "yeah", "yep", "haan", "han", "ok", "okay", "theek hai", "continue", "resume", "go on"}).contains(obj)) {
            return true;
        }
        List m1931g0 = AbstractC0930j.m1931g0("continue", "resume", "go on", "keep going", "aage badho", "aage karo");
        if (!m1931g0.isEmpty()) {
            Iterator it = m1931g0.iterator();
            while (it.hasNext()) {
                if (m3075Q(obj, (String) it.next())) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        List m1931g02 = AbstractC0930j.m1931g0("open", "search", "send", "play", "unlike", "delete", "call", "message", "type");
        if (!m1931g02.isEmpty()) {
            Iterator it2 = m1931g02.iterator();
            while (it2.hasNext()) {
                if (m3075Q(obj, (String) it2.next())) {
                    z3 = true;
                    break;
                }
            }
        }
        z3 = false;
        return z2 && !z3;
    }

    /* renamed from: r */
    public static final boolean m3094r(JarvisConversationService jarvisConversationService, String str) {
        jarvisConversationService.getClass();
        Locale locale = Locale.ROOT;
        AbstractC1547i.m3504d("ROOT", locale);
        String lowerCase = str.toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        String obj = AbstractC2049j.m4303h1(lowerCase).toString();
        List m1931g0 = AbstractC0930j.m1931g0("go to background", "go background", "go in background", "go in the background", "background me jao", "background mein jao", "send to background", "move to background", "minimize", "go home", "go to home", "go to home screen", "go to sleep", "sleep jarvis", "enter standby", "standby mode", "go to standby", "take a break", "so jao");
        if (m1931g0.isEmpty()) {
            return false;
        }
        Iterator it = m1931g0.iterator();
        while (it.hasNext()) {
            if (m3075Q(obj, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s */
    public static final boolean m3095s(JarvisConversationService jarvisConversationService, String str) {
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", str, locale, "toLowerCase(...)");
        List m1931g0 = AbstractC0930j.m1931g0("create", "make", "generate", "video", "prompt", "submit", "film");
        if (m1931g0.isEmpty()) {
            return false;
        }
        Iterator it = m1931g0.iterator();
        while (it.hasNext()) {
            if (AbstractC2049j.m4276G0(m244q, (CharSequence) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    public static final String m3098v(JarvisConversationService jarvisConversationService, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            AbstractC1547i.m3504d("next(...)", next);
            arrayList.add(next);
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return AbstractC0929i.m1923u0(arrayList, ",", null, null, new C0296c(0, jSONObject), 30);
    }

    /* renamed from: J */
    public final void m3103J() {
        PowerManager.WakeLock wakeLock = this.f4698p0;
        if (wakeLock == null || !wakeLock.isHeld()) {
            Object systemService = getSystemService("power");
            AbstractC1547i.m3503c("null cannot be cast to non-null type android.os.PowerManager", systemService);
            PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, getPackageName() + ":JarvisConversation");
            newWakeLock.acquire(21600000L);
            this.f4698p0 = newWakeLock;
        }
        WifiManager.WifiLock wifiLock = this.f4700q0;
        if (wifiLock == null || !wifiLock.isHeld()) {
            Object systemService2 = getApplicationContext().getSystemService("wifi");
            WifiManager.WifiLock wifiLock2 = null;
            WifiManager wifiManager = systemService2 instanceof WifiManager ? (WifiManager) systemService2 : null;
            if (wifiManager != null) {
                int i = Build.VERSION.SDK_INT >= 29 ? 4 : 3;
                WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(i, getPackageName() + ":JarvisWifi");
                if (createWifiLock != null) {
                    createWifiLock.acquire();
                    wifiLock2 = createWifiLock;
                }
            }
            this.f4700q0 = wifiLock2;
        }
    }

    /* renamed from: N */
    public final void m3104N(boolean z2) {
        C2269v c2269v = f4621D0;
        if (((Boolean) c2269v.m4750f()).booleanValue()) {
            return;
        }
        C0057n.f227a.m189u();
        this.f4655N = false;
        synchronized (this.f4656O) {
            this.f4657P.clear();
            this.f4658Q = 0;
        }
        synchronized (this.f4659R) {
            this.f4659R.clear();
            this.f4660S = 0;
        }
        m3111V();
        this.f4704s0 = z2;
        Application application = getApplication();
        AbstractC1547i.m3503c("null cannot be cast to non-null type com.jarvis.assistant.JarvisApp", application);
        JarvisApp jarvisApp = (JarvisApp) application;
        C0373b m3010d = jarvisApp.m3010d();
        String obj = AbstractC2049j.m4303h1(m3010d.m779b()).toString();
        if (AbstractC2049j.m4286Q0(obj)) {
            f4625H0.m4751g(new C0293O("API KEY MISSING", "No Gemini API Key configured. Please enter your API Key in Settings to activate Jarvis.", "API_KEY_MISSING", "OPEN SETTINGS"));
            AbstractC2168v.m4514q(this.f4669b, null, null, new C0300g(2, null), 3);
            m3113Y();
            return;
        }
        if (!AbstractC0415l.m971j0(this) || !AbstractC0415l.m969i0(this) || !AbstractC0415l.m967h0(this)) {
            f4625H0.m4751g(new C0293O("PERMISSIONS REQUIRED", "Jarvis requires Microphone and Notification permissions to run. Please grant them in Authorizations.", "PERMISSIONS_MISSING", "GRANT PERMISSIONS"));
            AbstractC2168v.m4514q(this.f4669b, null, null, new C0301h(2, null), 3);
            m3113Y();
            return;
        }
        f4625H0.m4751g(null);
        c2269v.m4751g(Boolean.TRUE);
        f4623F0.m4751g(Boolean.FALSE);
        this.f4661T = false;
        long currentTimeMillis = System.currentTimeMillis();
        this.f4691m = currentTimeMillis;
        this.f4713x = currentTimeMillis;
        this.f4711w = (m3010d.m793p() && m3010d.m792o()) ? false : true;
        this.f4692m0.clear();
        this.f4695o = false;
        this.f4697p = false;
        AbstractC2053n.m4307w0(this.f4687k);
        AbstractC2053n.m4307w0(this.f4689l);
        C2151m0 c2151m0 = this.f4685j;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        this.f4685j = AbstractC2168v.m4514q(this.f4669b, null, null, new C0288J(this, null), 3);
        m3120f0(ConversationState.IDLE);
        m3122h0();
        C2402e c2402e = this.f4706t0;
        if (c2402e != null) {
            try {
                if (!c2402e.f8120c) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
                    intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                    intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
                    intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
                    c2402e.f8118a.registerReceiver(c2402e.f8123f, intentFilter);
                    C2401d c2401d = c2402e.f8124g;
                    if (c2401d != null) {
                        c2402e.f8119b.registerAudioDeviceCallback(c2401d, null);
                    }
                    c2402e.f8120c = true;
                }
                c2402e.m4966b();
            } catch (Exception e) {
                AbstractC2059a.m4320d("Error starting HeadsetAudioRouter: ", e.getMessage(), "HeadsetAudioRouter", e);
            }
        }
        C0437h c0437h = new C0437h(new C0296c(1, this), new C0044a(2));
        AtomicBoolean atomicBoolean = (AtomicBoolean) c0437h.f1620a;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            Thread thread = new Thread(new RunnableC0140a(17, c0437h));
            thread.setPriority(10);
            thread.start();
            c0437h.f1627h = thread;
        }
        this.f4681h = c0437h;
        AbstractC2168v.m4514q(this.f4669b, AbstractC2103C.f7001b, null, new C0308o(this, obj, m3010d, jarvisApp, null), 2);
        C2400c c2400c = new C2400c(new C0294a(this, m3010d));
        c2400c.f8116h.set(m3010d.f1314a.getBoolean("key_mic_muted", false));
        C2355e c2355e = this.f4669b;
        AbstractC1547i.m3505e("scope", c2355e);
        AtomicBoolean atomicBoolean2 = c2400c.f8115g;
        if (!atomicBoolean2.get()) {
            int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
            if (minBufferSize == -2 || minBufferSize == -1) {
                Log.e("AudioRecorder", "Unable to get valid min buffer size");
            } else {
                int max = Math.max(minBufferSize * 4, 32000);
                try {
                    AudioRecord audioRecord = new AudioRecord(7, 16000, 16, 2, max);
                    if (audioRecord.getState() != 1) {
                        Log.e("AudioRecorder", "AudioRecord initialization failed");
                        audioRecord.release();
                    } else {
                        int audioSessionId = audioRecord.getAudioSessionId();
                        if (AcousticEchoCanceler.isAvailable()) {
                            try {
                                AcousticEchoCanceler create = AcousticEchoCanceler.create(audioSessionId);
                                if (create != null) {
                                    create.setEnabled(true);
                                } else {
                                    create = null;
                                }
                                c2400c.f8111c = create;
                                Log.i("AudioRecorder", "Hardware AcousticEchoCanceler enabled on session " + audioSessionId);
                            } catch (Exception e3) {
                                Log.w("AudioRecorder", "Failed to enable AcousticEchoCanceler: " + e3.getMessage());
                            }
                        }
                        if (NoiseSuppressor.isAvailable()) {
                            try {
                                NoiseSuppressor create2 = NoiseSuppressor.create(audioSessionId);
                                if (create2 != null) {
                                    create2.setEnabled(true);
                                } else {
                                    create2 = null;
                                }
                                c2400c.f8112d = create2;
                                Log.i("AudioRecorder", "Hardware NoiseSuppressor enabled on session " + audioSessionId);
                            } catch (Exception e4) {
                                Log.w("AudioRecorder", "Failed to enable NoiseSuppressor: " + e4.getMessage());
                            }
                        }
                        if (AutomaticGainControl.isAvailable()) {
                            try {
                                AutomaticGainControl create3 = AutomaticGainControl.create(audioSessionId);
                                if (create3 != null) {
                                    create3.setEnabled(true);
                                } else {
                                    create3 = null;
                                }
                                c2400c.f8113e = create3;
                                Log.i("AudioRecorder", "Hardware AutomaticGainControl enabled on session " + audioSessionId);
                            } catch (Exception e5) {
                                Log.w("AudioRecorder", "Failed to enable AutomaticGainControl: " + e5.getMessage());
                            }
                        }
                        audioRecord.startRecording();
                        c2400c.f8110b = audioRecord;
                        atomicBoolean2.set(true);
                        c2400c.f8114f = AbstractC2168v.m4514q(c2355e, AbstractC2103C.f7001b, null, new C2399b(audioRecord, c2400c, max, null), 2);
                    }
                } catch (Exception e6) {
                    AbstractC2059a.m4320d("Error starting AudioRecord: ", e6.getMessage(), "AudioRecorder", e6);
                }
            }
        }
        this.f4679g = c2400c;
    }

    /* renamed from: O */
    public final Notification m3105O() {
        C0908d c0908d;
        Bundle bundle;
        ArrayList arrayList;
        int i;
        if (((Boolean) f4623F0.m4750f()).booleanValue()) {
            c0908d = new C0908d("Jarvis is in the background", "Say \"Hey Jarvis\" to wake me up");
        } else {
            C2269v c2269v = f4621D0;
            if (((Boolean) c2269v.m4750f()).booleanValue()) {
                C2269v c2269v2 = f4629L0;
                if (!AbstractC2057r.m4316z0((String) c2269v2.m4750f(), "LIVE")) {
                    c0908d = new C0908d("Jarvis is reconnecting", "Connection: " + c2269v2.m4750f() + ". Requests may not be heard yet.");
                }
            }
            c0908d = (((Boolean) c2269v.m4750f()).booleanValue() && this.f4661T) ? new C0908d("Jarvis did not reply", "Connection is active. Repeat your request.") : (((Boolean) c2269v.m4750f()).booleanValue() && f4627J0.m4750f() == ConversationState.SPEAKING) ? new C0908d("Jarvis is replying", "Audio response is playing") : (((Boolean) c2269v.m4750f()).booleanValue() && f4627J0.m4750f() == ConversationState.THINKING) ? new C0908d("Jarvis is thinking", "Processing your request") : (((Boolean) c2269v.m4750f()).booleanValue() && f4627J0.m4750f() == ConversationState.LISTENING) ? new C0908d("Jarvis is listening", "Speak your request now") : ((Boolean) c2269v.m4750f()).booleanValue() ? new C0908d("Jarvis is ready", "Connected. Say your request or \"Hey Jarvis\".") : new C0908d("Jarvis", "Starting up…");
        }
        String str = (String) c0908d.f3059b;
        String str2 = (String) c0908d.f3060c;
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Notification notification = new Notification();
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        ArrayList arrayList5 = new ArrayList();
        notification.icon = R.drawable.ic_btn_speak_now;
        CharSequence m310d = AbstractC0145f.m310d(str);
        CharSequence m310d2 = AbstractC0145f.m310d(str2);
        notification.flags |= 2;
        arrayList2.add(new C0149j(PendingIntent.getService(this, 0, new Intent(this, (Class<?>) JarvisConversationService.class).setAction("com.jarvis.assistant.STOP_ALL"), 201326592)));
        new ArrayList();
        Bundle bundle2 = new Bundle();
        Notification.Builder m344a = AbstractC0154o.m344a(this, "jarvis_conversation");
        m344a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(m310d).setContentText(m310d2).setContentInfo(null).setContentIntent(activity).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        AbstractC0152m.m337b(m344a, null);
        m344a.setSubText(null).setUsesChronometer(false).setPriority(0);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C0149j c0149j = (C0149j) it.next();
            IconCompat iconCompat = c0149j.f619b;
            IconCompat iconCompat2 = c0149j.f619b;
            Notification.Action.Builder m336a = AbstractC0152m.m336a(iconCompat2 != null ? AbstractC0267c.m681c(iconCompat2, null) : null, c0149j.f622e, c0149j.f623f);
            Bundle bundle3 = c0149j.f618a;
            Bundle bundle4 = bundle3 != null ? new Bundle(bundle3) : new Bundle();
            boolean z2 = c0149j.f620c;
            bundle4.putBoolean("android.support.allowGeneratedReplies", z2);
            int i3 = Build.VERSION.SDK_INT;
            AbstractC0153n.m339a(m336a, z2);
            bundle4.putInt("android.support.action.semanticAction", 0);
            if (i3 >= 28) {
                AbstractC0155p.m352b(m336a, 0);
            }
            if (i3 >= 29) {
                AbstractC0156q.m355c(m336a, false);
            }
            if (i3 >= 31) {
                AbstractC0157r.m357a(m336a, false);
            }
            bundle4.putBoolean("android.support.action.showsUserInterface", c0149j.f621d);
            AbstractC0150k.m321b(m336a, bundle4);
            AbstractC0150k.m320a(m344a, AbstractC0150k.m323d(m336a));
        }
        int i4 = Build.VERSION.SDK_INT;
        m344a.setShowWhen(true);
        AbstractC0150k.m328i(m344a, false);
        AbstractC0150k.m326g(m344a, null);
        AbstractC0150k.m329j(m344a, null);
        AbstractC0150k.m327h(m344a, false);
        AbstractC0151l.m331b(m344a, "service");
        AbstractC0151l.m332c(m344a, 0);
        AbstractC0151l.m335f(m344a, 0);
        AbstractC0151l.m333d(m344a, null);
        AbstractC0151l.m334e(m344a, notification.sound, notification.audioAttributes);
        if (i4 < 28) {
            ArrayList arrayList6 = new ArrayList(arrayList3.size());
            Iterator it2 = arrayList3.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                throw new ClassCastException();
            }
            C2013c c2013c = new C2013c(arrayList5.size() + arrayList6.size());
            c2013c.addAll(arrayList6);
            c2013c.addAll(arrayList5);
            arrayList5 = new ArrayList(c2013c);
        }
        if (!arrayList5.isEmpty()) {
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                AbstractC0151l.m330a(m344a, (String) it3.next());
            }
        }
        if (arrayList4.size() > 0) {
            bundle = new Bundle();
            Bundle bundle5 = bundle.getBundle("android.car.EXTENSIONS");
            if (bundle5 == null) {
                bundle5 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i5 = 0;
            while (i5 < arrayList4.size()) {
                String num = Integer.toString(i5);
                C0149j c0149j2 = (C0149j) arrayList4.get(i5);
                Bundle bundle8 = new Bundle();
                IconCompat iconCompat3 = c0149j2.f619b;
                IconCompat iconCompat4 = c0149j2.f619b;
                if (iconCompat4 != null) {
                    i = iconCompat4.m2172b();
                    arrayList = arrayList4;
                } else {
                    arrayList = arrayList4;
                    i = 0;
                }
                bundle8.putInt("icon", i);
                bundle8.putCharSequence("title", c0149j2.f622e);
                bundle8.putParcelable("actionIntent", c0149j2.f623f);
                Bundle bundle9 = c0149j2.f618a;
                Bundle bundle10 = bundle9 != null ? new Bundle(bundle9) : new Bundle();
                bundle10.putBoolean("android.support.allowGeneratedReplies", c0149j2.f620c);
                bundle8.putBundle("extras", bundle10);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", c0149j2.f621d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(num, bundle8);
                i5++;
                arrayList4 = arrayList;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            bundle.putBundle("android.car.EXTENSIONS", bundle5);
            bundle2.putBundle("android.car.EXTENSIONS", bundle6);
        } else {
            bundle = null;
        }
        int i6 = Build.VERSION.SDK_INT;
        m344a.setExtras(bundle);
        AbstractC0153n.m343e(m344a, null);
        AbstractC0154o.m345b(m344a, 0);
        AbstractC0154o.m348e(m344a, null);
        AbstractC0154o.m349f(m344a, null);
        AbstractC0154o.m350g(m344a, 0L);
        AbstractC0154o.m347d(m344a, 0);
        if (!TextUtils.isEmpty("jarvis_conversation")) {
            m344a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i6 >= 28) {
            Iterator it4 = arrayList3.iterator();
            if (it4.hasNext()) {
                it4.next().getClass();
                throw new ClassCastException();
            }
        }
        if (i6 >= 29) {
            AbstractC0156q.m353a(m344a, true);
            AbstractC0156q.m354b(m344a, null);
        }
        Notification build = m344a.build();
        AbstractC1547i.m3504d("build(...)", build);
        return build;
    }

    /* renamed from: P */
    public final void m3106P() {
        Log.i("JarvisService", "cancelAllActiveTools: Aborting all active and pending tool calls (" + this.f4688k0.size() + " jobs)");
        C0057n c0057n = C0057n.f227a;
        C0057n.m176t();
        this.f4655N = false;
        synchronized (this.f4656O) {
            this.f4657P.clear();
            this.f4658Q = 0;
        }
        this.f4646E = false;
        this.f4651J = 0;
        this.f4662U = false;
        this.f4663V = false;
        this.f4664W = false;
        this.f4665X = GeminiConstants.RELEASE_API_KEY;
        C2151m0 c2151m0 = this.f4666Y;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        this.f4666Y = null;
        Iterator it = this.f4688k0.iterator();
        AbstractC1547i.m3504d("iterator(...)", it);
        while (it.hasNext()) {
            ((InterfaceC2123X) it.next()).mo4431a(null);
        }
        this.f4688k0.clear();
        this.f4690l0 = null;
        this.f4707u = false;
        C0070d c0070d = C0062s.f273a;
        C0062s.m197a();
    }

    /* renamed from: R */
    public final void m3107R() {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                startForeground(41, m3105O(), 130);
                Log.i("JarvisService", "Foreground service demoted from MEDIA_PROJECTION");
            } catch (Exception e) {
                Log.w("JarvisService", "Failed to demote from MEDIA_PROJECTION: " + e.getMessage());
            }
        }
    }

    /* renamed from: S */
    public final void m3108S() {
        Notification m3105O = m3105O();
        int i = Build.VERSION.SDK_INT;
        int i3 = i >= 29 ? 130 : 0;
        if (i >= 29 && ((Boolean) ((C2269v) ((InterfaceC2261n) C0852d.f2749s.m1631p().f2758h.f5726c)).m4750f()).booleanValue()) {
            i3 |= 32;
        }
        if (i < 29) {
            startForeground(41, m3105O);
            return;
        }
        try {
            startForeground(41, m3105O, i3);
            Log.d("JarvisService", "startForeground elevated to types=" + i3);
        } catch (Exception e) {
            Log.w("JarvisService", "startForeground with combined types failed: " + e.getMessage());
            try {
                try {
                    startForeground(41, m3105O, 128);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                startForeground(41, m3105O);
            }
        }
    }

    /* renamed from: T */
    public final void m3109T() {
        C2269v c2269v = f4623F0;
        if (((Boolean) c2269v.m4750f()).booleanValue()) {
            return;
        }
        try {
            Object systemService = getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                AudioFocusRequest audioFocusRequest = this.f4643B0;
                if (audioFocusRequest == null) {
                    audioFocusRequest = null;
                }
                if (audioFocusRequest != null) {
                    audioManager.abandonAudioFocusRequest(audioFocusRequest);
                }
                this.f4643B0 = null;
            }
        } catch (Exception unused) {
        }
        new Thread(new RunnableC0140a(18, (byte[]) AbstractC2403f.f8126b.getValue())).start();
        m3121g0();
        AbstractC2053n.m4307w0(this.f4687k);
        AbstractC2053n.m4307w0(this.f4689l);
        this.f4695o = false;
        this.f4697p = false;
        c2269v.m4751g(Boolean.TRUE);
        this.f4702r0 = System.currentTimeMillis();
        m3122h0();
        C0021e c0021e = AbstractC2103C.f7000a;
        AbstractC2168v.m4514q(this.f4669b, AbstractC2365o.f7814a, null, new C0312s(this, null), 2);
    }

    /* renamed from: U */
    public final void m3110U(AbstractC0730a abstractC0730a, String str) {
        C0437h c0437h;
        if (abstractC0730a instanceof C0095i) {
            m3116b0();
            m3109T();
            return;
        }
        this.f4712w0 = true;
        this.f4714x0 = System.currentTimeMillis();
        if ((abstractC0730a instanceof C0101o) && (c0437h = this.f4681h) != null) {
            c0437h.m1027b();
        }
        Application application = getApplication();
        JarvisApp jarvisApp = application instanceof JarvisApp ? (JarvisApp) application : null;
        if (jarvisApp == null) {
            return;
        }
        AbstractC2168v.m4514q(this.f4669b, null, null, new C0313t(jarvisApp, abstractC0730a, str, null), 3);
    }

    /* renamed from: V */
    public final void m3111V() {
        f4623F0.m4751g(Boolean.FALSE);
        try {
            SpeechService speechService = this.f4694n0;
            if (speechService != null) {
                speechService.stop();
            }
        } catch (Exception e) {
            AbstractC2059a.m4319c("Error stopping Vosk SpeechService: ", e.getMessage(), "JarvisService");
        }
        this.f4694n0 = null;
    }

    /* renamed from: X */
    public final void m3112X() {
        String sb = this.f4687k.toString();
        AbstractC1547i.m3504d("toString(...)", sb);
        String obj = AbstractC2049j.m4303h1(sb).toString();
        Pattern compile = Pattern.compile("\\s+");
        AbstractC1547i.m3504d("compile(...)", compile);
        AbstractC1547i.m3505e("input", obj);
        String replaceAll = compile.matcher(obj).replaceAll(" ");
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        String sb2 = this.f4689l.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        String obj2 = AbstractC2049j.m4303h1(sb2).toString();
        Pattern compile2 = Pattern.compile("\\s+");
        AbstractC1547i.m3504d("compile(...)", compile2);
        AbstractC1547i.m3505e("input", obj2);
        String replaceAll2 = compile2.matcher(obj2).replaceAll(" ");
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll2);
        Application application = getApplication();
        JarvisApp jarvisApp = application instanceof JarvisApp ? (JarvisApp) application : null;
        if (replaceAll2.length() > 0 && jarvisApp != null) {
            jarvisApp.m3008b().m3443l(replaceAll2);
        }
        if (replaceAll.length() > 0 && jarvisApp != null && (!m3114Z().m793p() || !m3114Z().m792o() || this.f4711w)) {
            jarvisApp.m3007a().m593b(replaceAll2.length() == 0 ? "Spoken user query" : replaceAll2, replaceAll);
            C1465o m3008b = jarvisApp.m3008b();
            if (replaceAll2.length() == 0) {
                replaceAll2 = "Spoken user query";
            }
            m3008b.m3436a(replaceAll2, replaceAll);
        }
        AbstractC2053n.m4307w0(this.f4687k);
        AbstractC2053n.m4307w0(this.f4689l);
        f4634Q0.m4751g(GeminiConstants.RELEASE_API_KEY);
        f4635R0.m4751g(GeminiConstants.RELEASE_API_KEY);
        this.f4695o = false;
        this.f4697p = false;
        this.f4699q = 0;
        this.f4701r = 0;
        this.f4712w0 = false;
        this.f4708u0 = GeminiConstants.RELEASE_API_KEY;
        this.f4710v0 = GeminiConstants.RELEASE_API_KEY;
        Application application2 = getApplication();
        JarvisApp jarvisApp2 = application2 instanceof JarvisApp ? (JarvisApp) application2 : null;
        C0373b m3010d = jarvisApp2 != null ? jarvisApp2.m3010d() : null;
        this.f4711w = m3010d == null || !m3010d.m793p() || !m3010d.m792o() || (((System.currentTimeMillis() - this.f4713x) > 30000L ? 1 : ((System.currentTimeMillis() - this.f4713x) == 30000L ? 0 : -1)) < 0);
        this.f4692m0.clear();
        synchronized (this.f4709v) {
            this.f4709v.reset();
        }
    }

    /* renamed from: Y */
    public final void m3113Y() {
        m3121g0();
        m3111V();
        f4623F0.m4751g(Boolean.FALSE);
        m3119e0();
        stopForeground(1);
        stopSelf();
    }

    /* renamed from: Z */
    public final C0373b m3114Z() {
        return (C0373b) this.f4677f.getValue();
    }

    /* renamed from: a0 */
    public final boolean m3115a0() {
        String str = this.f4647F;
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", str, locale, "toLowerCase(...)");
        List list = C0063t.f276f;
        if (AbstractC0415l.m957a0(m244q).f278b && AbstractC2049j.m4276G0(m244q, "instagram", false)) {
            return AbstractC2049j.m4276G0(m244q, "like", false) || AbstractC2049j.m4276G0(m244q, "liked", false) || AbstractC2049j.m4276G0(m244q, "reel", false);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3116b0() {
        boolean moveTaskToBack;
        Application application = getApplication();
        JarvisApp jarvisApp = application instanceof JarvisApp ? (JarvisApp) application : null;
        boolean z2 = false;
        if (jarvisApp != null) {
            Activity activity = jarvisApp.f4594m;
            if (activity != null) {
                try {
                    moveTaskToBack = activity.moveTaskToBack(true);
                } catch (Exception unused) {
                }
                if (moveTaskToBack) {
                    z2 = true;
                }
            }
            moveTaskToBack = false;
            if (moveTaskToBack) {
            }
        }
        if (z2) {
            Log.i("JarvisService", "JARVIS foreground activity moved to back safely");
        } else {
            Log.i("JarvisService", "JARVIS going to background standby; leaving active foreground app intact");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0091 A[Catch: Exception -> 0x009b, TRY_LEAVE, TryCatch #1 {Exception -> 0x009b, blocks: (B:13:0x0062, B:15:0x0068, B:17:0x0074, B:19:0x007c, B:21:0x0091, B:27:0x0083, B:29:0x008d), top: B:12:0x0062 }] */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3117c0() {
        Vibrator vibrator;
        if (((Boolean) f4623F0.m4750f()).booleanValue()) {
            try {
                Object systemService = getSystemService("audio");
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager != null) {
                    AudioFocusRequest build = new AudioFocusRequest.Builder(3).setAudioAttributes(new AudioAttributes.Builder().setUsage(16).setContentType(1).build()).build();
                    this.f4643B0 = build;
                    audioManager.requestAudioFocus(build);
                }
            } catch (Exception e) {
                Log.w("JarvisService", "Failed to request audio duck focus: " + e.getMessage());
            }
            if (Build.VERSION.SDK_INT < 31) {
                Object systemService2 = getSystemService("vibrator");
                if (systemService2 instanceof Vibrator) {
                    vibrator = (Vibrator) systemService2;
                    if (vibrator != null) {
                    }
                    new Thread(new RunnableC0140a(18, (byte[]) AbstractC2403f.f8125a.getValue())).start();
                    m3111V();
                    AbstractC2053n.m4307w0(this.f4687k);
                    AbstractC2053n.m4307w0(this.f4689l);
                    this.f4695o = false;
                    this.f4697p = false;
                    AbstractC2168v.m4514q(this.f4669b, null, null, new C0287I(2, null), 3);
                    m3104N(true);
                }
                vibrator = null;
                if (vibrator != null) {
                }
                new Thread(new RunnableC0140a(18, (byte[]) AbstractC2403f.f8125a.getValue())).start();
                m3111V();
                AbstractC2053n.m4307w0(this.f4687k);
                AbstractC2053n.m4307w0(this.f4689l);
                this.f4695o = false;
                this.f4697p = false;
                AbstractC2168v.m4514q(this.f4669b, null, null, new C0287I(2, null), 3);
                m3104N(true);
            }
            Object systemService3 = getSystemService("vibrator_manager");
            VibratorManager m404g = AbstractC0174a.m415r(systemService3) ? AbstractC0174a.m404g(systemService3) : null;
            if (m404g != null) {
                vibrator = m404g.getDefaultVibrator();
                if (vibrator != null) {
                    vibrator.vibrate(VibrationEffect.createOneShot(40L, -1));
                }
                new Thread(new RunnableC0140a(18, (byte[]) AbstractC2403f.f8125a.getValue())).start();
                m3111V();
                AbstractC2053n.m4307w0(this.f4687k);
                AbstractC2053n.m4307w0(this.f4689l);
                this.f4695o = false;
                this.f4697p = false;
                AbstractC2168v.m4514q(this.f4669b, null, null, new C0287I(2, null), 3);
                m3104N(true);
            }
            vibrator = null;
            if (vibrator != null) {
            }
            new Thread(new RunnableC0140a(18, (byte[]) AbstractC2403f.f8125a.getValue())).start();
            m3111V();
            AbstractC2053n.m4307w0(this.f4687k);
            AbstractC2053n.m4307w0(this.f4689l);
            this.f4695o = false;
            this.f4697p = false;
            AbstractC2168v.m4514q(this.f4669b, null, null, new C0287I(2, null), 3);
            m3104N(true);
        }
    }

    /* renamed from: d0 */
    public final void m3118d0(boolean z2) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f4692m0;
        for (C0298e c0298e = (C0298e) concurrentLinkedQueue.poll(); c0298e != null; c0298e = (C0298e) concurrentLinkedQueue.poll()) {
            String str = c0298e.f1056a;
            String str2 = c0298e.f1057b;
            if (z2) {
                Log.i("JarvisService", AbstractC0087a.m225C("EXECUTING queued tool call '", str2, "' (callId=", str, "): Owner verified."));
                JSONObject jSONObject = c0298e.f1058c;
                this.f4690l0 = AbstractC2168v.m4514q(this.f4669b, AbstractC2103C.f7001b, null, new C0280B(this, str2, str, jSONObject, null), 2);
            } else {
                Log.w("JarvisService", AbstractC0087a.m225C("REJECTED queued tool call '", str2, "' (callId=", str, "): Speaker is NOT verified owner."));
                C0470c c0470c = this.f4683i;
                if (c0470c != null) {
                    JSONObject put = new JSONObject().put("error", "Access denied: Voice does not match owner.");
                    AbstractC1547i.m3504d("put(...)", put);
                    c0470c.m1051h(str, str2, put);
                }
            }
        }
    }

    /* renamed from: e0 */
    public final void m3119e0() {
        PowerManager.WakeLock wakeLock = this.f4698p0;
        if (wakeLock != null) {
            if (!wakeLock.isHeld()) {
                wakeLock = null;
            }
            if (wakeLock != null) {
                wakeLock.release();
            }
        }
        this.f4698p0 = null;
        WifiManager.WifiLock wifiLock = this.f4700q0;
        if (wifiLock != null) {
            if (!wifiLock.isHeld()) {
                wifiLock = null;
            }
            if (wifiLock != null) {
                wifiLock.release();
            }
        }
        this.f4700q0 = null;
    }

    /* renamed from: f0 */
    public final void m3120f0(ConversationState conversationState) {
        C2269v c2269v = f4627J0;
        if (c2269v.m4750f() != conversationState) {
            c2269v.m4751g(conversationState);
            m3122h0();
        }
    }

    /* renamed from: g0 */
    public final void m3121g0() {
        C2151m0 c2151m0 = this.f4685j;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        this.f4685j = null;
        m3106P();
        C0057n.f227a.m189u();
        f4621D0.m4751g(Boolean.FALSE);
        m3112X();
        AbstractC2053n.m4307w0(this.f4687k);
        AbstractC2053n.m4307w0(this.f4689l);
        this.f4717z.clear();
        this.f4695o = false;
        this.f4697p = false;
        C2400c c2400c = this.f4679g;
        if (c2400c != null) {
            c2400c.f8115g.set(false);
            C2151m0 c2151m02 = c2400c.f8114f;
            if (c2151m02 != null) {
                c2151m02.mo4431a(null);
            }
            c2400c.f8114f = null;
            try {
                try {
                    AcousticEchoCanceler acousticEchoCanceler = c2400c.f8111c;
                    if (acousticEchoCanceler != null) {
                        acousticEchoCanceler.release();
                    }
                    NoiseSuppressor noiseSuppressor = c2400c.f8112d;
                    if (noiseSuppressor != null) {
                        noiseSuppressor.release();
                    }
                    AutomaticGainControl automaticGainControl = c2400c.f8113e;
                    if (automaticGainControl != null) {
                        automaticGainControl.release();
                    }
                } catch (Exception e) {
                    Log.e("AudioRecorder", "Error releasing audio effects: " + e.getMessage());
                }
                c2400c.f8111c = null;
                c2400c.f8112d = null;
                c2400c.f8113e = null;
                try {
                    try {
                        AudioRecord audioRecord = c2400c.f8110b;
                        if (audioRecord != null) {
                            if (audioRecord.getState() == 1) {
                                audioRecord.stop();
                            }
                            audioRecord.release();
                        }
                    } catch (Exception e3) {
                        Log.e("AudioRecorder", "Error stopping AudioRecord: " + e3.getMessage());
                    }
                    c2400c.f8110b = null;
                } catch (Throwable th) {
                    c2400c.f8110b = null;
                    throw th;
                }
            } catch (Throwable th2) {
                c2400c.f8111c = null;
                c2400c.f8112d = null;
                c2400c.f8113e = null;
                throw th2;
            }
        }
        this.f4679g = null;
        C0437h c0437h = this.f4681h;
        if (c0437h != null) {
            c0437h.m1027b();
        }
        C0437h c0437h2 = this.f4681h;
        if (c0437h2 != null) {
            ((AtomicBoolean) c0437h2.f1620a).set(false);
            Thread thread = (Thread) c0437h2.f1627h;
            if (thread != null) {
                thread.interrupt();
            }
            c0437h2.f1627h = null;
            ((LinkedBlockingQueue) c0437h2.f1626g).clear();
            synchronized (c0437h2.f1625f) {
                try {
                    try {
                        AudioTrack audioTrack = (AudioTrack) c0437h2.f1624e;
                        if (audioTrack != null) {
                            if (audioTrack.getPlayState() == 3) {
                                audioTrack.stop();
                            }
                            audioTrack.release();
                        }
                    } catch (Exception e4) {
                        Log.e("AudioPlayer", "Error releasing AudioTrack: " + e4.getMessage());
                    }
                    c0437h2.f1624e = null;
                } catch (Throwable th3) {
                    c0437h2.f1624e = null;
                    throw th3;
                }
            }
        }
        this.f4681h = null;
        C0470c c0470c = this.f4683i;
        if (c0470c != null) {
            c0470c.f1743j.set(true);
            C2151m0 c2151m03 = c0470c.f1745l;
            if (c2151m03 != null) {
                c2151m03.mo4431a(null);
            }
            c0470c.f1745l = null;
            C2151m0 c2151m04 = c0470c.f1746m;
            if (c2151m04 != null) {
                c2151m04.mo4431a(null);
            }
            c0470c.f1746m = null;
            c0470c.f1741h.set(false);
            try {
                try {
                    C0607f c0607f = c0470c.f1740g;
                    if (c0607f != null) {
                        c0607f.m1385b(1000, "Client stopped session");
                    }
                } catch (Exception e5) {
                    Log.e("GeminiLiveWebSocket", "Error closing webSocket: " + e5.getMessage());
                }
                c0470c.f1737d.m701d("OFFLINE");
            } finally {
                c0470c.f1740g = null;
            }
        }
        this.f4683i = null;
        m3120f0(ConversationState.IDLE);
        f4629L0.m4751g("READY");
        f4631N0.m4751g(Float.valueOf(0.0f));
        C2402e c2402e = this.f4706t0;
        if (c2402e != null) {
            try {
                if (c2402e.f8120c) {
                    try {
                        c2402e.f8118a.unregisterReceiver(c2402e.f8123f);
                    } catch (Exception unused) {
                    }
                    C2401d c2401d = c2402e.f8124g;
                    if (c2401d != null) {
                        try {
                            c2402e.f8119b.unregisterAudioDeviceCallback(c2401d);
                        } catch (Exception unused2) {
                        }
                    }
                    c2402e.f8120c = false;
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    c2402e.f8119b.clearCommunicationDevice();
                }
                if (c2402e.f8121d) {
                    try {
                        c2402e.f8119b.stopBluetoothSco();
                        c2402e.f8119b.setBluetoothScoOn(false);
                    } catch (Exception unused3) {
                    }
                    c2402e.f8121d = false;
                }
                c2402e.f8119b.setMode(0);
                c2402e.f8119b.setSpeakerphoneOn(true);
                c2402e.f8122e = false;
                Log.i("HeadsetAudioRouter", "HeadsetAudioRouter stopped, audio mode reset to NORMAL (speakerphone active).");
            } catch (Exception e6) {
                AbstractC2059a.m4320d("Error stopping HeadsetAudioRouter: ", e6.getMessage(), "HeadsetAudioRouter", e6);
            }
        }
    }

    /* renamed from: h0 */
    public final void m3122h0() {
        Object systemService = getSystemService("notification");
        AbstractC1547i.m3503c("null cannot be cast to non-null type android.app.NotificationManager", systemService);
        ((NotificationManager) systemService).notify(41, m3105O());
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        f4620C0 = this;
        Object systemService = getSystemService("notification");
        AbstractC1547i.m3503c("null cannot be cast to non-null type android.app.NotificationManager", systemService);
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("jarvis_conversation", "Jarvis", 2));
        try {
            this.f4696o0 = new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() { // from class: H1.b
                @Override // android.speech.tts.TextToSpeech.OnInitListener
                public final void onInit(int i) {
                    if (i != 0) {
                        JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                        return;
                    }
                    JarvisConversationService jarvisConversationService2 = JarvisConversationService.this;
                    TextToSpeech textToSpeech = jarvisConversationService2.f4696o0;
                    if (textToSpeech != null) {
                        textToSpeech.setLanguage(Locale.US);
                    }
                    TextToSpeech textToSpeech2 = jarvisConversationService2.f4696o0;
                    if (textToSpeech2 != null) {
                        textToSpeech2.setOnUtteranceProgressListener(new C0281C(jarvisConversationService2));
                    }
                }
            });
        } catch (Exception e) {
            AbstractC2059a.m4319c("Failed to init TTS: ", e.getMessage(), "JarvisService");
        }
        Context applicationContext = getApplicationContext();
        AbstractC1547i.m3504d("getApplicationContext(...)", applicationContext);
        this.f4706t0 = new C2402e(applicationContext);
        this.f4671c = new C0501c(this);
        C2355e c2355e = this.f4669b;
        C0021e c0021e = AbstractC2103C.f7000a;
        C2204d c2204d = AbstractC2365o.f7814a;
        this.f4673d = AbstractC2168v.m4514q(c2355e, c2204d.f7249g, null, new C0284F(this, null), 2);
        AbstractC2168v.m4514q(this.f4669b, c2204d.f7249g, null, new C0286H(this, null), 2);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        C2151m0 c2151m0 = this.f4673d;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        this.f4673d = null;
        C0501c c0501c = this.f4671c;
        if (c0501c != null) {
            c0501c.m1127f();
        }
        this.f4671c = null;
        m3121g0();
        m3111V();
        try {
            TextToSpeech textToSpeech = this.f4696o0;
            if (textToSpeech != null) {
                textToSpeech.stop();
            }
            TextToSpeech textToSpeech2 = this.f4696o0;
            if (textToSpeech2 != null) {
                textToSpeech2.shutdown();
            }
        } catch (Exception unused) {
        }
        this.f4696o0 = null;
        try {
            SpeechService speechService = this.f4694n0;
            if (speechService != null) {
                speechService.stop();
            }
        } catch (Exception unused2) {
        }
        this.f4694n0 = null;
        m3119e0();
        C2355e c2355e = this.f4669b;
        InterfaceC2123X interfaceC2123X = (InterfaceC2123X) c2355e.f7788b.get(C2162s.f7083c);
        if (interfaceC2123X == null) {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + c2355e).toString());
        }
        interfaceC2123X.mo4431a(null);
        if (f4620C0 == this) {
            f4620C0 = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i3) {
        m3108S();
        m3103J();
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int hashCode = action.hashCode();
            if (hashCode != -2098653126) {
                if (hashCode != -837779028) {
                    if (hashCode == -760631536 && action.equals("com.jarvis.assistant.STOP_ALL")) {
                        m3113Y();
                        return 2;
                    }
                } else if (action.equals("com.jarvis.assistant.START_CONVERSATION")) {
                    new Thread(new RunnableC0140a(18, (byte[]) AbstractC2403f.f8125a.getValue())).start();
                    m3104N(false);
                    return 1;
                }
            } else if (action.equals("com.jarvis.assistant.ENTER_STANDBY")) {
                m3109T();
                return 1;
            }
        }
        if (((Boolean) f4621D0.m4750f()).booleanValue() || ((Boolean) f4623F0.m4750f()).booleanValue()) {
            return 1;
        }
        m3109T();
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        Log.i("JarvisService", "onTaskRemoved: App removed from recents. Keeping service alive in foreground.");
        m3103J();
        m3108S();
        m3122h0();
        if (((Boolean) f4621D0.m4750f()).booleanValue() || ((Boolean) f4623F0.m4750f()).booleanValue()) {
            return;
        }
        m3109T();
    }
}
