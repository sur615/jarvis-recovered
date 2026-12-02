package p078V0;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import p040K2.AbstractC0407d;

/* renamed from: V0.a */
/* loaded from: classes.dex */
public final class C0795a extends AbstractC0407d {

    /* renamed from: f */
    public final /* synthetic */ int f2605f;

    /* renamed from: g */
    public final SideSheetBehavior f2606g;

    public /* synthetic */ C0795a(SideSheetBehavior sideSheetBehavior, int i) {
        this.f2605f = i;
        this.f2606g = sideSheetBehavior;
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: D */
    public final int mo898D(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f2605f) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: H */
    public final int mo900H() {
        switch (this.f2605f) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f2606g;
                return Math.max(0, sideSheetBehavior.f4307n + sideSheetBehavior.f4308o);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f2606g;
                return Math.max(0, (sideSheetBehavior2.f4306m - sideSheetBehavior2.f4305l) - sideSheetBehavior2.f4308o);
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: I */
    public final int mo901I() {
        switch (this.f2605f) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f2606g;
                return (-sideSheetBehavior.f4305l) - sideSheetBehavior.f4308o;
            default:
                return this.f2606g.f4306m;
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: K */
    public final int mo902K() {
        switch (this.f2605f) {
            case 0:
                return this.f2606g.f4308o;
            default:
                return this.f2606g.f4306m;
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: L */
    public final int mo903L() {
        switch (this.f2605f) {
            case 0:
                return -this.f2606g.f4305l;
            default:
                return mo900H();
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: M */
    public final int mo904M(View view) {
        switch (this.f2605f) {
            case 0:
                return view.getRight() + this.f2606g.f4308o;
            default:
                return view.getLeft() - this.f2606g.f4308o;
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: N */
    public final int mo905N(CoordinatorLayout coordinatorLayout) {
        switch (this.f2605f) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: O */
    public final int mo906O() {
        switch (this.f2605f) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: T */
    public final boolean mo908T(float f3) {
        switch (this.f2605f) {
            case 0:
                if (f3 > 0.0f) {
                }
                break;
            default:
                if (f3 < 0.0f) {
                }
                break;
        }
        return false;
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: X */
    public final boolean mo909X(View view) {
        switch (this.f2605f) {
            case 0:
                if (view.getRight() < (mo900H() - mo901I()) / 2) {
                }
                break;
            default:
                if (view.getLeft() > (mo900H() + this.f2606g.f4306m) / 2) {
                }
                break;
        }
        return false;
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: Z */
    public final boolean mo910Z(float f3, float f4) {
        switch (this.f2605f) {
            case 0:
                if (Math.abs(f3) > Math.abs(f4)) {
                    float abs = Math.abs(f3);
                    this.f2606g.getClass();
                    if (abs > 500) {
                    }
                }
                break;
            default:
                if (Math.abs(f3) > Math.abs(f4)) {
                    float abs2 = Math.abs(f3);
                    this.f2606g.getClass();
                    if (abs2 > 500) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: f */
    public final int mo913f(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f2605f) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: g */
    public final float mo914g(int i) {
        switch (this.f2605f) {
            case 0:
                float mo901I = mo901I();
                return (i - mo901I) / (mo900H() - mo901I);
            default:
                float f3 = this.f2606g.f4306m;
                return (f3 - i) / (f3 - mo900H());
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: o0 */
    public final boolean mo916o0(View view, float f3) {
        switch (this.f2605f) {
            case 0:
                float left = view.getLeft();
                SideSheetBehavior sideSheetBehavior = this.f2606g;
                float abs = Math.abs((f3 * sideSheetBehavior.f4304k) + left);
                sideSheetBehavior.getClass();
                if (abs > 0.5f) {
                }
                break;
            default:
                float right = view.getRight();
                SideSheetBehavior sideSheetBehavior2 = this.f2606g;
                float abs2 = Math.abs((f3 * sideSheetBehavior2.f4304k) + right);
                sideSheetBehavior2.getClass();
                if (abs2 > 0.5f) {
                }
                break;
        }
        return false;
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: r0 */
    public final void mo918r0(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        switch (this.f2605f) {
            case 0:
                marginLayoutParams.leftMargin = i;
                break;
            default:
                marginLayoutParams.rightMargin = i;
                break;
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: s0 */
    public final void mo919s0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i3) {
        switch (this.f2605f) {
            case 0:
                if (i <= this.f2606g.f4306m) {
                    marginLayoutParams.leftMargin = i3;
                    break;
                }
                break;
            default:
                int i4 = this.f2606g.f4306m;
                if (i <= i4) {
                    marginLayoutParams.rightMargin = i4 - i;
                    break;
                }
                break;
        }
    }
}
