package p088Y1;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC1547i;
import p006B1.C0044a;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p089Z.C0958p;
import p092a.AbstractC0979a;

/* renamed from: Y1.h */
/* loaded from: classes.dex */
public abstract class AbstractC0928h extends AbstractC0730a {
    /* renamed from: U */
    public static List m1899U(Object[] objArr) {
        AbstractC1547i.m3505e("<this>", objArr);
        List asList = Arrays.asList(objArr);
        AbstractC1547i.m3504d("asList(...)", asList);
        return asList;
    }

    /* renamed from: V */
    public static void m1900V(int i, int i3, int i4, byte[] bArr, byte[] bArr2) {
        AbstractC1547i.m3505e("<this>", bArr);
        AbstractC1547i.m3505e("destination", bArr2);
        System.arraycopy(bArr, i3, bArr2, i, i4 - i3);
    }

    /* renamed from: W */
    public static void m1901W(Object[] objArr, Object[] objArr2, int i, int i3, int i4) {
        AbstractC1547i.m3505e("<this>", objArr);
        AbstractC1547i.m3505e("destination", objArr2);
        System.arraycopy(objArr, i3, objArr2, i, i4 - i3);
    }

    /* renamed from: X */
    public static byte[] m1902X(int i, int i3, byte[] bArr) {
        AbstractC1547i.m3505e("<this>", bArr);
        AbstractC0730a.m1587o(i3, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i3);
        AbstractC1547i.m3504d("copyOfRange(...)", copyOfRange);
        return copyOfRange;
    }

    /* renamed from: Y */
    public static void m1903Y(Object[] objArr, C0958p c0958p, int i, int i3) {
        AbstractC1547i.m3505e("<this>", objArr);
        Arrays.fill(objArr, i, i3, c0958p);
    }

    /* renamed from: a0 */
    public static ArrayList m1905a0(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: b0 */
    public static String m1906b0(byte[] bArr, C0044a c0044a) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) GeminiConstants.RELEASE_API_KEY);
        int i = 0;
        for (byte b3 : bArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) GeminiConstants.RELEASE_API_KEY);
            }
            sb.append((CharSequence) c0044a.invoke(Byte.valueOf(b3)));
        }
        sb.append((CharSequence) GeminiConstants.RELEASE_API_KEY);
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        return sb2;
    }

    /* renamed from: c0 */
    public static List m1907c0(Object[] objArr) {
        AbstractC1547i.m3505e("<this>", objArr);
        int length = objArr.length;
        return length != 0 ? length != 1 ? new ArrayList(new C0926f(objArr, false)) : AbstractC0979a.m2020C(objArr[0]) : C0938r.f3124b;
    }

    /* renamed from: d0 */
    public static Set m1908d0(Object[] objArr) {
        AbstractC1547i.m3505e("<this>", objArr);
        int length = objArr.length;
        if (length == 0) {
            return C0940t.f3126b;
        }
        if (length == 1) {
            return AbstractC0415l.m933E0(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC0942v.m1938u0(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }
}
