package p182x2;

import java.util.concurrent.atomic.AtomicInteger;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p088Y1.AbstractC0928h;
import p088Y1.C0941u;
import p089Z.C0958p;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p133k2.InterfaceC1533q;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p175v2.AbstractC2221j;
import p175v2.C2216e;
import p175v2.C2223l;
import p175v2.C2224m;
import p175v2.InterfaceC2220i;
import p178w2.InterfaceC2251d;
import p178w2.InterfaceC2252e;

/* renamed from: x2.q */
/* loaded from: classes.dex */
public final class C2316q extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public InterfaceC2220i f7732b;

    /* renamed from: c */
    public byte[] f7733c;

    /* renamed from: d */
    public int f7734d;

    /* renamed from: e */
    public int f7735e;

    /* renamed from: f */
    public int f7736f;

    /* renamed from: g */
    public /* synthetic */ Object f7737g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC2251d[] f7738h;

    /* renamed from: i */
    public final /* synthetic */ AbstractC1384h f7739i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC2252e f7740j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2316q(InterfaceC2251d[] interfaceC2251dArr, InterfaceC1533q interfaceC1533q, InterfaceC2252e interfaceC2252e, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f7738h = interfaceC2251dArr;
        this.f7739i = (AbstractC1384h) interfaceC1533q;
        this.f7740j = interfaceC2252e;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [d2.h, k2.q] */
    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C2316q c2316q = new C2316q(this.f7738h, this.f7739i, this.f7740j, interfaceC1170d);
        c2316q.f7737g = obj;
        return c2316q;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C2316q) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
    
        if (r6 != 0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00cf A[LOOP:0: B:17:0x00cf->B:32:?, LOOP_START, PHI: r6 r12
      0x00cf: PHI (r6v3 int) = (r6v2 int), (r6v4 int) binds: [B:15:0x00cc, B:32:?] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r12v7 Y1.u) = (r12v6 Y1.u), (r12v13 Y1.u) binds: [B:15:0x00cc, B:32:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r8v8, types: [d2.h, k2.q] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0108 -> B:7:0x00af). Please report as a decompilation issue!!! */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte[] bArr;
        int i;
        InterfaceC2220i interfaceC2220i;
        int i3;
        Object[] objArr;
        Object obj2;
        C0941u c0941u;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i4 = this.f7736f;
        C0958p c0958p = AbstractC2302c.f7692c;
        C0914j c0914j = C0914j.f3069a;
        if (i4 == 0) {
            AbstractC0730a.m1569P(obj);
            InterfaceC2164t interfaceC2164t = (InterfaceC2164t) this.f7737g;
            InterfaceC2251d[] interfaceC2251dArr = this.f7738h;
            int length = interfaceC2251dArr.length;
            if (length == 0) {
                return c0914j;
            }
            Object[] objArr2 = new Object[length];
            int i5 = 0;
            AbstractC0928h.m1903Y(objArr2, c0958p, 0, length);
            C2216e m4636a = AbstractC2221j.m4636a(length, 6, null);
            AtomicInteger atomicInteger = new AtomicInteger(length);
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                AtomicInteger atomicInteger2 = atomicInteger;
                AbstractC2168v.m4514q(interfaceC2164t, null, null, new C2315p(interfaceC2251dArr, i7, atomicInteger2, m4636a, null), 3);
                i6 = i7 + 1;
                length = length;
                atomicInteger = atomicInteger2;
                i5 = i5;
                objArr2 = objArr2;
            }
            int i8 = length;
            bArr = new byte[i8];
            i = i8;
            interfaceC2220i = m4636a;
            i3 = i5;
            objArr = objArr2;
        } else if (i4 == 1) {
            i3 = this.f7735e;
            i = this.f7734d;
            bArr = this.f7733c;
            interfaceC2220i = this.f7732b;
            objArr = (Object[]) this.f7737g;
            AbstractC0730a.m1569P(obj);
            obj2 = ((C2224m) obj).f7320a;
            if (obj2 instanceof C2223l) {
                obj2 = null;
            }
            c0941u = (C0941u) obj2;
            if (c0941u != null) {
                return c0914j;
            }
            while (true) {
                int i9 = c0941u.f3127a;
                Object obj3 = objArr[i9];
                objArr[i9] = c0941u.f3128b;
                if (obj3 == c0958p) {
                    i--;
                }
                if (bArr[i9] != i3) {
                    bArr[i9] = (byte) i3;
                    Object mo4617e = interfaceC2220i.mo4617e();
                    if (mo4617e instanceof C2223l) {
                        mo4617e = null;
                    }
                    c0941u = (C0941u) mo4617e;
                    if (c0941u != null) {
                    }
                }
                if (i == 0) {
                    ?? r8 = this.f7739i;
                    this.f7737g = objArr;
                    this.f7732b = interfaceC2220i;
                    this.f7733c = bArr;
                    this.f7734d = i;
                    this.f7735e = i3;
                    this.f7736f = 2;
                    if (r8.invoke(this.f7740j, objArr, this) == enumC1187a) {
                        return enumC1187a;
                    }
                }
            }
        } else if (i4 == 2) {
            i3 = this.f7735e;
            i = this.f7734d;
            bArr = this.f7733c;
            interfaceC2220i = this.f7732b;
            objArr = (Object[]) this.f7737g;
            AbstractC0730a.m1569P(obj);
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = this.f7735e;
            i = this.f7734d;
            bArr = this.f7733c;
            interfaceC2220i = this.f7732b;
            objArr = (Object[]) this.f7737g;
            AbstractC0730a.m1569P(obj);
        }
        i3 = (byte) (i3 + 1);
        this.f7737g = objArr;
        this.f7732b = interfaceC2220i;
        this.f7733c = bArr;
        this.f7734d = i;
        this.f7735e = i3;
        this.f7736f = 1;
        obj2 = interfaceC2220i.mo4616d(this);
        if (obj2 == enumC1187a) {
            return enumC1187a;
        }
        if (obj2 instanceof C2223l) {
        }
        c0941u = (C0941u) obj2;
        if (c0941u != null) {
        }
    }
}
