package p010C1;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p002A1.RunnableC0006c;
import p004B.C0040j;
import p006B1.C0044a;
import p014D1.C0162a;
import p014D1.C0163b;
import p014D1.C0164c;
import p014D1.C0165d;
import p014D1.C0166e;
import p014D1.C0167f;
import p018E1.C0194e;
import p022F1.C0221a;
import p026G1.C0245f;
import p026G1.C0246g;
import p026G1.C0247h;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0906b;
import p085X1.C0914j;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0931k;
import p092a.AbstractC0979a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p122h1.C1465o;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p163s2.C2043d;
import p163s2.C2044e;
import p163s2.EnumC2048i;
import p164t.AbstractC2059a;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: C1.b */
/* loaded from: classes.dex */
public final class C0088b extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f356b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC0730a f357c;

    /* renamed from: d */
    public final /* synthetic */ C0040j f358d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0088b(AbstractC0730a abstractC0730a, C0040j c0040j, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f357c = abstractC0730a;
        this.f358d = c0040j;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0088b(this.f357c, this.f358d, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0088b) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x02d0, code lost:
    
        if (r3.getPackageManager().getPackageInfo("com.google.android.apps.nbu.paisa.user", 0) != null) goto L123;
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0545 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0525  */
    /* JADX WARN: Type inference failed for: r0v154, types: [java.lang.Object, java.util.Map] */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m3439h;
        Object m3438f;
        Object m3442k;
        Object m3437e;
        Object m3444m;
        Object obj2;
        C0162a c0162a;
        Intent intent;
        String str;
        boolean z2;
        String str2;
        Intent intent2;
        Object m445e;
        String m244q;
        String m446f;
        String str3;
        String str4;
        String str5;
        String str6;
        String m441h;
        Intent intent3;
        Intent intent4;
        String m443b;
        Object m4522y;
        Object m4522y2;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        switch (this.f356b) {
            case 0:
                AbstractC0730a.m1569P(obj);
                Log.i("CommandExecutor", "Executing command: " + this.f357c);
                AbstractC0730a abstractC0730a = this.f357c;
                if (abstractC0730a instanceof C0101o) {
                    String m3445n = ((C1465o) this.f358d.f120e).m3445n(((C0101o) abstractC0730a).f373a);
                    ((C1465o) this.f358d.f120e).m3446p(m3445n);
                    C0247h c0247h = (C0247h) this.f358d.f118c;
                    this.f356b = 1;
                    m4522y2 = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0245f(c0247h, m3445n, null), this);
                    if (m4522y2 == enumC1187a) {
                        return enumC1187a;
                    }
                    m443b = (String) m4522y2;
                    return m443b;
                }
                if (abstractC0730a instanceof C0109w) {
                    C0247h c0247h2 = (C0247h) this.f358d.f118c;
                    String str7 = ((C0109w) abstractC0730a).f381a;
                    this.f356b = 2;
                    m4522y = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0246g(c0247h2, str7, null), this);
                    if (m4522y == enumC1187a) {
                        return enumC1187a;
                    }
                    m443b = (String) m4522y;
                    return m443b;
                }
                if (abstractC0730a instanceof C0099m) {
                    AbstractC0979a.m2031R((JarvisApp) ((C0247h) this.f358d.f118c).f885b, "pause");
                    m443b = "Pausing playback.";
                } else if (abstractC0730a instanceof C0107u) {
                    AbstractC0979a.m2031R((JarvisApp) ((C0247h) this.f358d.f118c).f885b, "play");
                    m443b = "Resuming playback.";
                } else if (abstractC0730a instanceof C0096j) {
                    AbstractC0979a.m2031R((JarvisApp) ((C0247h) this.f358d.f118c).f885b, "next");
                    m443b = "Skipping to next.";
                } else if (abstractC0730a instanceof C0102p) {
                    AbstractC0979a.m2031R((JarvisApp) ((C0247h) this.f358d.f118c).f885b, "previous");
                    m443b = "Going to previous.";
                } else if (abstractC0730a instanceof C0110x) {
                    Object obj3 = this.f358d.f118c;
                    C0752e c0752e = JarvisAccessibilityService.f4595v;
                    JarvisAccessibilityService jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
                    if (jarvisAccessibilityService != null) {
                        jarvisAccessibilityService.f4611m = true;
                        jarvisAccessibilityService.f4612n = System.currentTimeMillis();
                        Log.i("JarvisAccessibility", "Armed for YouTube subscribe");
                        jarvisAccessibilityService.f4600b.postDelayed(new RunnableC0006c(jarvisAccessibilityService, 4), 500L);
                    }
                    m443b = "Subscribing to this channel.";
                } else if (abstractC0730a instanceof C0111y) {
                    Object obj4 = this.f358d.f118c;
                    C0752e c0752e2 = JarvisAccessibilityService.f4595v;
                    JarvisAccessibilityService jarvisAccessibilityService2 = JarvisAccessibilityService.f4598y;
                    if (jarvisAccessibilityService2 != null) {
                        jarvisAccessibilityService2.f4613o = true;
                        jarvisAccessibilityService2.f4614p = System.currentTimeMillis();
                        Log.i("JarvisAccessibility", "Armed for YouTube fullscreen toggle");
                        jarvisAccessibilityService2.f4600b.postDelayed(new RunnableC0006c(jarvisAccessibilityService2, 5), 400L);
                    }
                    m443b = "Switching to full screen.";
                } else if (abstractC0730a instanceof C0093g) {
                    m443b = ((C0194e) this.f358d.f117b).m450k(((C0093g) abstractC0730a).f365a);
                } else if (abstractC0730a instanceof C0090d) {
                    C0090d c0090d = (C0090d) abstractC0730a;
                    m443b = c0090d.f361b ? ((C0194e) this.f358d.f117b).m442a(c0090d.f362c > 0) : ((C0194e) this.f358d.f117b).m449j(c0090d.f360a);
                } else if (abstractC0730a instanceof C0112z) {
                    C0112z c0112z = (C0112z) abstractC0730a;
                    m443b = c0112z.f385b ? ((C0194e) this.f358d.f117b).m443b(c0112z.f386c > 0) : ((C0194e) this.f358d.f117b).m451l(c0112z.f384a);
                } else {
                    boolean z3 = abstractC0730a instanceof C0097k;
                    String str8 = GeminiConstants.RELEASE_API_KEY;
                    if (z3) {
                        C0194e c0194e = (C0194e) this.f358d.f117b;
                        String str9 = ((C0097k) abstractC0730a).f369a;
                        AbstractC1547i.m3505e("appNameOrPackage", str9);
                        String obj5 = AbstractC2049j.m4303h1(str9).toString();
                        Locale locale = Locale.ROOT;
                        m244q = AbstractC0087a.m244q(locale, "ROOT", obj5, locale, "toLowerCase(...)");
                        Log.i("PhoneControlManager", "openApp called with: '" + m244q + "'");
                        EnumC2048i[] enumC2048iArr = EnumC2048i.f6873b;
                        Pattern compile = Pattern.compile(".*\\b([a-zA-Z0-9-]+\\.(?:com|org|net|in|io|co|ai|edu|gov|app|dev|me)(?:/[^\\s]*)?)\\b.*", 66);
                        AbstractC1547i.m3504d("compile(...)", compile);
                        Matcher matcher = compile.matcher(m244q);
                        AbstractC1547i.m3504d("matcher(...)", matcher);
                        C2044e m2040c = AbstractC0979a.m2040c(matcher, 0, m244q);
                        if (m2040c != null || AbstractC2057r.m4312D0(m244q, "http://", false) || AbstractC2057r.m4312D0(m244q, "https://", false) || AbstractC2057r.m4312D0(m244q, "www.", false)) {
                            if (m2040c != null && (str3 = (String) ((C2043d) m2040c.m4274a()).get(1)) != null) {
                                m244q = str3;
                            }
                            m446f = c0194e.m446f(m244q);
                        } else {
                            boolean equals = m244q.equals("camera");
                            JarvisApp jarvisApp = c0194e.f703a;
                            if (equals || m244q.equals("cam")) {
                                Intent intent5 = new Intent("android.media.action.STILL_IMAGE_CAMERA");
                                intent5.addFlags(268435456);
                                try {
                                    AbstractC0415l.m937G0(jarvisApp, intent5);
                                    str4 = "Opening Camera.";
                                } catch (Exception unused) {
                                    String m448i = c0194e.m448i("camera");
                                    if (m448i == null) {
                                        m448i = "com.android.camera";
                                    }
                                    Intent launchIntentForPackage = jarvisApp.getPackageManager().getLaunchIntentForPackage(m448i);
                                    if (launchIntentForPackage != null) {
                                        Intent addFlags = launchIntentForPackage.addFlags(268435456);
                                        AbstractC1547i.m3504d("addFlags(...)", addFlags);
                                        AbstractC0415l.m937G0(jarvisApp, addFlags);
                                        m446f = "Opening Camera.";
                                    } else {
                                        str4 = "Failed to open Camera.";
                                    }
                                }
                                m446f = str4;
                            } else if (m244q.equals("settings") || m244q.equals("setting")) {
                                Intent intent6 = new Intent("android.settings.SETTINGS");
                                intent6.addFlags(268435456);
                                try {
                                    AbstractC0415l.m937G0(jarvisApp, intent6);
                                    m446f = "Opening Settings.";
                                } catch (Exception unused2) {
                                    m446f = "Failed to open Settings.";
                                }
                            } else {
                                int hashCode = m244q.hashCode();
                                if (hashCode == -989034367 ? m244q.equals("photos") : hashCode == -200474780 ? m244q.equals("photo gallery") : hashCode == -196315310 && m244q.equals("gallery")) {
                                    String m448i2 = c0194e.m448i("gallery");
                                    if (m448i2 == null && (m448i2 = c0194e.m448i("photos")) == null) {
                                        m448i2 = "com.google.android.apps.photos";
                                    }
                                    Intent launchIntentForPackage2 = jarvisApp.getPackageManager().getLaunchIntentForPackage(m448i2);
                                    if (launchIntentForPackage2 != null) {
                                        launchIntentForPackage2.addFlags(268435456);
                                        intent4 = launchIntentForPackage2;
                                    } else {
                                        intent4 = null;
                                    }
                                    m446f = "Opening Gallery.";
                                    if (intent4 != null) {
                                        AbstractC0415l.m937G0(jarvisApp, intent4);
                                    } else {
                                        Intent intent7 = new Intent("android.intent.action.VIEW");
                                        intent7.setType("image/*");
                                        intent7.addFlags(268435456);
                                        try {
                                            AbstractC0415l.m937G0(jarvisApp, intent7);
                                        } catch (Exception unused3) {
                                            m446f = "Failed to open Gallery.";
                                        }
                                    }
                                } else {
                                    if (m244q.equals("google play")) {
                                        str5 = "com.google.android.apps.nbu.paisa.user";
                                        try {
                                            break;
                                        } catch (Exception unused4) {
                                            break;
                                        }
                                    } else {
                                        ?? r02 = C0194e.f702f;
                                        String str10 = (String) r02.get(m244q);
                                        str5 = (str10 == null && (str10 = (String) r02.get(AbstractC2057r.m4311C0(m244q, " ", GeminiConstants.RELEASE_API_KEY))) == null) ? (String) r02.get(AbstractC2057r.m4311C0(m244q, "-", GeminiConstants.RELEASE_API_KEY)) : str10;
                                    }
                                    if (str5 == null) {
                                        str5 = c0194e.m448i(m244q);
                                    }
                                    str6 = str5;
                                    if (str6 != null) {
                                        Intent launchIntentForPackage3 = jarvisApp.getPackageManager().getLaunchIntentForPackage(str6);
                                        if (launchIntentForPackage3 != null) {
                                            launchIntentForPackage3.addFlags(268435456);
                                            intent3 = launchIntentForPackage3;
                                        } else {
                                            intent3 = null;
                                        }
                                        if (intent3 != null) {
                                            try {
                                                Log.i("PhoneControlManager", "Successfully launched via ActivityLauncherHelper: " + str6 + " (" + AbstractC0415l.m937G0(jarvisApp, intent3) + ")");
                                                if (m244q.length() > 0) {
                                                    StringBuilder sb = new StringBuilder();
                                                    String valueOf = String.valueOf(m244q.charAt(0));
                                                    AbstractC1547i.m3503c("null cannot be cast to non-null type java.lang.String", valueOf);
                                                    String upperCase = valueOf.toUpperCase(Locale.ROOT);
                                                    AbstractC1547i.m3504d("toUpperCase(...)", upperCase);
                                                    sb.append((Object) upperCase);
                                                    String substring = m244q.substring(1);
                                                    AbstractC1547i.m3504d("substring(...)", substring);
                                                    sb.append(substring);
                                                    m244q = sb.toString();
                                                }
                                                m446f = "Opening " + m244q + ".";
                                            } catch (Exception e) {
                                                Log.e("PhoneControlManager", "Failed to launch " + str6 + ": " + e.getMessage());
                                                m446f = "Failed to launch app.";
                                            }
                                        } else {
                                            Log.w("PhoneControlManager", "Package " + str6 + " found but no launch intent available");
                                        }
                                    }
                                    m441h = C0194e.m441h(m244q);
                                    if (m441h == null) {
                                        Log.i("PhoneControlManager", "No native app found for '" + m244q + "', falling back to web platform: " + m441h);
                                        m446f = c0194e.m446f(m441h);
                                    } else {
                                        m446f = AbstractC0087a.m241n("I could not find ", str9, " installed on this device.");
                                    }
                                }
                            }
                        }
                        return m446f;
                    }
                    if (abstractC0730a instanceof C0098l) {
                        C0194e c0194e2 = (C0194e) this.f358d.f117b;
                        List list = ((C0098l) abstractC0730a).f370a;
                        this.f356b = 3;
                        m445e = c0194e2.m445e(list, this);
                        if (m445e == enumC1187a) {
                            return enumC1187a;
                        }
                        return (String) m445e;
                    }
                    if (!(abstractC0730a instanceof C0100n)) {
                        if (abstractC0730a instanceof C0108v) {
                            C0194e c0194e3 = (C0194e) this.f358d.f117b;
                            String obj6 = AbstractC2049j.m4303h1(((C0108v) abstractC0730a).f380a).toString();
                            if (AbstractC2049j.m4286Q0(obj6)) {
                                return "Please specify what you want to search for.";
                            }
                            EnumC2048i[] enumC2048iArr2 = EnumC2048i.f6873b;
                            Pattern compile2 = Pattern.compile(".*\\b([a-zA-Z0-9-]+\\.(?:com|org|net|in|io|co|ai|edu|gov|app|dev|me)(?:/[^\\s]*)?)\\b.*", 66);
                            AbstractC1547i.m3504d("compile(...)", compile2);
                            Matcher matcher2 = compile2.matcher(obj6);
                            AbstractC1547i.m3504d("matcher(...)", matcher2);
                            C2044e m2040c2 = AbstractC0979a.m2040c(matcher2, 0, obj6);
                            if (m2040c2 != null || AbstractC2057r.m4312D0(obj6, "http://", false) || AbstractC2057r.m4312D0(obj6, "https://", false) || AbstractC2057r.m4312D0(obj6, "www.", false)) {
                                if (m2040c2 != null && (str = (String) ((C2043d) m2040c2.m4274a()).get(1)) != null) {
                                    obj6 = str;
                                }
                                return c0194e3.m446f(obj6);
                            }
                            return c0194e3.m446f("https://www.google.com/search?q=" + URLEncoder.encode(obj6, "UTF-8"));
                        }
                        if (abstractC0730a instanceof C0085D) {
                            C0040j c0040j = (C0040j) this.f358d.f119d;
                            C0085D c0085d = (C0085D) abstractC0730a;
                            String str11 = c0085d.f351a;
                            String str12 = c0085d.f352b;
                            AbstractC1547i.m3505e("targetContact", str11);
                            AbstractC1547i.m3505e("messageText", str12);
                            String obj7 = AbstractC2049j.m4303h1(str11).toString();
                            String obj8 = AbstractC2049j.m4303h1(str12).toString();
                            String str13 = "Who would you like to message on WhatsApp, sir?";
                            if (!AbstractC2049j.m4286Q0(obj7)) {
                                if (AbstractC2049j.m4286Q0(obj8)) {
                                    return AbstractC0087a.m241n("What message would you like to send to ", obj7, "?");
                                }
                                String obj9 = AbstractC2049j.m4303h1(obj7).toString();
                                String obj10 = AbstractC2049j.m4303h1(obj8).toString();
                                if (!AbstractC2049j.m4286Q0(obj9)) {
                                    if (AbstractC2049j.m4286Q0(obj10)) {
                                        str13 = AbstractC0087a.m241n("What message would you like to send to ", obj9, "?");
                                    } else {
                                        AbstractC0979a m361a = ((C0167f) c0040j.f118c).m361a(obj9);
                                        if (m361a instanceof C0166e) {
                                            c0040j.f119d = null;
                                            C0162a c0162a2 = ((C0166e) m361a).f634g;
                                            c0040j.f120e = new C0221a(c0162a2.f628b, c0162a2.f629c, obj10);
                                            str13 = "Draft ready for " + c0162a2.f628b + ": \"" + obj10 + "\". Should I send it?";
                                        } else if (m361a instanceof C0163b) {
                                            ArrayList arrayList = ((C0163b) m361a).f631g;
                                            c0040j.f119d = arrayList;
                                            List m1909A0 = AbstractC0929i.m1909A0(arrayList, 3);
                                            ArrayList arrayList2 = new ArrayList(AbstractC0931k.m1935k0(m1909A0));
                                            Iterator it = m1909A0.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(((C0162a) it.next()).f628b);
                                            }
                                            str13 = AbstractC0087a.m225C("Which ", obj9, "? I found ", AbstractC0929i.m1923u0(arrayList2, " and ", null, null, null, 62), ".");
                                        } else if (m361a instanceof C0164c) {
                                            c0040j.f119d = null;
                                            Pattern compile3 = Pattern.compile("[^0-9+]");
                                            AbstractC1547i.m3504d("compile(...)", compile3);
                                            String replaceAll = compile3.matcher(obj9).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                            AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
                                            c0040j.f120e = new C0221a(obj9, replaceAll.length() >= 7 ? AbstractC0087a.m242o("[^0-9+]", "compile(...)", obj9, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)") : null, obj10);
                                            str13 = AbstractC0087a.m225C("Draft ready for ", obj9, ": \"", obj10, "\". Should I send it?");
                                        } else {
                                            if (!(m361a instanceof C0165d)) {
                                                throw new C0906b();
                                            }
                                            c0040j.f119d = null;
                                            c0040j.f120e = new C0221a(obj9, null, obj10);
                                            str13 = AbstractC0087a.m241n("Draft ready for ", obj9, ". Note: Contacts permission is needed for automatic phone resolution. Should I send it?");
                                        }
                                    }
                                }
                                if (((C0221a) c0040j.f120e) != null) {
                                    str13 = c0040j.m142f();
                                }
                            }
                            return str13;
                        }
                        if (abstractC0730a instanceof C0083B) {
                            C0040j c0040j2 = (C0040j) this.f358d.f119d;
                            C0083B c0083b = (C0083B) abstractC0730a;
                            String str14 = c0083b.f347a;
                            boolean z4 = c0083b.f348b;
                            AbstractC1547i.m3505e("targetContact", str14);
                            String obj11 = AbstractC2049j.m4303h1(str14).toString();
                            if (AbstractC2049j.m4286Q0(obj11)) {
                                return "Who would you like to call on WhatsApp?";
                            }
                            AbstractC0979a m361a2 = ((C0167f) c0040j2.f118c).m361a(obj11);
                            if (m361a2 instanceof C0166e) {
                                c0162a = ((C0166e) m361a2).f634g;
                            } else {
                                if (m361a2 instanceof C0163b) {
                                    ArrayList arrayList3 = ((C0163b) m361a2).f631g;
                                    c0040j2.f119d = arrayList3;
                                    List m1909A02 = AbstractC0929i.m1909A0(arrayList3, 3);
                                    ArrayList arrayList4 = new ArrayList(AbstractC0931k.m1935k0(m1909A02));
                                    Iterator it2 = m1909A02.iterator();
                                    while (it2.hasNext()) {
                                        arrayList4.add(((C0162a) it2.next()).f628b);
                                    }
                                    return AbstractC0087a.m225C("Which ", obj11, "? I found ", AbstractC0929i.m1923u0(arrayList4, " and ", null, null, null, 62), ".");
                                }
                                c0162a = null;
                            }
                            String str15 = z4 ? "video call" : "voice call";
                            if (c0162a != null) {
                                String str16 = c0162a.f629c;
                                if (!AbstractC2049j.m4286Q0(str16)) {
                                    String m242o = AbstractC0087a.m242o("[^0-9]", "compile(...)", str16, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
                                    if (m242o.length() == 10) {
                                        m242o = "91".concat(m242o);
                                    } else if (m242o.length() == 11 && AbstractC2057r.m4312D0(m242o, "0", false)) {
                                        String substring2 = m242o.substring(1);
                                        AbstractC1547i.m3504d("substring(...)", substring2);
                                        m242o = "91".concat(substring2);
                                    }
                                    try {
                                        C0752e c0752e3 = JarvisAccessibilityService.f4595v;
                                        C0752e.m1607D(z4);
                                        String str17 = z4 ? "vnd.android.cursor.item/vnd.com.whatsapp.video.call" : "vnd.android.cursor.item/vnd.com.whatsapp.voip.call";
                                        Uri m153s = c0040j2.m153s(c0162a.f627a, str17);
                                        if (m153s != null) {
                                            intent = new Intent("android.intent.action.VIEW");
                                            intent.setDataAndType(m153s, str17);
                                            intent.setPackage("com.whatsapp");
                                            intent.addFlags(268435456);
                                        } else {
                                            Intent intent8 = new Intent("android.intent.action.VIEW", Uri.parse("https://api.whatsapp.com/send?phone=" + m242o));
                                            intent8.setPackage("com.whatsapp");
                                            intent8.addFlags(268435456);
                                            intent = intent8;
                                        }
                                        AbstractC0415l.m937G0((JarvisApp) c0040j2.f117b, intent);
                                        return "Starting WhatsApp " + str15 + " to " + c0162a.f628b + ".";
                                    } catch (Exception e3) {
                                        AbstractC2059a.m4320d("Failed to start WhatsApp call: ", e3.getMessage(), "WhatsAppAssistant", e3);
                                        return "Could not initiate WhatsApp call.";
                                    }
                                }
                            }
                            return AbstractC0087a.m225C("I couldn't find a phone number for ", obj11, " to initiate a WhatsApp ", str15, ".");
                        }
                        if (abstractC0730a instanceof C0084C) {
                            C0084C c0084c = (C0084C) abstractC0730a;
                            return ((C0040j) this.f358d.f119d).m143g(c0084c.f349a, c0084c.f350b);
                        }
                        if (abstractC0730a instanceof C0091e) {
                            if (((C0091e) abstractC0730a).f363a) {
                                return ((C0040j) this.f358d.f119d).m142f();
                            }
                            C0040j c0040j3 = (C0040j) this.f358d.f119d;
                            C0221a c0221a = (C0221a) c0040j3.f120e;
                            if (c0221a == null) {
                                return "No active draft to cancel.";
                            }
                            String str18 = c0221a.f793a;
                            c0040j3.f120e = null;
                            return AbstractC0087a.m241n("Draft cancelled for ", str18, ". I did not send it.");
                        }
                        if (abstractC0730a instanceof C0092f) {
                            C0040j c0040j4 = (C0040j) this.f358d.f119d;
                            String str19 = ((C0092f) abstractC0730a).f364a;
                            ArrayList arrayList5 = (ArrayList) c0040j4.f119d;
                            if (arrayList5 == null) {
                                return "No contact disambiguation in progress.";
                            }
                            Iterator it3 = arrayList5.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    obj2 = it3.next();
                                    C0162a c0162a3 = (C0162a) obj2;
                                    if (!AbstractC2049j.m4276G0(c0162a3.f628b, str19, true) && !AbstractC2049j.m4276G0(str19, c0162a3.f628b, true)) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            C0162a c0162a4 = (C0162a) obj2;
                            if (c0162a4 == null) {
                                c0162a4 = (C0162a) AbstractC0929i.m1919q0(arrayList5);
                            }
                            c0040j4.f119d = null;
                            if (c0162a4 == null) {
                                return "I couldn't identify which contact you meant, sir.";
                            }
                            if (AbstractC2049j.m4286Q0(GeminiConstants.RELEASE_API_KEY)) {
                                str8 = "Hello";
                            }
                            c0040j4.f120e = new C0221a(c0162a4.f628b, c0162a4.f629c, str8);
                            return AbstractC0087a.m243p(new StringBuilder("Draft ready for "), c0162a4.f628b, ". Should I send it?");
                        }
                        if (abstractC0730a instanceof C0106t) {
                            C1465o c1465o = (C1465o) this.f358d.f120e;
                            String str20 = ((C0106t) abstractC0730a).f378a;
                            this.f356b = 4;
                            m3444m = c1465o.m3444m(str20, this);
                            if (m3444m == enumC1187a) {
                                return enumC1187a;
                            }
                            return (String) m3444m;
                        }
                        if (abstractC0730a instanceof C0094h) {
                            C1465o c1465o2 = (C1465o) this.f358d.f120e;
                            String str21 = ((C0094h) abstractC0730a).f366a;
                            this.f356b = 5;
                            m3437e = c1465o2.m3437e(str21, this);
                            if (m3437e == enumC1187a) {
                                return enumC1187a;
                            }
                            return (String) m3437e;
                        }
                        if (abstractC0730a instanceof C0082A) {
                            C1465o c1465o3 = (C1465o) this.f358d.f120e;
                            this.f356b = 6;
                            m3442k = c1465o3.m3442k(this);
                            if (m3442k == enumC1187a) {
                                return enumC1187a;
                            }
                            return (String) m3442k;
                        }
                        if (abstractC0730a instanceof C0103q) {
                            C1465o c1465o4 = (C1465o) this.f358d.f120e;
                            this.f356b = 7;
                            m3438f = c1465o4.m3438f(this);
                            if (m3438f == enumC1187a) {
                                return enumC1187a;
                            }
                            return (String) m3438f;
                        }
                        if (abstractC0730a instanceof C0104r) {
                            C1465o c1465o5 = (C1465o) this.f358d.f120e;
                            String m241n = AbstractC0087a.m241n("Sir, your favorite song is ", c1465o5.m3445n("my favorite song"), ".");
                            ((C0247h) c1465o5.f5395c).m593b("What is my favorite song?", m241n);
                            return m241n;
                        }
                        if (!(abstractC0730a instanceof C0105s)) {
                            if (abstractC0730a instanceof C0095i) {
                                return "Going to background.";
                            }
                            throw new C0906b();
                        }
                        C1465o c1465o6 = (C1465o) this.f358d.f120e;
                        this.f356b = 8;
                        m3439h = c1465o6.m3439h(this);
                        if (m3439h == enumC1187a) {
                            return enumC1187a;
                        }
                        return (String) m3439h;
                    }
                    C0194e c0194e4 = (C0194e) this.f358d.f117b;
                    String obj12 = AbstractC2049j.m4303h1(((C0100n) abstractC0730a).f372a).toString();
                    if (AbstractC2049j.m4286Q0(obj12)) {
                        return "Who would you like to call?";
                    }
                    String m242o2 = AbstractC0087a.m242o("[^0-9+]", "compile(...)", obj12, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
                    if (m242o2.length() >= 7) {
                        if (!AbstractC2057r.m4312D0(obj12, "+", false)) {
                            for (int i = 0; i < obj12.length(); i++) {
                                char charAt = obj12.charAt(i);
                                if (Character.isDigit(charAt) || AbstractC0730a.m1558E(charAt) || charAt == '-') {
                                }
                            }
                        }
                        z2 = true;
                        JarvisApp jarvisApp2 = c0194e4.f703a;
                        if (z2) {
                            AbstractC0979a m361a3 = c0194e4.f704b.m361a(obj12);
                            if (!(m361a3 instanceof C0166e)) {
                                return m361a3 instanceof C0163b ? AbstractC0087a.m225C("Which ", obj12, "? I found ", AbstractC0929i.m1923u0(AbstractC0929i.m1909A0(((C0163b) m361a3).f631g, 3), " or ", null, null, new C0044a(1), 30), ".") : AbstractC0087a.m241n("I could not find a phone number for ", obj12, ".");
                            }
                            C0162a c0162a5 = ((C0166e) m361a3).f634g;
                            m242o2 = c0162a5.f629c;
                            str2 = c0162a5.f628b;
                        } else {
                            str2 = m242o2;
                        }
                        if (!AbstractC2049j.m4286Q0(m242o2)) {
                            return AbstractC0087a.m241n("No phone number found for ", obj12, ".");
                        }
                        try {
                            if (AbstractC0415l.m966h(jarvisApp2, "android.permission.CALL_PHONE") == 0) {
                                intent2 = new Intent("android.intent.action.CALL", Uri.parse("tel:" + m242o2));
                                intent2.addFlags(268435456);
                            } else {
                                intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + m242o2));
                                intent2.addFlags(268435456);
                            }
                            AbstractC0415l.m937G0(jarvisApp2, intent2);
                            return "Calling " + str2 + ".";
                        } catch (Exception e4) {
                            AbstractC2059a.m4320d("Failed to place call: ", e4.getMessage(), "PhoneControlManager", e4);
                            return "Could not initiate phone call.";
                        }
                    }
                    z2 = false;
                    JarvisApp jarvisApp22 = c0194e4.f703a;
                    if (z2) {
                    }
                    if (!AbstractC2049j.m4286Q0(m242o2)) {
                    }
                }
                return m443b;
            case 1:
                AbstractC0730a.m1569P(obj);
                m4522y2 = obj;
                m443b = (String) m4522y2;
                return m443b;
            case 2:
                AbstractC0730a.m1569P(obj);
                m4522y = obj;
                m443b = (String) m4522y;
                return m443b;
            case 3:
                AbstractC0730a.m1569P(obj);
                m445e = obj;
                return (String) m445e;
            case 4:
                AbstractC0730a.m1569P(obj);
                m3444m = obj;
                return (String) m3444m;
            case 5:
                AbstractC0730a.m1569P(obj);
                m3437e = obj;
                return (String) m3437e;
            case 6:
                AbstractC0730a.m1569P(obj);
                m3442k = obj;
                return (String) m3442k;
            case Platform.AIX /* 7 */:
                AbstractC0730a.m1569P(obj);
                m3438f = obj;
                return (String) m3438f;
            case Platform.ANDROID /* 8 */:
                AbstractC0730a.m1569P(obj);
                m3439h = obj;
                return (String) m3439h;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str5 = "com.android.vending";
        if (str5 == null) {
        }
        str6 = str5;
        if (str6 != null) {
        }
        m441h = C0194e.m441h(m244q);
        if (m441h == null) {
        }
        return m446f;
    }
}
