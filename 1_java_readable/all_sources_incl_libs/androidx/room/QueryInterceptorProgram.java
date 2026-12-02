package androidx.room;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p146o0.InterfaceC1904h;

/* loaded from: classes.dex */
public final class QueryInterceptorProgram implements InterfaceC1904h {
    private final List<Object> bindArgsCache = new ArrayList();

    private final void saveArgsToCache(int i, Object obj) {
        int size;
        int i3 = i - 1;
        if (i3 >= this.bindArgsCache.size() && (size = this.bindArgsCache.size()) <= i3) {
            while (true) {
                this.bindArgsCache.add(null);
                if (size == i3) {
                    break;
                } else {
                    size++;
                }
            }
        }
        this.bindArgsCache.set(i3, obj);
    }

    @Override // p146o0.InterfaceC1904h
    public void bindBlob(int i, byte[] bArr) {
        AbstractC1547i.m3505e("value", bArr);
        saveArgsToCache(i, bArr);
    }

    @Override // p146o0.InterfaceC1904h
    public void bindDouble(int i, double d3) {
        saveArgsToCache(i, Double.valueOf(d3));
    }

    @Override // p146o0.InterfaceC1904h
    public void bindLong(int i, long j) {
        saveArgsToCache(i, Long.valueOf(j));
    }

    @Override // p146o0.InterfaceC1904h
    public void bindNull(int i) {
        saveArgsToCache(i, null);
    }

    @Override // p146o0.InterfaceC1904h
    public void bindString(int i, String str) {
        AbstractC1547i.m3505e("value", str);
        saveArgsToCache(i, str);
    }

    @Override // p146o0.InterfaceC1904h
    public void clearBindings() {
        this.bindArgsCache.clear();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final List<Object> getBindArgsCache$room_runtime_release() {
        return this.bindArgsCache;
    }
}
