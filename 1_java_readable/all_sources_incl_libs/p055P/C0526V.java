package p055P;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.AbstractC0923c;
import p137l2.InterfaceC1649a;

/* renamed from: P.V */
/* loaded from: classes.dex */
public class C0526V implements Iterator, InterfaceC1649a {

    /* renamed from: b */
    public final /* synthetic */ int f1923b;

    /* renamed from: c */
    public int f1924c;

    /* renamed from: d */
    public final Object f1925d;

    public /* synthetic */ C0526V(int i, Object obj) {
        this.f1923b = i;
        this.f1925d = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1923b) {
            case 0:
                if (this.f1924c < ((ViewGroup) this.f1925d).getChildCount()) {
                }
                break;
            case 1:
                if (this.f1924c < ((AbstractC0923c) this.f1925d).mo1509f()) {
                }
                break;
            default:
                if (this.f1924c < ((Object[]) this.f1925d).length) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1923b) {
            case 0:
                int i = this.f1924c;
                this.f1924c = i + 1;
                View childAt = ((ViewGroup) this.f1925d).getChildAt(i);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
            case 1:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i3 = this.f1924c;
                this.f1924c = i3 + 1;
                return ((AbstractC0923c) this.f1925d).get(i3);
            default:
                try {
                    Object[] objArr = (Object[]) this.f1925d;
                    int i4 = this.f1924c;
                    this.f1924c = i4 + 1;
                    return objArr[i4];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.f1924c--;
                    throw new NoSuchElementException(e.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1923b) {
            case 0:
                int i = this.f1924c - 1;
                this.f1924c = i;
                ((ViewGroup) this.f1925d).removeViewAt(i);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0526V(Object[] objArr) {
        this.f1923b = 2;
        AbstractC1547i.m3505e("array", objArr);
        this.f1925d = objArr;
    }
}
