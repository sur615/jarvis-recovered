package p126i2;

import java.io.File;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC1548j;
import p055P.C0571u;
import p133k2.InterfaceC1517a;
import p133k2.InterfaceC1528l;
import p160r2.C2002f;
import p160r2.InterfaceC2003g;

/* renamed from: i2.g */
/* loaded from: classes.dex */
public final class C1495g implements InterfaceC2003g {

    /* renamed from: a */
    public final /* synthetic */ int f5472a;

    /* renamed from: b */
    public final Object f5473b;

    /* renamed from: c */
    public final Object f5474c;

    public /* synthetic */ C1495g(InterfaceC2003g interfaceC2003g, InterfaceC1528l interfaceC1528l, int i) {
        this.f5472a = i;
        this.f5473b = interfaceC2003g;
        this.f5474c = interfaceC1528l;
    }

    @Override // p160r2.InterfaceC2003g
    public final Iterator iterator() {
        switch (this.f5472a) {
            case 0:
                return new C1493e(this);
            case 1:
                return new C1493e(this, (byte) 0);
            case 2:
                return new C2002f(this);
            default:
                return new C0571u(this);
        }
    }

    public C1495g(File file) {
        this.f5472a = 0;
        EnumC1496h enumC1496h = EnumC1496h.f5475b;
        this.f5473b = file;
        this.f5474c = enumC1496h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1495g(InterfaceC1517a interfaceC1517a, InterfaceC1528l interfaceC1528l) {
        this.f5472a = 2;
        this.f5473b = (AbstractC1548j) interfaceC1517a;
        this.f5474c = interfaceC1528l;
    }
}
