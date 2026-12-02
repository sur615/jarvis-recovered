package p167t2;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: t2.Y */
/* loaded from: classes.dex */
public final class C2124Y extends CancellationException {

    /* renamed from: b */
    public final transient C2139g0 f7026b;

    public C2124Y(String str, Throwable th, C2139g0 c2139g0) {
        super(str);
        this.f7026b = c2139g0;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C2124Y) {
                C2124Y c2124y = (C2124Y) obj;
                if (!AbstractC1547i.m3501a(c2124y.getMessage(), getMessage()) || !AbstractC1547i.m3501a(c2124y.f7026b, this.f7026b) || !AbstractC1547i.m3501a(c2124y.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        AbstractC1547i.m3502b(message);
        int hashCode = (this.f7026b.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f7026b;
    }
}
