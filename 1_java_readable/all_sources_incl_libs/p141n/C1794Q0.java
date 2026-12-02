package p141n;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import p165t0.AbstractC2095v;
import p165t0.C2077d;

/* renamed from: n.Q0 */
/* loaded from: classes.dex */
public final class C1794Q0 extends Property {

    /* renamed from: a */
    public final /* synthetic */ int f6265a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1794Q0(Class cls, String str, int i) {
        super(cls, str);
        this.f6265a = i;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f6265a) {
            case 0:
                return Float.valueOf(((SwitchCompat) obj).f3383A);
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return null;
            case 6:
                return Float.valueOf(AbstractC2095v.f6992a.mo4334b((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f6265a) {
            case 0:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 1:
                C2077d c2077d = (C2077d) obj;
                PointF pointF = (PointF) obj2;
                c2077d.getClass();
                c2077d.f6925a = Math.round(pointF.x);
                int round = Math.round(pointF.y);
                c2077d.f6926b = round;
                int i = c2077d.f6930f + 1;
                c2077d.f6930f = i;
                if (i == c2077d.f6931g) {
                    AbstractC2095v.m4390a(c2077d.f6929e, c2077d.f6925a, round, c2077d.f6927c, c2077d.f6928d);
                    c2077d.f6930f = 0;
                    c2077d.f6931g = 0;
                    break;
                }
                break;
            case 2:
                C2077d c2077d2 = (C2077d) obj;
                PointF pointF2 = (PointF) obj2;
                c2077d2.getClass();
                c2077d2.f6927c = Math.round(pointF2.x);
                int round2 = Math.round(pointF2.y);
                c2077d2.f6928d = round2;
                int i3 = c2077d2.f6931g + 1;
                c2077d2.f6931g = i3;
                if (c2077d2.f6930f == i3) {
                    AbstractC2095v.m4390a(c2077d2.f6929e, c2077d2.f6925a, c2077d2.f6926b, c2077d2.f6927c, round2);
                    c2077d2.f6930f = 0;
                    c2077d2.f6931g = 0;
                    break;
                }
                break;
            case 3:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                AbstractC2095v.m4390a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 4:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                AbstractC2095v.m4390a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 5:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int round3 = Math.round(pointF5.x);
                int round4 = Math.round(pointF5.y);
                AbstractC2095v.m4390a(view3, round3, round4, view3.getWidth() + round3, view3.getHeight() + round4);
                break;
            case 6:
                float floatValue = ((Float) obj2).floatValue();
                AbstractC2095v.f6992a.mo4335c((View) obj, floatValue);
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
