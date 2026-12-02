package androidx.room;

import androidx.room.RoomDatabase;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC1547i;
import p146o0.C1901e;
import p146o0.InterfaceC1902f;
import p146o0.InterfaceC1903g;

/* loaded from: classes.dex */
public final class QueryInterceptorOpenHelperFactory implements InterfaceC1902f {
    private final InterfaceC1902f delegate;
    private final RoomDatabase.QueryCallback queryCallback;
    private final Executor queryCallbackExecutor;

    public QueryInterceptorOpenHelperFactory(InterfaceC1902f interfaceC1902f, Executor executor, RoomDatabase.QueryCallback queryCallback) {
        AbstractC1547i.m3505e("delegate", interfaceC1902f);
        AbstractC1547i.m3505e("queryCallbackExecutor", executor);
        AbstractC1547i.m3505e("queryCallback", queryCallback);
        this.delegate = interfaceC1902f;
        this.queryCallbackExecutor = executor;
        this.queryCallback = queryCallback;
    }

    @Override // p146o0.InterfaceC1902f
    public InterfaceC1903g create(C1901e c1901e) {
        AbstractC1547i.m3505e("configuration", c1901e);
        return new QueryInterceptorOpenHelper(this.delegate.create(c1901e), this.queryCallbackExecutor, this.queryCallback);
    }
}
