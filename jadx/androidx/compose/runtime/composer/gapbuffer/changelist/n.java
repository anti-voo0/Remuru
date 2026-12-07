package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Operations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/n;", "", "<init>", "()V", "", "linePrefix", "a", "(Ljava/lang/String;)Ljava/lang/String;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f29735a = 0;

    public static /* synthetic */ String b(n nVar, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toDebugString");
        }
        if ((i10 & 1) != 0) {
            str = "  ";
        }
        return nVar.a(str);
    }

    @qd.l
    public abstract String a(@qd.l String str);
}