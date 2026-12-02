package p026G1;

import android.os.Looper;
import android.util.Log;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.net.URLEncoder;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import org.json.JSONArray;
import org.json.JSONObject;
import p004B.C0040j;
import p011C2.C0133t;
import p011C2.C0136w;
import p011C2.C0137x;
import p027G2.C0258j;
import p034I1.C0338g;
import p085X1.C0911g;
import p092a.AbstractC0979a;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p163s2.C2043d;
import p163s2.C2044e;
import p164t.AbstractC2059a;

/* renamed from: G1.e */
/* loaded from: classes.dex */
public abstract class AbstractC0244e {

    /* renamed from: a */
    public static final C0911g f877a = new C0911g(new C0241b(0));

    /* renamed from: b */
    public static final ExecutorService f878b = Executors.newCachedThreadPool();

    /* renamed from: a */
    public static C0243d m585a(String str) {
        String str2;
        String m2047j = AbstractC0979a.m2047j(str);
        if (AbstractC2049j.m4286Q0(m2047j)) {
            return null;
        }
        try {
            String str3 = "https://www.youtube.com/results?search_query=" + URLEncoder.encode(m2047j, "UTF-8") + "&gl=IN&hl=en";
            C0040j c0040j = new C0040j(3);
            c0040j.m136J(str3);
            c0040j.m154t("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
            c0040j.m154t("Accept-Language", "en-US,en;q=0.9,hi;q=0.8");
            c0040j.m154t("Cookie", "CONSENT=YES+1; PREF=tz=UTC");
            c0040j.m158x("GET", null);
            C0338g m139c = c0040j.m139c();
            C0133t c0133t = (C0133t) f877a.getValue();
            c0133t.getClass();
            C0136w m637e = new C0258j(c0133t, m139c, false).m637e();
            try {
                if (!m637e.m298b()) {
                    Log.e("YouTubeApiClient", "Direct web search failed: HTTP " + m637e.f574e);
                    return null;
                }
                C0137x c0137x = m637e.f577h;
                if (c0137x == null) {
                    return null;
                }
                String m302f = c0137x.m302f();
                Pattern compile = Pattern.compile("\"videoRenderer\"\\s*:\\s*\\{[^}]*\"videoId\"\\s*:\\s*\"([a-zA-Z0-9_-]{11})\"");
                AbstractC1547i.m3504d("compile(...)", compile);
                Matcher matcher = compile.matcher(m302f);
                AbstractC1547i.m3504d("matcher(...)", matcher);
                C2044e m2040c = AbstractC0979a.m2040c(matcher, 0, m302f);
                String str4 = m2040c != null ? (String) ((C2043d) m2040c.m4274a()).get(1) : null;
                if (str4 == null || AbstractC2049j.m4286Q0(str4)) {
                    Pattern compile2 = Pattern.compile("\"videoId\"\\s*:\\s*\"([a-zA-Z0-9_-]{11})\"");
                    AbstractC1547i.m3504d("compile(...)", compile2);
                    Matcher matcher2 = compile2.matcher(m302f);
                    AbstractC1547i.m3504d("matcher(...)", matcher2);
                    C2044e m2040c2 = AbstractC0979a.m2040c(matcher2, 0, m302f);
                    str4 = m2040c2 != null ? (String) ((C2043d) m2040c2.m4274a()).get(1) : null;
                }
                if (str4 == null || AbstractC2049j.m4286Q0(str4)) {
                    Pattern compile3 = Pattern.compile("watch\\?v=([a-zA-Z0-9_-]{11})");
                    AbstractC1547i.m3504d("compile(...)", compile3);
                    Matcher matcher3 = compile3.matcher(m302f);
                    AbstractC1547i.m3504d("matcher(...)", matcher3);
                    C2044e m2040c3 = AbstractC0979a.m2040c(matcher3, 0, m302f);
                    str4 = m2040c3 != null ? (String) ((C2043d) m2040c3.m4274a()).get(1) : null;
                }
                if (str4 != null && !AbstractC2049j.m4286Q0(str4)) {
                    Pattern compile4 = Pattern.compile("\"videoRenderer\"\\s*:\\s*\\{.*?\"title\"\\s*:\\s*\\{\\s*\"runs\"\\s*:\\s*\\[\\s*\\{\\s*\"text\"\\s*:\\s*\"([^\"]+)\"");
                    AbstractC1547i.m3504d("compile(...)", compile4);
                    Pattern compile5 = Pattern.compile("\"title\":\\{\"runs\":\\[\\{\"text\":\"([^\"]+)\"\\}");
                    AbstractC1547i.m3504d("compile(...)", compile5);
                    Matcher matcher4 = compile4.matcher(m302f);
                    AbstractC1547i.m3504d("matcher(...)", matcher4);
                    C2044e m2040c4 = AbstractC0979a.m2040c(matcher4, 0, m302f);
                    if (m2040c4 != null && (str2 = (String) ((C2043d) m2040c4.m4274a()).get(1)) != null) {
                        m2047j = str2;
                        String m4311C0 = AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(m2047j, "\\u0026", "&"), "&amp;", "&"), "&quot;", "\""), "&#39;", "'");
                        Log.i("YouTubeApiClient", "Direct search matched top video: " + str4 + " (" + m4311C0 + ")");
                        return new C0243d(str4, m4311C0, GeminiConstants.RELEASE_API_KEY);
                    }
                    Matcher matcher5 = compile5.matcher(m302f);
                    AbstractC1547i.m3504d("matcher(...)", matcher5);
                    C2044e m2040c5 = AbstractC0979a.m2040c(matcher5, 0, m302f);
                    if (m2040c5 != null) {
                        m2047j = (String) ((C2043d) m2040c5.m4274a()).get(1);
                    }
                    String m4311C02 = AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(m2047j, "\\u0026", "&"), "&amp;", "&"), "&quot;", "\""), "&#39;", "'");
                    Log.i("YouTubeApiClient", "Direct search matched top video: " + str4 + " (" + m4311C02 + ")");
                    return new C0243d(str4, m4311C02, GeminiConstants.RELEASE_API_KEY);
                }
                Log.w("YouTubeApiClient", "Could not extract videoId from YouTube search page");
                return null;
            } finally {
                m637e.close();
            }
        } catch (Exception e) {
            AbstractC2059a.m4320d("Direct search failed: ", e.getMessage(), "YouTubeApiClient", e);
            return null;
        }
    }

    /* renamed from: b */
    public static C0243d m586b(String str, String str2) {
        JSONArray optJSONArray;
        String str3;
        String str4;
        String optString;
        final String m2047j = AbstractC0979a.m2047j(str2);
        if (AbstractC2049j.m4286Q0(m2047j)) {
            m2047j = AbstractC2049j.m4303h1(str2).toString();
        }
        if (AbstractC2049j.m4286Q0(m2047j)) {
            return null;
        }
        if (!AbstractC2049j.m4286Q0(str)) {
            String str5 = "https://www.googleapis.com/youtube/v3/search?part=snippet&type=video&maxResults=1&q=" + URLEncoder.encode(m2047j, "UTF-8") + "&regionCode=IN&key=" + str;
            C0040j c0040j = new C0040j(3);
            c0040j.m136J(str5);
            c0040j.m158x("GET", null);
            C0338g m139c = c0040j.m139c();
            try {
                C0133t c0133t = (C0133t) f877a.getValue();
                c0133t.getClass();
                C0136w m637e = new C0258j(c0133t, m139c, false).m637e();
                try {
                    boolean m298b = m637e.m298b();
                    C0137x c0137x = m637e.f577h;
                    if (m298b) {
                        String m302f = c0137x != null ? c0137x.m302f() : null;
                        if (m302f != null && (optJSONArray = new JSONObject(m302f).optJSONArray("items")) != null && optJSONArray.length() > 0) {
                            JSONObject jSONObject = optJSONArray.getJSONObject(0);
                            JSONObject optJSONObject = jSONObject.optJSONObject("id");
                            String str6 = GeminiConstants.RELEASE_API_KEY;
                            if (optJSONObject == null || (str3 = optJSONObject.optString("videoId")) == null) {
                                str3 = GeminiConstants.RELEASE_API_KEY;
                            }
                            JSONObject optJSONObject2 = jSONObject.optJSONObject("snippet");
                            if (optJSONObject2 == null || (str4 = optJSONObject2.optString("title")) == null) {
                                str4 = m2047j;
                            }
                            if (optJSONObject2 != null && (optString = optJSONObject2.optString("channelTitle")) != null) {
                                str6 = optString;
                            }
                            if (!AbstractC2049j.m4286Q0(str3)) {
                                Log.d("YouTubeApiClient", "Found video via Data API: " + str3 + " (" + str4 + ")");
                                C0243d c0243d = new C0243d(str3, str4, str6);
                                m637e.close();
                                return c0243d;
                            }
                        }
                    } else {
                        String m302f2 = c0137x != null ? c0137x.m302f() : "(no body)";
                        Log.w("YouTubeApiClient", "API search failed (HTTP " + m637e.f574e + "), falling back to direct search. Error: " + m302f2);
                    }
                    m637e.close();
                } catch (Throwable th) {
                    m637e.close();
                    throw th;
                }
            } catch (Exception e) {
                Log.w("YouTubeApiClient", "API request exception: " + e.getMessage() + ", falling back to direct search");
            }
        }
        if (!AbstractC1547i.m3501a(Looper.myLooper(), Looper.getMainLooper())) {
            return m585a(m2047j);
        }
        try {
            return (C0243d) f878b.submit(new Callable() { // from class: G1.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C0911g c0911g = AbstractC0244e.f877a;
                    return AbstractC0244e.m585a(m2047j);
                }
            }).get(8L, TimeUnit.SECONDS);
        } catch (Exception e3) {
            AbstractC2059a.m4319c("Background worker searchTopVideoDirect failed: ", e3.getMessage(), "YouTubeApiClient");
            return null;
        }
    }
}
