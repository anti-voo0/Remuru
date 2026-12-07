package androidx.compose.runtime.composer.linkbuffer.changelist;

import kotlin.Metadata;

/* JADX INFO: compiled from: OperationArgContainer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\n\u0010\u0004\u001a\u00060\u0001j\u0002`\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "highBitsParam", "lowBitsParam", "", "a", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;II)J", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class j {
    public static final long a(@qd.l i iVar, int i10, int i11) {
        return (((long) iVar.getInt(i10)) << 32) | (((long) iVar.getInt(i11)) & 4294967295L);
    }
}