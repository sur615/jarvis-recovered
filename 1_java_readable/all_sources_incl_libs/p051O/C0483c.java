package p051O;

import com.sun.jna.Function;
import kotlin.jvm.internal.AbstractC1547i;
import p168u.C2176b;

/* renamed from: O.c */
/* loaded from: classes.dex */
public class C0483c {

    /* renamed from: a */
    public final Object[] f1777a;

    /* renamed from: b */
    public int f1778b;

    public C0483c(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f1777a = new Object[i];
    }

    /* renamed from: a */
    public Object mo1089a() {
        int i = this.f1778b;
        if (i <= 0) {
            return null;
        }
        int i3 = i - 1;
        Object[] objArr = this.f1777a;
        Object obj = objArr[i3];
        AbstractC1547i.m3503c("null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool", obj);
        objArr[i3] = null;
        this.f1778b--;
        return obj;
    }

    /* renamed from: b */
    public void m1090b(C2176b c2176b) {
        int i = this.f1778b;
        Object[] objArr = this.f1777a;
        if (i < objArr.length) {
            objArr[i] = c2176b;
            this.f1778b = i + 1;
        }
    }

    /* renamed from: c */
    public boolean mo1091c(Object obj) {
        Object[] objArr;
        boolean z2;
        AbstractC1547i.m3505e("instance", obj);
        int i = this.f1778b;
        int i3 = 0;
        while (true) {
            objArr = this.f1777a;
            if (i3 >= i) {
                z2 = false;
                break;
            }
            if (objArr[i3] == obj) {
                z2 = true;
                break;
            }
            i3++;
        }
        if (z2) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i4 = this.f1778b;
        if (i4 >= objArr.length) {
            return false;
        }
        objArr[i4] = obj;
        this.f1778b = i4 + 1;
        return true;
    }

    public C0483c() {
        this.f1777a = new Object[Function.MAX_NARGS];
    }
}
