package p142n0;

import android.content.SharedPreferences;
import android.util.Pair;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p143n1.AbstractC1880f;
import p161s.C2013c;
import p164t.AbstractC2059a;

/* renamed from: n0.a */
/* loaded from: classes.dex */
public final class SharedPreferencesEditorC1872a implements SharedPreferences.Editor {

    /* renamed from: a */
    public final SharedPreferencesC1873b f6476a;

    /* renamed from: b */
    public final SharedPreferences.Editor f6477b;

    /* renamed from: d */
    public final AtomicBoolean f6479d = new AtomicBoolean(false);

    /* renamed from: c */
    public final CopyOnWriteArrayList f6478c = new CopyOnWriteArrayList();

    public SharedPreferencesEditorC1872a(SharedPreferencesC1873b sharedPreferencesC1873b, SharedPreferences.Editor editor) {
        this.f6476a = sharedPreferencesC1873b;
        this.f6477b = editor;
    }

    /* renamed from: a */
    public final void m4129a() {
        if (this.f6479d.getAndSet(false)) {
            SharedPreferencesC1873b sharedPreferencesC1873b = this.f6476a;
            for (String str : ((HashMap) sharedPreferencesC1873b.getAll()).keySet()) {
                if (!this.f6478c.contains(str) && !SharedPreferencesC1873b.m4133d(str)) {
                    this.f6477b.remove(sharedPreferencesC1873b.m4134b(str));
                }
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        m4129a();
        this.f6477b.apply();
        m4130b();
        this.f6478c.clear();
    }

    /* renamed from: b */
    public final void m4130b() {
        SharedPreferencesC1873b sharedPreferencesC1873b = this.f6476a;
        Iterator it = sharedPreferencesC1873b.f6481b.iterator();
        while (it.hasNext()) {
            SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) it.next();
            Iterator it2 = this.f6478c.iterator();
            while (it2.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferencesC1873b, (String) it2.next());
            }
        }
    }

    /* renamed from: c */
    public final void m4131c(byte[] bArr, String str) {
        SharedPreferencesC1873b sharedPreferencesC1873b = this.f6476a;
        sharedPreferencesC1873b.getClass();
        if (SharedPreferencesC1873b.m4133d(str)) {
            throw new SecurityException(AbstractC2059a.m4317a(str, " is a reserved key for the encryption keyset."));
        }
        this.f6478c.add(str);
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String m4134b = sharedPreferencesC1873b.m4134b(str);
            try {
                Pair pair = new Pair(m4134b, new String(AbstractC1880f.m4142b(sharedPreferencesC1873b.f6483d.mo2065a(bArr, m4134b.getBytes(StandardCharsets.UTF_8))), "US-ASCII"));
                this.f6477b.putString((String) pair.first, (String) pair.second);
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        } catch (GeneralSecurityException e3) {
            throw new SecurityException("Could not encrypt data: " + e3.getMessage(), e3);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.f6479d.set(true);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6478c;
        m4129a();
        try {
            return this.f6477b.commit();
        } finally {
            m4130b();
            copyOnWriteArrayList.clear();
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z2) {
        ByteBuffer allocate = ByteBuffer.allocate(5);
        allocate.putInt(5);
        allocate.put(z2 ? (byte) 1 : (byte) 0);
        m4131c(allocate.array(), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f3) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt(4);
        allocate.putFloat(f3);
        m4131c(allocate.array(), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt(2);
        allocate.putInt(i);
        m4131c(allocate.array(), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        ByteBuffer allocate = ByteBuffer.allocate(12);
        allocate.putInt(3);
        allocate.putLong(j);
        m4131c(allocate.array(), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        if (str2 == null) {
            str2 = "__NULL__";
        }
        byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        ByteBuffer allocate = ByteBuffer.allocate(length + 8);
        allocate.putInt(0);
        allocate.putInt(length);
        allocate.put(bytes);
        m4131c(allocate.array(), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        if (set == null) {
            set = new C2013c(0);
            set.add("__NULL__");
        }
        ArrayList arrayList = new ArrayList(set.size());
        int size = set.size() * 4;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            byte[] bytes = ((String) it.next()).getBytes(StandardCharsets.UTF_8);
            arrayList.add(bytes);
            size += bytes.length;
        }
        ByteBuffer allocate = ByteBuffer.allocate(size + 4);
        allocate.putInt(1);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            byte[] bArr = (byte[]) it2.next();
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        m4131c(allocate.array(), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        SharedPreferencesC1873b sharedPreferencesC1873b = this.f6476a;
        sharedPreferencesC1873b.getClass();
        if (SharedPreferencesC1873b.m4133d(str)) {
            throw new SecurityException(AbstractC2059a.m4317a(str, " is a reserved key for the encryption keyset."));
        }
        this.f6477b.remove(sharedPreferencesC1873b.m4134b(str));
        this.f6478c.add(str);
        return this;
    }
}
