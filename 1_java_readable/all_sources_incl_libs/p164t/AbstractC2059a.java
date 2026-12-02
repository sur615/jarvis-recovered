package p164t;

import android.util.Log;
import com.sun.jna.Platform;

/* renamed from: t.a */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2059a {
    /* renamed from: a */
    public static String m4317a(String str, String str2) {
        return str + str2;
    }

    /* renamed from: b */
    public static String m4318b(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* renamed from: c */
    public static void m4319c(String str, String str2, String str3) {
        Log.e(str3, str + str2);
    }

    /* renamed from: d */
    public static void m4320d(String str, String str2, String str3, Exception exc) {
        Log.e(str3, str + str2, exc);
    }

    /* renamed from: e */
    public static String m4321e(String str, String str2) {
        return str + str2;
    }

    /* renamed from: f */
    public static /* synthetic */ String m4322f(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case Platform.AIX /* 7 */:
                return "CENTER";
            case Platform.ANDROID /* 8 */:
                return "CENTER_X";
            case Platform.GNU /* 9 */:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    /* renamed from: g */
    public static /* synthetic */ String m4323g(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case Platform.AIX /* 7 */:
                return "NUMBER";
            case Platform.ANDROID /* 8 */:
                return "BOOLEAN";
            case Platform.GNU /* 9 */:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }
}
