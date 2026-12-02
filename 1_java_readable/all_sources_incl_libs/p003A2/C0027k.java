package p003A2;

import p167t2.AbstractC2168v;

/* renamed from: A2.k */
/* loaded from: classes.dex */
public final class C0027k extends AbstractRunnableC0025i {

    /* renamed from: d */
    public final Runnable f79d;

    public C0027k(Runnable runnable, long j, C0026j c0026j) {
        super(j, c0026j);
        this.f79d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f79d.run();
        } finally {
            this.f77c.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f79d;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC2168v.m4508k(runnable));
        sb.append(", ");
        sb.append(this.f76b);
        sb.append(", ");
        sb.append(this.f77c);
        sb.append(']');
        return sb.toString();
    }
}
