package androidx.compose.material3;

import androidx.compose.material3.f60;
import androidx.compose.material3.internal.p2;
import androidx.compose.material3.qs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TimePickerDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u00198G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/z50;", "", "<init>", "()V", "Lkotlin/Function0;", "", "onDisplayModeChange", "Landroidx/compose/material3/f60;", "displayMode", "Landroidx/compose/ui/g0;", "modifier", "c", "(Lkotlin/jvm/functions/Function0;ILandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V", "e", "(ILandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "b", "F", "h", "()F", "MinHeightForTimePicker", "Landroidx/compose/ui/graphics/h2;", "g", "(Landroidx/compose/runtime/h0;I)J", "containerColor", "Landroidx/compose/ui/graphics/j5;", "i", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,336:1\n113#2:337\n113#2:340\n240#3:338\n243#3:339\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults\n*L\n297#1:337\n250#1:340\n302#1:338\n304#1:339\n*E\n"})
public final class z50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final z50 f29357a = new z50();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f29358b = 300;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f29359c = 0;

    /* JADX INFO: compiled from: TimePickerDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults$DisplayModeToggle$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,336:1\n249#2:337\n246#2:338\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults$DisplayModeToggle$1\n*L\n279#1:337\n281#1:338\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f29360a;

        a(int i10) {
            this.f29360a = i10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-698026161, i10, -1, "androidx.compose.material3.TimePickerDialogDefaults.DisplayModeToggle.<anonymous> (TimePickerDialog.kt:266)");
            }
            int i11 = this.f29360a;
            f60.a aVar = f60.f21941b;
            aVar.getClass();
            androidx.compose.ui.graphics.vector.d dVarA = i11 == f60.f21942c ? p2.c.f23395a.a() : p2.c.f23395a.b();
            int i12 = this.f29360a;
            aVar.getClass();
            ni.p(dVarA, androidx.compose.material3.internal.m3.b(i12 == f60.f21942c ? qs.b.f26534j0 : qs.b.f26532i0, h0Var, 0), null, 0L, h0Var, 0, 12);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    private z50() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(z50 z50Var, Function0 function0, int i10, androidx.compose.ui.g0 g0Var, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        z50Var.c(function0, i10, g0Var, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(z50 z50Var, int i10, androidx.compose.ui.g0 g0Var, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        z50Var.e(i10, g0Var, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(@qd.l final Function0<Unit> function0, final int i10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        Function0<Unit> function02;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1283607635);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i11 & 6) == 0) {
                i13 = (h0VarA0.t0(function02) ? 4 : 2) | i11;
            } else {
                i13 = i11;
            }
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= h0VarA0.T(i10) ? 32 : 16;
        }
        int i14 = i12 & 4;
        if (i14 == 0) {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if (h0VarA0.r((i13 & org.objectweb.asm.w.H2) == 146, i13 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
            } else {
                androidx.compose.ui.g0 g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1283607635, i13, -1, "androidx.compose.material3.TimePickerDialogDefaults.DisplayModeToggle (TimePickerDialog.kt:264)");
                }
                ei.D(function02, g0Var4, false, null, null, null, androidx.compose.runtime.internal.a0.e(-698026161, true, new a(i10), h0VarA0, 54), h0VarA0, (i13 & 14) | 1572864 | ((i13 >> 3) & org.objectweb.asm.w.Y1), 60);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.y50
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return z50.d(this.f29108a, function0, i10, g0Var3, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i13 |= androidx.media3.exoplayer.i5.R0;
        g0Var2 = g0Var;
        if (h0VarA0.r((i13 & org.objectweb.asm.w.H2) == 146, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(final int i10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1546564986);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = i11 | (h0VarA0.T(i10) ? 4 : 2);
        } else {
            i13 = i11;
        }
        int i14 = i12 & 2;
        if (i14 == 0) {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if (h0VarA0.r((i13 & 19) == 18, i13 & 1)) {
                h0Var2 = h0VarA0;
                h0Var2.E();
                g0Var3 = g0Var2;
            } else {
                androidx.compose.ui.g0 g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1546564986, i13, -1, "androidx.compose.material3.TimePickerDialogDefaults.Title (TimePickerDialog.kt:294)");
                }
                androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(g0Var4, 0.0f, 0.0f, 0.0f, 20, 7, null);
                androidx.compose.ui.g0 g0Var5 = g0Var4;
                androidx.compose.ui.text.v4 v4VarY = qj.f26453a.e(h0VarA0, 6).y();
                f60.f21941b.getClass();
                h0Var2 = h0VarA0;
                q50.t(androidx.compose.material3.internal.m3.b(i10 == f60.f21942c ? qs.b.W : qs.b.U, h0VarA0, 0), g0VarW, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, v4VarY, h0Var2, 0, 0, 131068);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var5;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.x50
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return z50.f(this.f28803a, i10, g0Var3, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i13 |= 48;
        g0Var2 = g0Var;
        if (h0VarA0.r((i13 & 19) == 18, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getContainerColor")
    public final long g(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-443775449, i10, -1, "androidx.compose.material3.TimePickerDialogDefaults.<get-containerColor> (TimePickerDialog.kt:242)");
        }
        long jR = r6.r(c0.y.f68306a.f(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    public final float h() {
        return f29358b;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 i(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1241096723, i10, -1, "androidx.compose.material3.TimePickerDialogDefaults.<get-shape> (TimePickerDialog.kt:246)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.y.f68306a.h(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }
}