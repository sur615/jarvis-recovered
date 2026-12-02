package p146o0;

import java.io.Closeable;

/* renamed from: o0.g */
/* loaded from: classes.dex */
public interface InterfaceC1903g extends Closeable {
    String getDatabaseName();

    InterfaceC1898b getReadableDatabase();

    InterfaceC1898b getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z2);
}
