package p011C2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p015D2.AbstractC0170c;
import p163s2.AbstractC2049j;

/* renamed from: C2.p */
/* loaded from: classes.dex */
public final class C0129p {

    /* renamed from: j */
    public static final char[] f480j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public final String f481a;

    /* renamed from: b */
    public final String f482b;

    /* renamed from: c */
    public final String f483c;

    /* renamed from: d */
    public final String f484d;

    /* renamed from: e */
    public final int f485e;

    /* renamed from: f */
    public final ArrayList f486f;

    /* renamed from: g */
    public final String f487g;

    /* renamed from: h */
    public final String f488h;

    /* renamed from: i */
    public final boolean f489i;

    public C0129p(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        AbstractC1547i.m3505e("scheme", str);
        AbstractC1547i.m3505e("host", str4);
        this.f481a = str;
        this.f482b = str2;
        this.f483c = str3;
        this.f484d = str4;
        this.f485e = i;
        this.f486f = arrayList2;
        this.f487g = str5;
        this.f488h = str6;
        this.f489i = str.equals("https");
    }

    /* renamed from: a */
    public final String m284a() {
        if (this.f483c.length() == 0) {
            return GeminiConstants.RELEASE_API_KEY;
        }
        int length = this.f481a.length() + 3;
        String str = this.f488h;
        String substring = str.substring(AbstractC2049j.m4283N0(str, ':', length, false, 4) + 1, AbstractC2049j.m4283N0(str, '@', 0, false, 6));
        AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    /* renamed from: b */
    public final String m285b() {
        int length = this.f481a.length() + 3;
        String str = this.f488h;
        int m4283N0 = AbstractC2049j.m4283N0(str, '/', length, false, 4);
        String substring = str.substring(m4283N0, AbstractC0170c.m368e(m4283N0, str.length(), str, "?#"));
        AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    /* renamed from: c */
    public final ArrayList m286c() {
        int length = this.f481a.length() + 3;
        String str = this.f488h;
        int m4283N0 = AbstractC2049j.m4283N0(str, '/', length, false, 4);
        int m368e = AbstractC0170c.m368e(m4283N0, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (m4283N0 < m368e) {
            int i = m4283N0 + 1;
            int m369f = AbstractC0170c.m369f(str, '/', i, m368e);
            String substring = str.substring(i, m369f);
            AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
            arrayList.add(substring);
            m4283N0 = m369f;
        }
        return arrayList;
    }

    /* renamed from: d */
    public final String m287d() {
        if (this.f486f == null) {
            return null;
        }
        String str = this.f488h;
        int m4283N0 = AbstractC2049j.m4283N0(str, '?', 0, false, 6) + 1;
        String substring = str.substring(m4283N0, AbstractC0170c.m369f(str, '#', m4283N0, str.length()));
        AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    /* renamed from: e */
    public final String m288e() {
        if (this.f482b.length() == 0) {
            return GeminiConstants.RELEASE_API_KEY;
        }
        int length = this.f481a.length() + 3;
        String str = this.f488h;
        String substring = str.substring(length, AbstractC0170c.m368e(length, str.length(), str, ":@"));
        AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0129p) && AbstractC1547i.m3501a(((C0129p) obj).f488h, this.f488h);
    }

    /* renamed from: f */
    public final String m289f() {
        C0128o c0128o;
        try {
            c0128o = new C0128o();
            c0128o.m283c(this, "/...");
        } catch (IllegalArgumentException unused) {
            c0128o = null;
        }
        AbstractC1547i.m3502b(c0128o);
        c0128o.f473b = C0115b.m258b(GeminiConstants.RELEASE_API_KEY, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        c0128o.f474c = C0115b.m258b(GeminiConstants.RELEASE_API_KEY, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        return c0128o.m281a().f488h;
    }

    /* renamed from: g */
    public final URI m290g() {
        String substring;
        C0128o c0128o = new C0128o();
        String str = this.f481a;
        c0128o.f472a = str;
        c0128o.f473b = m288e();
        c0128o.f474c = m284a();
        c0128o.f475d = this.f484d;
        AbstractC1547i.m3505e("scheme", str);
        int i = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i3 = this.f485e;
        c0128o.f476e = i3 != i ? i3 : -1;
        ArrayList arrayList = c0128o.f477f;
        arrayList.clear();
        arrayList.addAll(m286c());
        String m287d = m287d();
        c0128o.f478g = m287d != null ? C0115b.m261f(C0115b.m258b(m287d, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
        if (this.f487g == null) {
            substring = null;
        } else {
            String str2 = this.f488h;
            substring = str2.substring(AbstractC2049j.m4283N0(str2, '#', 0, false, 6) + 1);
            AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", substring);
        }
        c0128o.f479h = substring;
        String str3 = c0128o.f475d;
        c0128o.f475d = str3 != null ? AbstractC0087a.m242o("[\"<>^`{|}]", "compile(...)", str3, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)") : null;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.set(i4, C0115b.m258b((String) arrayList.get(i4), 0, 0, "[]", true, true, false, false, 227));
        }
        ArrayList arrayList2 = c0128o.f478g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                String str4 = (String) arrayList2.get(i5);
                arrayList2.set(i5, str4 != null ? C0115b.m258b(str4, 0, 0, "\\^`{|}", true, true, true, false, 195) : null);
            }
        }
        String str5 = c0128o.f479h;
        c0128o.f479h = str5 != null ? C0115b.m258b(str5, 0, 0, " \"#<>\\^`{|}", true, true, false, true, 163) : null;
        String c0128o2 = c0128o.toString();
        try {
            return new URI(c0128o2);
        } catch (URISyntaxException e) {
            try {
                Pattern compile = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                AbstractC1547i.m3504d("compile(...)", compile);
                String replaceAll = compile.matcher(c0128o2).replaceAll(GeminiConstants.RELEASE_API_KEY);
                AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
                URI create = URI.create(replaceAll);
                AbstractC1547i.m3504d("{\n      // Unlikely edge…Unexpected!\n      }\n    }", create);
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.f488h.hashCode();
    }

    public final String toString() {
        return this.f488h;
    }
}
