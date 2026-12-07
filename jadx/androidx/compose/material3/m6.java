package androidx.compose.material3;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: DynamicTonalPalette.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/m6;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "Landroidx/compose/ui/graphics/h2;", "a", "(Landroid/content/Context;I)J", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.annotation.x0(23)
final class m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final m6 f24903a = new m6();

    private m6() {
    }

    public final long a(@qd.l Context context, @androidx.annotation.n int i10) {
        return androidx.compose.ui.graphics.j2.b(context.getResources().getColor(i10, context.getTheme()));
    }
}