package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.File;
import p004B.C0031a;
import p127j0.AbstractC1503f;
import p127j0.ExecutorC1500c;

/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            AbstractC1503f.m3489s(context, new ExecutorC1500c(0), new C0031a(28, this), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if (!"WRITE_SKIP_FILE".equals(string)) {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        Log.d("ProfileInstaller", "RESULT_DELETE_SKIP_FILE_SUCCESS");
                        setResultCode(11);
                        return;
                    }
                    return;
                }
                C0031a c0031a = new C0031a(28, this);
                try {
                    AbstractC1503f.m3475e(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                    c0031a.mo90e(10, null);
                    return;
                } catch (PackageManager.NameNotFoundException e) {
                    c0031a.mo90e(7, e);
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            Process.sendSignal(Process.myPid(), 10);
            Log.d("ProfileInstaller", GeminiConstants.RELEASE_API_KEY);
            setResultCode(12);
        } else {
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            C0031a c0031a2 = new C0031a(28, this);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                c0031a2.mo90e(16, null);
            } else if (AbstractC1503f.m3473c(context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
                c0031a2.mo90e(14, null);
            } else {
                c0031a2.mo90e(15, null);
            }
        }
    }
}
