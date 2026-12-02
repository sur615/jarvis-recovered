package p062Q2;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Q2.t */
/* loaded from: classes.dex */
public abstract class AbstractC0698t {

    /* renamed from: a */
    public static final C0697s f2337a = new C0697s(new byte[0], 0, 0, false, false);

    /* renamed from: b */
    public static final int f2338b;

    /* renamed from: c */
    public static final AtomicReference[] f2339c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f2338b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i = 0; i < highestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        f2339c = atomicReferenceArr;
    }

    /* renamed from: a */
    public static final void m1530a(C0697s c0697s) {
        AbstractC1547i.m3505e("segment", c0697s);
        if (c0697s.f2335f != null || c0697s.f2336g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (c0697s.f2333d) {
            return;
        }
        AtomicReference atomicReference = f2339c[(int) (Thread.currentThread().getId() & (f2338b - 1))];
        C0697s c0697s2 = f2337a;
        C0697s c0697s3 = (C0697s) atomicReference.getAndSet(c0697s2);
        if (c0697s3 == c0697s2) {
            return;
        }
        int i = c0697s3 != null ? c0697s3.f2332c : 0;
        if (i >= 65536) {
            atomicReference.set(c0697s3);
            return;
        }
        c0697s.f2335f = c0697s3;
        c0697s.f2331b = 0;
        c0697s.f2332c = i + 8192;
        atomicReference.set(c0697s);
    }

    /* renamed from: b */
    public static final C0697s m1531b() {
        AtomicReference atomicReference = f2339c[(int) (Thread.currentThread().getId() & (f2338b - 1))];
        C0697s c0697s = f2337a;
        C0697s c0697s2 = (C0697s) atomicReference.getAndSet(c0697s);
        if (c0697s2 == c0697s) {
            return new C0697s();
        }
        if (c0697s2 == null) {
            atomicReference.set(null);
            return new C0697s();
        }
        atomicReference.set(c0697s2.f2335f);
        c0697s2.f2335f = null;
        c0697s2.f2332c = 0;
        return c0697s2;
    }
}
