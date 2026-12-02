package p141n;

import android.content.Context;
import android.view.View;
import com.jarvis.assistant.R;
import p135l0.C1606d;
import p138m.AbstractC1676u;
import p138m.C1678w;
import p138m.MenuC1668m;
import p138m.SubMenuC1655E;

/* renamed from: n.g */
/* loaded from: classes.dex */
public final class C1830g extends C1678w {

    /* renamed from: l */
    public final /* synthetic */ int f6346l = 0;

    /* renamed from: m */
    public final /* synthetic */ C1840k f6347m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1830g(C1840k c1840k, Context context, MenuC1668m menuC1668m, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, menuC1668m, true);
        this.f6347m = c1840k;
        this.f6115f = 8388613;
        C1606d c1606d = c1840k.f6383x;
        this.f6117h = c1606d;
        AbstractC1676u abstractC1676u = this.f6118i;
        if (abstractC1676u != null) {
            abstractC1676u.mo3724i(c1606d);
        }
    }

    @Override // p138m.C1678w
    /* renamed from: c */
    public final void mo3777c() {
        switch (this.f6346l) {
            case 0:
                C1840k c1840k = this.f6347m;
                c1840k.f6380u = null;
                c1840k.getClass();
                super.mo3777c();
                break;
            default:
                C1840k c1840k2 = this.f6347m;
                MenuC1668m menuC1668m = c1840k2.f6363d;
                if (menuC1668m != null) {
                    menuC1668m.m3755c(true);
                }
                c1840k2.f6379t = null;
                super.mo3777c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1830g(C1840k c1840k, Context context, SubMenuC1655E subMenuC1655E, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, subMenuC1655E, false);
        this.f6347m = c1840k;
        if (!subMenuC1655E.f5973A.m3771f()) {
            View view2 = c1840k.f6369j;
            this.f6114e = view2 == null ? (View) c1840k.f6368i : view2;
        }
        C1606d c1606d = c1840k.f6383x;
        this.f6117h = c1606d;
        AbstractC1676u abstractC1676u = this.f6118i;
        if (abstractC1676u != null) {
            abstractC1676u.mo3724i(c1606d);
        }
    }
}
