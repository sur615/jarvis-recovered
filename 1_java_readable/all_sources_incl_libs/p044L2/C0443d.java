package p044L2;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import kotlin.jvm.internal.AbstractC1547i;
import p163s2.AbstractC2049j;

/* renamed from: L2.d */
/* loaded from: classes.dex */
public final class C0443d extends Handler {

    /* renamed from: a */
    public static final C0443d f1687a = new C0443d();

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int min;
        AbstractC1547i.m3505e("record", logRecord);
        CopyOnWriteArraySet copyOnWriteArraySet = AbstractC0442c.f1685a;
        String loggerName = logRecord.getLoggerName();
        AbstractC1547i.m3504d("record.loggerName", loggerName);
        int intValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        int i = intValue > level.intValue() ? 5 : logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
        String message = logRecord.getMessage();
        AbstractC1547i.m3504d("record.message", message);
        Throwable thrown = logRecord.getThrown();
        String str = (String) AbstractC0442c.f1686b.get(loggerName);
        if (str == null) {
            str = AbstractC2049j.m4302g1(23, loggerName);
        }
        if (Log.isLoggable(str, i)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i3 = 0;
            while (i3 < length) {
                int m4283N0 = AbstractC2049j.m4283N0(message, '\n', i3, false, 4);
                if (m4283N0 == -1) {
                    m4283N0 = length;
                }
                while (true) {
                    min = Math.min(m4283N0, i3 + 4000);
                    String substring = message.substring(i3, min);
                    AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
                    Log.println(i, str, substring);
                    if (min >= m4283N0) {
                        break;
                    } else {
                        i3 = min;
                    }
                }
                i3 = min + 1;
            }
        }
    }
}
