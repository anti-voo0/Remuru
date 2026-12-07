package q6;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid-interop@@17.1.0 */
/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public interface a {

    /* JADX INFO: renamed from: q6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.firebase:firebase-iid-interop@@17.1.0 */
    @KeepForSdk
    public interface InterfaceC1298a {
        @KeepForSdk
        void a(String str);
    }

    @q0
    @KeepForSdk
    String a();

    @KeepForSdk
    void b(@o0 String str, @o0 String str2) throws IOException;

    @KeepForSdk
    void c(InterfaceC1298a interfaceC1298a);

    @o0
    @KeepForSdk
    Task<String> d();

    @KeepForSdk
    String getId();
}