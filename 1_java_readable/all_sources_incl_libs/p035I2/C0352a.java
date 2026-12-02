package p035I2;

import com.jarvis.assistant.data.model.GeminiConstants;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0126m;
import p011C2.C0127n;
import p062Q2.C0696r;
import p163s2.AbstractC2049j;

/* renamed from: I2.a */
/* loaded from: classes.dex */
public final class C0352a {

    /* renamed from: a */
    public final /* synthetic */ int f1222a;

    /* renamed from: b */
    public long f1223b;

    /* renamed from: c */
    public Object f1224c;

    public C0352a(C0696r c0696r) {
        this.f1222a = 0;
        AbstractC1547i.m3505e("source", c0696r);
        this.f1224c = c0696r;
        this.f1223b = 262144L;
    }

    /* renamed from: a */
    public void m721a(int i) {
        if (i < 64) {
            this.f1223b &= ~(1 << i);
            return;
        }
        C0352a c0352a = (C0352a) this.f1224c;
        if (c0352a != null) {
            c0352a.m721a(i - 64);
        }
    }

    /* renamed from: b */
    public int m722b(int i) {
        C0352a c0352a = (C0352a) this.f1224c;
        if (c0352a == null) {
            return i >= 64 ? Long.bitCount(this.f1223b) : Long.bitCount(this.f1223b & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.f1223b & ((1 << i) - 1));
        }
        return Long.bitCount(this.f1223b) + c0352a.m722b(i - 64);
    }

    /* renamed from: c */
    public void m723c() {
        if (((C0352a) this.f1224c) == null) {
            this.f1224c = new C0352a();
        }
    }

    /* renamed from: d */
    public boolean m724d(int i) {
        if (i < 64) {
            return (this.f1223b & (1 << i)) != 0;
        }
        m723c();
        return ((C0352a) this.f1224c).m724d(i - 64);
    }

    /* renamed from: e */
    public void m725e(int i, boolean z2) {
        if (i >= 64) {
            m723c();
            ((C0352a) this.f1224c).m725e(i - 64, z2);
            return;
        }
        long j = this.f1223b;
        boolean z3 = (Long.MIN_VALUE & j) != 0;
        long j3 = (1 << i) - 1;
        this.f1223b = ((j & (~j3)) << 1) | (j & j3);
        if (z2) {
            m729i(i);
        } else {
            m721a(i);
        }
        if (z3 || ((C0352a) this.f1224c) != null) {
            m723c();
            ((C0352a) this.f1224c).m725e(0, z3);
        }
    }

    /* renamed from: f */
    public C0127n m726f() {
        C0126m c0126m = new C0126m();
        while (true) {
            String m1522p = ((C0696r) this.f1224c).m1522p(this.f1223b);
            this.f1223b -= m1522p.length();
            if (m1522p.length() == 0) {
                return c0126m.m274b();
            }
            int m4283N0 = AbstractC2049j.m4283N0(m1522p, ':', 1, false, 4);
            if (m4283N0 != -1) {
                String substring = m1522p.substring(0, m4283N0);
                AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
                String substring2 = m1522p.substring(m4283N0 + 1);
                AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", substring2);
                c0126m.m273a(substring, substring2);
            } else if (m1522p.charAt(0) == ':') {
                String substring3 = m1522p.substring(1);
                AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", substring3);
                c0126m.m273a(GeminiConstants.RELEASE_API_KEY, substring3);
            } else {
                c0126m.m273a(GeminiConstants.RELEASE_API_KEY, m1522p);
            }
        }
    }

    /* renamed from: g */
    public boolean m727g(int i) {
        if (i >= 64) {
            m723c();
            return ((C0352a) this.f1224c).m727g(i - 64);
        }
        long j = 1 << i;
        long j3 = this.f1223b;
        boolean z2 = (j3 & j) != 0;
        long j4 = j3 & (~j);
        this.f1223b = j4;
        long j5 = j - 1;
        this.f1223b = (j4 & j5) | Long.rotateRight((~j5) & j4, 1);
        C0352a c0352a = (C0352a) this.f1224c;
        if (c0352a != null) {
            if (c0352a.m724d(0)) {
                m729i(63);
            }
            ((C0352a) this.f1224c).m727g(0);
        }
        return z2;
    }

    /* renamed from: h */
    public void m728h() {
        this.f1223b = 0L;
        C0352a c0352a = (C0352a) this.f1224c;
        if (c0352a != null) {
            c0352a.m728h();
        }
    }

    /* renamed from: i */
    public void m729i(int i) {
        if (i < 64) {
            this.f1223b |= 1 << i;
        } else {
            m723c();
            ((C0352a) this.f1224c).m729i(i - 64);
        }
    }

    public String toString() {
        switch (this.f1222a) {
            case 1:
                if (((C0352a) this.f1224c) == null) {
                    return Long.toBinaryString(this.f1223b);
                }
                return ((C0352a) this.f1224c).toString() + "xx" + Long.toBinaryString(this.f1223b);
            default:
                return super.toString();
        }
    }

    public C0352a() {
        this.f1222a = 1;
        this.f1223b = 0L;
    }
}
