package androidx.room;

/* renamed from: androidx.room.d */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1099d implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f3819b;

    /* renamed from: c */
    public final /* synthetic */ QueryInterceptorDatabase f3820c;

    /* renamed from: d */
    public final /* synthetic */ String f3821d;

    public /* synthetic */ RunnableC1099d(QueryInterceptorDatabase queryInterceptorDatabase, String str, int i) {
        this.f3819b = i;
        this.f3820c = queryInterceptorDatabase;
        this.f3821d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3819b) {
            case 0:
                QueryInterceptorDatabase.query$lambda$6(this.f3820c, this.f3821d);
                break;
            default:
                QueryInterceptorDatabase.execSQL$lambda$10(this.f3820c, this.f3821d);
                break;
        }
    }
}
