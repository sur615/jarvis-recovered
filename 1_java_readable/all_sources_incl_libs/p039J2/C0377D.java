package p039J2;

import com.sun.jna.Platform;
import java.io.IOException;
import p010C1.AbstractC0087a;

/* renamed from: J2.D */
/* loaded from: classes.dex */
public final class C0377D extends IOException {

    /* renamed from: b */
    public final int f1323b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0377D(int i) {
        super("stream was reset: ".concat(r0));
        String str;
        AbstractC0087a.m252y(i, "errorCode");
        switch (i) {
            case 1:
                str = "NO_ERROR";
                break;
            case 2:
                str = "PROTOCOL_ERROR";
                break;
            case 3:
                str = "INTERNAL_ERROR";
                break;
            case 4:
                str = "FLOW_CONTROL_ERROR";
                break;
            case 5:
                str = "SETTINGS_TIMEOUT";
                break;
            case 6:
                str = "STREAM_CLOSED";
                break;
            case Platform.AIX /* 7 */:
                str = "FRAME_SIZE_ERROR";
                break;
            case Platform.ANDROID /* 8 */:
                str = "REFUSED_STREAM";
                break;
            case Platform.GNU /* 9 */:
                str = "CANCEL";
                break;
            case 10:
                str = "COMPRESSION_ERROR";
                break;
            case Platform.NETBSD /* 11 */:
                str = "CONNECT_ERROR";
                break;
            case 12:
                str = "ENHANCE_YOUR_CALM";
                break;
            case 13:
                str = "INADEQUATE_SECURITY";
                break;
            case 14:
                str = "HTTP_1_1_REQUIRED";
                break;
            default:
                str = "null";
                break;
        }
        this.f1323b = i;
    }
}
