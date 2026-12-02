package p097b0;

import android.text.Editable;
import p089Z.C0964v;

/* renamed from: b0.a */
/* loaded from: classes.dex */
public final class C1132a extends Editable.Factory {

    /* renamed from: a */
    public static final Object f3919a = new Object();

    /* renamed from: b */
    public static volatile C1132a f3920b;

    /* renamed from: c */
    public static Class f3921c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f3921c;
        return cls != null ? new C0964v(cls, charSequence) : super.newEditable(charSequence);
    }
}
