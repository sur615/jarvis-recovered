package androidx.room;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1558t;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0415l;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0931k;
import p088Y1.AbstractC0935o;
import p088Y1.C0938r;
import p091Z1.C0970a;
import p091Z1.C0972c;
import p091Z1.C0978i;
import p092a.AbstractC0979a;
import p133k2.InterfaceC1528l;
import p133k2.InterfaceC1533q;
import p152p2.C1950b;
import p152p2.C1951c;

/* loaded from: classes.dex */
public final class AmbiguousColumnResolver {
    public static final AmbiguousColumnResolver INSTANCE = new AmbiguousColumnResolver();

    public static final class Match {
        private final List<Integer> resultIndices;
        private final C1951c resultRange;

        public Match(C1951c c1951c, List<Integer> list) {
            AbstractC1547i.m3505e("resultRange", c1951c);
            AbstractC1547i.m3505e("resultIndices", list);
            this.resultRange = c1951c;
            this.resultIndices = list;
        }

        public final List<Integer> getResultIndices() {
            return this.resultIndices;
        }

        public final C1951c getResultRange() {
            return this.resultRange;
        }
    }

    public static final class ResultColumn {
        private final int index;
        private final String name;

        public ResultColumn(String str, int i) {
            AbstractC1547i.m3505e("name", str);
            this.name = str;
            this.index = i;
        }

        public static /* synthetic */ ResultColumn copy$default(ResultColumn resultColumn, String str, int i, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = resultColumn.name;
            }
            if ((i3 & 2) != 0) {
                i = resultColumn.index;
            }
            return resultColumn.copy(str, i);
        }

        public final String component1() {
            return this.name;
        }

        public final int component2() {
            return this.index;
        }

        public final ResultColumn copy(String str, int i) {
            AbstractC1547i.m3505e("name", str);
            return new ResultColumn(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResultColumn)) {
                return false;
            }
            ResultColumn resultColumn = (ResultColumn) obj;
            return AbstractC1547i.m3501a(this.name, resultColumn.name) && this.index == resultColumn.index;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return Integer.hashCode(this.index) + (this.name.hashCode() * 31);
        }

        public String toString() {
            return "ResultColumn(name=" + this.name + ", index=" + this.index + ')';
        }
    }

    public static final class Solution implements Comparable<Solution> {
        public static final Companion Companion = new Companion(null);
        private static final Solution NO_SOLUTION = new Solution(C0938r.f3124b, Integer.MAX_VALUE, Integer.MAX_VALUE);
        private final int coverageOffset;
        private final List<Match> matches;
        private final int overlaps;

        public static final class Companion {
            public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
                this();
            }

            public final Solution build(List<Match> list) {
                AbstractC1547i.m3505e("matches", list);
                int i = 0;
                int i3 = 0;
                for (Match match : list) {
                    i3 += ((match.getResultRange().f6614c - match.getResultRange().f6613b) + 1) - match.getResultIndices().size();
                }
                Iterator<T> it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                int i4 = ((Match) it.next()).getResultRange().f6613b;
                while (it.hasNext()) {
                    int i5 = ((Match) it.next()).getResultRange().f6613b;
                    if (i4 > i5) {
                        i4 = i5;
                    }
                }
                Iterator<T> it2 = list.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                int i6 = ((Match) it2.next()).getResultRange().f6614c;
                while (it2.hasNext()) {
                    int i7 = ((Match) it2.next()).getResultRange().f6614c;
                    if (i6 < i7) {
                        i6 = i7;
                    }
                }
                Iterable c1951c = new C1951c(i4, i6, 1);
                if (!(c1951c instanceof Collection) || !((Collection) c1951c).isEmpty()) {
                    Iterator it3 = c1951c.iterator();
                    int i8 = 0;
                    while (it3.hasNext()) {
                        int m4194a = ((C1950b) it3).m4194a();
                        Iterator<T> it4 = list.iterator();
                        int i9 = 0;
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            if (((Match) it4.next()).getResultRange().m4195f(m4194a)) {
                                i9++;
                            }
                            if (i9 > 1) {
                                i8++;
                                if (i8 < 0) {
                                    AbstractC0930j.m1933i0();
                                    throw null;
                                }
                            }
                        }
                    }
                    i = i8;
                }
                return new Solution(list, i3, i);
            }

            public final Solution getNO_SOLUTION() {
                return Solution.NO_SOLUTION;
            }

            private Companion() {
            }
        }

        public Solution(List<Match> list, int i, int i3) {
            AbstractC1547i.m3505e("matches", list);
            this.matches = list;
            this.coverageOffset = i;
            this.overlaps = i3;
        }

        public final int getCoverageOffset() {
            return this.coverageOffset;
        }

        public final List<Match> getMatches() {
            return this.matches;
        }

        public final int getOverlaps() {
            return this.overlaps;
        }

        @Override // java.lang.Comparable
        public int compareTo(Solution solution) {
            AbstractC1547i.m3505e("other", solution);
            int m3506f = AbstractC1547i.m3506f(this.overlaps, solution.overlaps);
            return m3506f != 0 ? m3506f : AbstractC1547i.m3506f(this.coverageOffset, solution.coverageOffset);
        }
    }

    private AmbiguousColumnResolver() {
    }

    private final <T> void dfs(List<? extends List<? extends T>> list, List<T> list2, int i, InterfaceC1528l interfaceC1528l) {
        if (i == list.size()) {
            interfaceC1528l.invoke(AbstractC0929i.m1913E0(list2));
            return;
        }
        Iterator<T> it = list.get(i).iterator();
        while (it.hasNext()) {
            list2.add(it.next());
            INSTANCE.dfs(list, list2, i + 1, interfaceC1528l);
            if (list2.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            list2.remove(AbstractC0930j.m1930f0(list2));
        }
    }

    public static /* synthetic */ void dfs$default(AmbiguousColumnResolver ambiguousColumnResolver, List list, List list2, int i, InterfaceC1528l interfaceC1528l, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            list2 = new ArrayList();
        }
        if ((i3 & 4) != 0) {
            i = 0;
        }
        ambiguousColumnResolver.dfs(list, list2, i, interfaceC1528l);
    }

    private final void rabinKarpSearch(List<ResultColumn> list, String[] strArr, InterfaceC1533q interfaceC1533q) {
        int i = 0;
        int i3 = 0;
        for (String str : strArr) {
            i3 += str.hashCode();
        }
        int length = strArr.length;
        Iterator<T> it = list.subList(0, length).iterator();
        int i4 = 0;
        while (it.hasNext()) {
            i4 += ((ResultColumn) it.next()).getName().hashCode();
        }
        while (true) {
            if (i3 == i4) {
                interfaceC1533q.invoke(Integer.valueOf(i), Integer.valueOf(length), list.subList(i, length));
            }
            int i5 = i + 1;
            int i6 = length + 1;
            if (i6 > list.size()) {
                return;
            }
            i4 = (i4 - list.get(i).getName().hashCode()) + list.get(length).getName().hashCode();
            i = i5;
            length = i6;
        }
    }

    public static final int[][] resolve(String[] strArr, String[][] strArr2) {
        AbstractC1547i.m3505e("resultColumns", strArr);
        AbstractC1547i.m3505e("mappings", strArr2);
        int length = strArr.length;
        int i = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr[i3];
            if (str.charAt(0) == '`' && str.charAt(str.length() - 1) == '`') {
                str = str.substring(1, str.length() - 1);
                AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", str);
            }
            Locale locale = Locale.US;
            strArr[i3] = AbstractC0087a.m244q(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
        }
        int length2 = strArr2.length;
        for (int i4 = 0; i4 < length2; i4++) {
            int length3 = strArr2[i4].length;
            for (int i5 = 0; i5 < length3; i5++) {
                String[] strArr3 = strArr2[i4];
                String str2 = strArr3[i5];
                Locale locale2 = Locale.US;
                strArr3[i5] = AbstractC0087a.m244q(locale2, "US", str2, locale2, "this as java.lang.String).toLowerCase(locale)");
            }
        }
        C0978i c0978i = new C0978i();
        for (String[] strArr4 : strArr2) {
            AbstractC0935o.m1937m0(c0978i, strArr4);
        }
        C0978i m960c = AbstractC0415l.m960c(c0978i);
        C0972c m2053p = AbstractC0979a.m2053p();
        int length4 = strArr.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length4) {
            String str3 = strArr[i6];
            int i8 = i7 + 1;
            if (m960c.f3226b.containsKey(str3)) {
                m2053p.add(new ResultColumn(str3, i7));
            }
            i6++;
            i7 = i8;
        }
        C0972c m2046i = AbstractC0979a.m2046i(m2053p);
        int length5 = strArr2.length;
        ArrayList arrayList = new ArrayList(length5);
        for (int i9 = 0; i9 < length5; i9++) {
            arrayList.add(new ArrayList());
        }
        int length6 = strArr2.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length6) {
            String[] strArr5 = strArr2[i10];
            int i12 = i11 + 1;
            INSTANCE.rabinKarpSearch(m2046i, strArr5, new AmbiguousColumnResolver$resolve$1$1(strArr5, arrayList, i11));
            if (((List) arrayList.get(i11)).isEmpty()) {
                ArrayList arrayList2 = new ArrayList(strArr5.length);
                int length7 = strArr5.length;
                int i13 = i;
                while (i13 < length7) {
                    String str4 = strArr5[i13];
                    C0972c m2053p2 = AbstractC0979a.m2053p();
                    ListIterator listIterator = m2046i.listIterator(i);
                    while (true) {
                        C0970a c0970a = (C0970a) listIterator;
                        if (!c0970a.hasNext()) {
                            break;
                        }
                        ResultColumn resultColumn = (ResultColumn) c0970a.next();
                        if (AbstractC1547i.m3501a(str4, resultColumn.getName())) {
                            m2053p2.add(Integer.valueOf(resultColumn.getIndex()));
                        }
                    }
                    C0972c m2046i2 = AbstractC0979a.m2046i(m2053p2);
                    if (m2046i2.isEmpty()) {
                        throw new IllegalStateException(AbstractC0087a.m241n("Column ", str4, " not found in result").toString());
                    }
                    arrayList2.add(m2046i2);
                    i13++;
                    i = 0;
                }
                dfs$default(INSTANCE, arrayList2, null, 0, new AmbiguousColumnResolver$resolve$1$2(arrayList, i11), 6, null);
            }
            i10++;
            i11 = i12;
            i = 0;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((List) it.next()).isEmpty()) {
                    throw new IllegalStateException("Failed to find matches for all mappings");
                }
            }
        }
        C1558t c1558t = new C1558t();
        c1558t.f5536b = Solution.Companion.getNO_SOLUTION();
        dfs$default(INSTANCE, arrayList, null, 0, new AmbiguousColumnResolver$resolve$4(c1558t), 6, null);
        List<Match> matches = ((Solution) c1558t.f5536b).getMatches();
        ArrayList arrayList3 = new ArrayList(AbstractC0931k.m1935k0(matches));
        Iterator<T> it2 = matches.iterator();
        while (it2.hasNext()) {
            arrayList3.add(AbstractC0929i.m1912D0(((Match) it2.next()).getResultIndices()));
        }
        return (int[][]) arrayList3.toArray(new int[0][]);
    }
}
