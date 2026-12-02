package p088Y1;

import java.util.Collection;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Y1.k */
/* loaded from: classes.dex */
public abstract class AbstractC0931k extends AbstractC0930j {
    /* renamed from: k0 */
    public static int m1935k0(Iterable iterable) {
        AbstractC1547i.m3505e("<this>", iterable);
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
