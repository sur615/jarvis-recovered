package p089Z;

import java.util.concurrent.ThreadPoolExecutor;
import p004B.C0040j;
import p092a.AbstractC0979a;

/* renamed from: Z.l */
/* loaded from: classes.dex */
public final class C0954l extends AbstractC0979a {

    /* renamed from: g */
    public final /* synthetic */ AbstractC0979a f3153g;

    /* renamed from: h */
    public final /* synthetic */ ThreadPoolExecutor f3154h;

    public C0954l(AbstractC0979a abstractC0979a, ThreadPoolExecutor threadPoolExecutor) {
        this.f3153g = abstractC0979a;
        this.f3154h = threadPoolExecutor;
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: G */
    public final void mo1943G(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f3154h;
        try {
            this.f3153g.mo1943G(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: J */
    public final void mo1944J(C0040j c0040j) {
        ThreadPoolExecutor threadPoolExecutor = this.f3154h;
        try {
            this.f3153g.mo1944J(c0040j);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
