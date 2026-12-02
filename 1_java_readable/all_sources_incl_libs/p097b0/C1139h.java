package p097b0;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;
import p089Z.AbstractC0950h;

/* renamed from: b0.h */
/* loaded from: classes.dex */
public final class C1139h extends AbstractC0950h {

    /* renamed from: a */
    public final /* synthetic */ int f3934a = 0;

    /* renamed from: b */
    public final WeakReference f3935b;

    public C1139h(EditText editText) {
        this.f3935b = new WeakReference(editText);
    }

    @Override // p089Z.AbstractC0950h
    /* renamed from: a */
    public void mo1963a() {
        switch (this.f3934a) {
            case 1:
                SwitchCompat switchCompat = (SwitchCompat) this.f3935b.get();
                if (switchCompat != null) {
                    switchCompat.m2123c();
                    break;
                }
                break;
        }
    }

    @Override // p089Z.AbstractC0950h
    /* renamed from: b */
    public final void mo1964b() {
        switch (this.f3934a) {
            case 0:
                C1140i.m2488a((EditText) this.f3935b.get(), 1);
                break;
            default:
                SwitchCompat switchCompat = (SwitchCompat) this.f3935b.get();
                if (switchCompat != null) {
                    switchCompat.m2123c();
                    break;
                }
                break;
        }
    }

    public C1139h(SwitchCompat switchCompat) {
        this.f3935b = new WeakReference(switchCompat);
    }
}
