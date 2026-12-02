package p039J2;

import java.io.IOException;
import p023F2.AbstractC0222a;

/* renamed from: J2.o */
/* loaded from: classes.dex */
public final class C0392o extends AbstractC0222a {

    /* renamed from: e */
    public final /* synthetic */ C0393p f1375e;

    /* renamed from: f */
    public final /* synthetic */ int f1376f;

    /* renamed from: g */
    public final /* synthetic */ long f1377g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0392o(String str, C0393p c0393p, int i, long j) {
        super(str, true);
        this.f1375e = c0393p;
        this.f1376f = i;
        this.f1377g = j;
    }

    @Override // p023F2.AbstractC0222a
    /* renamed from: a */
    public final long mo530a() {
        C0393p c0393p = this.f1375e;
        try {
            c0393p.f1403y.m848n(this.f1376f, this.f1377g);
            return -1L;
        } catch (IOException e) {
            c0393p.m814a(2, 2, e);
            return -1L;
        }
    }
}
