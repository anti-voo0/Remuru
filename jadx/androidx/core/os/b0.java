package androidx.core.os;

import android.os.PersistableBundle;
import androidx.annotation.x0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: PersistableBundle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/core/os/b0;", "", "<init>", "()V", "Landroid/os/PersistableBundle;", "persistableBundle", "", "key", "", "value", "", "a", "(Landroid/os/PersistableBundle;Ljava/lang/String;Z)V", "", "b", "(Landroid/os/PersistableBundle;Ljava/lang/String;[Z)V", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(22)
final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b0 f43216a = new b0();

    private b0() {
    }

    @JvmStatic
    public static final void a(@qd.l PersistableBundle persistableBundle, @qd.m String str, boolean z10) {
        persistableBundle.putBoolean(str, z10);
    }

    @JvmStatic
    public static final void b(@qd.l PersistableBundle persistableBundle, @qd.m String str, @qd.l boolean[] zArr) {
        persistableBundle.putBooleanArray(str, zArr);
    }
}