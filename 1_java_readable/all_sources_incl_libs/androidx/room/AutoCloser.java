package androidx.room;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p085X1.C0914j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;
import p146o0.InterfaceC1903g;

/* loaded from: classes.dex */
public final class AutoCloser {
    public static final Companion Companion = new Companion(null);
    public static final String autoCloseBug = "https://issuetracker.google.com/issues/new?component=413107&template=1096568";
    private long autoCloseTimeoutInMs;
    private final Runnable autoCloser;
    private InterfaceC1898b delegateDatabase;
    public InterfaceC1903g delegateOpenHelper;
    private final Runnable executeAutoCloser;
    private final Executor executor;
    private final Handler handler;
    private long lastDecrementRefCountTimeStamp;
    private final Object lock;
    private boolean manuallyClosed;
    private Runnable onAutoCloseCallback;
    private int refCount;

    public static final class Companion {
        public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
            this();
        }

        private Companion() {
        }
    }

    public AutoCloser(long j, TimeUnit timeUnit, Executor executor) {
        AbstractC1547i.m3505e("autoCloseTimeUnit", timeUnit);
        AbstractC1547i.m3505e("autoCloseExecutor", executor);
        this.handler = new Handler(Looper.getMainLooper());
        this.lock = new Object();
        this.autoCloseTimeoutInMs = timeUnit.toMillis(j);
        this.executor = executor;
        this.lastDecrementRefCountTimeStamp = SystemClock.uptimeMillis();
        final int i = 0;
        this.executeAutoCloser = new Runnable(this) { // from class: androidx.room.a

            /* renamed from: c */
            public final /* synthetic */ AutoCloser f3814c;

            {
                this.f3814c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        AutoCloser.executeAutoCloser$lambda$0(this.f3814c);
                        break;
                    default:
                        AutoCloser.autoCloser$lambda$3(this.f3814c);
                        break;
                }
            }
        };
        final int i3 = 1;
        this.autoCloser = new Runnable(this) { // from class: androidx.room.a

            /* renamed from: c */
            public final /* synthetic */ AutoCloser f3814c;

            {
                this.f3814c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        AutoCloser.executeAutoCloser$lambda$0(this.f3814c);
                        break;
                    default:
                        AutoCloser.autoCloser$lambda$3(this.f3814c);
                        break;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void autoCloser$lambda$3(AutoCloser autoCloser) {
        C0914j c0914j;
        AbstractC1547i.m3505e("this$0", autoCloser);
        synchronized (autoCloser.lock) {
            try {
                if (SystemClock.uptimeMillis() - autoCloser.lastDecrementRefCountTimeStamp < autoCloser.autoCloseTimeoutInMs) {
                    return;
                }
                if (autoCloser.refCount != 0) {
                    return;
                }
                Runnable runnable = autoCloser.onAutoCloseCallback;
                if (runnable != null) {
                    runnable.run();
                    c0914j = C0914j.f3069a;
                } else {
                    c0914j = null;
                }
                if (c0914j == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                InterfaceC1898b interfaceC1898b = autoCloser.delegateDatabase;
                if (interfaceC1898b != null && interfaceC1898b.isOpen()) {
                    interfaceC1898b.close();
                }
                autoCloser.delegateDatabase = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeAutoCloser$lambda$0(AutoCloser autoCloser) {
        AbstractC1547i.m3505e("this$0", autoCloser);
        autoCloser.executor.execute(autoCloser.autoCloser);
    }

    public final void closeDatabaseIfOpen() {
        synchronized (this.lock) {
            try {
                this.manuallyClosed = true;
                InterfaceC1898b interfaceC1898b = this.delegateDatabase;
                if (interfaceC1898b != null) {
                    interfaceC1898b.close();
                }
                this.delegateDatabase = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void decrementCountAndScheduleClose() {
        synchronized (this.lock) {
            int i = this.refCount;
            if (i <= 0) {
                throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
            }
            int i3 = i - 1;
            this.refCount = i3;
            if (i3 == 0) {
                if (this.delegateDatabase == null) {
                } else {
                    this.handler.postDelayed(this.executeAutoCloser, this.autoCloseTimeoutInMs);
                }
            }
        }
    }

    public final <V> V executeRefCountingFunction(InterfaceC1528l interfaceC1528l) {
        AbstractC1547i.m3505e("block", interfaceC1528l);
        try {
            return (V) interfaceC1528l.invoke(incrementCountAndEnsureDbIsOpen());
        } finally {
            decrementCountAndScheduleClose();
        }
    }

    public final InterfaceC1898b getDelegateDatabase$room_runtime_release() {
        return this.delegateDatabase;
    }

    public final InterfaceC1903g getDelegateOpenHelper() {
        InterfaceC1903g interfaceC1903g = this.delegateOpenHelper;
        if (interfaceC1903g != null) {
            return interfaceC1903g;
        }
        AbstractC1547i.m3508h("delegateOpenHelper");
        throw null;
    }

    public final long getLastDecrementRefCountTimeStamp$room_runtime_release() {
        return this.lastDecrementRefCountTimeStamp;
    }

    public final Runnable getOnAutoCloseCallback$room_runtime_release() {
        return this.onAutoCloseCallback;
    }

    public final int getRefCount$room_runtime_release() {
        return this.refCount;
    }

    public final int getRefCountForTest$room_runtime_release() {
        int i;
        synchronized (this.lock) {
            i = this.refCount;
        }
        return i;
    }

    public final InterfaceC1898b incrementCountAndEnsureDbIsOpen() {
        synchronized (this.lock) {
            this.handler.removeCallbacks(this.executeAutoCloser);
            this.refCount++;
            if (this.manuallyClosed) {
                throw new IllegalStateException("Attempting to open already closed database.");
            }
            InterfaceC1898b interfaceC1898b = this.delegateDatabase;
            if (interfaceC1898b != null && interfaceC1898b.isOpen()) {
                return interfaceC1898b;
            }
            InterfaceC1898b writableDatabase = getDelegateOpenHelper().getWritableDatabase();
            this.delegateDatabase = writableDatabase;
            return writableDatabase;
        }
    }

    public final void init(InterfaceC1903g interfaceC1903g) {
        AbstractC1547i.m3505e("delegateOpenHelper", interfaceC1903g);
        setDelegateOpenHelper(interfaceC1903g);
    }

    public final boolean isActive() {
        return !this.manuallyClosed;
    }

    public final void setAutoCloseCallback(Runnable runnable) {
        AbstractC1547i.m3505e("onAutoClose", runnable);
        this.onAutoCloseCallback = runnable;
    }

    public final void setDelegateDatabase$room_runtime_release(InterfaceC1898b interfaceC1898b) {
        this.delegateDatabase = interfaceC1898b;
    }

    public final void setDelegateOpenHelper(InterfaceC1903g interfaceC1903g) {
        AbstractC1547i.m3505e("<set-?>", interfaceC1903g);
        this.delegateOpenHelper = interfaceC1903g;
    }

    public final void setLastDecrementRefCountTimeStamp$room_runtime_release(long j) {
        this.lastDecrementRefCountTimeStamp = j;
    }

    public final void setOnAutoCloseCallback$room_runtime_release(Runnable runnable) {
        this.onAutoCloseCallback = runnable;
    }

    public final void setRefCount$room_runtime_release(int i) {
        this.refCount = i;
    }
}
