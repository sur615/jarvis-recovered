package androidx.room;

import android.annotation.SuppressLint;
import android.os.Looper;
import androidx.lifecycle.AbstractC1003D;
import androidx.room.InvalidationTracker;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC1547i;
import p145o.C1893a;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class RoomTrackingLiveData<T> extends AbstractC1003D {
    private final Callable<T> computeFunction;
    private final AtomicBoolean computing;
    private final InvalidationLiveDataContainer container;
    private final RoomDatabase database;
    private final boolean inTransaction;
    private final AtomicBoolean invalid;
    private final Runnable invalidationRunnable;
    private final InvalidationTracker.Observer observer;
    private final Runnable refreshRunnable;
    private final AtomicBoolean registeredObserver;

    public RoomTrackingLiveData(RoomDatabase roomDatabase, InvalidationLiveDataContainer invalidationLiveDataContainer, boolean z2, Callable<T> callable, final String[] strArr) {
        AbstractC1547i.m3505e("database", roomDatabase);
        AbstractC1547i.m3505e("container", invalidationLiveDataContainer);
        AbstractC1547i.m3505e("computeFunction", callable);
        AbstractC1547i.m3505e("tableNames", strArr);
        this.database = roomDatabase;
        this.container = invalidationLiveDataContainer;
        this.inTransaction = z2;
        this.computeFunction = callable;
        this.observer = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.RoomTrackingLiveData$observer$1
            @Override // androidx.room.InvalidationTracker.Observer
            public void onInvalidated(Set<String> set) {
                AbstractC1547i.m3505e("tables", set);
                C1893a m4149u0 = C1893a.m4149u0();
                Runnable invalidationRunnable = this.getInvalidationRunnable();
                m4149u0.f6523f.getClass();
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    invalidationRunnable.run();
                } else {
                    m4149u0.m4150v0(invalidationRunnable);
                }
            }
        };
        this.invalid = new AtomicBoolean(true);
        final int i = 0;
        this.computing = new AtomicBoolean(false);
        this.registeredObserver = new AtomicBoolean(false);
        this.refreshRunnable = new Runnable(this) { // from class: androidx.room.g

            /* renamed from: c */
            public final /* synthetic */ RoomTrackingLiveData f3829c;

            {
                this.f3829c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        RoomTrackingLiveData.refreshRunnable$lambda$0(this.f3829c);
                        break;
                    default:
                        RoomTrackingLiveData.invalidationRunnable$lambda$1(this.f3829c);
                        break;
                }
            }
        };
        final int i3 = 1;
        this.invalidationRunnable = new Runnable(this) { // from class: androidx.room.g

            /* renamed from: c */
            public final /* synthetic */ RoomTrackingLiveData f3829c;

            {
                this.f3829c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        RoomTrackingLiveData.refreshRunnable$lambda$0(this.f3829c);
                        break;
                    default:
                        RoomTrackingLiveData.invalidationRunnable$lambda$1(this.f3829c);
                        break;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invalidationRunnable$lambda$1(RoomTrackingLiveData roomTrackingLiveData) {
        AbstractC1547i.m3505e("this$0", roomTrackingLiveData);
        boolean hasActiveObservers = roomTrackingLiveData.hasActiveObservers();
        if (roomTrackingLiveData.invalid.compareAndSet(false, true) && hasActiveObservers) {
            roomTrackingLiveData.getQueryExecutor().execute(roomTrackingLiveData.refreshRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshRunnable$lambda$0(RoomTrackingLiveData roomTrackingLiveData) {
        boolean z2;
        AbstractC1547i.m3505e("this$0", roomTrackingLiveData);
        if (roomTrackingLiveData.registeredObserver.compareAndSet(false, true)) {
            roomTrackingLiveData.database.getInvalidationTracker().addWeakObserver(roomTrackingLiveData.observer);
        }
        do {
            if (roomTrackingLiveData.computing.compareAndSet(false, true)) {
                T t3 = null;
                z2 = false;
                while (roomTrackingLiveData.invalid.compareAndSet(true, false)) {
                    try {
                        try {
                            t3 = roomTrackingLiveData.computeFunction.call();
                            z2 = true;
                        } catch (Exception e) {
                            throw new RuntimeException("Exception while computing database live data.", e);
                        }
                    } finally {
                        roomTrackingLiveData.computing.set(false);
                    }
                }
                if (z2) {
                    roomTrackingLiveData.postValue(t3);
                }
            } else {
                z2 = false;
            }
            if (!z2) {
                return;
            }
        } while (roomTrackingLiveData.invalid.get());
    }

    public final Callable<T> getComputeFunction() {
        return this.computeFunction;
    }

    public final AtomicBoolean getComputing() {
        return this.computing;
    }

    public final RoomDatabase getDatabase() {
        return this.database;
    }

    public final boolean getInTransaction() {
        return this.inTransaction;
    }

    public final AtomicBoolean getInvalid() {
        return this.invalid;
    }

    public final Runnable getInvalidationRunnable() {
        return this.invalidationRunnable;
    }

    public final InvalidationTracker.Observer getObserver() {
        return this.observer;
    }

    public final Executor getQueryExecutor() {
        return this.inTransaction ? this.database.getTransactionExecutor() : this.database.getQueryExecutor();
    }

    public final Runnable getRefreshRunnable() {
        return this.refreshRunnable;
    }

    public final AtomicBoolean getRegisteredObserver() {
        return this.registeredObserver;
    }

    @Override // androidx.lifecycle.AbstractC1003D
    public void onActive() {
        this.container.onActive(this);
        getQueryExecutor().execute(this.refreshRunnable);
    }

    @Override // androidx.lifecycle.AbstractC1003D
    public void onInactive() {
        this.container.onInactive(this);
    }
}
