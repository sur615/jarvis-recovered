package p039J2;

import java.io.IOException;
import java.util.List;
import p023F2.AbstractC0222a;

/* renamed from: J2.m */
/* loaded from: classes.dex */
public final class C0390m extends AbstractC0222a {

    /* renamed from: e */
    public final /* synthetic */ int f1369e = 1;

    /* renamed from: f */
    public final /* synthetic */ C0393p f1370f;

    /* renamed from: g */
    public final /* synthetic */ int f1371g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0390m(String str, C0393p c0393p, int i, List list) {
        super(str, true);
        this.f1370f = c0393p;
        this.f1371g = i;
    }

    @Override // p023F2.AbstractC0222a
    /* renamed from: a */
    public final long mo530a() {
        switch (this.f1369e) {
            case 0:
                this.f1370f.f1390l.getClass();
                try {
                    this.f1370f.f1403y.m847m(this.f1371g, 9);
                    synchronized (this.f1370f) {
                        this.f1370f.f1379A.remove(Integer.valueOf(this.f1371g));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            default:
                this.f1370f.f1390l.getClass();
                try {
                    this.f1370f.f1403y.m847m(this.f1371g, 9);
                    synchronized (this.f1370f) {
                        this.f1370f.f1379A.remove(Integer.valueOf(this.f1371g));
                    }
                    return -1L;
                } catch (IOException unused2) {
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0390m(String str, C0393p c0393p, int i, List list, boolean z2) {
        super(str, true);
        this.f1370f = c0393p;
        this.f1371g = i;
    }
}
