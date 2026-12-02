package p089Z;

import android.os.Build;
import java.util.ArrayList;
import p004B.C0040j;
import p026G1.C0247h;
import p040K2.AbstractC0407d;
import p045M.RunnableC0455a;
import p092a.AbstractC0979a;

/* renamed from: Z.e */
/* loaded from: classes.dex */
public final class C0947e extends AbstractC0979a {

    /* renamed from: g */
    public final /* synthetic */ C0948f f3132g;

    public C0947e(C0948f c0948f) {
        this.f3132g = c0948f;
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: G */
    public final void mo1943G(Throwable th) {
        this.f3132g.f3133a.m1968d(th);
    }

    @Override // p092a.AbstractC0979a
    /* renamed from: J */
    public final void mo1944J(C0040j c0040j) {
        C0948f c0948f = this.f3132g;
        c0948f.f3135c = c0040j;
        C0040j c0040j2 = c0948f.f3135c;
        C0952j c0952j = c0948f.f3133a;
        c0948f.f3134b = new C0247h(c0040j2, c0952j.f3148g, c0952j.f3150i, Build.VERSION.SDK_INT >= 34 ? AbstractC0956n.m1971a() : AbstractC0407d.m862G());
        C0952j c0952j2 = c0948f.f3133a;
        c0952j2.getClass();
        ArrayList arrayList = new ArrayList();
        c0952j2.f3142a.writeLock().lock();
        try {
            c0952j2.f3144c = 1;
            arrayList.addAll(c0952j2.f3143b);
            c0952j2.f3143b.clear();
            c0952j2.f3142a.writeLock().unlock();
            c0952j2.f3145d.post(new RunnableC0455a(arrayList, c0952j2.f3144c, (Throwable) null));
        } catch (Throwable th) {
            c0952j2.f3142a.writeLock().unlock();
            throw th;
        }
    }
}
