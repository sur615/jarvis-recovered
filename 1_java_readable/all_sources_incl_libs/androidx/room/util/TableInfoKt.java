package androidx.room.util;

import android.database.Cursor;
import androidx.room.util.TableInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0929i;
import p088Y1.C0939s;
import p091Z1.C0972c;
import p091Z1.C0975f;
import p091Z1.C0978i;
import p092a.AbstractC0979a;
import p146o0.InterfaceC1898b;

/* loaded from: classes.dex */
public final class TableInfoKt {
    private static final Map<String, TableInfo.Column> readColumns(InterfaceC1898b interfaceC1898b, String str) {
        Cursor query = interfaceC1898b.query("PRAGMA table_info(`" + str + "`)");
        try {
            if (query.getColumnCount() <= 0) {
                C0939s c0939s = C0939s.f3125b;
                AbstractC0730a.m1584l(query, null);
                return c0939s;
            }
            int columnIndex = query.getColumnIndex("name");
            int columnIndex2 = query.getColumnIndex("type");
            int columnIndex3 = query.getColumnIndex("notnull");
            int columnIndex4 = query.getColumnIndex("pk");
            int columnIndex5 = query.getColumnIndex("dflt_value");
            C0975f c0975f = new C0975f();
            while (query.moveToNext()) {
                String string = query.getString(columnIndex);
                String string2 = query.getString(columnIndex2);
                boolean z2 = query.getInt(columnIndex3) != 0;
                int i = query.getInt(columnIndex4);
                String string3 = query.getString(columnIndex5);
                AbstractC1547i.m3504d("name", string);
                AbstractC1547i.m3504d("type", string2);
                c0975f.put(string, new TableInfo.Column(string, string2, z2, i, string3, 2));
            }
            C0975f m2007b = c0975f.m2007b();
            AbstractC0730a.m1584l(query, null);
            return m2007b;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0730a.m1584l(query, th);
                throw th2;
            }
        }
    }

    private static final List<TableInfo.ForeignKeyWithSequence> readForeignKeyFieldMappings(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        C0972c m2053p = AbstractC0979a.m2053p();
        while (cursor.moveToNext()) {
            int i = cursor.getInt(columnIndex);
            int i3 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            AbstractC1547i.m3504d("cursor.getString(fromColumnIndex)", string);
            String string2 = cursor.getString(columnIndex4);
            AbstractC1547i.m3504d("cursor.getString(toColumnIndex)", string2);
            m2053p.add(new TableInfo.ForeignKeyWithSequence(i, i3, string, string2));
        }
        return AbstractC0929i.m1927y0(AbstractC0979a.m2046i(m2053p));
    }

    private static final Set<TableInfo.ForeignKey> readForeignKeys(InterfaceC1898b interfaceC1898b, String str) {
        Cursor query = interfaceC1898b.query("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = query.getColumnIndex("id");
            int columnIndex2 = query.getColumnIndex("seq");
            int columnIndex3 = query.getColumnIndex("table");
            int columnIndex4 = query.getColumnIndex("on_delete");
            int columnIndex5 = query.getColumnIndex("on_update");
            List<TableInfo.ForeignKeyWithSequence> readForeignKeyFieldMappings = readForeignKeyFieldMappings(query);
            query.moveToPosition(-1);
            C0978i c0978i = new C0978i();
            while (query.moveToNext()) {
                if (query.getInt(columnIndex2) == 0) {
                    int i = query.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : readForeignKeyFieldMappings) {
                        if (((TableInfo.ForeignKeyWithSequence) obj).getId() == i) {
                            arrayList3.add(obj);
                        }
                    }
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        TableInfo.ForeignKeyWithSequence foreignKeyWithSequence = (TableInfo.ForeignKeyWithSequence) it.next();
                        arrayList.add(foreignKeyWithSequence.getFrom());
                        arrayList2.add(foreignKeyWithSequence.getTo());
                    }
                    String string = query.getString(columnIndex3);
                    AbstractC1547i.m3504d("cursor.getString(tableColumnIndex)", string);
                    String string2 = query.getString(columnIndex4);
                    AbstractC1547i.m3504d("cursor.getString(onDeleteColumnIndex)", string2);
                    String string3 = query.getString(columnIndex5);
                    AbstractC1547i.m3504d("cursor.getString(onUpdateColumnIndex)", string3);
                    c0978i.add(new TableInfo.ForeignKey(string, string2, string3, arrayList, arrayList2));
                }
            }
            C0978i m960c = AbstractC0415l.m960c(c0978i);
            AbstractC0730a.m1584l(query, null);
            return m960c;
        } finally {
        }
    }

    private static final TableInfo.Index readIndex(InterfaceC1898b interfaceC1898b, String str, boolean z2) {
        Cursor query = interfaceC1898b.query("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = query.getColumnIndex("seqno");
            int columnIndex2 = query.getColumnIndex("cid");
            int columnIndex3 = query.getColumnIndex("name");
            int columnIndex4 = query.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (query.moveToNext()) {
                    if (query.getInt(columnIndex2) >= 0) {
                        int i = query.getInt(columnIndex);
                        String string = query.getString(columnIndex3);
                        String str2 = query.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer valueOf = Integer.valueOf(i);
                        AbstractC1547i.m3504d("columnName", string);
                        treeMap.put(valueOf, string);
                        treeMap2.put(Integer.valueOf(i), str2);
                    }
                }
                Collection values = treeMap.values();
                AbstractC1547i.m3504d("columnsMap.values", values);
                List m1913E0 = AbstractC0929i.m1913E0(values);
                Collection values2 = treeMap2.values();
                AbstractC1547i.m3504d("ordersMap.values", values2);
                TableInfo.Index index = new TableInfo.Index(str, z2, m1913E0, AbstractC0929i.m1913E0(values2));
                AbstractC0730a.m1584l(query, null);
                return index;
            }
            AbstractC0730a.m1584l(query, null);
            return null;
        } finally {
        }
    }

    private static final Set<TableInfo.Index> readIndices(InterfaceC1898b interfaceC1898b, String str) {
        Cursor query = interfaceC1898b.query("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = query.getColumnIndex("name");
            int columnIndex2 = query.getColumnIndex("origin");
            int columnIndex3 = query.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                C0978i c0978i = new C0978i();
                while (query.moveToNext()) {
                    if ("c".equals(query.getString(columnIndex2))) {
                        String string = query.getString(columnIndex);
                        boolean z2 = true;
                        if (query.getInt(columnIndex3) != 1) {
                            z2 = false;
                        }
                        AbstractC1547i.m3504d("name", string);
                        TableInfo.Index readIndex = readIndex(interfaceC1898b, string, z2);
                        if (readIndex == null) {
                            AbstractC0730a.m1584l(query, null);
                            return null;
                        }
                        c0978i.add(readIndex);
                    }
                }
                C0978i m960c = AbstractC0415l.m960c(c0978i);
                AbstractC0730a.m1584l(query, null);
                return m960c;
            }
            AbstractC0730a.m1584l(query, null);
            return null;
        } finally {
        }
    }

    public static final TableInfo readTableInfo(InterfaceC1898b interfaceC1898b, String str) {
        AbstractC1547i.m3505e("database", interfaceC1898b);
        AbstractC1547i.m3505e("tableName", str);
        return new TableInfo(str, readColumns(interfaceC1898b, str), readForeignKeys(interfaceC1898b, str), readIndices(interfaceC1898b, str));
    }
}
