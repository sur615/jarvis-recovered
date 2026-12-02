package p065R1;

import android.text.Editable;
import android.text.TextWatcher;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import com.jarvis.assistant.p104ui.settings.PersonaActivity;
import p120h.AbstractActivityC1430i;
import p163s2.AbstractC2049j;

/* renamed from: R1.h */
/* loaded from: classes.dex */
public final class C0717h implements TextWatcher {

    /* renamed from: b */
    public final /* synthetic */ int f2389b;

    /* renamed from: c */
    public final /* synthetic */ AbstractActivityC1430i f2390c;

    public /* synthetic */ C0717h(AbstractActivityC1430i abstractActivityC1430i, int i) {
        this.f2389b = i;
        this.f2390c = abstractActivityC1430i;
    }

    /* renamed from: a */
    private final void m1544a(Editable editable) {
    }

    /* renamed from: b */
    private final void m1545b(Editable editable) {
    }

    /* renamed from: c */
    private final void m1546c(int i, int i3, int i4, CharSequence charSequence) {
    }

    /* renamed from: d */
    private final void m1547d(int i, int i3, int i4, CharSequence charSequence) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i = this.f2389b;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i3, int i4) {
        int i5 = this.f2389b;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i3, int i4) {
        String str;
        String obj;
        AbstractActivityC1430i abstractActivityC1430i = this.f2390c;
        switch (this.f2389b) {
            case 0:
                if (charSequence == null || (obj = charSequence.toString()) == null || (str = AbstractC2049j.m4303h1(obj).toString()) == null) {
                    str = GeminiConstants.RELEASE_API_KEY;
                }
                MemoryActivity memoryActivity = (MemoryActivity) abstractActivityC1430i;
                memoryActivity.f4744G = str;
                memoryActivity.m3133v();
                break;
            default:
                int i5 = PersonaActivity.f4767E;
                ((PersonaActivity) abstractActivityC1430i).m3149z();
                break;
        }
    }
}
