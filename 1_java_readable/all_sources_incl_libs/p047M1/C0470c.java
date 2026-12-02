package p047M1;

import android.os.SystemClock;
import android.util.Base64;
import android.util.Log;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.AbstractC1547i;
import org.json.JSONArray;
import org.json.JSONObject;
import p004B.C0031a;
import p004B.C0040j;
import p011C2.C0132s;
import p011C2.C0133t;
import p015D2.AbstractC0170c;
import p030H1.C0306m;
import p058P2.C0607f;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p164t.AbstractC2059a;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.C2151m0;
import p186y2.C2355e;

/* renamed from: M1.c */
/* loaded from: classes.dex */
public final class C0470c {

    /* renamed from: p */
    public static final C0133t f1733p;

    /* renamed from: a */
    public final String f1734a;

    /* renamed from: b */
    public final String f1735b;

    /* renamed from: c */
    public final String f1736c;

    /* renamed from: d */
    public final C0306m f1737d;

    /* renamed from: e */
    public final C0133t f1738e;

    /* renamed from: f */
    public String f1739f;

    /* renamed from: g */
    public C0607f f1740g;

    /* renamed from: h */
    public final AtomicBoolean f1741h;

    /* renamed from: i */
    public final AtomicBoolean f1742i;

    /* renamed from: j */
    public final AtomicBoolean f1743j;

    /* renamed from: k */
    public C2355e f1744k;

    /* renamed from: l */
    public C2151m0 f1745l;

    /* renamed from: m */
    public C2151m0 f1746m;

    /* renamed from: n */
    public int f1747n;

    /* renamed from: o */
    public final AtomicLong f1748o;

    static {
        C0132s c0132s = new C0132s();
        c0132s.m293b(0L, TimeUnit.MILLISECONDS);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0132s.m292a(5L, timeUnit);
        c0132s.f500f = true;
        c0132s.f519y = AbstractC0170c.m365b("interval", 60L, timeUnit);
        f1733p = new C0133t(c0132s);
    }

    public C0470c(String str, String str2, String str3, String str4, C0306m c0306m) {
        AbstractC1547i.m3505e("apiKey", str);
        AbstractC1547i.m3505e("systemPrompt", str4);
        this.f1734a = str;
        this.f1735b = str3;
        this.f1736c = str4;
        this.f1737d = c0306m;
        this.f1738e = f1733p;
        if (str2.equals(GeminiConstants.MODEL_3_8_LIVE)) {
            str2 = GeminiConstants.MODEL_3_8_LIVE;
        } else if (str2.equals(GeminiConstants.MODEL_3_1_FLASH_AGENT) || AbstractC2049j.m4286Q0(str2) || AbstractC2049j.m4276G0(str2, "2.5", false)) {
            str2 = "models/gemini-3.1-flash-live-preview";
        }
        this.f1739f = str2;
        this.f1741h = new AtomicBoolean(false);
        this.f1742i = new AtomicBoolean(false);
        this.f1743j = new AtomicBoolean(false);
        this.f1748o = new AtomicLong(0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:3:0x0013, B:6:0x0026, B:8:0x002c, B:12:0x0040, B:13:0x0048, B:15:0x0068, B:23:0x007c, B:25:0x0084, B:32:0x0096, B:36:0x00a6, B:38:0x00b6, B:43:0x0038, B:44:0x00d0, B:47:0x00dc, B:49:0x00e7, B:52:0x00ef, B:55:0x00f9, B:57:0x00ff, B:59:0x0105, B:60:0x010e, B:63:0x0120, B:65:0x0126, B:67:0x012c, B:69:0x013e, B:70:0x0143, B:72:0x014c, B:74:0x016f, B:79:0x0172, B:81:0x0178, B:83:0x017e, B:85:0x0184, B:87:0x018b, B:89:0x019d, B:90:0x01a2, B:92:0x01ab, B:94:0x01d3, B:98:0x01da, B:101:0x01e8, B:103:0x01fd, B:105:0x0203, B:107:0x020f, B:109:0x0215, B:112:0x021c, B:116:0x0222, B:117:0x0233, B:119:0x0239, B:120:0x023c, B:122:0x0244, B:124:0x0251, B:126:0x0257, B:128:0x0263, B:130:0x0269, B:133:0x0270, B:137:0x0276, B:138:0x027a, B:140:0x0283, B:141:0x0289, B:143:0x0292, B:144:0x029a, B:146:0x02a2, B:148:0x02a8, B:150:0x02af, B:152:0x02bc, B:154:0x0365, B:155:0x02e0, B:157:0x02f0, B:159:0x02f9, B:161:0x0301, B:163:0x0309, B:165:0x0311, B:167:0x0319, B:170:0x0325, B:174:0x032f, B:175:0x0332, B:177:0x033a, B:179:0x0348, B:181:0x0352, B:184:0x0362, B:186:0x0359, B:193:0x0369, B:195:0x0372, B:197:0x037a, B:200:0x0382), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0292 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:3:0x0013, B:6:0x0026, B:8:0x002c, B:12:0x0040, B:13:0x0048, B:15:0x0068, B:23:0x007c, B:25:0x0084, B:32:0x0096, B:36:0x00a6, B:38:0x00b6, B:43:0x0038, B:44:0x00d0, B:47:0x00dc, B:49:0x00e7, B:52:0x00ef, B:55:0x00f9, B:57:0x00ff, B:59:0x0105, B:60:0x010e, B:63:0x0120, B:65:0x0126, B:67:0x012c, B:69:0x013e, B:70:0x0143, B:72:0x014c, B:74:0x016f, B:79:0x0172, B:81:0x0178, B:83:0x017e, B:85:0x0184, B:87:0x018b, B:89:0x019d, B:90:0x01a2, B:92:0x01ab, B:94:0x01d3, B:98:0x01da, B:101:0x01e8, B:103:0x01fd, B:105:0x0203, B:107:0x020f, B:109:0x0215, B:112:0x021c, B:116:0x0222, B:117:0x0233, B:119:0x0239, B:120:0x023c, B:122:0x0244, B:124:0x0251, B:126:0x0257, B:128:0x0263, B:130:0x0269, B:133:0x0270, B:137:0x0276, B:138:0x027a, B:140:0x0283, B:141:0x0289, B:143:0x0292, B:144:0x029a, B:146:0x02a2, B:148:0x02a8, B:150:0x02af, B:152:0x02bc, B:154:0x0365, B:155:0x02e0, B:157:0x02f0, B:159:0x02f9, B:161:0x0301, B:163:0x0309, B:165:0x0311, B:167:0x0319, B:170:0x0325, B:174:0x032f, B:175:0x0332, B:177:0x033a, B:179:0x0348, B:181:0x0352, B:184:0x0362, B:186:0x0359, B:193:0x0369, B:195:0x0372, B:197:0x037a, B:200:0x0382), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02af A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:3:0x0013, B:6:0x0026, B:8:0x002c, B:12:0x0040, B:13:0x0048, B:15:0x0068, B:23:0x007c, B:25:0x0084, B:32:0x0096, B:36:0x00a6, B:38:0x00b6, B:43:0x0038, B:44:0x00d0, B:47:0x00dc, B:49:0x00e7, B:52:0x00ef, B:55:0x00f9, B:57:0x00ff, B:59:0x0105, B:60:0x010e, B:63:0x0120, B:65:0x0126, B:67:0x012c, B:69:0x013e, B:70:0x0143, B:72:0x014c, B:74:0x016f, B:79:0x0172, B:81:0x0178, B:83:0x017e, B:85:0x0184, B:87:0x018b, B:89:0x019d, B:90:0x01a2, B:92:0x01ab, B:94:0x01d3, B:98:0x01da, B:101:0x01e8, B:103:0x01fd, B:105:0x0203, B:107:0x020f, B:109:0x0215, B:112:0x021c, B:116:0x0222, B:117:0x0233, B:119:0x0239, B:120:0x023c, B:122:0x0244, B:124:0x0251, B:126:0x0257, B:128:0x0263, B:130:0x0269, B:133:0x0270, B:137:0x0276, B:138:0x027a, B:140:0x0283, B:141:0x0289, B:143:0x0292, B:144:0x029a, B:146:0x02a2, B:148:0x02a8, B:150:0x02af, B:152:0x02bc, B:154:0x0365, B:155:0x02e0, B:157:0x02f0, B:159:0x02f9, B:161:0x0301, B:163:0x0309, B:165:0x0311, B:167:0x0319, B:170:0x0325, B:174:0x032f, B:175:0x0332, B:177:0x033a, B:179:0x0348, B:181:0x0352, B:184:0x0362, B:186:0x0359, B:193:0x0369, B:195:0x0372, B:197:0x037a, B:200:0x0382), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x033a A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:3:0x0013, B:6:0x0026, B:8:0x002c, B:12:0x0040, B:13:0x0048, B:15:0x0068, B:23:0x007c, B:25:0x0084, B:32:0x0096, B:36:0x00a6, B:38:0x00b6, B:43:0x0038, B:44:0x00d0, B:47:0x00dc, B:49:0x00e7, B:52:0x00ef, B:55:0x00f9, B:57:0x00ff, B:59:0x0105, B:60:0x010e, B:63:0x0120, B:65:0x0126, B:67:0x012c, B:69:0x013e, B:70:0x0143, B:72:0x014c, B:74:0x016f, B:79:0x0172, B:81:0x0178, B:83:0x017e, B:85:0x0184, B:87:0x018b, B:89:0x019d, B:90:0x01a2, B:92:0x01ab, B:94:0x01d3, B:98:0x01da, B:101:0x01e8, B:103:0x01fd, B:105:0x0203, B:107:0x020f, B:109:0x0215, B:112:0x021c, B:116:0x0222, B:117:0x0233, B:119:0x0239, B:120:0x023c, B:122:0x0244, B:124:0x0251, B:126:0x0257, B:128:0x0263, B:130:0x0269, B:133:0x0270, B:137:0x0276, B:138:0x027a, B:140:0x0283, B:141:0x0289, B:143:0x0292, B:144:0x029a, B:146:0x02a2, B:148:0x02a8, B:150:0x02af, B:152:0x02bc, B:154:0x0365, B:155:0x02e0, B:157:0x02f0, B:159:0x02f9, B:161:0x0301, B:163:0x0309, B:165:0x0311, B:167:0x0319, B:170:0x0325, B:174:0x032f, B:175:0x0332, B:177:0x033a, B:179:0x0348, B:181:0x0352, B:184:0x0362, B:186:0x0359, B:193:0x0369, B:195:0x0372, B:197:0x037a, B:200:0x0382), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0365 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:3:0x0013, B:6:0x0026, B:8:0x002c, B:12:0x0040, B:13:0x0048, B:15:0x0068, B:23:0x007c, B:25:0x0084, B:32:0x0096, B:36:0x00a6, B:38:0x00b6, B:43:0x0038, B:44:0x00d0, B:47:0x00dc, B:49:0x00e7, B:52:0x00ef, B:55:0x00f9, B:57:0x00ff, B:59:0x0105, B:60:0x010e, B:63:0x0120, B:65:0x0126, B:67:0x012c, B:69:0x013e, B:70:0x0143, B:72:0x014c, B:74:0x016f, B:79:0x0172, B:81:0x0178, B:83:0x017e, B:85:0x0184, B:87:0x018b, B:89:0x019d, B:90:0x01a2, B:92:0x01ab, B:94:0x01d3, B:98:0x01da, B:101:0x01e8, B:103:0x01fd, B:105:0x0203, B:107:0x020f, B:109:0x0215, B:112:0x021c, B:116:0x0222, B:117:0x0233, B:119:0x0239, B:120:0x023c, B:122:0x0244, B:124:0x0251, B:126:0x0257, B:128:0x0263, B:130:0x0269, B:133:0x0270, B:137:0x0276, B:138:0x027a, B:140:0x0283, B:141:0x0289, B:143:0x0292, B:144:0x029a, B:146:0x02a2, B:148:0x02a8, B:150:0x02af, B:152:0x02bc, B:154:0x0365, B:155:0x02e0, B:157:0x02f0, B:159:0x02f9, B:161:0x0301, B:163:0x0309, B:165:0x0311, B:167:0x0319, B:170:0x0325, B:174:0x032f, B:175:0x0332, B:177:0x033a, B:179:0x0348, B:181:0x0352, B:184:0x0362, B:186:0x0359, B:193:0x0369, B:195:0x0372, B:197:0x037a, B:200:0x0382), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:3:0x0013, B:6:0x0026, B:8:0x002c, B:12:0x0040, B:13:0x0048, B:15:0x0068, B:23:0x007c, B:25:0x0084, B:32:0x0096, B:36:0x00a6, B:38:0x00b6, B:43:0x0038, B:44:0x00d0, B:47:0x00dc, B:49:0x00e7, B:52:0x00ef, B:55:0x00f9, B:57:0x00ff, B:59:0x0105, B:60:0x010e, B:63:0x0120, B:65:0x0126, B:67:0x012c, B:69:0x013e, B:70:0x0143, B:72:0x014c, B:74:0x016f, B:79:0x0172, B:81:0x0178, B:83:0x017e, B:85:0x0184, B:87:0x018b, B:89:0x019d, B:90:0x01a2, B:92:0x01ab, B:94:0x01d3, B:98:0x01da, B:101:0x01e8, B:103:0x01fd, B:105:0x0203, B:107:0x020f, B:109:0x0215, B:112:0x021c, B:116:0x0222, B:117:0x0233, B:119:0x0239, B:120:0x023c, B:122:0x0244, B:124:0x0251, B:126:0x0257, B:128:0x0263, B:130:0x0269, B:133:0x0270, B:137:0x0276, B:138:0x027a, B:140:0x0283, B:141:0x0289, B:143:0x0292, B:144:0x029a, B:146:0x02a2, B:148:0x02a8, B:150:0x02af, B:152:0x02bc, B:154:0x0365, B:155:0x02e0, B:157:0x02f0, B:159:0x02f9, B:161:0x0301, B:163:0x0309, B:165:0x0311, B:167:0x0319, B:170:0x0325, B:174:0x032f, B:175:0x0332, B:177:0x033a, B:179:0x0348, B:181:0x0352, B:184:0x0362, B:186:0x0359, B:193:0x0369, B:195:0x0372, B:197:0x037a, B:200:0x0382), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0047  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1044a(C0470c c0470c, String str) {
        boolean z2;
        JSONObject optJSONObject;
        JSONArray optJSONArray;
        int length;
        int i;
        boolean z3;
        JSONObject optJSONObject2;
        JSONArray optJSONArray2;
        String str2;
        JSONArray optJSONArray3;
        String str3;
        JSONArray optJSONArray4;
        String str4;
        String optString;
        boolean z4;
        boolean z5;
        c0470c.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            boolean has = jSONObject.has("error");
            C0306m c0306m = c0470c.f1737d;
            if (!has) {
                boolean has2 = jSONObject.has("setupComplete");
                AtomicBoolean atomicBoolean = c0470c.f1742i;
                if (has2) {
                    Log.i("GeminiLiveWebSocket", "Server acknowledged setup: setupComplete received. Session is now LIVE!");
                    if (atomicBoolean.getAndSet(true)) {
                        return;
                    }
                    c0306m.m701d("LIVE");
                    c0470c.m1052i();
                    return;
                }
                if (!atomicBoolean.get() && (jSONObject.has("serverContent") || jSONObject.has("toolCall"))) {
                    atomicBoolean.set(true);
                    c0306m.m701d("LIVE");
                    c0470c.m1052i();
                }
                JSONObject optJSONObject3 = jSONObject.optJSONObject("toolCall");
                String str5 = "args";
                if (optJSONObject3 != null) {
                    JSONArray optJSONArray5 = optJSONObject3.optJSONArray("functionCalls");
                    if (optJSONArray5 != null) {
                        int length2 = optJSONArray5.length();
                        for (int i3 = 0; i3 < length2; i3++) {
                            JSONObject jSONObject2 = optJSONArray5.getJSONObject(i3);
                            String optString2 = jSONObject2.optString("name", GeminiConstants.RELEASE_API_KEY);
                            String optString3 = jSONObject2.optString("id", GeminiConstants.RELEASE_API_KEY);
                            JSONObject optJSONObject4 = jSONObject2.optJSONObject("args");
                            if (optJSONObject4 == null) {
                                optJSONObject4 = new JSONObject();
                            }
                            AbstractC1547i.m3502b(optString2);
                            if (optString2.length() > 0) {
                                Log.i("GeminiLiveWebSocket", "Gemini invoked toolCall: " + optString2 + " (id=" + optString3 + ")");
                                AbstractC1547i.m3502b(optString3);
                                c0306m.m704g(optString3, optString2, optJSONObject4);
                            }
                        }
                        return;
                    }
                    return;
                }
                JSONObject optJSONObject5 = jSONObject.optJSONObject("serverContent");
                if (optJSONObject5 != null) {
                    JSONObject optJSONObject6 = optJSONObject5.optJSONObject("toolCall");
                    if (optJSONObject6 != null && (optJSONArray4 = optJSONObject6.optJSONArray("functionCalls")) != null) {
                        int length3 = optJSONArray4.length();
                        int i4 = 0;
                        while (i4 < length3) {
                            JSONObject jSONObject3 = optJSONArray4.getJSONObject(i4);
                            String optString4 = jSONObject3.optString("name", GeminiConstants.RELEASE_API_KEY);
                            String optString5 = jSONObject3.optString("id", GeminiConstants.RELEASE_API_KEY);
                            JSONObject optJSONObject7 = jSONObject3.optJSONObject(str5);
                            if (optJSONObject7 == null) {
                                optJSONObject7 = new JSONObject();
                            }
                            AbstractC1547i.m3502b(optString4);
                            if (optString4.length() > 0) {
                                StringBuilder sb = new StringBuilder();
                                str4 = str5;
                                sb.append("Gemini invoked toolCall (serverContent): ");
                                sb.append(optString4);
                                sb.append(" (id=");
                                sb.append(optString5);
                                sb.append(")");
                                Log.i("GeminiLiveWebSocket", sb.toString());
                                AbstractC1547i.m3502b(optString5);
                                c0306m.m704g(optString5, optString4, optJSONObject7);
                            } else {
                                str4 = str5;
                            }
                            i4++;
                            str5 = str4;
                        }
                    }
                    JSONObject optJSONObject8 = optJSONObject5.optJSONObject("inputTranscription");
                    if (optJSONObject8 != null) {
                        String optString6 = optJSONObject8.optString("text", GeminiConstants.RELEASE_API_KEY);
                        AbstractC1547i.m3504d("optString(...)", optString6);
                        String obj = AbstractC2049j.m4303h1(optString6).toString();
                        if (obj.length() == 0 && (optJSONArray3 = optJSONObject8.optJSONArray("parts")) != null) {
                            StringBuilder sb2 = new StringBuilder();
                            int length4 = optJSONArray3.length();
                            for (int i5 = 0; i5 < length4; i5++) {
                                JSONObject optJSONObject9 = optJSONArray3.optJSONObject(i5);
                                if (optJSONObject9 == null || (str3 = optJSONObject9.optString("text", GeminiConstants.RELEASE_API_KEY)) == null) {
                                    str3 = GeminiConstants.RELEASE_API_KEY;
                                }
                                sb2.append(str3);
                            }
                            String sb3 = sb2.toString();
                            AbstractC1547i.m3504d("toString(...)", sb3);
                            obj = AbstractC2049j.m4303h1(sb3).toString();
                        }
                        if (!AbstractC2049j.m4286Q0(obj)) {
                            c0306m.m706i(obj);
                        }
                    }
                    JSONObject optJSONObject10 = optJSONObject5.optJSONObject("outputTranscription");
                    if (optJSONObject10 != null) {
                        String optString7 = optJSONObject10.optString("text", GeminiConstants.RELEASE_API_KEY);
                        AbstractC1547i.m3502b(optString7);
                        if (optString7.length() == 0 && (optJSONArray2 = optJSONObject10.optJSONArray("parts")) != null) {
                            StringBuilder sb4 = new StringBuilder();
                            int length5 = optJSONArray2.length();
                            for (int i6 = 0; i6 < length5; i6++) {
                                JSONObject optJSONObject11 = optJSONArray2.optJSONObject(i6);
                                if (optJSONObject11 == null || (str2 = optJSONObject11.optString("text", GeminiConstants.RELEASE_API_KEY)) == null) {
                                    str2 = GeminiConstants.RELEASE_API_KEY;
                                }
                                sb4.append(str2);
                            }
                            optString7 = sb4.toString();
                        }
                        AbstractC1547i.m3502b(optString7);
                        if (optString7.length() > 0) {
                            c0306m.m699b(optString7);
                            z2 = true;
                            if (optJSONObject5.optBoolean("interrupted", false)) {
                                Log.d("GeminiLiveWebSocket", "Server signaled turn interrupted");
                                c0306m.m703f();
                            }
                            optJSONObject = optJSONObject5.optJSONObject("modelTurn");
                            if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("parts")) != null) {
                                length = optJSONArray.length();
                                for (i = 0; i < length; i++) {
                                    JSONObject jSONObject4 = optJSONArray.getJSONObject(i);
                                    if (jSONObject4.optBoolean("thought", false)) {
                                        String optString8 = jSONObject4.optString("text");
                                        AbstractC1547i.m3504d("optString(...)", optString8);
                                        Log.d("GeminiLiveWebSocket", "Suppressed model thought part: " + AbstractC2049j.m4302g1(40, optString8));
                                    } else {
                                        String optString9 = jSONObject4.optString("text", GeminiConstants.RELEASE_API_KEY);
                                        AbstractC1547i.m3502b(optString9);
                                        if (AbstractC2057r.m4312D0(optString9, "**", false) && (AbstractC2049j.m4276G0(optString9, "thinking", true) || AbstractC2049j.m4276G0(optString9, "crafting", true) || AbstractC2049j.m4276G0(optString9, "formulating", true) || AbstractC2049j.m4276G0(optString9, "acknowledge", true) || AbstractC2049j.m4276G0(optString9, "inquire", true) || AbstractC2049j.m4276G0(optString9, "greeting", true))) {
                                            z3 = true;
                                            if (optString9.length() > 0 && !z3 && !z2) {
                                                c0306m.m699b(optString9);
                                            }
                                            optJSONObject2 = jSONObject4.optJSONObject("inlineData");
                                            if (optJSONObject2 == null) {
                                                String optString10 = optJSONObject2.optString("data", GeminiConstants.RELEASE_API_KEY);
                                                if (optString10.length() > 8) {
                                                    byte[] decode = Base64.decode(optString10, 0);
                                                    if (decode.length >= 16) {
                                                        int length6 = decode.length & (-2);
                                                        if (length6 != decode.length) {
                                                            decode = Arrays.copyOf(decode, length6);
                                                            AbstractC1547i.m3504d("copyOf(...)", decode);
                                                        }
                                                        c0306m.m700c(decode);
                                                    }
                                                }
                                            }
                                        }
                                        z3 = false;
                                        if (optString9.length() > 0) {
                                            c0306m.m699b(optString9);
                                        }
                                        optJSONObject2 = jSONObject4.optJSONObject("inlineData");
                                        if (optJSONObject2 == null) {
                                        }
                                    }
                                }
                            }
                            if (!optJSONObject5.optBoolean("turnComplete", false) || optJSONObject5.optBoolean("generationComplete", false) || optJSONObject5.optBoolean("endOfTurn", false)) {
                                Log.d("GeminiLiveWebSocket", "Server signaled turnComplete/generationComplete");
                                c0306m.m705h();
                                return;
                            }
                            return;
                        }
                    }
                    z2 = false;
                    if (optJSONObject5.optBoolean("interrupted", false)) {
                    }
                    optJSONObject = optJSONObject5.optJSONObject("modelTurn");
                    if (optJSONObject != null) {
                        length = optJSONArray.length();
                        while (i < length) {
                        }
                    }
                    if (optJSONObject5.optBoolean("turnComplete", false)) {
                    }
                    Log.d("GeminiLiveWebSocket", "Server signaled turnComplete/generationComplete");
                    c0306m.m705h();
                    return;
                }
                return;
            }
            JSONObject optJSONObject12 = jSONObject.optJSONObject("error");
            if (optJSONObject12 != null) {
                optString = optJSONObject12.optString("message", GeminiConstants.RELEASE_API_KEY);
                if (optString == null) {
                }
                int optInt = optJSONObject12 == null ? optJSONObject12.optInt("code", 0) : 0;
                Log.e("GeminiLiveWebSocket", "Server returned error: code=" + optInt + ", message=" + optString);
                AbstractC1547i.m3502b(optString);
                if (!AbstractC2049j.m4276G0(optString, "API_KEY_INVALID", true) && !AbstractC2049j.m4276G0(optString, "API key not valid", true) && optInt != 400 && optInt != 403) {
                    z4 = false;
                    if (!AbstractC2049j.m4276G0(optString, "RESOURCE_EXHAUSTED", true) && !AbstractC2049j.m4276G0(optString, "quota", true) && optInt != 429) {
                        z5 = false;
                        if (!z4) {
                            c0306m.m702e("Invalid API Key: ".concat(optString), "API_KEY_INVALID", true);
                            c0306m.m701d("ERROR • INVALID KEY");
                            return;
                        } else {
                            if (z5) {
                                c0306m.m702e("API Quota Exceeded: ".concat(optString), "QUOTA_EXCEEDED", true);
                                c0306m.m701d("ERROR • QUOTA EXCEEDED");
                                return;
                            }
                            c0306m.m702e("Gemini Error (" + optInt + "): " + optString, null, false);
                            return;
                        }
                    }
                    z5 = true;
                    if (!z4) {
                    }
                }
                z4 = true;
                if (!AbstractC2049j.m4276G0(optString, "RESOURCE_EXHAUSTED", true)) {
                    z5 = false;
                    if (!z4) {
                    }
                }
                z5 = true;
                if (!z4) {
                }
            }
            optString = jSONObject.optString("error", "Unknown error");
            if (optJSONObject12 == null) {
            }
            Log.e("GeminiLiveWebSocket", "Server returned error: code=" + optInt + ", message=" + optString);
            AbstractC1547i.m3502b(optString);
            if (!AbstractC2049j.m4276G0(optString, "API_KEY_INVALID", true)) {
                z4 = false;
                if (!AbstractC2049j.m4276G0(optString, "RESOURCE_EXHAUSTED", true)) {
                }
                z5 = true;
                if (!z4) {
                }
            }
            z4 = true;
            if (!AbstractC2049j.m4276G0(optString, "RESOURCE_EXHAUSTED", true)) {
            }
            z5 = true;
            if (!z4) {
            }
        } catch (Exception e) {
            AbstractC2059a.m4320d("Error parsing incoming server JSON: ", e.getMessage(), "GeminiLiveWebSocket", e);
        }
    }

    /* renamed from: b */
    public static final void m1045b(C0470c c0470c) {
        C2151m0 c2151m0 = c0470c.f1746m;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        C2355e c2355e = c0470c.f1744k;
        c0470c.f1746m = c2355e != null ? AbstractC2168v.m4514q(c2355e, AbstractC2103C.f7001b, null, new C0468a(c0470c, null), 2) : null;
    }

    /* renamed from: c */
    public final void m1046c() {
        String str = this.f1734a;
        boolean m4286Q0 = AbstractC2049j.m4286Q0(str);
        C0306m c0306m = this.f1737d;
        if (m4286Q0) {
            Log.e("GeminiLiveWebSocket", "Gemini API Key is empty. Aborting connection.");
            c0306m.m702e("Gemini API Key is missing. Please configure it in Settings.", "API_KEY_MISSING", true);
            c0306m.m701d("OFFLINE");
            return;
        }
        c0306m.m701d("CONNECTING...");
        try {
            String concat = "wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent?key=".concat(str);
            C0040j c0040j = new C0040j(3);
            c0040j.m136J(concat);
            this.f1740g = this.f1738e.m294a(c0040j.m139c(), new C0031a(9, this));
        } catch (Exception e) {
            Log.e("GeminiLiveWebSocket", "Error initiating WebSocket connection: " + e.getMessage(), e);
            c0306m.m702e("Connection failed: " + e.getMessage(), "CONNECTION_FAILED", true);
            c0306m.m701d("OFFLINE");
        }
    }

    /* renamed from: d */
    public final boolean m1047d() {
        return this.f1741h.get() && this.f1742i.get();
    }

    /* renamed from: e */
    public final void m1048e(byte[] bArr) {
        AbstractC1547i.m3505e("pcm16k", bArr);
        if (this.f1741h.get() && this.f1742i.get() && bArr.length != 0) {
            try {
                String str = "{\"realtimeInput\":{\"audio\":{\"mimeType\":\"audio/pcm;rate=16000\",\"data\":\"" + Base64.encodeToString(bArr, 2) + "\"}}}";
                C0607f c0607f = this.f1740g;
                if (c0607f != null) {
                    c0607f.m1390g(str);
                }
            } catch (Exception e) {
                AbstractC2059a.m4319c("Error sending audio chunk: ", e.getMessage(), "GeminiLiveWebSocket");
            }
        }
    }

    /* renamed from: f */
    public final void m1049f(String str) {
        AbstractC1547i.m3505e("text", str);
        if (this.f1741h.get() && this.f1742i.get() && !AbstractC2049j.m4286Q0(str)) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("role", "user");
                JSONArray jSONArray2 = new JSONArray();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("text", str);
                jSONObject3.put("parts", jSONArray2.put(jSONObject4));
                jSONObject2.put("turns", jSONArray.put(jSONObject3));
                jSONObject2.put("turn_complete", true);
                jSONObject.put("client_content", jSONObject2);
                C0607f c0607f = this.f1740g;
                if (c0607f != null) {
                    String jSONObject5 = jSONObject.toString();
                    AbstractC1547i.m3504d("toString(...)", jSONObject5);
                    c0607f.m1390g(jSONObject5);
                }
                Log.d("GeminiLiveWebSocket", "Sent client_content: ".concat(str));
            } catch (Exception e) {
                AbstractC2059a.m4320d("sendClientContent failed: ", e.getMessage(), "GeminiLiveWebSocket", e);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
    
        p164t.AbstractC2059a.m4319c("Error sending media chunk: ", r11.getMessage(), "GeminiLiveWebSocket");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009b, code lost:
    
        return;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1050g(byte[] bArr) {
        AtomicLong atomicLong;
        long j;
        AbstractC1547i.m3505e("jpegBytes", bArr);
        if (this.f1741h.get() && this.f1742i.get() && bArr.length != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            do {
                atomicLong = this.f1748o;
                j = atomicLong.get();
                if (elapsedRealtime - j < 1000) {
                    return;
                }
            } while (!atomicLong.compareAndSet(j, elapsedRealtime));
            String str = "{\"realtimeInput\":{\"video\":{\"mimeType\":\"image/jpeg\",\"data\":\"" + Base64.encodeToString(bArr, 2) + "\"}}}";
            C0607f c0607f = this.f1740g;
            boolean m1390g = c0607f != null ? c0607f.m1390g(str) : false;
            int i = this.f1747n + 1;
            this.f1747n = i;
            if (i % 10 == 1) {
                Log.i("GeminiLiveWebSocket", "Sent video frame #" + i + " to Gemini Live (sent=" + m1390g + ", size=" + (bArr.length / 1024) + " KB)");
            }
        }
    }

    /* renamed from: h */
    public final void m1051h(String str, String str2, JSONObject jSONObject) {
        AbstractC1547i.m3505e("callId", str);
        AbstractC1547i.m3505e("functionName", str2);
        AbstractC1547i.m3505e("result", jSONObject);
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("id", str);
            jSONObject4.put("name", str2);
            jSONObject4.put("response", jSONObject);
            jSONObject3.put("function_responses", jSONArray.put(jSONObject4));
            jSONObject2.put("tool_response", jSONObject3);
            C0607f c0607f = this.f1740g;
            if (c0607f != null) {
                String jSONObject5 = jSONObject2.toString();
                AbstractC1547i.m3504d("toString(...)", jSONObject5);
                c0607f.m1390g(jSONObject5);
            }
            Log.d("GeminiLiveWebSocket", "Sent tool_response for " + str2 + ": " + jSONObject);
        } catch (Exception e) {
            AbstractC2059a.m4320d("sendToolResponse failed: ", e.getMessage(), "GeminiLiveWebSocket", e);
        }
    }

    /* renamed from: i */
    public final void m1052i() {
        C2151m0 c2151m0 = this.f1745l;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        C2355e c2355e = this.f1744k;
        this.f1745l = c2355e != null ? AbstractC2168v.m4514q(c2355e, AbstractC2103C.f7001b, null, new C0469b(this, null), 2) : null;
    }
}
