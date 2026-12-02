package androidx.room.util;

import android.database.Cursor;
import android.database.CursorWrapper;
import android.database.MatrixCursor;
import android.util.Log;
import com.jarvis.assistant.data.model.GeminiConstants;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p133k2.InterfaceC1528l;
import p163s2.AbstractC2057r;

/* loaded from: classes.dex */
public final class CursorUtil {
    public static final Cursor copyAndClose(Cursor cursor) {
        AbstractC1547i.m3505e("c", cursor);
        try {
            MatrixCursor matrixCursor = new MatrixCursor(cursor.getColumnNames(), cursor.getCount());
            while (cursor.moveToNext()) {
                Object[] objArr = new Object[cursor.getColumnCount()];
                int columnCount = cursor.getColumnCount();
                for (int i = 0; i < columnCount; i++) {
                    int type = cursor.getType(i);
                    if (type == 0) {
                        objArr[i] = null;
                    } else if (type == 1) {
                        objArr[i] = Long.valueOf(cursor.getLong(i));
                    } else if (type == 2) {
                        objArr[i] = Double.valueOf(cursor.getDouble(i));
                    } else if (type == 3) {
                        objArr[i] = cursor.getString(i);
                    } else {
                        if (type != 4) {
                            throw new IllegalStateException();
                        }
                        objArr[i] = cursor.getBlob(i);
                    }
                }
                matrixCursor.addRow(objArr);
            }
            AbstractC0730a.m1584l(cursor, null);
            return matrixCursor;
        } finally {
        }
    }

    private static final int findColumnIndexBySuffix(Cursor cursor, String str) {
        return -1;
    }

    public static final int getColumnIndex(Cursor cursor, String str) {
        AbstractC1547i.m3505e("c", cursor);
        AbstractC1547i.m3505e("name", str);
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        return columnIndex2 >= 0 ? columnIndex2 : findColumnIndexBySuffix(cursor, str);
    }

    public static final int getColumnIndexOrThrow(Cursor cursor, String str) {
        String str2;
        AbstractC1547i.m3505e("c", cursor);
        AbstractC1547i.m3505e("name", str);
        int columnIndex = getColumnIndex(cursor, str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            AbstractC1547i.m3504d("c.columnNames", columnNames);
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) GeminiConstants.RELEASE_API_KEY);
            int i = 0;
            for (String str3 : columnNames) {
                i++;
                if (i > 1) {
                    sb.append((CharSequence) ", ");
                }
                AbstractC0407d.m870d(sb, str3, null);
            }
            sb.append((CharSequence) GeminiConstants.RELEASE_API_KEY);
            str2 = sb.toString();
            AbstractC1547i.m3504d("toString(...)", str2);
        } catch (Exception e) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e);
            str2 = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + str2);
    }

    public static final <R> R useCursor(Cursor cursor, InterfaceC1528l interfaceC1528l) {
        AbstractC1547i.m3505e("<this>", cursor);
        AbstractC1547i.m3505e("block", interfaceC1528l);
        try {
            R r3 = (R) interfaceC1528l.invoke(cursor);
            AbstractC0730a.m1584l(cursor, null);
            return r3;
        } finally {
        }
    }

    public static final Cursor wrapMappedColumns(final Cursor cursor, final String[] strArr, final int[] iArr) {
        AbstractC1547i.m3505e("cursor", cursor);
        AbstractC1547i.m3505e("columnNames", strArr);
        AbstractC1547i.m3505e("mapping", iArr);
        if (strArr.length == iArr.length) {
            return new CursorWrapper(cursor) { // from class: androidx.room.util.CursorUtil$wrapMappedColumns$2
                @Override // android.database.CursorWrapper, android.database.Cursor
                public int getColumnIndex(String str) {
                    AbstractC1547i.m3505e("columnName", str);
                    String[] strArr2 = strArr;
                    int[] iArr2 = iArr;
                    int length = strArr2.length;
                    int i = 0;
                    int i3 = 0;
                    while (i < length) {
                        int i4 = i3 + 1;
                        if (AbstractC2057r.m4316z0(strArr2[i], str)) {
                            return iArr2[i3];
                        }
                        i++;
                        i3 = i4;
                    }
                    return super.getColumnIndex(str);
                }
            };
        }
        throw new IllegalStateException("Expected columnNames.length == mapping.length");
    }

    public static final int findColumnIndexBySuffix(String[] strArr, String str) {
        AbstractC1547i.m3505e("columnNames", strArr);
        AbstractC1547i.m3505e("name", str);
        String concat = ".".concat(str);
        String str2 = "." + str + '`';
        int length = strArr.length;
        int i = 0;
        int i3 = 0;
        while (i < length) {
            String str3 = strArr[i];
            int i4 = i3 + 1;
            if (str3.length() >= str.length() + 2) {
                if (AbstractC2057r.m4315y0(str3, concat)) {
                    return i3;
                }
                if (str3.charAt(0) == '`' && AbstractC2057r.m4315y0(str3, str2)) {
                    return i3;
                }
            }
            i++;
            i3 = i4;
        }
        return -1;
    }
}
