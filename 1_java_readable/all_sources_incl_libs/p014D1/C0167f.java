package p014D1;

import android.database.Cursor;
import android.provider.ContactsContract;
import android.util.Log;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0039i;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p085X1.C0908d;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0931k;
import p088Y1.AbstractC0942v;
import p092a.AbstractC0979a;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p164t.AbstractC2059a;

/* renamed from: D1.f */
/* loaded from: classes.dex */
public final class C0167f {

    /* renamed from: b */
    public static final Object f635b = AbstractC0942v.m1939v0(new C0908d("mom", AbstractC0930j.m1931g0("mom", "mother", "mummy", "maa", "ammi")), new C0908d("dad", AbstractC0930j.m1931g0("dad", "father", "papa", "daddy", "abbu")), new C0908d("bro", AbstractC0930j.m1931g0("brother", "bro", "bhai")), new C0908d("sis", AbstractC0930j.m1931g0("sister", "sis", "didi")), new C0908d("wife", AbstractC0930j.m1931g0("wife", "biwi", "darling")), new C0908d("husband", AbstractC0930j.m1931g0("husband", "hubby")));

    /* renamed from: a */
    public final JarvisApp f636a;

    public C0167f(JarvisApp jarvisApp) {
        this.f636a = jarvisApp;
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x007e, code lost:
    
        if (r14 == null) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x015f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC0979a m361a(String str) {
        int i;
        String str2;
        Iterator it;
        float length;
        boolean z2;
        Throwable th;
        String string;
        String str3;
        int i3;
        String str4;
        String string2;
        String string3;
        AbstractC1547i.m3505e("query", str);
        JarvisApp jarvisApp = this.f636a;
        if (AbstractC0415l.m966h(jarvisApp, "android.permission.READ_CONTACTS") != 0) {
            Log.w("ContactResolver", "Cannot resolve contacts: READ_CONTACTS permission not granted");
            return C0165d.f633g;
        }
        String obj = AbstractC2049j.m4303h1(str).toString();
        Locale locale = Locale.ROOT;
        String m244q = AbstractC0087a.m244q(locale, "ROOT", obj, locale, "toLowerCase(...)");
        boolean m4286Q0 = AbstractC2049j.m4286Q0(m244q);
        C0164c c0164c = C0164c.f632g;
        if (m4286Q0) {
            return c0164c;
        }
        ArrayList arrayList = new ArrayList();
        ?? r8 = "contact_id";
        try {
            try {
                Cursor query = jarvisApp.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"contact_id", "display_name", "data1", "lookup"}, null, null, "display_name ASC");
                try {
                    if (query != null) {
                        try {
                            int columnIndex = query.getColumnIndex("contact_id");
                            int columnIndex2 = query.getColumnIndex("display_name");
                            int columnIndex3 = query.getColumnIndex("data1");
                            int columnIndex4 = query.getColumnIndex("lookup");
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            while (query.moveToNext()) {
                                if (columnIndex >= 0) {
                                    try {
                                        string = query.getString(columnIndex);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r8 = 1;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            AbstractC0730a.m1584l(query, th);
                                            throw th3;
                                        }
                                    }
                                }
                                string = GeminiConstants.RELEASE_API_KEY;
                                if (columnIndex2 < 0 || (str3 = query.getString(columnIndex2)) == null) {
                                    str3 = GeminiConstants.RELEASE_API_KEY;
                                }
                                String str5 = (columnIndex3 < 0 || (string3 = query.getString(columnIndex3)) == null) ? GeminiConstants.RELEASE_API_KEY : string3;
                                if (columnIndex4 < 0 || (string2 = query.getString(columnIndex4)) == null) {
                                    i3 = columnIndex;
                                    str4 = GeminiConstants.RELEASE_API_KEY;
                                } else {
                                    i3 = columnIndex;
                                    str4 = string2;
                                }
                                int i4 = columnIndex2;
                                Pattern compile = Pattern.compile("[^0-9]");
                                int i5 = columnIndex3;
                                AbstractC1547i.m3504d("compile(...)", compile);
                                String replaceAll = compile.matcher(str5).replaceAll(GeminiConstants.RELEASE_API_KEY);
                                AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
                                if (replaceAll.length() == 10) {
                                    replaceAll = "91" + replaceAll;
                                } else if (replaceAll.length() == 11 && AbstractC2057r.m4312D0(replaceAll, "0", false)) {
                                    z2 = true;
                                    String substring = replaceAll.substring(1);
                                    AbstractC1547i.m3504d("substring(...)", substring);
                                    replaceAll = "91" + substring;
                                    if (AbstractC2049j.m4286Q0(str3)) {
                                        try {
                                            if (!AbstractC2049j.m4286Q0(replaceAll) && !linkedHashSet.contains(replaceAll)) {
                                                linkedHashSet.add(replaceAll);
                                                arrayList.add(new C0162a(string, str3, replaceAll, str4));
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            th = th;
                                            r8 = z2;
                                            throw th;
                                        }
                                    }
                                    columnIndex = i3;
                                    columnIndex3 = i5;
                                    columnIndex2 = i4;
                                }
                                z2 = true;
                                if (AbstractC2049j.m4286Q0(str3)) {
                                }
                                columnIndex = i3;
                                columnIndex3 = i5;
                                columnIndex2 = i4;
                            }
                            i = 1;
                            AbstractC0730a.m1584l(query, null);
                        } catch (Throwable th5) {
                            th = th5;
                            z2 = true;
                        }
                    } else {
                        i = 1;
                    }
                } catch (Exception e) {
                    e = e;
                    AbstractC2059a.m4320d("Error querying contacts: ", e.getMessage(), "ContactResolver", e);
                    i = r8;
                    if (!arrayList.isEmpty()) {
                    }
                }
            } catch (Exception e3) {
                e = e3;
                r8 = 1;
            }
        } catch (Exception e4) {
            e = e4;
            r8 = 1;
        }
        if (!arrayList.isEmpty()) {
            return c0164c;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            String str6 = ((C0162a) next).f628b;
            Locale locale2 = Locale.ROOT;
            if (AbstractC0087a.m244q(locale2, "ROOT", str6, locale2, "toLowerCase(...)").equals(m244q)) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.size() == i) {
            return new C0166e((C0162a) AbstractC0929i.m1918p0(arrayList2));
        }
        if (arrayList2.size() > i) {
            return new C0163b(arrayList2);
        }
        List list = (List) f635b.get(m244q);
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                String str7 = ((C0162a) next2).f628b;
                Locale locale3 = Locale.ROOT;
                String m244q2 = AbstractC0087a.m244q(locale3, "ROOT", str7, locale3, "toLowerCase(...)");
                if (!list.isEmpty()) {
                    Iterator it4 = list.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        if (AbstractC2049j.m4276G0(m244q2, (String) it4.next(), false)) {
                            arrayList3.add(next2);
                            break;
                        }
                    }
                }
            }
            if (arrayList3.size() == i) {
                return new C0166e((C0162a) AbstractC0929i.m1918p0(arrayList3));
            }
            if (arrayList3.size() > i) {
                return new C0163b(arrayList3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next3 = it5.next();
            String str8 = ((C0162a) next3).f628b;
            Locale locale4 = Locale.ROOT;
            List<String> m4297b1 = AbstractC2049j.m4297b1(AbstractC0087a.m244q(locale4, "ROOT", str8, locale4, "toLowerCase(...)"), new String[]{" ", ".", "_", "-"});
            if (!m4297b1.isEmpty()) {
                for (String str9 : m4297b1) {
                    if (AbstractC1547i.m3501a(str9, m244q) || AbstractC2057r.m4312D0(str9, m244q, false)) {
                        arrayList4.add(next3);
                        break;
                    }
                }
            }
        }
        if (arrayList4.size() == i) {
            return new C0166e((C0162a) AbstractC0929i.m1918p0(arrayList4));
        }
        if (arrayList4.size() > i) {
            return new C0163b(arrayList4);
        }
        ArrayList arrayList5 = new ArrayList(AbstractC0931k.m1935k0(arrayList));
        Iterator it6 = arrayList.iterator();
        int i6 = i;
        while (it6.hasNext()) {
            C0162a c0162a = (C0162a) it6.next();
            String str10 = c0162a.f628b;
            Locale locale5 = Locale.ROOT;
            String m244q3 = AbstractC0087a.m244q(locale5, "ROOT", str10, locale5, "toLowerCase(...)");
            String str11 = m244q.length() > m244q3.length() ? m244q : m244q3;
            if (m244q.length() <= m244q3.length()) {
                m244q3 = m244q;
            }
            if (str11.length() == 0) {
                length = 1.0f;
                str2 = m244q;
                it = it6;
            } else {
                int length2 = str11.length() + (i6 == true ? 1 : 0);
                int[] iArr = new int[length2];
                for (int i7 = 0; i7 < length2; i7++) {
                    iArr[i7] = i7;
                }
                int length3 = str11.length() + (i6 == true ? 1 : 0);
                int[] iArr2 = new int[length3];
                for (int i8 = 0; i8 < length3; i8++) {
                    iArr2[i8] = 0;
                }
                char c3 = 0;
                int length4 = m244q3.length();
                if (i6 <= length4) {
                    int i9 = i6 == true ? 1 : 0;
                    int i10 = i6;
                    while (true) {
                        int[] iArr3 = iArr2;
                        iArr2 = iArr;
                        iArr = iArr3;
                        iArr[c3] = i9;
                        int length5 = str11.length();
                        if (i10 <= length5) {
                            int i11 = i10;
                            while (true) {
                                int i12 = i11 - 1;
                                str2 = m244q;
                                it = it6;
                                iArr[i11] = Math.min(Math.min(iArr2[i11] + 1, iArr[i12] + 1), iArr2[i12] + (str11.charAt(i12) == m244q3.charAt(i9 + (-1)) ? 0 : 1));
                                if (i11 == length5) {
                                    break;
                                }
                                i11++;
                                m244q = str2;
                                it6 = it;
                            }
                        } else {
                            str2 = m244q;
                            it = it6;
                        }
                        if (i9 == length4) {
                            break;
                        }
                        i9++;
                        m244q = str2;
                        it6 = it;
                        i10 = 1;
                        c3 = 0;
                    }
                } else {
                    str2 = m244q;
                    it = it6;
                }
                length = (str11.length() - iArr[str11.length()]) / str11.length();
            }
            arrayList5.add(new C0908d(c0162a, Float.valueOf(length)));
            m244q = str2;
            it6 = it;
            i6 = 1;
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it7 = arrayList5.iterator();
        while (it7.hasNext()) {
            Object next4 = it7.next();
            if (((Number) ((C0908d) next4).f3060c).floatValue() >= 0.7d) {
                arrayList6.add(next4);
            }
        }
        List m1928z0 = AbstractC0929i.m1928z0(arrayList6, new C0039i(1));
        if (m1928z0.isEmpty()) {
            return c0164c;
        }
        if (m1928z0.size() == 1) {
            return new C0166e((C0162a) ((C0908d) AbstractC0929i.m1918p0(m1928z0)).f3059b);
        }
        float floatValue = ((Number) ((C0908d) AbstractC0929i.m1918p0(m1928z0)).f3060c).floatValue();
        C0908d c0908d = (C0908d) AbstractC0929i.m1920r0(m1928z0, 1);
        if (floatValue - (c0908d != null ? ((Number) c0908d.f3060c).floatValue() : 0.0f) > 0.15f) {
            return new C0166e((C0162a) ((C0908d) AbstractC0929i.m1918p0(m1928z0)).f3059b);
        }
        List m1909A0 = AbstractC0929i.m1909A0(m1928z0, 3);
        ArrayList arrayList7 = new ArrayList(AbstractC0931k.m1935k0(m1909A0));
        Iterator it8 = m1909A0.iterator();
        while (it8.hasNext()) {
            arrayList7.add((C0162a) ((C0908d) it8.next()).f3059b);
        }
        return new C0163b(arrayList7);
    }
}
