package androidx.room.util;

import java.nio.ByteBuffer;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC1547i;

/* loaded from: classes.dex */
public final class UUIDUtil {
    public static final UUID convertByteToUUID(byte[] bArr) {
        AbstractC1547i.m3505e("bytes", bArr);
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        return new UUID(wrap.getLong(), wrap.getLong());
    }

    public static final byte[] convertUUIDToByte(UUID uuid) {
        AbstractC1547i.m3505e("uuid", uuid);
        ByteBuffer wrap = ByteBuffer.wrap(new byte[16]);
        wrap.putLong(uuid.getMostSignificantBits());
        wrap.putLong(uuid.getLeastSignificantBits());
        byte[] array = wrap.array();
        AbstractC1547i.m3504d("buffer.array()", array);
        return array;
    }
}
