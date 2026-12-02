package p088Y1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0407d;
import p085X1.C0908d;

/* renamed from: Y1.v */
/* loaded from: classes.dex */
public abstract class AbstractC0942v extends AbstractC0407d {
    /* renamed from: u0 */
    public static int m1938u0(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: v0 */
    public static Map m1939v0(C0908d... c0908dArr) {
        if (c0908dArr.length <= 0) {
            return C0939s.f3125b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m1938u0(c0908dArr.length));
        for (C0908d c0908d : c0908dArr) {
            linkedHashMap.put(c0908d.f3059b, c0908d.f3060c);
        }
        return linkedHashMap;
    }

    /* renamed from: w0 */
    public static Map m1940w0(ArrayList arrayList) {
        C0939s c0939s = C0939s.f3125b;
        int size = arrayList.size();
        if (size == 0) {
            return c0939s;
        }
        if (size == 1) {
            C0908d c0908d = (C0908d) arrayList.get(0);
            AbstractC1547i.m3505e("pair", c0908d);
            Map singletonMap = Collections.singletonMap(c0908d.f3059b, c0908d.f3060c);
            AbstractC1547i.m3504d("singletonMap(...)", singletonMap);
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m1938u0(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0908d c0908d2 = (C0908d) it.next();
            linkedHashMap.put(c0908d2.f3059b, c0908d2.f3060c);
        }
        return linkedHashMap;
    }

    /* renamed from: x0 */
    public static final Map m1941x0(LinkedHashMap linkedHashMap) {
        AbstractC1547i.m3505e("<this>", linkedHashMap);
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        AbstractC1547i.m3504d("with(...)", singletonMap);
        return singletonMap;
    }
}
