package p088Y1;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p092a.AbstractC0979a;
import p133k2.InterfaceC1528l;

/* renamed from: Y1.i */
/* loaded from: classes.dex */
public abstract class AbstractC0929i extends AbstractC0935o {
    /* renamed from: A0 */
    public static List m1909A0(Iterable iterable, int i) {
        Object next;
        AbstractC1547i.m3505e("<this>", iterable);
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC0087a.m238k(i, "Requested element count ", " is less than zero.").toString());
        }
        if (i == 0) {
            return C0938r.f3124b;
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return m1913E0(iterable);
            }
            if (i == 1) {
                if (iterable instanceof List) {
                    next = m1918p0((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection is empty.");
                    }
                    next = it.next();
                }
                return AbstractC0979a.m2020C(next);
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it2 = iterable.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            arrayList.add(it2.next());
            i3++;
            if (i3 == i) {
                break;
            }
        }
        return AbstractC0930j.m1932h0(arrayList);
    }

    /* renamed from: B0 */
    public static List m1910B0(List list, int i) {
        AbstractC1547i.m3505e("<this>", list);
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC0087a.m238k(i, "Requested element count ", " is less than zero.").toString());
        }
        if (i == 0) {
            return C0938r.f3124b;
        }
        int size = list.size();
        if (i >= size) {
            return m1913E0(list);
        }
        if (i == 1) {
            return AbstractC0979a.m2020C(m1924v0(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i3 = size - i; i3 < size; i3++) {
                arrayList.add(list.get(i3));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* renamed from: C0 */
    public static final void m1911C0(Iterable iterable, AbstractCollection abstractCollection) {
        AbstractC1547i.m3505e("<this>", iterable);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* renamed from: D0 */
    public static int[] m1912D0(List list) {
        AbstractC1547i.m3505e("<this>", list);
        int[] iArr = new int[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    /* renamed from: E0 */
    public static List m1913E0(Iterable iterable) {
        ArrayList arrayList;
        AbstractC1547i.m3505e("<this>", iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return C0938r.f3124b;
            }
            if (size != 1) {
                return m1914F0(collection);
            }
            return AbstractC0979a.m2020C(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        AbstractC1547i.m3505e("<this>", iterable);
        if (iterable instanceof Collection) {
            arrayList = m1914F0((Collection) iterable);
        } else {
            ArrayList arrayList2 = new ArrayList();
            m1911C0(iterable, arrayList2);
            arrayList = arrayList2;
        }
        return AbstractC0930j.m1932h0(arrayList);
    }

    /* renamed from: F0 */
    public static ArrayList m1914F0(Collection collection) {
        AbstractC1547i.m3505e("<this>", collection);
        return new ArrayList(collection);
    }

    /* renamed from: G0 */
    public static Set m1915G0(Iterable iterable) {
        AbstractC1547i.m3505e("<this>", iterable);
        boolean z2 = iterable instanceof Collection;
        C0940t c0940t = C0940t.f3126b;
        if (!z2) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            m1911C0(iterable, linkedHashSet);
            int size = linkedHashSet.size();
            return size != 0 ? size != 1 ? linkedHashSet : AbstractC0415l.m933E0(linkedHashSet.iterator().next()) : c0940t;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return c0940t;
        }
        if (size2 == 1) {
            return AbstractC0415l.m933E0(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(AbstractC0942v.m1938u0(collection.size()));
        m1911C0(iterable, linkedHashSet2);
        return linkedHashSet2;
    }

    /* renamed from: n0 */
    public static List m1916n0(ArrayList arrayList) {
        return m1913E0(new LinkedHashSet(arrayList));
    }

    /* renamed from: o0 */
    public static List m1917o0(Iterable iterable, int i) {
        ArrayList arrayList;
        Object obj;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC0087a.m238k(i, "Requested element count ", " is less than zero.").toString());
        }
        if (i == 0) {
            return m1913E0(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i;
            if (size <= 0) {
                return C0938r.f3124b;
            }
            if (size == 1) {
                if (iterable instanceof List) {
                    obj = m1924v0((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection is empty.");
                    }
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = it.next();
                    }
                    obj = next;
                }
                return AbstractC0979a.m2020C(obj);
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i < size2) {
                        arrayList.add(((List) iterable).get(i));
                        i++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i3 = 0;
        for (Object obj2 : iterable) {
            if (i3 >= i) {
                arrayList.add(obj2);
            } else {
                i3++;
            }
        }
        return AbstractC0930j.m1932h0(arrayList);
    }

    /* renamed from: p0 */
    public static Object m1918p0(List list) {
        AbstractC1547i.m3505e("<this>", list);
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* renamed from: q0 */
    public static Object m1919q0(List list) {
        AbstractC1547i.m3505e("<this>", list);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: r0 */
    public static Object m1920r0(List list, int i) {
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    /* renamed from: s0 */
    public static final void m1921s0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC1528l interfaceC1528l) {
        AbstractC1547i.m3505e("<this>", iterable);
        AbstractC1547i.m3505e("separator", charSequence);
        AbstractC1547i.m3505e("prefix", charSequence2);
        AbstractC1547i.m3505e("postfix", charSequence3);
        AbstractC1547i.m3505e("truncated", charSequence4);
        sb.append(charSequence2);
        int i3 = 0;
        for (Object obj : iterable) {
            i3++;
            if (i3 > 1) {
                sb.append(charSequence);
            }
            if (i >= 0 && i3 > i) {
                break;
            } else {
                AbstractC0407d.m870d(sb, obj, interfaceC1528l);
            }
        }
        if (i >= 0 && i3 > i) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    /* renamed from: u0 */
    public static String m1923u0(Iterable iterable, String str, String str2, String str3, InterfaceC1528l interfaceC1528l, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? GeminiConstants.RELEASE_API_KEY : str2;
        String str6 = (i & 4) != 0 ? GeminiConstants.RELEASE_API_KEY : str3;
        if ((i & 32) != 0) {
            interfaceC1528l = null;
        }
        AbstractC1547i.m3505e("<this>", iterable);
        AbstractC1547i.m3505e("separator", str4);
        AbstractC1547i.m3505e("prefix", str5);
        AbstractC1547i.m3505e("postfix", str6);
        StringBuilder sb = new StringBuilder();
        m1921s0(iterable, sb, str4, str5, str6, -1, "...", interfaceC1528l);
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        return sb2;
    }

    /* renamed from: v0 */
    public static Object m1924v0(List list) {
        AbstractC1547i.m3505e("<this>", list);
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(AbstractC0930j.m1930f0(list));
    }

    /* renamed from: w0 */
    public static ArrayList m1925w0(Collection collection, Iterable iterable) {
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList = new ArrayList(collection2.size() + collection.size());
        arrayList.addAll(collection);
        arrayList.addAll(collection2);
        return arrayList;
    }

    /* renamed from: x0 */
    public static Object m1926x0(List list) {
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    /* renamed from: y0 */
    public static List m1927y0(List list) {
        AbstractC1547i.m3505e("<this>", list);
        if (list.size() <= 1) {
            return m1913E0(list);
        }
        Object[] array = list.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        AbstractC1547i.m3505e("<this>", comparableArr);
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return AbstractC0928h.m1899U(array);
    }

    /* renamed from: z0 */
    public static List m1928z0(ArrayList arrayList, Comparator comparator) {
        if (arrayList.size() <= 1) {
            return m1913E0(arrayList);
        }
        Object[] array = arrayList.toArray(new Object[0]);
        AbstractC1547i.m3505e("<this>", array);
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return AbstractC0928h.m1899U(array);
    }
}
