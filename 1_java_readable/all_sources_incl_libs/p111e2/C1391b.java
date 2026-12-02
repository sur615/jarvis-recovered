package p111e2;

import java.io.Serializable;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p088Y1.AbstractC0923c;

/* renamed from: e2.b */
/* loaded from: classes.dex */
public final class C1391b extends AbstractC0923c implements InterfaceC1390a, Serializable {

    /* renamed from: b */
    public final Enum[] f5089b;

    public C1391b(Enum[] enumArr) {
        AbstractC1547i.m3505e("entries", enumArr);
        this.f5089b = enumArr;
    }

    @Override // p088Y1.AbstractC0923c, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) obj;
        AbstractC1547i.m3505e("element", r5);
        int ordinal = r5.ordinal();
        Enum[] enumArr = this.f5089b;
        AbstractC1547i.m3505e("<this>", enumArr);
        return ((ordinal < 0 || ordinal >= enumArr.length) ? null : enumArr[ordinal]) == r5;
    }

    @Override // p088Y1.AbstractC0923c
    /* renamed from: f */
    public final int mo1509f() {
        return this.f5089b.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.f5089b;
        int length = enumArr.length;
        if (i < 0 || i >= length) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, length, "index: ", ", size: "));
        }
        return enumArr[i];
    }

    @Override // p088Y1.AbstractC0923c, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        AbstractC1547i.m3505e("element", r5);
        int ordinal = r5.ordinal();
        Enum[] enumArr = this.f5089b;
        AbstractC1547i.m3505e("<this>", enumArr);
        if (((ordinal < 0 || ordinal >= enumArr.length) ? null : enumArr[ordinal]) == r5) {
            return ordinal;
        }
        return -1;
    }

    @Override // p088Y1.AbstractC0923c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r22 = (Enum) obj;
        AbstractC1547i.m3505e("element", r22);
        return indexOf(r22);
    }
}
