package kotlin.jvm.internal;

import java.io.Serializable;

/* renamed from: kotlin.jvm.internal.j */
/* loaded from: classes.dex */
public abstract class AbstractC1548j implements InterfaceC1544f, Serializable {
    private final int arity;

    public AbstractC1548j(int i) {
        this.arity = i;
    }

    @Override // kotlin.jvm.internal.InterfaceC1544f
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        AbstractC1559u.f5537a.getClass();
        String m3512a = C1560v.m3512a(this);
        AbstractC1547i.m3504d("renderLambdaToString(...)", m3512a);
        return m3512a;
    }
}
