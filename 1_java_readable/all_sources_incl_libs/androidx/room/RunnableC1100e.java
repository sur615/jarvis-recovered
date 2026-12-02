package androidx.room;

import p146o0.InterfaceC1905i;

/* renamed from: androidx.room.e */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1100e implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f3822b;

    /* renamed from: c */
    public final /* synthetic */ QueryInterceptorDatabase f3823c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC1905i f3824d;

    /* renamed from: e */
    public final /* synthetic */ QueryInterceptorProgram f3825e;

    public /* synthetic */ RunnableC1100e(QueryInterceptorDatabase queryInterceptorDatabase, InterfaceC1905i interfaceC1905i, QueryInterceptorProgram queryInterceptorProgram, int i) {
        this.f3822b = i;
        this.f3823c = queryInterceptorDatabase;
        this.f3824d = interfaceC1905i;
        this.f3825e = queryInterceptorProgram;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3822b) {
            case 0:
                QueryInterceptorDatabase.query$lambda$8(this.f3823c, this.f3824d, this.f3825e);
                break;
            default:
                QueryInterceptorDatabase.query$lambda$9(this.f3823c, this.f3824d, this.f3825e);
                break;
        }
    }
}
