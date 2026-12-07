package androidx.compose.ui;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.internal.PlatformOptimizedCancellationException;
import kotlin.Metadata;

/* JADX INFO: compiled from: Modifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/ModifierNodeDetachedCancellationException;", "Landroidx/compose/ui/internal/PlatformOptimizedCancellationException;", "<init>", "()V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class ModifierNodeDetachedCancellationException extends PlatformOptimizedCancellationException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31658b = 8;

    public ModifierNodeDetachedCancellationException() {
        super("The Modifier.Node was detached");
    }
}