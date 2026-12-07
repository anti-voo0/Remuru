package androidx.core.app;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TaskStackBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 implements Iterable<Intent> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f42347c = "TaskStackBuilder";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Intent> f42348a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f42349b;

    /* JADX INFO: compiled from: TaskStackBuilder.java */
    public interface a {
        Intent getSupportParentActivityIntent();
    }

    private q0(Context context) {
        this.f42349b = context;
    }

    public static q0 j(Context context) {
        return new q0(context);
    }

    @Deprecated
    public static q0 m(Context context) {
        return new q0(context);
    }

    public void B(Bundle bundle) {
        if (this.f42348a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f42348a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.e.startActivities(this.f42349b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f42349b.startActivity(intent);
    }

    public q0 b(Intent intent) {
        this.f42348a.add(intent);
        return this;
    }

    public q0 c(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f42349b.getPackageManager());
        }
        if (component != null) {
            f(component);
        }
        b(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q0 e(Activity activity) {
        Intent supportParentActivityIntent = activity instanceof a ? ((a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = t.a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f42349b.getPackageManager());
            }
            f(component);
            b(supportParentActivityIntent);
        }
        return this;
    }

    public q0 f(ComponentName componentName) {
        int size = this.f42348a.size();
        try {
            Intent intentB = t.b(this.f42349b, componentName);
            while (intentB != null) {
                this.f42348a.add(size, intentB);
                intentB = t.b(this.f42349b, intentB.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public q0 i(Class<?> cls) {
        f(new ComponentName(this.f42349b, cls));
        return this;
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f42348a.iterator();
    }

    public Intent l(int i10) {
        return this.f42348a.get(i10);
    }

    @Deprecated
    public Intent n(int i10) {
        return l(i10);
    }

    public int o() {
        return this.f42348a.size();
    }

    public Intent[] q() {
        int size = this.f42348a.size();
        Intent[] intentArr = new Intent[size];
        if (size != 0) {
            intentArr[0] = new Intent(this.f42348a.get(0)).addFlags(268484608);
            for (int i10 = 1; i10 < size; i10++) {
                intentArr[i10] = new Intent(this.f42348a.get(i10));
            }
        }
        return intentArr;
    }

    public PendingIntent s(int i10, int i11) {
        return t(i10, i11, null);
    }

    public PendingIntent t(int i10, int i11, Bundle bundle) {
        if (this.f42348a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
        }
        Intent[] intentArr = (Intent[]) this.f42348a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        return PendingIntent.getActivities(this.f42349b, i10, intentArr, i11, bundle);
    }

    public PendingIntent w(int i10, int i11, Bundle bundle, boolean z10) {
        return t(i10, i0.a(z10, i11), bundle);
    }

    public PendingIntent x(int i10, int i11, boolean z10) {
        return t(i10, i0.a(z10, i11), null);
    }

    public void z() {
        B(null);
    }
}