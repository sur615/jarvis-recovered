package p030H1;

import android.app.Application;
import android.net.Uri;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.room.RoomSQLiteQuery;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import org.json.JSONArray;
import org.json.JSONObject;
import p006B1.C0048e;
import p006B1.C0057n;
import p006B1.C0059p;
import p006B1.C0063t;
import p006B1.EnumC0047d;
import p006B1.EnumC0050g;
import p010C1.AbstractC0087a;
import p018E1.C0194e;
import p019E2.C0197c;
import p026G1.C0248i;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p043L1.C0437h;
import p047M1.C0470c;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p079V1.C0799A;
import p079V1.C0800B;
import p079V1.C0801C;
import p079V1.C0802D;
import p079V1.C0803E;
import p079V1.C0804F;
import p079V1.C0805G;
import p079V1.C0806H;
import p079V1.C0807I;
import p079V1.C0808J;
import p079V1.C0817i;
import p079V1.C0818j;
import p079V1.C0819k;
import p079V1.C0820l;
import p079V1.C0821m;
import p079V1.C0822n;
import p079V1.C0823o;
import p079V1.C0831w;
import p079V1.C0832x;
import p079V1.C0833y;
import p079V1.C0834z;
import p082W1.C0848A;
import p082W1.C0853e;
import p082W1.C0854f;
import p082W1.C0855g;
import p082W1.C0861m;
import p082W1.C0863o;
import p082W1.C0865q;
import p082W1.C0869u;
import p085X1.C0906b;
import p085X1.C0908d;
import p085X1.C0911g;
import p085X1.C0914j;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p092a.AbstractC0979a;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1382f;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p164t.AbstractC2059a;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2123X;
import p167t2.InterfaceC2164t;

/* renamed from: H1.A */
/* loaded from: classes.dex */
public final class C0279A extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public Object f988b;

    /* renamed from: c */
    public Serializable f989c;

    /* renamed from: d */
    public Object f990d;

    /* renamed from: e */
    public boolean f991e;

    /* renamed from: f */
    public boolean f992f;

    /* renamed from: g */
    public int f993g;

    /* renamed from: h */
    public final /* synthetic */ JarvisConversationService f994h;

    /* renamed from: i */
    public final /* synthetic */ String f995i;

    /* renamed from: j */
    public final /* synthetic */ String f996j;

    /* renamed from: k */
    public final /* synthetic */ JSONObject f997k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0279A(JarvisConversationService jarvisConversationService, String str, String str2, JSONObject jSONObject, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f994h = jarvisConversationService;
        this.f995i = str;
        this.f996j = str2;
        this.f997k = jSONObject;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0279A(this.f994h, this.f995i, this.f996j, this.f997k, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0279A) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1007:0x18a1, code lost:
    
        if ((r0 - r4) < 15000) goto L909;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0b15, code lost:
    
        r3 = r33.f994h.f4650I;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x1e2b, code lost:
    
        if (r5 != false) goto L1070;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x1e40, code lost:
    
        if (r5 >= r6) goto L1075;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x025f, code lost:
    
        r13 = r33.f994h.f4681h;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x1d2a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x1a88  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x1aa2  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x1aa7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x1a8d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0a72  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0a96  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0ab6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0ad6  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x1d58  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x1d76  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0c13  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0c26  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x1d91  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0e16  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0e29  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0e3a  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0e5b  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0e7e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x1dc8  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0ebf  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0ee1  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0f1f  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0f5b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0f40  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x1df2  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0f97  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0e57  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0525 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x1e20  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x050e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x08c6  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x1531  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x154d  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x1536  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x1440  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x147a  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x148c  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x14b9  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x14f3  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x14f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x1506  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x1446  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x13cd  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x1558  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x1e4d  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x1376  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x1396  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x137c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x1e64  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x1337  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x135f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x1340  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x12f9  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x1dcc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x1dac  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x1d7f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x1ee8  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x0a55 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:701:0x0a56  */
    /* JADX WARN: Removed duplicated region for block: B:768:0x0dba  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x0df8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:774:0x0df9  */
    /* JADX WARN: Removed duplicated region for block: B:911:0x1604  */
    /* JADX WARN: Removed duplicated region for block: B:941:0x16b1  */
    /* JADX WARN: Type inference failed for: r2v83, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v185, types: [java.util.List] */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean contains;
        JSONObject jSONObject;
        boolean z2;
        C0437h c0437h;
        Object m1719c;
        boolean z3;
        C0437h c0437h2;
        String optString;
        boolean z4;
        String str;
        String str2;
        Object m3070H;
        JSONObject jSONObject2;
        C0063t c0063t;
        String str3;
        long j;
        boolean z5;
        String m443b;
        C0437h c0437h3;
        C0908d c0908d;
        C0908d c0908d2;
        Object m1757s;
        boolean m4312D0;
        boolean z6;
        C0437h c0437h4;
        boolean m4276G0;
        boolean m4276G02;
        boolean z7;
        Integer num;
        Object m181e;
        String str4;
        JSONObject jSONObject3;
        String str5;
        Object m181e2;
        JSONObject jSONObject4;
        String str6;
        boolean z8;
        Object m3071I;
        String str7;
        AccessibilityNodeInfo m3034D;
        CharSequence packageName;
        String str8;
        boolean z9;
        Object m1758t;
        boolean z10;
        C0437h c0437h5;
        C0908d c0908d3;
        String optString2;
        boolean z11;
        boolean m3115a0;
        String str9;
        boolean z12;
        boolean m3115a02;
        String str10;
        Object m4522y;
        JSONObject jSONObject5;
        boolean z13;
        String str11;
        String str12;
        Object m4522y2;
        CharSequence packageName2;
        String obj2;
        String optString3;
        Object m4522y3;
        String str13;
        boolean z14;
        boolean m3115a03;
        Object m4522y4;
        boolean z15;
        String str14;
        Object m4522y5;
        CharSequence packageName3;
        String obj3;
        boolean z16;
        String str15;
        String str16;
        String str17;
        String str18;
        JarvisApp jarvisApp;
        Object m181e3;
        ArrayList arrayList;
        Object m3071I2;
        String str19;
        AccessibilityNodeInfo m3034D2;
        CharSequence packageName4;
        String str20;
        String obj4;
        Object m181e4;
        JSONObject jSONObject6;
        String str21;
        Object m181e5;
        JSONObject jSONObject7;
        ArrayList arrayList2;
        String str22;
        String str23;
        boolean m4276G03;
        Object m1758t2;
        String str24;
        AccessibilityNodeInfo m3034D3;
        CharSequence packageName5;
        String obj5;
        boolean z17;
        int i;
        int i3;
        String str25;
        boolean z18;
        String str26;
        String str27;
        C0437h c0437h6;
        C0470c c0470c;
        String str28;
        boolean booleanValue;
        String str29;
        String str30;
        Object m3071I3;
        boolean booleanValue2;
        String str31;
        boolean booleanValue3;
        String str32;
        Object m1760w;
        String str33;
        boolean z19;
        C0848A c0848a;
        C0855g c0855g;
        String m1620o;
        String obj6;
        String str34;
        boolean z20;
        String str35;
        boolean z21;
        String str36;
        Object m1759v;
        String str37;
        boolean z22;
        AccessibilityNodeInfo m3034D4;
        CharSequence packageName6;
        C0853e c0853e;
        String str38;
        boolean booleanValue4;
        String m241n;
        Object m3071I4;
        boolean booleanValue5;
        String str39;
        Object m1758t3;
        String str40;
        boolean z23;
        Object m1758t4;
        String str41;
        C0853e c0853e2;
        Boolean m1769e;
        boolean m3115a04;
        boolean z24;
        boolean z25;
        boolean m4276G04;
        boolean z26;
        String str42;
        String m4302g1;
        boolean z27;
        List m1931g0;
        boolean m4276G05;
        boolean z28;
        boolean m4276G06;
        boolean m4276G07;
        boolean m4276G08;
        boolean m4276G09;
        boolean z29;
        String str43;
        C0853e c0853e3;
        Boolean m1769e2;
        C0853e c0853e4;
        Boolean m1769e3;
        boolean m3115a05;
        boolean z30;
        boolean z31;
        String str44;
        C0059p c0059p;
        C0908d c0908d4;
        boolean z32;
        boolean z33;
        boolean z34;
        boolean z35;
        InterfaceC2123X interfaceC2123X;
        boolean m4286Q0;
        TextToSpeech textToSpeech;
        String str45;
        C0470c c0470c2;
        boolean optBoolean;
        String str46;
        int i4;
        String str47;
        int i5;
        int i6;
        int i7;
        int i8;
        String str48;
        int i9;
        int i10;
        boolean m3115a06;
        String str49;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        Integer num2 = null;
        Integer num3 = null;
        switch (this.f993g) {
            case 0:
                AbstractC0730a.m1569P(obj);
                Application application = this.f994h.getApplication();
                JarvisApp jarvisApp2 = application instanceof JarvisApp ? (JarvisApp) application : null;
                if (jarvisApp2 == null) {
                    return C0914j.f3069a;
                }
                this.f994h.f4712w0 = true;
                this.f994h.f4714x0 = System.currentTimeMillis();
                contains = AbstractC0928h.m1908d0(new String[]{"open_app", "open_website", "search_in_chrome", "click_ui_element", "type_text", "scroll_screen", "press_key"}).contains(this.f995i);
                if (contains && this.f994h.f4676e0) {
                    Log.w("JarvisService", "Automation tool '" + this.f995i + "' refused: hard stop is active.");
                    C0470c c0470c3 = this.f994h.f4683i;
                    if (c0470c3 != null) {
                        String str50 = this.f996j;
                        String str51 = this.f995i;
                        JSONObject jSONObject8 = new JSONObject();
                        jSONObject8.put("success", false);
                        jSONObject8.put("autonomous_status", "STOPPED");
                        jSONObject8.put("message", "STOPPED: automation was halted (repeated failures or too many steps). Do NOT call any more tools. Tell the user honestly, in one or two short sentences, what you actually completed and where you got stuck, then wait for their next instruction.");
                        c0470c3.m1051h(str50, str51, jSONObject8);
                    }
                    return C0914j.f3069a;
                }
                if (contains) {
                    if (this.f994h.m3114Z().m794q() && c0437h6 != null) {
                        c0437h6.m1027b();
                    }
                    this.f994h.f4652K = 0;
                    this.f994h.f4653L = false;
                    z17 = this.f994h.f4646E;
                    if (z17) {
                        i = this.f994h.f4651J;
                        this.f994h.f4651J = i + 1;
                        i3 = this.f994h.f4651J;
                        Log.i("JarvisService", "Autonomous task advancing to step " + i3);
                    } else {
                        JarvisConversationService jarvisConversationService = this.f994h;
                        synchronized (jarvisConversationService.f4659R) {
                            jarvisConversationService.f4659R.clear();
                            jarvisConversationService.f4660S = 0;
                        }
                        this.f994h.f4646E = true;
                        this.f994h.f4651J = 1;
                        this.f994h.f4662U = false;
                        this.f994h.f4663V = false;
                        this.f994h.f4664W = false;
                        this.f994h.f4665X = GeminiConstants.RELEASE_API_KEY;
                        String sb = this.f994h.f4689l.toString();
                        AbstractC1547i.m3504d("toString(...)", sb);
                        String obj7 = AbstractC2049j.m4303h1(sb).toString();
                        JarvisConversationService jarvisConversationService2 = this.f994h;
                        if (obj7.length() <= 0) {
                            obj7 = AbstractC0087a.m241n("Complete ", this.f995i, " automation task");
                        }
                        jarvisConversationService2.f4647F = obj7;
                        C0057n c0057n = C0057n.f227a;
                        str25 = this.f994h.f4647F;
                        c0057n.m179b(str25, "gemini-live-tools");
                        this.f994h.f4648G = false;
                        this.f994h.f4649H = 0;
                        this.f994h.f4650I = null;
                        C0752e c0752e = JarvisAccessibilityService.f4595v;
                        JarvisAccessibilityService m1621r = C0752e.m1621r();
                        List m1628B = new C0752e().m1628B(m1621r != null ? m1621r.m3034D() : null);
                        JarvisConversationService jarvisConversationService3 = this.f994h;
                        if (C0752e.m1626x(m1628B)) {
                            JarvisConversationService jarvisConversationService4 = this.f994h;
                            str27 = jarvisConversationService4.f4647F;
                            if (JarvisConversationService.m3095s(jarvisConversationService4, str27)) {
                                z18 = true;
                                jarvisConversationService3.f4662U = z18;
                                str26 = this.f994h.f4647F;
                                Log.i("JarvisService", "Started autonomous task loop with goal: '" + str26 + "'");
                            }
                        }
                        z18 = false;
                        jarvisConversationService3.f4662U = z18;
                        str26 = this.f994h.f4647F;
                        Log.i("JarvisService", "Started autonomous task loop with goal: '" + str26 + "'");
                    }
                }
                if (AbstractC0928h.m1908d0(new String[]{"click_ui_element", "type_text", "scroll_screen", "press_key"}).contains(this.f995i)) {
                    str22 = this.f994h.f4647F;
                    String m3076W = JarvisConversationService.m3076W(str22);
                    C0752e c0752e2 = JarvisAccessibilityService.f4595v;
                    JarvisAccessibilityService m1621r2 = C0752e.m1621r();
                    if (m1621r2 == null || (m3034D3 = m1621r2.m3034D()) == null || (packageName5 = m3034D3.getPackageName()) == null || (obj5 = packageName5.toString()) == null) {
                        str23 = null;
                    } else {
                        Locale locale = Locale.ROOT;
                        str23 = AbstractC0087a.m244q(locale, "ROOT", obj5, locale, "toLowerCase(...)");
                    }
                    if (str23 == null) {
                        str23 = GeminiConstants.RELEASE_API_KEY;
                    }
                    if (m3076W != null) {
                        m4276G03 = AbstractC2049j.m4276G0(str23, m3076W, false);
                        if (!m4276G03) {
                            Log.w("JarvisService", "Blocked stale cross-app action '" + this.f995i + "': task expects '" + m3076W + "', foreground is '" + str23 + "'.");
                            C0848A m1632q = C0848A.f2733k.m1632q();
                            this.f988b = m3076W;
                            this.f989c = str23;
                            this.f993g = 1;
                            m1758t2 = m1632q.m1758t(this);
                            if (m1758t2 == enumC1187a) {
                                return enumC1187a;
                            }
                            str24 = m3076W;
                            JSONObject jSONObject9 = new JSONObject();
                            jSONObject9.put("success", false);
                            jSONObject9.put("verified", false);
                            jSONObject9.put("message", AbstractC0087a.m225C("Action blocked because the foreground app does not match the user's current task. Expected an app matching '", str24, "', but the current app is '", str23, "'. Reopen the intended app and inspect it before continuing."));
                            jSONObject9.put("current_screen_elements", (String) m1758t2);
                            c0470c = this.f994h.f4683i;
                            if (c0470c != null) {
                                c0470c.m1051h(this.f996j, this.f995i, jSONObject9);
                            }
                            return C0914j.f3069a;
                        }
                    }
                }
                Log.i("JarvisService", "Handling native toolCall: " + this.f995i + " with args: " + this.f997k);
                jSONObject = new JSONObject();
                String str52 = this.f995i;
                switch (str52.hashCode()) {
                    case -1977159119:
                        if (str52.equals("send_whatsapp_message")) {
                            String optString4 = this.f997k.optString("recipient_name", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString4);
                            String obj8 = AbstractC2049j.m4303h1(optString4).toString();
                            String optString5 = this.f997k.optString("message", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString5);
                            String obj9 = AbstractC2049j.m4303h1(optString5).toString();
                            if (this.f997k.has("app_number")) {
                                z2 = true;
                                num2 = AbstractC1382f.m3302b(this.f997k.optInt("app_number", 1));
                            } else {
                                z2 = true;
                            }
                            boolean optBoolean2 = this.f997k.optBoolean("confirmed", z2);
                            c0437h = this.f994h.f4681h;
                            if (c0437h != null) {
                                c0437h.m1027b();
                            }
                            AbstractC0407d m927A0 = AbstractC0415l.m927A0(this.f994h, obj8, obj9, num2, optBoolean2);
                            if (m927A0 instanceof C0808J) {
                                jSONObject.put("success", true);
                                jSONObject.put("sent", false);
                                jSONObject.put("message", "Opened WhatsApp for " + ((C0808J) m927A0).m1712u0() + " and queued the send action. Sending is not yet verified. Inspect the current chat; only report it sent if the outgoing message is visible, not while it remains a draft.");
                            } else if (m927A0 instanceof C0807I) {
                                jSONObject.put("success", false);
                                jSONObject.put("requires_confirmation", true);
                                jSONObject.put("message", "Please confirm sending the WhatsApp message to " + ((C0807I) m927A0).m1711u0() + ".");
                            } else if (m927A0 instanceof C0805G) {
                                jSONObject.put("success", false);
                                jSONObject.put("message", "Multiple WhatsApp apps found. Please specify WhatsApp 1 or 2.");
                            } else if (m927A0 instanceof C0802D) {
                                jSONObject.put("success", false);
                                jSONObject.put("message", "Could not find contact " + ((C0802D) m927A0).m1708u0() + ".");
                            } else if (m927A0 instanceof C0806H) {
                                jSONObject.put("success", false);
                                jSONObject.put("message", "Multiple contacts found for " + ((C0806H) m927A0).m1710u0() + ".");
                            } else if (m927A0 instanceof C0804F) {
                                jSONObject.put("success", false);
                                jSONObject.put("message", "Contacts permission not granted.");
                            } else {
                                if (!(m927A0 instanceof C0803E)) {
                                    throw new C0906b();
                                }
                                jSONObject.put("success", false);
                                jSONObject.put("message", ((C0803E) m927A0).m1709u0());
                            }
                            if (contains && !AbstractC1547i.m3501a(this.f995i, "task_completed")) {
                                optBoolean = jSONObject.optBoolean("success", true);
                                C0057n c0057n2 = C0057n.f227a;
                                String str53 = this.f995i;
                                String optString6 = jSONObject.optString("message", "Tool action completed");
                                AbstractC1547i.m3504d("optString(...)", optString6);
                                c0057n2.m187q(str53, optString6, jSONObject.optBoolean("verified", false));
                                if (!optBoolean) {
                                    String optString7 = jSONObject.optString("message", "Tool action failed");
                                    AbstractC1547i.m3504d("optString(...)", optString7);
                                    c0057n2.m182g(optString7, jSONObject.optBoolean("requires_confirmation", false));
                                }
                                C0752e c0752e3 = JarvisAccessibilityService.f4595v;
                                String m1622s = C0752e.m1622s();
                                String m241n2 = m1622s == null ? AbstractC0087a.m241n(" [SYSTEM OTP DETECTED: '", m1622s, "']") : GeminiConstants.RELEASE_API_KEY;
                                List list = C0063t.f276f;
                                str46 = this.f994h.f4647F;
                                C0063t m957a0 = AbstractC0415l.m957a0(str46);
                                String m241n3 = !m957a0.f278b ? AbstractC0087a.m241n(" [PERSISTENT BULK ACTION MODE: Goal involves '", AbstractC0929i.m1923u0(m957a0.m199a(), null, null, null, null, 63), "'. Process ALL matching items by scrolling down iteratively! Do NOT declare completion after only one screen.]") : GeminiConstants.RELEASE_API_KEY;
                                i4 = this.f994h.f4651J;
                                jSONObject.put("step_number", i4);
                                str47 = this.f994h.f4647F;
                                jSONObject.put("autonomous_goal", str47);
                                JarvisConversationService jarvisConversationService5 = this.f994h;
                                if (optBoolean) {
                                    int i11 = jarvisConversationService5.f4678f0;
                                    this.f994h.f4678f0 = i11 + 1;
                                    AbstractC1382f.m3302b(i11);
                                } else {
                                    jarvisConversationService5.f4678f0 = 0;
                                }
                                String m4318b = AbstractC2059a.m4318b(this.f995i, ":", JarvisConversationService.m3098v(this.f994h, this.f997k));
                                if (!AbstractC1547i.m3501a(this.f995i, "scroll_screen")) {
                                    str49 = this.f994h.f4682h0;
                                    if (AbstractC1547i.m3501a(m4318b, str49)) {
                                        JarvisConversationService jarvisConversationService6 = this.f994h;
                                        int i12 = jarvisConversationService6.f4684i0;
                                        jarvisConversationService6.f4684i0 = 1 + i12;
                                        AbstractC1382f.m3302b(i12);
                                        i5 = this.f994h.f4678f0;
                                        i6 = this.f994h.f4680g0;
                                        if (i5 < i6) {
                                            JarvisConversationService jarvisConversationService7 = this.f994h;
                                            if (jarvisConversationService7.f4684i0 >= 3) {
                                                m3115a06 = jarvisConversationService7.m3115a0();
                                                break;
                                            }
                                            i9 = this.f994h.f4651J;
                                            JarvisConversationService jarvisConversationService8 = this.f994h;
                                            if (jarvisConversationService8.m3115a0()) {
                                                i10 = 400;
                                                break;
                                            } else {
                                                i10 = jarvisConversationService8.f4667Z;
                                                break;
                                            }
                                        }
                                        this.f994h.f4676e0 = true;
                                        if (this.f994h.f4676e0) {
                                            c0057n2.m183h(EnumC0050g.f197n, "Autonomous safety limit reached after repeated failures or actions.");
                                            jSONObject.put("autonomous_status", "STOPPED");
                                            jSONObject.put("system_directive", "HARD STOP: you are repeating actions or failing repeatedly. Do NOT call any more tools. Tell the user honestly, in one or two short sentences, what you actually completed and what went wrong (do NOT claim success), then wait for their next instruction.");
                                        } else if (optBoolean) {
                                            jSONObject.put("autonomous_status", "EXECUTED");
                                            i8 = this.f994h.f4651J;
                                            str48 = this.f994h.f4647F;
                                            jSONObject.put("system_directive", "AUTONOMOUS STEP " + i8 + " EXECUTED. OVERARCHING GOAL: '" + str48 + "'" + m241n2 + m241n3 + ". MANDATE: Inspect the screen. If the OVERARCHING GOAL is not yet 100% finished on screen, you MUST IMMEDIATELY take the next concrete action (click, type, scroll, wait for install/open). NEVER ABANDON THE TASK MID-WAY! NEVER call task_completed until the ultimate goal is fully achieved on screen!");
                                        } else {
                                            jSONObject.put("autonomous_status", "FAILED");
                                            String optString8 = jSONObject.optString("message", "Action failed");
                                            i7 = this.f994h.f4651J;
                                            jSONObject.put("system_directive", "CRITICAL WARNING: STEP " + i7 + " FAILED (" + optString8 + ")" + m241n2 + ". You MUST NOT claim the action succeeded, do NOT say you completed it, and do NOT call task_completed! Either retry the action, tap the field to focus it first, or truthfully inform the user.");
                                        }
                                    }
                                }
                                this.f994h.f4682h0 = m4318b;
                                this.f994h.f4684i0 = 1;
                                i5 = this.f994h.f4678f0;
                                i6 = this.f994h.f4680g0;
                                if (i5 < i6) {
                                }
                                this.f994h.f4676e0 = true;
                                if (this.f994h.f4676e0) {
                                }
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                                c0470c2.m1051h(this.f996j, this.f995i, jSONObject);
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                            optBoolean = jSONObject.optBoolean("success", true);
                            C0057n c0057n22 = C0057n.f227a;
                            String str532 = this.f995i;
                            String optString62 = jSONObject.optString("message", "Tool action completed");
                            AbstractC1547i.m3504d("optString(...)", optString62);
                            c0057n22.m187q(str532, optString62, jSONObject.optBoolean("verified", false));
                            if (!optBoolean) {
                            }
                            C0752e c0752e32 = JarvisAccessibilityService.f4595v;
                            String m1622s2 = C0752e.m1622s();
                            if (m1622s2 == null) {
                            }
                            List list2 = C0063t.f276f;
                            str46 = this.f994h.f4647F;
                            C0063t m957a02 = AbstractC0415l.m957a0(str46);
                            if (!m957a02.f278b) {
                            }
                            i4 = this.f994h.f4651J;
                            jSONObject.put("step_number", i4);
                            str47 = this.f994h.f4647F;
                            jSONObject.put("autonomous_goal", str47);
                            JarvisConversationService jarvisConversationService52 = this.f994h;
                            if (optBoolean) {
                            }
                            String m4318b2 = AbstractC2059a.m4318b(this.f995i, ":", JarvisConversationService.m3098v(this.f994h, this.f997k));
                            if (!AbstractC1547i.m3501a(this.f995i, "scroll_screen")) {
                            }
                            this.f994h.f4682h0 = m4318b2;
                            this.f994h.f4684i0 = 1;
                            i5 = this.f994h.f4678f0;
                            i6 = this.f994h.f4680g0;
                            if (i5 < i6) {
                            }
                            this.f994h.f4676e0 = true;
                            if (this.f994h.f4676e0) {
                            }
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -1774241807:
                        if (str52.equals("builtin_chrome_search")) {
                            String optString9 = this.f997k.optString("query", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString9);
                            String obj10 = AbstractC2049j.m4303h1(optString9).toString();
                            C0911g c0911g = C0817i.f2646a;
                            this.f988b = jSONObject;
                            this.f991e = contains;
                            this.f993g = 17;
                            m1719c = C0817i.m1719c(obj10, this);
                            if (m1719c == enumC1187a) {
                                return enumC1187a;
                            }
                            z3 = contains;
                            jSONObject.put("success", !AbstractC2049j.m4286Q0(r0));
                            jSONObject.put("result", (String) m1719c);
                            contains = z3;
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -1679568841:
                        JarvisApp jarvisApp3 = jarvisApp2;
                        if (str52.equals("search_and_play_youtube")) {
                            String optString10 = this.f997k.optString("query", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString10);
                            String obj11 = AbstractC2049j.m4303h1(optString10).toString();
                            c0437h2 = this.f994h.f4681h;
                            if (c0437h2 != null) {
                                c0437h2.m1027b();
                            }
                            C0197c c0197c = jarvisApp3.f4588g;
                            if (c0197c == null) {
                                AbstractC1547i.m3508h("youTubePreferences");
                                throw null;
                            }
                            String m492z = c0197c.m492z();
                            if (AbstractC2049j.m4286Q0(obj11) || AbstractC2057r.m4316z0(obj11, "video") || AbstractC2057r.m4316z0(obj11, "song") || AbstractC2057r.m4316z0(obj11, "a song") || AbstractC2057r.m4316z0(obj11, "songs")) {
                                obj11 = "my favorite song";
                            }
                            String m3445n = jarvisApp3.m3008b().m3445n(obj11);
                            jarvisApp3.m3008b().m3446p(m3445n);
                            C0248i m2029P = AbstractC0979a.m2029P(this.f994h, m3445n, m492z);
                            jSONObject.put("success", m2029P.f888a);
                            String str54 = m2029P.f890c;
                            if (str54 == null) {
                                str54 = m2029P.f888a ? AbstractC0087a.m241n("Playing ", m3445n, " on YouTube.") : "Could not play on YouTube.";
                            }
                            jSONObject.put("message", str54);
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -1138047983:
                        if (str52.equals("task_completed")) {
                            optString = this.f997k.optString("summary", "Task completed.");
                            z4 = this.f994h.f4646E;
                            if (!z4) {
                                str3 = this.f994h.f4640A;
                                if (str3 == null || AbstractC2049j.m4286Q0(str3)) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    j = this.f994h.f4642B;
                                    break;
                                }
                                Log.i("JarvisService", "Ignored a duplicate task_completed call after verified task completion");
                                jSONObject.put("success", true);
                                jSONObject.put("already_completed", true);
                                jSONObject.put("message", "This task was already completed and verified. Do not repeat the result.");
                                jSONObject.put("system_directive", "DUPLICATE COMPLETION: You already gave the final result. Remain silent and wait for the user.");
                                if (contains) {
                                }
                                c0470c2 = this.f994h.f4683i;
                                if (c0470c2 != null) {
                                }
                                return C0914j.f3069a;
                            }
                            List list3 = C0063t.f276f;
                            str = this.f994h.f4647F;
                            C0063t m957a03 = AbstractC0415l.m957a0(str);
                            JarvisConversationService jarvisConversationService9 = this.f994h;
                            str2 = jarvisConversationService9.f4647F;
                            this.f988b = jSONObject;
                            this.f989c = optString;
                            this.f990d = m957a03;
                            this.f991e = contains;
                            this.f993g = 24;
                            m3070H = JarvisConversationService.m3070H(jarvisConversationService9, str2);
                            if (m3070H == enumC1187a) {
                                return enumC1187a;
                            }
                            jSONObject2 = jSONObject;
                            c0063t = m957a03;
                            c0908d4 = (C0908d) m3070H;
                            if (this.f994h.f4662U || (this.f994h.f4663V && this.f994h.f4664W)) {
                                z32 = this.f994h.f4646E;
                                if (z32 || !c0063t.f278b || this.f994h.f4648G) {
                                    z33 = this.f994h.f4646E;
                                    if (z33 || !((Boolean) c0908d4.m1861b()).booleanValue()) {
                                        C0057n c0057n3 = C0057n.f227a;
                                        EnumC0047d enumC0047d = EnumC0047d.f137b;
                                        z34 = this.f994h.f4646E;
                                        c0057n3.m186p(enumC0047d, !z34 ? (String) c0908d4.f3060c : "There is no active autonomous task to complete");
                                        jSONObject2.put("success", false);
                                        z35 = this.f994h.f4646E;
                                        jSONObject2.put("message", "Completion is unverified: " + (!z35 ? (String) c0908d4.f3060c : "There is no active autonomous task to complete"));
                                        jSONObject2.put("system_directive", "COMPLETION REJECTED: Do not claim the task is done. The app has not verified the requested final state. Re-observe, continue only with a clear safe action, or report the blocker honestly.");
                                    } else {
                                        C0057n c0057n4 = C0057n.f227a;
                                        c0057n4.m186p(EnumC0047d.f138c, (String) c0908d4.f3060c);
                                        Log.i("JarvisService", "task_completed received: Autonomous task marked COMPLETE.");
                                        this.f994h.f4642B = System.currentTimeMillis();
                                        this.f994h.f4646E = false;
                                        boolean m183h = c0057n4.m183h(EnumC0050g.f196m, null);
                                        this.f994h.f4651J = 0;
                                        this.f994h.f4648G = false;
                                        this.f994h.f4649H = 0;
                                        JarvisConversationService jarvisConversationService10 = this.f994h;
                                        jarvisConversationService10.f4650I = null;
                                        jarvisConversationService10.f4662U = false;
                                        this.f994h.f4663V = false;
                                        this.f994h.f4664W = false;
                                        this.f994h.f4665X = GeminiConstants.RELEASE_API_KEY;
                                        interfaceC2123X = this.f994h.f4666Y;
                                        if (interfaceC2123X != null) {
                                            interfaceC2123X.mo4431a(null);
                                        }
                                        this.f994h.f4666Y = null;
                                        jSONObject2.put("success", m183h);
                                        jSONObject2.put("message", m183h ? AbstractC2059a.m4321e("Task completed and locally verified: ", optString) : "Task completion was rejected because local verification did not pass.");
                                        this.f994h.f4640A = optString;
                                        if (this.f994h.m3114Z().m794q()) {
                                            jSONObject2.put("system_directive", "SILENT EXECUTION: Do NOT speak or play audio. Task completed silently.");
                                        } else {
                                            JarvisConversationService jarvisConversationService11 = this.f994h;
                                            synchronized (jarvisConversationService11.f4687k) {
                                                m4286Q0 = AbstractC2049j.m4286Q0(jarvisConversationService11.f4687k);
                                            }
                                            if (m4286Q0) {
                                                jSONObject2.put("system_directive", "TASK COMPLETED: Speak ONE short confirmation sentence to the user in your natural voice: '" + optString + "'. Do NOT repeat if already spoken.");
                                            } else {
                                                jSONObject2.put("system_directive", "TASK RECORDED: You already confirmed completion aloud to the user. Do NOT repeat yourself. Remain completely silent.");
                                            }
                                            if (m4286Q0) {
                                                C0470c c0470c4 = this.f994h.f4683i;
                                                if (!(c0470c4 != null && c0470c4.m1047d())) {
                                                    this.f994h.f4640A = null;
                                                    textToSpeech = this.f994h.f4696o0;
                                                    if (textToSpeech != null) {
                                                        AbstractC1382f.m3302b(textToSpeech.speak(optString, 0, null, "task_done"));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    str45 = this.f994h.f4647F;
                                    Log.w("JarvisService", "Premature task_completed rejected for bulk action goal: '" + str45 + "'");
                                    jSONObject2.put("success", false);
                                    jSONObject2.put("message", "Bulk task completion rejected: no end-of-list evidence yet. Continue processing matching visible items, then scroll and re-observe until two consecutive screen signatures show no further list content.");
                                    jSONObject2.put("system_directive", "COMPLETION REJECTED: The request explicitly applies to ALL matching items. Do not claim completion. Inspect the fresh screen, process each visible matching target once, then scroll and observe again. Repeat until the app shows no further content; do not scroll past a visible target before processing it.");
                                }
                            } else {
                                Log.w("JarvisService", "Rejected Google Flow completion without verified prompt and submission (prompt=" + this.f994h.f4663V + ", generation=" + this.f994h.f4664W + ")");
                                jSONObject2.put("success", false);
                                jSONObject2.put("message", "Google Flow task is not verified complete. Confirm the prompt text is visible and a generated or processing video item is visible before reporting completion.");
                                jSONObject2.put("system_directive", "COMPLETION REJECTED: Do not tell the user the video was submitted. Inspect the current Flow screen. If the prompt is missing, enter it and verify it; if Generate has not started, click the visible Generate button and wait for a processing or generated item. Report a blocker honestly if the screen cannot confirm it.");
                            }
                            jSONObject = jSONObject2;
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -1088367209:
                        JarvisApp jarvisApp4 = jarvisApp2;
                        if (str52.equals("set_volume")) {
                            String optString11 = this.f997k.optString("action", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString11);
                            String obj12 = AbstractC2049j.m4303h1(optString11).toString();
                            Integer m3302b = this.f997k.has("percentage") ? AbstractC1382f.m3302b(this.f997k.optInt("percentage", 50)) : null;
                            if (AbstractC1547i.m3501a(obj12, "set") && m3302b != null) {
                                m443b = jarvisApp4.m3009c().m451l(m3302b.intValue());
                                z5 = true;
                            } else if (AbstractC1547i.m3501a(obj12, "increase")) {
                                z5 = true;
                                m443b = jarvisApp4.m3009c().m443b(true);
                            } else {
                                z5 = true;
                                m443b = AbstractC1547i.m3501a(obj12, "decrease") ? jarvisApp4.m3009c().m443b(false) : "Volume unchanged.";
                            }
                            jSONObject.put("success", z5);
                            jSONObject.put("message", m443b);
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -981727425:
                        if (str52.equals("call_contact")) {
                            String optString12 = this.f997k.optString("contact_name", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString12);
                            String obj13 = AbstractC2049j.m4303h1(optString12).toString();
                            c0437h3 = this.f994h.f4681h;
                            if (c0437h3 != null) {
                                c0437h3.m1027b();
                            }
                            AbstractC0979a m873h = AbstractC0407d.m873h(this.f994h, obj13);
                            if (m873h instanceof C0823o) {
                                c0908d = new C0908d(AbstractC1382f.m3301a(true), AbstractC0087a.m241n("Calling ", ((C0823o) m873h).m1721e0().m1722a(), "."));
                            } else {
                                if (m873h instanceof C0822n) {
                                    c0908d2 = new C0908d(AbstractC1382f.m3301a(false), AbstractC0087a.m241n("Could not find contact ", obj13, "."));
                                } else if (m873h instanceof C0821m) {
                                    c0908d2 = new C0908d(AbstractC1382f.m3301a(false), AbstractC0087a.m241n("Multiple contacts found for ", obj13, "."));
                                } else if (m873h instanceof C0820l) {
                                    c0908d = new C0908d(AbstractC1382f.m3301a(false), "Contacts permission is not granted, so JARVIS cannot look up that saved contact.");
                                } else if (m873h instanceof C0819k) {
                                    c0908d = new C0908d(AbstractC1382f.m3301a(false), "Phone call permission is not granted.");
                                } else {
                                    if (!(m873h instanceof C0818j)) {
                                        throw new C0906b();
                                    }
                                    c0908d = new C0908d(AbstractC1382f.m3301a(false), "Could not place phone call.");
                                }
                                c0908d = c0908d2;
                            }
                            boolean booleanValue6 = ((Boolean) c0908d.f3059b).booleanValue();
                            String str55 = (String) c0908d.m1860a();
                            jSONObject.put("success", booleanValue6);
                            jSONObject.put("message", str55);
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -909469597:
                        if (str52.equals("press_key")) {
                            String optString13 = this.f997k.optString("key", "back");
                            C0848A m1632q2 = C0848A.f2733k.m1632q();
                            AbstractC1547i.m3502b(optString13);
                            this.f988b = jSONObject;
                            this.f991e = contains;
                            this.f993g = 23;
                            m1757s = m1632q2.m1757s(optString13, this);
                            if (m1757s == enumC1187a) {
                                return enumC1187a;
                            }
                            z3 = contains;
                            C0853e c0853e5 = (C0853e) m1757s;
                            jSONObject.put("success", c0853e5.m1768d());
                            jSONObject.put("message", c0853e5.m1766b());
                            contains = z3;
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -836694132:
                        JarvisApp jarvisApp5 = jarvisApp2;
                        if (str52.equals("search_youtube")) {
                            String optString14 = this.f997k.optString("query", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString14);
                            String obj14 = AbstractC2049j.m4303h1(optString14).toString();
                            String lowerCase = obj14.toLowerCase(Locale.ROOT);
                            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                            m4312D0 = AbstractC2057r.m4312D0(lowerCase, "play ", false);
                            if (!m4312D0 && !AbstractC1547i.m3501a(lowerCase, "play") && !AbstractC1547i.m3501a(lowerCase, "video") && !AbstractC1547i.m3501a(lowerCase, "play video") && !AbstractC1547i.m3501a(lowerCase, "a video") && !AbstractC1547i.m3501a(lowerCase, "song") && !AbstractC1547i.m3501a(lowerCase, "play song") && !AbstractC1547i.m3501a(lowerCase, "a song") && !AbstractC1547i.m3501a(lowerCase, "music")) {
                                m4276G0 = AbstractC2049j.m4276G0(lowerCase, " chalao", false);
                                if (!m4276G0) {
                                    m4276G02 = AbstractC2049j.m4276G0(lowerCase, " bajao", false);
                                    if (!m4276G02) {
                                        z6 = false;
                                        if (z6) {
                                            C0248i m2030Q = AbstractC0979a.m2030Q(this.f994h, obj14);
                                            jSONObject.put("success", m2030Q.f888a);
                                            String str56 = m2030Q.f890c;
                                            if (str56 == null) {
                                                str56 = "Opened YouTube search results.";
                                            }
                                            jSONObject.put("message", str56);
                                        } else {
                                            Log.i("JarvisService", "STRICT RULE INTERCEPTION: search_youtube called with play intent ('" + obj14 + "') -> rerouting to search_and_play_youtube!");
                                            c0437h4 = this.f994h.f4681h;
                                            if (c0437h4 != null) {
                                                c0437h4.m1027b();
                                            }
                                            C0197c c0197c2 = jarvisApp5.f4588g;
                                            if (c0197c2 == null) {
                                                AbstractC1547i.m3508h("youTubePreferences");
                                                throw null;
                                            }
                                            String m492z2 = c0197c2.m492z();
                                            String m3445n2 = jarvisApp5.m3008b().m3445n((AbstractC2049j.m4286Q0(obj14) || AbstractC2057r.m4316z0(obj14, "video") || AbstractC2057r.m4316z0(obj14, "play video") || AbstractC2057r.m4316z0(obj14, "song") || AbstractC2057r.m4316z0(obj14, "play song") || AbstractC2057r.m4316z0(obj14, "a song") || AbstractC2057r.m4316z0(obj14, "songs")) ? "my favorite song" : AbstractC0087a.m242o("(?i)^play\\s+", "compile(...)", obj14, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)"));
                                            jarvisApp5.m3008b().m3446p(m3445n2);
                                            C0248i m2029P2 = AbstractC0979a.m2029P(this.f994h, m3445n2, m492z2);
                                            jSONObject.put("success", m2029P2.f888a);
                                            String str57 = m2029P2.f890c;
                                            if (str57 == null) {
                                                str57 = m2029P2.f888a ? AbstractC0087a.m241n("Playing ", m3445n2, " on YouTube.") : "Could not play on YouTube.";
                                            }
                                            jSONObject.put("message", str57);
                                        }
                                        if (contains) {
                                        }
                                        c0470c2 = this.f994h.f4683i;
                                        if (c0470c2 != null) {
                                        }
                                        return C0914j.f3069a;
                                    }
                                }
                            }
                            z6 = true;
                            if (z6) {
                            }
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -504325460:
                        JarvisApp jarvisApp6 = jarvisApp2;
                        if (str52.equals("open_app")) {
                            String optString15 = this.f997k.optString("app_name", GeminiConstants.RELEASE_API_KEY);
                            if (this.f997k.has("app_number")) {
                                z7 = true;
                                num = AbstractC1382f.m3302b(this.f997k.optInt("app_number", 1));
                            } else {
                                z7 = true;
                                num = null;
                            }
                            jarvisApp6.m3009c();
                            AbstractC1547i.m3502b(optString15);
                            String m441h = C0194e.m441h(optString15);
                            if (m441h != null) {
                                if (AbstractC2049j.m4276G0(m441h, "flow.google", z7)) {
                                    JarvisConversationService jarvisConversationService12 = this.f994h;
                                    str8 = jarvisConversationService12.f4647F;
                                    if (JarvisConversationService.m3095s(jarvisConversationService12, str8)) {
                                        this.f994h.f4662U = z7;
                                    }
                                }
                                Log.i("JarvisService", "open_app: '" + optString15 + "' is web platform, target URL: " + m441h);
                                C0752e c0752e4 = JarvisAccessibilityService.f4595v;
                                JarvisAccessibilityService m1621r3 = C0752e.m1621r();
                                if (m1621r3 == null || (m3034D = m1621r3.m3034D()) == null || (packageName = m3034D.getPackageName()) == null || (str5 = packageName.toString()) == null) {
                                    str5 = GeminiConstants.RELEASE_API_KEY;
                                }
                                boolean z36 = AbstractC2049j.m4276G0(str5, "chrome", true) || AbstractC2049j.m4276G0(str5, "browser", true);
                                long currentTimeMillis2 = System.currentTimeMillis();
                                if (z36 && AbstractC1547i.m3501a(this.f994h.f4644C, m441h) && currentTimeMillis2 - this.f994h.f4645D < 20000) {
                                    Log.i("JarvisService", "open_app: already on " + m441h + " in Chrome. Suppressing redundant re-open.");
                                    C0848A m1632q3 = C0848A.f2733k.m1632q();
                                    JarvisConversationService jarvisConversationService13 = this.f994h;
                                    this.f988b = jSONObject;
                                    this.f989c = m441h;
                                    this.f991e = contains;
                                    this.f993g = 2;
                                    m3071I = JarvisConversationService.m3071I(jarvisConversationService13, m1632q3, m441h, this);
                                    if (m3071I == enumC1187a) {
                                        return enumC1187a;
                                    }
                                    jSONObject4 = jSONObject;
                                    str7 = m441h;
                                    z8 = contains;
                                    str28 = (String) ((C0908d) m3071I).m1860a();
                                    jSONObject4.put("success", true);
                                    jSONObject4.put("verified", true);
                                    jSONObject4.put("message", "Already on " + str7 + " in Chrome. The page is currently open on screen. DO NOT call open_app or open_website again! Locate UI elements on screen (e.g. '+ New project' or prompt box) and proceed.");
                                    if (!AbstractC2049j.m4286Q0(str28)) {
                                        jSONObject4.put("current_screen_elements", str28);
                                    }
                                    contains = z8;
                                    jSONObject = jSONObject4;
                                    if (contains) {
                                    }
                                    c0470c2 = this.f994h.f4683i;
                                    if (c0470c2 != null) {
                                    }
                                    return C0914j.f3069a;
                                }
                                this.f994h.f4644C = m441h;
                                this.f994h.f4645D = currentTimeMillis2;
                                String concat = "open-url:".concat(m441h);
                                C0319z c0319z = new C0319z(jarvisApp6, m441h, null);
                                this.f988b = jSONObject;
                                this.f989c = m441h;
                                this.f991e = contains;
                                this.f993g = 3;
                                m181e2 = C0057n.f227a.m181e(concat, c0319z, this);
                                if (m181e2 == enumC1187a) {
                                    return enumC1187a;
                                }
                                jSONObject4 = jSONObject;
                                str6 = m441h;
                                z8 = contains;
                                booleanValue = ((Boolean) m181e2).booleanValue();
                                jSONObject4.put("success", booleanValue);
                                if (booleanValue) {
                                    str29 = "Failed to open ";
                                    str30 = ".";
                                } else {
                                    str29 = "Opened ";
                                    str30 = " in Chrome.";
                                }
                                jSONObject4.put("message", AbstractC0087a.m241n(str29, str6, str30));
                                C0848A m1632q4 = C0848A.f2733k.m1632q();
                                JarvisConversationService jarvisConversationService14 = this.f994h;
                                this.f988b = jSONObject4;
                                this.f989c = str6;
                                this.f991e = z8;
                                this.f993g = 4;
                                m3071I3 = JarvisConversationService.m3071I(jarvisConversationService14, m1632q4, str6, this);
                                if (m3071I3 == enumC1187a) {
                                    return enumC1187a;
                                }
                                C0908d c0908d5 = (C0908d) m3071I3;
                                booleanValue2 = ((Boolean) c0908d5.f3059b).booleanValue();
                                str31 = (String) c0908d5.m1860a();
                                if (AbstractC2049j.m4286Q0(str31)) {
                                    jSONObject4.put("current_screen_elements", "Navigated to " + str6 + ". Use the latest available screen context; inspect_screen returns accessibility text unless Screen Share has a confirmed frame.");
                                } else {
                                    jSONObject4.put("current_screen_elements", str31);
                                }
                                if (!booleanValue2) {
                                    jSONObject4.put("message", "Navigation was requested, but Chrome has not yet confirmed the destination page. Wait and inspect the current screen before tapping or typing.");
                                }
                                jSONObject4.put("verified", booleanValue2);
                                contains = z8;
                                jSONObject = jSONObject4;
                                if (contains) {
                                }
                                c0470c2 = this.f994h.f4683i;
                                if (c0470c2 != null) {
                                }
                                return C0914j.f3069a;
                            }
                            String concat2 = "open-app:".concat(optString15);
                            C0315v c0315v = new C0315v(this.f994h, optString15, num, null);
                            this.f988b = jSONObject;
                            this.f989c = optString15;
                            this.f991e = contains;
                            this.f993g = 5;
                            m181e = C0057n.f227a.m181e(concat2, c0315v, this);
                            if (m181e == enumC1187a) {
                                return enumC1187a;
                            }
                            str4 = optString15;
                            jSONObject3 = jSONObject;
                            booleanValue3 = ((Boolean) m181e).booleanValue();
                            if (booleanValue3) {
                                jSONObject3.put("success", false);
                                jSONObject3.put("message", "Could not find or open " + str4 + ".");
                                jSONObject = jSONObject3;
                                if (contains) {
                                }
                                c0470c2 = this.f994h.f4683i;
                                if (c0470c2 != null) {
                                }
                                return C0914j.f3069a;
                            }
                            Log.i("JarvisService", "open_app: launched native app '" + str4 + "'");
                            jSONObject3.put("success", true);
                            jSONObject3.put("message", "Opened " + str4 + " app.");
                            C0848A m1632q5 = C0848A.f2733k.m1632q();
                            str32 = this.f994h.f4647F;
                            String m3076W2 = JarvisConversationService.m3076W(str32);
                            this.f988b = jSONObject3;
                            this.f989c = str4;
                            this.f990d = m1632q5;
                            this.f991e = contains;
                            this.f992f = booleanValue3;
                            this.f993g = 6;
                            m1760w = m1632q5.m1760w(null, m3076W2, 12000L, this);
                            if (m1760w == enumC1187a) {
                                return enumC1187a;
                            }
                            str33 = str4;
                            z19 = contains;
                            c0848a = m1632q5;
                            c0855g = (C0855g) m1760w;
                            m1620o = C0752e.m1620o(c0855g.f2787b, c0855g.f2788c);
                            if (AbstractC2049j.m4286Q0(m1620o)) {
                                jSONObject3.put("current_screen_elements", m1620o);
                            } else {
                                jSONObject3.put("current_screen_elements", "Opened " + str33 + ". Use the latest available screen context; inspect_screen returns accessibility text unless Screen Share has a confirmed frame.");
                            }
                            C0752e c0752e5 = JarvisAccessibilityService.f4595v;
                            JarvisAccessibilityService m1621r4 = C0752e.m1621r();
                            obj6 = (m1621r4 != null || (m3034D4 = m1621r4.m3034D()) == null || (packageName6 = m3034D4.getPackageName()) == null) ? null : packageName6.toString();
                            if (obj6 == null) {
                                obj6 = GeminiConstants.RELEASE_API_KEY;
                            }
                            str34 = this.f994h.f4647F;
                            String m3076W3 = JarvisConversationService.m3076W(str34);
                            if (c0855g.m1782a()) {
                                if (m3076W3 != null ? AbstractC2049j.m4276G0(obj6, m3076W3, true) : !AbstractC2049j.m4286Q0(obj6)) {
                                    z20 = true;
                                    jSONObject3.put("verified", z20);
                                    str35 = this.f994h.f4647F;
                                    if (AbstractC1547i.m3501a(JarvisConversationService.m3076W(str35), "spotify")) {
                                        List<String> m1931g02 = AbstractC0930j.m1931g0("play", "bajao", "chalao", "gaana chala", "gana chala");
                                        JarvisConversationService jarvisConversationService15 = this.f994h;
                                        if (!m1931g02.isEmpty()) {
                                            for (String str58 : m1931g02) {
                                                str37 = jarvisConversationService15.f4647F;
                                                if (AbstractC2049j.m4276G0(str37, str58, true)) {
                                                    z22 = true;
                                                    if (z22) {
                                                        z21 = true;
                                                        if (booleanValue3 && z21) {
                                                            AbstractC1547i.m3502b(str33);
                                                            if (AbstractC2049j.m4276G0(str33, "spotify", true)) {
                                                                str36 = this.f994h.f4647F;
                                                                this.f988b = jSONObject3;
                                                                this.f989c = null;
                                                                this.f990d = null;
                                                                this.f991e = z19;
                                                                this.f993g = 7;
                                                                m1759v = c0848a.m1759v(str36, this);
                                                                if (m1759v == enumC1187a) {
                                                                    return enumC1187a;
                                                                }
                                                                c0853e = (C0853e) m1759v;
                                                                jSONObject3.put("success", c0853e.m1768d());
                                                                Boolean m1769e4 = c0853e.m1769e();
                                                                jSONObject3.put("verified", m1769e4 == null ? m1769e4.booleanValue() : false);
                                                                jSONObject3.put("message", c0853e.m1766b());
                                                                if (!AbstractC2049j.m4286Q0(c0853e.m1765a())) {
                                                                    jSONObject3.put("current_screen_elements", c0853e.m1765a());
                                                                }
                                                            }
                                                        }
                                                        contains = z19;
                                                        jSONObject = jSONObject3;
                                                        if (contains) {
                                                        }
                                                        c0470c2 = this.f994h.f4683i;
                                                        if (c0470c2 != null) {
                                                        }
                                                        return C0914j.f3069a;
                                                    }
                                                }
                                            }
                                        }
                                        z22 = false;
                                        if (z22) {
                                        }
                                    }
                                    z21 = false;
                                    if (booleanValue3) {
                                        AbstractC1547i.m3502b(str33);
                                        if (AbstractC2049j.m4276G0(str33, "spotify", true)) {
                                        }
                                    }
                                    contains = z19;
                                    jSONObject = jSONObject3;
                                    if (contains) {
                                    }
                                    c0470c2 = this.f994h.f4683i;
                                    if (c0470c2 != null) {
                                    }
                                    return C0914j.f3069a;
                                }
                            }
                            z20 = false;
                            jSONObject3.put("verified", z20);
                            str35 = this.f994h.f4647F;
                            if (AbstractC1547i.m3501a(JarvisConversationService.m3076W(str35), "spotify")) {
                            }
                            z21 = false;
                            if (booleanValue3) {
                            }
                            contains = z19;
                            jSONObject = jSONObject3;
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -469927333:
                        if (str52.equals("go_to_background")) {
                            JarvisConversationService jarvisConversationService16 = this.f994h;
                            String sb2 = jarvisConversationService16.f4689l.toString();
                            AbstractC1547i.m3504d("toString(...)", sb2);
                            if (JarvisConversationService.m3094r(jarvisConversationService16, sb2)) {
                                z9 = this.f994h.f4646E;
                                if (z9) {
                                    jSONObject.put("success", false);
                                    jSONObject.put("message", "REFUSED: a task is still running. Do NOT go to background. Continue the task, or tell the user honestly what is blocking it.");
                                } else {
                                    this.f994h.m3116b0();
                                    this.f994h.m3109T();
                                    jSONObject.put("success", true);
                                    jSONObject.put("message", "Sent JARVIS to background standby mode.");
                                }
                            } else {
                                jSONObject.put("success", false);
                                jSONObject.put("message", "REFUSED: The user's current request did not explicitly ask Jarvis to go to standby. Keep the conversation active and continue the requested task.");
                            }
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -303129353:
                        if (str52.equals("inspect_screen")) {
                            C0848A m1632q6 = C0848A.f2733k.m1632q();
                            this.f988b = jSONObject;
                            this.f991e = contains;
                            this.f993g = 25;
                            m1758t = m1632q6.m1758t(this);
                            if (m1758t == enumC1187a) {
                                return enumC1187a;
                            }
                            z3 = contains;
                            jSONObject.put("success", true);
                            jSONObject.put("screen_summary", (String) m1758t);
                            jSONObject.put("message", "Screen inspected successfully.");
                            contains = z3;
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -78383893:
                        if (str52.equals("whatsapp_call")) {
                            String optString16 = this.f997k.optString("recipient_name", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString16);
                            String obj15 = AbstractC2049j.m4303h1(optString16).toString();
                            String optString17 = this.f997k.optString("call_type", "voice");
                            AbstractC1547i.m3504d("optString(...)", optString17);
                            String obj16 = AbstractC2049j.m4303h1(optString17).toString();
                            if (this.f997k.has("app_number")) {
                                z10 = true;
                                num3 = AbstractC1382f.m3302b(this.f997k.optInt("app_number", 1));
                            } else {
                                z10 = true;
                            }
                            boolean optBoolean3 = this.f997k.optBoolean("confirmed", z10);
                            c0437h5 = this.f994h.f4681h;
                            if (c0437h5 != null) {
                                c0437h5.m1027b();
                            }
                            AbstractC0979a m986u0 = AbstractC0415l.m986u0(this.f994h, obj15, obj16, num3, optBoolean3);
                            if (m986u0 instanceof C0801C) {
                                c0908d3 = new C0908d(AbstractC1382f.m3301a(true), AbstractC0087a.m241n("Calling ", ((C0801C) m986u0).m1707e0(), " on WhatsApp."));
                            } else if (m986u0 instanceof C0800B) {
                                c0908d3 = new C0908d(AbstractC1382f.m3301a(true), AbstractC0087a.m241n("Please confirm WhatsApp call to ", ((C0800B) m986u0).m1706e0(), "."));
                            } else if (m986u0 instanceof C0834z) {
                                c0908d3 = new C0908d(AbstractC1382f.m3301a(false), "Multiple WhatsApp apps found. Please specify WhatsApp 1 or 2.");
                            } else if (m986u0 instanceof C0831w) {
                                c0908d3 = new C0908d(AbstractC1382f.m3301a(false), AbstractC0087a.m241n("Could not find contact ", ((C0831w) m986u0).m1725e0(), "."));
                            } else if (m986u0 instanceof C0799A) {
                                c0908d3 = new C0908d(AbstractC1382f.m3301a(false), AbstractC0087a.m241n("Multiple contacts found for ", ((C0799A) m986u0).m1705e0(), "."));
                            } else if (m986u0 instanceof C0833y) {
                                c0908d3 = new C0908d(AbstractC1382f.m3301a(false), "Contacts permission not granted.");
                            } else {
                                if (!(m986u0 instanceof C0832x)) {
                                    throw new C0906b();
                                }
                                c0908d3 = new C0908d(AbstractC1382f.m3301a(false), ((C0832x) m986u0).m1726e0());
                            }
                            boolean booleanValue7 = ((Boolean) c0908d3.f3059b).booleanValue();
                            String str59 = (String) c0908d3.m1860a();
                            jSONObject.put("success", booleanValue7);
                            jSONObject.put("message", str59);
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case -67252684:
                        if (str52.equals("media_playback_control")) {
                            String optString18 = this.f997k.optString("action", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString18);
                            String obj17 = AbstractC2049j.m4303h1(optString18).toString();
                            jSONObject.put("success", AbstractC0979a.m2031R(this.f994h, obj17));
                            jSONObject.put("message", "Media action '" + obj17 + "' performed.");
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case 120333091:
                        JarvisApp jarvisApp7 = jarvisApp2;
                        if (str52.equals("set_flashlight")) {
                            String m450k = jarvisApp7.m3009c().m450k(this.f997k.optBoolean("enabled", true));
                            jSONObject.put("success", true);
                            jSONObject.put("message", m450k);
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case 466635624:
                        if (str52.equals("click_ui_element")) {
                            optString2 = this.f997k.optString("target_name", GeminiConstants.RELEASE_API_KEY);
                            Integer m3302b2 = this.f997k.has("element_id") ? AbstractC1382f.m3302b(this.f997k.optInt("element_id")) : null;
                            boolean optBoolean4 = this.f997k.optBoolean("is_toggle", false);
                            String optString19 = this.f997k.optString("description", GeminiConstants.RELEASE_API_KEY);
                            Integer m3302b3 = this.f997k.has("x") ? AbstractC1382f.m3302b(this.f997k.optInt("x")) : null;
                            Integer m3302b4 = this.f997k.has("y") ? AbstractC1382f.m3302b(this.f997k.optInt("y")) : null;
                            C0848A m1632q7 = C0848A.f2733k.m1632q();
                            C0752e c0752e6 = JarvisAccessibilityService.f4595v;
                            JarvisAccessibilityService m1621r5 = C0752e.m1621r();
                            AccessibilityNodeInfo m3034D5 = m1621r5 != null ? m1621r5.m3034D() : null;
                            if (m3034D5 != null && (packageName2 = m3034D5.getPackageName()) != null && (obj2 = packageName2.toString()) != null && AbstractC2049j.m4276G0(obj2, "instagram", true)) {
                                List<C0854f> m1628B2 = new C0752e().m1628B(m3034D5);
                                if (!m1628B2.isEmpty()) {
                                    for (C0854f c0854f : m1628B2) {
                                        if (c0854f.m1778i() && AbstractC2057r.m4312D0(AbstractC2049j.m4303h1(c0854f.m1775f()).toString(), "Unlike", true)) {
                                            z11 = true;
                                            m3115a0 = this.f994h.m3115a0();
                                            if (!m3115a0 && z11) {
                                                str12 = this.f994h.f4647F;
                                                this.f988b = jSONObject;
                                                this.f989c = optString2;
                                                this.f991e = contains;
                                                this.f993g = 18;
                                                m4522y2 = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0869u(m1632q7, null, str12), this);
                                                if (m4522y2 == enumC1187a) {
                                                    return enumC1187a;
                                                }
                                                jSONObject5 = jSONObject;
                                                z13 = contains;
                                                c0853e2 = (C0853e) m4522y2;
                                                contains = z13;
                                                jSONObject = jSONObject5;
                                                jSONObject.put("success", c0853e2.m1768d());
                                                jSONObject.put("message", c0853e2.m1766b());
                                                m1769e = c0853e2.m1769e();
                                                if (m1769e != null) {
                                                }
                                                if (!AbstractC2049j.m4286Q0(c0853e2.m1765a())) {
                                                }
                                                m3115a04 = this.f994h.m3115a0();
                                                if (m3115a04) {
                                                }
                                                z25 = false;
                                                if (z25) {
                                                }
                                                if (!z25) {
                                                }
                                                AbstractC1547i.m3502b(optString2);
                                                Locale locale2 = Locale.ROOT;
                                                String m244q = AbstractC0087a.m244q(locale2, "ROOT", optString2, locale2, "toLowerCase(...)");
                                                m4276G04 = AbstractC2049j.m4276G0(m244q, "generate", false);
                                                if (!m4276G04) {
                                                }
                                                z26 = true;
                                                if (this.f994h.f4662U) {
                                                }
                                                if (c0853e2.m1767c()) {
                                                }
                                                if (contains) {
                                                }
                                                c0470c2 = this.f994h.f4683i;
                                                if (c0470c2 != null) {
                                                }
                                                return C0914j.f3069a;
                                            }
                                            AbstractC1547i.m3502b(optString2);
                                            str9 = this.f994h.f4647F;
                                            if (AbstractC2049j.m4276G0(str9, "chrome", true)) {
                                                str11 = this.f994h.f4647F;
                                                if (AbstractC2049j.m4276G0(str11, "settings", true)) {
                                                    z12 = true;
                                                    m3115a02 = this.f994h.m3115a0();
                                                    str10 = this.f994h.f4647F;
                                                    this.f988b = jSONObject;
                                                    this.f989c = optString2;
                                                    this.f991e = contains;
                                                    this.f993g = 19;
                                                    m4522y = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0861m(str10, m1632q7, optString2, optString19, m3302b3, m3302b4, m3115a02, optBoolean4, m3302b2, z12, null), this);
                                                    if (m4522y == enumC1187a) {
                                                        return enumC1187a;
                                                    }
                                                    jSONObject5 = jSONObject;
                                                    z13 = contains;
                                                    c0853e2 = (C0853e) m4522y;
                                                    contains = z13;
                                                    jSONObject = jSONObject5;
                                                    jSONObject.put("success", c0853e2.m1768d());
                                                    jSONObject.put("message", c0853e2.m1766b());
                                                    m1769e = c0853e2.m1769e();
                                                    if (m1769e != null) {
                                                        jSONObject.put("verified", m1769e.booleanValue());
                                                    }
                                                    if (!AbstractC2049j.m4286Q0(c0853e2.m1765a())) {
                                                        jSONObject.put("current_screen_elements", c0853e2.m1765a());
                                                    }
                                                    m3115a04 = this.f994h.m3115a0();
                                                    if (m3115a04) {
                                                        z24 = true;
                                                    } else {
                                                        z24 = true;
                                                        if (AbstractC1547i.m3501a(c0853e2.m1769e(), AbstractC1382f.m3301a(true)) && AbstractC2049j.m4276G0(c0853e2.m1766b(), "stable end", true)) {
                                                            z25 = true;
                                                            if (z25) {
                                                                this.f994h.f4648G = z24;
                                                                C0057n c0057n5 = C0057n.f227a;
                                                                C0048e c0048e = C0057n.f228b;
                                                                if (c0048e != null) {
                                                                    this.f994h.f4648G = c0048e.f152H == EnumC0047d.f140e && !c0048e.f172r.isEmpty();
                                                                }
                                                            }
                                                            if (!z25) {
                                                                z29 = this.f994h.f4646E;
                                                                if (z29) {
                                                                    List list4 = C0063t.f276f;
                                                                    str43 = this.f994h.f4647F;
                                                                    if (AbstractC0415l.m957a0(str43).f278b && c0853e2.m1768d()) {
                                                                        this.f994h.f4648G = false;
                                                                        this.f994h.f4649H = 0;
                                                                        this.f994h.f4650I = null;
                                                                    }
                                                                }
                                                            }
                                                            AbstractC1547i.m3502b(optString2);
                                                            Locale locale22 = Locale.ROOT;
                                                            String m244q2 = AbstractC0087a.m244q(locale22, "ROOT", optString2, locale22, "toLowerCase(...)");
                                                            m4276G04 = AbstractC2049j.m4276G0(m244q2, "generate", false);
                                                            if (!m4276G04) {
                                                                m4276G07 = AbstractC2049j.m4276G0(m244q2, "start generation", false);
                                                                if (!m4276G07) {
                                                                    m4276G08 = AbstractC2049j.m4276G0(m244q2, "submit", false);
                                                                    if (!m4276G08) {
                                                                        m4276G09 = AbstractC2049j.m4276G0(m244q2, "create arrow", false);
                                                                        if (!m4276G09) {
                                                                            z26 = false;
                                                                            if (this.f994h.f4662U && this.f994h.f4663V && z26 && c0853e2.m1768d()) {
                                                                                String lowerCase2 = c0853e2.m1765a().toLowerCase(locale22);
                                                                                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                                                                                str42 = this.f994h.f4665X;
                                                                                String lowerCase3 = AbstractC2049j.m4303h1(str42).toString().toLowerCase(locale22);
                                                                                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
                                                                                m4302g1 = AbstractC2049j.m4302g1(20, lowerCase3);
                                                                                if (m4302g1.length() >= 8) {
                                                                                    m4276G06 = AbstractC2049j.m4276G0(lowerCase2, m4302g1, false);
                                                                                    if (m4276G06) {
                                                                                        z27 = true;
                                                                                        m1931g0 = AbstractC0930j.m1931g0("created oct", "generating", "generation in progress", "video generated");
                                                                                        if (!m1931g0.isEmpty()) {
                                                                                            Iterator it = m1931g0.iterator();
                                                                                            while (it.hasNext()) {
                                                                                                m4276G05 = AbstractC2049j.m4276G0(lowerCase2, (CharSequence) it.next(), false);
                                                                                                if (m4276G05) {
                                                                                                    z28 = true;
                                                                                                    this.f994h.f4664W = !z27 && z28;
                                                                                                    Log.i("JarvisService", "Flow submit verification: prompt=" + this.f994h.f4663V + ", generation=" + this.f994h.f4664W + ", tapVerified=" + c0853e2.m1769e());
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        z28 = false;
                                                                                        this.f994h.f4664W = !z27 && z28;
                                                                                        Log.i("JarvisService", "Flow submit verification: prompt=" + this.f994h.f4663V + ", generation=" + this.f994h.f4664W + ", tapVerified=" + c0853e2.m1769e());
                                                                                    }
                                                                                }
                                                                                z27 = false;
                                                                                m1931g0 = AbstractC0930j.m1931g0("created oct", "generating", "generation in progress", "video generated");
                                                                                if (!m1931g0.isEmpty()) {
                                                                                }
                                                                                z28 = false;
                                                                                this.f994h.f4664W = !z27 && z28;
                                                                                Log.i("JarvisService", "Flow submit verification: prompt=" + this.f994h.f4663V + ", generation=" + this.f994h.f4664W + ", tapVerified=" + c0853e2.m1769e());
                                                                            }
                                                                            if (c0853e2.m1767c()) {
                                                                                jSONObject.put("requires_confirmation", true);
                                                                                this.f994h.f4653L = true;
                                                                                C0057n.f227a.m192x(EnumC0050g.f195l);
                                                                            }
                                                                            if (contains) {
                                                                            }
                                                                            c0470c2 = this.f994h.f4683i;
                                                                            if (c0470c2 != null) {
                                                                            }
                                                                            return C0914j.f3069a;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            z26 = true;
                                                            if (this.f994h.f4662U) {
                                                                String lowerCase22 = c0853e2.m1765a().toLowerCase(locale22);
                                                                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase22);
                                                                str42 = this.f994h.f4665X;
                                                                String lowerCase32 = AbstractC2049j.m4303h1(str42).toString().toLowerCase(locale22);
                                                                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase32);
                                                                m4302g1 = AbstractC2049j.m4302g1(20, lowerCase32);
                                                                if (m4302g1.length() >= 8) {
                                                                }
                                                                z27 = false;
                                                                m1931g0 = AbstractC0930j.m1931g0("created oct", "generating", "generation in progress", "video generated");
                                                                if (!m1931g0.isEmpty()) {
                                                                }
                                                                z28 = false;
                                                                this.f994h.f4664W = !z27 && z28;
                                                                Log.i("JarvisService", "Flow submit verification: prompt=" + this.f994h.f4663V + ", generation=" + this.f994h.f4664W + ", tapVerified=" + c0853e2.m1769e());
                                                            }
                                                            if (c0853e2.m1767c()) {
                                                            }
                                                            if (contains) {
                                                            }
                                                            c0470c2 = this.f994h.f4683i;
                                                            if (c0470c2 != null) {
                                                            }
                                                            return C0914j.f3069a;
                                                        }
                                                    }
                                                    z25 = false;
                                                    if (z25) {
                                                    }
                                                    if (!z25) {
                                                    }
                                                    AbstractC1547i.m3502b(optString2);
                                                    Locale locale222 = Locale.ROOT;
                                                    String m244q22 = AbstractC0087a.m244q(locale222, "ROOT", optString2, locale222, "toLowerCase(...)");
                                                    m4276G04 = AbstractC2049j.m4276G0(m244q22, "generate", false);
                                                    if (!m4276G04) {
                                                    }
                                                    z26 = true;
                                                    if (this.f994h.f4662U) {
                                                    }
                                                    if (c0853e2.m1767c()) {
                                                    }
                                                    if (contains) {
                                                    }
                                                    c0470c2 = this.f994h.f4683i;
                                                    if (c0470c2 != null) {
                                                    }
                                                    return C0914j.f3069a;
                                                }
                                            }
                                            z12 = false;
                                            m3115a02 = this.f994h.m3115a0();
                                            str10 = this.f994h.f4647F;
                                            this.f988b = jSONObject;
                                            this.f989c = optString2;
                                            this.f991e = contains;
                                            this.f993g = 19;
                                            m4522y = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0861m(str10, m1632q7, optString2, optString19, m3302b3, m3302b4, m3115a02, optBoolean4, m3302b2, z12, null), this);
                                            if (m4522y == enumC1187a) {
                                            }
                                        }
                                    }
                                }
                            }
                            z11 = false;
                            m3115a0 = this.f994h.m3115a0();
                            if (!m3115a0) {
                            }
                            AbstractC1547i.m3502b(optString2);
                            str9 = this.f994h.f4647F;
                            if (AbstractC2049j.m4276G0(str9, "chrome", true)) {
                            }
                            z12 = false;
                            m3115a02 = this.f994h.m3115a0();
                            str10 = this.f994h.f4647F;
                            this.f988b = jSONObject;
                            this.f989c = optString2;
                            this.f991e = contains;
                            this.f993g = 19;
                            m4522y = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0861m(str10, m1632q7, optString2, optString19, m3302b3, m3302b4, m3115a02, optBoolean4, m3302b2, z12, null), this);
                            if (m4522y == enumC1187a) {
                            }
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case 519365394:
                        if (str52.equals("type_text")) {
                            optString3 = this.f997k.optString("text", GeminiConstants.RELEASE_API_KEY);
                            String optString20 = this.f997k.optString("target_input_name", GeminiConstants.RELEASE_API_KEY);
                            boolean optBoolean5 = this.f997k.optBoolean("submit", false);
                            Integer m3302b5 = this.f997k.has("x") ? AbstractC1382f.m3302b(this.f997k.optInt("x")) : null;
                            Integer m3302b6 = this.f997k.has("y") ? AbstractC1382f.m3302b(this.f997k.optInt("y")) : null;
                            C0848A m1632q8 = C0848A.f2733k.m1632q();
                            AbstractC1547i.m3502b(optString3);
                            AbstractC1547i.m3502b(optString20);
                            String str60 = !AbstractC2049j.m4286Q0(optString20) ? optString20 : null;
                            this.f988b = jSONObject;
                            this.f989c = optString3;
                            this.f990d = optString20;
                            this.f991e = contains;
                            this.f993g = 20;
                            m4522y3 = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0865q(m1632q8, str60, m3302b5, m3302b6, optBoolean5, optString3, null), this);
                            if (m4522y3 == enumC1187a) {
                                return enumC1187a;
                            }
                            jSONObject2 = jSONObject;
                            str13 = optString20;
                            c0853e3 = (C0853e) m4522y3;
                            jSONObject2.put("success", c0853e3.m1768d());
                            jSONObject2.put("message", c0853e3.m1766b());
                            m1769e2 = c0853e3.m1769e();
                            if (m1769e2 != null) {
                                jSONObject2.put("verified", m1769e2.booleanValue());
                            }
                            if (!AbstractC2049j.m4286Q0(c0853e3.m1765a())) {
                                jSONObject2.put("current_screen_elements", c0853e3.m1765a());
                            }
                            AbstractC1547i.m3502b(str13);
                            boolean z37 = !AbstractC2049j.m4276G0(str13, "prompt", true) || AbstractC2049j.m4276G0(str13, "create", true) || AbstractC2049j.m4276G0(str13, "describe", true);
                            if (this.f994h.f4662U && z37 && c0853e3.m1768d() && AbstractC1547i.m3501a(c0853e3.m1769e(), AbstractC1382f.m3301a(true))) {
                                this.f994h.f4663V = true;
                                this.f994h.f4665X = optString3;
                                this.f994h.f4664W = false;
                                Log.i("JarvisService", "Google Flow prompt readback verified (" + optString3.length() + " chars)");
                            }
                            jSONObject = jSONObject2;
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case 594675230:
                        if (str52.equals("scroll_screen")) {
                            String optString21 = this.f997k.optString("direction", "down");
                            String optString22 = this.f997k.optString("distance", "small");
                            C0848A m1632q9 = C0848A.f2733k.m1632q();
                            C0752e c0752e7 = JarvisAccessibilityService.f4595v;
                            JarvisAccessibilityService m1621r6 = C0752e.m1621r();
                            AccessibilityNodeInfo m3034D6 = m1621r6 != null ? m1621r6.m3034D() : null;
                            if (m3034D6 != null && (packageName3 = m3034D6.getPackageName()) != null && (obj3 = packageName3.toString()) != null && AbstractC2049j.m4276G0(obj3, "instagram", true)) {
                                List<C0854f> m1628B3 = new C0752e().m1628B(m3034D6);
                                if (!m1628B3.isEmpty()) {
                                    for (C0854f c0854f2 : m1628B3) {
                                        if (c0854f2.m1778i() && AbstractC2057r.m4312D0(AbstractC2049j.m4303h1(c0854f2.m1775f()).toString(), "Unlike", true)) {
                                            z14 = true;
                                            m3115a03 = this.f994h.m3115a0();
                                            if (!m3115a03 && z14) {
                                                str14 = this.f994h.f4647F;
                                                this.f988b = jSONObject;
                                                this.f991e = contains;
                                                this.f993g = 21;
                                                m4522y5 = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0869u(m1632q9, null, str14), this);
                                                if (m4522y5 == enumC1187a) {
                                                    return enumC1187a;
                                                }
                                                z15 = contains;
                                                c0853e4 = (C0853e) m4522y5;
                                                contains = z15;
                                                jSONObject.put("success", c0853e4.m1768d());
                                                jSONObject.put("message", c0853e4.m1766b());
                                                m1769e3 = c0853e4.m1769e();
                                                if (m1769e3 != null) {
                                                }
                                                if (!AbstractC2049j.m4286Q0(c0853e4.m1765a())) {
                                                }
                                                m3115a05 = this.f994h.m3115a0();
                                                if (m3115a05) {
                                                }
                                                if (z30) {
                                                }
                                                if (!z30) {
                                                }
                                                if (contains) {
                                                }
                                                c0470c2 = this.f994h.f4683i;
                                                if (c0470c2 != null) {
                                                }
                                                return C0914j.f3069a;
                                            }
                                            AbstractC1547i.m3502b(optString21);
                                            AbstractC1547i.m3502b(optString22);
                                            this.f988b = jSONObject;
                                            this.f991e = contains;
                                            this.f993g = 22;
                                            m4522y4 = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0863o(m1632q9, optString21, optString22, null), this);
                                            if (m4522y4 != enumC1187a) {
                                                return enumC1187a;
                                            }
                                            z15 = contains;
                                            c0853e4 = (C0853e) m4522y4;
                                            contains = z15;
                                            jSONObject.put("success", c0853e4.m1768d());
                                            jSONObject.put("message", c0853e4.m1766b());
                                            m1769e3 = c0853e4.m1769e();
                                            if (m1769e3 != null) {
                                                jSONObject.put("verified", m1769e3.booleanValue());
                                            }
                                            if (!AbstractC2049j.m4286Q0(c0853e4.m1765a())) {
                                                jSONObject.put("current_screen_elements", c0853e4.m1765a());
                                            }
                                            m3115a05 = this.f994h.m3115a0();
                                            z30 = !m3115a05 && AbstractC1547i.m3501a(c0853e4.m1769e(), AbstractC1382f.m3301a(true)) && AbstractC2049j.m4276G0(c0853e4.m1766b(), "stable end", true);
                                            if (z30) {
                                                C0057n c0057n6 = C0057n.f227a;
                                                C0048e c0048e2 = C0057n.f228b;
                                                this.f994h.f4648G = (c0048e2 != null ? c0048e2.f152H : null) == EnumC0047d.f140e && !c0048e2.f172r.isEmpty();
                                            }
                                            if (!z30) {
                                                z31 = this.f994h.f4646E;
                                                if (z31) {
                                                    List list5 = C0063t.f276f;
                                                    str44 = this.f994h.f4647F;
                                                    if (AbstractC0415l.m957a0(str44).f278b) {
                                                        C0752e c0752e8 = JarvisAccessibilityService.f4595v;
                                                        JarvisAccessibilityService m1621r7 = C0752e.m1621r();
                                                        C0059p m881m = AbstractC0407d.m881m(m1621r7 != null ? m1621r7.m3034D() : null);
                                                        boolean z38 = !AbstractC2049j.m4286Q0(m881m.m195b()) && m881m.m194a() > 0;
                                                        if (z38 && c0059p != null && c0059p.m196c(m881m)) {
                                                            int i13 = this.f994h.f4649H;
                                                            this.f994h.f4649H = i13 + 1;
                                                            AbstractC1382f.m3302b(i13);
                                                        } else {
                                                            this.f994h.f4649H = 0;
                                                        }
                                                        JarvisConversationService jarvisConversationService17 = this.f994h;
                                                        jarvisConversationService17.f4650I = z38 ? m881m : null;
                                                        jarvisConversationService17.f4648G = jarvisConversationService17.f4649H >= 2;
                                                        if (this.f994h.f4648G) {
                                                            jSONObject.put("success", true);
                                                            jSONObject.put("bulk_end_of_list_verified", true);
                                                            jSONObject.put("message", "Two consecutive fresh screen observations after scrolling showed no further list content. Recheck that the visible batch is processed, then the requested list is at its end.");
                                                        }
                                                    }
                                                }
                                            }
                                            if (contains) {
                                            }
                                            c0470c2 = this.f994h.f4683i;
                                            if (c0470c2 != null) {
                                            }
                                            return C0914j.f3069a;
                                        }
                                    }
                                }
                            }
                            z14 = false;
                            m3115a03 = this.f994h.m3115a0();
                            if (!m3115a03) {
                            }
                            AbstractC1547i.m3502b(optString21);
                            AbstractC1547i.m3502b(optString22);
                            this.f988b = jSONObject;
                            this.f991e = contains;
                            this.f993g = 22;
                            m4522y4 = AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0863o(m1632q9, optString21, optString22, null), this);
                            if (m4522y4 != enumC1187a) {
                            }
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case 1187355107:
                        if (str52.equals("youtube_accessibility_action")) {
                            String optString23 = this.f997k.optString("action", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString23);
                            String obj18 = AbstractC2049j.m4303h1(optString23).toString();
                            C0752e c0752e9 = JarvisAccessibilityService.f4595v;
                            JarvisAccessibilityService m1621r8 = C0752e.m1621r();
                            if (m1621r8 != null) {
                                switch (obj18.hashCode()) {
                                    case 3321751:
                                        if (obj18.equals("like")) {
                                            z16 = m1621r8.m3037J();
                                            break;
                                        }
                                        z16 = false;
                                        break;
                                    case 110066619:
                                        if (obj18.equals("fullscreen")) {
                                            z16 = m1621r8.m3049Z();
                                            break;
                                        }
                                        z16 = false;
                                        break;
                                    case 514841930:
                                        if (obj18.equals("subscribe")) {
                                            z16 = m1621r8.m3048Y();
                                            break;
                                        }
                                        z16 = false;
                                        break;
                                    case 1225875470:
                                        if (obj18.equals("open_channel")) {
                                            z16 = m1621r8.m3038L();
                                            break;
                                        }
                                        z16 = false;
                                        break;
                                    case 1673049401:
                                        if (obj18.equals("click_first")) {
                                            z16 = m1621r8.m3058j();
                                            break;
                                        }
                                        z16 = false;
                                        break;
                                    case 2147428067:
                                        if (obj18.equals("skip_ad")) {
                                            z16 = m1621r8.m3047U();
                                            break;
                                        }
                                        z16 = false;
                                        break;
                                    default:
                                        z16 = false;
                                        break;
                                }
                                jSONObject.put("success", z16);
                                if (z16) {
                                    str15 = "Action '";
                                    str16 = "' executed.";
                                } else {
                                    str15 = "Could not perform action '";
                                    str16 = "'.";
                                }
                                jSONObject.put("message", AbstractC0087a.m241n(str15, obj18, str16));
                            } else {
                                jSONObject.put("success", false);
                                jSONObject.put("message", "Accessibility service is not enabled. Please enable it in Settings.");
                            }
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case 1711260582:
                        if (str52.equals("open_website")) {
                            ArrayList arrayList3 = new ArrayList();
                            JSONArray optJSONArray = this.f997k.optJSONArray("urls");
                            if (optJSONArray != null) {
                                int length = optJSONArray.length();
                                for (int i14 = 0; i14 < length; i14++) {
                                    String string = optJSONArray.getString(i14);
                                    AbstractC1547i.m3504d("getString(...)", string);
                                    String obj19 = AbstractC2049j.m4303h1(string).toString();
                                    if (obj19.length() > 0) {
                                        arrayList3.add(obj19);
                                    }
                                }
                            }
                            String optString24 = this.f997k.optString("query", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString24);
                            String obj20 = AbstractC2049j.m4303h1(optString24).toString();
                            if (obj20.length() > 0) {
                                jarvisApp2.m3009c();
                                Iterator it2 = C0194e.m440c(obj20).iterator();
                                while (it2.hasNext()) {
                                    String str61 = (String) it2.next();
                                    if (!arrayList3.contains(str61)) {
                                        arrayList3.add(str61);
                                    }
                                }
                                if (arrayList3.isEmpty()) {
                                    jarvisApp2.m3009c();
                                    String m441h2 = C0194e.m441h(obj20);
                                    if (m441h2 != null) {
                                        arrayList3.add(m441h2);
                                    }
                                }
                            }
                            if (arrayList3.isEmpty() && !AbstractC2049j.m4286Q0(obj20)) {
                                arrayList3.add("https://www.google.com/search?q=" + Uri.encode(obj20));
                            }
                            str17 = (String) AbstractC0929i.m1919q0(arrayList3);
                            if (str17 == null) {
                                str17 = GeminiConstants.RELEASE_API_KEY;
                            }
                            if (!arrayList3.isEmpty()) {
                                Iterator it3 = arrayList3.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        if (AbstractC2049j.m4276G0((String) it3.next(), "flow.google", true)) {
                                            JarvisConversationService jarvisConversationService18 = this.f994h;
                                            str20 = jarvisConversationService18.f4647F;
                                            if (JarvisConversationService.m3095s(jarvisConversationService18, str20)) {
                                                this.f994h.f4662U = true;
                                            }
                                        }
                                    }
                                }
                            }
                            C0752e c0752e10 = JarvisAccessibilityService.f4595v;
                            JarvisAccessibilityService m1621r9 = C0752e.m1621r();
                            if (m1621r9 == null || (m3034D2 = m1621r9.m3034D()) == null || (packageName4 = m3034D2.getPackageName()) == null || (str18 = packageName4.toString()) == null) {
                                str18 = GeminiConstants.RELEASE_API_KEY;
                            }
                            boolean z39 = AbstractC2049j.m4276G0(str18, "chrome", true) || AbstractC2049j.m4276G0(str18, "browser", true);
                            long currentTimeMillis3 = System.currentTimeMillis();
                            if (z39 && !AbstractC2049j.m4286Q0(str17) && AbstractC1547i.m3501a(this.f994h.f4644C, str17)) {
                                jarvisApp = jarvisApp2;
                                if (currentTimeMillis3 - this.f994h.f4645D < 20000) {
                                    Log.i("JarvisService", "open_website: already on " + str17 + " in Chrome. Suppressing redundant reload.");
                                    C0848A m1632q10 = C0848A.f2733k.m1632q();
                                    JarvisConversationService jarvisConversationService19 = this.f994h;
                                    this.f988b = jSONObject;
                                    this.f989c = str17;
                                    this.f991e = contains;
                                    this.f993g = 8;
                                    m3071I2 = JarvisConversationService.m3071I(jarvisConversationService19, m1632q10, str17, this);
                                    if (m3071I2 == enumC1187a) {
                                        return enumC1187a;
                                    }
                                    jSONObject4 = jSONObject;
                                    str19 = str17;
                                    z8 = contains;
                                    str38 = (String) ((C0908d) m3071I2).m1860a();
                                    jSONObject4.put("success", true);
                                    jSONObject4.put("message", "Already on " + str19 + " in Chrome. The web page is currently loading/open on screen. DO NOT call open_website again! Look at current_screen_elements or video feed to type prompt or click buttons.");
                                    if (!AbstractC2049j.m4286Q0(str38)) {
                                        jSONObject4.put("current_screen_elements", str38);
                                    }
                                    contains = z8;
                                    jSONObject = jSONObject4;
                                    if (contains) {
                                    }
                                    c0470c2 = this.f994h.f4683i;
                                    if (c0470c2 != null) {
                                    }
                                    return C0914j.f3069a;
                                }
                            } else {
                                jarvisApp = jarvisApp2;
                            }
                            if (!AbstractC2049j.m4286Q0(str17)) {
                                this.f994h.f4644C = str17;
                                this.f994h.f4645D = currentTimeMillis3;
                            }
                            C0316w c0316w = new C0316w(jarvisApp, arrayList3, null);
                            this.f988b = jSONObject;
                            this.f989c = arrayList3;
                            this.f990d = str17;
                            this.f991e = contains;
                            this.f993g = 9;
                            m181e3 = C0057n.f227a.m181e("open-urls", c0316w, this);
                            if (m181e3 == enumC1187a) {
                                return enumC1187a;
                            }
                            arrayList = arrayList3;
                            z3 = contains;
                            booleanValue4 = ((Boolean) m181e3).booleanValue();
                            jSONObject.put("success", booleanValue4);
                            if (booleanValue4) {
                                jSONObject.put("message", "Could not open the requested websites.");
                                contains = z3;
                                if (contains) {
                                }
                                c0470c2 = this.f994h.f4683i;
                                if (c0470c2 != null) {
                                }
                                return C0914j.f3069a;
                            }
                            if (arrayList.size() > 1) {
                                m241n = "Opened " + arrayList.size() + " websites in separate Chrome tabs: " + AbstractC0929i.m1923u0(arrayList, ", ", null, null, null, 62) + ".";
                            } else {
                                String str62 = (String) AbstractC0929i.m1919q0(arrayList);
                                if (str62 == null) {
                                    str62 = "website";
                                }
                                m241n = AbstractC0087a.m241n("Opened ", str62, " in Chrome.");
                            }
                            jSONObject.put("message", m241n);
                            C0848A m1632q11 = C0848A.f2733k.m1632q();
                            JarvisConversationService jarvisConversationService20 = this.f994h;
                            this.f988b = jSONObject;
                            this.f989c = null;
                            this.f990d = null;
                            this.f991e = z3;
                            this.f993g = 10;
                            m3071I4 = JarvisConversationService.m3071I(jarvisConversationService20, m1632q11, str17, this);
                            if (m3071I4 == enumC1187a) {
                                return enumC1187a;
                            }
                            C0908d c0908d6 = (C0908d) m3071I4;
                            booleanValue5 = ((Boolean) c0908d6.f3059b).booleanValue();
                            str39 = (String) c0908d6.m1860a();
                            if (!AbstractC2049j.m4286Q0(str39)) {
                                jSONObject.put("current_screen_elements", str39);
                            }
                            if (!booleanValue5) {
                                jSONObject.put("message", "Navigation was requested, but Chrome has not confirmed the destination page yet. Wait and inspect before acting.");
                            }
                            contains = z3;
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case 1951568974:
                        if (str52.equals("set_brightness")) {
                            String optString25 = this.f997k.optString("action", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString25);
                            String obj21 = AbstractC2049j.m4303h1(optString25).toString();
                            Integer m3302b7 = this.f997k.has("percentage") ? AbstractC1382f.m3302b(this.f997k.optInt("percentage", 50)) : null;
                            String m442a = (!AbstractC1547i.m3501a(obj21, "set") || m3302b7 == null) ? AbstractC1547i.m3501a(obj21, "increase") ? jarvisApp2.m3009c().m442a(true) : AbstractC1547i.m3501a(obj21, "decrease") ? jarvisApp2.m3009c().m442a(false) : "Brightness unchanged." : jarvisApp2.m3009c().m449j(m3302b7.intValue());
                            jSONObject.put("success", true);
                            jSONObject.put("message", m442a);
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    case 1954024701:
                        if (str52.equals("search_in_chrome")) {
                            String optString26 = this.f997k.optString("query", GeminiConstants.RELEASE_API_KEY);
                            AbstractC1547i.m3504d("optString(...)", optString26);
                            obj4 = AbstractC2049j.m4303h1(optString26).toString();
                            jarvisApp2.m3009c();
                            ArrayList m440c = C0194e.m440c(obj4);
                            if (m440c.isEmpty()) {
                                jarvisApp2.m3009c();
                                String m441h3 = C0194e.m441h(obj4);
                                C0318y c0318y = new C0318y(jarvisApp2, m441h3 == null ? AbstractC2059a.m4321e("https://www.google.com/search?q=", Uri.encode(obj4)) : m441h3, null);
                                this.f988b = jSONObject;
                                this.f989c = obj4;
                                this.f990d = m441h3;
                                this.f991e = contains;
                                this.f993g = 14;
                                m181e4 = C0057n.f227a.m181e("open-search-url", c0318y, this);
                                if (m181e4 == enumC1187a) {
                                    return enumC1187a;
                                }
                                jSONObject6 = jSONObject;
                                str21 = m441h3;
                                jSONObject6.put("success", ((Boolean) m181e4).booleanValue());
                                jSONObject6.put("message", str21 == null ? AbstractC0087a.m241n("Opened ", str21, " in Chrome.") : AbstractC0087a.m241n("Searched \"", obj4, "\" in Chrome."));
                                this.f988b = jSONObject6;
                                this.f989c = obj4;
                                this.f990d = str21;
                                this.f991e = contains;
                                this.f993g = 15;
                                if (AbstractC2168v.m4504g(200L, this) != enumC1187a) {
                                    return enumC1187a;
                                }
                                jSONObject2 = jSONObject6;
                                z23 = contains;
                                C0848A m1632q12 = C0848A.f2733k.m1632q();
                                this.f988b = jSONObject2;
                                this.f989c = obj4;
                                this.f990d = str21;
                                this.f991e = z23;
                                this.f993g = 16;
                                m1758t4 = m1632q12.m1758t(this);
                                if (m1758t4 == enumC1187a) {
                                    return enumC1187a;
                                }
                                str41 = (String) m1758t4;
                                if (!AbstractC2049j.m4286Q0(str41)) {
                                    jSONObject2.put("current_screen_elements", str41);
                                }
                                if (str21 == null) {
                                    jSONObject2.put("action_required", "CRITICAL NEXT STEP: You are on the Google Search results page for \"" + obj4 + "\". Look at the search result links in current_screen_elements and IMMEDIATELY call click_ui_element with the link name or element_id to open the website! Do NOT claim you refined or created the video until you enter the website and submit the generation!");
                                }
                                contains = z23;
                                jSONObject = jSONObject2;
                                if (contains) {
                                }
                                c0470c2 = this.f994h.f4683i;
                                if (c0470c2 != null) {
                                }
                                return C0914j.f3069a;
                            }
                            C0317x c0317x = new C0317x(jarvisApp2, m440c, null);
                            this.f988b = jSONObject;
                            this.f989c = m440c;
                            this.f991e = contains;
                            this.f993g = 11;
                            m181e5 = C0057n.f227a.m181e("open-search-results", c0317x, this);
                            if (m181e5 == enumC1187a) {
                                return enumC1187a;
                            }
                            jSONObject7 = jSONObject;
                            arrayList2 = m440c;
                            jSONObject7.put("success", ((Boolean) m181e5).booleanValue());
                            jSONObject7.put("message", arrayList2.size() <= 1 ? "Opened " + arrayList2.size() + " websites in separate Chrome tabs: " + AbstractC0929i.m1923u0(arrayList2, ", ", null, null, null, 62) + "." : "Opened " + AbstractC0929i.m1918p0(arrayList2) + " in Chrome.");
                            this.f988b = jSONObject7;
                            this.f989c = null;
                            this.f991e = contains;
                            this.f993g = 12;
                            if (AbstractC2168v.m4504g(200L, this) != enumC1187a) {
                                return enumC1187a;
                            }
                            jSONObject = jSONObject7;
                            z3 = contains;
                            C0848A m1632q13 = C0848A.f2733k.m1632q();
                            this.f988b = jSONObject;
                            this.f991e = z3;
                            this.f993g = 13;
                            m1758t3 = m1632q13.m1758t(this);
                            if (m1758t3 == enumC1187a) {
                                return enumC1187a;
                            }
                            str40 = (String) m1758t3;
                            if (!AbstractC2049j.m4286Q0(str40)) {
                                jSONObject.put("current_screen_elements", str40);
                            }
                            contains = z3;
                            if (contains) {
                            }
                            c0470c2 = this.f994h.f4683i;
                            if (c0470c2 != null) {
                            }
                            return C0914j.f3069a;
                        }
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                    default:
                        Log.w("JarvisService", "Unknown toolCall name: " + this.f995i);
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Unknown tool: " + this.f995i);
                        if (contains) {
                        }
                        c0470c2 = this.f994h.f4683i;
                        if (c0470c2 != null) {
                        }
                        return C0914j.f3069a;
                }
            case 1:
                String str63 = (String) this.f989c;
                str24 = (String) this.f988b;
                AbstractC0730a.m1569P(obj);
                str23 = str63;
                m1758t2 = obj;
                JSONObject jSONObject92 = new JSONObject();
                jSONObject92.put("success", false);
                jSONObject92.put("verified", false);
                jSONObject92.put("message", AbstractC0087a.m225C("Action blocked because the foreground app does not match the user's current task. Expected an app matching '", str24, "', but the current app is '", str23, "'. Reopen the intended app and inspect it before continuing."));
                jSONObject92.put("current_screen_elements", (String) m1758t2);
                c0470c = this.f994h.f4683i;
                if (c0470c != null) {
                }
                return C0914j.f3069a;
            case 2:
                z8 = this.f991e;
                str7 = (String) this.f989c;
                jSONObject4 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m3071I = obj;
                str28 = (String) ((C0908d) m3071I).m1860a();
                jSONObject4.put("success", true);
                jSONObject4.put("verified", true);
                jSONObject4.put("message", "Already on " + str7 + " in Chrome. The page is currently open on screen. DO NOT call open_app or open_website again! Locate UI elements on screen (e.g. '+ New project' or prompt box) and proceed.");
                if (!AbstractC2049j.m4286Q0(str28)) {
                }
                contains = z8;
                jSONObject = jSONObject4;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 3:
                z8 = this.f991e;
                str6 = (String) this.f989c;
                jSONObject4 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m181e2 = obj;
                booleanValue = ((Boolean) m181e2).booleanValue();
                jSONObject4.put("success", booleanValue);
                if (booleanValue) {
                }
                jSONObject4.put("message", AbstractC0087a.m241n(str29, str6, str30));
                C0848A m1632q42 = C0848A.f2733k.m1632q();
                JarvisConversationService jarvisConversationService142 = this.f994h;
                this.f988b = jSONObject4;
                this.f989c = str6;
                this.f991e = z8;
                this.f993g = 4;
                m3071I3 = JarvisConversationService.m3071I(jarvisConversationService142, m1632q42, str6, this);
                if (m3071I3 == enumC1187a) {
                }
                C0908d c0908d52 = (C0908d) m3071I3;
                booleanValue2 = ((Boolean) c0908d52.f3059b).booleanValue();
                str31 = (String) c0908d52.m1860a();
                if (AbstractC2049j.m4286Q0(str31)) {
                }
                if (!booleanValue2) {
                }
                jSONObject4.put("verified", booleanValue2);
                contains = z8;
                jSONObject = jSONObject4;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 4:
                z8 = this.f991e;
                str6 = (String) this.f989c;
                jSONObject4 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m3071I3 = obj;
                C0908d c0908d522 = (C0908d) m3071I3;
                booleanValue2 = ((Boolean) c0908d522.f3059b).booleanValue();
                str31 = (String) c0908d522.m1860a();
                if (AbstractC2049j.m4286Q0(str31)) {
                }
                if (!booleanValue2) {
                }
                jSONObject4.put("verified", booleanValue2);
                contains = z8;
                jSONObject = jSONObject4;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 5:
                boolean z40 = this.f991e;
                String str64 = (String) this.f989c;
                JSONObject jSONObject10 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                contains = z40;
                str4 = str64;
                jSONObject3 = jSONObject10;
                m181e = obj;
                booleanValue3 = ((Boolean) m181e).booleanValue();
                if (booleanValue3) {
                }
                break;
            case 6:
                boolean z41 = this.f992f;
                z19 = this.f991e;
                c0848a = (C0848A) this.f990d;
                str33 = (String) this.f989c;
                JSONObject jSONObject11 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                booleanValue3 = z41;
                jSONObject3 = jSONObject11;
                m1760w = obj;
                c0855g = (C0855g) m1760w;
                m1620o = C0752e.m1620o(c0855g.f2787b, c0855g.f2788c);
                if (AbstractC2049j.m4286Q0(m1620o)) {
                }
                C0752e c0752e52 = JarvisAccessibilityService.f4595v;
                JarvisAccessibilityService m1621r42 = C0752e.m1621r();
                if (m1621r42 != null) {
                    break;
                }
                if (obj6 == null) {
                }
                str34 = this.f994h.f4647F;
                String m3076W32 = JarvisConversationService.m3076W(str34);
                if (c0855g.m1782a()) {
                }
                z20 = false;
                jSONObject3.put("verified", z20);
                str35 = this.f994h.f4647F;
                if (AbstractC1547i.m3501a(JarvisConversationService.m3076W(str35), "spotify")) {
                }
                z21 = false;
                if (booleanValue3) {
                }
                contains = z19;
                jSONObject = jSONObject3;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case Platform.AIX /* 7 */:
                boolean z42 = this.f991e;
                JSONObject jSONObject12 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                jSONObject3 = jSONObject12;
                z19 = z42;
                m1759v = obj;
                c0853e = (C0853e) m1759v;
                jSONObject3.put("success", c0853e.m1768d());
                Boolean m1769e42 = c0853e.m1769e();
                jSONObject3.put("verified", m1769e42 == null ? m1769e42.booleanValue() : false);
                jSONObject3.put("message", c0853e.m1766b());
                if (!AbstractC2049j.m4286Q0(c0853e.m1765a())) {
                }
                contains = z19;
                jSONObject = jSONObject3;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case Platform.ANDROID /* 8 */:
                z8 = this.f991e;
                str19 = (String) this.f989c;
                jSONObject4 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m3071I2 = obj;
                str38 = (String) ((C0908d) m3071I2).m1860a();
                jSONObject4.put("success", true);
                jSONObject4.put("message", "Already on " + str19 + " in Chrome. The web page is currently loading/open on screen. DO NOT call open_website again! Look at current_screen_elements or video feed to type prompt or click buttons.");
                if (!AbstractC2049j.m4286Q0(str38)) {
                }
                contains = z8;
                jSONObject = jSONObject4;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case Platform.GNU /* 9 */:
                z3 = this.f991e;
                String str65 = (String) this.f990d;
                ?? r3 = (List) this.f989c;
                JSONObject jSONObject13 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m181e3 = obj;
                str17 = str65;
                arrayList = r3;
                jSONObject = jSONObject13;
                booleanValue4 = ((Boolean) m181e3).booleanValue();
                jSONObject.put("success", booleanValue4);
                if (booleanValue4) {
                }
                break;
            case 10:
                z3 = this.f991e;
                jSONObject = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m3071I4 = obj;
                C0908d c0908d62 = (C0908d) m3071I4;
                booleanValue5 = ((Boolean) c0908d62.f3059b).booleanValue();
                str39 = (String) c0908d62.m1860a();
                if (!AbstractC2049j.m4286Q0(str39)) {
                }
                if (!booleanValue5) {
                }
                contains = z3;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case Platform.NETBSD /* 11 */:
                boolean z43 = this.f991e;
                ?? r22 = (List) this.f989c;
                jSONObject7 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                contains = z43;
                arrayList2 = r22;
                m181e5 = obj;
                jSONObject7.put("success", ((Boolean) m181e5).booleanValue());
                if (arrayList2.size() <= 1) {
                }
                jSONObject7.put("message", arrayList2.size() <= 1 ? "Opened " + arrayList2.size() + " websites in separate Chrome tabs: " + AbstractC0929i.m1923u0(arrayList2, ", ", null, null, null, 62) + "." : "Opened " + AbstractC0929i.m1918p0(arrayList2) + " in Chrome.");
                this.f988b = jSONObject7;
                this.f989c = null;
                this.f991e = contains;
                this.f993g = 12;
                if (AbstractC2168v.m4504g(200L, this) != enumC1187a) {
                }
                break;
            case 12:
                z3 = this.f991e;
                jSONObject = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                C0848A m1632q132 = C0848A.f2733k.m1632q();
                this.f988b = jSONObject;
                this.f991e = z3;
                this.f993g = 13;
                m1758t3 = m1632q132.m1758t(this);
                if (m1758t3 == enumC1187a) {
                }
                str40 = (String) m1758t3;
                if (!AbstractC2049j.m4286Q0(str40)) {
                }
                contains = z3;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 13:
                z3 = this.f991e;
                jSONObject = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m1758t3 = obj;
                str40 = (String) m1758t3;
                if (!AbstractC2049j.m4286Q0(str40)) {
                }
                contains = z3;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 14:
                boolean z44 = this.f991e;
                str21 = (String) this.f990d;
                obj4 = (String) this.f989c;
                jSONObject6 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                contains = z44;
                m181e4 = obj;
                jSONObject6.put("success", ((Boolean) m181e4).booleanValue());
                jSONObject6.put("message", str21 == null ? AbstractC0087a.m241n("Opened ", str21, " in Chrome.") : AbstractC0087a.m241n("Searched \"", obj4, "\" in Chrome."));
                this.f988b = jSONObject6;
                this.f989c = obj4;
                this.f990d = str21;
                this.f991e = contains;
                this.f993g = 15;
                if (AbstractC2168v.m4504g(200L, this) != enumC1187a) {
                }
                break;
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                z23 = this.f991e;
                str21 = (String) this.f990d;
                obj4 = (String) this.f989c;
                jSONObject2 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                C0848A m1632q122 = C0848A.f2733k.m1632q();
                this.f988b = jSONObject2;
                this.f989c = obj4;
                this.f990d = str21;
                this.f991e = z23;
                this.f993g = 16;
                m1758t4 = m1632q122.m1758t(this);
                if (m1758t4 == enumC1187a) {
                }
                str41 = (String) m1758t4;
                if (!AbstractC2049j.m4286Q0(str41)) {
                }
                if (str21 == null) {
                }
                contains = z23;
                jSONObject = jSONObject2;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case DLLCallback.DLL_FPTRS /* 16 */:
                z23 = this.f991e;
                str21 = (String) this.f990d;
                obj4 = (String) this.f989c;
                jSONObject2 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m1758t4 = obj;
                str41 = (String) m1758t4;
                if (!AbstractC2049j.m4286Q0(str41)) {
                }
                if (str21 == null) {
                }
                contains = z23;
                jSONObject = jSONObject2;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 17:
                z3 = this.f991e;
                jSONObject = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m1719c = obj;
                jSONObject.put("success", !AbstractC2049j.m4286Q0(r0));
                jSONObject.put("result", (String) m1719c);
                contains = z3;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 18:
                z13 = this.f991e;
                optString2 = (String) this.f989c;
                jSONObject5 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m4522y2 = obj;
                c0853e2 = (C0853e) m4522y2;
                contains = z13;
                jSONObject = jSONObject5;
                jSONObject.put("success", c0853e2.m1768d());
                jSONObject.put("message", c0853e2.m1766b());
                m1769e = c0853e2.m1769e();
                if (m1769e != null) {
                }
                if (!AbstractC2049j.m4286Q0(c0853e2.m1765a())) {
                }
                m3115a04 = this.f994h.m3115a0();
                if (m3115a04) {
                }
                z25 = false;
                if (z25) {
                }
                if (!z25) {
                }
                AbstractC1547i.m3502b(optString2);
                Locale locale2222 = Locale.ROOT;
                String m244q222 = AbstractC0087a.m244q(locale2222, "ROOT", optString2, locale2222, "toLowerCase(...)");
                m4276G04 = AbstractC2049j.m4276G0(m244q222, "generate", false);
                if (!m4276G04) {
                }
                z26 = true;
                if (this.f994h.f4662U) {
                }
                if (c0853e2.m1767c()) {
                }
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 19:
                z13 = this.f991e;
                optString2 = (String) this.f989c;
                jSONObject5 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m4522y = obj;
                c0853e2 = (C0853e) m4522y;
                contains = z13;
                jSONObject = jSONObject5;
                jSONObject.put("success", c0853e2.m1768d());
                jSONObject.put("message", c0853e2.m1766b());
                m1769e = c0853e2.m1769e();
                if (m1769e != null) {
                }
                if (!AbstractC2049j.m4286Q0(c0853e2.m1765a())) {
                }
                m3115a04 = this.f994h.m3115a0();
                if (m3115a04) {
                }
                z25 = false;
                if (z25) {
                }
                if (!z25) {
                }
                AbstractC1547i.m3502b(optString2);
                Locale locale22222 = Locale.ROOT;
                String m244q2222 = AbstractC0087a.m244q(locale22222, "ROOT", optString2, locale22222, "toLowerCase(...)");
                m4276G04 = AbstractC2049j.m4276G0(m244q2222, "generate", false);
                if (!m4276G04) {
                }
                z26 = true;
                if (this.f994h.f4662U) {
                }
                if (c0853e2.m1767c()) {
                }
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 20:
                boolean z45 = this.f991e;
                str13 = (String) this.f990d;
                optString3 = (String) this.f989c;
                jSONObject2 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                contains = z45;
                m4522y3 = obj;
                c0853e3 = (C0853e) m4522y3;
                jSONObject2.put("success", c0853e3.m1768d());
                jSONObject2.put("message", c0853e3.m1766b());
                m1769e2 = c0853e3.m1769e();
                if (m1769e2 != null) {
                }
                if (!AbstractC2049j.m4286Q0(c0853e3.m1765a())) {
                }
                AbstractC1547i.m3502b(str13);
                if (AbstractC2049j.m4276G0(str13, "prompt", true)) {
                    break;
                }
                if (this.f994h.f4662U) {
                    this.f994h.f4663V = true;
                    this.f994h.f4665X = optString3;
                    this.f994h.f4664W = false;
                    Log.i("JarvisService", "Google Flow prompt readback verified (" + optString3.length() + " chars)");
                    break;
                }
                jSONObject = jSONObject2;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 21:
                z15 = this.f991e;
                jSONObject = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m4522y5 = obj;
                c0853e4 = (C0853e) m4522y5;
                contains = z15;
                jSONObject.put("success", c0853e4.m1768d());
                jSONObject.put("message", c0853e4.m1766b());
                m1769e3 = c0853e4.m1769e();
                if (m1769e3 != null) {
                }
                if (!AbstractC2049j.m4286Q0(c0853e4.m1765a())) {
                }
                m3115a05 = this.f994h.m3115a0();
                if (m3115a05) {
                }
                if (z30) {
                }
                if (!z30) {
                }
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 22:
                z15 = this.f991e;
                jSONObject = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m4522y4 = obj;
                c0853e4 = (C0853e) m4522y4;
                contains = z15;
                jSONObject.put("success", c0853e4.m1768d());
                jSONObject.put("message", c0853e4.m1766b());
                m1769e3 = c0853e4.m1769e();
                if (m1769e3 != null) {
                }
                if (!AbstractC2049j.m4286Q0(c0853e4.m1765a())) {
                }
                m3115a05 = this.f994h.m3115a0();
                if (m3115a05) {
                }
                if (z30) {
                }
                if (!z30) {
                }
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 23:
                z3 = this.f991e;
                jSONObject = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m1757s = obj;
                C0853e c0853e52 = (C0853e) m1757s;
                jSONObject.put("success", c0853e52.m1768d());
                jSONObject.put("message", c0853e52.m1766b());
                contains = z3;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 24:
                boolean z46 = this.f991e;
                c0063t = (C0063t) this.f990d;
                optString = (String) this.f989c;
                jSONObject2 = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                contains = z46;
                m3070H = obj;
                c0908d4 = (C0908d) m3070H;
                if (this.f994h.f4662U) {
                    break;
                }
                z32 = this.f994h.f4646E;
                if (z32) {
                    break;
                }
                z33 = this.f994h.f4646E;
                if (z33) {
                    break;
                }
                C0057n c0057n32 = C0057n.f227a;
                EnumC0047d enumC0047d2 = EnumC0047d.f137b;
                z34 = this.f994h.f4646E;
                c0057n32.m186p(enumC0047d2, !z34 ? (String) c0908d4.f3060c : "There is no active autonomous task to complete");
                jSONObject2.put("success", false);
                z35 = this.f994h.f4646E;
                if (!z35) {
                }
                jSONObject2.put("message", "Completion is unverified: " + (!z35 ? (String) c0908d4.f3060c : "There is no active autonomous task to complete"));
                jSONObject2.put("system_directive", "COMPLETION REJECTED: Do not claim the task is done. The app has not verified the requested final state. Re-observe, continue only with a clear safe action, or report the blocker honestly.");
                jSONObject = jSONObject2;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            case 25:
                z3 = this.f991e;
                jSONObject = (JSONObject) this.f988b;
                AbstractC0730a.m1569P(obj);
                m1758t = obj;
                jSONObject.put("success", true);
                jSONObject.put("screen_summary", (String) m1758t);
                jSONObject.put("message", "Screen inspected successfully.");
                contains = z3;
                if (contains) {
                }
                c0470c2 = this.f994h.f4683i;
                if (c0470c2 != null) {
                }
                return C0914j.f3069a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
