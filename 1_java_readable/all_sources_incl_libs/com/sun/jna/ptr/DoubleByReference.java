package com.sun.jna.ptr;

import com.sun.jna.Pointer;

/* loaded from: classes.dex */
public class DoubleByReference extends ByReference {
    public DoubleByReference() {
        this(0.0d);
    }

    public double getValue() {
        return getPointer().getDouble(0L);
    }

    public void setValue(double d3) {
        getPointer().setDouble(0L, d3);
    }

    @Override // com.sun.jna.ptr.ByReference, com.sun.jna.PointerType
    public String toString() {
        return String.format("double@0x%x=%s", Long.valueOf(Pointer.nativeValue(getPointer())), Double.valueOf(getValue()));
    }

    public DoubleByReference(double d3) {
        super(8);
        setValue(d3);
    }
}
