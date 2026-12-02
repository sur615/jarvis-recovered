package p082W1;

import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1557s;
import kotlin.jvm.internal.C1558t;
import p004B.C0039i;
import p006B1.C0048e;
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
import p088Y1.AbstractC0931k;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1382f;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1533q;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p163s2.EnumC2048i;
import p164t.AbstractC2059a;

/* renamed from: W1.t */
/* loaded from: classes.dex */
public final class C0868t extends AbstractC1384h implements InterfaceC1533q {

    /* renamed from: b */
    public Object f2868b;

    /* renamed from: c */
    public String f2869c;

    /* renamed from: d */
    public C0854f f2870d;

    /* renamed from: e */
    public String f2871e;

    /* renamed from: f */
    public int f2872f;

    /* renamed from: g */
    public int f2873g;

    /* renamed from: h */
    public final /* synthetic */ C1558t f2874h;

    /* renamed from: i */
    public final /* synthetic */ C1557s f2875i;

    /* renamed from: j */
    public final /* synthetic */ JarvisAccessibilityService f2876j;

    /* renamed from: k */
    public final /* synthetic */ C0848A f2877k;

    /* renamed from: l */
    public final /* synthetic */ String f2878l;

    /* renamed from: m */
    public final /* synthetic */ C0048e f2879m;

    /* renamed from: n */
    public final /* synthetic */ C1557s f2880n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0868t(C1558t c1558t, C1557s c1557s, JarvisAccessibilityService jarvisAccessibilityService, C0848A c0848a, String str, C0048e c0048e, C1557s c1557s2, InterfaceC1170d interfaceC1170d) {
        super(3, interfaceC1170d);
        this.f2874h = c1558t;
        this.f2875i = c1557s;
        this.f2876j = jarvisAccessibilityService;
        this.f2877k = c0848a;
        this.f2878l = str;
        this.f2879m = c0048e;
        this.f2880n = c1557s2;
    }

    @Override // p133k2.InterfaceC1533q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        C0848A c0848a = this.f2877k;
        String str = this.f2878l;
        return new C0868t(this.f2874h, this.f2875i, this.f2876j, c0848a, str, this.f2879m, this.f2880n, (InterfaceC1170d) obj3).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03ec  */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CharSequence packageName;
        String obj2;
        Object m1751n;
        C0059p c0059p;
        String str;
        Object m1751n2;
        String str2;
        int i;
        C0059p c0059p2;
        String str3;
        C0854f c0854f;
        Object m1760w;
        String str4;
        C0854f c0854f2;
        C0855g c0855g;
        int i3;
        boolean z2;
        Object m1760w2;
        C0855g c0855g2;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i4 = this.f2873g;
        int i5 = 66;
        if (i4 == 0) {
            AbstractC0730a.m1569P(obj);
            C0057n c0057n = C0057n.f227a;
            if (C0057n.m170i()) {
                C1558t c1558t = this.f2874h;
                String m238k = AbstractC0087a.m238k(this.f2875i.f5535b, "Instagram bulk unlike was cancelled after ", " verified item(s).");
                Boolean bool = Boolean.FALSE;
                c1558t.f5536b = new C0853e(false, m238k, null, false, bool, 12);
                return bool;
            }
            AccessibilityNodeInfo m3034D = this.f2876j.m3034D();
            if (m3034D == null || (packageName = m3034D.getPackageName()) == null || (obj2 = packageName.toString()) == null || !AbstractC2049j.m4276G0(obj2, "instagram", true)) {
                c0057n.m186p(EnumC0047d.f142g, "Foreground app changed during bulk processing");
                c0057n.m182g("Instagram is no longer the foreground app.", true);
                C1558t c1558t2 = this.f2874h;
                Boolean bool2 = Boolean.FALSE;
                c1558t2.f5536b = new C0853e(false, "Stopped: Instagram is no longer the foreground app.", null, false, bool2, 12);
                return bool2;
            }
            List m1628B = this.f2877k.f2735a.m1628B(m3034D);
            if (!m1628B.isEmpty()) {
                Iterator it = m1628B.iterator();
                while (it.hasNext()) {
                    String m1775f = ((C0854f) it.next()).m1775f();
                    Locale locale = Locale.ROOT;
                    String m244q = AbstractC0087a.m244q(locale, "ROOT", m1775f, locale, "toLowerCase(...)");
                    if (AbstractC2049j.m4276G0(m244q, "posts you've liked", false) || AbstractC2049j.m4276G0(m244q, "posts you liked", false) || AbstractC2049j.m4276G0(m244q, "liked posts", false) || AbstractC2049j.m4276G0(m244q, "liked reels", false) || m244q.equals("likes")) {
                        C0059p m881m = AbstractC0407d.m881m(m3034D);
                        C0752e c0752e = this.f2877k.f2735a;
                        String m1620o = C0752e.m1620o(m3034D, m1628B);
                        C0057n c0057n2 = C0057n.f227a;
                        CharSequence packageName2 = m3034D.getPackageName();
                        c0057n2.m184k(m881m, packageName2 != null ? packageName2.toString() : null, m1620o);
                        c0057n2.m192x(EnumC0050g.f187d);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : m1628B) {
                            C0854f c0854f3 = (C0854f) obj3;
                            if (c0854f3.f2781g) {
                                EnumC2048i[] enumC2048iArr = EnumC2048i.f6873b;
                                Pattern compile = Pattern.compile("^unlike(?:\\b|\\s)", i5);
                                AbstractC1547i.m3504d("compile(...)", compile);
                                String obj4 = AbstractC2049j.m4303h1(c0854f3.m1775f()).toString();
                                AbstractC1547i.m3505e("input", obj4);
                                if (compile.matcher(obj4).find()) {
                                    arrayList.add(obj3);
                                }
                            }
                            i5 = 66;
                        }
                        List m1928z0 = AbstractC0929i.m1928z0(arrayList, new C0039i(3));
                        C0854f c0854f4 = (C0854f) AbstractC0929i.m1919q0(m1928z0);
                        if (c0854f4 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj5 : m1628B) {
                                C0854f c0854f5 = (C0854f) obj5;
                                if (!c0854f5.f2784j && !c0854f5.f2780f.equals(c0854f4.f2780f) && Math.abs(c0854f5.f2780f.centerY() - c0854f4.f2780f.centerY()) <= 110 && c0854f5.m1773d() && !AbstractC2049j.m4276G0(c0854f5.m1775f(), "unlike", true) && !c0854f5.m1775f().equalsIgnoreCase("like") && !AbstractC2049j.m4276G0(c0854f5.m1775f(), "comment", true)) {
                                    arrayList2.add(obj5);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList(AbstractC0931k.m1935k0(arrayList2));
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(AbstractC2049j.m4303h1(((C0854f) it2.next()).m1775f()).toString());
                            }
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                Object next = it3.next();
                                if (((String) next).length() >= 3) {
                                    arrayList4.add(next);
                                }
                            }
                            List<String> m1916n0 = AbstractC0929i.m1916n0(arrayList4);
                            if (m1916n0.isEmpty()) {
                                C0057n c0057n3 = C0057n.f227a;
                                c0057n3.m185o("resolve Instagram item", "Unlike control has no accessible item identity", false);
                                c0057n3.m182g("Unlike control has no unique accessible item identity.", true);
                                C1558t c1558t3 = this.f2874h;
                                Boolean bool3 = Boolean.FALSE;
                                c1558t3.f5536b = new C0853e(false, "Stopped safely: Instagram exposes an Unlike button but not enough nearby item text to identify which item it belongs to.", m1620o, false, bool3, 8);
                                return bool3;
                            }
                            String m1923u0 = AbstractC0929i.m1923u0(m1916n0, "|", null, null, null, 62);
                            Locale locale2 = Locale.ROOT;
                            String m244q2 = AbstractC0087a.m244q(locale2, "ROOT", m1923u0, locale2, "toLowerCase(...)");
                            String str5 = this.f2878l;
                            if (str5 != null) {
                                if (!m1916n0.isEmpty()) {
                                    for (String str6 : m1916n0) {
                                        if (!AbstractC2049j.m4276G0(str6, str5, true) && ((!str5.equals("reel") || !AbstractC2049j.m4276G0(str6, "video", true)) && (!str5.equals("post") || !AbstractC2049j.m4276G0(str6, "photo", true)))) {
                                        }
                                    }
                                }
                                C0057n.f227a.m182g("Visible item type cannot be verified as " + this.f2878l + ".", true);
                                C1558t c1558t4 = this.f2874h;
                                String m241n = AbstractC0087a.m241n("Stopped safely: the visible liked item cannot be verified as a requested ", this.f2878l, ".");
                                Boolean bool4 = Boolean.FALSE;
                                c1558t4.f5536b = new C0853e(false, m241n, m1620o, false, bool4, 8);
                                return bool4;
                            }
                            if (this.f2879m.f172r.contains(m244q2)) {
                                C0057n c0057n4 = C0057n.f227a;
                                c0057n4.m185o("resolve Instagram item", AbstractC0087a.m241n("Refusing to toggle previously processed item '", m244q2, "'"), false);
                                c0057n4.m182g("A previously processed item identity is still exposed as Unlike.", true);
                                C1558t c1558t5 = this.f2874h;
                                Boolean bool5 = Boolean.FALSE;
                                c1558t5.f5536b = new C0853e(false, "Stopped safely: the same item identity is still exposed as Unlike after an earlier verified action.", m1620o, false, bool5, 8);
                                return bool5;
                            }
                            C0057n c0057n5 = C0057n.f227a;
                            c0057n5.m192x(EnumC0050g.f188e);
                            int size = m1928z0.size();
                            c0057n5.m192x(EnumC0050g.f189f);
                            C0848A c0848a = this.f2877k;
                            String concat = "instagram-unlike:".concat(AbstractC2049j.m4302g1(48, m244q2));
                            C0858j c0858j = new C0858j(this.f2876j, c0854f4, 4);
                            this.f2868b = m881m;
                            this.f2869c = m1620o;
                            this.f2870d = c0854f4;
                            this.f2871e = m244q2;
                            this.f2872f = size;
                            this.f2873g = 1;
                            m1751n2 = C0848A.m1751n(c0848a, concat, c0858j, this);
                            if (m1751n2 == enumC1187a) {
                                return enumC1187a;
                            }
                            str2 = m244q2;
                            i = size;
                            c0059p2 = m881m;
                            str3 = m1620o;
                            c0854f = c0854f4;
                            if (((Boolean) m1751n2).booleanValue()) {
                            }
                        } else {
                            C0057n.f227a.m192x(EnumC0050g.f189f);
                            C0848A c0848a2 = this.f2877k;
                            C0859k c0859k = new C0859k(this.f2876j, 1);
                            this.f2868b = m881m;
                            this.f2869c = m1620o;
                            this.f2873g = 3;
                            m1751n = C0848A.m1751n(c0848a2, "instagram-bulk-scroll", c0859k, this);
                            if (m1751n == enumC1187a) {
                                return enumC1187a;
                            }
                            c0059p = m881m;
                            str = m1620o;
                            if (((Boolean) m1751n).booleanValue()) {
                            }
                        }
                    }
                }
            }
            C0057n.f227a.m182g("Liked-items list is no longer identifiable on a fresh observation.", true);
            C1558t c1558t6 = this.f2874h;
            C0752e c0752e2 = this.f2877k.f2735a;
            String m1620o2 = C0752e.m1620o(m3034D, m1628B);
            Boolean bool6 = Boolean.FALSE;
            c1558t6.f5536b = new C0853e(false, "Stopped safely: the liked-items list is no longer identifiable on the fresh screen.", m1620o2, false, bool6, 8);
            return bool6;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                int i6 = this.f2872f;
                str4 = this.f2869c;
                c0854f2 = (C0854f) this.f2868b;
                AbstractC0730a.m1569P(obj);
                i = i6;
                m1760w = obj;
                c0855g = (C0855g) m1760w;
                if (c0855g.f2786a) {
                    C0057n.f227a.m182g("UI did not settle after Unlike action; item result is unverified.", true);
                    C1558t c1558t7 = this.f2874h;
                    C0752e c0752e3 = this.f2877k.f2735a;
                    String m1620o3 = C0752e.m1620o(c0855g.f2787b, c0855g.f2788c);
                    Boolean bool7 = Boolean.FALSE;
                    c1558t7.f5536b = new C0853e(false, "Stopped: the Instagram list did not settle after the item action; its result is unverified.", m1620o3, false, bool7, 8);
                    return bool7;
                }
                AccessibilityNodeInfo accessibilityNodeInfo = c0855g.f2787b;
                if (accessibilityNodeInfo == null) {
                    accessibilityNodeInfo = this.f2876j.m3034D();
                }
                List<C0854f> list = c0855g.f2788c;
                if (list == null || !list.isEmpty()) {
                    i3 = 0;
                    for (C0854f c0854f6 : list) {
                        if (c0854f6.f2781g) {
                            EnumC2048i[] enumC2048iArr2 = EnumC2048i.f6873b;
                            Pattern compile2 = Pattern.compile("^unlike(?:\\b|\\s)", 66);
                            AbstractC1547i.m3504d("compile(...)", compile2);
                            String obj6 = AbstractC2049j.m4303h1(c0854f6.m1775f()).toString();
                            AbstractC1547i.m3505e("input", obj6);
                            if (compile2.matcher(obj6).find() && (i3 = i3 + 1) < 0) {
                                AbstractC0930j.m1933i0();
                                throw null;
                            }
                        }
                    }
                } else {
                    i3 = 0;
                }
                if (list == null || !list.isEmpty()) {
                    for (C0854f c0854f7 : list) {
                        if (Math.abs(c0854f7.f2780f.centerX() - c0854f2.f2780f.centerX()) <= 80 && Math.abs(c0854f7.f2780f.centerY() - c0854f2.f2780f.centerY()) <= 100 && AbstractC2057r.m4312D0(AbstractC2049j.m4303h1(c0854f7.m1775f()).toString(), "like", true) && !AbstractC2057r.m4312D0(AbstractC2049j.m4303h1(c0854f7.m1775f()).toString(), "unlike", true)) {
                            z2 = true;
                            break;
                        }
                    }
                }
                z2 = false;
                boolean z3 = i3 < i || z2;
                C0057n c0057n6 = C0057n.f227a;
                c0057n6.m185o(AbstractC2059a.m4321e("unlike:", str4), "Before=Unlike; afterCount=" + i3 + "; toggledToLike=" + z2, z3);
                if (z3) {
                    synchronized (c0057n6) {
                        AbstractC1547i.m3505e("identity", str4);
                        if (!AbstractC2049j.m4286Q0(str4)) {
                            C0048e c0048e = C0057n.f228b;
                            if (c0048e != null) {
                                if (c0048e.f172r.add(str4)) {
                                    c0048e.f171q.add(str4);
                                    C0057n.m174n(c0048e);
                                    this.f2875i.f5535b++;
                                    this.f2879m.f165k.add("Unlike ".concat(str4));
                                    if (!this.f2879m.f166l.isEmpty()) {
                                        this.f2879m.f166l.remove(0);
                                    }
                                    c0057n6.m193z(EnumC0050g.f191h, "Verified unlike for item " + this.f2875i.f5535b + ": " + AbstractC2049j.m4302g1(90, str4));
                                    return Boolean.TRUE;
                                }
                            }
                        }
                    }
                }
                c0057n6.m182g("Post-action state could not be verified.", true);
                C1558t c1558t8 = this.f2874h;
                C0752e c0752e4 = this.f2877k.f2735a;
                String m1620o4 = C0752e.m1620o(accessibilityNodeInfo, list);
                Boolean bool8 = Boolean.FALSE;
                c1558t8.f5536b = new C0853e(false, "Stopped: the item's post-action state could not be verified, so it was not marked processed.", m1620o4, false, bool8, 8);
                return bool8;
            }
            if (i4 == 3) {
                String str7 = this.f2869c;
                C0059p c0059p3 = (C0059p) this.f2868b;
                AbstractC0730a.m1569P(obj);
                str = str7;
                c0059p = c0059p3;
                m1751n = obj;
                if (((Boolean) m1751n).booleanValue()) {
                    C0057n c0057n7 = C0057n.f227a;
                    c0057n7.m186p(EnumC0047d.f141f, "Instagram did not accept a scroll gesture");
                    c0057n7.m182g("Instagram did not accept a scroll gesture.", true);
                    C1558t c1558t9 = this.f2874h;
                    Boolean bool9 = Boolean.FALSE;
                    c1558t9.f5536b = new C0853e(false, "Stopped: Instagram could not scroll the liked-items list; completion is unverified.", str, false, bool9, 8);
                    return bool9;
                }
                C0848A c0848a3 = this.f2877k;
                this.f2868b = c0059p;
                this.f2869c = null;
                this.f2873g = 4;
                m1760w2 = c0848a3.m1760w(c0059p, "instagram", 8000L, this);
                if (m1760w2 == enumC1187a) {
                    return enumC1187a;
                }
                c0855g2 = (C0855g) m1760w2;
                AccessibilityNodeInfo accessibilityNodeInfo2 = c0855g2.f2787b;
                List list2 = c0855g2.f2788c;
                C0059p c0059p4 = c0855g2.f2789d;
                if (c0855g2.f2786a) {
                }
                C0057n.f227a.m182g("Fresh Instagram content did not become ready after scrolling.", true);
                C1558t c1558t10 = this.f2874h;
                Boolean bool10 = Boolean.FALSE;
                c1558t10.f5536b = new C0853e(false, "Stopped: the fresh Instagram screen did not become stable after scrolling.", null, false, bool10, 12);
                return bool10;
            }
            if (i4 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C0059p c0059p5 = (C0059p) this.f2868b;
            AbstractC0730a.m1569P(obj);
            c0059p = c0059p5;
            m1760w2 = obj;
            c0855g2 = (C0855g) m1760w2;
            AccessibilityNodeInfo accessibilityNodeInfo22 = c0855g2.f2787b;
            List list22 = c0855g2.f2788c;
            C0059p c0059p42 = c0855g2.f2789d;
            if (c0855g2.f2786a || accessibilityNodeInfo22 == null || c0059p42 == null || c0059p42.f257c == 0) {
                C0057n.f227a.m182g("Fresh Instagram content did not become ready after scrolling.", true);
                C1558t c1558t102 = this.f2874h;
                Boolean bool102 = Boolean.FALSE;
                c1558t102.f5536b = new C0853e(false, "Stopped: the fresh Instagram screen did not become stable after scrolling.", null, false, bool102, 12);
                return bool102;
            }
            if (c0059p.m196c(c0059p42)) {
                C1557s c1557s = this.f2880n;
                int i7 = c1557s.f5535b;
                c1557s.f5535b = i7 + 1;
                AbstractC1382f.m3302b(i7);
            } else {
                this.f2880n.f5535b = 0;
            }
            C0057n c0057n8 = C0057n.f227a;
            CharSequence packageName3 = accessibilityNodeInfo22.getPackageName();
            String obj7 = packageName3 != null ? packageName3.toString() : null;
            C0752e c0752e5 = this.f2877k.f2735a;
            c0057n8.m184k(c0059p42, obj7, C0752e.m1620o(accessibilityNodeInfo22, list22));
            C0048e c0048e2 = C0057n.f228b;
            if (c0048e2 != null) {
                c0048e2.f146B = this.f2880n.f5535b;
            }
            if (this.f2880n.f5535b < 2) {
                return Boolean.TRUE;
            }
            if (this.f2875i.f5535b == 0 && this.f2879m.f172r.isEmpty()) {
                c0057n8.m186p(EnumC0047d.f142g, "Reached a stable viewport without verifying any item actions");
                c0057n8.m182g("No item was verifiably unliked before the list stopped progressing.", true);
                C1558t c1558t11 = this.f2874h;
                C0752e c0752e6 = this.f2877k.f2735a;
                String m1620o5 = C0752e.m1620o(accessibilityNodeInfo22, list22);
                Boolean bool11 = Boolean.FALSE;
                c1558t11.f5536b = new C0853e(false, "Reached an unchanged viewport, but no item was verifiably unliked; completion is not claimed.", m1620o5, false, bool11, 8);
                return bool11;
            }
            List m1931g0 = AbstractC0930j.m1931g0("end of list", "no more posts", "no more reels", "you've seen all", "you have seen all", "you're all caught up", "you are all caught up", "nothing to show");
            if (!list22.isEmpty()) {
                Iterator it4 = list22.iterator();
                while (it4.hasNext()) {
                    String m1775f2 = ((C0854f) it4.next()).m1775f();
                    Locale locale3 = Locale.ROOT;
                    String m244q3 = AbstractC0087a.m244q(locale3, "ROOT", m1775f2, locale3, "toLowerCase(...)");
                    if (!m1931g0.isEmpty()) {
                        Iterator it5 = m1931g0.iterator();
                        while (it5.hasNext()) {
                            if (AbstractC2049j.m4276G0(m244q3, (CharSequence) it5.next(), false)) {
                                C0057n c0057n9 = C0057n.f227a;
                                c0057n9.m186p(EnumC0047d.f140e, "Explicit Instagram end marker visible after two stable post-scroll observations; " + this.f2879m.f172r.size() + " unique item(s) were individually verified");
                                c0057n9.m180d("Observe and process matching items", this.f2879m.f172r.size() + " unique item(s) were verified individually", true);
                                c0057n9.m180d("Scroll and wait for more items", "Explicit end marker visible after fresh post-scroll observations", true);
                                c0057n9.m180d("Verify list end and results", AbstractC0087a.m238k(this.f2879m.f172r.size(), "End marker and ", " verified item(s)"), true);
                                c0057n9.m183h(EnumC0050g.f196m, null);
                                C1558t c1558t12 = this.f2874h;
                                String m238k2 = AbstractC0087a.m238k(this.f2879m.f172r.size(), "Verified Instagram's end-of-list marker after processing ", " item(s).");
                                C0752e c0752e7 = this.f2877k.f2735a;
                                c1558t12.f5536b = new C0853e(true, m238k2, C0752e.m1620o(accessibilityNodeInfo22, list22), false, Boolean.TRUE, 8);
                                return Boolean.FALSE;
                            }
                        }
                    }
                }
            }
            C0057n c0057n10 = C0057n.f227a;
            c0057n10.m186p(EnumC0047d.f141f, "Repeated scroll produced no movement, but the screen exposes no explicit end-of-content marker");
            c0057n10.m182g("Instagram stopped scrolling, but the UI did not prove the end of the liked-items list.", true);
            C1558t c1558t13 = this.f2874h;
            C0752e c0752e8 = this.f2877k.f2735a;
            String m1620o6 = C0752e.m1620o(accessibilityNodeInfo22, list22);
            Boolean bool12 = Boolean.FALSE;
            c1558t13.f5536b = new C0853e(false, "Stopped safely after repeated no-progress observations. Instagram did not expose evidence that this is the end of the full liked-items list, so I cannot claim all items were processed.", m1620o6, false, bool12, 8);
            return bool12;
        }
        int i8 = this.f2872f;
        String str8 = this.f2871e;
        C0854f c0854f8 = this.f2870d;
        String str9 = this.f2869c;
        C0059p c0059p6 = (C0059p) this.f2868b;
        AbstractC0730a.m1569P(obj);
        i = i8;
        str2 = str8;
        c0854f = c0854f8;
        str3 = str9;
        c0059p2 = c0059p6;
        m1751n2 = obj;
        if (((Boolean) m1751n2).booleanValue()) {
            C0057n c0057n11 = C0057n.f227a;
            c0057n11.m185o("unlike:" + str2, "UI action was not dispatched", false);
            c0057n11.m182g("Could not dispatch the Unlike action.", false);
            C1558t c1558t14 = this.f2874h;
            Boolean bool13 = Boolean.FALSE;
            c1558t14.f5536b = new C0853e(false, "Could not safely dispatch the Unlike action; stopped.", str3, false, bool13, 8);
            return bool13;
        }
        C0848A c0848a4 = this.f2877k;
        this.f2868b = c0854f;
        this.f2869c = str2;
        this.f2870d = null;
        this.f2871e = null;
        this.f2872f = i;
        this.f2873g = 2;
        m1760w = c0848a4.m1760w(c0059p2, "instagram", 6000L, this);
        if (m1760w == enumC1187a) {
            return enumC1187a;
        }
        str4 = str2;
        c0854f2 = c0854f;
        c0855g = (C0855g) m1760w;
        if (c0855g.f2786a) {
        }
    }
}
