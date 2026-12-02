package p106d0;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.AbstractC1023Y;
import com.jarvis.assistant.R;
import p010C1.AbstractC0087a;
import p017E0.RunnableC0181h;
import p070S2.AbstractC0730a;
import p092a.AbstractC0979a;
import p096b.DialogC1121p;
import p120h.AbstractActivityC1430i;

/* renamed from: d0.m */
/* loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC1362m extends AbstractComponentCallbacksC1369t implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: V */
    public Handler f4977V;

    /* renamed from: e0 */
    public boolean f4986e0;

    /* renamed from: g0 */
    public Dialog f4988g0;

    /* renamed from: h0 */
    public boolean f4989h0;

    /* renamed from: i0 */
    public boolean f4990i0;

    /* renamed from: j0 */
    public boolean f4991j0;

    /* renamed from: W */
    public final RunnableC0181h f4978W = new RunnableC0181h(6, this);

    /* renamed from: X */
    public final DialogInterfaceOnCancelListenerC1358i f4979X = new DialogInterfaceOnCancelListenerC1358i(this);

    /* renamed from: Y */
    public final DialogInterfaceOnDismissListenerC1359j f4980Y = new DialogInterfaceOnDismissListenerC1359j(this);

    /* renamed from: Z */
    public int f4981Z = 0;

    /* renamed from: a0 */
    public int f4982a0 = 0;

    /* renamed from: b0 */
    public boolean f4983b0 = true;

    /* renamed from: c0 */
    public boolean f4984c0 = true;

    /* renamed from: d0 */
    public int f4985d0 = -1;

    /* renamed from: f0 */
    public final C1360k f4987f0 = new C1360k(this);

    /* renamed from: k0 */
    public boolean f4992k0 = false;

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: D */
    public void mo2605D(Bundle bundle) {
        Dialog dialog = this.f4988g0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.f4981Z;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i3 = this.f4982a0;
        if (i3 != 0) {
            bundle.putInt("android:theme", i3);
        }
        boolean z2 = this.f4983b0;
        if (!z2) {
            bundle.putBoolean("android:cancelable", z2);
        }
        boolean z3 = this.f4984c0;
        if (!z3) {
            bundle.putBoolean("android:showsDialog", z3);
        }
        int i4 = this.f4985d0;
        if (i4 != -1) {
            bundle.putInt("android:backStackId", i4);
        }
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: E */
    public void mo2611E() {
        this.f5016D = true;
        Dialog dialog = this.f4988g0;
        if (dialog != null) {
            this.f4989h0 = false;
            dialog.show();
            View decorView = this.f4988g0.getWindow().getDecorView();
            AbstractC1023Y.m2219i(decorView, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            AbstractC0730a.m1568O(decorView, this);
        }
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: F */
    public void mo2612F() {
        this.f5016D = true;
        Dialog dialog = this.f4988g0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: H */
    public final void mo3264H(Bundle bundle) {
        Bundle bundle2;
        this.f5016D = true;
        if (this.f4988g0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f4988g0.onRestoreInstanceState(bundle2);
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: I */
    public final void mo3265I(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo3265I(layoutInflater, viewGroup, bundle);
        if (this.f5018F != null || this.f4988g0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f4988g0.onRestoreInstanceState(bundle2);
    }

    /* renamed from: Q */
    public final void m3266Q(boolean z2, boolean z3) {
        if (this.f4990i0) {
            return;
        }
        this.f4990i0 = true;
        this.f4991j0 = false;
        Dialog dialog = this.f4988g0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f4988g0.dismiss();
            if (!z3) {
                if (Looper.myLooper() == this.f4977V.getLooper()) {
                    onDismiss(this.f4988g0);
                } else {
                    this.f4977V.post(this.f4978W);
                }
            }
        }
        this.f4989h0 = true;
        if (this.f4985d0 >= 0) {
            C1337I m3286k = m3286k();
            int i = this.f4985d0;
            if (i < 0) {
                throw new IllegalArgumentException(AbstractC0087a.m237j(i, "Bad id: "));
            }
            m3286k.m3217w(new C1336H(m3286k, i), z2);
            this.f4985d0 = -1;
            return;
        }
        C1350a c1350a = new C1350a(m3286k());
        c1350a.f4935o = true;
        c1350a.m3254h(this);
        if (z2) {
            c1350a.m3250d(true);
        } else {
            c1350a.m3250d(false);
        }
    }

    /* renamed from: R */
    public Dialog mo435R() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new DialogC1121p(m3275K(), this.f4982a0);
    }

    /* renamed from: S */
    public void mo3267S(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: c */
    public final AbstractC0979a mo3268c() {
        return new C1361l(this, new C1365p(this));
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f4989h0) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        m3266Q(true, true);
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: s */
    public final void mo3269s() {
        this.f5016D = true;
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: u */
    public final void mo3270u(AbstractActivityC1430i abstractActivityC1430i) {
        super.mo3270u(abstractActivityC1430i);
        this.f5028P.observeForever(this.f4987f0);
        if (this.f4991j0) {
            return;
        }
        this.f4990i0 = false;
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: v */
    public void mo2608v(Bundle bundle) {
        super.mo2608v(bundle);
        this.f4977V = new Handler();
        this.f4984c0 = this.f5055x == 0;
        if (bundle != null) {
            this.f4981Z = bundle.getInt("android:style", 0);
            this.f4982a0 = bundle.getInt("android:theme", 0);
            this.f4983b0 = bundle.getBoolean("android:cancelable", true);
            this.f4984c0 = bundle.getBoolean("android:showsDialog", this.f4984c0);
            this.f4985d0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: x */
    public void mo1379x() {
        this.f5016D = true;
        Dialog dialog = this.f4988g0;
        if (dialog != null) {
            this.f4989h0 = true;
            dialog.setOnDismissListener(null);
            this.f4988g0.dismiss();
            if (!this.f4990i0) {
                onDismiss(this.f4988g0);
            }
            this.f4988g0 = null;
            this.f4992k0 = false;
        }
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: y */
    public final void mo3271y() {
        this.f5016D = true;
        if (!this.f4991j0 && !this.f4990i0) {
            this.f4990i0 = true;
        }
        this.f5028P.removeObserver(this.f4987f0);
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: z */
    public final LayoutInflater mo3272z(Bundle bundle) {
        LayoutInflater mo3272z = super.mo3272z(bundle);
        boolean z2 = this.f4984c0;
        if (!z2 || this.f4986e0) {
            if (Log.isLoggable("FragmentManager", 2)) {
                String str = "getting layout inflater for DialogFragment " + this;
                if (this.f4984c0) {
                    Log.d("FragmentManager", "mCreatingDialog = true: " + str);
                } else {
                    Log.d("FragmentManager", "mShowsDialog = false: " + str);
                }
            }
            return mo3272z;
        }
        if (z2 && !this.f4992k0) {
            try {
                this.f4986e0 = true;
                Dialog mo435R = mo435R();
                this.f4988g0 = mo435R;
                if (this.f4984c0) {
                    mo3267S(mo435R, this.f4981Z);
                    Context m3284i = m3284i();
                    if (m3284i instanceof Activity) {
                        this.f4988g0.setOwnerActivity((Activity) m3284i);
                    }
                    this.f4988g0.setCancelable(this.f4983b0);
                    this.f4988g0.setOnCancelListener(this.f4979X);
                    this.f4988g0.setOnDismissListener(this.f4980Y);
                    this.f4992k0 = true;
                } else {
                    this.f4988g0 = null;
                }
                this.f4986e0 = false;
            } catch (Throwable th) {
                this.f4986e0 = false;
                throw th;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.f4988g0;
        return dialog != null ? mo3272z.cloneInContext(dialog.getContext()) : mo3272z;
    }
}
