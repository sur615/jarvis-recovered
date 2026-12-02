package p085X1;

import java.io.Serializable;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: X1.e */
/* loaded from: classes.dex */
public final class C0909e implements Serializable {

    /* renamed from: b */
    public final Throwable f3061b;

    public C0909e(Throwable th) {
        AbstractC1547i.m3505e("exception", th);
        this.f3061b = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0909e) {
            if (AbstractC1547i.m3501a(this.f3061b, ((C0909e) obj).f3061b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3061b.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f3061b + ')';
    }
}
