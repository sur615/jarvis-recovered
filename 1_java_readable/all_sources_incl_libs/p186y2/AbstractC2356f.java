package p186y2;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.C0936p;
import p160r2.AbstractC2005i;
import p160r2.C1997a;
import p171u2.C2202b;

/* renamed from: y2.f */
/* loaded from: classes.dex */
public abstract class AbstractC2356f {

    /* renamed from: a */
    public static final List f7789a;

    static {
        try {
            Iterator it = Arrays.asList(new C2202b()).iterator();
            AbstractC1547i.m3505e("<this>", it);
            f7789a = AbstractC2005i.m4232v0(new C1997a(new C0936p(1, it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
