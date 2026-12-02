package p164t;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p040K2.AbstractC0415l;

/* renamed from: t.h */
/* loaded from: classes.dex */
public abstract class AbstractFutureC2066h implements Future {

    /* renamed from: d */
    public static final boolean f6890d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e */
    public static final Logger f6891e = Logger.getLogger(AbstractFutureC2066h.class.getName());

    /* renamed from: f */
    public static final AbstractC0415l f6892f;

    /* renamed from: g */
    public static final Object f6893g;

    /* renamed from: a */
    public volatile Object f6894a;

    /* renamed from: b */
    public volatile C2062d f6895b;

    /* renamed from: c */
    public volatile C2065g f6896c;

    static {
        AbstractC0415l c2064f;
        try {
            c2064f = new C2063e(AtomicReferenceFieldUpdater.newUpdater(C2065g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C2065g.class, C2065g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC2066h.class, C2065g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC2066h.class, C2062d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC2066h.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c2064f = new C2064f();
        }
        f6892f = c2064f;
        if (th != null) {
            f6891e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f6893g = new Object();
    }

    /* renamed from: b */
    public static void m4324b(AbstractFutureC2066h abstractFutureC2066h) {
        C2065g c2065g;
        C2062d c2062d;
        do {
            c2065g = abstractFutureC2066h.f6896c;
        } while (!f6892f.mo1003f(abstractFutureC2066h, c2065g, C2065g.f6887c));
        while (c2065g != null) {
            Thread thread = c2065g.f6888a;
            if (thread != null) {
                c2065g.f6888a = null;
                LockSupport.unpark(thread);
            }
            c2065g = c2065g.f6889b;
        }
        do {
            c2062d = abstractFutureC2066h.f6895b;
        } while (!f6892f.mo1000d(abstractFutureC2066h, c2062d));
        C2062d c2062d2 = null;
        while (c2062d != null) {
            C2062d c2062d3 = c2062d.f6881a;
            c2062d.f6881a = c2062d2;
            c2062d2 = c2062d;
            c2062d = c2062d3;
        }
        while (c2062d2 != null) {
            c2062d2 = c2062d2.f6881a;
            try {
                throw null;
            } catch (RuntimeException e) {
                f6891e.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e);
            }
        }
    }

    /* renamed from: c */
    public static Object m4325c(Object obj) {
        if (obj instanceof C2060b) {
            CancellationException cancellationException = ((C2060b) obj).f6879a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof AbstractC2061c) {
            ((AbstractC2061c) obj).getClass();
            throw new ExecutionException((Throwable) null);
        }
        if (obj == f6893g) {
            return null;
        }
        return obj;
    }

    /* renamed from: d */
    public static Object m4326d(AbstractFutureC2066h abstractFutureC2066h) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = abstractFutureC2066h.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* renamed from: a */
    public final void m4327a(StringBuilder sb) {
        try {
            Object m4326d = m4326d(this);
            sb.append("SUCCESS, result=[");
            sb.append(m4326d == this ? "this future" : String.valueOf(m4326d));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        Object obj = this.f6894a;
        if (obj != null) {
            return false;
        }
        if (!f6892f.mo1001e(this, obj, f6890d ? new C2060b(z2, new CancellationException("Future.cancel() was called.")) : z2 ? C2060b.f6877b : C2060b.f6878c)) {
            return false;
        }
        m4324b(this);
        return true;
    }

    /* renamed from: e */
    public final void m4328e(C2065g c2065g) {
        c2065g.f6888a = null;
        while (true) {
            C2065g c2065g2 = this.f6896c;
            if (c2065g2 == C2065g.f6887c) {
                return;
            }
            C2065g c2065g3 = null;
            while (c2065g2 != null) {
                C2065g c2065g4 = c2065g2.f6889b;
                if (c2065g2.f6888a != null) {
                    c2065g3 = c2065g2;
                } else if (c2065g3 != null) {
                    c2065g3.f6889b = c2065g4;
                    if (c2065g3.f6888a == null) {
                        break;
                    }
                } else if (!f6892f.mo1003f(this, c2065g2, c2065g4)) {
                    break;
                }
                c2065g2 = c2065g4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f6894a;
        if (obj != null) {
            return m4325c(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C2065g c2065g = this.f6896c;
            C2065g c2065g2 = C2065g.f6887c;
            if (c2065g != c2065g2) {
                C2065g c2065g3 = new C2065g();
                do {
                    AbstractC0415l abstractC0415l = f6892f;
                    abstractC0415l.mo1006v0(c2065g3, c2065g);
                    if (abstractC0415l.mo1003f(this, c2065g, c2065g3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m4328e(c2065g3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f6894a;
                            if (obj2 != null) {
                                return m4325c(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m4328e(c2065g3);
                    } else {
                        c2065g = this.f6896c;
                    }
                } while (c2065g != c2065g2);
            }
            return m4325c(this.f6894a);
        }
        while (nanos > 0) {
            Object obj3 = this.f6894a;
            if (obj3 != null) {
                return m4325c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String abstractFutureC2066h = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String m4317a = AbstractC2059a.m4317a(str, " (plus ");
            long j3 = -nanos;
            long convert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
            long nanos2 = j3 - timeUnit.toNanos(convert);
            boolean z2 = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                String str2 = m4317a + convert + " " + lowerCase;
                if (z2) {
                    str2 = AbstractC2059a.m4317a(str2, ",");
                }
                m4317a = AbstractC2059a.m4317a(str2, " ");
            }
            if (z2) {
                m4317a = m4317a + nanos2 + " nanoseconds ";
            }
            str = AbstractC2059a.m4317a(m4317a, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC2059a.m4317a(str, " but future completed as timeout expired"));
        }
        throw new TimeoutException(AbstractC2059a.m4318b(str, " for ", abstractFutureC2066h));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f6894a instanceof C2060b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f6894a != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f6894a instanceof C2060b) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m4327a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                m4327a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f6894a;
            if (obj2 != null) {
                return m4325c(obj2);
            }
            C2065g c2065g = this.f6896c;
            C2065g c2065g2 = C2065g.f6887c;
            if (c2065g != c2065g2) {
                C2065g c2065g3 = new C2065g();
                do {
                    AbstractC0415l abstractC0415l = f6892f;
                    abstractC0415l.mo1006v0(c2065g3, c2065g);
                    if (abstractC0415l.mo1003f(this, c2065g, c2065g3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f6894a;
                            } else {
                                m4328e(c2065g3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return m4325c(obj);
                    }
                    c2065g = this.f6896c;
                } while (c2065g != c2065g2);
            }
            return m4325c(this.f6894a);
        }
        throw new InterruptedException();
    }
}
