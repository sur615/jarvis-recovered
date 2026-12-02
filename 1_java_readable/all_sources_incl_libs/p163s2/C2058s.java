package p163s2;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p085X1.C0908d;
import p088Y1.AbstractC0929i;
import p133k2.InterfaceC1532p;
import p152p2.C1951c;

/* renamed from: s2.s */
/* loaded from: classes.dex */
public final class C2058s extends AbstractC1548j implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ int f6874b;

    /* renamed from: c */
    public final /* synthetic */ boolean f6875c;

    /* renamed from: d */
    public final /* synthetic */ Object f6876d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2058s(Object obj, boolean z2, int i) {
        super(2);
        this.f6874b = i;
        this.f6876d = obj;
        this.f6875c = z2;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i3;
        boolean z2;
        Object obj3;
        C0908d c0908d;
        Object obj4;
        switch (this.f6874b) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                int intValue = ((Number) obj2).intValue();
                AbstractC1547i.m3505e("$this$$receiver", charSequence);
                int m4285P0 = AbstractC2049j.m4285P0(charSequence, (char[]) this.f6876d, intValue, this.f6875c);
                if (m4285P0 < 0) {
                    return null;
                }
                return new C0908d(Integer.valueOf(m4285P0), 1);
            default:
                CharSequence charSequence2 = (CharSequence) obj;
                int intValue2 = ((Number) obj2).intValue();
                AbstractC1547i.m3505e("$this$$receiver", charSequence2);
                List list = (List) this.f6876d;
                boolean z3 = this.f6875c;
                if (z3 || list.size() != 1) {
                    if (intValue2 < 0) {
                        intValue2 = 0;
                    }
                    C1951c c1951c = new C1951c(intValue2, charSequence2.length(), 1);
                    boolean z4 = charSequence2 instanceof String;
                    int i4 = c1951c.f6615d;
                    int i5 = c1951c.f6614c;
                    if (z4) {
                        if ((i4 > 0 && intValue2 <= i5) || (i4 < 0 && i5 <= intValue2)) {
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj4 = it.next();
                                        String str = (String) obj4;
                                        if (AbstractC2057r.m4309A0(0, intValue2, str.length(), str, (String) charSequence2, z3)) {
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                }
                                String str2 = (String) obj4;
                                if (str2 != null) {
                                    c0908d = new C0908d(Integer.valueOf(intValue2), str2);
                                } else if (intValue2 != i5) {
                                    intValue2 += i4;
                                }
                            }
                        }
                        c0908d = null;
                    } else {
                        if ((i4 > 0 && intValue2 <= i5) || (i4 < 0 && i5 <= intValue2)) {
                            int i6 = intValue2;
                            while (true) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj3 = it2.next();
                                        String str3 = (String) obj3;
                                        i = i5;
                                        i3 = i4;
                                        z2 = z3;
                                        if (!AbstractC2049j.m4291V0(str3, 0, charSequence2, i6, str3.length(), z3)) {
                                            z3 = z2;
                                            i5 = i;
                                            i4 = i3;
                                        }
                                    } else {
                                        i = i5;
                                        i3 = i4;
                                        z2 = z3;
                                        obj3 = null;
                                    }
                                }
                                String str4 = (String) obj3;
                                if (str4 != null) {
                                    c0908d = new C0908d(Integer.valueOf(i6), str4);
                                } else if (i6 != i) {
                                    i6 += i3;
                                    z3 = z2;
                                    i5 = i;
                                    i4 = i3;
                                }
                            }
                        }
                        c0908d = null;
                    }
                } else {
                    String str5 = (String) AbstractC0929i.m1926x0(list);
                    int m4284O0 = AbstractC2049j.m4284O0(charSequence2, str5, intValue2, false, 4);
                    if (m4284O0 >= 0) {
                        c0908d = new C0908d(Integer.valueOf(m4284O0), str5);
                    }
                    c0908d = null;
                }
                if (c0908d == null) {
                    return null;
                }
                return new C0908d(c0908d.f3059b, Integer.valueOf(((String) c0908d.f3060c).length()));
        }
    }
}
