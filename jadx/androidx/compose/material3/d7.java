package androidx.compose.material3;

import androidx.compose.material3.qs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final d7 f21394a = new d7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f21395b = new androidx.compose.runtime.internal.z(1425358052, false, b.f21398a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f21396c = new androidx.compose.runtime.internal.z(-1179219109, false, a.f21397a);

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$-1179219109$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2144:1\n207#2:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$-1179219109$1\n*L\n1347#1:2145\n*E\n"})
    static final class a implements Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f21397a = new a();

        a() {
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 17) != 16, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1179219109, i10, -1, "androidx.compose.material3.ComposableSingletons$TimePickerKt.lambda$-1179219109.<anonymous> (TimePicker.kt:1346)");
            }
            q50.t(androidx.compose.material3.internal.m3.b(qs.b.f26530h0, h0Var, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262142);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(f9Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$1425358052$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2144:1\n204#2:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$1425358052$1\n*L\n1329#1:2145\n*E\n"})
    static final class b implements Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21398a = new b();

        b() {
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 17) != 16, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1425358052, i10, -1, "androidx.compose.material3.ComposableSingletons$TimePickerKt.lambda$1425358052.<anonymous> (TimePicker.kt:1328)");
            }
            q50.t(androidx.compose.material3.internal.m3.b(qs.b.V, h0Var, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262142);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(f9Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @qd.l
    public final Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> a() {
        return f21396c;
    }

    @qd.l
    public final Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> b() {
        return f21395b;
    }
}