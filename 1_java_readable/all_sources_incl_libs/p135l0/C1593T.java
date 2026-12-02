package p135l0;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: l0.T */
/* loaded from: classes.dex */
public final class C1593T {

    /* renamed from: a */
    public final /* synthetic */ int f5672a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC1595V f5673b;

    public /* synthetic */ C1593T(AbstractC1595V abstractC1595V, int i) {
        this.f5672a = i;
        this.f5673b = abstractC1595V;
    }

    /* renamed from: a */
    public final int m3563a(View view) {
        switch (this.f5672a) {
            case 0:
                C1596W c1596w = (C1596W) view.getLayoutParams();
                this.f5673b.getClass();
                return view.getRight() + ((C1596W) view.getLayoutParams()).f5694b.right + ((ViewGroup.MarginLayoutParams) c1596w).rightMargin;
            default:
                C1596W c1596w2 = (C1596W) view.getLayoutParams();
                this.f5673b.getClass();
                return view.getBottom() + ((C1596W) view.getLayoutParams()).f5694b.bottom + ((ViewGroup.MarginLayoutParams) c1596w2).bottomMargin;
        }
    }

    /* renamed from: b */
    public final int m3564b(View view) {
        switch (this.f5672a) {
            case 0:
                C1596W c1596w = (C1596W) view.getLayoutParams();
                this.f5673b.getClass();
                return (view.getLeft() - ((C1596W) view.getLayoutParams()).f5694b.left) - ((ViewGroup.MarginLayoutParams) c1596w).leftMargin;
            default:
                C1596W c1596w2 = (C1596W) view.getLayoutParams();
                this.f5673b.getClass();
                return (view.getTop() - ((C1596W) view.getLayoutParams()).f5694b.top) - ((ViewGroup.MarginLayoutParams) c1596w2).topMargin;
        }
    }

    /* renamed from: c */
    public final int m3565c() {
        switch (this.f5672a) {
            case 0:
                AbstractC1595V abstractC1595V = this.f5673b;
                return abstractC1595V.f5691n - abstractC1595V.m3580F();
            default:
                AbstractC1595V abstractC1595V2 = this.f5673b;
                return abstractC1595V2.f5692o - abstractC1595V2.m3578D();
        }
    }

    /* renamed from: d */
    public final int m3566d() {
        switch (this.f5672a) {
            case 0:
                return this.f5673b.m3579E();
            default:
                return this.f5673b.m3581G();
        }
    }
}
