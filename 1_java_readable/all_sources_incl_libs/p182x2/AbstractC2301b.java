package p182x2;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC1547i;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;

/* renamed from: x2.b */
/* loaded from: classes.dex */
public abstract class AbstractC2301b {

    /* renamed from: b */
    public AbstractC2303d[] f7687b;

    /* renamed from: c */
    public int f7688c;

    /* renamed from: d */
    public int f7689d;

    /* renamed from: b */
    public final AbstractC2303d m4841b() {
        AbstractC2303d abstractC2303d;
        synchronized (this) {
            try {
                AbstractC2303d[] abstractC2303dArr = this.f7687b;
                if (abstractC2303dArr == null) {
                    abstractC2303dArr = mo4730d();
                    this.f7687b = abstractC2303dArr;
                } else if (this.f7688c >= abstractC2303dArr.length) {
                    Object[] copyOf = Arrays.copyOf(abstractC2303dArr, abstractC2303dArr.length * 2);
                    AbstractC1547i.m3504d("copyOf(...)", copyOf);
                    this.f7687b = (AbstractC2303d[]) copyOf;
                    abstractC2303dArr = (AbstractC2303d[]) copyOf;
                }
                int i = this.f7689d;
                do {
                    abstractC2303d = abstractC2303dArr[i];
                    if (abstractC2303d == null) {
                        abstractC2303d = mo4729c();
                        abstractC2303dArr[i] = abstractC2303d;
                    }
                    i++;
                    if (i >= abstractC2303dArr.length) {
                        i = 0;
                    }
                } while (!abstractC2303d.mo4748a(this));
                this.f7689d = i;
                this.f7688c++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC2303d;
    }

    /* renamed from: c */
    public abstract AbstractC2303d mo4729c();

    /* renamed from: d */
    public abstract AbstractC2303d[] mo4730d();

    /* renamed from: e */
    public final void m4842e(AbstractC2303d abstractC2303d) {
        int i;
        InterfaceC1170d[] mo4749b;
        synchronized (this) {
            try {
                int i3 = this.f7688c - 1;
                this.f7688c = i3;
                if (i3 == 0) {
                    this.f7689d = 0;
                }
                AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>", abstractC2303d);
                mo4749b = abstractC2303d.mo4749b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC1170d interfaceC1170d : mo4749b) {
            if (interfaceC1170d != null) {
                interfaceC1170d.resumeWith(C0914j.f3069a);
            }
        }
    }
}
