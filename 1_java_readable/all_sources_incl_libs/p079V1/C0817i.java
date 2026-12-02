package p079V1;

import android.util.Log;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p010C1.AbstractC0087a;
import p026G1.C0241b;
import p030H1.C0279A;
import p085X1.C0911g;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;

/* renamed from: V1.i */
/* loaded from: classes.dex */
public final class C0817i {

    /* renamed from: a */
    public static final C0911g f2646a = new C0911g(new C0241b(13));

    /* renamed from: a */
    public static final ArrayList m1717a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            Matcher matcher = Pattern.compile("<a class=\"result__snippet\"[^>]*>(.*?)</a>", 32).matcher(str);
            int i = 0;
            while (matcher.find() && i < 4) {
                String group = matcher.group(1);
                if (group == null) {
                    group = GeminiConstants.RELEASE_API_KEY;
                }
                String obj = AbstractC2049j.m4303h1(m1720d(group)).toString();
                if (obj.length() > 20) {
                    i++;
                    arrayList.add(i + ". " + obj);
                }
            }
        } catch (Exception e) {
            Log.e("BuiltInChromeEngine", "Error parsing DDG HTML", e);
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final ArrayList m1718b(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            Matcher matcher = Pattern.compile("<div[^>]*class=\"[^\"]*VwiC3b[^\"]*\"[^>]*>(.*?)</div>", 32).matcher(str);
            int i = 0;
            while (matcher.find() && i < 4) {
                String group = matcher.group(1);
                if (group == null) {
                    group = GeminiConstants.RELEASE_API_KEY;
                }
                String obj = AbstractC2049j.m4303h1(m1720d(group)).toString();
                if (obj.length() > 20) {
                    i++;
                    arrayList.add(i + ". " + obj);
                }
            }
        } catch (Exception e) {
            Log.e("BuiltInChromeEngine", "Error parsing Google HTML", e);
        }
        return arrayList;
    }

    /* renamed from: c */
    public static Object m1719c(String str, C0279A c0279a) {
        return AbstractC2168v.m4522y(AbstractC2103C.f7001b, new C0816h(str, null), c0279a);
    }

    /* renamed from: d */
    public static String m1720d(String str) {
        return AbstractC0087a.m242o("\\s+", "compile(...)", AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC0087a.m242o("<[^>]*>", "compile(...)", str, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)"), "&amp;", "&"), "&lt;", "<"), "&gt;", ">"), "&quot;", "\""), "&#39;", "'"), "&nbsp;", " "), " ", "replaceAll(...)");
    }
}
