package androidx.room;

/* renamed from: androidx.room.f */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1101f implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f3826b;

    /* renamed from: c */
    public final /* synthetic */ QueryInterceptorStatement f3827c;

    public /* synthetic */ RunnableC1101f(QueryInterceptorStatement queryInterceptorStatement, int i) {
        this.f3826b = i;
        this.f3827c = queryInterceptorStatement;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3826b) {
            case 0:
                QueryInterceptorStatement.simpleQueryForLong$lambda$3(this.f3827c);
                break;
            case 1:
                QueryInterceptorStatement.executeInsert$lambda$2(this.f3827c);
                break;
            case 2:
                QueryInterceptorStatement.simpleQueryForString$lambda$4(this.f3827c);
                break;
            case 3:
                QueryInterceptorStatement.execute$lambda$0(this.f3827c);
                break;
            default:
                QueryInterceptorStatement.executeUpdateDelete$lambda$1(this.f3827c);
                break;
        }
    }
}
