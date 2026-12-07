package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.r8;
import androidx.compose.runtime.t8;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TextFieldLayoutStateCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0001\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0003>6DB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u000e2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u001c\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u001a0\u0019j\u0002`\u001b\u0018\u00010\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010(\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J-\u00102\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u000e2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J'\u0010;\u001a\u0002042\u0006\u00108\u001a\u0002042\u0006\u00109\u001a\u0002042\u0006\u0010:\u001a\u000204H\u0016¢\u0006\u0004\b;\u0010<R/\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010=\u001a\u0004\u0018\u00010\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR/\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010=\u001a\u0004\u0018\u00010\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010IR\u0016\u0010M\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u00105\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Landroidx/compose/foundation/text/input/internal/u6;", "Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/text/m4;", "Landroidx/compose/runtime/snapshots/c1;", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/u6$c;", "nonMeasureInputs", "Landroidx/compose/foundation/text/input/internal/u6$b;", "measureInputs", "Z", "(Landroidx/compose/foundation/text/input/internal/u6$c;Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/m4;", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/input/internal/u6$a;", "", "Lkotlin/ExtensionFunctionType;", "block", "f0", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/text/o4;", "c0", "(Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/o4;", "Landroidx/compose/foundation/text/input/m;", "visualText", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "Landroidx/compose/foundation/text/input/PlacedAnnotation;", "annotations", "Q", "(Landroidx/compose/foundation/text/input/m;Ljava/util/List;Landroidx/compose/foundation/text/input/internal/u6$c;Landroidx/compose/foundation/text/input/internal/u6$b;)Landroidx/compose/ui/text/m4;", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/ui/text/v4;", "textStyle", "", "singleLine", "softWrap", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "g0", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZZLandroidx/compose/foundation/text/m5;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/unit/c;", "constraints", "b0", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;J)Landroidx/compose/ui/text/m4;", "Landroidx/compose/runtime/snapshots/e1;", "value", "c", "(Landroidx/compose/runtime/snapshots/e1;)V", "previous", "current", "applied", "z", "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;", "<set-?>", "a", "Landroidx/compose/runtime/e5;", "Y", "()Landroidx/compose/foundation/text/input/internal/u6$c;", "e0", "(Landroidx/compose/foundation/text/input/internal/u6$c;)V", "b", "X", "()Landroidx/compose/foundation/text/input/internal/u6$b;", "d0", "(Landroidx/compose/foundation/text/input/internal/u6$b;)V", "Landroidx/compose/ui/text/o4;", "textMeasurer", "d", "Landroidx/compose/foundation/text/input/internal/u6$a;", "record", "a0", "()Landroidx/compose/ui/text/m4;", "M", "()Landroidx/compose/runtime/snapshots/e1;", "firstStateRecord", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nTextFieldLayoutStateCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldLayoutStateCache.kt\nandroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 5 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,526:1\n251#1,4:539\n256#1:548\n85#2:527\n117#2,2:528\n85#2:530\n117#2,2:531\n72#3,5:533\n2529#4:538\n2405#4:543\n1941#4:544\n2406#4:546\n2405#4:549\n1941#4:550\n2406#4:552\n33#5:545\n33#5:551\n1#6:547\n1#6:553\n1#6:554\n*S KotlinDebug\n*F\n+ 1 TextFieldLayoutStateCache.kt\nandroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache\n*L\n228#1:539,4\n228#1:548\n70#1:527\n70#1:528,2\n72#1:530\n72#1:531,2\n146#1:533,5\n164#1:538\n228#1:543\n228#1:544\n228#1:546\n254#1:549\n254#1:550\n254#1:552\n228#1:545\n254#1:551\n228#1:547\n254#1:553\n*E\n"})
public final class u6 implements d9<androidx.compose.ui.text.m4>, androidx.compose.runtime.snapshots.c1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f14467e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f14468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f14469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.o4 f14470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private a f14471d;

    /* JADX INFO: compiled from: TextFieldLayoutStateCache.kt */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R4\u0010\u001f\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00170\u0016j\u0002`\u0018\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010;\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u00106R\"\u0010B\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010:\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010E\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010:\u001a\u0004\bC\u0010?\"\u0004\bD\u0010AR$\u0010L\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010T\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010Z\u001a\u00020U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010V\u001a\u0004\bN\u0010W\"\u0004\bX\u0010YR$\u0010a\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`¨\u0006b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/u6$a;", "Landroidx/compose/runtime/snapshots/e1;", "<init>", "()V", "c", "()Landroidx/compose/runtime/snapshots/e1;", "value", "", "b", "(Landroidx/compose/runtime/snapshots/e1;)V", "", "toString", "()Ljava/lang/String;", "", "d", "Ljava/lang/CharSequence;", "v", "()Ljava/lang/CharSequence;", "H", "(Ljava/lang/CharSequence;)V", "visualText", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "Landroidx/compose/foundation/text/input/PlacedAnnotation;", "e", "Ljava/util/List;", "k", "()Ljava/util/List;", "w", "(Ljava/util/List;)V", "annotations", "Landroidx/compose/ui/text/t4;", "f", "Landroidx/compose/ui/text/t4;", "l", "()Landroidx/compose/ui/text/t4;", "x", "(Landroidx/compose/ui/text/t4;)V", "composition", "Landroidx/compose/ui/text/v4;", "g", "Landroidx/compose/ui/text/v4;", "u", "()Landroidx/compose/ui/text/v4;", "G", "(Landroidx/compose/ui/text/v4;)V", "textStyle", "", "h", "Z", "s", "()Z", "E", "(Z)V", "singleLine", "i", "t", "F", "softWrap", "", "j", "n", "()F", "z", "(F)V", "densityValue", "p", "B", "fontScale", "Landroidx/compose/ui/unit/x;", "Landroidx/compose/ui/unit/x;", "q", "()Landroidx/compose/ui/unit/x;", "C", "(Landroidx/compose/ui/unit/x;)V", "layoutDirection", "Landroidx/compose/ui/text/font/y$b;", "m", "Landroidx/compose/ui/text/font/y$b;", "o", "()Landroidx/compose/ui/text/font/y$b;", "A", "(Landroidx/compose/ui/text/font/y$b;)V", "fontFamilyResolver", "Landroidx/compose/ui/unit/c;", "J", "()J", "y", "(J)V", "constraints", "Landroidx/compose/ui/text/m4;", "Landroidx/compose/ui/text/m4;", "r", "()Landroidx/compose/ui/text/m4;", "D", "(Landroidx/compose/ui/text/m4;)V", "layoutResult", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a extends androidx.compose.runtime.snapshots.e1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private CharSequence f14472d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private List<f.e<f.a>> f14473e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private androidx.compose.ui.text.t4 f14474f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private androidx.compose.ui.text.v4 f14475g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f14476h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f14477i;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.m
        private androidx.compose.ui.unit.x f14480l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.m
        private y.b f14481m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @qd.m
        private androidx.compose.ui.text.m4 f14483o;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f14478j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f14479k = Float.NaN;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f14482n = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);

        public final void A(@qd.m y.b bVar) {
            this.f14481m = bVar;
        }

        public final void B(float f10) {
            this.f14479k = f10;
        }

        public final void C(@qd.m androidx.compose.ui.unit.x xVar) {
            this.f14480l = xVar;
        }

        public final void D(@qd.m androidx.compose.ui.text.m4 m4Var) {
            this.f14483o = m4Var;
        }

        public final void E(boolean z10) {
            this.f14476h = z10;
        }

        public final void F(boolean z10) {
            this.f14477i = z10;
        }

        public final void G(@qd.m androidx.compose.ui.text.v4 v4Var) {
            this.f14475g = v4Var;
        }

        public final void H(@qd.m CharSequence charSequence) {
            this.f14472d = charSequence;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        public void b(@qd.l androidx.compose.runtime.snapshots.e1 e1Var) {
            Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord");
            a aVar = (a) e1Var;
            this.f14472d = aVar.f14472d;
            this.f14473e = aVar.f14473e;
            this.f14474f = aVar.f14474f;
            this.f14475g = aVar.f14475g;
            this.f14476h = aVar.f14476h;
            this.f14477i = aVar.f14477i;
            this.f14478j = aVar.f14478j;
            this.f14479k = aVar.f14479k;
            this.f14480l = aVar.f14480l;
            this.f14481m = aVar.f14481m;
            this.f14482n = aVar.f14482n;
            this.f14483o = aVar.f14483o;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        @qd.l
        public androidx.compose.runtime.snapshots.e1 c() {
            return new a();
        }

        @qd.m
        public final List<f.e<f.a>> k() {
            return this.f14473e;
        }

        @qd.m
        public final androidx.compose.ui.text.t4 l() {
            return this.f14474f;
        }

        public final long m() {
            return this.f14482n;
        }

        public final float n() {
            return this.f14478j;
        }

        @qd.m
        public final y.b o() {
            return this.f14481m;
        }

        public final float p() {
            return this.f14479k;
        }

        @qd.m
        public final androidx.compose.ui.unit.x q() {
            return this.f14480l;
        }

        @qd.m
        public final androidx.compose.ui.text.m4 r() {
            return this.f14483o;
        }

        public final boolean s() {
            return this.f14476h;
        }

        public final boolean t() {
            return this.f14477i;
        }

        @qd.l
        public String toString() {
            return "CacheRecord(visualText=" + ((Object) this.f14472d) + ", annotations=" + this.f14473e + ", composition=" + this.f14474f + ", textStyle=" + this.f14475g + ", singleLine=" + this.f14476h + ", softWrap=" + this.f14477i + ", densityValue=" + this.f14478j + ", fontScale=" + this.f14479k + ", layoutDirection=" + this.f14480l + ", fontFamilyResolver=" + this.f14481m + ", constraints=" + ((Object) androidx.compose.ui.unit.c.w(this.f14482n)) + ", layoutResult=" + this.f14483o + ')';
        }

        @qd.m
        public final androidx.compose.ui.text.v4 u() {
            return this.f14475g;
        }

        @qd.m
        public final CharSequence v() {
            return this.f14472d;
        }

        public final void w(@qd.m List<f.e<f.a>> list) {
            this.f14473e = list;
        }

        public final void x(@qd.m androidx.compose.ui.text.t4 t4Var) {
            this.f14474f = t4Var;
        }

        public final void y(long j10) {
            this.f14482n = j10;
        }

        public final void z(float f10) {
            this.f14478j = f10;
        }
    }

    /* JADX INFO: compiled from: TextFieldLayoutStateCache.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0013B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0013\u0010\u001cR\u0017\u0010 \u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010\u001f¨\u0006#"}, d2 = {"Landroidx/compose/foundation/text/input/internal/u6$b;", "", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/unit/c;", "constraints", "<init>", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/unit/e;", "c", "()Landroidx/compose/ui/unit/e;", "b", "Landroidx/compose/ui/unit/x;", "g", "()Landroidx/compose/ui/unit/x;", "Landroidx/compose/ui/text/font/y$b;", "e", "()Landroidx/compose/ui/text/font/y$b;", "d", "J", "()J", "", "F", "()F", "densityValue", "f", "fontScale", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        public static final C0123b f14484g = new C0123b();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private static final r8<b> f14485h = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.unit.e f14486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.unit.x f14487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final y.b f14488c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f14489d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f14490e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f14491f;

        /* JADX INFO: compiled from: TextFieldLayoutStateCache.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/compose/foundation/text/input/internal/u6$b$a", "Landroidx/compose/runtime/r8;", "Landroidx/compose/foundation/text/input/internal/u6$b;", "a", "b", "", "d", "(Landroidx/compose/foundation/text/input/internal/u6$b;Landroidx/compose/foundation/text/input/internal/u6$b;)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements r8<b> {
            a() {
            }

            @Override // androidx.compose.runtime.r8
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public boolean b(b bVar, b bVar2) {
                if (bVar == null || bVar2 == null) {
                    return !((bVar == null) ^ (bVar2 == null));
                }
                return bVar.d() == bVar2.d() && bVar.f() == bVar2.f() && bVar.g() == bVar2.g() && Intrinsics.g(bVar.e(), bVar2.e()) && androidx.compose.ui.unit.c.g(bVar.b(), bVar2.b());
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.u6$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextFieldLayoutStateCache.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/input/internal/u6$b$b;", "", "<init>", "()V", "Landroidx/compose/runtime/r8;", "Landroidx/compose/foundation/text/input/internal/u6$b;", "mutationPolicy", "Landroidx/compose/runtime/r8;", "a", "()Landroidx/compose/runtime/r8;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0123b {
            private C0123b() {
            }

            @qd.l
            public final r8<b> a() {
                return b.f14485h;
            }

            public C0123b(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public /* synthetic */ b(androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.x xVar, y.b bVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(eVar, xVar, bVar, j10);
        }

        public final long b() {
            return this.f14489d;
        }

        @qd.l
        public final androidx.compose.ui.unit.e c() {
            return this.f14486a;
        }

        public final float d() {
            return this.f14490e;
        }

        @qd.l
        public final y.b e() {
            return this.f14488c;
        }

        public final float f() {
            return this.f14491f;
        }

        @qd.l
        public final androidx.compose.ui.unit.x g() {
            return this.f14487b;
        }

        @qd.l
        public String toString() {
            return "MeasureInputs(density=" + this.f14486a + ", densityValue=" + this.f14490e + ", fontScale=" + this.f14491f + ", layoutDirection=" + this.f14487b + ", fontFamilyResolver=" + this.f14488c + ", constraints=" + ((Object) androidx.compose.ui.unit.c.w(this.f14489d)) + ')';
        }

        private b(androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.x xVar, y.b bVar, long j10) {
            this.f14486a = eVar;
            this.f14487b = xVar;
            this.f14488c = bVar;
            this.f14489d = j10;
            this.f14490e = eVar.a();
            this.f14491f = eVar.s0();
        }
    }

    /* JADX INFO: compiled from: TextFieldLayoutStateCache.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0013B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/u6$c;", "", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/ui/text/v4;", "textStyle", "", "singleLine", "softWrap", "isKeyboardTypePhone", "<init>", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZZZ)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/foundation/text/input/internal/n7;", "d", "()Landroidx/compose/foundation/text/input/internal/n7;", "b", "Landroidx/compose/ui/text/v4;", "e", "()Landroidx/compose/ui/text/v4;", "c", "Z", "()Z", "f", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        public static final b f14492f = new b();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private static final r8<c> f14493g = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final n7 f14494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.text.v4 f14495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f14496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f14497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f14498e;

        /* JADX INFO: compiled from: TextFieldLayoutStateCache.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/compose/foundation/text/input/internal/u6$c$a", "Landroidx/compose/runtime/r8;", "Landroidx/compose/foundation/text/input/internal/u6$c;", "a", "b", "", "d", "(Landroidx/compose/foundation/text/input/internal/u6$c;Landroidx/compose/foundation/text/input/internal/u6$c;)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements r8<c> {
            a() {
            }

            @Override // androidx.compose.runtime.r8
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public boolean b(c cVar, c cVar2) {
                if (cVar == null || cVar2 == null) {
                    return !((cVar == null) ^ (cVar2 == null));
                }
                return cVar.d() == cVar2.d() && Intrinsics.g(cVar.e(), cVar2.e()) && cVar.b() == cVar2.b() && cVar.c() == cVar2.c() && cVar.f() == cVar2.f();
            }
        }

        /* JADX INFO: compiled from: TextFieldLayoutStateCache.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/input/internal/u6$c$b;", "", "<init>", "()V", "Landroidx/compose/runtime/r8;", "Landroidx/compose/foundation/text/input/internal/u6$c;", "mutationPolicy", "Landroidx/compose/runtime/r8;", "a", "()Landroidx/compose/runtime/r8;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b {
            private b() {
            }

            @qd.l
            public final r8<c> a() {
                return c.f14493g;
            }

            public b(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public c(@qd.l n7 n7Var, @qd.l androidx.compose.ui.text.v4 v4Var, boolean z10, boolean z11, boolean z12) {
            this.f14494a = n7Var;
            this.f14495b = v4Var;
            this.f14496c = z10;
            this.f14497d = z11;
            this.f14498e = z12;
        }

        public final boolean b() {
            return this.f14496c;
        }

        public final boolean c() {
            return this.f14497d;
        }

        @qd.l
        public final n7 d() {
            return this.f14494a;
        }

        @qd.l
        public final androidx.compose.ui.text.v4 e() {
            return this.f14495b;
        }

        public final boolean f() {
            return this.f14498e;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("NonMeasureInputs(textFieldState=");
            sb2.append(this.f14494a);
            sb2.append(", textStyle=");
            sb2.append(this.f14495b);
            sb2.append(", singleLine=");
            sb2.append(this.f14496c);
            sb2.append(", softWrap=");
            sb2.append(this.f14497d);
            sb2.append(", isKeyboardTypePhone=");
            return androidx.camera.core.impl.r3.a(sb2, this.f14498e, ')');
        }
    }

    public u6() {
        c.f14492f.getClass();
        this.f14468a = t8.k(null, c.f14493g);
        b.f14484g.getClass();
        this.f14469b = t8.k(null, b.f14485h);
        this.f14471d = new a();
    }

    private final androidx.compose.ui.text.m4 Q(androidx.compose.foundation.text.input.m mVar, List<f.e<f.a>> list, c cVar, b bVar) {
        androidx.compose.ui.text.v4 v4VarE;
        a1.d dVarA;
        androidx.compose.ui.text.o4 o4VarC0 = c0(bVar);
        if (cVar.f()) {
            a1.e eVarK = cVar.e().K();
            if (eVarK == null || (dVarA = eVarK.i(0)) == null) {
                dVarA = a1.d.f36b.a();
            }
            v4VarE = cVar.e().e0(new androidx.compose.ui.text.v4(0L, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, w6.a(dVarA), 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16711679, (DefaultConstructorMarker) null));
        } else {
            v4VarE = cVar.e();
        }
        return androidx.compose.ui.text.o4.d(o4VarC0, new androidx.compose.ui.text.f(mVar.toString(), list == null ? EmptyList.f107855a : list), v4VarE, 0, cVar.c(), cVar.b() ? 1 : Integer.MAX_VALUE, null, bVar.b(), bVar.g(), bVar.c(), bVar.e(), false, 1060, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final b X() {
        return (b) this.f14469b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final c Y() {
        return (c) this.f14468a.getValue();
    }

    private final androidx.compose.ui.text.m4 Z(c cVar, b bVar) {
        CharSequence charSequenceV;
        androidx.compose.foundation.text.input.m mVarW = cVar.d().w();
        List<f.e<f.a>> listB = v6.b(mVarW.c(), mVarW.g());
        a aVar = (a) androidx.compose.runtime.snapshots.a0.J(this.f14471d);
        androidx.compose.ui.text.m4 m4VarR = aVar.r();
        if (m4VarR != null && (charSequenceV = aVar.v()) != null && StringsKt.O1(charSequenceV, mVarW) && Intrinsics.g(aVar.k(), listB) && Intrinsics.g(aVar.l(), mVarW.d()) && aVar.s() == cVar.b() && aVar.t() == cVar.c() && aVar.q() == bVar.g() && aVar.n() == bVar.c().a() && aVar.p() == bVar.c().s0() && androidx.compose.ui.unit.c.g(aVar.m(), bVar.b()) && Intrinsics.g(aVar.o(), bVar.e()) && !m4VarR.x().m().a()) {
            androidx.compose.ui.text.v4 v4VarU = aVar.u();
            boolean zA0 = v4VarU != null ? v4VarU.a0(cVar.e()) : false;
            androidx.compose.ui.text.v4 v4VarU2 = aVar.u();
            boolean Z = v4VarU2 != null ? v4VarU2.Z(cVar.e()) : false;
            if (zA0 && Z) {
                return m4VarR;
            }
            if (zA0) {
                return androidx.compose.ui.text.m4.b(m4VarR, new androidx.compose.ui.text.l4(m4VarR.l().n(), cVar.e(), m4VarR.l().i(), m4VarR.l().g(), m4VarR.l().l(), m4VarR.l().h(), m4VarR.l().d(), m4VarR.l().f(), m4VarR.l().e(), m4VarR.l().c(), (DefaultConstructorMarker) null), 0L, 2, null);
            }
        }
        androidx.compose.ui.text.m4 m4VarQ = Q(mVarW, listB, cVar, bVar);
        if (!m4VarQ.equals(m4VarR)) {
            androidx.compose.runtime.snapshots.m.f31262e.getClass();
            androidx.compose.runtime.snapshots.m mVarL = androidx.compose.runtime.snapshots.a0.L();
            if (!mVarL.n()) {
                a aVar2 = this.f14471d;
                synchronized (androidx.compose.runtime.snapshots.a0.O()) {
                    a aVar3 = (a) androidx.compose.runtime.snapshots.a0.y0(aVar2, this, mVarL);
                    aVar3.H(mVarW);
                    aVar3.w(listB);
                    aVar3.x(mVarW.d());
                    aVar3.E(cVar.b());
                    aVar3.F(cVar.c());
                    aVar3.G(cVar.e());
                    aVar3.C(bVar.g());
                    aVar3.z(bVar.d());
                    aVar3.B(bVar.f());
                    aVar3.y(bVar.b());
                    aVar3.A(bVar.e());
                    aVar3.D(m4VarQ);
                    Unit unit = Unit.f107790a;
                }
                androidx.compose.runtime.snapshots.a0.a0(mVarL, this);
                return m4VarQ;
            }
        }
        return m4VarQ;
    }

    private final androidx.compose.ui.text.o4 c0(b bVar) {
        androidx.compose.ui.text.o4 o4Var = this.f14470c;
        if (o4Var != null) {
            return o4Var;
        }
        androidx.compose.ui.text.o4 o4Var2 = new androidx.compose.ui.text.o4(bVar.e(), bVar.c(), bVar.g(), 1);
        this.f14470c = o4Var2;
        return o4Var2;
    }

    private final void d0(b bVar) {
        this.f14469b.setValue(bVar);
    }

    private final void e0(c cVar) {
        this.f14468a.setValue(cVar);
    }

    private final void f0(Function1<? super a, Unit> function1) {
        androidx.compose.runtime.snapshots.m.f31262e.getClass();
        androidx.compose.runtime.snapshots.m mVarL = androidx.compose.runtime.snapshots.a0.L();
        if (mVarL.n()) {
            return;
        }
        a aVar = this.f14471d;
        synchronized (androidx.compose.runtime.snapshots.a0.O()) {
            function1.invoke(androidx.compose.runtime.snapshots.a0.y0(aVar, this, mVarL));
        }
        androidx.compose.runtime.snapshots.a0.a0(mVarL, this);
    }

    @Override // androidx.compose.runtime.snapshots.c1
    @qd.l
    public androidx.compose.runtime.snapshots.e1 M() {
        return this.f14471d;
    }

    @Override // androidx.compose.runtime.d9
    @qd.m
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public androidx.compose.ui.text.m4 getValue() {
        b bVarX;
        c cVarY = Y();
        if (cVarY == null || (bVarX = X()) == null) {
            return null;
        }
        return Z(cVarY, bVarX);
    }

    @qd.l
    public final androidx.compose.ui.text.m4 b0(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l y.b bVar, long j10) {
        b bVar2 = new b(eVar, xVar, bVar, j10, null);
        d0(bVar2);
        c cVarY = Y();
        if (cVarY != null) {
            return Z(cVarY, bVar2);
        }
        androidx.compose.foundation.internal.g.j("Called layoutWithNewMeasureInputs before updateNonMeasureInputs");
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.c1
    public void c(@qd.l androidx.compose.runtime.snapshots.e1 e1Var) {
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord");
        this.f14471d = (a) e1Var;
    }

    public final void g0(@qd.l n7 n7Var, @qd.l androidx.compose.ui.text.v4 v4Var, boolean z10, boolean z11, @qd.l androidx.compose.foundation.text.m5 m5Var) {
        int iV = m5Var.v();
        androidx.compose.ui.text.input.b0.f36631b.getClass();
        e0(new c(n7Var, v4Var, z10, z11, iV == androidx.compose.ui.text.input.b0.f36636g));
    }

    @Override // androidx.compose.runtime.snapshots.c1
    @qd.l
    public androidx.compose.runtime.snapshots.e1 z(@qd.l androidx.compose.runtime.snapshots.e1 e1Var, @qd.l androidx.compose.runtime.snapshots.e1 e1Var2, @qd.l androidx.compose.runtime.snapshots.e1 e1Var3) {
        return e1Var3;
    }
}