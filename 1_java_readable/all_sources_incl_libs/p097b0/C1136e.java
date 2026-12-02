package p097b0;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import p026G1.C0247h;
import p075U0.C0752e;

/* renamed from: b0.e */
/* loaded from: classes.dex */
public final class C1136e implements KeyListener {

    /* renamed from: a */
    public final KeyListener f3928a;

    /* renamed from: b */
    public final C0752e f3929b;

    public C1136e(KeyListener keyListener) {
        C0752e c0752e = new C0752e();
        this.f3928a = keyListener;
        this.f3929b = c0752e;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i) {
        this.f3928a.clearMetaKeyState(view, editable, i);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f3928a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        boolean z2;
        this.f3929b.getClass();
        if (i != 67 ? i != 112 ? false : C0247h.m587i(editable, keyEvent, true) : C0247h.m587i(editable, keyEvent, false)) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z2 = true;
        } else {
            z2 = false;
        }
        return z2 || this.f3928a.onKeyDown(view, editable, i, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f3928a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.f3928a.onKeyUp(view, editable, i, keyEvent);
    }
}
