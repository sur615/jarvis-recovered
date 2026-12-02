package p167t2;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC1547i;
import p133k2.InterfaceC1528l;

/* renamed from: t2.l */
/* loaded from: classes.dex */
public final class C2148l {

    /* renamed from: a */
    public final Object f7060a;

    /* renamed from: b */
    public final C2134e f7061b;

    /* renamed from: c */
    public final InterfaceC1528l f7062c;

    /* renamed from: d */
    public final Object f7063d;

    /* renamed from: e */
    public final Throwable f7064e;

    public C2148l(Object obj, C2134e c2134e, InterfaceC1528l interfaceC1528l, Object obj2, Throwable th) {
        this.f7060a = obj;
        this.f7061b = c2134e;
        this.f7062c = interfaceC1528l;
        this.f7063d = obj2;
        this.f7064e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    /* renamed from: a */
    public static C2148l m4492a(C2148l c2148l, C2134e c2134e, CancellationException cancellationException, int i) {
        Object obj = c2148l.f7060a;
        if ((i & 2) != 0) {
            c2134e = c2148l.f7061b;
        }
        C2134e c2134e2 = c2134e;
        InterfaceC1528l interfaceC1528l = c2148l.f7062c;
        Object obj2 = c2148l.f7063d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = c2148l.f7064e;
        }
        c2148l.getClass();
        return new C2148l(obj, c2134e2, interfaceC1528l, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2148l)) {
            return false;
        }
        C2148l c2148l = (C2148l) obj;
        return AbstractC1547i.m3501a(this.f7060a, c2148l.f7060a) && AbstractC1547i.m3501a(this.f7061b, c2148l.f7061b) && AbstractC1547i.m3501a(this.f7062c, c2148l.f7062c) && AbstractC1547i.m3501a(this.f7063d, c2148l.f7063d) && AbstractC1547i.m3501a(this.f7064e, c2148l.f7064e);
    }

    public final int hashCode() {
        Object obj = this.f7060a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        C2134e c2134e = this.f7061b;
        int hashCode2 = (hashCode + (c2134e == null ? 0 : c2134e.hashCode())) * 31;
        InterfaceC1528l interfaceC1528l = this.f7062c;
        int hashCode3 = (hashCode2 + (interfaceC1528l == null ? 0 : interfaceC1528l.hashCode())) * 31;
        Object obj2 = this.f7063d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f7064e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f7060a + ", cancelHandler=" + this.f7061b + ", onCancellation=" + this.f7062c + ", idempotentResume=" + this.f7063d + ", cancelCause=" + this.f7064e + ')';
    }

    public /* synthetic */ C2148l(Object obj, C2134e c2134e, InterfaceC1528l interfaceC1528l, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : c2134e, (i & 4) != 0 ? null : interfaceC1528l, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }
}
