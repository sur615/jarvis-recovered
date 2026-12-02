package p034I1;

import com.jarvis.assistant.data.memory.MemoryDatabase_Impl;
import java.util.concurrent.Callable;
import p085X1.C0914j;
import p146o0.InterfaceC1906j;

/* renamed from: I1.a */
/* loaded from: classes.dex */
public final class CallableC0332a implements Callable {

    /* renamed from: a */
    public final /* synthetic */ long f1160a;

    /* renamed from: b */
    public final /* synthetic */ C0338g f1161b;

    public CallableC0332a(C0338g c0338g, long j) {
        this.f1161b = c0338g;
        this.f1160a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C0338g c0338g = this.f1161b;
        C0336e c0336e = (C0336e) c0338g.f1174f;
        MemoryDatabase_Impl memoryDatabase_Impl = (MemoryDatabase_Impl) c0338g.f1171c;
        InterfaceC1906j acquire = c0336e.acquire();
        acquire.bindLong(1, this.f1160a);
        try {
            memoryDatabase_Impl.beginTransaction();
            try {
                acquire.executeUpdateDelete();
                memoryDatabase_Impl.setTransactionSuccessful();
                c0336e.release(acquire);
                return C0914j.f3069a;
            } finally {
                memoryDatabase_Impl.endTransaction();
            }
        } catch (Throwable th) {
            c0336e.release(acquire);
            throw th;
        }
    }
}
