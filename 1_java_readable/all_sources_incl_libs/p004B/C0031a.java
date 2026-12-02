package p004B;

import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.ContentInfo;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;
import org.json.JSONArray;
import org.json.JSONObject;
import org.vosk.android.RecognitionListener;
import p003A2.C0021e;
import p010C1.AbstractC0087a;
import p011C2.C0136w;
import p011C2.C0137x;
import p011C2.InterfaceC0113A;
import p015D2.ThreadFactoryC0169b;
import p017E0.AbstractC0174a;
import p017E0.C0187n;
import p017E0.DialogC0188o;
import p019E2.C0197c;
import p021F0.InterfaceC0216a;
import p023F2.C0225d;
import p027G2.C0262n;
import p030H1.C0291M;
import p030H1.C0306m;
import p041L.InterfaceC0420c;
import p047M1.C0470c;
import p055P.AbstractC0521P;
import p055P.C0541f;
import p055P.C0570t0;
import p055P.C0574v0;
import p055P.InterfaceC0535c;
import p055P.InterfaceC0539e;
import p055P.InterfaceC0561p;
import p058P2.C0607f;
import p059Q.C0619i;
import p059Q.C0620j;
import p059Q.InterfaceC0628r;
import p061Q1.RunnableC0653a;
import p081W0.C0840e;
import p089Z.InterfaceC0951i;
import p089Z.ThreadFactoryC0943a;
import p092a.AbstractC0979a;
import p097b0.C1138g;
import p106d0.C1348U;
import p106d0.C1371v;
import p127j0.InterfaceC1502e;
import p135l0.AbstractC1582H;
import p163s2.AbstractC2049j;
import p164t.AbstractC2059a;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.C2151m0;
import p186y2.AbstractC2365o;
import p186y2.C2355e;

/* renamed from: B.a */
/* loaded from: classes.dex */
public class C0031a implements InterfaceC0561p, InterfaceC0628r, InterfaceC0216a, RecognitionListener, InterfaceC0535c, InterfaceC0539e, InterfaceC0951i, InterfaceC0420c, InterfaceC1502e {

    /* renamed from: b */
    public final /* synthetic */ int f94b;

    /* renamed from: c */
    public Object f95c;

    public /* synthetic */ C0031a(int i, Object obj) {
        this.f94b = i;
        this.f95c = obj;
    }

    @Override // p089Z.InterfaceC0951i
    /* renamed from: a */
    public void mo86a(AbstractC0979a abstractC0979a) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0943a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC0653a(this, abstractC0979a, threadPoolExecutor, 2));
    }

    @Override // p055P.InterfaceC0539e
    /* renamed from: b */
    public ClipData mo87b() {
        ClipData clip;
        clip = ((ContentInfo) this.f95c).getClip();
        return clip;
    }

    @Override // p059Q.InterfaceC0628r
    /* renamed from: c */
    public boolean mo88c(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f95c;
        if (!swipeDismissBehavior.mo2555v(view)) {
            return false;
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        boolean z2 = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.f4058e;
        view.offsetLeftAndRight((!(i == 0 && z2) && (i != 1 || z2)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        C0840e c0840e = swipeDismissBehavior.f4055b;
        if (c0840e != null) {
            c0840e.m1727a(view);
        }
        return true;
    }

    @Override // p055P.InterfaceC0535c
    /* renamed from: d */
    public C0541f mo89d() {
        ContentInfo build;
        build = ((ContentInfo.Builder) this.f95c).build();
        return new C0541f(new C0031a(build));
    }

    @Override // p127j0.InterfaceC1502e
    /* renamed from: e */
    public void mo90e(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case Platform.AIX /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case Platform.ANDROID /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case Platform.GNU /* 9 */:
            default:
                str = GeminiConstants.RELEASE_API_KEY;
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case Platform.NETBSD /* 11 */:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f95c).setResultCode(i);
    }

    @Override // p055P.InterfaceC0561p
    /* renamed from: f */
    public C0574v0 mo91f(View view, C0574v0 c0574v0) {
        switch (this.f94b) {
            case 0:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f95c;
                if (!Objects.equals(coordinatorLayout.f3510o, c0574v0)) {
                    coordinatorLayout.f3510o = c0574v0;
                    boolean z2 = c0574v0.m1342d() > 0;
                    coordinatorLayout.f3511p = z2;
                    coordinatorLayout.setWillNotDraw(!z2 && coordinatorLayout.getBackground() == null);
                    C0570t0 c0570t0 = c0574v0.f2018a;
                    if (!c0570t0.mo1324m()) {
                        int childCount = coordinatorLayout.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            View childAt = coordinatorLayout.getChildAt(i);
                            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                            if (!childAt.getFitsSystemWindows() || ((C0035e) childAt.getLayoutParams()).f97a == null || !c0570t0.mo1324m()) {
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                    break;
                }
                break;
            default:
                DialogC0188o dialogC0188o = (DialogC0188o) this.f95c;
                C0187n c0187n = dialogC0188o.f684n;
                if (c0187n != null) {
                    dialogC0188o.f677g.f4084W.remove(c0187n);
                }
                C0187n c0187n2 = new C0187n(dialogC0188o.f680j, c0574v0);
                dialogC0188o.f684n = c0187n2;
                c0187n2.m432e(dialogC0188o.getWindow());
                BottomSheetBehavior bottomSheetBehavior = dialogC0188o.f677g;
                C0187n c0187n3 = dialogC0188o.f684n;
                ArrayList arrayList = bottomSheetBehavior.f4084W;
                if (!arrayList.contains(c0187n3)) {
                    arrayList.add(c0187n3);
                    break;
                }
                break;
        }
        return c0574v0;
    }

    @Override // p055P.InterfaceC0539e
    /* renamed from: g */
    public int mo92g() {
        int flags;
        flags = ((ContentInfo) this.f95c).getFlags();
        return flags;
    }

    @Override // p127j0.InterfaceC1502e
    /* renamed from: h */
    public void mo93h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p055P.InterfaceC0539e
    /* renamed from: i */
    public ContentInfo mo94i() {
        return (ContentInfo) this.f95c;
    }

    @Override // p055P.InterfaceC0535c
    /* renamed from: j */
    public void mo95j(Uri uri) {
        ((ContentInfo.Builder) this.f95c).setLinkUri(uri);
    }

    @Override // p055P.InterfaceC0539e
    /* renamed from: k */
    public int mo96k() {
        int source;
        source = ((ContentInfo) this.f95c).getSource();
        return source;
    }

    @Override // p041L.InterfaceC0420c
    /* renamed from: l */
    public void mo97l() {
        ((C1348U) this.f95c).m3244a();
    }

    @Override // p055P.InterfaceC0535c
    /* renamed from: m */
    public void mo98m(int i) {
        ((ContentInfo.Builder) this.f95c).setFlags(i);
    }

    /* renamed from: n */
    public C0619i mo99n(int i) {
        return null;
    }

    /* renamed from: o */
    public C0619i mo100o(int i) {
        return null;
    }

    @Override // org.vosk.android.RecognitionListener
    public void onError(Exception exc) {
        AbstractC2059a.m4319c("Vosk error: ", exc != null ? exc.getMessage() : null, "JarvisService");
        if (((Boolean) JarvisConversationService.f4623F0.m4750f()).booleanValue()) {
            JarvisConversationService jarvisConversationService = (JarvisConversationService) this.f95c;
            C2355e c2355e = jarvisConversationService.f4669b;
            C0021e c0021e = AbstractC2103C.f7000a;
            AbstractC2168v.m4514q(c2355e, AbstractC2365o.f7814a, null, new C0291M(jarvisConversationService, null), 2);
        }
    }

    @Override // org.vosk.android.RecognitionListener
    public void onFinalResult(String str) {
        JarvisConversationService.m3079c((JarvisConversationService) this.f95c, str);
    }

    @Override // org.vosk.android.RecognitionListener
    public void onPartialResult(String str) {
    }

    @Override // org.vosk.android.RecognitionListener
    public void onResult(String str) {
        JarvisConversationService.m3079c((JarvisConversationService) this.f95c, str);
    }

    @Override // org.vosk.android.RecognitionListener
    public void onTimeout() {
        if (((Boolean) JarvisConversationService.f4623F0.m4750f()).booleanValue()) {
            JarvisConversationService jarvisConversationService = (JarvisConversationService) this.f95c;
            if (jarvisConversationService.f4694n0 == null) {
                JarvisConversationService.m3069G(jarvisConversationService);
            }
        }
    }

    /* renamed from: p */
    public void m101p() {
        ((C1371v) this.f95c).f5063j.m3179L();
    }

    /* renamed from: q */
    public void m102q(C0607f c0607f, int i, String str) {
        Log.d("GeminiLiveWebSocket", "WebSocket closed: " + i + " / " + str);
        C0470c c0470c = (C0470c) this.f95c;
        c0470c.f1741h.set(false);
        c0470c.f1742i.set(false);
        C2151m0 c2151m0 = c0470c.f1745l;
        if (c2151m0 != null) {
            c2151m0.mo4431a(null);
        }
        c0470c.f1745l = null;
        boolean m4276G0 = AbstractC2049j.m4276G0(str, "API_KEY_INVALID", true);
        C0306m c0306m = c0470c.f1737d;
        if (m4276G0 || AbstractC2049j.m4276G0(str, "API key not valid", true) || AbstractC2049j.m4276G0(str, "API key", true) || AbstractC2049j.m4276G0(str, "key invalid", true)) {
            Log.e("GeminiLiveWebSocket", "Gemini rejected session due to invalid API key (code=" + i + ", reason=" + str + ")");
            c0306m.m702e("Invalid API Key: Google rejected the key. Please verify your Gemini API key in Settings.", "API_KEY_INVALID", true);
            c0306m.m701d("ERROR • INVALID KEY");
            return;
        }
        if (AbstractC2049j.m4276G0(str, "RESOURCE_EXHAUSTED", true) || AbstractC2049j.m4276G0(str, "quota", true)) {
            Log.w("GeminiLiveWebSocket", "Gemini rate-limited or connection collision (code=" + i + ", reason=" + str + "). Retrying in cooldown...");
            c0306m.m701d("COOLDOWN • RETRYING");
            C0470c.m1045b(c0470c);
            return;
        }
        if (i != 1008) {
            if (c0470c.f1743j.get()) {
                c0306m.m701d("OFFLINE");
                return;
            } else {
                c0306m.m701d("RECONNECTING...");
                C0470c.m1045b(c0470c);
                return;
            }
        }
        if ((!AbstractC2049j.m4276G0(str, "BidiGenerateContent", true) && !AbstractC2049j.m4276G0(str, "not found", true) && !AbstractC2049j.m4276G0(str, "not supported", true)) || AbstractC1547i.m3501a(c0470c.f1739f, GeminiConstants.MODEL_3_8_LIVE)) {
            c0306m.m702e("Gemini setup was rejected: ".concat(str), "SETUP_REJECTED", true);
            c0306m.m701d("OFFLINE");
        } else {
            Log.w("GeminiLiveWebSocket", AbstractC0087a.m225C("Model ", c0470c.f1739f, " rejected by Gemini (", str, "). Auto-falling back to models/gemini-3.8-live"));
            c0470c.f1739f = GeminiConstants.MODEL_3_8_LIVE;
            c0306m.m701d("RECONNECTING...");
            C0470c.m1045b(c0470c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m103r(C0607f c0607f, Exception exc, C0136w c0136w) {
        C0137x c0137x;
        String m302f;
        String message;
        C2151m0 c2151m0;
        boolean z2;
        int i = c0136w != null ? c0136w.f574e : 0;
        if (c0136w != null) {
            try {
                c0137x = c0136w.f577h;
            } catch (Exception unused) {
            }
            if (c0137x != null) {
                m302f = c0137x.m302f();
                message = exc.getMessage();
                if (message == null) {
                    message = "WebSocket connection failure";
                }
                Log.e("GeminiLiveWebSocket", "WebSocket failure: code=" + i + ", errorMsg=" + message + ", body=" + m302f, exc);
                C0470c c0470c = (C0470c) this.f95c;
                c0470c.f1741h.set(false);
                c0470c.f1742i.set(false);
                c2151m0 = c0470c.f1745l;
                if (c2151m0 != null) {
                    c2151m0.mo4431a(null);
                }
                c0470c.f1745l = null;
                z2 = i != 400 || i == 401 || i == 403 || AbstractC2049j.m4276G0(message, "400", false) || AbstractC2049j.m4276G0(message, "403", false) || AbstractC2049j.m4276G0(message, "401", false) || AbstractC2049j.m4276G0(message, "API_KEY_INVALID", true) || AbstractC2049j.m4276G0(message, "API key not valid", true) || (m302f != null && AbstractC2049j.m4276G0(m302f, "API_KEY_INVALID", true)) || (m302f != null && AbstractC2049j.m4276G0(m302f, "API key not valid", true));
                boolean z3 = i != 429 || AbstractC2049j.m4276G0(message, "429", false) || AbstractC2049j.m4276G0(message, "RESOURCE_EXHAUSTED", true) || AbstractC2049j.m4276G0(message, "quota", true) || (m302f != null && AbstractC2049j.m4276G0(m302f, "RESOURCE_EXHAUSTED", true));
                C0306m c0306m = c0470c.f1737d;
                if (!z2) {
                    Log.e("GeminiLiveWebSocket", "Fatal failure: Invalid API Key (HTTP " + i + ": " + message + ")");
                    c0306m.m702e("Invalid API Key: Google rejected the key. Please verify your Gemini API key in Settings.", "API_KEY_INVALID", true);
                    c0306m.m701d("ERROR • INVALID KEY");
                    return;
                }
                if (!z3) {
                    if (c0470c.f1743j.get()) {
                        c0306m.m701d("OFFLINE");
                        return;
                    } else {
                        c0306m.m702e(AbstractC0087a.m241n("Connection lost: ", message, ". Retrying..."), "CONNECTION_ERROR", false);
                        C0470c.m1045b(c0470c);
                        return;
                    }
                }
                Log.w("GeminiLiveWebSocket", "Quota / rate limit hit (HTTP " + i + ": " + message + "). Retrying in cooldown...");
                c0306m.m701d("COOLDOWN • RETRYING");
                C0470c.m1045b(c0470c);
                return;
            }
        }
        m302f = null;
        message = exc.getMessage();
        if (message == null) {
        }
        Log.e("GeminiLiveWebSocket", "WebSocket failure: code=" + i + ", errorMsg=" + message + ", body=" + m302f, exc);
        C0470c c0470c2 = (C0470c) this.f95c;
        c0470c2.f1741h.set(false);
        c0470c2.f1742i.set(false);
        c2151m0 = c0470c2.f1745l;
        if (c2151m0 != null) {
        }
        c0470c2.f1745l = null;
        if (i != 400) {
        }
        if (i != 429) {
        }
        C0306m c0306m2 = c0470c2.f1737d;
        if (!z2) {
        }
    }

    /* renamed from: s */
    public void m104s(int i, int i3) {
        ((AbstractC1582H) this.f95c).f5663a.m3555d(i, i3);
    }

    @Override // p055P.InterfaceC0535c
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f95c).setExtras(bundle);
    }

    /* renamed from: t */
    public void m105t(InterfaceC0113A interfaceC0113A, C0136w c0136w) {
        Log.d("GeminiLiveWebSocket", "WebSocket connected to Gemini Live. Sending BidiSetup...");
        C0470c c0470c = (C0470c) this.f95c;
        c0470c.f1741h.set(true);
        c0470c.f1742i.set(false);
        c0470c.f1737d.m701d("CONFIGURING...");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("model", c0470c.f1739f);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("parts", new JSONArray().put(new JSONObject().put("text", c0470c.f1736c)));
        jSONObject2.put("system_instruction", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("response_modalities", new JSONArray().put("AUDIO"));
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("voice_name", c0470c.f1735b);
        jSONObject6.put("prebuilt_voice_config", jSONObject7);
        jSONObject5.put("voice_config", jSONObject6);
        jSONObject4.put("speech_config", jSONObject5);
        jSONObject4.put("temperature", 0.6d);
        if (AbstractC2049j.m4276G0(c0470c.f1739f, "2.5", false)) {
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("thinking_budget", 0);
            jSONObject4.put("thinking_config", jSONObject8);
        }
        jSONObject2.put("generation_config", jSONObject4);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject9 = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject10 = new JSONObject();
        jSONObject10.put("name", "open_app");
        jSONObject10.put("description", "Opens an app installed on the user's phone, e.g. YouTube, WhatsApp, Camera, Settings. If multiple instances exist, app_number specifies 1 or 2.");
        JSONObject jSONObject11 = new JSONObject();
        jSONObject11.put("type", "OBJECT");
        JSONObject jSONObject12 = new JSONObject();
        JSONObject jSONObject13 = new JSONObject();
        jSONObject13.put("type", "STRING");
        jSONObject13.put("description", "The name of the app to open (e.g. \"YouTube\", \"WhatsApp\", \"Instagram\").");
        JSONObject m249v = AbstractC0087a.m249v(jSONObject12, "app_name", jSONObject13, "type", "INTEGER");
        m249v.put("description", "Optional 1-based index (1 or 2) when opening a dual/cloned app instance.");
        jSONObject12.put("app_number", m249v);
        jSONObject11.put("properties", jSONObject12);
        jSONObject11.put("required", new JSONArray().put("app_name"));
        JSONObject m250w = AbstractC0087a.m250w(jSONObject10, "parameters", jSONObject11, jSONArray2, jSONObject10);
        JSONObject m248u = AbstractC0087a.m248u(m250w, "name", "open_website", "description", "Opens one or more websites/URLs in Google Chrome in separate tabs. Use whenever the user asks to open a website, visit a URL, or open multiple websites/URLs in different tabs (e.g. \"open github.com and names21st.dev in different tabs\", \"open website google.com\", \"open vercel.com\").");
        m248u.put("type", "OBJECT");
        JSONObject jSONObject14 = new JSONObject();
        JSONObject jSONObject15 = new JSONObject();
        jSONObject15.put("type", "ARRAY");
        jSONObject15.put("description", "Array of website URLs or domain names to open, each in its own tab (e.g. [\"github.com\", \"names21st.dev\"]).");
        JSONObject jSONObject16 = new JSONObject();
        jSONObject16.put("type", "STRING");
        jSONObject15.put("items", jSONObject16);
        JSONObject m249v2 = AbstractC0087a.m249v(jSONObject14, "urls", jSONObject15, "type", "STRING");
        m249v2.put("description", "Optional string containing the website URL(s) or query.");
        jSONObject14.put("query", m249v2);
        m248u.put("properties", jSONObject14);
        JSONObject m250w2 = AbstractC0087a.m250w(m250w, "parameters", m248u, jSONArray2, m250w);
        JSONObject m248u2 = AbstractC0087a.m248u(m250w2, "name", "search_in_chrome", "description", "Opens Google Chrome and searches for a topic/question, or opens a website URL in a tab (e.g. \"search xyz in Chrome\", \"google xyz\").");
        m248u2.put("type", "OBJECT");
        JSONObject jSONObject17 = new JSONObject();
        JSONObject jSONObject18 = new JSONObject();
        jSONObject18.put("type", "STRING");
        jSONObject18.put("description", "Query or topic to search in Google Chrome, or website URL.");
        jSONObject17.put("query", jSONObject18);
        m248u2.put("properties", jSONObject17);
        m248u2.put("required", new JSONArray().put("query"));
        JSONObject m250w3 = AbstractC0087a.m250w(m250w2, "parameters", m248u2, jSONArray2, m250w2);
        JSONObject m248u3 = AbstractC0087a.m248u(m250w3, "name", "search_and_play_youtube", "description", "Searches YouTube and IMMEDIATELY OPENS AND PLAYS the requested video or song. Use whenever the user directly commands you to PLAY a video or song (e.g. \"play Tum Hi Ho\", \"play Believer on YouTube\", \"play XYZ song or youtube\", \"YouTube pe Arijit Singh chalao\", \"Jarvis video play karo\"). CRITICAL RULE: If the user says 'play', ALWAYS use search_and_play_youtube, NEVER use search_youtube. STRICT PROHIBITION: NEVER use this tool when the user is casually conversing or humming without an explicit play command.");
        m248u3.put("type", "OBJECT");
        JSONObject jSONObject19 = new JSONObject();
        JSONObject jSONObject20 = new JSONObject();
        jSONObject20.put("type", "STRING");
        jSONObject20.put("description", "What video/song to search for and immediately play, e.g. \"Tum Hi Ho Arijit Singh\".");
        jSONObject19.put("query", jSONObject20);
        m248u3.put("properties", jSONObject19);
        m248u3.put("required", new JSONArray().put("query"));
        JSONObject m250w4 = AbstractC0087a.m250w(m250w3, "parameters", m248u3, jSONArray2, m250w3);
        JSONObject m248u4 = AbstractC0087a.m248u(m250w4, "name", "search_youtube", "description", "Opens YouTube and searches for a topic/query, displaying the SEARCH RESULTS SCREEN ONLY WITHOUT auto-playing or tapping any video. Use ONLY when the user explicitly asks to SEARCH on YouTube without asking to play (e.g. \"search this on YouTube\", \"YouTube pe search karo xyz\", \"search Python tutorial on YouTube\"). NEVER use this tool when the user says to play a video or song.");
        m248u4.put("type", "OBJECT");
        JSONObject jSONObject21 = new JSONObject();
        JSONObject jSONObject22 = new JSONObject();
        jSONObject22.put("type", "STRING");
        jSONObject22.put("description", "The query/topic to search on YouTube, e.g. \"Python tutorial\", \"latest news\".");
        jSONObject21.put("query", jSONObject22);
        m248u4.put("properties", jSONObject21);
        m248u4.put("required", new JSONArray().put("query"));
        JSONObject m250w5 = AbstractC0087a.m250w(m250w4, "parameters", m248u4, jSONArray2, m250w4);
        JSONObject m248u5 = AbstractC0087a.m248u(m250w5, "name", "youtube_accessibility_action", "description", "Performs an in-app YouTube action using accessibility: skipping an ad ('skip_ad'), liking the video ('like'), subscribing to the channel ('subscribe'), opening the channel ('open_channel'), or toggling fullscreen ('fullscreen').");
        m248u5.put("type", "OBJECT");
        JSONObject jSONObject23 = new JSONObject();
        JSONObject jSONObject24 = new JSONObject();
        jSONObject24.put("type", "STRING");
        JSONArray jSONArray3 = new JSONArray();
        jSONArray3.put("skip_ad");
        jSONArray3.put("like");
        jSONArray3.put("subscribe");
        jSONArray3.put("open_channel");
        jSONArray3.put("fullscreen");
        jSONArray3.put("click_first");
        jSONObject24.put("enum", jSONArray3);
        jSONObject23.put("action", jSONObject24);
        m248u5.put("properties", jSONObject23);
        m248u5.put("required", new JSONArray().put("action"));
        JSONObject m250w6 = AbstractC0087a.m250w(m250w5, "parameters", m248u5, jSONArray2, m250w5);
        JSONObject m248u6 = AbstractC0087a.m248u(m250w6, "name", "media_playback_control", "description", "Controls whatever video/audio is currently playing (e.g. YouTube): play, pause, next, previous, stop.");
        m248u6.put("type", "OBJECT");
        JSONObject jSONObject25 = new JSONObject();
        JSONObject jSONObject26 = new JSONObject();
        jSONObject26.put("type", "STRING");
        JSONArray jSONArray4 = new JSONArray();
        jSONArray4.put("play");
        jSONArray4.put("pause");
        jSONArray4.put("next");
        jSONArray4.put("previous");
        jSONArray4.put("stop");
        jSONObject26.put("enum", jSONArray4);
        jSONObject25.put("action", jSONObject26);
        m248u6.put("properties", jSONObject25);
        m248u6.put("required", new JSONArray().put("action"));
        JSONObject m250w7 = AbstractC0087a.m250w(m250w6, "parameters", m248u6, jSONArray2, m250w6);
        JSONObject m248u7 = AbstractC0087a.m248u(m250w7, "name", "send_whatsapp_message", "description", "Opens WhatsApp and queues sending a text to a named contact (e.g. \"message Rahul that I will be late\"). The tool response distinguishes opening/queuing from a verified send; inspect the current chat before claiming the message was sent. If 2 WhatsApp apps exist and app_number is not specified, ask the user which one.");
        m248u7.put("type", "OBJECT");
        JSONObject jSONObject27 = new JSONObject();
        JSONObject jSONObject28 = new JSONObject();
        jSONObject28.put("type", "STRING");
        jSONObject28.put("description", "Name of the contact as spoken by the user (e.g. \"Rahul\", \"Priya\", \"Dad\").");
        JSONObject m249v3 = AbstractC0087a.m249v(jSONObject27, "recipient_name", jSONObject28, "type", "STRING");
        m249v3.put("description", "The text message content to send to the recipient.");
        JSONObject m249v4 = AbstractC0087a.m249v(jSONObject27, "message", m249v3, "type", "INTEGER");
        m249v4.put("description", "Optional 1-based index (1 or 2) if dual WhatsApp is installed.");
        JSONObject m249v5 = AbstractC0087a.m249v(jSONObject27, "app_number", m249v4, "type", "BOOLEAN");
        m249v5.put("description", "True if user already confirmed sending.");
        jSONObject27.put("confirmed", m249v5);
        m248u7.put("properties", jSONObject27);
        JSONArray jSONArray5 = new JSONArray();
        jSONArray5.put("recipient_name");
        jSONArray5.put("message");
        m248u7.put("required", jSONArray5);
        JSONObject m250w8 = AbstractC0087a.m250w(m250w7, "parameters", m248u7, jSONArray2, m250w7);
        JSONObject m248u8 = AbstractC0087a.m248u(m250w8, "name", "whatsapp_call", "description", "Initiates a WhatsApp voice call or WhatsApp video call to a contact (e.g. \"WhatsApp call Mom\", \"WhatsApp video call Rahul\").");
        m248u8.put("type", "OBJECT");
        JSONObject jSONObject29 = new JSONObject();
        JSONObject jSONObject30 = new JSONObject();
        jSONObject30.put("type", "STRING");
        jSONObject30.put("description", "Name of the contact to call as spoken by the user.");
        JSONObject m249v6 = AbstractC0087a.m249v(jSONObject29, "recipient_name", jSONObject30, "type", "STRING");
        m249v6.put("description", "\"voice\" for voice call or \"video\" for video call.");
        JSONObject m249v7 = AbstractC0087a.m249v(jSONObject29, "call_type", m249v6, "type", "INTEGER");
        m249v7.put("description", "Optional 1-based index (1 or 2) if dual WhatsApp is installed.");
        JSONObject m249v8 = AbstractC0087a.m249v(jSONObject29, "app_number", m249v7, "type", "BOOLEAN");
        m249v8.put("description", "True if user already confirmed calling.");
        jSONObject29.put("confirmed", m249v8);
        m248u8.put("properties", jSONObject29);
        JSONArray jSONArray6 = new JSONArray();
        jSONArray6.put("recipient_name");
        jSONArray6.put("call_type");
        m248u8.put("required", jSONArray6);
        JSONObject m250w9 = AbstractC0087a.m250w(m250w8, "parameters", m248u8, jSONArray2, m250w8);
        JSONObject m248u9 = AbstractC0087a.m248u(m250w9, "name", "call_contact", "description", "Places a standard phone call to a saved contact by spoken name, e.g. \"call mom\", \"call Rahul\", \"phone Dad\".");
        m248u9.put("type", "OBJECT");
        JSONObject jSONObject31 = new JSONObject();
        JSONObject jSONObject32 = new JSONObject();
        jSONObject32.put("type", "STRING");
        jSONObject32.put("description", "The contact's name as the user said it, e.g. \"mom\", \"Rahul\".");
        jSONObject31.put("contact_name", jSONObject32);
        m248u9.put("properties", jSONObject31);
        m248u9.put("required", new JSONArray().put("contact_name"));
        JSONObject m250w10 = AbstractC0087a.m250w(m250w9, "parameters", m248u9, jSONArray2, m250w9);
        JSONObject m248u10 = AbstractC0087a.m248u(m250w10, "name", "set_volume", "description", "Adjusts media volume on device. Supports relative commands ('increase', 'decrease') or exact level ('set').");
        m248u10.put("type", "OBJECT");
        JSONObject jSONObject33 = new JSONObject();
        JSONObject jSONObject34 = new JSONObject();
        jSONObject34.put("type", "STRING");
        jSONObject34.put("description", "Action to perform: 'increase', 'decrease', or 'set'.");
        JSONObject m249v9 = AbstractC0087a.m249v(jSONObject33, "action", jSONObject34, "type", "INTEGER");
        m249v9.put("description", "Target percentage level from 0 to 100 if specified.");
        jSONObject33.put("percentage", m249v9);
        m248u10.put("properties", jSONObject33);
        m248u10.put("required", new JSONArray().put("action"));
        JSONObject m250w11 = AbstractC0087a.m250w(m250w10, "parameters", m248u10, jSONArray2, m250w10);
        JSONObject m248u11 = AbstractC0087a.m248u(m250w11, "name", "set_brightness", "description", "Adjusts screen brightness on device. Supports relative commands ('increase', 'decrease') or exact level ('set').");
        m248u11.put("type", "OBJECT");
        JSONObject jSONObject35 = new JSONObject();
        JSONObject jSONObject36 = new JSONObject();
        jSONObject36.put("type", "STRING");
        jSONObject36.put("description", "Action to perform: 'increase', 'decrease', or 'set'.");
        JSONObject m249v10 = AbstractC0087a.m249v(jSONObject35, "action", jSONObject36, "type", "INTEGER");
        m249v10.put("description", "Target percentage level from 0 to 100 if specified.");
        jSONObject35.put("percentage", m249v10);
        m248u11.put("properties", jSONObject35);
        m248u11.put("required", new JSONArray().put("action"));
        JSONObject m250w12 = AbstractC0087a.m250w(m250w11, "parameters", m248u11, jSONArray2, m250w11);
        JSONObject m248u12 = AbstractC0087a.m248u(m250w12, "name", "builtin_chrome_search", "description", "Performs invisible, background web research using JARVIS's built-in Chrome engine. Use whenever the user asks a question, topic, real-time factual query, news, weather, or live information that you don't know off-hand.");
        m248u12.put("type", "OBJECT");
        JSONObject jSONObject37 = new JSONObject();
        JSONObject jSONObject38 = new JSONObject();
        jSONObject38.put("type", "STRING");
        jSONObject38.put("description", "Search query or topic to look up on the web.");
        jSONObject37.put("query", jSONObject38);
        m248u12.put("properties", jSONObject37);
        m248u12.put("required", new JSONArray().put("query"));
        JSONObject m250w13 = AbstractC0087a.m250w(m250w12, "parameters", m248u12, jSONArray2, m250w12);
        JSONObject m248u13 = AbstractC0087a.m248u(m250w13, "name", "go_to_background", "description", "Sends JARVIS to the background, minimizes the app to the home screen, and enters standby wake-word listening. Use immediately whenever user says 'go to background', 'go background', 'minimize', 'close', 'background me jao', 'go to home screen', 'go to sleep', or 'enter standby'.");
        m248u13.put("type", "OBJECT");
        m248u13.put("properties", new JSONObject());
        JSONObject m250w14 = AbstractC0087a.m250w(m250w13, "parameters", m248u13, jSONArray2, m250w13);
        JSONObject m248u14 = AbstractC0087a.m248u(m250w14, "name", "set_flashlight", "description", "Turns the phone's torch or flashlight on or off. ALWAYS call this tool unconditionally whenever the user commands to turn on, enable, turn off, or disable the torch/flashlight (e.g. \"turn on flash lite\", \"turn on flashlight\", \"turn off flashlight\", \"torch on\", \"torch off\", \"torch chalu karo\", \"torch band karo\"). NEVER claim it is already on or off without calling this tool.");
        m248u14.put("type", "OBJECT");
        JSONObject jSONObject39 = new JSONObject();
        JSONObject jSONObject40 = new JSONObject();
        jSONObject40.put("type", "BOOLEAN");
        jSONObject40.put("description", "True to turn on the torch/flashlight, false to turn it off.");
        jSONObject39.put("enabled", jSONObject40);
        m248u14.put("properties", jSONObject39);
        m248u14.put("required", new JSONArray().put("enabled"));
        JSONObject m250w15 = AbstractC0087a.m250w(m250w14, "parameters", m248u14, jSONArray2, m250w14);
        JSONObject m248u15 = AbstractC0087a.m248u(m250w15, "name", "click_ui_element", "description", "Clicks or toggles a specific UI button, switch, link, icon, tab, or element. Prefer a unique current element_id or target_name. When Screen Share is active, normalized coordinates x/y (0-1000) may be used for a clearly visible unlabeled target; the tool checks the hit target and returns whether a screen change was verified. Never treat a dispatched gesture alone as proof of success.");
        m248u15.put("type", "OBJECT");
        JSONObject jSONObject41 = new JSONObject();
        JSONObject jSONObject42 = new JSONObject();
        jSONObject42.put("type", "STRING");
        jSONObject42.put("description", "Label, text, icon name, or description of the UI element to click (e.g., 'Generate', 'Arrow', 'Video', 'Search', 'Install').");
        JSONObject m249v11 = AbstractC0087a.m249v(jSONObject41, "target_name", jSONObject42, "type", "INTEGER");
        m249v11.put("description", "Normalized X coordinate (0-1000) of the visual center of the element on screen.");
        JSONObject m249v12 = AbstractC0087a.m249v(jSONObject41, "x", m249v11, "type", "INTEGER");
        m249v12.put("description", "Normalized Y coordinate (0-1000) of the visual center of the element on screen.");
        JSONObject m249v13 = AbstractC0087a.m249v(jSONObject41, "y", m249v12, "type", "INTEGER");
        m249v13.put("description", "Optional 1-based element ID if known from current screen state summary.");
        JSONObject m249v14 = AbstractC0087a.m249v(jSONObject41, "element_id", m249v13, "type", "BOOLEAN");
        m249v14.put("description", "True if flipping a toggle switch or checkbox.");
        JSONObject m249v15 = AbstractC0087a.m249v(jSONObject41, "is_toggle", m249v14, "type", "STRING");
        m249v15.put("description", "Additional visual context.");
        jSONObject41.put("description", m249v15);
        m248u15.put("properties", jSONObject41);
        m248u15.put("required", new JSONArray().put("target_name"));
        JSONObject m250w16 = AbstractC0087a.m250w(m250w15, "parameters", m248u15, jSONArray2, m250w15);
        JSONObject m248u16 = AbstractC0087a.m248u(m250w16, "name", "type_text", "description", "Types text into a grounded input field. The result is successful only when the text is read back from the target; a clipboard paste or dispatched gesture alone is not proof. For Google Flow, use the named prompt field or, only with a confirmed live Screen Share frame, current normalized x/y coordinates of the visible prompt box. Never report text entered unless success=true and verified=true.");
        m248u16.put("type", "OBJECT");
        JSONObject jSONObject43 = new JSONObject();
        JSONObject jSONObject44 = new JSONObject();
        jSONObject44.put("type", "STRING");
        jSONObject44.put("description", "The exact text query or prompt to type.");
        JSONObject m249v16 = AbstractC0087a.m249v(jSONObject43, "text", jSONObject44, "type", "INTEGER");
        m249v16.put("description", "Normalized X coordinate (0-1000) of the text box center on screen.");
        JSONObject m249v17 = AbstractC0087a.m249v(jSONObject43, "x", m249v16, "type", "INTEGER");
        m249v17.put("description", "Normalized Y coordinate (0-1000) of the text box center on screen.");
        JSONObject m249v18 = AbstractC0087a.m249v(jSONObject43, "y", m249v17, "type", "STRING");
        m249v18.put("description", "Optional name or hint of the input field (e.g., 'What do you want to create', 'Search').");
        JSONObject m249v19 = AbstractC0087a.m249v(jSONObject43, "target_input_name", m249v18, "type", "BOOLEAN");
        m249v19.put("description", "Whether to submit or press enter after typing.");
        jSONObject43.put("submit", m249v19);
        m248u16.put("properties", jSONObject43);
        m248u16.put("required", new JSONArray().put("text"));
        JSONObject m250w17 = AbstractC0087a.m250w(m250w16, "parameters", m248u16, jSONArray2, m250w16);
        JSONObject m248u17 = AbstractC0087a.m248u(m250w17, "name", "scroll_screen", "description", "Scrolls the active screen in a given direction to reveal elements that are offscreen. Supports gentle line-by-line scrolling for inspecting photos and lists.");
        m248u17.put("type", "OBJECT");
        JSONObject jSONObject45 = new JSONObject();
        JSONObject jSONObject46 = new JSONObject();
        jSONObject46.put("type", "STRING");
        jSONObject46.put("description", "Direction to scroll: 'down', 'up', 'left', or 'right'.");
        JSONObject m249v20 = AbstractC0087a.m249v(jSONObject45, "direction", jSONObject46, "type", "STRING");
        m249v20.put("description", "Optional scroll distance: 'small' (gentle line-by-line scroll, moves 1-2 rows at a time with zero fling, mandatory for browsing photos and documents), 'medium' (half screen), or 'large' (full page). Defaults to 'small'.");
        jSONObject45.put("distance", m249v20);
        m248u17.put("properties", jSONObject45);
        m248u17.put("required", new JSONArray().put("direction"));
        JSONObject m250w18 = AbstractC0087a.m250w(m250w17, "parameters", m248u17, jSONArray2, m250w17);
        JSONObject m248u18 = AbstractC0087a.m248u(m250w18, "name", "press_key", "description", "Executes system-level navigation gestures: 'back', 'home', or 'recents'.");
        m248u18.put("type", "OBJECT");
        JSONObject jSONObject47 = new JSONObject();
        JSONObject jSONObject48 = new JSONObject();
        jSONObject48.put("type", "STRING");
        jSONObject48.put("description", "The system action: 'back', 'home', or 'recents'.");
        jSONObject47.put("key", jSONObject48);
        m248u18.put("properties", jSONObject47);
        m248u18.put("required", new JSONArray().put("key"));
        JSONObject m250w19 = AbstractC0087a.m250w(m250w18, "parameters", m248u18, jSONArray2, m250w18);
        JSONObject m248u19 = AbstractC0087a.m248u(m250w19, "name", "task_completed", "description", "Call this tool only after the user's requested task is visibly confirmed complete. Do not call it right after typing into a search bar; when searching for a chat or file, first open the matching result and verify the resulting screen.");
        m248u19.put("type", "OBJECT");
        JSONObject jSONObject49 = new JSONObject();
        JSONObject jSONObject50 = new JSONObject();
        jSONObject50.put("type", "STRING");
        jSONObject50.put("description", "Brief summary of what was completed (e.g., 'Opened Bharat's chat on Telegram.').");
        jSONObject49.put("summary", jSONObject50);
        m248u19.put("properties", jSONObject49);
        m248u19.put("required", new JSONArray().put("summary"));
        JSONObject m250w20 = AbstractC0087a.m250w(m250w19, "parameters", m248u19, jSONArray2, m250w19);
        JSONObject m248u20 = AbstractC0087a.m248u(m250w20, "name", "inspect_screen", "description", "Reads the foreground app, screen title, and accessible UI elements (text, buttons, tabs). This tool returns accessibility text, not a visual image. Only claim live visual access when Screen Share is confirmed active and a recent captured frame has been received. Call when you need current accessible labels or element IDs before interacting, or when the user asks about screen content. Do not use for normal conversation.");
        m248u20.put("type", "OBJECT");
        m248u20.put("properties", new JSONObject());
        m250w20.put("parameters", m248u20);
        jSONArray2.put(m250w20);
        jSONObject9.put("functionDeclarations", jSONArray2);
        jSONObject2.put("tools", jSONArray.put(jSONObject9));
        jSONObject.put("setup", jSONObject2);
        String jSONObject51 = jSONObject.toString();
        AbstractC1547i.m3504d("toString(...)", jSONObject51);
        Log.d("GeminiLiveWebSocket", "Sending BidiSetup payload to Gemini Live with tools");
        ((C0607f) interfaceC0113A).m1390g(jSONObject51);
    }

    public String toString() {
        switch (this.f94b) {
            case 12:
                return "ContentInfoCompat{" + ((ContentInfo) this.f95c) + "}";
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public void m106u(int i, int i3) {
        ((AbstractC1582H) this.f95c).f5663a.m3556e(i, i3);
    }

    /* renamed from: v */
    public boolean mo107v(int i, int i3, Bundle bundle) {
        return false;
    }

    public /* synthetic */ C0031a(int i, boolean z2) {
        this.f94b = i;
    }

    public C0031a(int i) {
        this.f94b = i;
        switch (i) {
            case Platform.AIX /* 7 */:
                this.f95c = new LinkedHashSet();
                break;
            case 13:
                this.f95c = new C0620j(this);
                break;
            default:
                TimeUnit timeUnit = TimeUnit.MINUTES;
                AbstractC1547i.m3505e("timeUnit", timeUnit);
                this.f95c = new C0262n(C0225d.f810i, timeUnit);
                break;
        }
    }

    public C0031a(TextView textView) {
        this.f94b = 21;
        this.f95c = new C1138g(textView);
    }

    public C0031a(EditText editText) {
        this.f94b = 20;
        this.f95c = new C0197c(editText);
    }

    public C0031a(Context context) {
        this.f94b = 19;
        this.f95c = context.getApplicationContext();
    }

    public C0031a(ThreadFactoryC0169b threadFactoryC0169b) {
        this.f94b = 5;
        this.f95c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactoryC0169b);
    }

    public C0031a(ContentInfo contentInfo) {
        this.f94b = 12;
        contentInfo.getClass();
        this.f95c = AbstractC0174a.m407j(contentInfo);
    }

    public C0031a(ClipData clipData, int i) {
        this.f94b = 11;
        this.f95c = AbstractC0174a.m405h(clipData, i);
    }
}
