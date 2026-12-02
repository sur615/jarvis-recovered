package androidx.lifecycle;

import android.os.Looper;
import android.util.Log;
import android.view.View;
import java.util.Iterator;
import java.util.Map;
import p010C1.AbstractC0087a;
import p106d0.C1360k;
import p106d0.DialogInterfaceOnCancelListenerC1362m;
import p145o.C1893a;
import p149p.C1916b;
import p149p.C1918d;
import p149p.C1920f;

/* renamed from: androidx.lifecycle.D */
/* loaded from: classes.dex */
public abstract class AbstractC1003D {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    private boolean mChangingActiveState;
    private volatile Object mData;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;
    final Object mDataLock = new Object();
    private C1920f mObservers = new C1920f();
    int mActiveCount = 0;

    public AbstractC1003D() {
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new RunnableC1059z(this);
        this.mData = obj;
        this.mVersion = -1;
    }

    public static void assertMainThread(String str) {
        C1893a.m4149u0().f6523f.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(AbstractC0087a.m241n("Cannot invoke ", str, " on a background thread"));
        }
    }

    /* renamed from: a */
    public final void m2199a(AbstractC1002C abstractC1002C) {
        if (abstractC1002C.f3570c) {
            if (!abstractC1002C.mo2194e()) {
                abstractC1002C.m2198b(false);
                return;
            }
            int i = abstractC1002C.f3571d;
            int i3 = this.mVersion;
            if (i >= i3) {
                return;
            }
            abstractC1002C.f3571d = i3;
            InterfaceC1005F interfaceC1005F = abstractC1002C.f3569b;
            Object obj = this.mData;
            C1360k c1360k = (C1360k) interfaceC1005F;
            c1360k.getClass();
            if (((InterfaceC1055v) obj) != null) {
                DialogInterfaceOnCancelListenerC1362m dialogInterfaceOnCancelListenerC1362m = c1360k.f4974a;
                if (dialogInterfaceOnCancelListenerC1362m.f4984c0) {
                    View m3276L = dialogInterfaceOnCancelListenerC1362m.m3276L();
                    if (m3276L.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (dialogInterfaceOnCancelListenerC1362m.f4988g0 != null) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "DialogFragment " + c1360k + " setting the content view on " + dialogInterfaceOnCancelListenerC1362m.f4988g0);
                        }
                        dialogInterfaceOnCancelListenerC1362m.f4988g0.setContentView(m3276L);
                    }
                }
            }
        }
    }

    public void changeActiveCounter(int i) {
        int i3 = this.mActiveCount;
        this.mActiveCount = i + i3;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i4 = this.mActiveCount;
                if (i3 == i4) {
                    this.mChangingActiveState = false;
                    return;
                }
                boolean z2 = i3 == 0 && i4 > 0;
                boolean z3 = i3 > 0 && i4 == 0;
                if (z2) {
                    onActive();
                } else if (z3) {
                    onInactive();
                }
                i3 = i4;
            } catch (Throwable th) {
                this.mChangingActiveState = false;
                throw th;
            }
        }
    }

    public void dispatchingValue(AbstractC1002C abstractC1002C) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (abstractC1002C != null) {
                m2199a(abstractC1002C);
                abstractC1002C = null;
            } else {
                C1920f c1920f = this.mObservers;
                c1920f.getClass();
                C1918d c1918d = new C1918d(c1920f);
                c1920f.f6569d.put(c1918d, Boolean.FALSE);
                while (c1918d.hasNext()) {
                    m2199a((AbstractC1002C) ((Map.Entry) c1918d.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public Object getValue() {
        Object obj = this.mData;
        if (obj != NOT_SET) {
            return obj;
        }
        return null;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.f6570e > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(InterfaceC1055v interfaceC1055v, InterfaceC1005F interfaceC1005F) {
        assertMainThread("observe");
        if (interfaceC1055v.mo2203e().f3674d == EnumC1048o.f3658b) {
            return;
        }
        C1001B c1001b = new C1001B(this, interfaceC1055v, interfaceC1005F);
        AbstractC1002C abstractC1002C = (AbstractC1002C) this.mObservers.mo4174g(interfaceC1005F, c1001b);
        if (abstractC1002C != null && !abstractC1002C.mo2197d(interfaceC1055v)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (abstractC1002C != null) {
            return;
        }
        interfaceC1055v.mo2203e().m2241a(c1001b);
    }

    public void observeForever(InterfaceC1005F interfaceC1005F) {
        assertMainThread("observeForever");
        C1000A c1000a = new C1000A(this, interfaceC1005F);
        AbstractC1002C abstractC1002C = (AbstractC1002C) this.mObservers.mo4174g(interfaceC1005F, c1000a);
        if (abstractC1002C instanceof C1001B) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (abstractC1002C != null) {
            return;
        }
        c1000a.m2198b(true);
    }

    public void onActive() {
    }

    public void onInactive() {
    }

    public void postValue(Object obj) {
        boolean z2;
        synchronized (this.mDataLock) {
            z2 = this.mPendingData == NOT_SET;
            this.mPendingData = obj;
        }
        if (z2) {
            C1893a.m4149u0().m4150v0(this.mPostValueRunnable);
        }
    }

    public void removeObserver(InterfaceC1005F interfaceC1005F) {
        assertMainThread("removeObserver");
        AbstractC1002C abstractC1002C = (AbstractC1002C) this.mObservers.mo4175h(interfaceC1005F);
        if (abstractC1002C == null) {
            return;
        }
        abstractC1002C.mo2196c();
        abstractC1002C.m2198b(false);
    }

    public void removeObservers(InterfaceC1055v interfaceC1055v) {
        assertMainThread("removeObservers");
        Iterator it = this.mObservers.iterator();
        while (true) {
            C1916b c1916b = (C1916b) it;
            if (!c1916b.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) c1916b.next();
            if (((AbstractC1002C) entry.getValue()).mo2197d(interfaceC1055v)) {
                removeObserver((InterfaceC1005F) entry.getKey());
            }
        }
    }

    public void setValue(Object obj) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = obj;
        dispatchingValue(null);
    }
}
