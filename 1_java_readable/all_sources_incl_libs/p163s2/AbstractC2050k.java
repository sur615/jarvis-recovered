package p163s2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0931k;

/* renamed from: s2.k */
/* loaded from: classes.dex */
public abstract class AbstractC2050k extends AbstractC0407d {
    /* renamed from: u0 */
    public static String m4305u0(String str) {
        int i;
        Comparable comparable;
        String str2;
        AbstractC1547i.m3505e("<this>", str);
        List m4289T0 = AbstractC2049j.m4289T0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m4289T0) {
            if (!AbstractC2049j.m4286Q0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC0931k.m1935k0(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            int length = str3.length();
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (!AbstractC0730a.m1558E(str3.charAt(i))) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                i = str3.length();
            }
            arrayList2.add(Integer.valueOf(i));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        m4289T0.size();
        int m1930f0 = AbstractC0930j.m1930f0(m4289T0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : m4289T0) {
            int i3 = i + 1;
            if (i < 0) {
                AbstractC0930j.m1934j0();
                throw null;
            }
            String str4 = (String) obj2;
            if ((i == 0 || i == m1930f0) && AbstractC2049j.m4286Q0(str4)) {
                str2 = null;
            } else {
                AbstractC1547i.m3505e("<this>", str4);
                if (intValue < 0) {
                    throw new IllegalArgumentException(AbstractC0087a.m238k(intValue, "Requested character count ", " is less than zero.").toString());
                }
                int length3 = str4.length();
                if (intValue <= length3) {
                    length3 = intValue;
                }
                str2 = str4.substring(length3);
                AbstractC1547i.m3504d("substring(...)", str2);
            }
            if (str2 != null) {
                arrayList3.add(str2);
            }
            i = i3;
        }
        StringBuilder sb = new StringBuilder(length2);
        AbstractC0929i.m1921s0(arrayList3, sb, "\n", GeminiConstants.RELEASE_API_KEY, GeminiConstants.RELEASE_API_KEY, -1, "...", null);
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        return sb2;
    }

    /* renamed from: v0 */
    public static String m4306v0(String str) {
        AbstractC1547i.m3505e("<this>", str);
        if (AbstractC2049j.m4286Q0("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List m4289T0 = AbstractC2049j.m4289T0(str);
        int length = str.length();
        m4289T0.size();
        int m1930f0 = AbstractC0930j.m1930f0(m4289T0);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : m4289T0) {
            int i3 = i + 1;
            String str2 = null;
            if (i < 0) {
                AbstractC0930j.m1934j0();
                throw null;
            }
            String str3 = (String) obj;
            if ((i != 0 && i != m1930f0) || !AbstractC2049j.m4286Q0(str3)) {
                int length2 = str3.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i4 = -1;
                        break;
                    }
                    if (!AbstractC0730a.m1558E(str3.charAt(i4))) {
                        break;
                    }
                    i4++;
                }
                if (i4 != -1 && AbstractC2057r.m4313E0(str3, "|", false, i4)) {
                    str2 = str3.substring("|".length() + i4);
                    AbstractC1547i.m3504d("substring(...)", str2);
                }
                if (str2 == null) {
                    str2 = str3;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i3;
        }
        StringBuilder sb = new StringBuilder(length);
        AbstractC0929i.m1921s0(arrayList, sb, "\n", GeminiConstants.RELEASE_API_KEY, GeminiConstants.RELEASE_API_KEY, -1, "...", null);
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        return sb2;
    }
}
