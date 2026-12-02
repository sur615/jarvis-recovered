package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import p146o0.C1901e;
import p146o0.InterfaceC1902f;

/* loaded from: classes.dex */
public final class AutoClosingRoomOpenHelperFactory implements InterfaceC1902f {
    private final AutoCloser autoCloser;
    private final InterfaceC1902f delegate;

    public AutoClosingRoomOpenHelperFactory(InterfaceC1902f interfaceC1902f, AutoCloser autoCloser) {
        AbstractC1547i.m3505e("delegate", interfaceC1902f);
        AbstractC1547i.m3505e("autoCloser", autoCloser);
        this.delegate = interfaceC1902f;
        this.autoCloser = autoCloser;
    }

    @Override // p146o0.InterfaceC1902f
    public AutoClosingRoomOpenHelper create(C1901e c1901e) {
        AbstractC1547i.m3505e("configuration", c1901e);
        return new AutoClosingRoomOpenHelper(this.delegate.create(c1901e), this.autoCloser);
    }
}
