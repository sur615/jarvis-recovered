package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* renamed from: com.google.crypto.tink.shaded.protobuf.F */
/* loaded from: classes.dex */
public class C1231F extends IOException {

    /* renamed from: b */
    public boolean f4446b;

    /* renamed from: a */
    public static C1231F m2676a() {
        return new C1231F("Protocol message contained an invalid tag (zero).");
    }

    /* renamed from: b */
    public static C1231F m2677b() {
        return new C1231F("Protocol message had invalid UTF-8.");
    }

    /* renamed from: c */
    public static C1230E m2678c() {
        return new C1230E("Protocol message tag had invalid wire type.");
    }

    /* renamed from: d */
    public static C1231F m2679d() {
        return new C1231F("CodedInputStream encountered a malformed varint.");
    }

    /* renamed from: e */
    public static C1231F m2680e() {
        return new C1231F("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* renamed from: f */
    public static C1231F m2681f() {
        return new C1231F("Failed to parse the message.");
    }

    /* renamed from: g */
    public static C1231F m2682g() {
        return new C1231F("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
