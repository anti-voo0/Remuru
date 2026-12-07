package androidx.compose.foundation.text.input.internal;

import android.icu.text.DecimalFormatSymbols;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextFieldLayoutStateCache.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/input/internal/i1;", "", "<init>", "()V", "La1/d;", "locale", "", "a", "(La1/d;)B", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(28)
final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final i1 f13988a = new i1();

    private i1() {
    }

    public final byte a(@qd.l a1.d dVar) {
        return Character.getDirectionality(Character.codePointAt(h1.a(DecimalFormatSymbols.getInstance(dVar.b()))[0], 0));
    }
}