package com.jarvis.assistant.p104ui.settings;

import android.os.Bundle;
import android.view.View;
import com.jarvis.assistant.R;
import p070S2.AbstractC0730a;
import p120h.AbstractActivityC1430i;

/* loaded from: classes.dex */
public final class SettingsActivity extends AbstractActivityC1430i {
    @Override // p120h.AbstractActivityC1430i, p096b.AbstractActivityC1120o, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC0730a.m1577d(this);
        super.onCreate(bundle);
        setContentView(R.layout.activity_settings);
        View findViewById = findViewById(R.id.settingsContainer);
        if (findViewById != null) {
            AbstractC0730a.m1576c(findViewById);
        }
    }
}
