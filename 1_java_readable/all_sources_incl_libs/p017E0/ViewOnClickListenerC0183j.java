package p017E0;

import android.R;
import android.content.res.TypedArray;
import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.datepicker.C1202j;
import p120h.C1426e;
import p134l.AbstractC1562a;
import p138m.C1670o;
import p141n.C1807X0;

/* renamed from: E0.j */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC0183j implements View.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ int f667b;

    /* renamed from: c */
    public final /* synthetic */ Object f668c;

    public /* synthetic */ ViewOnClickListenerC0183j(int i, Object obj) {
        this.f667b = i;
        this.f668c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        switch (this.f667b) {
            case 0:
                DialogC0188o dialogC0188o = (DialogC0188o) this.f668c;
                if (dialogC0188o.f681k && dialogC0188o.isShowing()) {
                    if (!dialogC0188o.f683m) {
                        TypedArray obtainStyledAttributes = dialogC0188o.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        dialogC0188o.f682l = obtainStyledAttributes.getBoolean(0, true);
                        obtainStyledAttributes.recycle();
                        dialogC0188o.f683m = true;
                    }
                    if (dialogC0188o.f682l) {
                        dialogC0188o.cancel();
                        break;
                    }
                }
                break;
            case 1:
                C1202j c1202j = (C1202j) this.f668c;
                int i = c1202j.f4205Z;
                if (i != 2) {
                    if (i == 1) {
                        c1202j.m2607R(2);
                        break;
                    }
                } else {
                    c1202j.m2607R(1);
                    break;
                }
                break;
            case 2:
                C1426e c1426e = (C1426e) this.f668c;
                Message obtain = (view != c1426e.f5304i || (message3 = c1426e.f5306k) == null) ? (view != c1426e.f5307l || (message2 = c1426e.f5309n) == null) ? (view != c1426e.f5310o || (message = c1426e.f5312q) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
                if (obtain != null) {
                    obtain.sendToTarget();
                }
                c1426e.f5294E.obtainMessage(1, c1426e.f5297b).sendToTarget();
                break;
            case 3:
                ((AbstractC1562a) this.f668c).mo3357a();
                break;
            default:
                C1807X0 c1807x0 = ((Toolbar) this.f668c).f3438M;
                C1670o c1670o = c1807x0 == null ? null : c1807x0.f6292c;
                if (c1670o != null) {
                    c1670o.collapseActionView();
                    break;
                }
                break;
        }
    }
}
