package androidx.compose.runtime;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: OldSynchronization.jvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"androidx/compose/runtime/f"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class e {
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "not expected to be referenced directly as the old version had to be inlined")
    @PublishedApi
    @JvmName(name = "synchronized")
    public static final /* synthetic */ <R> R a(Object obj, Function0<? extends R> function0) {
        return (R) f.a(obj, function0);
    }
}