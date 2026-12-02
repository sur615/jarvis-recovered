package p108d2;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1559u;
import kotlin.jvm.internal.C1560v;
import kotlin.jvm.internal.InterfaceC1544f;
import p099b2.InterfaceC1170d;

/* renamed from: d2.h */
/* loaded from: classes.dex */
public abstract class AbstractC1384h extends AbstractC1379c implements InterfaceC1544f {
    private final int arity;

    public AbstractC1384h(int i, InterfaceC1170d interfaceC1170d) {
        super(interfaceC1170d);
        this.arity = i;
    }

    @Override // kotlin.jvm.internal.InterfaceC1544f
    public int getArity() {
        return this.arity;
    }

    @Override // p108d2.AbstractC1377a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        AbstractC1559u.f5537a.getClass();
        String m3512a = C1560v.m3512a(this);
        AbstractC1547i.m3504d("renderLambdaToString(...)", m3512a);
        return m3512a;
    }
}
