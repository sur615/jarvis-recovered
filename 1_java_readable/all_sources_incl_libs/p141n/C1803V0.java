package p141n;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p106d0.C1330B;
import p138m.InterfaceC1666k;
import p138m.MenuC1668m;

/* renamed from: n.V0 */
/* loaded from: classes.dex */
public final class C1803V0 implements InterfaceC1846n, InterfaceC1666k {

    /* renamed from: b */
    public final /* synthetic */ Toolbar f6289b;

    public /* synthetic */ C1803V0(Toolbar toolbar) {
        this.f6289b = toolbar;
    }

    @Override // p138m.InterfaceC1666k
    /* renamed from: c */
    public boolean mo3330c(MenuC1668m menuC1668m, MenuItem menuItem) {
        this.f6289b.getClass();
        return false;
    }

    @Override // p138m.InterfaceC1666k
    /* renamed from: k */
    public void mo3337k(MenuC1668m menuC1668m) {
        Toolbar toolbar = this.f6289b;
        C1840k c1840k = toolbar.f3444b.f3360u;
        if (c1840k == null || !c1840k.m4098j()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.f3433H.f886c).iterator();
            while (it.hasNext()) {
                ((C1330B) it.next()).f4813a.m3213s();
            }
        }
    }
}
