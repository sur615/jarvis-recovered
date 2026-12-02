package p088Y1;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Y1.o */
/* loaded from: classes.dex */
public abstract class AbstractC0935o extends AbstractC0934n {
    /* renamed from: l0 */
    public static void m1936l0(Collection collection, Iterable iterable) {
        AbstractC1547i.m3505e("<this>", collection);
        AbstractC1547i.m3505e("elements", iterable);
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    /* renamed from: m0 */
    public static void m1937m0(Collection collection, Object[] objArr) {
        AbstractC1547i.m3505e("<this>", collection);
        AbstractC1547i.m3505e("elements", objArr);
        collection.addAll(AbstractC0928h.m1899U(objArr));
    }
}
