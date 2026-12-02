package p006B1;

import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.room.RoomSQLiteQuery;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p007B2.AbstractC0071e;
import p007B2.C0070d;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0931k;
import p088Y1.C0938r;
import p092a.AbstractC0979a;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p133k2.InterfaceC1528l;
import p133k2.InterfaceC1533q;
import p135l0.C1606d;
import p152p2.C1950b;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p164t.AbstractC2059a;
import p178w2.AbstractC2265r;
import p178w2.C2269v;

/* renamed from: B1.n */
/* loaded from: classes.dex */
public final class C0057n {

    /* renamed from: a */
    public static final C0057n f227a = new C0057n();

    /* renamed from: b */
    public static volatile C0048e f228b;

    /* renamed from: c */
    public static final C2269v f229c;

    /* renamed from: d */
    public static final C1606d f230d;

    /* renamed from: e */
    public static final C2269v f231e;

    /* renamed from: f */
    public static final C2269v f232f;

    /* renamed from: g */
    public static volatile boolean f233g;

    /* renamed from: h */
    public static final C0070d f234h;

    static {
        C2269v m4744b = AbstractC2265r.m4744b(null);
        f229c = m4744b;
        f230d = new C1606d(11, m4744b);
        f231e = AbstractC2265r.m4744b(Boolean.FALSE);
        f232f = AbstractC2265r.m4744b(0L);
        f234h = AbstractC0071e.m210a();
    }

    /* renamed from: f */
    public static String m169f(String str) {
        return AbstractC2049j.m4276G0(str, "Open", false) ? "Expected app is confirmed in the foreground" : AbstractC2049j.m4276G0(str, "liked", false) ? "The liked-items list is identified" : AbstractC2049j.m4276G0(str, "process", false) ? "Each processed item has a verified post-action state" : AbstractC2049j.m4276G0(str, "Scroll", false) ? "Fresh content is observed or end evidence is established" : AbstractC2049j.m4276G0(str, "Search", false) ? "The requested search query is visible in fresh results" : AbstractC2049j.m4276G0(str, "Select", false) ? "One unambiguous requested track is selected" : AbstractC2049j.m4276G0(str, "playback", true) ? "Requested track and active playback are visible" : AbstractC2049j.m4276G0(str, "Verify", false) ? "The requested outcome has local evidence" : "The expected result is visible in a fresh observation";
    }

    /* renamed from: i */
    public static boolean m170i() {
        C0048e c0048e = f228b;
        return c0048e != null && c0048e.f154J;
    }

    /* renamed from: j */
    public static String m171j(String str) {
        AbstractC1547i.m3505e("goal", str);
        String lowerCase = AbstractC2049j.m4303h1(str).toString().toLowerCase(Locale.ROOT);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        Pattern compile = Pattern.compile("\\s+");
        AbstractC1547i.m3504d("compile(...)", compile);
        String replaceAll = compile.matcher(lowerCase).replaceAll(" ");
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        return replaceAll;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: l */
    public static String m172l(String str, String str2) {
        switch (str.hashCode()) {
            case -2105693468:
                if (str.equals("Open Spotify")) {
                    return "Bring Spotify to the foreground and confirm it is active.";
                }
                break;
            case -1809036620:
                if (str.equals("Select one unique match")) {
                    return "Select only a uniquely supported match; stop if results are ambiguous.";
                }
                break;
            case -1205800752:
                if (str.equals("Navigate to liked content")) {
                    return "Reach an identifiable liked-items list before changing items.";
                }
                break;
            case -863432261:
                if (str.equals("Observe and process matching items")) {
                    return "Resolve each item from a fresh accessibility observation and verify each change.";
                }
                break;
            case -640962309:
                if (str.equals("Scroll and wait for more items")) {
                    return "Scroll only after visible matches are handled, then wait for fresh content.";
                }
                break;
            case 309881180:
                if (str.equals("Open Instagram")) {
                    return "Bring Instagram to the foreground and confirm it is active.";
                }
                break;
            case 354086357:
                if (str.equals("Understand goal")) {
                    return "Classify the request and identify the requested outcome.";
                }
                break;
            case 870956091:
                if (str.equals("Search for the requested track")) {
                    return "Search the exact requested title and inspect current results.";
                }
                break;
            case 1825660354:
                if (str.equals("Verify playback")) {
                    return "Confirm the requested track and active playback state are visible.";
                }
                break;
        }
        return AbstractC2059a.m4321e("Execute and verify the user's request: ", str2);
    }

    /* renamed from: m */
    public static List m173m(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        return (AbstractC2049j.m4276G0(lowerCase, "instagram", false) && (AbstractC2049j.m4276G0(lowerCase, "unlike", false) || AbstractC2049j.m4276G0(lowerCase, "liked", false))) ? AbstractC0930j.m1931g0("Understand goal", "Open Instagram", "Navigate to liked content", "Observe and process matching items", "Scroll and wait for more items", "Verify list end and results") : (AbstractC2049j.m4276G0(lowerCase, "spotify", false) && (AbstractC2049j.m4276G0(lowerCase, "play", false) || AbstractC2049j.m4276G0(lowerCase, "find", false) || AbstractC2049j.m4276G0(lowerCase, "search", false))) ? AbstractC0930j.m1931g0("Understand goal", "Open Spotify", "Search for the requested track", "Select one unique match", "Verify playback") : AbstractC0930j.m1931g0("Understand goal", "Open or confirm the target app", "Perform the requested action", "Verify the resulting state");
    }

    /* renamed from: n */
    public static void m174n(C0048e c0048e) {
        int i;
        List list = c0048e.f167m;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((C0064u) it.next()).f285d == EnumC0065v.f298g && (i = i + 1) < 0) {
                    AbstractC0930j.m1933i0();
                    throw null;
                }
            }
        } else {
            i = 0;
        }
        int size = c0048e.f167m.isEmpty() ? 0 : (i * 100) / c0048e.f167m.size();
        C2269v c2269v = f229c;
        String str = c0048e.f155a;
        String str2 = c0048e.f156b;
        String str3 = c0048e.f157c;
        String m1923u0 = AbstractC0929i.m1923u0(c0048e.f163i, " → ", null, null, null, 62);
        String str4 = c0048e.f168n;
        List m1913E0 = AbstractC0929i.m1913E0(c0048e.f167m);
        List list2 = c0048e.f167m;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((C0064u) obj).f285d == EnumC0065v.f298g) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC0931k.m1935k0(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C0064u) it2.next()).f283b);
        }
        List list3 = c0048e.f167m;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list3) {
            if (((C0064u) obj2).f285d != EnumC0065v.f298g) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC0931k.m1935k0(arrayList3));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((C0064u) it3.next()).f283b);
        }
        c2269v.m4751g(new C0058o(str, str2, str3, m1923u0, str4, m1913E0, arrayList2, arrayList4, AbstractC0929i.m1915G0(c0048e.f171q), c0048e.f176v, c0048e.f173s, c0048e.f174t, c0048e.f150F.name(), size, c0048e.f179y, c0048e.f169o, c0048e.f149E, c0048e.f154J, c0048e.f170p, c0048e.f151G));
    }

    /* renamed from: s */
    public static void m175s(C0048e c0048e, C0064u c0064u) {
        Iterator it = c0048e.f167m.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (AbstractC1547i.m3501a(((C0064u) it.next()).f282a, c0064u.f282a)) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            c0048e.f167m.set(i, c0064u);
        }
    }

    /* renamed from: t */
    public static void m176t() {
        C0048e c0048e = f228b;
        if (c0048e == null) {
            return;
        }
        c0048e.f154J = true;
        c0048e.f150F = EnumC0050g.f198o;
        f231e.m4751g(Boolean.FALSE);
        C2269v c2269v = f232f;
        c2269v.m4751g(Long.valueOf(((Number) c2269v.m4750f()).longValue() + 1));
        Iterator it = AbstractC0930j.m1929e0(c0048e.f167m).iterator();
        while (((C1950b) it).f6618d) {
            int m4194a = ((C1950b) it).m4194a();
            C0064u c0064u = (C0064u) c0048e.f167m.get(m4194a);
            if (!AbstractC0928h.m1908d0(new EnumC0065v[]{EnumC0065v.f298g, EnumC0065v.f301j}).contains(c0064u.f285d)) {
                c0048e.f167m.set(m4194a, C0064u.m200a(c0064u, EnumC0065v.f302k, null, 0, null, null, "Task cancelled", 1015));
            }
        }
        C0070d c0070d = C0062s.f273a;
        C0062s.m197a();
        m174n(c0048e);
        Log.i("AgentTaskEngine", "Task " + c0048e.f155a + " cancellation requested");
    }

    /* renamed from: y */
    public static void m177y(C0048e c0048e) {
        Object obj;
        if (c0048e.f168n != null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List list = c0048e.f167m;
        for (Object obj2 : list) {
            if (((C0064u) obj2).f285d == EnumC0065v.f298g) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC0931k.m1935k0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C0064u) it.next()).f282a);
        }
        Set m1915G0 = AbstractC0929i.m1915G0(arrayList2);
        Iterator it2 = list.iterator();
        loop2: while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            C0064u c0064u = (C0064u) obj;
            if (AbstractC0928h.m1908d0(new EnumC0065v[]{EnumC0065v.f293b, EnumC0065v.f294c}).contains(c0064u.f285d)) {
                List list2 = c0064u.f286e;
                if (list2 != null && list2.isEmpty()) {
                    break;
                }
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    if (!m1915G0.contains((String) it3.next())) {
                        break;
                    }
                }
                break loop2;
            }
        }
        C0064u c0064u2 = (C0064u) obj;
        if (c0064u2 == null) {
            return;
        }
        EnumC0065v enumC0065v = EnumC0065v.f295d;
        Long l3 = c0064u2.f290i;
        C0064u m200a = C0064u.m200a(c0064u2, enumC0065v, null, 0, Long.valueOf(l3 != null ? l3.longValue() : System.currentTimeMillis()), null, null, 1783);
        m175s(c0048e, m200a);
        c0048e.f168n = m200a.f282a;
        c0048e.f164j = m200a.f283b;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m178a(AbstractC1379c abstractC1379c) {
        C0052i c0052i;
        int i;
        C0057n c0057n;
        if (abstractC1379c instanceof C0052i) {
            c0052i = (C0052i) abstractC1379c;
            int i3 = c0052i.f207e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0052i.f207e = i3 - Integer.MIN_VALUE;
                Object obj = c0052i.f205c;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c0052i.f207e;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    c0057n = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0057n = c0052i.f204b;
                    AbstractC0730a.m1569P(obj);
                }
                while (((Boolean) f231e.m4750f()).booleanValue()) {
                    c0057n.getClass();
                    if (m170i()) {
                        break;
                    }
                    C2269v c2269v = f232f;
                    C0053j c0053j = new C0053j(((Number) c2269v.m4750f()).longValue(), null);
                    c0052i.f204b = c0057n;
                    c0052i.f207e = 1;
                    if (AbstractC2265r.m4747e(c2269v, c0053j, c0052i) == enumC1187a) {
                        return enumC1187a;
                    }
                }
                c0057n.getClass();
                return Boolean.valueOf(!m170i());
            }
        }
        c0052i = new C0052i(this, abstractC1379c);
        Object obj2 = c0052i.f205c;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0052i.f207e;
        if (i != 0) {
        }
        while (((Boolean) f231e.m4750f()).booleanValue()) {
        }
        c0057n.getClass();
        return Boolean.valueOf(!m170i());
    }

    /* renamed from: b */
    public final synchronized C0048e m179b(String str, String str2) {
        EnumC0051h enumC0051h;
        AbstractC1547i.m3505e("goal", str);
        AbstractC1547i.m3505e("scope", str2);
        C0048e c0048e = f228b;
        if (c0048e != null && !AbstractC0928h.m1908d0(new EnumC0050g[]{EnumC0050g.f196m, EnumC0050g.f197n, EnumC0050g.f198o}).contains(c0048e.f150F) && (AbstractC2049j.m4286Q0(str) || AbstractC1547i.m3501a(c0048e.f157c, m171j(str)))) {
            return c0048e;
        }
        C0062s.f274b.set(false);
        long incrementAndGet = C0062s.f275c.incrementAndGet();
        String m171j = m171j(str);
        List list = C0063t.f276f;
        if (AbstractC0415l.m957a0(str).f278b) {
            enumC0051h = EnumC0051h.f201c;
        } else {
            List m1931g0 = AbstractC0930j.m1931g0("search", "find", "look for", "find me", "dhoondh", "dhundo", "talaash");
            if (!m1931g0.isEmpty()) {
                Iterator it = m1931g0.iterator();
                while (it.hasNext()) {
                    if (AbstractC2049j.m4276G0(m171j, (String) it.next(), false)) {
                        enumC0051h = EnumC0051h.f202d;
                        break;
                    }
                }
            }
            enumC0051h = EnumC0051h.f200b;
        }
        EnumC0051h enumC0051h2 = enumC0051h;
        String uuid = UUID.randomUUID().toString();
        AbstractC1547i.m3504d("toString(...)", uuid);
        C0048e c0048e2 = new C0048e(uuid, str, m171j, enumC0051h2, str2, incrementAndGet);
        List m173m = m173m(str);
        c0048e2.f163i.addAll(m173m);
        int i = 0;
        for (Object obj : m173m) {
            int i3 = i + 1;
            Long l3 = null;
            if (i < 0) {
                AbstractC0930j.m1934j0();
                throw null;
            }
            String str3 = (String) obj;
            List list2 = c0048e2.f167m;
            String m172l = m172l(str3, str);
            EnumC0065v enumC0065v = i == 0 ? EnumC0065v.f298g : EnumC0065v.f293b;
            List m2020C = i == 0 ? C0938r.f3124b : AbstractC0979a.m2020C(((C0064u) c0048e2.f167m.get(i - 1)).f282a);
            String m169f = m169f(str3);
            String str4 = i == 0 ? "Goal parsed and task scope classified" : null;
            Long valueOf = i == 0 ? Long.valueOf(c0048e2.f148D) : null;
            if (i == 0) {
                l3 = Long.valueOf(c0048e2.f148D);
            }
            list2.add(new C0064u(str3, m172l, enumC0065v, m2020C, m169f, str4, valueOf, l3, 1153));
            i = i3;
        }
        List list3 = c0048e2.f165k;
        String str5 = (String) AbstractC0929i.m1919q0(m173m);
        if (str5 == null) {
            str5 = GeminiConstants.RELEASE_API_KEY;
        }
        list3.add(str5);
        c0048e2.f166l.addAll(AbstractC0929i.m1917o0(m173m, 1));
        f228b = c0048e2;
        f231e.m4751g(Boolean.FALSE);
        f233g = false;
        m177y(c0048e2);
        m174n(c0048e2);
        return c0048e2;
    }

    /* renamed from: d */
    public final synchronized void m180d(String str, String str2, boolean z2) {
        Object obj;
        try {
            AbstractC1547i.m3505e("result", str2);
            C0048e c0048e = f228b;
            if (c0048e == null) {
                return;
            }
            Iterator it = c0048e.f167m.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (AbstractC2057r.m4316z0(((C0064u) obj).f283b, str)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            C0064u c0064u = (C0064u) obj;
            if (c0064u == null) {
                return;
            }
            if (!z2) {
                m175s(c0048e, C0064u.m200a(c0064u, EnumC0065v.f299h, str2, 0, null, null, str2, 951));
                c0048e.f169o++;
                m174n(c0048e);
                return;
            }
            List list = c0048e.f167m;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((C0064u) obj2).f285d == EnumC0065v.f298g) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC0931k.m1935k0(arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C0064u) it2.next()).f282a);
            }
            Set m1915G0 = AbstractC0929i.m1915G0(arrayList2);
            List list2 = c0064u.f286e;
            if (list2 == null || !list2.isEmpty()) {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    if (!m1915G0.contains((String) it3.next())) {
                        return;
                    }
                }
            }
            m175s(c0048e, C0064u.m200a(c0064u, EnumC0065v.f298g, str2, 0, null, Long.valueOf(System.currentTimeMillis()), null, 439));
            if (!c0048e.f165k.contains(c0064u.f283b)) {
                c0048e.f165k.add(c0064u.f283b);
            }
            c0048e.f166l.remove(c0064u.f283b);
            if (AbstractC1547i.m3501a(c0048e.f168n, c0064u.f282a)) {
                c0048e.f168n = null;
            }
            m177y(c0048e);
            c0048e.f149E = System.currentTimeMillis();
            m174n(c0048e);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m181e(String str, InterfaceC1528l interfaceC1528l, AbstractC1379c abstractC1379c) {
        C0054k c0054k;
        Object obj;
        int i;
        C0057n c0057n;
        String str2;
        C0048e c0048e;
        String str3;
        C0057n c0057n2;
        boolean m3501a;
        if (abstractC1379c instanceof C0054k) {
            c0054k = (C0054k) abstractC1379c;
            int i3 = c0054k.f216h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0054k.f216h = i3 - Integer.MIN_VALUE;
                obj = c0054k.f214f;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c0054k.f216h;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    C0048e c0048e2 = f228b;
                    if (c0048e2 != null && c0048e2.f154J) {
                        return Boolean.FALSE;
                    }
                    if ((c0048e2 != null ? c0048e2.f150F : null) == EnumC0050g.f195l) {
                        return Boolean.FALSE;
                    }
                    c0054k.f210b = this;
                    c0054k.f211c = str;
                    c0054k.f212d = interfaceC1528l;
                    c0054k.f213e = c0048e2;
                    c0054k.f216h = 1;
                    Object m178a = m178a(c0054k);
                    if (m178a == enumC1187a) {
                        return enumC1187a;
                    }
                    c0057n = this;
                    str2 = str;
                    c0048e = c0048e2;
                    obj = m178a;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0048e = (C0048e) c0054k.f212d;
                        str3 = c0054k.f211c;
                        c0057n2 = c0054k.f210b;
                        AbstractC0730a.m1569P(obj);
                        m3501a = AbstractC1547i.m3501a(obj, Boolean.TRUE);
                        if (!m3501a && c0048e != null && !c0048e.f154J) {
                            synchronized (c0057n2) {
                                C0048e c0048e3 = f228b;
                                if (c0048e3 != null) {
                                    if (!AbstractC1547i.m3501a(c0048e3.f155a, c0048e.f155a)) {
                                        c0048e3 = null;
                                    }
                                    if (c0048e3 != null) {
                                        c0048e3.f147C++;
                                        c0048e3.f173s = str3;
                                        c0048e3.f174t = "UI mutation was rejected, cancelled, or failed before verification";
                                        c0048e3.f175u = false;
                                        c0048e3.f150F = EnumC0050g.f193j;
                                    }
                                }
                            }
                        }
                        synchronized (c0057n2) {
                            if (c0048e != null) {
                                C0048e c0048e4 = f228b;
                                if (AbstractC1547i.m3501a(c0048e4 != null ? c0048e4.f155a : null, c0048e.f155a)) {
                                    m174n(c0048e);
                                }
                            }
                        }
                        return Boolean.valueOf(m3501a);
                    }
                    c0048e = c0054k.f213e;
                    interfaceC1528l = (InterfaceC1528l) c0054k.f212d;
                    str2 = c0054k.f211c;
                    c0057n = c0054k.f210b;
                    AbstractC0730a.m1569P(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return Boolean.FALSE;
                }
                if (c0048e != null && f233g) {
                    C0059p c0059p = c0048e.f177w;
                    C0752e c0752e = JarvisAccessibilityService.f4595v;
                    JarvisAccessibilityService jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
                    AccessibilityNodeInfo m3034D = jarvisAccessibilityService != null ? jarvisAccessibilityService.m3034D() : null;
                    if (m3034D == null) {
                        return Boolean.FALSE;
                    }
                    C0059p m881m = AbstractC0407d.m881m(m3034D);
                    CharSequence packageName = m3034D.getPackageName();
                    c0057n.m184k(m881m, packageName != null ? packageName.toString() : null, "Fresh accessibility observation after resume");
                    f233g = false;
                    if (c0059p != null && !m881m.m196c(c0059p)) {
                        c0048e.f173s = str2;
                        c0048e.f174t = "Action rejected because the UI changed while paused; target must be resolved again from the fresh screen";
                        c0048e.f175u = false;
                        c0048e.f150F = EnumC0050g.f192i;
                        c0048e.f169o++;
                        m174n(c0048e);
                        return Boolean.FALSE;
                    }
                }
                if (c0048e != null && !AbstractC0928h.m1908d0(new EnumC0050g[]{EnumC0050g.f196m, EnumC0050g.f197n, EnumC0050g.f198o}).contains(c0048e.f150F)) {
                    c0048e.f150F = EnumC0050g.f189f;
                }
                C0070d c0070d = C0062s.f273a;
                Long l3 = c0048e != null ? new Long(c0048e.f160f) : null;
                C0055l c0055l = new C0055l(interfaceC1528l, null);
                c0054k.f210b = c0057n;
                c0054k.f211c = str2;
                c0054k.f212d = c0048e;
                c0054k.f213e = null;
                c0054k.f216h = 2;
                obj = C0062s.m198b(str2, l3, c0055l, c0054k);
                if (obj == enumC1187a) {
                    return enumC1187a;
                }
                str3 = str2;
                c0057n2 = c0057n;
                m3501a = AbstractC1547i.m3501a(obj, Boolean.TRUE);
                if (!m3501a) {
                    synchronized (c0057n2) {
                    }
                }
                synchronized (c0057n2) {
                }
            }
        }
        c0054k = new C0054k(this, abstractC1379c);
        obj = c0054k.f214f;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0054k.f216h;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* renamed from: g */
    public final synchronized void m182g(String str, boolean z2) {
        Object obj;
        try {
            AbstractC1547i.m3505e("reason", str);
            C0048e c0048e = f228b;
            if (c0048e == null) {
                return;
            }
            Iterator it = c0048e.f167m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (AbstractC1547i.m3501a(((C0064u) obj).f282a, c0048e.f168n)) {
                        break;
                    }
                }
            }
            C0064u c0064u = (C0064u) obj;
            if (c0064u != null && c0064u.f285d != EnumC0065v.f298g) {
                m175s(c0048e, C0064u.m200a(c0064u, z2 ? EnumC0065v.f300i : EnumC0065v.f299h, null, c0064u.f289h + 1, null, null, str, 887));
            }
            c0048e.f179y++;
            c0048e.f169o++;
            c0048e.f151G = str;
            c0048e.f150F = z2 ? EnumC0050g.f195l : EnumC0050g.f193j;
            m174n(c0048e);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: h */
    public final synchronized boolean m183h(EnumC0050g enumC0050g, String str) {
        Object obj;
        EnumC0047d enumC0047d;
        try {
            C0048e c0048e = f228b;
            if (c0048e == null) {
                return false;
            }
            boolean z2 = c0048e.f158d == EnumC0051h.f201c && c0048e.f152H == EnumC0047d.f140e && !c0048e.f172r.isEmpty();
            EnumC0050g enumC0050g2 = EnumC0050g.f196m;
            if (enumC0050g == enumC0050g2 && (enumC0047d = c0048e.f152H) != EnumC0047d.f138c && !z2) {
                c0048e.f151G = "Completion rejected: local goal evidence is " + enumC0047d + ".";
                return false;
            }
            c0048e.f150F = enumC0050g;
            c0048e.f151G = str;
            if (enumC0050g == enumC0050g2) {
                c0048e.f170p = c0048e.f153I;
                Iterator it = AbstractC0930j.m1929e0(c0048e.f167m).iterator();
                while (((C1950b) it).f6618d) {
                    int m4194a = ((C1950b) it).m4194a();
                    C0064u c0064u = (C0064u) c0048e.f167m.get(m4194a);
                    EnumC0065v enumC0065v = c0064u.f285d;
                    if (enumC0065v == EnumC0065v.f295d || enumC0065v == EnumC0065v.f297f) {
                        c0048e.f167m.set(m4194a, C0064u.m200a(c0064u, EnumC0065v.f298g, c0048e.f153I, 0, null, Long.valueOf(System.currentTimeMillis()), null, 1463));
                        if (!c0048e.f165k.contains(c0064u.f283b)) {
                            c0048e.f165k.add(c0064u.f283b);
                        }
                    }
                }
            } else if (enumC0050g == EnumC0050g.f197n || enumC0050g == EnumC0050g.f195l) {
                Iterator it2 = c0048e.f167m.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (!AbstractC0928h.m1908d0(new EnumC0065v[]{EnumC0065v.f298g, EnumC0065v.f302k}).contains(((C0064u) obj).f285d)) {
                        break;
                    }
                }
                C0064u c0064u2 = (C0064u) obj;
                if (c0064u2 != null) {
                    m175s(c0048e, C0064u.m200a(c0064u2, enumC0050g == EnumC0050g.f195l ? EnumC0065v.f300i : EnumC0065v.f301j, null, 0, null, null, str, 1015));
                }
            }
            m174n(c0048e);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: k */
    public final synchronized void m184k(C0059p c0059p, String str, String str2) {
        try {
            C0048e c0048e = f228b;
            if (c0048e == null) {
                return;
            }
            C0059p c0059p2 = c0048e.f177w;
            c0048e.f178x = c0059p2;
            c0048e.f177w = c0059p;
            c0048e.f161g = str;
            c0048e.f176v = str2;
            if (c0059p != null && c0059p2 != null && !c0059p2.m196c(c0059p)) {
                c0048e.f146B = 0;
                c0048e.f149E = System.currentTimeMillis();
            }
            m174n(c0048e);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: o */
    public final synchronized void m185o(String str, String str2, boolean z2) {
        try {
            AbstractC1547i.m3505e("action", str);
            AbstractC1547i.m3505e("result", str2);
            C0048e c0048e = f228b;
            if (c0048e == null) {
                return;
            }
            c0048e.f173s = str;
            c0048e.f174t = str2;
            c0048e.f175u = z2;
            if (z2) {
                c0048e.f147C = 0;
                c0048e.f149E = System.currentTimeMillis();
            } else {
                c0048e.f147C++;
            }
            m174n(c0048e);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: p */
    public final synchronized void m186p(EnumC0047d enumC0047d, String str) {
        try {
            AbstractC1547i.m3505e("detail", str);
            C0048e c0048e = f228b;
            if (c0048e != null) {
                c0048e.f152H = enumC0047d;
                c0048e.f153I = str;
                if (enumC0047d != EnumC0047d.f138c && enumC0047d != EnumC0047d.f140e) {
                    str = null;
                }
                c0048e.f170p = str;
                m174n(c0048e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (p163s2.AbstractC2049j.m4276G0(r3, "foreground", false) == false) goto L64;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m187q(String str, String str2, boolean z2) {
        Object obj;
        try {
            AbstractC1547i.m3505e("action", str);
            C0048e c0048e = f228b;
            if (c0048e == null) {
                return;
            }
            c0048e.f173s = str;
            c0048e.f174t = str2;
            c0048e.f175u = z2;
            Iterator it = c0048e.f167m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (AbstractC1547i.m3501a(((C0064u) obj).f282a, c0048e.f168n)) {
                        break;
                    }
                }
            }
            C0064u c0064u = (C0064u) obj;
            if (c0064u == null) {
                m174n(c0048e);
                return;
            }
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
            String lowerCase2 = c0064u.f283b.toLowerCase(locale);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
            boolean z3 = false;
            if (AbstractC2049j.m4276G0(lowerCase, "open_app", false)) {
                if (!AbstractC2049j.m4276G0(lowerCase2, "open", false)) {
                }
                z3 = true;
            } else {
                if (!AbstractC2049j.m4276G0(lowerCase, "search", false) && !AbstractC2049j.m4276G0(lowerCase, "type_text", false)) {
                    if (!AbstractC2049j.m4276G0(lowerCase, "scroll", false)) {
                    }
                }
                if (!AbstractC2049j.m4276G0(lowerCase2, "search", false)) {
                    if (AbstractC2049j.m4276G0(lowerCase2, "find", false)) {
                    }
                }
                z3 = true;
            }
            if (z3 && z2) {
                m175s(c0048e, C0064u.m200a(c0064u, EnumC0065v.f298g, str2, 0, null, Long.valueOf(System.currentTimeMillis()), null, 439));
                if (!c0048e.f165k.contains(c0064u.f283b)) {
                    c0048e.f165k.add(c0064u.f283b);
                }
                c0048e.f166l.remove(c0064u.f283b);
                c0048e.f168n = null;
                m177y(c0048e);
                c0048e.f149E = System.currentTimeMillis();
            } else if (z3 && !z2) {
                int i = c0064u.f289h + 1;
                m175s(c0048e, C0064u.m200a(c0064u, i >= 3 ? EnumC0065v.f300i : EnumC0065v.f299h, null, i, null, null, str2, 887));
                c0048e.f179y++;
                if (i >= 3) {
                    c0048e.f150F = EnumC0050g.f195l;
                } else {
                    c0048e.f169o++;
                }
            }
            m174n(c0048e);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: r */
    public final synchronized void m188r(List list) {
        Object obj;
        List list2;
        try {
            C0048e c0048e = f228b;
            if (c0048e == null) {
                return;
            }
            List list3 = c0048e.f167m;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list3) {
                if (((C0064u) obj2).f285d == EnumC0065v.f298g) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC0931k.m1935k0(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C0064u) it.next()).f283b);
            }
            Set m1915G0 = AbstractC0929i.m1915G0(arrayList2);
            ArrayList arrayList3 = new ArrayList(AbstractC0931k.m1935k0(arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((C0064u) it2.next()).f283b);
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : list) {
                if (!m1915G0.contains((String) obj3)) {
                    arrayList4.add(obj3);
                }
            }
            List m1916n0 = AbstractC0929i.m1916n0(AbstractC0929i.m1925w0(arrayList3, arrayList4));
            c0048e.f163i.clear();
            c0048e.f163i.addAll(m1916n0);
            c0048e.f167m.clear();
            Iterator it3 = m1916n0.iterator();
            int i = 0;
            while (true) {
                if (!it3.hasNext()) {
                    c0048e.f165k.clear();
                    List list4 = c0048e.f165k;
                    ArrayList arrayList5 = new ArrayList(AbstractC0931k.m1935k0(arrayList));
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(((C0064u) it4.next()).f283b);
                    }
                    list4.addAll(arrayList5);
                    c0048e.f166l.clear();
                    List list5 = c0048e.f166l;
                    List list6 = c0048e.f167m;
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj4 : list6) {
                        if (((C0064u) obj4).f285d != EnumC0065v.f298g) {
                            arrayList6.add(obj4);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList(AbstractC0931k.m1935k0(arrayList6));
                    Iterator it5 = arrayList6.iterator();
                    while (it5.hasNext()) {
                        arrayList7.add(((C0064u) it5.next()).f283b);
                    }
                    list5.addAll(arrayList7);
                    c0048e.f168n = null;
                    m177y(c0048e);
                    m174n(c0048e);
                    return;
                }
                Object next = it3.next();
                int i3 = i + 1;
                if (i < 0) {
                    AbstractC0930j.m1934j0();
                    throw null;
                }
                String str = (String) next;
                Iterator it6 = arrayList.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        obj = it6.next();
                        if (AbstractC1547i.m3501a(((C0064u) obj).f283b, str)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                C0064u c0064u = (C0064u) obj;
                List list7 = c0048e.f167m;
                AbstractC1547i.m3505e("<this>", list7);
                C0064u c0064u2 = (C0064u) (list7.isEmpty() ? null : list7.get(list7.size() - 1));
                String str2 = c0064u2 != null ? c0064u2.f282a : null;
                List list8 = c0048e.f167m;
                if (c0064u == null) {
                    String m172l = m172l(str, c0048e.f156b);
                    if (i != 0 && str2 != null) {
                        list2 = AbstractC0979a.m2020C(str2);
                        c0064u = new C0064u(str, m172l, null, list2, m169f(str), null, null, null, 1993);
                    }
                    list2 = C0938r.f3124b;
                    c0064u = new C0064u(str, m172l, null, list2, m169f(str), null, null, null, 1993);
                }
                list8.add(c0064u);
                i = i3;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: u */
    public final synchronized void m189u() {
        C0048e c0048e = f228b;
        if (c0048e != null) {
            c0048e.f154J = true;
        }
        C0070d c0070d = C0062s.f273a;
        C0062s.m197a();
        f228b = null;
        f229c.m4751g(null);
        f231e.m4751g(Boolean.FALSE);
        f233g = false;
        C2269v c2269v = f232f;
        c2269v.m4751g(Long.valueOf(((Number) c2269v.m4750f()).longValue() + 1));
    }

    /* renamed from: v */
    public final synchronized void m190v() {
        Object obj;
        try {
            C0048e c0048e = f228b;
            if (c0048e == null) {
                return;
            }
            if (!c0048e.f154J && !AbstractC0928h.m1908d0(new EnumC0050g[]{EnumC0050g.f196m, EnumC0050g.f197n, EnumC0050g.f198o}).contains(c0048e.f150F)) {
                Iterator it = c0048e.f167m.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (AbstractC1547i.m3501a(((C0064u) obj).f282a, c0048e.f168n)) {
                            break;
                        }
                    }
                }
                C0064u c0064u = (C0064u) obj;
                if (c0064u != null && AbstractC0928h.m1908d0(new EnumC0065v[]{EnumC0065v.f300i, EnumC0065v.f299h, EnumC0065v.f296e}).contains(c0064u.f285d)) {
                    m175s(c0048e, C0064u.m200a(c0064u, EnumC0065v.f295d, null, 0, null, null, null, 1015));
                }
                c0048e.f151G = null;
                c0048e.f150F = EnumC0050g.f187d;
                c0048e.f176v = "User input received; fresh screen observation required before resuming";
                f233g = true;
                m174n(c0048e);
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00fe A[Catch: all -> 0x0045, Exception -> 0x0048, CancellationException -> 0x004b, TRY_LEAVE, TryCatch #1 {all -> 0x0045, blocks: (B:12:0x003a, B:14:0x00ed, B:16:0x00fe, B:21:0x010b, B:24:0x0116, B:26:0x011a, B:27:0x011e, B:29:0x0124, B:32:0x012f, B:34:0x0143, B:35:0x0147, B:37:0x014d, B:39:0x0153, B:40:0x0157, B:74:0x0090, B:78:0x00ab, B:80:0x00b3, B:83:0x00be, B:85:0x00c2, B:90:0x00d0, B:94:0x0167, B:48:0x017a, B:62:0x01a9, B:66:0x01b2, B:69:0x01bf, B:54:0x01c8, B:56:0x01d1, B:59:0x01dc, B:103:0x0060), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017a A[Catch: all -> 0x0045, Exception -> 0x0176, CancellationException -> 0x0178, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0045, blocks: (B:12:0x003a, B:14:0x00ed, B:16:0x00fe, B:21:0x010b, B:24:0x0116, B:26:0x011a, B:27:0x011e, B:29:0x0124, B:32:0x012f, B:34:0x0143, B:35:0x0147, B:37:0x014d, B:39:0x0153, B:40:0x0157, B:74:0x0090, B:78:0x00ab, B:80:0x00b3, B:83:0x00be, B:85:0x00c2, B:90:0x00d0, B:94:0x0167, B:48:0x017a, B:62:0x01a9, B:66:0x01b2, B:69:0x01bf, B:54:0x01c8, B:56:0x01d1, B:59:0x01dc, B:103:0x0060), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b3 A[Catch: all -> 0x0045, Exception -> 0x0048, CancellationException -> 0x004b, TRY_LEAVE, TryCatch #1 {all -> 0x0045, blocks: (B:12:0x003a, B:14:0x00ed, B:16:0x00fe, B:21:0x010b, B:24:0x0116, B:26:0x011a, B:27:0x011e, B:29:0x0124, B:32:0x012f, B:34:0x0143, B:35:0x0147, B:37:0x014d, B:39:0x0153, B:40:0x0157, B:74:0x0090, B:78:0x00ab, B:80:0x00b3, B:83:0x00be, B:85:0x00c2, B:90:0x00d0, B:94:0x0167, B:48:0x017a, B:62:0x01a9, B:66:0x01b2, B:69:0x01bf, B:54:0x01c8, B:56:0x01d1, B:59:0x01dc, B:103:0x0060), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00be A[Catch: all -> 0x0045, Exception -> 0x0048, CancellationException -> 0x004b, TRY_ENTER, TryCatch #1 {all -> 0x0045, blocks: (B:12:0x003a, B:14:0x00ed, B:16:0x00fe, B:21:0x010b, B:24:0x0116, B:26:0x011a, B:27:0x011e, B:29:0x0124, B:32:0x012f, B:34:0x0143, B:35:0x0147, B:37:0x014d, B:39:0x0153, B:40:0x0157, B:74:0x0090, B:78:0x00ab, B:80:0x00b3, B:83:0x00be, B:85:0x00c2, B:90:0x00d0, B:94:0x0167, B:48:0x017a, B:62:0x01a9, B:66:0x01b2, B:69:0x01bf, B:54:0x01c8, B:56:0x01d1, B:59:0x01dc, B:103:0x0060), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x00ea -> B:13:0x003d). Please report as a decompilation issue!!! */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m191w(int i, InterfaceC1533q interfaceC1533q, AbstractC1379c abstractC1379c) {
        C0056m c0056m;
        C0057n c0057n;
        int i3;
        String str;
        int i4;
        C0057n c0057n2;
        String str2;
        int i5;
        C0056m c0056m2;
        InterfaceC1533q interfaceC1533q2;
        InterfaceC1533q interfaceC1533q3;
        int i6;
        int i7;
        try {
            try {
                if (abstractC1379c instanceof C0056m) {
                    c0056m = (C0056m) abstractC1379c;
                    int i8 = c0056m.f226i;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c0056m.f226i = i8 - Integer.MIN_VALUE;
                        c0057n = this;
                        Object obj = c0056m.f224g;
                        EnumC1187a enumC1187a = EnumC1187a.f4024b;
                        i3 = c0056m.f226i;
                        int i9 = 2;
                        if (i3 != 0) {
                            AbstractC0730a.m1569P(obj);
                            C0070d c0070d = f234h;
                            if (!c0070d.m208d(null)) {
                                return new C0049f(0, false, false, "Another task loop already owns execution");
                            }
                            C0048e c0048e = f228b;
                            if (c0048e == null || (str = c0048e.f155a) == null) {
                                c0070d.m209e(null);
                                return new C0049f(0, false, false, "No active task");
                            }
                            i4 = i;
                            c0057n2 = c0057n;
                            str2 = str;
                            i5 = 0;
                            c0056m2 = c0056m;
                            interfaceC1533q2 = interfaceC1533q;
                            if (i5 < (i4 >= 1 ? 1 : i4)) {
                            }
                        } else if (i3 == 1) {
                            i7 = c0056m.f223f;
                            i6 = c0056m.f222e;
                            str2 = c0056m.f221d;
                            interfaceC1533q3 = c0056m.f220c;
                            c0057n2 = c0056m.f219b;
                            AbstractC0730a.m1569P(obj);
                            if (!((Boolean) obj).booleanValue()) {
                            }
                        } else {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i7 = c0056m.f223f;
                            i6 = c0056m.f222e;
                            str2 = c0056m.f221d;
                            interfaceC1533q3 = c0056m.f220c;
                            c0057n2 = c0056m.f219b;
                            AbstractC0730a.m1569P(obj);
                            String str3 = str2;
                            C0056m c0056m3 = c0056m;
                            interfaceC1533q2 = interfaceC1533q3;
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            int i10 = i7 + 1;
                            c0057n2.getClass();
                            if (m170i()) {
                                if (!booleanValue) {
                                    return new C0049f(i10, false);
                                }
                                C0048e c0048e2 = f228b;
                                if (!AbstractC1547i.m3501a(c0048e2 != null ? c0048e2.f155a : null, str3)) {
                                    return new C0049f(i10, false, true, "Task was replaced");
                                }
                                Set m1908d0 = AbstractC0928h.m1908d0(new EnumC0050g[]{EnumC0050g.f196m, EnumC0050g.f197n, EnumC0050g.f198o, EnumC0050g.f195l});
                                C0048e c0048e3 = f228b;
                                if (m1908d0.contains(c0048e3 != null ? c0048e3.f150F : null)) {
                                    C0048e c0048e4 = f228b;
                                    return new C0049f(i10, false, false, c0048e4 != null ? c0048e4.f151G : null);
                                }
                                i4 = i6;
                                i9 = 2;
                                i5 = i10;
                                c0056m2 = c0056m3;
                                str2 = str3;
                                if (i5 < (i4 >= 1 ? 1 : i4)) {
                                    c0057n2.m186p(EnumC0047d.f143h, "App-controlled task loop reached its " + i4 + " iteration limit");
                                    c0057n2.m183h(EnumC0050g.f195l, "Task loop reached its safety limit; remaining steps were not marked complete");
                                    return new C0049f(i5, true, false, "Task loop reached its safety limit");
                                }
                                try {
                                    c0056m2.f219b = c0057n2;
                                    c0056m2.f220c = interfaceC1533q2;
                                    c0056m2.f221d = str2;
                                    c0056m2.f222e = i4;
                                    c0056m2.f223f = i5;
                                    c0056m2.f226i = 1;
                                    Object m178a = c0057n2.m178a(c0056m2);
                                    if (m178a == enumC1187a) {
                                        return enumC1187a;
                                    }
                                    int i11 = i5;
                                    i6 = i4;
                                    obj = m178a;
                                    interfaceC1533q3 = interfaceC1533q2;
                                    c0056m = c0056m2;
                                    i7 = i11;
                                    if (!((Boolean) obj).booleanValue()) {
                                        return new C0049f(i7, true);
                                    }
                                    C0048e c0048e5 = f228b;
                                    if (c0048e5 != null) {
                                        if (!AbstractC1547i.m3501a(c0048e5.f155a, str2)) {
                                            c0048e5 = null;
                                        }
                                        if (c0048e5 != null) {
                                            c0057n2.m192x(EnumC0050g.f187d);
                                            Integer num = new Integer(i7);
                                            c0056m.f219b = c0057n2;
                                            c0056m.f220c = interfaceC1533q3;
                                            c0056m.f221d = str2;
                                            c0056m.f222e = i6;
                                            c0056m.f223f = i7;
                                            c0056m.f226i = i9;
                                            obj = interfaceC1533q3.invoke(num, c0048e5, c0056m);
                                            if (obj == enumC1187a) {
                                                return enumC1187a;
                                            }
                                            String str32 = str2;
                                            C0056m c0056m32 = c0056m;
                                            interfaceC1533q2 = interfaceC1533q3;
                                            boolean booleanValue2 = ((Boolean) obj).booleanValue();
                                            int i102 = i7 + 1;
                                            c0057n2.getClass();
                                            if (m170i()) {
                                                return new C0049f(i102, true);
                                            }
                                        }
                                    }
                                    return new C0049f(i7, false, true, "Task was replaced");
                                } catch (CancellationException e) {
                                    e = e;
                                    i3 = i5;
                                    c0057n2.getClass();
                                    if (m170i()) {
                                        return new C0049f(i3, true);
                                    }
                                    throw e;
                                } catch (Exception e3) {
                                    e = e3;
                                    i3 = i5;
                                    String message = e.getMessage();
                                    String str4 = "Task-loop step failed";
                                    if (message == null) {
                                        message = "Task-loop step failed";
                                    }
                                    c0057n2.m182g(message, false);
                                    String message2 = e.getMessage();
                                    if (message2 != null) {
                                        str4 = message2;
                                    }
                                    return new C0049f(i3, false, false, str4);
                                }
                            }
                        }
                    }
                }
                if (i3 != 0) {
                }
            } finally {
                f234h.m209e(null);
            }
        } catch (CancellationException e4) {
            e = e4;
        } catch (Exception e5) {
            e = e5;
        }
        c0057n = this;
        c0056m = new C0056m(c0057n, abstractC1379c);
        Object obj2 = c0056m.f224g;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i3 = c0056m.f226i;
        int i92 = 2;
    }

    /* renamed from: x */
    public final synchronized void m192x(EnumC0050g enumC0050g) {
        EnumC0065v enumC0065v;
        Object obj;
        try {
            C0048e c0048e = f228b;
            if (c0048e != null && !c0048e.f154J) {
                c0048e.f150F = enumC0050g;
                Iterator it = c0048e.f167m.iterator();
                while (true) {
                    enumC0065v = null;
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (AbstractC1547i.m3501a(((C0064u) obj).f282a, c0048e.f168n)) {
                            break;
                        }
                    }
                }
                C0064u c0064u = (C0064u) obj;
                switch (enumC0050g.ordinal()) {
                    case 3:
                    case 4:
                    case 5:
                    case Platform.AIX /* 7 */:
                        enumC0065v = EnumC0065v.f295d;
                        break;
                    case 6:
                        enumC0065v = EnumC0065v.f297f;
                        break;
                    case Platform.ANDROID /* 8 */:
                    case Platform.GNU /* 9 */:
                        enumC0065v = EnumC0065v.f299h;
                        break;
                    case 10:
                        enumC0065v = EnumC0065v.f296e;
                        break;
                    case Platform.NETBSD /* 11 */:
                        enumC0065v = EnumC0065v.f293b;
                        break;
                    case 12:
                        enumC0065v = EnumC0065v.f300i;
                        break;
                    case 13:
                        enumC0065v = EnumC0065v.f298g;
                        break;
                    case 14:
                        enumC0065v = EnumC0065v.f301j;
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        enumC0065v = EnumC0065v.f302k;
                        break;
                }
                EnumC0065v enumC0065v2 = enumC0065v;
                if (c0064u != null && enumC0065v2 != null && c0064u.f285d != EnumC0065v.f298g) {
                    Long l3 = c0064u.f290i;
                    m175s(c0048e, C0064u.m200a(c0064u, enumC0065v2, null, 0, Long.valueOf(l3 != null ? l3.longValue() : System.currentTimeMillis()), null, null, 1783));
                }
                m174n(c0048e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: z */
    public final synchronized void m193z(EnumC0050g enumC0050g, String str) {
        Object obj;
        EnumC0065v enumC0065v;
        EnumC0065v enumC0065v2;
        EnumC0065v enumC0065v3;
        try {
            AbstractC1547i.m3505e("activity", str);
            C0048e c0048e = f228b;
            if (c0048e == null) {
                return;
            }
            c0048e.f164j = str;
            c0048e.f176v = str;
            c0048e.f150F = enumC0050g;
            Iterator it = c0048e.f167m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (AbstractC1547i.m3501a(((C0064u) obj).f282a, c0048e.f168n)) {
                        break;
                    }
                }
            }
            C0064u c0064u = (C0064u) obj;
            if (c0064u != null && (enumC0065v = c0064u.f285d) != EnumC0065v.f298g) {
                if (enumC0050g == EnumC0050g.f194k) {
                    enumC0065v3 = EnumC0065v.f296e;
                } else if (enumC0050g == EnumC0050g.f193j) {
                    enumC0065v3 = EnumC0065v.f299h;
                } else {
                    enumC0065v2 = enumC0065v;
                    m175s(c0048e, C0064u.m200a(c0064u, enumC0065v2, str, 0, null, null, null, 1975));
                }
                enumC0065v2 = enumC0065v3;
                m175s(c0048e, C0064u.m200a(c0064u, enumC0065v2, str, 0, null, null, null, 1975));
            }
            m174n(c0048e);
        } catch (Throwable th) {
            throw th;
        }
    }
}
