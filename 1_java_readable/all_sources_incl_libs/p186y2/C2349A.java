package p186y2;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import p167t2.AbstractRunnableC2110J;
import p167t2.C2111K;

/* renamed from: y2.A */
/* loaded from: classes.dex */
public class C2349A {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7772b = AtomicIntegerFieldUpdater.newUpdater(C2349A.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a */
    public AbstractRunnableC2110J[] f7773a;

    /* renamed from: a */
    public final void m4891a(AbstractRunnableC2110J abstractRunnableC2110J) {
        abstractRunnableC2110J.m4415d((C2111K) this);
        AbstractRunnableC2110J[] abstractRunnableC2110JArr = this.f7773a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7772b;
        if (abstractRunnableC2110JArr == null) {
            abstractRunnableC2110JArr = new AbstractRunnableC2110J[4];
            this.f7773a = abstractRunnableC2110JArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= abstractRunnableC2110JArr.length) {
            Object[] copyOf = Arrays.copyOf(abstractRunnableC2110JArr, atomicIntegerFieldUpdater.get(this) * 2);
            AbstractC1547i.m3504d("copyOf(...)", copyOf);
            abstractRunnableC2110JArr = (AbstractRunnableC2110J[]) copyOf;
            this.f7773a = abstractRunnableC2110JArr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        abstractRunnableC2110JArr[i] = abstractRunnableC2110J;
        abstractRunnableC2110J.f7010c = i;
        m4893c(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (r6.compareTo(r7) < 0) goto L18;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractRunnableC2110J m4892b(int i) {
        Object[] objArr = this.f7773a;
        AbstractC1547i.m3502b(objArr);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7772b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            m4894d(i, atomicIntegerFieldUpdater.get(this));
            int i3 = (i - 1) / 2;
            if (i > 0) {
                AbstractRunnableC2110J abstractRunnableC2110J = objArr[i];
                AbstractC1547i.m3502b(abstractRunnableC2110J);
                Object obj = objArr[i3];
                AbstractC1547i.m3502b(obj);
                if (abstractRunnableC2110J.compareTo(obj) < 0) {
                    m4894d(i, i3);
                    m4893c(i3);
                }
            }
            while (true) {
                int i4 = i * 2;
                int i5 = i4 + 1;
                if (i5 >= atomicIntegerFieldUpdater.get(this)) {
                    break;
                }
                Object[] objArr2 = this.f7773a;
                AbstractC1547i.m3502b(objArr2);
                int i6 = i4 + 2;
                if (i6 < atomicIntegerFieldUpdater.get(this)) {
                    Comparable comparable = objArr2[i6];
                    AbstractC1547i.m3502b(comparable);
                    Object obj2 = objArr2[i5];
                    AbstractC1547i.m3502b(obj2);
                }
                i6 = i5;
                Comparable comparable2 = objArr2[i];
                AbstractC1547i.m3502b(comparable2);
                Comparable comparable3 = objArr2[i6];
                AbstractC1547i.m3502b(comparable3);
                if (comparable2.compareTo(comparable3) <= 0) {
                    break;
                }
                m4894d(i, i6);
                i = i6;
            }
        }
        AbstractRunnableC2110J abstractRunnableC2110J2 = objArr[atomicIntegerFieldUpdater.get(this)];
        AbstractC1547i.m3502b(abstractRunnableC2110J2);
        abstractRunnableC2110J2.m4415d(null);
        abstractRunnableC2110J2.f7010c = -1;
        objArr[atomicIntegerFieldUpdater.get(this)] = null;
        return abstractRunnableC2110J2;
    }

    /* renamed from: c */
    public final void m4893c(int i) {
        while (i > 0) {
            AbstractRunnableC2110J[] abstractRunnableC2110JArr = this.f7773a;
            AbstractC1547i.m3502b(abstractRunnableC2110JArr);
            int i3 = (i - 1) / 2;
            AbstractRunnableC2110J abstractRunnableC2110J = abstractRunnableC2110JArr[i3];
            AbstractC1547i.m3502b(abstractRunnableC2110J);
            AbstractRunnableC2110J abstractRunnableC2110J2 = abstractRunnableC2110JArr[i];
            AbstractC1547i.m3502b(abstractRunnableC2110J2);
            if (abstractRunnableC2110J.compareTo(abstractRunnableC2110J2) <= 0) {
                return;
            }
            m4894d(i, i3);
            i = i3;
        }
    }

    /* renamed from: d */
    public final void m4894d(int i, int i3) {
        AbstractRunnableC2110J[] abstractRunnableC2110JArr = this.f7773a;
        AbstractC1547i.m3502b(abstractRunnableC2110JArr);
        AbstractRunnableC2110J abstractRunnableC2110J = abstractRunnableC2110JArr[i3];
        AbstractC1547i.m3502b(abstractRunnableC2110J);
        AbstractRunnableC2110J abstractRunnableC2110J2 = abstractRunnableC2110JArr[i];
        AbstractC1547i.m3502b(abstractRunnableC2110J2);
        abstractRunnableC2110JArr[i] = abstractRunnableC2110J;
        abstractRunnableC2110JArr[i3] = abstractRunnableC2110J2;
        abstractRunnableC2110J.f7010c = i;
        abstractRunnableC2110J2.f7010c = i3;
    }
}
