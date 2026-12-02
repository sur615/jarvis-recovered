package p138m;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p141n.AbstractViewOnTouchListenerC1861u0;
import p141n.C1830g;
import p141n.C1833h;
import p141n.C1838j;
import p141n.C1840k;

/* renamed from: m.b */
/* loaded from: classes.dex */
public final class C1657b extends AbstractViewOnTouchListenerC1861u0 {

    /* renamed from: k */
    public final /* synthetic */ int f5991k = 0;

    /* renamed from: l */
    public final /* synthetic */ View f5992l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1657b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f5992l = actionMenuItemView;
    }

    @Override // p141n.AbstractViewOnTouchListenerC1861u0
    /* renamed from: b */
    public final InterfaceC1653C mo3742b() {
        C1830g c1830g;
        switch (this.f5991k) {
            case 0:
                AbstractC1658c abstractC1658c = ((ActionMenuItemView) this.f5992l).f3270n;
                if (abstractC1658c == null || (c1830g = ((C1833h) abstractC1658c).f6348a.f6380u) == null) {
                    return null;
                }
                return c1830g.m3775a();
            default:
                C1830g c1830g2 = ((C1838j) this.f5992l).f6354e.f6379t;
                if (c1830g2 == null) {
                    return null;
                }
                return c1830g2.m3775a();
        }
    }

    @Override // p141n.AbstractViewOnTouchListenerC1861u0
    /* renamed from: c */
    public final boolean mo3743c() {
        InterfaceC1653C mo3742b;
        switch (this.f5991k) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f5992l;
                InterfaceC1667l interfaceC1667l = actionMenuItemView.f3268l;
                return interfaceC1667l != null && interfaceC1667l.mo2098c(actionMenuItemView.f3265i) && (mo3742b = mo3742b()) != null && mo3742b.mo3717b();
            default:
                ((C1838j) this.f5992l).f6354e.m4099l();
                return true;
        }
    }

    @Override // p141n.AbstractViewOnTouchListenerC1861u0
    /* renamed from: d */
    public boolean mo3744d() {
        switch (this.f5991k) {
            case 1:
                C1840k c1840k = ((C1838j) this.f5992l).f6354e;
                if (c1840k.f6381v != null) {
                    return false;
                }
                c1840k.m4097e();
                return true;
            default:
                return super.mo3744d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1657b(C1838j c1838j, C1838j c1838j2) {
        super(c1838j2);
        this.f5992l = c1838j;
    }
}
