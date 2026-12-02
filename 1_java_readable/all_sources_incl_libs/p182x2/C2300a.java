package p182x2;

import java.util.concurrent.CancellationException;
import p178w2.C2257j;

/* renamed from: x2.a */
/* loaded from: classes.dex */
public final class C2300a extends CancellationException {

    /* renamed from: b */
    public final transient C2257j f7686b;

    public C2300a(C2257j c2257j) {
        super("Flow was aborted, no more elements needed");
        this.f7686b = c2257j;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
