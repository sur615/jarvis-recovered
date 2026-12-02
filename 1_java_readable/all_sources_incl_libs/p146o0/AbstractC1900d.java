package p146o0;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: o0.d */
/* loaded from: classes.dex */
public abstract class AbstractC1900d {
    public static final C1899c Companion = new C1899c();
    private static final String TAG = "SupportSQLite";
    public final int version;

    public AbstractC1900d(int i) {
        this.version = i;
    }

    /* renamed from: a */
    public static void m4155a(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z2 = false;
        while (i <= length) {
            boolean z3 = AbstractC1547i.m3506f(str.charAt(!z2 ? i : length), 32) <= 0;
            if (z2) {
                if (!z3) {
                    break;
                } else {
                    length--;
                }
            } else if (z3) {
                i++;
            } else {
                z2 = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        Log.w(TAG, "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e) {
            Log.w(TAG, "delete failed: ", e);
        }
    }

    public void onConfigure(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
    }

    public void onCorruption(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        Log.e(TAG, "Corruption reported by sqlite on database: " + interfaceC1898b + ".path");
        if (!interfaceC1898b.isOpen()) {
            String path = interfaceC1898b.getPath();
            if (path != null) {
                m4155a(path);
                return;
            }
            return;
        }
        List list = null;
        try {
            try {
                list = interfaceC1898b.getAttachedDbs();
            } catch (SQLiteException unused) {
            }
            try {
                interfaceC1898b.close();
            } catch (IOException unused2) {
            }
            if (list != null) {
                return;
            }
        } finally {
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object obj = ((Pair) it.next()).second;
                    AbstractC1547i.m3504d("p.second", obj);
                    m4155a((String) obj);
                }
            } else {
                String path2 = interfaceC1898b.getPath();
                if (path2 != null) {
                    m4155a(path2);
                }
            }
        }
    }

    public abstract void onCreate(InterfaceC1898b interfaceC1898b);

    public void onDowngrade(InterfaceC1898b interfaceC1898b, int i, int i3) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        throw new SQLiteException(AbstractC0087a.m236i(i, i3, "Can't downgrade database from version ", " to "));
    }

    public abstract void onOpen(InterfaceC1898b interfaceC1898b);

    public abstract void onUpgrade(InterfaceC1898b interfaceC1898b, int i, int i3);
}
