package p141n;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import p017E0.C0178e;
import p120h.C1423b;
import p120h.DialogInterfaceC1427f;

/* renamed from: n.I */
/* loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC1777I implements InterfaceC1787N, DialogInterface.OnClickListener {

    /* renamed from: b */
    public DialogInterfaceC1427f f6216b;

    /* renamed from: c */
    public C1779J f6217c;

    /* renamed from: d */
    public CharSequence f6218d;

    /* renamed from: e */
    public final /* synthetic */ C1789O f6219e;

    public DialogInterfaceOnClickListenerC1777I(C1789O c1789o) {
        this.f6219e = c1789o;
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: a */
    public final void mo4021a(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: b */
    public final boolean mo4022b() {
        DialogInterfaceC1427f dialogInterfaceC1427f = this.f6216b;
        if (dialogInterfaceC1427f != null) {
            return dialogInterfaceC1427f.isShowing();
        }
        return false;
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: c */
    public final int mo4023c() {
        return 0;
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: d */
    public final void mo4024d(int i, int i3) {
        if (this.f6217c == null) {
            return;
        }
        C1789O c1789o = this.f6219e;
        C0178e c0178e = new C0178e(c1789o.getPopupContext());
        CharSequence charSequence = this.f6218d;
        C1423b c1423b = (C1423b) c0178e.f654c;
        if (charSequence != null) {
            c1423b.f5273d = charSequence;
        }
        C1779J c1779j = this.f6217c;
        int selectedItemPosition = c1789o.getSelectedItemPosition();
        c1423b.f5284o = c1779j;
        c1423b.f5285p = this;
        c1423b.f5288s = selectedItemPosition;
        c1423b.f5287r = true;
        DialogInterfaceC1427f mo421a = c0178e.mo421a();
        this.f6216b = mo421a;
        AlertController$RecycleListView alertController$RecycleListView = mo421a.f5322g.f5301f;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i3);
        this.f6216b.show();
    }

    @Override // p141n.InterfaceC1787N
    public final void dismiss() {
        DialogInterfaceC1427f dialogInterfaceC1427f = this.f6216b;
        if (dialogInterfaceC1427f != null) {
            dialogInterfaceC1427f.dismiss();
            this.f6216b = null;
        }
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: f */
    public final int mo4025f() {
        return 0;
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: h */
    public final Drawable mo4026h() {
        return null;
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: i */
    public final CharSequence mo4027i() {
        return this.f6218d;
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: k */
    public final void mo4028k(CharSequence charSequence) {
        this.f6218d = charSequence;
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: m */
    public final void mo4029m(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: n */
    public final void mo4030n(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: o */
    public final void mo4012o(ListAdapter listAdapter) {
        this.f6217c = (C1779J) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C1789O c1789o = this.f6219e;
        c1789o.setSelection(i);
        if (c1789o.getOnItemClickListener() != null) {
            c1789o.performItemClick(null, i, this.f6217c.getItemId(i));
        }
        dismiss();
    }

    @Override // p141n.InterfaceC1787N
    /* renamed from: p */
    public final void mo4031p(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }
}
