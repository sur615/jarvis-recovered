package p018E1;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p014D1.C0167f;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p085X1.C0908d;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0942v;
import p088Y1.C0938r;
import p092a.AbstractC0979a;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p160r2.C2002f;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p163s2.C2044e;
import p163s2.C2047h;
import p163s2.EnumC2048i;
import p164t.AbstractC2059a;
import p167t2.AbstractC2168v;

/* renamed from: E1.e */
/* loaded from: classes.dex */
public final class C0194e {

    /* renamed from: f */
    public static final Object f702f = AbstractC0942v.m1939v0(new C0908d("instagram", "com.instagram.android"), new C0908d("insta", "com.instagram.android"), new C0908d("whatsapp", "com.whatsapp"), new C0908d("whats app", "com.whatsapp"), new C0908d("facebook", "com.facebook.katana"), new C0908d("fb", "com.facebook.katana"), new C0908d("messenger", "com.facebook.orca"), new C0908d("fb messenger", "com.facebook.orca"), new C0908d("twitter", "com.twitter.android"), new C0908d("x", "com.twitter.android"), new C0908d("snapchat", "com.snapchat.android"), new C0908d("snap", "com.snapchat.android"), new C0908d("telegram", "org.telegram.messenger"), new C0908d("tg", "org.telegram.messenger"), new C0908d("linkedin", "com.linkedin.android"), new C0908d("pinterest", "com.pinterest"), new C0908d("reddit", "com.reddit.frontpage"), new C0908d("threads", "com.instagram.barcelona"), new C0908d("chatgpt", "com.openai.chatgpt"), new C0908d("chat gpt", "com.openai.chatgpt"), new C0908d("openai", "com.openai.chatgpt"), new C0908d("gemini", "com.google.android.apps.bard"), new C0908d("google gemini", "com.google.android.apps.bard"), new C0908d("bard", "com.google.android.apps.bard"), new C0908d("canva", "com.canva.editor"), new C0908d("copilot", "com.microsoft.copilot"), new C0908d("perplexity", "ai.perplexity.app.android"), new C0908d("chrome", "com.android.chrome"), new C0908d("google chrome", "com.android.chrome"), new C0908d("browser", "com.android.chrome"), new C0908d("gmail", "com.google.android.gm"), new C0908d("mail", "com.google.android.gm"), new C0908d("email", "com.google.android.gm"), new C0908d("google maps", "com.google.android.apps.maps"), new C0908d("maps", "com.google.android.apps.maps"), new C0908d("map", "com.google.android.apps.maps"), new C0908d("google pay", "com.google.android.apps.nbu.paisa.user"), new C0908d("google pe", "com.google.android.apps.nbu.paisa.user"), new C0908d("gpay", "com.google.android.apps.nbu.paisa.user"), new C0908d("g pay", "com.google.android.apps.nbu.paisa.user"), new C0908d("gpe", "com.google.android.apps.nbu.paisa.user"), new C0908d("gp", "com.google.android.apps.nbu.paisa.user"), new C0908d("google play", "com.google.android.apps.nbu.paisa.user"), new C0908d("pay", "com.google.android.apps.nbu.paisa.user"), new C0908d("youtube", "com.google.android.youtube"), new C0908d("yt", "com.google.android.youtube"), new C0908d("youtube music", "com.google.android.apps.youtube.music"), new C0908d("yt music", "com.google.android.apps.youtube.music"), new C0908d("google photos", "com.google.android.apps.photos"), new C0908d("photos", "com.google.android.apps.photos"), new C0908d("google drive", "com.google.android.apps.docs"), new C0908d("drive", "com.google.android.apps.docs"), new C0908d("google docs", "com.google.android.apps.docs.editors.docs"), new C0908d("docs", "com.google.android.apps.docs.editors.docs"), new C0908d("google sheets", "com.google.android.apps.docs.editors.sheets"), new C0908d("sheets", "com.google.android.apps.docs.editors.sheets"), new C0908d("google slides", "com.google.android.apps.docs.editors.slides"), new C0908d("slides", "com.google.android.apps.docs.editors.slides"), new C0908d("google translate", "com.google.android.apps.translate"), new C0908d("translate", "com.google.android.apps.translate"), new C0908d("google meet", "com.google.android.apps.tachyon"), new C0908d("meet", "com.google.android.apps.tachyon"), new C0908d("google lens", "com.google.ar.lens"), new C0908d("lens", "com.google.ar.lens"), new C0908d("google calendar", "com.google.android.calendar"), new C0908d("calendar", "com.google.android.calendar"), new C0908d("google keep", "com.google.android.keep"), new C0908d("keep", "com.google.android.keep"), new C0908d("notes", "com.google.android.keep"), new C0908d("google assistant", "com.google.android.apps.googleassistant"), new C0908d("assistant", "com.google.android.apps.googleassistant"), new C0908d("playstore", "com.android.vending"), new C0908d("play store", "com.android.vending"), new C0908d("google play store", "com.android.vending"), new C0908d("app store", "com.android.vending"), new C0908d("spotify", "com.spotify.music"), new C0908d("netflix", "com.netflix.mediaclient"), new C0908d("amazon prime", "com.amazon.avod.thirdpartyclient"), new C0908d("prime video", "com.amazon.avod.thirdpartyclient"), new C0908d("prime", "com.amazon.avod.thirdpartyclient"), new C0908d("hotstar", "in.startv.hotstar"), new C0908d("disney hotstar", "in.startv.hotstar"), new C0908d("jio cinema", "com.jio.media.ondemand"), new C0908d("jiocinema", "com.jio.media.ondemand"), new C0908d("zee5", "com.graymatrix.did"), new C0908d("sony liv", "com.sonyliv"), new C0908d("phonepe", "com.phonepe.app"), new C0908d("phone pe", "com.phonepe.app"), new C0908d("paytm", "net.one97.paytm"), new C0908d("amazon", "in.amazon.mShop.android.shopping"), new C0908d("amazon shopping", "in.amazon.mShop.android.shopping"), new C0908d("flipkart", "com.flipkart.android"), new C0908d("cred", "com.dreamplug.androidapp"), new C0908d("myntra", "com.myntra.android"), new C0908d("calculator", "com.google.android.calculator"), new C0908d("calc", "com.google.android.calculator"), new C0908d("clock", "com.google.android.deskclock"), new C0908d("alarm", "com.google.android.deskclock"), new C0908d("timer", "com.google.android.deskclock"), new C0908d("files", "com.google.android.apps.nbu.files"), new C0908d("file manager", "com.google.android.apps.nbu.files"), new C0908d("contacts", "com.google.android.contacts"), new C0908d("dialer", "com.google.android.dialer"), new C0908d("phone", "com.google.android.dialer"), new C0908d("zoom", "us.zoom.videomeetings"), new C0908d("teams", "com.microsoft.teams"), new C0908d("microsoft teams", "com.microsoft.teams"), new C0908d("skype", "com.skype.raider"), new C0908d("signal", "org.thoughtcrime.securesms"), new C0908d("pubg", "com.pubg.imobile"), new C0908d("bgmi", "com.pubg.imobile"), new C0908d("free fire", "com.dts.freefireth"), new C0908d("call of duty", "com.activision.callofduty.shooter"), new C0908d("cod", "com.activision.callofduty.shooter"), new C0908d("uber", "com.ubercab"), new C0908d("ola", "com.olacabs.customer"), new C0908d("swiggy", "in.swiggy.android"), new C0908d("zomato", "com.application.zomato"), new C0908d("weather", "com.google.android.apps.weather"));

    /* renamed from: a */
    public final JarvisApp f703a;

    /* renamed from: b */
    public final C0167f f704b;

    /* renamed from: c */
    public final AudioManager f705c;

    /* renamed from: d */
    public final CameraManager f706d;

    /* renamed from: e */
    public volatile boolean f707e;

    public C0194e(JarvisApp jarvisApp, C0167f c0167f) {
        this.f703a = jarvisApp;
        this.f704b = c0167f;
        Object systemService = jarvisApp.getSystemService("audio");
        AbstractC1547i.m3503c("null cannot be cast to non-null type android.media.AudioManager", systemService);
        this.f705c = (AudioManager) systemService;
        Object systemService2 = jarvisApp.getSystemService("camera");
        AbstractC1547i.m3503c("null cannot be cast to non-null type android.hardware.camera2.CameraManager", systemService2);
        CameraManager cameraManager = (CameraManager) systemService2;
        this.f706d = cameraManager;
        try {
            cameraManager.registerTorchCallback(new C0191b(this), new Handler(Looper.getMainLooper()));
        } catch (Exception e) {
            AbstractC2059a.m4319c("Error registering torch callback: ", e.getMessage(), "PhoneControlManager");
        }
    }

    /* renamed from: c */
    public static ArrayList m440c(String str) {
        AbstractC1547i.m3505e("input", str);
        ArrayList arrayList = new ArrayList();
        EnumC2048i[] enumC2048iArr = EnumC2048i.f6873b;
        C2002f c2002f = new C2002f(C2047h.m4275a(new C2047h("https?://[^\\s,\"'<>]+", 0), str));
        while (c2002f.hasNext()) {
            String group = ((C2044e) c2002f.next()).f6865a.group();
            AbstractC1547i.m3504d("group(...)", group);
            String m4304i1 = AbstractC2049j.m4304i1(group, '.', ',', ';', '!', '?', ')');
            if (m4304i1.length() > 0 && !arrayList.contains(m4304i1)) {
                arrayList.add(m4304i1);
            }
        }
        EnumC2048i[] enumC2048iArr2 = EnumC2048i.f6873b;
        C2002f c2002f2 = new C2002f(C2047h.m4275a(new C2047h("\\b(?:www\\.)?([a-zA-Z0-9-]+\\.)+(com|in|org|net|io|co|dev|app|ai|gov|edu|me|tech|info|online|xyz|site|store|cc|tv|uk|us|ca|de|fr|jp|cn|biz)(/[^\\s,\"'<>]*)?\\b", 0), str));
        while (c2002f2.hasNext()) {
            String group2 = ((C2044e) c2002f2.next()).f6865a.group();
            AbstractC1547i.m3504d("group(...)", group2);
            String m4304i12 = AbstractC2049j.m4304i1(group2, '.', ',', ';', '!', '?', ')');
            String concat = (AbstractC2057r.m4312D0(m4304i12, "http://", true) || AbstractC2057r.m4312D0(m4304i12, "https://", true)) ? m4304i12 : "https://".concat(m4304i12);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (!AbstractC2057r.m4316z0(str2, concat) && !AbstractC2049j.m4276G0(str2, m4304i12, true)) {
                    }
                }
            }
            arrayList.add(concat);
        }
        return arrayList;
    }

    /* renamed from: h */
    public static String m441h(String str) {
        String obj = AbstractC2049j.m4303h1(str).toString();
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", obj, locale, "toLowerCase(...)");
        Iterator it = AbstractC0930j.m1931g0("open website", "open site", "visit website", "visit site", "open url", "navigate to", "visit", "open").iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (AbstractC2057r.m4312D0(m244q, str2, false)) {
                String substring = obj.substring(str2.length());
                AbstractC1547i.m3504d("substring(...)", substring);
                String obj2 = AbstractC2049j.m4303h1(substring).toString();
                if (obj2.length() > 0) {
                    obj = obj2;
                    break;
                }
            }
        }
        if (AbstractC2057r.m4312D0(obj, "http://", true) || AbstractC2057r.m4312D0(obj, "https://", true)) {
            return obj;
        }
        Locale locale2 = Locale.ROOT;
        String m244q2 = AbstractC0087a.m244q(locale2, "ROOT", obj, locale2, "toLowerCase(...)");
        if (AbstractC2049j.m4276G0(m244q2, "google flow", false) || AbstractC2049j.m4276G0(m244q2, "flow website", false) || m244q2.equals("flow") || AbstractC2049j.m4276G0(m244q2, "flow ai", false)) {
            return "https://flow.google.com";
        }
        if (AbstractC2049j.m4276G0(m244q2, "chatgpt.com", false) || AbstractC2049j.m4276G0(m244q2, "chatgpt website", false) || AbstractC2049j.m4276G0(m244q2, "chatgpt site", false)) {
            return "https://chatgpt.com";
        }
        if (AbstractC2049j.m4276G0(m244q2, "canva.com", false) || AbstractC2049j.m4276G0(m244q2, "canva website", false) || AbstractC2049j.m4276G0(m244q2, "canva site", false)) {
            return "https://www.canva.com";
        }
        if (AbstractC2049j.m4276G0(m244q2, "gemini.google", false) || AbstractC2049j.m4276G0(m244q2, "gemini website", false) || AbstractC2049j.m4276G0(m244q2, "gemini site", false)) {
            return "https://gemini.google.com";
        }
        if (AbstractC2049j.m4276G0(m244q2, "runway", false)) {
            return "https://runwayml.com";
        }
        if (AbstractC2049j.m4276G0(m244q2, "pika", false)) {
            return "https://pika.art";
        }
        if (AbstractC2049j.m4276G0(m244q2, "luma", false)) {
            return "https://lumalabs.ai";
        }
        if (AbstractC2049j.m4276G0(m244q2, "midjourney", false)) {
            return "https://www.midjourney.com";
        }
        if (AbstractC2049j.m4276G0(m244q2, "kling", false)) {
            return "https://klingai.com";
        }
        if (AbstractC0087a.m224B("^([a-zA-Z0-9-]+\\.)+(com|in|org|net|io|co|dev|app|ai|gov|edu|me|tech|info|online|xyz|site|store|cc|tv|uk|us|ca|de|fr|jp|cn|biz)(/.*)?$", "compile(...)", m244q2)) {
            return "https://".concat(obj);
        }
        if (AbstractC2057r.m4312D0(m244q2, "www.", false) || (AbstractC2049j.m4276G0(m244q2, ".", false) && !AbstractC2049j.m4276G0(m244q2, " ", false) && AbstractC2049j.m4284O0(m244q2, ".", 0, false, 6) < m244q2.length() - 2)) {
            return "https://".concat(obj);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m442a(boolean z2) {
        int i;
        int m2028O;
        float f3;
        JarvisApp jarvisApp = this.f703a;
        if (!Settings.System.canWrite(jarvisApp)) {
            return "Please grant System Settings permission to allow brightness adjustment.";
        }
        try {
            Settings.System.putInt(jarvisApp.getContentResolver(), "screen_brightness_mode", 0);
        } catch (Exception unused) {
        }
        try {
            try {
                f3 = Settings.System.getFloat(jarvisApp.getContentResolver(), "screen_brightness_float") * 100;
            } catch (Exception unused2) {
                i = Settings.System.getInt(jarvisApp.getContentResolver(), "screen_brightness");
                m2028O = AbstractC0979a.m2028O((i / 255.0d) * 100);
                return m449j(m2028O + (z2 ? 20 : -20));
            }
        } catch (Exception unused3) {
            i = 128;
            m2028O = AbstractC0979a.m2028O((i / 255.0d) * 100);
            return m449j(m2028O + (z2 ? 20 : -20));
        }
        if (Float.isNaN(f3)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        m2028O = Math.round(f3);
        return m449j(m2028O + (z2 ? 20 : -20));
    }

    /* renamed from: b */
    public final String m443b(boolean z2) {
        StringBuilder sb;
        AudioManager audioManager = this.f705c;
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int streamVolume = audioManager.getStreamVolume(3);
        int max = Math.max(1, AbstractC0979a.m2028O(streamMaxVolume * 0.15d));
        int m2050m = AbstractC0979a.m2050m(z2 ? streamVolume + max : streamVolume - max, 0, streamMaxVolume);
        try {
            audioManager.setStreamVolume(3, m2050m, 5);
            float f3 = (m2050m / streamMaxVolume) * 100;
            if (Float.isNaN(f3)) {
                throw new IllegalArgumentException("Cannot round NaN value.");
            }
            int round = Math.round(f3);
            if (z2) {
                sb = new StringBuilder("Volume increased to ");
                sb.append(round);
                sb.append(" percent.");
            } else {
                sb = new StringBuilder("Volume decreased to ");
                sb.append(round);
                sb.append(" percent.");
            }
            return sb.toString();
        } catch (Exception e) {
            AbstractC2059a.m4320d("Error adjusting volume: ", e.getMessage(), "PhoneControlManager", e);
            return "Failed to adjust volume.";
        }
    }

    /* renamed from: d */
    public final String m444d() {
        CameraManager cameraManager = this.f706d;
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            AbstractC1547i.m3504d("getCameraIdList(...)", cameraIdList);
            for (String str : cameraIdList) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                AbstractC1547i.m3504d("getCameraCharacteristics(...)", cameraCharacteristics);
                boolean m3501a = AbstractC1547i.m3501a(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE);
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                if (m3501a && num != null && num.intValue() == 1) {
                    return str;
                }
            }
            for (String str2 : cameraIdList) {
                CameraCharacteristics cameraCharacteristics2 = cameraManager.getCameraCharacteristics(str2);
                AbstractC1547i.m3504d("getCameraCharacteristics(...)", cameraCharacteristics2);
                if (AbstractC1547i.m3501a(cameraCharacteristics2.get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                    return str2;
                }
            }
            Log.w("PhoneControlManager", "No camera with FLASH_INFO_AVAILABLE == true found in: " + AbstractC0928h.m1907c0(cameraIdList));
            return null;
        } catch (Exception e) {
            AbstractC2059a.m4320d("findTorchCameraId failed: ", e.getMessage(), "PhoneControlManager", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m445e(List list, AbstractC1379c abstractC1379c) {
        C0192c c0192c;
        Object obj;
        int i;
        if (abstractC1379c instanceof C0192c) {
            c0192c = (C0192c) abstractC1379c;
            int i3 = c0192c.f693e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0192c.f693e = i3 - Integer.MIN_VALUE;
                obj = c0192c.f691c;
                Object obj2 = EnumC1187a.f4024b;
                i = c0192c.f693e;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    if (list.isEmpty()) {
                        return "No websites specified to open.";
                    }
                    c0192c.f690b = list;
                    c0192c.f693e = 1;
                    obj = m447g(list, c0192c);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = c0192c.f690b;
                    AbstractC0730a.m1569P(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return "Could not open specified websites.";
                }
                if (list.size() != 1) {
                    return AbstractC0087a.m238k(list.size(), "Opening ", " websites in separate tabs.");
                }
                Object obj3 = AbstractC0190a.f688a;
                return AbstractC0087a.m241n("Opening ", AbstractC0190a.m439d((String) AbstractC0929i.m1918p0(list)), " in browser.");
            }
        }
        c0192c = new C0192c(this, abstractC1379c);
        obj = c0192c.f691c;
        Object obj22 = EnumC1187a.f4024b;
        i = c0192c.f693e;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* renamed from: f */
    public final String m446f(String str) {
        AbstractC1547i.m3505e("rawUrl", str);
        String m439d = AbstractC0190a.m439d(str);
        Uri parse = Uri.parse(m439d);
        Intent intent = new Intent("android.intent.action.VIEW", parse);
        intent.setPackage("com.android.chrome");
        intent.addFlags(805306368);
        JarvisApp jarvisApp = this.f703a;
        intent.putExtra("com.android.browser.application_id", jarvisApp.getPackageName());
        intent.putExtra("com.android.browser.application_id", jarvisApp.getPackageName());
        if (AbstractC0415l.m937G0(jarvisApp, intent)) {
            return AbstractC0087a.m241n("Opening ", m439d, " in Chrome.");
        }
        Intent intent2 = new Intent("android.intent.action.VIEW", parse);
        intent2.addFlags(805306368);
        intent2.putExtra("com.android.browser.application_id", jarvisApp.getPackageName());
        return AbstractC0415l.m937G0(jarvisApp, intent2) ? AbstractC0087a.m241n("Opening ", m439d, ".") : AbstractC0087a.m241n("Could not open ", str, ".");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:
    
        if (p040K2.AbstractC0415l.m937G0(r15, r5) != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ed -> B:10:0x00ee). Please report as a decompilation issue!!! */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m447g(List list, AbstractC1379c abstractC1379c) {
        C0193d c0193d;
        C0194e c0194e;
        int i;
        Iterator it;
        C0194e c0194e2;
        int i3;
        int i4;
        List list2;
        if (abstractC1379c instanceof C0193d) {
            c0193d = (C0193d) abstractC1379c;
            int i5 = c0193d.f701i;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c0193d.f701i = i5 - Integer.MIN_VALUE;
                c0194e = this;
                Object obj = c0193d.f699g;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c0193d.f701i;
                boolean z2 = true;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    if (list.isEmpty()) {
                        return Boolean.FALSE;
                    }
                    System.currentTimeMillis();
                    it = list.iterator();
                    c0194e2 = c0194e;
                    i3 = 0;
                    i4 = 0;
                    list2 = list;
                    while (it.hasNext()) {
                    }
                    return Boolean.valueOf(i3 == 0 ? z2 : false);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = c0193d.f698f;
                int i7 = c0193d.f697e;
                it = c0193d.f696d;
                List list3 = c0193d.f695c;
                c0194e2 = c0193d.f694b;
                AbstractC0730a.m1569P(obj);
                boolean z3 = true;
                list2 = list3;
                i4 = i6;
                i3 = i7;
                z2 = z3;
                while (it.hasNext()) {
                    int i8 = i4 + 1;
                    String str = (String) it.next();
                    if (!AbstractC2057r.m4312D0(str, "http://", z2) && !AbstractC2057r.m4312D0(str, "https://", z2)) {
                        str = "https://".concat(str);
                    }
                    Uri parse = Uri.parse(str);
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setPackage("com.android.chrome");
                    intent.addFlags(805306368);
                    intent.putExtra("com.android.browser.application_id", c0194e2.f703a.getPackageName());
                    JarvisApp jarvisApp = c0194e2.f703a;
                    intent.putExtra("com.android.browser.application_id", jarvisApp.getPackageName());
                    if (!AbstractC0415l.m937G0(jarvisApp, intent)) {
                        Intent intent2 = new Intent("android.intent.action.VIEW", parse);
                        intent2.addFlags(805306368);
                        intent2.putExtra("com.android.browser.application_id", jarvisApp.getPackageName());
                    }
                    i3 = 1;
                    z3 = true;
                    if (list2.size() <= 1 || i4 >= list2.size() - 1) {
                        z2 = true;
                        i4 = i8;
                    } else {
                        c0193d.f694b = c0194e2;
                        c0193d.f695c = list2;
                        c0193d.f696d = it;
                        c0193d.f697e = i3;
                        c0193d.f698f = i8;
                        c0193d.f701i = 1;
                        if (AbstractC2168v.m4504g(400L, c0193d) == enumC1187a) {
                            return enumC1187a;
                        }
                        i4 = i8;
                        z2 = z3;
                        while (it.hasNext()) {
                        }
                    }
                }
                return Boolean.valueOf(i3 == 0 ? z2 : false);
            }
        }
        c0194e = this;
        c0193d = new C0193d(c0194e, abstractC1379c);
        Object obj2 = c0193d.f699g;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0193d.f701i;
        boolean z22 = true;
        if (i != 0) {
        }
    }

    /* renamed from: i */
    public final String m448i(String str) {
        List<ResolveInfo> list;
        String str2;
        Iterator it;
        String str3;
        float length;
        int i;
        PackageManager packageManager = this.f703a.getPackageManager();
        Locale locale = Locale.ROOT;
        AbstractC1547i.m3504d("ROOT", locale);
        String lowerCase = str.toLowerCase(locale);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        String obj = AbstractC2049j.m4303h1(lowerCase).toString();
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        try {
            list = packageManager.queryIntentActivities(intent, 0);
        } catch (Exception unused) {
            list = C0938r.f3124b;
        }
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : list) {
            String obj2 = resolveInfo.loadLabel(packageManager).toString();
            Locale locale2 = Locale.ROOT;
            AbstractC1547i.m3504d("ROOT", locale2);
            String lowerCase2 = obj2.toLowerCase(locale2);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
            arrayList.add(new C0908d(AbstractC2049j.m4303h1(lowerCase2).toString(), resolveInfo.activityInfo.packageName));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C0908d c0908d = (C0908d) it2.next();
            String str4 = (String) c0908d.f3059b;
            String str5 = (String) c0908d.f3060c;
            if (AbstractC1547i.m3501a(str4, obj)) {
                return str5;
            }
        }
        Pattern compile = Pattern.compile("[\\s._-]+");
        AbstractC1547i.m3504d("compile(...)", compile);
        AbstractC1547i.m3505e("input", obj);
        String replaceAll = compile.matcher(obj).replaceAll(GeminiConstants.RELEASE_API_KEY);
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C0908d c0908d2 = (C0908d) it3.next();
            String str6 = (String) c0908d2.f3059b;
            String str7 = (String) c0908d2.f3060c;
            Pattern compile2 = Pattern.compile("[\\s._-]+");
            AbstractC1547i.m3504d("compile(...)", compile2);
            AbstractC1547i.m3505e("input", str6);
            String replaceAll2 = compile2.matcher(str6).replaceAll(GeminiConstants.RELEASE_API_KEY);
            AbstractC1547i.m3504d("replaceAll(...)", replaceAll2);
            if (replaceAll2.equals(replaceAll)) {
                return str7;
            }
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            C0908d c0908d3 = (C0908d) it4.next();
            String str8 = (String) c0908d3.f3059b;
            String str9 = (String) c0908d3.f3060c;
            if (AbstractC2049j.m4276G0(str8, obj, false) || AbstractC2049j.m4276G0(obj, str8, false)) {
                return str9;
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            C0908d c0908d4 = (C0908d) it5.next();
            String str10 = (String) c0908d4.f3059b;
            String str11 = (String) c0908d4.f3060c;
            List<String> m4297b1 = AbstractC2049j.m4297b1(str10, new String[]{" ", ".", "_", "-"});
            if (!m4297b1.isEmpty()) {
                for (String str12 : m4297b1) {
                    if (AbstractC2057r.m4312D0(str12, obj, false) || AbstractC2057r.m4312D0(obj, str12, false)) {
                        return str11;
                    }
                }
            }
        }
        Iterator it6 = arrayList.iterator();
        float f3 = 0.65f;
        String str13 = null;
        while (it6.hasNext()) {
            C0908d c0908d5 = (C0908d) it6.next();
            String str14 = (String) c0908d5.f3059b;
            String str15 = (String) c0908d5.f3060c;
            String str16 = obj.length() > str14.length() ? obj : str14;
            if (obj.length() <= str14.length()) {
                str14 = obj;
            }
            if (str16.length() == 0) {
                str2 = obj;
                it = it6;
                str3 = str15;
                length = 1.0f;
            } else {
                int i3 = 1;
                int length2 = str16.length() + 1;
                int[] iArr = new int[length2];
                for (int i4 = 0; i4 < length2; i4++) {
                    iArr[i4] = i4;
                }
                int length3 = str16.length() + 1;
                int[] iArr2 = new int[length3];
                for (int i5 = 0; i5 < length3; i5++) {
                    iArr2[i5] = 0;
                }
                char c3 = 0;
                int length4 = str14.length();
                if (1 <= length4) {
                    int i6 = 1;
                    while (true) {
                        int[] iArr3 = iArr2;
                        iArr2 = iArr;
                        iArr = iArr3;
                        iArr[c3] = i6;
                        int length5 = str16.length();
                        if (i3 <= length5) {
                            while (true) {
                                it = it6;
                                int i7 = i3 - 1;
                                str3 = str15;
                                str2 = obj;
                                i = 1;
                                iArr[i3] = Math.min(Math.min(iArr2[i3] + 1, iArr[i7] + 1), iArr2[i7] + (str16.charAt(i7) == str14.charAt(i6 + (-1)) ? 0 : 1));
                                if (i3 == length5) {
                                    break;
                                }
                                i3++;
                                it6 = it;
                                str15 = str3;
                                obj = str2;
                            }
                        } else {
                            str2 = obj;
                            it = it6;
                            str3 = str15;
                            i = i3;
                        }
                        if (i6 == length4) {
                            break;
                        }
                        i6++;
                        i3 = i;
                        it6 = it;
                        str15 = str3;
                        obj = str2;
                        c3 = 0;
                    }
                } else {
                    str2 = obj;
                    it = it6;
                    str3 = str15;
                }
                length = (str16.length() - iArr[str16.length()]) / str16.length();
            }
            if (length > f3) {
                f3 = length;
                it6 = it;
                str13 = str3;
                obj = str2;
            } else {
                it6 = it;
                obj = str2;
            }
        }
        String str17 = obj;
        if (str13 != null) {
            return str13;
        }
        try {
            List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(128);
            AbstractC1547i.m3504d("getInstalledApplications(...)", installedApplications);
            for (ApplicationInfo applicationInfo : installedApplications) {
                String obj3 = packageManager.getApplicationLabel(applicationInfo).toString();
                Locale locale3 = Locale.ROOT;
                AbstractC1547i.m3504d("ROOT", locale3);
                String lowerCase3 = obj3.toLowerCase(locale3);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
                String obj4 = AbstractC2049j.m4303h1(lowerCase3).toString();
                String str18 = str17;
                if (!AbstractC2049j.m4276G0(obj4, str18, false) && !AbstractC2049j.m4276G0(str18, obj4, false)) {
                    str17 = str18;
                }
                if (packageManager.getLaunchIntentForPackage(applicationInfo.packageName) != null) {
                    return applicationInfo.packageName;
                }
                str17 = str18;
            }
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: j */
    public final String m449j(int i) {
        int m2050m = AbstractC0979a.m2050m(i, 0, 100);
        JarvisApp jarvisApp = this.f703a;
        if (!Settings.System.canWrite(jarvisApp)) {
            Log.w("PhoneControlManager", "WRITE_SETTINGS permission is required for system brightness");
            try {
                Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                intent.setData(Uri.parse("package:" + jarvisApp.getPackageName()));
                intent.addFlags(268435456);
                AbstractC0415l.m937G0(jarvisApp, intent);
                return "Please grant System Settings permission in Settings to allow brightness control.";
            } catch (Exception unused) {
                return "Please grant System Settings permission in Settings to allow brightness control.";
            }
        }
        try {
            Settings.System.putInt(jarvisApp.getContentResolver(), "screen_brightness_mode", 0);
            float f3 = m2050m / 100.0f;
            try {
                Settings.System.putFloat(jarvisApp.getContentResolver(), "screen_brightness_float", f3);
            } catch (Exception e) {
                Log.d("PhoneControlManager", "screen_brightness_float not supported: " + e.getMessage());
            }
            int m2050m2 = AbstractC0979a.m2050m(AbstractC0979a.m2028O((m2050m / 100.0d) * 255), 1, 255);
            Settings.System.putInt(jarvisApp.getContentResolver(), "screen_brightness", m2050m2);
            Log.i("PhoneControlManager", "Brightness set to " + m2050m + "% (float=" + f3 + ", raw=" + m2050m2 + ", mode=MANUAL)");
            return "Screen brightness set to " + m2050m + " percent.";
        } catch (Exception e3) {
            AbstractC2059a.m4320d("Failed to set brightness: ", e3.getMessage(), "PhoneControlManager", e3);
            return "Failed to change brightness.";
        }
    }

    /* renamed from: k */
    public final String m450k(boolean z2) {
        try {
            String m444d = m444d();
            if (m444d == null) {
                return "No flashlight hardware detected on this device.";
            }
            this.f706d.setTorchMode(m444d, z2);
            this.f707e = z2;
            return z2 ? "Flashlight turned on." : "Flashlight turned off.";
        } catch (Exception e) {
            AbstractC2059a.m4320d("Error setting torch mode: ", e.getMessage(), "PhoneControlManager", e);
            return "Unable to access the flashlight.";
        }
    }

    /* renamed from: l */
    public final String m451l(int i) {
        int m2050m = AbstractC0979a.m2050m(i, 0, 100);
        AudioManager audioManager = this.f705c;
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        try {
            audioManager.setStreamVolume(3, AbstractC0979a.m2050m(AbstractC0979a.m2028O((m2050m / 100.0d) * streamMaxVolume), 0, streamMaxVolume), 5);
            if (m2050m == 0) {
                try {
                    audioManager.setStreamVolume(5, 0, 0);
                } catch (Exception unused) {
                }
            }
            if (m2050m == 0) {
                return "Media volume muted.";
            }
            return "Volume set to " + m2050m + " percent.";
        } catch (Exception e) {
            AbstractC2059a.m4320d("Failed to set volume: ", e.getMessage(), "PhoneControlManager", e);
            return "Could not change volume.";
        }
    }
}
