package com.sun.jna;

import com.sun.jna.internal.Cleaner;
import java.io.Closeable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p010C1.AbstractC0087a;

/* loaded from: classes.dex */
public class Memory extends Pointer implements Closeable {
    private static final Map<Long, Reference<Memory>> allocatedMemory = new ConcurrentHashMap();
    private static final WeakMemoryHolder buffers = new WeakMemoryHolder();
    private final Cleaner.Cleanable cleanable;
    protected long size;

    public static final class MemoryDisposer implements Runnable {
        private long peer;

        public MemoryDisposer(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            try {
                Memory.free(this.peer);
            } finally {
                Memory.allocatedMemory.remove(Long.valueOf(this.peer));
                this.peer = 0L;
            }
        }
    }

    public class SharedMemory extends Memory {
        public SharedMemory(long j, long j3) {
            this.size = j3;
            this.peer = Memory.this.peer + j;
        }

        @Override // com.sun.jna.Memory
        public void boundsCheck(long j, long j3) {
            Memory memory = Memory.this;
            memory.boundsCheck((this.peer - memory.peer) + j, j3);
        }

        @Override // com.sun.jna.Memory
        public synchronized void dispose() {
            this.peer = 0L;
        }

        @Override // com.sun.jna.Memory, com.sun.jna.Pointer
        public String toString() {
            return super.toString() + " (shared from " + Memory.this.toString() + ")";
        }
    }

    public Memory(long j) {
        this.size = j;
        if (j <= 0) {
            throw new IllegalArgumentException("Allocation size must be greater than zero");
        }
        long malloc = malloc(j);
        this.peer = malloc;
        if (malloc != 0) {
            allocatedMemory.put(Long.valueOf(malloc), new WeakReference(this));
            this.cleanable = Cleaner.getCleaner().register(this, new MemoryDisposer(this.peer));
        } else {
            throw new OutOfMemoryError("Cannot allocate " + j + " bytes");
        }
    }

    public static void disposeAll() {
        Iterator it = new ArrayList(allocatedMemory.values()).iterator();
        while (it.hasNext()) {
            Memory memory = (Memory) ((Reference) it.next()).get();
            if (memory != null) {
                memory.close();
            }
        }
    }

    public static void free(long j) {
        if (j != 0) {
            Native.free(j);
        }
    }

    public static long malloc(long j) {
        return Native.malloc(j);
    }

    public static void purge() {
        buffers.clean();
    }

    private Pointer shareReferenceIfInBounds(Pointer pointer) {
        if (pointer == null) {
            return null;
        }
        long j = pointer.peer - this.peer;
        return (j < 0 || j >= this.size) ? pointer : share(j);
    }

    public Memory align(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(i, "Byte boundary must be positive: "));
        }
        for (int i3 = 0; i3 < 32; i3++) {
            if (i == (1 << i3)) {
                long j = i;
                long j3 = ~(j - 1);
                long j4 = this.peer;
                if ((j4 & j3) == j4) {
                    return this;
                }
                long j5 = ((j + j4) - 1) & j3;
                long j6 = (this.size + j4) - j5;
                if (j6 > 0) {
                    return (Memory) share(j5 - j4, j6);
                }
                throw new IllegalArgumentException("Insufficient memory to align to the requested boundary");
            }
        }
        throw new IllegalArgumentException("Byte boundary must be a power of two");
    }

    public void boundsCheck(long j, long j3) {
        if (j < 0) {
            throw new IndexOutOfBoundsException("Invalid offset: " + j);
        }
        long j4 = j + j3;
        if (j4 <= this.size) {
            return;
        }
        throw new IndexOutOfBoundsException("Bounds exceeds available space : size=" + this.size + ", offset=" + j4);
    }

    public void clear() {
        clear(this.size);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.peer = 0L;
        Cleaner.Cleanable cleanable = this.cleanable;
        if (cleanable != null) {
            cleanable.clean();
        }
    }

    @Deprecated
    public void dispose() {
        close();
    }

    public String dump() {
        return dump(0L, (int) size());
    }

    @Override // com.sun.jna.Pointer
    public byte getByte(long j) {
        boundsCheck(j, 1L);
        return super.getByte(j);
    }

    @Override // com.sun.jna.Pointer
    public ByteBuffer getByteBuffer(long j, long j3) {
        boundsCheck(j, j3);
        ByteBuffer byteBuffer = super.getByteBuffer(j, j3);
        buffers.put(byteBuffer, this);
        return byteBuffer;
    }

    @Override // com.sun.jna.Pointer
    public char getChar(long j) {
        boundsCheck(j, Native.WCHAR_SIZE);
        return super.getChar(j);
    }

    @Override // com.sun.jna.Pointer
    public double getDouble(long j) {
        boundsCheck(j, 8L);
        return super.getDouble(j);
    }

    @Override // com.sun.jna.Pointer
    public float getFloat(long j) {
        boundsCheck(j, 4L);
        return super.getFloat(j);
    }

    @Override // com.sun.jna.Pointer
    public int getInt(long j) {
        boundsCheck(j, 4L);
        return super.getInt(j);
    }

    @Override // com.sun.jna.Pointer
    public long getLong(long j) {
        boundsCheck(j, 8L);
        return super.getLong(j);
    }

    @Override // com.sun.jna.Pointer
    public Pointer getPointer(long j) {
        boundsCheck(j, Native.POINTER_SIZE);
        return shareReferenceIfInBounds(super.getPointer(j));
    }

    @Override // com.sun.jna.Pointer
    public short getShort(long j) {
        boundsCheck(j, 2L);
        return super.getShort(j);
    }

    @Override // com.sun.jna.Pointer
    public String getString(long j, String str) {
        boundsCheck(j, 0L);
        return super.getString(j, str);
    }

    @Override // com.sun.jna.Pointer
    public String getWideString(long j) {
        boundsCheck(j, 0L);
        return super.getWideString(j);
    }

    @Override // com.sun.jna.Pointer
    public void read(long j, byte[] bArr, int i, int i3) {
        boundsCheck(j, i3);
        super.read(j, bArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void setByte(long j, byte b3) {
        boundsCheck(j, 1L);
        super.setByte(j, b3);
    }

    @Override // com.sun.jna.Pointer
    public void setChar(long j, char c3) {
        boundsCheck(j, Native.WCHAR_SIZE);
        super.setChar(j, c3);
    }

    @Override // com.sun.jna.Pointer
    public void setDouble(long j, double d3) {
        boundsCheck(j, 8L);
        super.setDouble(j, d3);
    }

    @Override // com.sun.jna.Pointer
    public void setFloat(long j, float f3) {
        boundsCheck(j, 4L);
        super.setFloat(j, f3);
    }

    @Override // com.sun.jna.Pointer
    public void setInt(long j, int i) {
        boundsCheck(j, 4L);
        super.setInt(j, i);
    }

    @Override // com.sun.jna.Pointer
    public void setLong(long j, long j3) {
        boundsCheck(j, 8L);
        super.setLong(j, j3);
    }

    @Override // com.sun.jna.Pointer
    public void setPointer(long j, Pointer pointer) {
        boundsCheck(j, Native.POINTER_SIZE);
        super.setPointer(j, pointer);
    }

    @Override // com.sun.jna.Pointer
    public void setShort(long j, short s3) {
        boundsCheck(j, 2L);
        super.setShort(j, s3);
    }

    @Override // com.sun.jna.Pointer
    public void setString(long j, String str, String str2) {
        boundsCheck(j, Native.getBytes(str, str2).length + 1);
        super.setString(j, str, str2);
    }

    @Override // com.sun.jna.Pointer
    public void setWideString(long j, String str) {
        boundsCheck(j, (str.length() + 1) * Native.WCHAR_SIZE);
        super.setWideString(j, str);
    }

    @Override // com.sun.jna.Pointer
    public Pointer share(long j) {
        return share(j, size() - j);
    }

    public long size() {
        return this.size;
    }

    @Override // com.sun.jna.Pointer
    public String toString() {
        return "allocated@0x" + Long.toHexString(this.peer) + " (" + this.size + " bytes)";
    }

    public boolean valid() {
        return this.peer != 0;
    }

    @Override // com.sun.jna.Pointer
    public void write(long j, byte[] bArr, int i, int i3) {
        boundsCheck(j, i3);
        super.write(j, bArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public Pointer share(long j, long j3) {
        boundsCheck(j, j3);
        return new SharedMemory(j, j3);
    }

    @Override // com.sun.jna.Pointer
    public void read(long j, short[] sArr, int i, int i3) {
        boundsCheck(j, i3 * 2);
        super.read(j, sArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void write(long j, short[] sArr, int i, int i3) {
        boundsCheck(j, i3 * 2);
        super.write(j, sArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void read(long j, char[] cArr, int i, int i3) {
        boundsCheck(j, Native.WCHAR_SIZE * i3);
        super.read(j, cArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void write(long j, char[] cArr, int i, int i3) {
        boundsCheck(j, Native.WCHAR_SIZE * i3);
        super.write(j, cArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void read(long j, int[] iArr, int i, int i3) {
        boundsCheck(j, i3 * 4);
        super.read(j, iArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void write(long j, int[] iArr, int i, int i3) {
        boundsCheck(j, i3 * 4);
        super.write(j, iArr, i, i3);
    }

    public Memory() {
        this.cleanable = null;
    }

    @Override // com.sun.jna.Pointer
    public void read(long j, long[] jArr, int i, int i3) {
        boundsCheck(j, i3 * 8);
        super.read(j, jArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void write(long j, long[] jArr, int i, int i3) {
        boundsCheck(j, i3 * 8);
        super.write(j, jArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void read(long j, float[] fArr, int i, int i3) {
        boundsCheck(j, i3 * 4);
        super.read(j, fArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void write(long j, float[] fArr, int i, int i3) {
        boundsCheck(j, i3 * 4);
        super.write(j, fArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void read(long j, double[] dArr, int i, int i3) {
        boundsCheck(j, i3 * 8);
        super.read(j, dArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void write(long j, double[] dArr, int i, int i3) {
        boundsCheck(j, i3 * 8);
        super.write(j, dArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void read(long j, Pointer[] pointerArr, int i, int i3) {
        boundsCheck(j, Native.POINTER_SIZE * i3);
        super.read(j, pointerArr, i, i3);
    }

    @Override // com.sun.jna.Pointer
    public void write(long j, Pointer[] pointerArr, int i, int i3) {
        boundsCheck(j, Native.POINTER_SIZE * i3);
        super.write(j, pointerArr, i, i3);
    }
}
