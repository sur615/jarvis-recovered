package androidx.room.util;

import androidx.room.ColumnInfo;
import androidx.room.Index;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p088Y1.C0940t;
import p146o0.InterfaceC1898b;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;

/* loaded from: classes.dex */
public final class TableInfo {
    public static final int CREATED_FROM_DATABASE = 2;
    public static final int CREATED_FROM_ENTITY = 1;
    public static final int CREATED_FROM_UNKNOWN = 0;
    public static final Companion Companion = new Companion(null);
    public final Map<String, Column> columns;
    public final Set<ForeignKey> foreignKeys;
    public final Set<Index> indices;
    public final String name;

    public static final class Companion {
        public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
            this();
        }

        public final TableInfo read(InterfaceC1898b interfaceC1898b, String str) {
            AbstractC1547i.m3505e("database", interfaceC1898b);
            AbstractC1547i.m3505e("tableName", str);
            return TableInfoKt.readTableInfo(interfaceC1898b, str);
        }

        private Companion() {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface CreatedFrom {
    }

    public static final class ForeignKey {
        public final List<String> columnNames;
        public final String onDelete;
        public final String onUpdate;
        public final List<String> referenceColumnNames;
        public final String referenceTable;

        public ForeignKey(String str, String str2, String str3, List<String> list, List<String> list2) {
            AbstractC1547i.m3505e("referenceTable", str);
            AbstractC1547i.m3505e("onDelete", str2);
            AbstractC1547i.m3505e("onUpdate", str3);
            AbstractC1547i.m3505e("columnNames", list);
            AbstractC1547i.m3505e("referenceColumnNames", list2);
            this.referenceTable = str;
            this.onDelete = str2;
            this.onUpdate = str3;
            this.columnNames = list;
            this.referenceColumnNames = list2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForeignKey)) {
                return false;
            }
            ForeignKey foreignKey = (ForeignKey) obj;
            if (AbstractC1547i.m3501a(this.referenceTable, foreignKey.referenceTable) && AbstractC1547i.m3501a(this.onDelete, foreignKey.onDelete) && AbstractC1547i.m3501a(this.onUpdate, foreignKey.onUpdate) && AbstractC1547i.m3501a(this.columnNames, foreignKey.columnNames)) {
                return AbstractC1547i.m3501a(this.referenceColumnNames, foreignKey.referenceColumnNames);
            }
            return false;
        }

        public int hashCode() {
            return this.referenceColumnNames.hashCode() + ((this.columnNames.hashCode() + AbstractC0087a.m234g(this.onUpdate, AbstractC0087a.m234g(this.onDelete, this.referenceTable.hashCode() * 31, 31), 31)) * 31);
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.referenceTable + "', onDelete='" + this.onDelete + " +', onUpdate='" + this.onUpdate + "', columnNames=" + this.columnNames + ", referenceColumnNames=" + this.referenceColumnNames + '}';
        }
    }

    public static final class ForeignKeyWithSequence implements Comparable<ForeignKeyWithSequence> {
        private final String from;

        /* renamed from: id */
        private final int f3830id;
        private final int sequence;

        /* renamed from: to */
        private final String f3831to;

        public ForeignKeyWithSequence(int i, int i3, String str, String str2) {
            AbstractC1547i.m3505e("from", str);
            AbstractC1547i.m3505e("to", str2);
            this.f3830id = i;
            this.sequence = i3;
            this.from = str;
            this.f3831to = str2;
        }

        public final String getFrom() {
            return this.from;
        }

        public final int getId() {
            return this.f3830id;
        }

        public final int getSequence() {
            return this.sequence;
        }

        public final String getTo() {
            return this.f3831to;
        }

        @Override // java.lang.Comparable
        public int compareTo(ForeignKeyWithSequence foreignKeyWithSequence) {
            AbstractC1547i.m3505e("other", foreignKeyWithSequence);
            int i = this.f3830id - foreignKeyWithSequence.f3830id;
            return i == 0 ? this.sequence - foreignKeyWithSequence.sequence : i;
        }
    }

    public TableInfo(String str, Map<String, Column> map, Set<ForeignKey> set, Set<Index> set2) {
        AbstractC1547i.m3505e("name", str);
        AbstractC1547i.m3505e("columns", map);
        AbstractC1547i.m3505e("foreignKeys", set);
        this.name = str;
        this.columns = map;
        this.foreignKeys = set;
        this.indices = set2;
    }

    public static final TableInfo read(InterfaceC1898b interfaceC1898b, String str) {
        return Companion.read(interfaceC1898b, str);
    }

    public boolean equals(Object obj) {
        Set<Index> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo)) {
            return false;
        }
        TableInfo tableInfo = (TableInfo) obj;
        if (!AbstractC1547i.m3501a(this.name, tableInfo.name) || !AbstractC1547i.m3501a(this.columns, tableInfo.columns) || !AbstractC1547i.m3501a(this.foreignKeys, tableInfo.foreignKeys)) {
            return false;
        }
        Set<Index> set2 = this.indices;
        if (set2 == null || (set = tableInfo.indices) == null) {
            return true;
        }
        return AbstractC1547i.m3501a(set2, set);
    }

    public int hashCode() {
        return this.foreignKeys.hashCode() + ((this.columns.hashCode() + (this.name.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "TableInfo{name='" + this.name + "', columns=" + this.columns + ", foreignKeys=" + this.foreignKeys + ", indices=" + this.indices + '}';
    }

    public /* synthetic */ TableInfo(String str, Map map, Set set, Set set2, int i, AbstractC1543e abstractC1543e) {
        this(str, map, set, (i & 8) != 0 ? null : set2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TableInfo(String str, Map<String, Column> map, Set<ForeignKey> set) {
        this(str, map, set, C0940t.f3126b);
        AbstractC1547i.m3505e("name", str);
        AbstractC1547i.m3505e("columns", map);
        AbstractC1547i.m3505e("foreignKeys", set);
    }

    public static final class Column {
        public static final Companion Companion = new Companion(null);
        public final int affinity;
        public final int createdFrom;
        public final String defaultValue;
        public final String name;
        public final boolean notNull;
        public final int primaryKeyPosition;
        public final String type;

        public static final class Companion {
            public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
                this();
            }

            private final boolean containsSurroundingParenthesis(String str) {
                if (str.length() == 0) {
                    return false;
                }
                int i = 0;
                int i3 = 0;
                int i4 = 0;
                while (i < str.length()) {
                    char charAt = str.charAt(i);
                    int i5 = i4 + 1;
                    if (i4 == 0 && charAt != '(') {
                        return false;
                    }
                    if (charAt == '(') {
                        i3++;
                    } else if (charAt == ')' && i3 - 1 == 0 && i4 != str.length() - 1) {
                        return false;
                    }
                    i++;
                    i4 = i5;
                }
                return i3 == 0;
            }

            public final boolean defaultValueEquals(String str, String str2) {
                AbstractC1547i.m3505e("current", str);
                if (str.equals(str2)) {
                    return true;
                }
                if (!containsSurroundingParenthesis(str)) {
                    return false;
                }
                String substring = str.substring(1, str.length() - 1);
                AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
                return AbstractC1547i.m3501a(AbstractC2049j.m4303h1(substring).toString(), str2);
            }

            private Companion() {
            }
        }

        public Column(String str, String str2, boolean z2, int i, String str3, int i3) {
            AbstractC1547i.m3505e("name", str);
            AbstractC1547i.m3505e("type", str2);
            this.name = str;
            this.type = str2;
            this.notNull = z2;
            this.primaryKeyPosition = i;
            this.defaultValue = str3;
            this.createdFrom = i3;
            this.affinity = findAffinity(str2);
        }

        public static final boolean defaultValueEquals(String str, String str2) {
            return Companion.defaultValueEquals(str, str2);
        }

        @ColumnInfo.SQLiteTypeAffinity
        private final int findAffinity(String str) {
            if (str == null) {
                return 5;
            }
            Locale locale = Locale.US;
            AbstractC1547i.m3504d("US", locale);
            String upperCase = str.toUpperCase(locale);
            AbstractC1547i.m3504d("this as java.lang.String).toUpperCase(locale)", upperCase);
            if (AbstractC2049j.m4276G0(upperCase, "INT", false)) {
                return 3;
            }
            if (AbstractC2049j.m4276G0(upperCase, "CHAR", false) || AbstractC2049j.m4276G0(upperCase, "CLOB", false) || AbstractC2049j.m4276G0(upperCase, "TEXT", false)) {
                return 2;
            }
            if (AbstractC2049j.m4276G0(upperCase, "BLOB", false)) {
                return 5;
            }
            return (AbstractC2049j.m4276G0(upperCase, "REAL", false) || AbstractC2049j.m4276G0(upperCase, "FLOA", false) || AbstractC2049j.m4276G0(upperCase, "DOUB", false)) ? 4 : 1;
        }

        @ColumnInfo.SQLiteTypeAffinity
        public static /* synthetic */ void getAffinity$annotations() {
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Column) || this.primaryKeyPosition != ((Column) obj).primaryKeyPosition) {
                return false;
            }
            Column column = (Column) obj;
            if (!AbstractC1547i.m3501a(this.name, column.name) || this.notNull != column.notNull) {
                return false;
            }
            if (this.createdFrom == 1 && column.createdFrom == 2 && (str3 = this.defaultValue) != null && !Companion.defaultValueEquals(str3, column.defaultValue)) {
                return false;
            }
            if (this.createdFrom == 2 && column.createdFrom == 1 && (str2 = column.defaultValue) != null && !Companion.defaultValueEquals(str2, this.defaultValue)) {
                return false;
            }
            int i = this.createdFrom;
            return (i == 0 || i != column.createdFrom || ((str = this.defaultValue) == null ? column.defaultValue == null : Companion.defaultValueEquals(str, column.defaultValue))) && this.affinity == column.affinity;
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.affinity) * 31) + (this.notNull ? 1231 : 1237)) * 31) + this.primaryKeyPosition;
        }

        public final boolean isPrimaryKey() {
            return this.primaryKeyPosition > 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Column{name='");
            sb.append(this.name);
            sb.append("', type='");
            sb.append(this.type);
            sb.append("', affinity='");
            sb.append(this.affinity);
            sb.append("', notNull=");
            sb.append(this.notNull);
            sb.append(", primaryKeyPosition=");
            sb.append(this.primaryKeyPosition);
            sb.append(", defaultValue='");
            String str = this.defaultValue;
            if (str == null) {
                str = "undefined";
            }
            return AbstractC0087a.m243p(sb, str, "'}");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Column(String str, String str2, boolean z2, int i) {
            this(str, str2, z2, i, null, 0);
            AbstractC1547i.m3505e("name", str);
            AbstractC1547i.m3505e("type", str2);
        }
    }

    public static final class Index {
        public static final Companion Companion = new Companion(null);
        public static final String DEFAULT_PREFIX = "index_";
        public final List<String> columns;
        public final String name;
        public List<String> orders;
        public final boolean unique;

        public static final class Companion {
            public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
                this();
            }

            private Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List<java.lang.String>] */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List<java.lang.String>] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
        public Index(String str, boolean z2, List<String> list, List<String> list2) {
            AbstractC1547i.m3505e("name", str);
            AbstractC1547i.m3505e("columns", list);
            AbstractC1547i.m3505e("orders", list2);
            this.name = str;
            this.unique = z2;
            this.columns = list;
            this.orders = list2;
            if (list2.isEmpty()) {
                int size = list.size();
                list2 = new ArrayList<>(size);
                for (int i = 0; i < size; i++) {
                    list2.add(Index.Order.ASC.name());
                }
            }
            this.orders = list2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Index)) {
                return false;
            }
            Index index = (Index) obj;
            if (this.unique == index.unique && AbstractC1547i.m3501a(this.columns, index.columns) && AbstractC1547i.m3501a(this.orders, index.orders)) {
                return AbstractC2057r.m4312D0(this.name, DEFAULT_PREFIX, false) ? AbstractC2057r.m4312D0(index.name, DEFAULT_PREFIX, false) : AbstractC1547i.m3501a(this.name, index.name);
            }
            return false;
        }

        public int hashCode() {
            return this.orders.hashCode() + ((this.columns.hashCode() + ((((AbstractC2057r.m4312D0(this.name, DEFAULT_PREFIX, false) ? -1184239155 : this.name.hashCode()) * 31) + (this.unique ? 1 : 0)) * 31)) * 31);
        }

        public String toString() {
            return "Index{name='" + this.name + "', unique=" + this.unique + ", columns=" + this.columns + ", orders=" + this.orders + "'}";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Index(String str, boolean z2, List<String> list) {
            this(str, z2, list, r1);
            AbstractC1547i.m3505e("name", str);
            AbstractC1547i.m3505e("columns", list);
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(Index.Order.ASC.name());
            }
        }
    }
}
