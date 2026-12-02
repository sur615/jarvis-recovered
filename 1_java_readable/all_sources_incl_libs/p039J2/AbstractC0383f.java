package p039J2;

import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Function;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p015D2.AbstractC0170c;
import p062Q2.C0689k;
import p075U0.C0752e;
import p163s2.AbstractC2057r;

/* renamed from: J2.f */
/* loaded from: classes.dex */
public abstract class AbstractC0383f {

    /* renamed from: a */
    public static final C0689k f1351a;

    /* renamed from: b */
    public static final String[] f1352b;

    /* renamed from: c */
    public static final String[] f1353c;

    /* renamed from: d */
    public static final String[] f1354d;

    static {
        C0689k c0689k = C0689k.f2307e;
        f1351a = C0752e.m1616k("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f1352b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f1353c = new String[64];
        String[] strArr = new String[Function.MAX_NARGS];
        for (int i = 0; i < 256; i++) {
            String binaryString = Integer.toBinaryString(i);
            AbstractC1547i.m3504d("toBinaryString(it)", binaryString);
            strArr[i] = AbstractC2057r.m4310B0(AbstractC0170c.m372i("%8s", binaryString), ' ', '0');
        }
        f1354d = strArr;
        String[] strArr2 = f1353c;
        strArr2[0] = GeminiConstants.RELEASE_API_KEY;
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i3 = iArr[0];
        strArr2[i3 | 8] = AbstractC0087a.m243p(new StringBuilder(), strArr2[i3], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = iArr2[i4];
            int i6 = iArr[0];
            String[] strArr3 = f1353c;
            int i7 = i6 | i5;
            strArr3[i7] = strArr3[i6] + '|' + strArr3[i5];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i6]);
            sb.append('|');
            strArr3[i7 | 8] = AbstractC0087a.m243p(sb, strArr3[i5], "|PADDED");
        }
        int length = f1353c.length;
        for (int i8 = 0; i8 < length; i8++) {
            String[] strArr4 = f1353c;
            if (strArr4[i8] == null) {
                strArr4[i8] = f1354d[i8];
            }
        }
    }

    /* renamed from: a */
    public static String m813a(boolean z2, int i, int i3, int i4, int i5) {
        String str;
        String str2;
        String[] strArr = f1352b;
        String m372i = i4 < strArr.length ? strArr[i4] : AbstractC0170c.m372i("0x%02x", Integer.valueOf(i4));
        if (i5 == 0) {
            str = GeminiConstants.RELEASE_API_KEY;
        } else {
            String[] strArr2 = f1354d;
            if (i4 != 2 && i4 != 3) {
                if (i4 == 4 || i4 == 6) {
                    str = i5 == 1 ? "ACK" : strArr2[i5];
                } else if (i4 != 7 && i4 != 8) {
                    String[] strArr3 = f1353c;
                    if (i5 < strArr3.length) {
                        str2 = strArr3[i5];
                        AbstractC1547i.m3502b(str2);
                    } else {
                        str2 = strArr2[i5];
                    }
                    str = (i4 != 5 || (i5 & 4) == 0) ? (i4 != 0 || (i5 & 32) == 0) ? str2 : AbstractC2057r.m4311C0(str2, "PRIORITY", "COMPRESSED") : AbstractC2057r.m4311C0(str2, "HEADERS", "PUSH_PROMISE");
                }
            }
            str = strArr2[i5];
        }
        return AbstractC0170c.m372i("%s 0x%08x %5d %-13s %s", z2 ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i3), m372i, str);
    }
}
