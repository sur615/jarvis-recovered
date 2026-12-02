package p034I1;

import com.jarvis.assistant.data.memory.MemoryDatabase_Impl;
import java.util.concurrent.Callable;
import p085X1.C0914j;
import p146o0.InterfaceC1906j;

/* renamed from: I1.f */
/* loaded from: classes.dex */
public final class CallableC0337f implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f1167a;

    /* renamed from: b */
    public final /* synthetic */ Object f1168b;

    /* renamed from: c */
    public final /* synthetic */ C0338g f1169c;

    public /* synthetic */ CallableC0337f(C0338g c0338g, Object obj, int i) {
        this.f1167a = i;
        this.f1169c = c0338g;
        this.f1168b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MemoryDatabase_Impl memoryDatabase_Impl;
        switch (this.f1167a) {
            case 0:
                C0338g c0338g = this.f1169c;
                memoryDatabase_Impl = (MemoryDatabase_Impl) c0338g.f1171c;
                memoryDatabase_Impl.beginTransaction();
                try {
                    Long valueOf = Long.valueOf(((C0334c) c0338g.f1172d).insertAndReturnId((C0341j) this.f1168b));
                    memoryDatabase_Impl.setTransactionSuccessful();
                    return valueOf;
                } finally {
                }
            case 1:
                C0338g c0338g2 = this.f1169c;
                memoryDatabase_Impl = (MemoryDatabase_Impl) c0338g2.f1171c;
                memoryDatabase_Impl.beginTransaction();
                try {
                    ((C0335d) c0338g2.f1173e).handle((C0341j) this.f1168b);
                    memoryDatabase_Impl.setTransactionSuccessful();
                    memoryDatabase_Impl.endTransaction();
                    return C0914j.f3069a;
                } finally {
                }
            default:
                C0338g c0338g3 = this.f1169c;
                C0336e c0336e = (C0336e) c0338g3.f1175g;
                memoryDatabase_Impl = (MemoryDatabase_Impl) c0338g3.f1171c;
                InterfaceC1906j acquire = c0336e.acquire();
                String str = (String) this.f1168b;
                if (str == null) {
                    acquire.bindNull(1);
                } else {
                    acquire.bindString(1, str);
                }
                if (str == null) {
                    acquire.bindNull(2);
                } else {
                    acquire.bindString(2, str);
                }
                if (str == null) {
                    acquire.bindNull(3);
                } else {
                    acquire.bindString(3, str);
                }
                try {
                    memoryDatabase_Impl.beginTransaction();
                    try {
                        Integer valueOf2 = Integer.valueOf(acquire.executeUpdateDelete());
                        memoryDatabase_Impl.setTransactionSuccessful();
                        return valueOf2;
                    } finally {
                    }
                } finally {
                    c0336e.release(acquire);
                }
        }
    }
}
