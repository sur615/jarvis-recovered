package p058P2;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p023F2.AbstractC0222a;
import p027G2.C0258j;

/* renamed from: P2.e */
/* loaded from: classes.dex */
public final class C0606e extends AbstractC0222a {

    /* renamed from: e */
    public final /* synthetic */ int f2075e = 0;

    /* renamed from: f */
    public final /* synthetic */ C0607f f2076f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0606e(String str, C0607f c0607f) {
        super(str, true);
        this.f2076f = c0607f;
    }

    @Override // p023F2.AbstractC0222a
    /* renamed from: a */
    public final long mo530a() {
        switch (this.f2075e) {
            case 0:
                C0607f c0607f = this.f2076f;
                try {
                    if (c0607f.m1391h()) {
                    }
                } catch (IOException e) {
                    c0607f.m1386c(e, null);
                    break;
                }
                break;
            default:
                C0258j c0258j = this.f2076f.f2084g;
                AbstractC1547i.m3502b(c0258j);
                c0258j.m636d();
                break;
        }
        return -1L;
        return -1L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0606e(C0607f c0607f) {
        super(AbstractC0087a.m243p(new StringBuilder(), c0607f.f2089l, " writer"), true);
        this.f2076f = c0607f;
    }
}
