package p018E1;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p085X1.C0908d;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0931k;
import p088Y1.AbstractC0942v;
import p092a.AbstractC0979a;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p163s2.EnumC2048i;

/* renamed from: E1.a */
/* loaded from: classes.dex */
public abstract class AbstractC0190a {

    /* renamed from: a */
    public static final Object f688a = AbstractC0942v.m1939v0(new C0908d("vercel", "vercel.com"), new C0908d("wersel", "vercel.com"), new C0908d("varsel", "vercel.com"), new C0908d("versal", "vercel.com"), new C0908d("vercell", "vercel.com"), new C0908d("21st", "21st.dev"), new C0908d("twenty first", "21st.dev"), new C0908d("twenty-first", "21st.dev"), new C0908d("21st dev", "21st.dev"), new C0908d("twenty first dev", "21st.dev"), new C0908d("github", "github.com"), new C0908d("git hub", "github.com"), new C0908d("git-hub", "github.com"), new C0908d("gethub", "github.com"), new C0908d("geethub", "github.com"), new C0908d("gitlab", "gitlab.com"), new C0908d("git lab", "gitlab.com"), new C0908d("stackoverflow", "stackoverflow.com"), new C0908d("stack overflow", "stackoverflow.com"), new C0908d("chatgpt", "chatgpt.com"), new C0908d("chat gpt", "chatgpt.com"), new C0908d("chad gpt", "chatgpt.com"), new C0908d("openai", "openai.com"), new C0908d("open ai", "openai.com"), new C0908d("anthropic", "anthropic.com"), new C0908d("claude", "claude.ai"), new C0908d("gemini", "gemini.google.com"), new C0908d("google flow", "labs.google/flow"), new C0908d("flow", "labs.google/flow"), new C0908d("flow google", "labs.google/flow"), new C0908d("googleflow", "labs.google/flow"), new C0908d("flow website", "labs.google/flow"), new C0908d("runway", "runwayml.com"), new C0908d("runwayml", "runwayml.com"), new C0908d("pika", "pika.art"), new C0908d("midjourney", "midjourney.com"), new C0908d("canva", "canva.com"), new C0908d("leonardo", "leonardo.ai"), new C0908d("elevenlabs", "elevenlabs.io"), new C0908d("suno", "suno.com"), new C0908d("luma", "lumalabs.ai"), new C0908d("kling", "klingai.com"), new C0908d("huggingface", "huggingface.co"), new C0908d("hugging face", "huggingface.co"), new C0908d("firebase", "firebase.google.com"), new C0908d("aws", "aws.amazon.com"), new C0908d("google", "google.com"), new C0908d("gmail", "mail.google.com"), new C0908d("g mail", "mail.google.com"), new C0908d("google mail", "mail.google.com"), new C0908d("google drive", "drive.google.com"), new C0908d("gdrive", "drive.google.com"), new C0908d("drive", "drive.google.com"), new C0908d("google maps", "maps.google.com"), new C0908d("maps", "maps.google.com"), new C0908d("youtube", "youtube.com"), new C0908d("you tube", "youtube.com"), new C0908d("u tube", "youtube.com"), new C0908d("utube", "youtube.com"), new C0908d("yt", "youtube.com"), new C0908d("twitter", "x.com"), new C0908d("twiter", "x.com"), new C0908d("x", "x.com"), new C0908d("facebook", "facebook.com"), new C0908d("face book", "facebook.com"), new C0908d("fb", "facebook.com"), new C0908d("instagram", "instagram.com"), new C0908d("insta gram", "instagram.com"), new C0908d("insta", "instagram.com"), new C0908d("linkedin", "linkedin.com"), new C0908d("link din", "linkedin.com"), new C0908d("linked in", "linkedin.com"), new C0908d("linkdin", "linkedin.com"), new C0908d("reddit", "reddit.com"), new C0908d("red it", "reddit.com"), new C0908d("pinterest", "pinterest.com"), new C0908d("pin terest", "pinterest.com"), new C0908d("snapchat", "snapchat.com"), new C0908d("snap", "snapchat.com"), new C0908d("telegram", "web.telegram.org"), new C0908d("discord", "discord.com"), new C0908d("whatsapp", "web.whatsapp.com"), new C0908d("netflix", "netflix.com"), new C0908d("net flix", "netflix.com"), new C0908d("spotify", "spotify.com"), new C0908d("spo ti fy", "spotify.com"), new C0908d("prime video", "primevideo.com"), new C0908d("amazon prime", "primevideo.com"), new C0908d("hotstar", "hotstar.com"), new C0908d("jiocinema", "jiocinema.com"), new C0908d("jio cinema", "jiocinema.com"), new C0908d("amazon", "amazon.in"), new C0908d("ama zon", "amazon.in"), new C0908d("flipkart", "flipkart.com"), new C0908d("flip kart", "flipkart.com"), new C0908d("myntra", "myntra.com"), new C0908d("meesho", "meesho.com"), new C0908d("swiggy", "swiggy.com"), new C0908d("zomato", "zomato.com"), new C0908d("blinkit", "blinkit.com"), new C0908d("zepto", "zepto.com"), new C0908d("cricbuzz", "cricbuzz.com"), new C0908d("wikipedia", "wikipedia.org"), new C0908d("wiki pedia", "wikipedia.org"), new C0908d("coursera", "coursera.org"), new C0908d("udemy", "udemy.com"));

    /* renamed from: a */
    public static ArrayList m436a(String str) {
        List list;
        int i;
        List list2;
        ArrayList arrayList;
        String m242o = AbstractC0087a.m242o("(?i)^(hey jarvis|hi jarvis|hello jarvis|ok jarvis|jarvis|service|please)?\\s*(open|launch|go to|browse|in chrome open|on google chrome open)\\s+", "compile(...)", str, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
        Pattern compile = Pattern.compile("(?i)\\s+(in chrome|in browser|on chrome|on browser|in multiple tabs|tabs|now|please)$");
        AbstractC1547i.m3504d("compile(...)", compile);
        String replaceAll = compile.matcher(m242o).replaceAll(GeminiConstants.RELEASE_API_KEY);
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        String obj = AbstractC2049j.m4303h1(replaceAll).toString();
        Pattern compile2 = Pattern.compile("\\s+");
        AbstractC1547i.m3504d("compile(...)", compile2);
        AbstractC1547i.m3505e("input", obj);
        int i3 = 0;
        AbstractC2049j.m4294Y0(0);
        Matcher matcher = compile2.matcher(obj);
        if (matcher.find()) {
            ArrayList arrayList2 = new ArrayList(10);
            int i4 = 0;
            do {
                i4 = AbstractC0087a.m235h(matcher, obj, i4, arrayList2);
            } while (matcher.find());
            AbstractC0087a.m223A(obj, i4, arrayList2);
            list = arrayList2;
        } else {
            list = AbstractC0979a.m2020C(obj.toString());
        }
        ArrayList arrayList3 = new ArrayList(AbstractC0931k.m1935k0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(AbstractC2049j.m4303h1((String) it.next()).toString());
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!AbstractC2049j.m4286Q0((String) next)) {
                arrayList4.add(next);
            }
        }
        EnumC2048i[] enumC2048iArr = EnumC2048i.f6873b;
        Pattern compile3 = Pattern.compile("^[a-zA-Z0-9-]+\\.(com|org|net|in|io|co|ai|edu|gov|app|dev|me)(/.*)?$", 66);
        AbstractC1547i.m3504d("compile(...)", compile3);
        if (arrayList4.isEmpty()) {
            i = 0;
        } else {
            Iterator it3 = arrayList4.iterator();
            i = 0;
            while (it3.hasNext()) {
                String str2 = (String) it3.next();
                AbstractC1547i.m3505e("input", str2);
                if (compile3.matcher(str2).matches() || m437b(str2)) {
                    i++;
                    if (i < 0) {
                        AbstractC0930j.m1933i0();
                        throw null;
                    }
                }
            }
        }
        if (i > 1) {
            arrayList = new ArrayList();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                Object next2 = it4.next();
                String str3 = (String) next2;
                if (str3.length() > 2 && !str3.equals("and") && !str3.equals("or") && !str3.equals("plus")) {
                    arrayList.add(next2);
                }
            }
        } else {
            Pattern compile4 = Pattern.compile("(?i)\\s+(?:and|&|or|plus)\\s+|,\\s*");
            AbstractC1547i.m3504d("compile(...)", compile4);
            AbstractC2049j.m4294Y0(0);
            Matcher matcher2 = compile4.matcher(obj);
            if (matcher2.find()) {
                ArrayList arrayList5 = new ArrayList(10);
                do {
                    i3 = AbstractC0087a.m235h(matcher2, obj, i3, arrayList5);
                } while (matcher2.find());
                AbstractC0087a.m223A(obj, i3, arrayList5);
                list2 = arrayList5;
            } else {
                list2 = AbstractC0979a.m2020C(obj.toString());
            }
            ArrayList arrayList6 = new ArrayList(AbstractC0931k.m1935k0(list2));
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList6.add(AbstractC2049j.m4303h1((String) it5.next()).toString());
            }
            arrayList = new ArrayList();
            Iterator it6 = arrayList6.iterator();
            while (it6.hasNext()) {
                Object next3 = it6.next();
                if (!AbstractC2049j.m4286Q0((String) next3)) {
                    arrayList.add(next3);
                }
            }
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            String m439d = m439d((String) it7.next());
            if (!arrayList7.contains(m439d)) {
                arrayList7.add(m439d);
            }
        }
        return arrayList7;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.util.Map] */
    /* renamed from: b */
    public static boolean m437b(String str) {
        AbstractC1547i.m3505e("target", str);
        String obj = AbstractC2049j.m4303h1(str).toString();
        Locale locale = Locale.ROOT;
        String m242o = AbstractC0087a.m242o("\\s+(website|site|web|in browser|in chrome)$", "compile(...)", AbstractC0087a.m242o("^(the\\s+)?(website|site|web)\\s+", "compile(...)", AbstractC0087a.m242o("^(https?://|www\\.)", "compile(...)", AbstractC0087a.m244q(locale, "ROOT", obj, locale, "toLowerCase(...)"), GeminiConstants.RELEASE_API_KEY, "replaceAll(...)"), GeminiConstants.RELEASE_API_KEY, "replaceAll(...)"), GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
        Pattern compile = Pattern.compile("\\.(com|org|net|in|io|co|ai|edu|gov|app|dev|me)$");
        AbstractC1547i.m3504d("compile(...)", compile);
        String replaceAll = compile.matcher(m242o).replaceAll(GeminiConstants.RELEASE_API_KEY);
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        String obj2 = AbstractC2049j.m4303h1(replaceAll).toString();
        ?? r22 = f688a;
        if (!r22.containsKey(obj2)) {
            String lowerCase = AbstractC2049j.m4303h1(str).toString().toLowerCase(locale);
            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
            if (!r22.containsKey(lowerCase)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static int m438c(String str, String str2) {
        int length = str.length() + 1;
        int[][] iArr = new int[length][];
        for (int i = 0; i < length; i++) {
            iArr[i] = new int[str2.length() + 1];
        }
        int length2 = str.length();
        if (length2 >= 0) {
            int i3 = 0;
            while (true) {
                iArr[i3][0] = i3;
                if (i3 == length2) {
                    break;
                }
                i3++;
            }
        }
        int length3 = str2.length();
        if (length3 >= 0) {
            int i4 = 0;
            while (true) {
                iArr[0][i4] = i4;
                if (i4 == length3) {
                    break;
                }
                i4++;
            }
        }
        int length4 = str.length();
        if (1 <= length4) {
            int i5 = 1;
            while (true) {
                int length5 = str2.length();
                if (1 <= length5) {
                    int i6 = 1;
                    while (true) {
                        int i7 = i5 - 1;
                        int i8 = i6 - 1;
                        int i9 = str.charAt(i7) == str2.charAt(i8) ? 0 : 1;
                        int[] iArr2 = iArr[i5];
                        iArr2[i6] = Math.min(Math.min(iArr[i7][i6] + 1, iArr2[i8] + 1), iArr[i7][i8] + i9);
                        if (i6 == length5) {
                            break;
                        }
                        i6++;
                    }
                }
                if (i5 == length4) {
                    break;
                }
                i5++;
            }
        }
        return iArr[str.length()][str2.length()];
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.util.Map] */
    /* renamed from: d */
    public static String m439d(String str) {
        AbstractC1547i.m3505e("raw", str);
        String obj = AbstractC2049j.m4303h1(str).toString();
        Locale locale = Locale.ROOT;
        String m242o = AbstractC0087a.m242o("[.,/\\s]+$", "compile(...)", AbstractC0087a.m242o("\\s+(website|site|web|in browser|in chrome)$", "compile(...)", AbstractC0087a.m242o("^(the\\s+)?(website|site|web)\\s+", "compile(...)", AbstractC0087a.m242o("^(https?://|www\\.)", "compile(...)", AbstractC2057r.m4311C0(AbstractC2057r.m4311C0(AbstractC0087a.m242o("\\bdot\\s+(com|org|net|in|io|co|ai|edu|gov|app|dev|me)\\b", "compile(...)", AbstractC0087a.m242o("\\s+dot\\s+", "compile(...)", AbstractC0087a.m244q(locale, "ROOT", obj, locale, "toLowerCase(...)"), ".", "replaceAll(...)"), ".$1", "replaceAll(...)"), "twenty first", "21st"), "twenty-first", "21st"), GeminiConstants.RELEASE_API_KEY, "replaceAll(...)"), GeminiConstants.RELEASE_API_KEY, "replaceAll(...)"), GeminiConstants.RELEASE_API_KEY, "replaceAll(...)"), GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
        Pattern compile = Pattern.compile("\\.(com|org|net|in|io|co|ai|edu|gov|app|dev|me)$");
        AbstractC1547i.m3504d("compile(...)", compile);
        String replaceAll = compile.matcher(m242o).replaceAll(GeminiConstants.RELEASE_API_KEY);
        AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
        String obj2 = AbstractC2049j.m4303h1(replaceAll).toString();
        ?? r22 = f688a;
        String str2 = (String) r22.get(m242o);
        if (str2 != null) {
            return "https://".concat(str2);
        }
        String str3 = (String) r22.get(obj2);
        if (str3 != null) {
            return "https://".concat(str3);
        }
        String str4 = null;
        int i = 2;
        for (Map.Entry entry : r22.entrySet()) {
            String str5 = (String) entry.getKey();
            String str6 = (String) entry.getValue();
            if (str5.length() >= 4 && (obj2.length() >= 4 || m242o.length() >= 4)) {
                int min = Math.min(m438c(obj2, str5), m438c(m242o, str5));
                if (min < i) {
                    str4 = str6;
                    i = min;
                }
            }
        }
        return str4 != null ? "https://".concat(str4) : AbstractC0087a.m224B("^[a-zA-Z0-9-]+\\.(com|org|net|in|io|co|ai|edu|gov|app|dev|me)(/.*)?$", "compile(...)", m242o) ? "https://".concat(m242o) : AbstractC0087a.m241n("https://", m242o, ".com");
    }
}
