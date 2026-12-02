package com.sun.jna;

/* loaded from: classes.dex */
public abstract class IntegerType extends Number implements NativeMapped {
    private static final long serialVersionUID = 1;
    private Number number;
    private int size;
    private boolean unsigned;
    private long value;

    public IntegerType(int i) {
        this(i, 0L, false);
    }

    public static final int compare(long j, long j3) {
        if (j == j3) {
            return 0;
        }
        return j < j3 ? -1 : 1;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.number.doubleValue();
    }

    public boolean equals(Object obj) {
        return (obj instanceof IntegerType) && this.number.equals(((IntegerType) obj).number);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.number.floatValue();
    }

    @Override // com.sun.jna.NativeMapped
    public Object fromNative(Object obj, FromNativeContext fromNativeContext) {
        long longValue = obj == null ? 0L : ((Number) obj).longValue();
        IntegerType integerType = (IntegerType) Klass.newInstance(getClass());
        integerType.setValue(longValue);
        return integerType;
    }

    public int hashCode() {
        return this.number.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    @Override // com.sun.jna.NativeMapped
    public Class<?> nativeType() {
        return this.number.getClass();
    }

    public void setValue(long j) {
        long j3;
        this.value = j;
        int i = this.size;
        if (i == 1) {
            if (this.unsigned) {
                this.value = 255 & j;
            }
            byte b3 = (byte) j;
            j3 = b3;
            this.number = Byte.valueOf(b3);
        } else if (i == 2) {
            if (this.unsigned) {
                this.value = 65535 & j;
            }
            short s3 = (short) j;
            j3 = s3;
            this.number = Short.valueOf(s3);
        } else if (i == 4) {
            if (this.unsigned) {
                this.value = 4294967295L & j;
            }
            int i3 = (int) j;
            j3 = i3;
            this.number = Integer.valueOf(i3);
        } else {
            if (i != 8) {
                throw new IllegalArgumentException("Unsupported size: " + this.size);
            }
            this.number = Long.valueOf(j);
            j3 = j;
        }
        int i4 = this.size;
        if (i4 < 8) {
            long j4 = ~((serialVersionUID << (i4 * 8)) - serialVersionUID);
            if ((j >= 0 || j3 == j) && (j < 0 || (j4 & j) == 0)) {
                return;
            }
            throw new IllegalArgumentException("Argument value 0x" + Long.toHexString(j) + " exceeds native capacity (" + this.size + " bytes) mask=0x" + Long.toHexString(j4));
        }
    }

    @Override // com.sun.jna.NativeMapped
    public Object toNative() {
        return this.number;
    }

    public String toString() {
        return this.number.toString();
    }

    public IntegerType(int i, boolean z2) {
        this(i, 0L, z2);
    }

    public static <T extends IntegerType> int compare(T t3, T t4) {
        if (t3 == t4) {
            return 0;
        }
        if (t3 == null) {
            return 1;
        }
        if (t4 == null) {
            return -1;
        }
        return compare(t3.longValue(), t4.longValue());
    }

    public IntegerType(int i, long j) {
        this(i, j, false);
    }

    public static int compare(IntegerType integerType, long j) {
        if (integerType == null) {
            return 1;
        }
        return compare(integerType.longValue(), j);
    }

    public IntegerType(int i, long j, boolean z2) {
        this.size = i;
        this.unsigned = z2;
        setValue(j);
    }
}
