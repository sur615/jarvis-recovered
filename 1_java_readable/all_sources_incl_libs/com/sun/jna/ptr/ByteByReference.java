package com.sun.jna.ptr;

import com.sun.jna.Pointer;

/* loaded from: classes.dex */
public class ByteByReference extends ByReference {
    public ByteByReference() {
        this((byte) 0);
    }

    public byte getValue() {
        return getPointer().getByte(0L);
    }

    public void setValue(byte b3) {
        getPointer().setByte(0L, b3);
    }

    @Override // com.sun.jna.ptr.ByReference, com.sun.jna.PointerType
    public String toString() {
        return String.format("byte@0x%1$x=0x%2$x (%2$d)", Long.valueOf(Pointer.nativeValue(getPointer())), Byte.valueOf(getValue()));
    }

    public ByteByReference(byte b3) {
        super(1);
        setValue(b3);
    }
}
