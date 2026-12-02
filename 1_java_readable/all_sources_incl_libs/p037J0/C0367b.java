package p037J0;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import p040K2.AbstractC0415l;
import p052O0.C0494i;
import p052O0.InterfaceC0493h;

/* renamed from: J0.b */
/* loaded from: classes.dex */
public final class C0367b extends AbstractC0415l {

    /* renamed from: c */
    public final /* synthetic */ int f1248c;

    /* renamed from: d */
    public final /* synthetic */ Object f1249d;

    public /* synthetic */ C0367b(int i, Object obj) {
        this.f1248c = i;
        this.f1249d = obj;
    }

    /* renamed from: K0 */
    private final void m739K0(int i) {
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: q0 */
    public final void mo740q0(int i) {
        switch (this.f1248c) {
            case 0:
                break;
            default:
                C0494i c0494i = (C0494i) this.f1249d;
                c0494i.f1863d = true;
                InterfaceC0493h interfaceC0493h = (InterfaceC0493h) c0494i.f1864e.get();
                if (interfaceC0493h != null) {
                    C0371f c0371f = (C0371f) interfaceC0493h;
                    c0371f.m776y();
                    c0371f.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: r0 */
    public final void mo741r0(Typeface typeface, boolean z2) {
        switch (this.f1248c) {
            case 0:
                Chip chip = (Chip) this.f1249d;
                C0371f c0371f = chip.f4159f;
                chip.setText(c0371f.f1261D0 ? c0371f.f1264F : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z2) {
                    C0494i c0494i = (C0494i) this.f1249d;
                    c0494i.f1863d = true;
                    InterfaceC0493h interfaceC0493h = (InterfaceC0493h) c0494i.f1864e.get();
                    if (interfaceC0493h != null) {
                        C0371f c0371f2 = (C0371f) interfaceC0493h;
                        c0371f2.m776y();
                        c0371f2.invalidateSelf();
                        break;
                    }
                }
                break;
        }
    }
}
