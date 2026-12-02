package p062Q2;

import java.util.concurrent.locks.ReentrantLock;

/* renamed from: Q2.c */
/* loaded from: classes.dex */
public final class C0681c extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        C0684f m1448b;
        while (true) {
            try {
                reentrantLock = C0684f.f2290h;
                reentrantLock.lock();
                try {
                    m1448b = AbstractC0680b.m1448b();
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused) {
            }
            if (m1448b == C0684f.f2294l) {
                C0684f.f2294l = null;
                return;
            } else {
                reentrantLock.unlock();
                if (m1448b != null) {
                    m1448b.mo632k();
                }
            }
        }
    }
}
