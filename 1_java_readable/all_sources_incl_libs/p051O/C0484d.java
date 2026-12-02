package p051O;

/* renamed from: O.d */
/* loaded from: classes.dex */
public final class C0484d extends C0483c {

    /* renamed from: c */
    public final Object f1779c;

    public C0484d() {
        super(12);
        this.f1779c = new Object();
    }

    @Override // p051O.C0483c
    /* renamed from: a */
    public final Object mo1089a() {
        Object mo1089a;
        synchronized (this.f1779c) {
            mo1089a = super.mo1089a();
        }
        return mo1089a;
    }

    @Override // p051O.C0483c
    /* renamed from: c */
    public final boolean mo1091c(Object obj) {
        boolean mo1091c;
        synchronized (this.f1779c) {
            mo1091c = super.mo1091c(obj);
        }
        return mo1091c;
    }
}
