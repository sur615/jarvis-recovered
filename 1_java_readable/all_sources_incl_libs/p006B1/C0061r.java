package p006B1;

import android.util.Log;
import java.util.concurrent.CancellationException;
import p007B2.C0070d;
import p007B2.InterfaceC0067a;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1528l;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: B1.r */
/* loaded from: classes.dex */
public final class C0061r extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public long f262b;

    /* renamed from: c */
    public long f263c;

    /* renamed from: d */
    public long f264d;

    /* renamed from: e */
    public InterfaceC0067a f265e;

    /* renamed from: f */
    public String f266f;

    /* renamed from: g */
    public AbstractC1384h f267g;

    /* renamed from: h */
    public int f268h;

    /* renamed from: i */
    public final /* synthetic */ long f269i;

    /* renamed from: j */
    public final /* synthetic */ String f270j;

    /* renamed from: k */
    public final /* synthetic */ long f271k;

    /* renamed from: l */
    public final /* synthetic */ AbstractC1384h f272l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0061r(long j, String str, long j3, InterfaceC1528l interfaceC1528l, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f269i = j;
        this.f270j = str;
        this.f271k = j3;
        this.f272l = (AbstractC1384h) interfaceC1528l;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [d2.h, k2.l] */
    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0061r(this.f269i, this.f270j, this.f271k, this.f272l, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0061r) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0108 A[Catch: all -> 0x002f, Exception -> 0x0125, CancellationException -> 0x0128, TryCatch #7 {all -> 0x002f, blocks: (B:8:0x0022, B:11:0x0101, B:13:0x0108, B:18:0x012b, B:25:0x0155, B:21:0x0175, B:22:0x0190), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x012b A[Catch: all -> 0x002f, Exception -> 0x0125, CancellationException -> 0x0128, TRY_LEAVE, TryCatch #7 {all -> 0x002f, blocks: (B:8:0x0022, B:11:0x0101, B:13:0x0108, B:18:0x012b, B:25:0x0155, B:21:0x0175, B:22:0x0190), top: B:2:0x0016 }] */
    /* JADX WARN: Type inference failed for: r11v9, types: [B2.a] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [k2.l] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        long currentTimeMillis;
        ?? r9;
        String str2;
        long j;
        String str3;
        String str4;
        long j3;
        C0070d c0070d;
        Object obj2;
        Object m4497A;
        long j4;
        Object obj3;
        String str5;
        Object obj4;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f268h;
        ?? r7 = 2;
        try {
            try {
                if (i == 0) {
                    AbstractC0730a.m1569P(obj);
                    boolean z2 = C0062s.f274b.get();
                    String str6 = this.f270j;
                    if (!z2) {
                        long j5 = C0062s.f275c.get();
                        str = "'";
                        long j6 = this.f269i;
                        if (j6 == j5) {
                            currentTimeMillis = System.currentTimeMillis();
                            Log.d("SerializedActionExec", "Requesting lock for UI action: '" + str6 + str);
                            C0070d c0070d2 = C0062s.f273a;
                            this.f265e = c0070d2;
                            this.f266f = str6;
                            AbstractC1384h abstractC1384h = this.f272l;
                            this.f267g = abstractC1384h;
                            this.f262b = currentTimeMillis;
                            this.f263c = j6;
                            long j7 = this.f271k;
                            this.f264d = j7;
                            this.f268h = 1;
                            if (c0070d2.m207c(this) == enumC1187a) {
                                return enumC1187a;
                            }
                            r9 = abstractC1384h;
                            str2 = str6;
                            j = j6;
                            str3 = "Exception during action '";
                            str4 = "!!! ACTION TIMED OUT after ";
                            j3 = j7;
                            c0070d = c0070d2;
                        }
                    }
                    Log.w("SerializedActionExec", "Action '" + str6 + "' rejected: Task is cancelled");
                    return null;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j4 = this.f262b;
                    str5 = this.f266f;
                    obj2 = this.f265e;
                    try {
                        AbstractC0730a.m1569P(obj);
                        str3 = "Exception during action '";
                        str4 = "!!! ACTION TIMED OUT after ";
                        str2 = str5;
                        str = "'";
                        m4497A = obj;
                    } catch (CancellationException e) {
                        e = e;
                        Log.w("SerializedActionExec", "Action '" + str5 + "' was cancelled: " + e.getMessage());
                        throw e;
                    } catch (Exception e3) {
                        e = e3;
                        str3 = "Exception during action '";
                        Log.e("SerializedActionExec", str3 + str5 + "': " + e.getMessage(), e);
                        obj3 = obj2;
                        m4497A = null;
                        obj4 = obj3;
                        ((C0070d) obj4).m209e(null);
                        return m4497A;
                    }
                    try {
                        long currentTimeMillis2 = System.currentTimeMillis() - j4;
                        if (m4497A != null) {
                            Log.e("SerializedActionExec", str4 + currentTimeMillis2 + "ms: '" + str2 + str);
                        } else {
                            Log.i("SerializedActionExec", "<<< COMPLETED ACTION '" + str2 + "' in " + currentTimeMillis2 + "ms");
                        }
                        obj4 = obj2;
                    } catch (CancellationException e4) {
                        e = e4;
                        str5 = str2;
                        Log.w("SerializedActionExec", "Action '" + str5 + "' was cancelled: " + e.getMessage());
                        throw e;
                    } catch (Exception e5) {
                        e = e5;
                        str5 = str2;
                        Log.e("SerializedActionExec", str3 + str5 + "': " + e.getMessage(), e);
                        obj3 = obj2;
                        m4497A = null;
                        obj4 = obj3;
                        ((C0070d) obj4).m209e(null);
                        return m4497A;
                    }
                    ((C0070d) obj4).m209e(null);
                    return m4497A;
                }
                long j8 = this.f264d;
                long j9 = this.f263c;
                long j10 = this.f262b;
                InterfaceC1528l interfaceC1528l = (InterfaceC1528l) this.f267g;
                str2 = this.f266f;
                ?? r11 = this.f265e;
                AbstractC0730a.m1569P(obj);
                str3 = "Exception during action '";
                str4 = "!!! ACTION TIMED OUT after ";
                j3 = j8;
                currentTimeMillis = j10;
                str = "'";
                r9 = interfaceC1528l;
                j = j9;
                c0070d = r11;
                if (!C0062s.f274b.get() && j == C0062s.f275c.get()) {
                    Log.i("SerializedActionExec", ">>> STARTING SERIALIZED ACTION: '" + str2 + str);
                    try {
                        C0060q c0060q = new C0060q(r9, null);
                        this.f265e = c0070d;
                        this.f266f = str2;
                        this.f267g = null;
                        this.f262b = currentTimeMillis;
                        this.f268h = 2;
                        m4497A = AbstractC2168v.m4497A(j3, c0060q, this);
                    } catch (CancellationException e6) {
                        e = e6;
                        str5 = str2;
                        Log.w("SerializedActionExec", "Action '" + str5 + "' was cancelled: " + e.getMessage());
                        throw e;
                    } catch (Exception e7) {
                        e = e7;
                        obj2 = c0070d;
                        str5 = str2;
                        Log.e("SerializedActionExec", str3 + str5 + "': " + e.getMessage(), e);
                        obj3 = obj2;
                        m4497A = null;
                        obj4 = obj3;
                        ((C0070d) obj4).m209e(null);
                        return m4497A;
                    }
                    if (m4497A == enumC1187a) {
                        return enumC1187a;
                    }
                    obj2 = c0070d;
                    j4 = currentTimeMillis;
                    long currentTimeMillis22 = System.currentTimeMillis() - j4;
                    if (m4497A != null) {
                    }
                    obj4 = obj2;
                    ((C0070d) obj4).m209e(null);
                    return m4497A;
                }
                Log.w("SerializedActionExec", "Action '" + str2 + "' aborted after lock acquisition: Task is cancelled");
                obj3 = c0070d;
                m4497A = null;
                obj4 = obj3;
                ((C0070d) obj4).m209e(null);
                return m4497A;
            } catch (Throwable th) {
                th = th;
                r7 = c0070d;
                ((C0070d) r7).m209e(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
