package androidx.room.util;

import android.database.Cursor;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0929i;
import p088Y1.C0940t;
import p091Z1.C0978i;
import p146o0.InterfaceC1898b;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;

/* loaded from: classes.dex */
public final class FtsTableInfo {
    public static final Companion Companion = new Companion(null);
    private static final String[] FTS_OPTIONS = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};
    public final Set<String> columns;
    public final String name;
    public final Set<String> options;

    public static final class Companion {
        public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
            this();
        }

        private final Set<String> readColumns(InterfaceC1898b interfaceC1898b, String str) {
            C0978i c0978i = new C0978i();
            Cursor query = interfaceC1898b.query("PRAGMA table_info(`" + str + "`)");
            try {
                if (query.getColumnCount() > 0) {
                    int columnIndex = query.getColumnIndex("name");
                    while (query.moveToNext()) {
                        String string = query.getString(columnIndex);
                        AbstractC1547i.m3504d("cursor.getString(nameIndex)", string);
                        c0978i.add(string);
                    }
                }
                AbstractC0730a.m1584l(query, null);
                return AbstractC0415l.m960c(c0978i);
            } finally {
            }
        }

        private final Set<String> readOptions(InterfaceC1898b interfaceC1898b, String str) {
            Cursor query = interfaceC1898b.query("SELECT * FROM sqlite_master WHERE `name` = '" + str + '\'');
            try {
                String string = query.moveToFirst() ? query.getString(query.getColumnIndexOrThrow("sql")) : GeminiConstants.RELEASE_API_KEY;
                AbstractC0730a.m1584l(query, null);
                AbstractC1547i.m3504d("sql", string);
                return parseOptions(string);
            } finally {
            }
        }

        public final Set<String> parseOptions(String str) {
            Character ch;
            AbstractC1547i.m3505e("createStatement", str);
            if (str.length() == 0) {
                return C0940t.f3126b;
            }
            String substring = str.substring(AbstractC2049j.m4283N0(str, '(', 0, false, 6) + 1, AbstractC2049j.m4288S0(str, ')', 0, 6));
            AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
            ArrayList arrayList = new ArrayList();
            ArrayDeque arrayDeque = new ArrayDeque();
            int i = -1;
            int i3 = 0;
            int i4 = 0;
            while (i3 < substring.length()) {
                char charAt = substring.charAt(i3);
                int i5 = i4 + 1;
                if (charAt == '\'' || charAt == '\"' || charAt == '`') {
                    if (arrayDeque.isEmpty()) {
                        arrayDeque.push(Character.valueOf(charAt));
                    } else {
                        Character ch2 = (Character) arrayDeque.peek();
                        if (ch2 != null && ch2.charValue() == charAt) {
                            arrayDeque.pop();
                        }
                    }
                } else if (charAt == '[') {
                    if (arrayDeque.isEmpty()) {
                        arrayDeque.push(Character.valueOf(charAt));
                    }
                } else if (charAt == ']') {
                    if (!arrayDeque.isEmpty() && (ch = (Character) arrayDeque.peek()) != null && ch.charValue() == '[') {
                        arrayDeque.pop();
                    }
                } else if (charAt == ',' && arrayDeque.isEmpty()) {
                    String substring2 = substring.substring(i + 1, i4);
                    AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring2);
                    int length = substring2.length() - 1;
                    int i6 = 0;
                    boolean z2 = false;
                    while (i6 <= length) {
                        boolean z3 = AbstractC1547i.m3506f(substring2.charAt(!z2 ? i6 : length), 32) <= 0;
                        if (z2) {
                            if (!z3) {
                                break;
                            }
                            length--;
                        } else if (z3) {
                            i6++;
                        } else {
                            z2 = true;
                        }
                    }
                    arrayList.add(substring2.subSequence(i6, length + 1).toString());
                    i = i4;
                }
                i3++;
                i4 = i5;
            }
            String substring3 = substring.substring(i + 1);
            AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", substring3);
            arrayList.add(AbstractC2049j.m4303h1(substring3).toString());
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                String str2 = (String) next;
                String[] strArr = FtsTableInfo.FTS_OPTIONS;
                int length2 = strArr.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length2) {
                        break;
                    }
                    if (AbstractC2057r.m4312D0(str2, strArr[i7], false)) {
                        arrayList2.add(next);
                        break;
                    }
                    i7++;
                }
            }
            return AbstractC0929i.m1915G0(arrayList2);
        }

        public final FtsTableInfo read(InterfaceC1898b interfaceC1898b, String str) {
            AbstractC1547i.m3505e("database", interfaceC1898b);
            AbstractC1547i.m3505e("tableName", str);
            return new FtsTableInfo(str, readColumns(interfaceC1898b, str), readOptions(interfaceC1898b, str));
        }

        private Companion() {
        }
    }

    public FtsTableInfo(String str, Set<String> set, Set<String> set2) {
        AbstractC1547i.m3505e("name", str);
        AbstractC1547i.m3505e("columns", set);
        AbstractC1547i.m3505e("options", set2);
        this.name = str;
        this.columns = set;
        this.options = set2;
    }

    public static final Set<String> parseOptions(String str) {
        return Companion.parseOptions(str);
    }

    public static final FtsTableInfo read(InterfaceC1898b interfaceC1898b, String str) {
        return Companion.read(interfaceC1898b, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FtsTableInfo)) {
            return false;
        }
        FtsTableInfo ftsTableInfo = (FtsTableInfo) obj;
        if (AbstractC1547i.m3501a(this.name, ftsTableInfo.name) && AbstractC1547i.m3501a(this.columns, ftsTableInfo.columns)) {
            return AbstractC1547i.m3501a(this.options, ftsTableInfo.options);
        }
        return false;
    }

    public int hashCode() {
        return this.options.hashCode() + ((this.columns.hashCode() + (this.name.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "FtsTableInfo{name='" + this.name + "', columns=" + this.columns + ", options=" + this.options + "'}";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FtsTableInfo(String str, Set<String> set, String str2) {
        this(str, set, Companion.parseOptions(str2));
        AbstractC1547i.m3505e("name", str);
        AbstractC1547i.m3505e("columns", set);
        AbstractC1547i.m3505e("createSql", str2);
    }
}
