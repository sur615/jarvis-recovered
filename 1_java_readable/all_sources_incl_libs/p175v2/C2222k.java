package p175v2;

import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: v2.k */
/* loaded from: classes.dex */
public final class C2222k extends C2223l {

    /* renamed from: a */
    public final Throwable f7318a;

    public C2222k(Throwable th) {
        this.f7318a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2222k) {
            if (AbstractC1547i.m3501a(this.f7318a, ((C2222k) obj).f7318a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f7318a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p175v2.C2223l
    public final String toString() {
        return "Closed(" + this.f7318a + ')';
    }
}
