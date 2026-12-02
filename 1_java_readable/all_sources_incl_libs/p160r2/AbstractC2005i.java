package p160r2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0407d;
import p088Y1.C0938r;
import p092a.AbstractC0979a;
import p133k2.InterfaceC1528l;

/* renamed from: r2.i */
/* loaded from: classes.dex */
public abstract class AbstractC2005i extends AbstractC2006j {
    /* renamed from: u0 */
    public static String m4231u0(InterfaceC2003g interfaceC2003g, String str, InterfaceC1528l interfaceC1528l, int i) {
        if ((i & 32) != 0) {
            interfaceC1528l = null;
        }
        AbstractC1547i.m3505e("<this>", interfaceC2003g);
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) GeminiConstants.RELEASE_API_KEY);
        int i3 = 0;
        for (Object obj : interfaceC2003g) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) str);
            }
            AbstractC0407d.m870d(sb, obj, interfaceC1528l);
        }
        sb.append((CharSequence) GeminiConstants.RELEASE_API_KEY);
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        return sb2;
    }

    /* renamed from: v0 */
    public static List m4232v0(InterfaceC2003g interfaceC2003g) {
        AbstractC1547i.m3505e("<this>", interfaceC2003g);
        Iterator it = interfaceC2003g.iterator();
        if (!it.hasNext()) {
            return C0938r.f3124b;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC0979a.m2020C(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
