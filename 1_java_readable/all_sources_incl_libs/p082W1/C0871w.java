package p082W1;

import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.sun.jna.Platform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1557s;
import kotlin.jvm.internal.C1558t;
import p006B1.C0049f;
import p006B1.C0057n;
import p006B1.C0059p;
import p006B1.EnumC0047d;
import p006B1.EnumC0050g;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p085X1.C0914j;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p092a.AbstractC0979a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p164t.AbstractC2059a;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: W1.w */
/* loaded from: classes.dex */
public final class C0871w extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public Object f2899b;

    /* renamed from: c */
    public Object f2900c;

    /* renamed from: d */
    public Object f2901d;

    /* renamed from: e */
    public C1558t f2902e;

    /* renamed from: f */
    public int f2903f;

    /* renamed from: g */
    public /* synthetic */ Object f2904g;

    /* renamed from: h */
    public final /* synthetic */ String f2905h;

    /* renamed from: i */
    public final /* synthetic */ C0848A f2906i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0871w(C0848A c0848a, InterfaceC1170d interfaceC1170d, String str) {
        super(2, interfaceC1170d);
        this.f2905h = str;
        this.f2906i = c0848a;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0871w c0871w = new C0871w(this.f2906i, interfaceC1170d, this.f2905h);
        c0871w.f2904g = obj;
        return c0871w;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0871w) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0466 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0335 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0260 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0492  */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CharSequence packageName;
        String obj2;
        int i;
        String obj3;
        Object m1755r;
        InterfaceC2164t interfaceC2164t;
        JarvisAccessibilityService jarvisAccessibilityService;
        Iterator it;
        InterfaceC2164t interfaceC2164t2;
        List list;
        C0853e c0853e;
        ArrayList arrayList;
        Object m4522y;
        InterfaceC2164t interfaceC2164t3;
        C0853e c0853e2;
        int i3;
        Object m1760w;
        String str;
        JarvisAccessibilityService jarvisAccessibilityService2;
        C0855g c0855g;
        C1558t c1558t;
        C1558t c1558t2;
        Object m191w;
        Object obj4;
        Object m1755r2;
        C0854f c0854f;
        String str2;
        JarvisAccessibilityService jarvisAccessibilityService3;
        C0853e c0853e3;
        Object m1760w2;
        C0854f c0854f2;
        String str3;
        JarvisAccessibilityService jarvisAccessibilityService4;
        AccessibilityNodeInfo accessibilityNodeInfo;
        List<C0854f> list2;
        Matcher matcher;
        List list3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i4 = 7;
        int i5 = 1;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        switch (this.f2903f) {
            case 0:
                AbstractC0730a.m1569P(obj);
                InterfaceC2164t interfaceC2164t4 = (InterfaceC2164t) this.f2904g;
                C0752e c0752e = JarvisAccessibilityService.f4595v;
                JarvisAccessibilityService jarvisAccessibilityService5 = JarvisAccessibilityService.f4598y;
                if (jarvisAccessibilityService5 == null) {
                    return new C0853e(false, "Accessibility Service is not running.", null, false, Boolean.FALSE, 12);
                }
                AccessibilityNodeInfo m3034D = jarvisAccessibilityService5.m3034D();
                if (m3034D == null || (packageName = m3034D.getPackageName()) == null || (obj2 = packageName.toString()) == null || !AbstractC2049j.m4276G0(obj2, "spotify", true)) {
                    return new C0853e(false, "Spotify is not the foreground app.", null, false, Boolean.FALSE, 12);
                }
                String str4 = this.f2905h;
                Pattern compile = Pattern.compile("(?i)\\b(jarvis|spotify|please|find|search|look for|play|song|track|music|playlist|bajao|chalao|karo|kar do|do|dhundo|dhoondho|dhoondh|talaash|gaana|gana|meri|mera|par|mein|ko|the|a|an|on|in|my)\\b");
                AbstractC1547i.m3504d("compile(...)", compile);
                AbstractC1547i.m3505e("input", str4);
                String replaceAll = compile.matcher(str4).replaceAll(" ");
                AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
                Pattern compile2 = Pattern.compile("\\s+");
                AbstractC1547i.m3504d("compile(...)", compile2);
                String replaceAll2 = compile2.matcher(replaceAll).replaceAll(" ");
                AbstractC1547i.m3504d("replaceAll(...)", replaceAll2);
                char[] cArr = {' ', ',', '.', '!', '?', '\"', '\''};
                int length = replaceAll2.length() - 1;
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    if (i6 <= length) {
                        char charAt = replaceAll2.charAt(i7 == 0 ? i6 : length);
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i4) {
                                i = 1;
                                i8 = -1;
                            } else if (charAt == cArr[i8]) {
                                i = 1;
                            } else {
                                i8++;
                                i4 = 7;
                            }
                        }
                        int i9 = i8 >= 0 ? i : 0;
                        if (i7 == 0) {
                            if (i9 == 0) {
                                i5 = i;
                                i7 = i5;
                                i4 = 7;
                            } else {
                                i6 += i;
                            }
                        } else if (i9 != 0) {
                            length--;
                        }
                        i5 = i;
                        i4 = 7;
                    } else {
                        i = i5;
                    }
                }
                obj3 = replaceAll2.subSequence(i6, length + i).toString();
                if (obj3.length() < 2) {
                    return new C0853e(false, "Could not identify a song title in the request.", null, false, Boolean.FALSE, 12);
                }
                C0057n c0057n = C0057n.f227a;
                c0057n.m179b(this.f2905h, "spotify-smart-search");
                c0057n.m188r(AbstractC0930j.m1931g0("Understand goal", "Open Spotify", "Search for the requested track", "Select one unique match", "Verify playback"));
                c0057n.m180d("Open Spotify", "Spotify is confirmed in the foreground", true);
                c0057n.m192x(EnumC0050g.f187d);
                List m1628B = this.f2906i.f2735a.m1628B(m3034D);
                if (!m1628B.isEmpty()) {
                    Iterator it2 = m1628B.iterator();
                    while (it2.hasNext()) {
                        if (((C0854f) it2.next()).f2784j) {
                            interfaceC2164t2 = interfaceC2164t4;
                            jarvisAccessibilityService = jarvisAccessibilityService5;
                            list = m1628B;
                            arrayList = new ArrayList();
                            for (Object obj5 : list) {
                                C0854f c0854f3 = (C0854f) obj5;
                                if (!c0854f3.f2784j && !AbstractC2049j.m4276G0(c0854f3.f2778d, "EditText", true)) {
                                }
                                arrayList.add(obj5);
                            }
                            if (arrayList.size() != 1) {
                                C0057n.f227a.m185o("resolve Spotify search field", "Expected one editable search field; found " + arrayList.size(), false);
                                C0752e c0752e2 = this.f2906i.f2735a;
                                return new C0853e(false, "Spotify search field is ambiguous; no text was entered.", C0752e.m1620o(jarvisAccessibilityService.m3034D(), list), false, Boolean.FALSE, 8);
                            }
                            C0057n.f227a.m192x(EnumC0050g.f189f);
                            C0848A c0848a = this.f2906i;
                            String m1775f = ((C0854f) AbstractC0929i.m1926x0(arrayList)).m1775f();
                            String str5 = !AbstractC2049j.m4286Q0(m1775f) ? m1775f : null;
                            this.f2904g = interfaceC2164t2;
                            this.f2899b = jarvisAccessibilityService;
                            this.f2900c = obj3;
                            this.f2903f = 3;
                            c0848a.getClass();
                            m4522y = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0865q(c0848a, str5, null, null, true, obj3, null), this);
                            if (m4522y == enumC1187a) {
                                return enumC1187a;
                            }
                            String str6 = obj3;
                            JarvisAccessibilityService jarvisAccessibilityService6 = jarvisAccessibilityService;
                            interfaceC2164t3 = interfaceC2164t2;
                            c0853e2 = (C0853e) m4522y;
                            if (c0853e2.f2769a) {
                                return c0853e2;
                            }
                            AccessibilityNodeInfo m3034D2 = jarvisAccessibilityService6.m3034D();
                            C0848A.m1756u(jarvisAccessibilityService6, C0752e.m1620o(m3034D2, this.f2906i.f2735a.m1628B(m3034D2)));
                            C0057n.f227a.m185o(AbstractC2059a.m4321e("search Spotify: ", str6), "Search text entered and read back", AbstractC1547i.m3501a(c0853e2.f2773e, Boolean.TRUE));
                            C0848A c0848a2 = this.f2906i;
                            C0059p m881m = AbstractC0407d.m881m(m3034D2);
                            this.f2904g = interfaceC2164t3;
                            this.f2899b = jarvisAccessibilityService6;
                            this.f2900c = str6;
                            this.f2903f = 4;
                            i3 = 2;
                            m1760w = c0848a2.m1760w(m881m, "spotify", 8000L, this);
                            if (m1760w == enumC1187a) {
                                return enumC1187a;
                            }
                            str = str6;
                            jarvisAccessibilityService2 = jarvisAccessibilityService6;
                            c0855g = (C0855g) m1760w;
                            if (c0855g.f2786a) {
                                C0752e c0752e3 = this.f2906i.f2735a;
                                return new C0853e(false, "Spotify search results did not become stable before the wait limit.", C0752e.m1620o(c0855g.f2787b, c0855g.f2788c), false, Boolean.FALSE, 8);
                            }
                            c1558t = new C1558t();
                            c1558t2 = new C1558t();
                            C1558t c1558t3 = new C1558t();
                            C1557s c1557s = new C1557s();
                            C0057n c0057n2 = C0057n.f227a;
                            C0870v c0870v = new C0870v(c1558t2, jarvisAccessibilityService2, this.f2906i, str, c1558t, c1558t3, c1557s, null);
                            this.f2904g = interfaceC2164t3;
                            this.f2899b = jarvisAccessibilityService2;
                            this.f2900c = str;
                            this.f2901d = c1558t;
                            this.f2902e = c1558t2;
                            this.f2903f = 5;
                            m191w = c0057n2.m191w(7, c0870v, this);
                            if (m191w == enumC1187a) {
                                return enumC1187a;
                            }
                            C0049f c0049f = (C0049f) m191w;
                            obj4 = c1558t2.f5536b;
                            if (obj4 == null) {
                                return obj4;
                            }
                            C0854f c0854f4 = (C0854f) c1558t.f5536b;
                            if (c0854f4 == null) {
                                C0848A c0848a3 = this.f2906i;
                                C0057n c0057n3 = C0057n.f227a;
                                c0057n3.m186p(EnumC0047d.f139d, "No unique Spotify title match was found after bounded scrolling");
                                c0057n3.m182g(c0049f.f182b ? "Spotify search reached its bounded scroll limit without a unique match." : "No unique Spotify match was found in the observed search results.", true);
                                return new C0853e(false, "Could not find a unique matching Spotify result after searching and scrolling.", C0752e.m1620o(jarvisAccessibilityService2.m3034D(), c0848a3.f2735a.m1628B(jarvisAccessibilityService2.m3034D())), false, Boolean.FALSE, 8);
                            }
                            C0057n c0057n4 = C0057n.f227a;
                            c0057n4.m180d("Search for the requested track", AbstractC0087a.m241n("Searched '", str, "' and found one unique title match"), true);
                            c0057n4.m192x(EnumC0050g.f188e);
                            C0848A c0848a4 = this.f2906i;
                            String m1775f2 = c0854f4.m1775f();
                            String str7 = this.f2905h;
                            this.f2904g = jarvisAccessibilityService2;
                            this.f2899b = str;
                            this.f2900c = c0854f4;
                            this.f2901d = null;
                            this.f2902e = null;
                            this.f2903f = 6;
                            m1755r2 = C0848A.m1755r(c0848a4, m1775f2, str7, this);
                            if (m1755r2 == enumC1187a) {
                                return enumC1187a;
                            }
                            c0854f = c0854f4;
                            str2 = str;
                            jarvisAccessibilityService3 = jarvisAccessibilityService2;
                            c0853e3 = (C0853e) m1755r2;
                            if (c0853e3.f2769a) {
                                return c0853e3;
                            }
                            C0848A c0848a5 = this.f2906i;
                            C0059p m881m2 = AbstractC0407d.m881m(jarvisAccessibilityService3.m3034D());
                            this.f2904g = jarvisAccessibilityService3;
                            this.f2899b = str2;
                            this.f2900c = c0854f;
                            this.f2901d = c0853e3;
                            this.f2903f = 7;
                            m1760w2 = c0848a5.m1760w(m881m2, "spotify", 8000L, this);
                            if (m1760w2 == enumC1187a) {
                                return enumC1187a;
                            }
                            c0854f2 = c0854f;
                            str3 = str2;
                            jarvisAccessibilityService4 = jarvisAccessibilityService3;
                            C0855g c0855g2 = (C0855g) m1760w2;
                            accessibilityNodeInfo = c0855g2.f2787b;
                            if (accessibilityNodeInfo == null) {
                                accessibilityNodeInfo = jarvisAccessibilityService4.m3034D();
                            }
                            list2 = c0855g2.f2788c;
                            C0848A c0848a6 = this.f2906i;
                            if (list2.isEmpty()) {
                                list2 = c0848a6.f2735a.m1628B(accessibilityNodeInfo);
                            }
                            Locale locale = Locale.ROOT;
                            String m244q = AbstractC0087a.m244q(locale, "ROOT", str3, locale, "toLowerCase(...)");
                            Pattern compile3 = Pattern.compile("[^\\p{L}\\p{N}]+");
                            AbstractC1547i.m3504d("compile(...)", compile3);
                            AbstractC2049j.m4294Y0(0);
                            matcher = compile3.matcher(m244q);
                            if (matcher.find()) {
                                list3 = AbstractC0979a.m2020C(m244q.toString());
                            } else {
                                ArrayList arrayList2 = new ArrayList(10);
                                int i10 = 0;
                                do {
                                    i10 = AbstractC0087a.m235h(matcher, m244q, i10, arrayList2);
                                } while (matcher.find());
                                AbstractC0087a.m223A(m244q, i10, arrayList2);
                                list3 = arrayList2;
                            }
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj6 : list3) {
                                if (((String) obj6).length() >= i3) {
                                    arrayList3.add(obj6);
                                }
                            }
                            if (list2.isEmpty()) {
                                for (C0854f c0854f5 : list2) {
                                    if (!c0854f5.f2784j && c0854f5.m1773d()) {
                                        if (!arrayList3.isEmpty()) {
                                            Iterator it3 = arrayList3.iterator();
                                            while (it3.hasNext()) {
                                                if (!AbstractC2049j.m4276G0(c0854f5.m1775f(), (String) it3.next(), true)) {
                                                    break;
                                                }
                                            }
                                        }
                                        z2 = true;
                                        z3 = true;
                                    }
                                }
                                z2 = true;
                                z3 = false;
                            } else {
                                z3 = false;
                                z2 = true;
                            }
                            if (list2.isEmpty()) {
                                Iterator it4 = list2.iterator();
                                while (it4.hasNext()) {
                                    String m1775f3 = ((C0854f) it4.next()).m1775f();
                                    Locale locale2 = Locale.ROOT;
                                    String m244q2 = AbstractC0087a.m244q(locale2, "ROOT", m1775f3, locale2, "toLowerCase(...)");
                                    if (m244q2.equals("pause")) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                        if (!AbstractC2049j.m4276G0(m244q2, "pause playback", false) && !AbstractC2049j.m4276G0(m244q2, "now playing", false) && !AbstractC2049j.m4276G0(m244q2, "currently playing", false)) {
                                        }
                                    }
                                    z5 = z2;
                                }
                                z4 = false;
                                z5 = false;
                            } else {
                                z5 = false;
                                z4 = false;
                            }
                            if (z3 || !z5) {
                                z2 = z4;
                            }
                            C0057n c0057n5 = C0057n.f227a;
                            c0057n5.m186p(!z2 ? EnumC0047d.f138c : EnumC0047d.f142g, !z2 ? "Requested song and active playback controls are visible" : "Playback state or requested song title is not visible after selection");
                            c0057n5.m185o("play ".concat(c0854f2.m1775f()), "trackVisible=" + z3 + ", activePlayback=" + z5, z2);
                            c0057n5.m180d("Select one unique match", AbstractC0087a.m241n("Selected '", c0854f2.m1775f(), "'"), AbstractC1547i.m3501a(c0853e3.f2773e, Boolean.TRUE));
                            c0057n5.m180d("Verify playback", "trackVisible=" + z3 + "; activePlayback=" + z5, z2);
                            c0057n5.m192x(!z2 ? EnumC0050g.f196m : EnumC0050g.f193j);
                            String m1775f4 = c0854f2.m1775f();
                            String m241n = !z2 ? AbstractC0087a.m241n("Verified Spotify is playing '", m1775f4, "'.") : AbstractC0087a.m241n("Selected '", m1775f4, "', but playback could not be verified.");
                            C0752e c0752e4 = this.f2906i.f2735a;
                            return new C0853e(z2, m241n, C0752e.m1620o(accessibilityNodeInfo, list2), false, Boolean.valueOf(z2), 8);
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it5 = m1628B.iterator();
                while (it5.hasNext()) {
                    Object next = it5.next();
                    C0854f c0854f6 = (C0854f) next;
                    if (!c0854f6.f2781g || c0854f6.f2784j) {
                        it = it5;
                    } else {
                        it = it5;
                        if (AbstractC2049j.m4276G0(c0854f6.m1775f(), "search", true)) {
                            arrayList4.add(next);
                        }
                    }
                    it5 = it;
                }
                if (arrayList4.size() != 1) {
                    C0057n.f227a.m185o("resolve Spotify Search", "Search control is ambiguous or unavailable", false);
                    C0752e c0752e5 = this.f2906i.f2735a;
                    return new C0853e(false, "Spotify Search is not uniquely visible; stopped without guessing.", C0752e.m1620o(m3034D, m1628B), false, Boolean.FALSE, 8);
                }
                C0848A c0848a7 = this.f2906i;
                String m1775f5 = ((C0854f) AbstractC0929i.m1926x0(arrayList4)).m1775f();
                String str8 = this.f2905h;
                this.f2904g = interfaceC2164t4;
                this.f2899b = jarvisAccessibilityService5;
                this.f2900c = obj3;
                this.f2903f = 1;
                m1755r = C0848A.m1755r(c0848a7, m1775f5, str8, this);
                if (m1755r == enumC1187a) {
                    return enumC1187a;
                }
                interfaceC2164t = interfaceC2164t4;
                jarvisAccessibilityService = jarvisAccessibilityService5;
                c0853e = (C0853e) m1755r;
                if (c0853e.f2769a) {
                    return c0853e;
                }
                this.f2904g = interfaceC2164t;
                this.f2899b = jarvisAccessibilityService;
                this.f2900c = obj3;
                this.f2903f = 2;
                if (AbstractC2168v.m4504g(500L, this) == enumC1187a) {
                    return enumC1187a;
                }
                interfaceC2164t2 = interfaceC2164t;
                list = this.f2906i.f2735a.m1628B(jarvisAccessibilityService.m3034D());
                arrayList = new ArrayList();
                while (r7.hasNext()) {
                }
                if (arrayList.size() != 1) {
                }
                break;
            case 1:
                obj3 = (String) this.f2900c;
                jarvisAccessibilityService = (JarvisAccessibilityService) this.f2899b;
                InterfaceC2164t interfaceC2164t5 = (InterfaceC2164t) this.f2904g;
                AbstractC0730a.m1569P(obj);
                interfaceC2164t = interfaceC2164t5;
                m1755r = obj;
                c0853e = (C0853e) m1755r;
                if (c0853e.f2769a) {
                }
                break;
            case 2:
                obj3 = (String) this.f2900c;
                jarvisAccessibilityService = (JarvisAccessibilityService) this.f2899b;
                interfaceC2164t2 = (InterfaceC2164t) this.f2904g;
                AbstractC0730a.m1569P(obj);
                list = this.f2906i.f2735a.m1628B(jarvisAccessibilityService.m3034D());
                arrayList = new ArrayList();
                while (r7.hasNext()) {
                }
                if (arrayList.size() != 1) {
                }
                break;
            case 3:
                obj3 = (String) this.f2900c;
                jarvisAccessibilityService = (JarvisAccessibilityService) this.f2899b;
                interfaceC2164t2 = (InterfaceC2164t) this.f2904g;
                AbstractC0730a.m1569P(obj);
                m4522y = obj;
                String str62 = obj3;
                JarvisAccessibilityService jarvisAccessibilityService62 = jarvisAccessibilityService;
                interfaceC2164t3 = interfaceC2164t2;
                c0853e2 = (C0853e) m4522y;
                if (c0853e2.f2769a) {
                }
                break;
            case 4:
                String str9 = (String) this.f2900c;
                JarvisAccessibilityService jarvisAccessibilityService7 = (JarvisAccessibilityService) this.f2899b;
                InterfaceC2164t interfaceC2164t6 = (InterfaceC2164t) this.f2904g;
                AbstractC0730a.m1569P(obj);
                jarvisAccessibilityService2 = jarvisAccessibilityService7;
                interfaceC2164t3 = interfaceC2164t6;
                i3 = 2;
                str = str9;
                m1760w = obj;
                c0855g = (C0855g) m1760w;
                if (c0855g.f2786a) {
                }
                break;
            case 5:
                c1558t2 = this.f2902e;
                c1558t = (C1558t) this.f2901d;
                str = (String) this.f2900c;
                jarvisAccessibilityService2 = (JarvisAccessibilityService) this.f2899b;
                AbstractC0730a.m1569P(obj);
                m191w = obj;
                i3 = 2;
                C0049f c0049f2 = (C0049f) m191w;
                obj4 = c1558t2.f5536b;
                if (obj4 == null) {
                }
                break;
            case 6:
                C0854f c0854f7 = (C0854f) this.f2900c;
                String str10 = (String) this.f2899b;
                JarvisAccessibilityService jarvisAccessibilityService8 = (JarvisAccessibilityService) this.f2904g;
                AbstractC0730a.m1569P(obj);
                c0854f = c0854f7;
                str2 = str10;
                jarvisAccessibilityService3 = jarvisAccessibilityService8;
                i3 = 2;
                m1755r2 = obj;
                c0853e3 = (C0853e) m1755r2;
                if (c0853e3.f2769a) {
                }
                break;
            case Platform.AIX /* 7 */:
                C0853e c0853e4 = (C0853e) this.f2901d;
                c0854f2 = (C0854f) this.f2900c;
                str3 = (String) this.f2899b;
                jarvisAccessibilityService4 = (JarvisAccessibilityService) this.f2904g;
                AbstractC0730a.m1569P(obj);
                c0853e3 = c0853e4;
                i3 = 2;
                m1760w2 = obj;
                C0855g c0855g22 = (C0855g) m1760w2;
                accessibilityNodeInfo = c0855g22.f2787b;
                if (accessibilityNodeInfo == null) {
                }
                list2 = c0855g22.f2788c;
                C0848A c0848a62 = this.f2906i;
                if (list2.isEmpty()) {
                }
                Locale locale3 = Locale.ROOT;
                String m244q3 = AbstractC0087a.m244q(locale3, "ROOT", str3, locale3, "toLowerCase(...)");
                Pattern compile32 = Pattern.compile("[^\\p{L}\\p{N}]+");
                AbstractC1547i.m3504d("compile(...)", compile32);
                AbstractC2049j.m4294Y0(0);
                matcher = compile32.matcher(m244q3);
                if (matcher.find()) {
                }
                ArrayList arrayList32 = new ArrayList();
                while (r2.hasNext()) {
                }
                if (list2.isEmpty()) {
                }
                if (list2.isEmpty()) {
                }
                if (z3) {
                }
                z2 = z4;
                C0057n c0057n52 = C0057n.f227a;
                c0057n52.m186p(!z2 ? EnumC0047d.f138c : EnumC0047d.f142g, !z2 ? "Requested song and active playback controls are visible" : "Playback state or requested song title is not visible after selection");
                c0057n52.m185o("play ".concat(c0854f2.m1775f()), "trackVisible=" + z3 + ", activePlayback=" + z5, z2);
                c0057n52.m180d("Select one unique match", AbstractC0087a.m241n("Selected '", c0854f2.m1775f(), "'"), AbstractC1547i.m3501a(c0853e3.f2773e, Boolean.TRUE));
                c0057n52.m180d("Verify playback", "trackVisible=" + z3 + "; activePlayback=" + z5, z2);
                c0057n52.m192x(!z2 ? EnumC0050g.f196m : EnumC0050g.f193j);
                String m1775f42 = c0854f2.m1775f();
                String m241n2 = !z2 ? AbstractC0087a.m241n("Verified Spotify is playing '", m1775f42, "'.") : AbstractC0087a.m241n("Selected '", m1775f42, "', but playback could not be verified.");
                C0752e c0752e42 = this.f2906i.f2735a;
                return new C0853e(z2, m241n2, C0752e.m1620o(accessibilityNodeInfo, list2), false, Boolean.valueOf(z2), 8);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
