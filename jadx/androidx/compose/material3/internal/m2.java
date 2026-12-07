package androidx.compose.material3.internal;

import androidx.compose.foundation.interaction.a;
import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.interaction.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: Elevation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/internal/m2;", "", "<init>", "()V", "Landroidx/compose/foundation/interaction/g;", "interaction", "Landroidx/compose/animation/core/n;", "Landroidx/compose/ui/unit/i;", "a", "(Landroidx/compose/foundation/interaction/g;)Landroidx/compose/animation/core/n;", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final m2 f23351a = new m2();

    private m2() {
    }

    @qd.m
    public final androidx.compose.animation.core.n<androidx.compose.ui.unit.i> a(@qd.l androidx.compose.foundation.interaction.g gVar) {
        if ((gVar instanceof l.b) || (gVar instanceof a.b) || (gVar instanceof e.a) || (gVar instanceof c.a)) {
            return n2.f23355b;
        }
        return null;
    }

    @qd.m
    public final androidx.compose.animation.core.n<androidx.compose.ui.unit.i> b(@qd.l androidx.compose.foundation.interaction.g gVar) {
        if (!(gVar instanceof l.b) && !(gVar instanceof a.b)) {
            if (gVar instanceof e.a) {
                return n2.f23357d;
            }
            if (gVar instanceof c.a) {
                return n2.f23356c;
            }
            return null;
        }
        return n2.f23356c;
    }
}