package androidx.room;

/* renamed from: androidx.room.c */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1098c implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f3817b;

    /* renamed from: c */
    public final /* synthetic */ QueryInterceptorDatabase f3818c;

    public /* synthetic */ RunnableC1098c(QueryInterceptorDatabase queryInterceptorDatabase, int i) {
        this.f3817b = i;
        this.f3818c = queryInterceptorDatabase;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3817b) {
            case 0:
                QueryInterceptorDatabase.endTransaction$lambda$4(this.f3818c);
                break;
            case 1:
                QueryInterceptorDatabase.beginTransactionWithListenerNonExclusive$lambda$3(this.f3818c);
                break;
            case 2:
                QueryInterceptorDatabase.beginTransaction$lambda$0(this.f3818c);
                break;
            case 3:
                QueryInterceptorDatabase.setTransactionSuccessful$lambda$5(this.f3818c);
                break;
            case 4:
                QueryInterceptorDatabase.beginTransactionNonExclusive$lambda$1(this.f3818c);
                break;
            default:
                QueryInterceptorDatabase.beginTransactionWithListener$lambda$2(this.f3818c);
                break;
        }
    }
}
