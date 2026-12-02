package androidx.room.migration;

import p146o0.InterfaceC1898b;

/* loaded from: classes.dex */
public abstract class Migration {
    public final int endVersion;
    public final int startVersion;

    public Migration(int i, int i3) {
        this.startVersion = i;
        this.endVersion = i3;
    }

    public abstract void migrate(InterfaceC1898b interfaceC1898b);
}
