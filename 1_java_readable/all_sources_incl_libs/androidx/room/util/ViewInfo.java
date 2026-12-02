package androidx.room.util;

import android.database.Cursor;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p070S2.AbstractC0730a;
import p146o0.InterfaceC1898b;

/* loaded from: classes.dex */
public final class ViewInfo {
    public static final Companion Companion = new Companion(null);
    public final String name;
    public final String sql;

    public static final class Companion {
        public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
            this();
        }

        public final ViewInfo read(InterfaceC1898b interfaceC1898b, String str) {
            ViewInfo viewInfo;
            AbstractC1547i.m3505e("database", interfaceC1898b);
            AbstractC1547i.m3505e("viewName", str);
            Cursor query = interfaceC1898b.query("SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '" + str + '\'');
            try {
                if (query.moveToFirst()) {
                    String string = query.getString(0);
                    AbstractC1547i.m3504d("cursor.getString(0)", string);
                    viewInfo = new ViewInfo(string, query.getString(1));
                } else {
                    viewInfo = new ViewInfo(str, null);
                }
                AbstractC0730a.m1584l(query, null);
                return viewInfo;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0730a.m1584l(query, th);
                    throw th2;
                }
            }
        }

        private Companion() {
        }
    }

    public ViewInfo(String str, String str2) {
        AbstractC1547i.m3505e("name", str);
        this.name = str;
        this.sql = str2;
    }

    public static final ViewInfo read(InterfaceC1898b interfaceC1898b, String str) {
        return Companion.read(interfaceC1898b, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewInfo)) {
            return false;
        }
        ViewInfo viewInfo = (ViewInfo) obj;
        if (AbstractC1547i.m3501a(this.name, viewInfo.name)) {
            String str = this.sql;
            String str2 = viewInfo.sql;
            if (str != null ? AbstractC1547i.m3501a(str, str2) : str2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.name.hashCode() * 31;
        String str = this.sql;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ViewInfo{name='");
        sb.append(this.name);
        sb.append("', sql='");
        return AbstractC0087a.m243p(sb, this.sql, "'}");
    }
}
