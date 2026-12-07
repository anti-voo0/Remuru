package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.t8;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MotionLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@f7
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u000224B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JQ\u0010\u0012\u001a\u00020\b*\u00020\b2\u0006\u0010\t\u001a\u00020\u000126\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\f\u0012\b\u0012\u00060\u0017R\u00020\u00000\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u00060\u0017R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014H\u0007¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014H\u0007¢\u0006\u0004\b$\u0010%J%\u0010'\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b'\u0010\"J%\u0010)\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010\u001fJ\u0019\u0010+\u001a\u00060*R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b+\u0010,J#\u0010-\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b-\u0010\u001fJ\u001d\u0010.\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014¢\u0006\u0004\b.\u0010\"J\u001d\u0010/\u001a\u00020#2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014¢\u0006\u0004\b/\u0010%J#\u00100\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b0\u0010\"J#\u00101\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b1\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00066"}, d2 = {"Landroidx/constraintlayout/compose/e2;", "", "Landroidx/constraintlayout/compose/g2;", "measurer", "Landroidx/compose/runtime/b5;", "motionProgress", "<init>", "(Landroidx/constraintlayout/compose/g2;Landroidx/compose/runtime/b5;)V", "Landroidx/compose/ui/g0;", "layoutId", "Lkotlin/Function2;", "Lo0/j;", "Lkotlin/ParameterName;", "name", "startBounds", "endBounds", "", "onBoundsChanged", "p", "(Landroidx/compose/ui/g0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "", "id", "Landroidx/compose/runtime/d9;", "Landroidx/constraintlayout/compose/e2$b;", "n", "(Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "tag", "o", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/constraintlayout/compose/e2$b;", "Landroidx/compose/ui/graphics/h2;", "i", "(Ljava/lang/String;Ljava/lang/String;)J", "", "k", "(Ljava/lang/String;Ljava/lang/String;)F", "", "m", "(Ljava/lang/String;Ljava/lang/String;)I", "Landroidx/compose/ui/unit/i;", "j", "Landroidx/compose/ui/unit/a0;", "l", "Landroidx/constraintlayout/compose/e2$a;", "h", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/e2$a;", "c", "e", "g", "d", "f", "a", "Landroidx/constraintlayout/compose/g2;", "b", "Landroidx/compose/runtime/b5;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@s0
@SourceDebugExtension({"SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1651:1\n135#2:1652\n1225#3,6:1653\n169#4:1659\n169#4:1660\n*S KotlinDebug\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope\n*L\n707#1:1652\n874#1:1653,6\n898#1:1659\n956#1:1660\n*E\n"})
public final class e2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f37954c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final g2 f37955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b5 f37956b;

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u001b\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"Landroidx/constraintlayout/compose/e2$a;", "", "", "id", "<init>", "(Landroidx/constraintlayout/compose/e2;Ljava/lang/String;)V", "name", "Landroidx/compose/ui/graphics/h2;", "a", "(Ljava/lang/String;)J", "", "c", "(Ljava/lang/String;)F", "", "e", "(Ljava/lang/String;)I", "Landroidx/compose/ui/unit/i;", "b", "Landroidx/compose/ui/unit/a0;", "d", "Ljava/lang/String;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope$CustomProperties\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1651:1\n169#2:1652\n*S KotlinDebug\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope$CustomProperties\n*L\n818#1:1652\n*E\n"})
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f37957a;

        public a(@qd.l String str) {
            this.f37957a = str;
        }

        public final long a(@qd.l String str) {
            return e2.this.f37955a.G(this.f37957a, str, e2.this.f37956b.d());
        }

        public final float b(@qd.l String str) {
            return e2.this.f37955a.H(this.f37957a, str, e2.this.f37956b.d());
        }

        public final float c(@qd.l String str) {
            return e2.this.f37955a.H(this.f37957a, str, e2.this.f37956b.d());
        }

        public final long d(@qd.l String str) {
            return androidx.compose.ui.unit.b0.v(4294967296L, e2.this.f37955a.H(this.f37957a, str, e2.this.f37956b.d()));
        }

        public final int e(@qd.l String str) {
            return (int) e2.this.f37955a.H(this.f37957a, str, e2.this.f37956b.d());
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u001b\u0010\u0017\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\rR\u0016\u0010\u0019\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/constraintlayout/compose/e2$b;", "", "", "id", "tag", "<init>", "(Landroidx/constraintlayout/compose/e2;Ljava/lang/String;Ljava/lang/String;)V", "e", "()Ljava/lang/String;", "g", "name", "Landroidx/compose/ui/graphics/h2;", "a", "(Ljava/lang/String;)J", "", "c", "(Ljava/lang/String;)F", "", "f", "(Ljava/lang/String;)I", "Landroidx/compose/ui/unit/i;", "b", "Landroidx/compose/ui/unit/a0;", "d", "Ljava/lang/String;", "myId", "myTag", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope$MotionProperties\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1651:1\n169#2:1652\n*S KotlinDebug\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope$MotionProperties\n*L\n858#1:1652\n*E\n"})
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private String f37959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private String f37960b;

        public b(@qd.l String str, @qd.m String str2) {
            this.f37959a = str;
            this.f37960b = str2;
        }

        public final long a(@qd.l String str) {
            return e2.this.f37955a.G(this.f37959a, str, e2.this.f37956b.d());
        }

        public final float b(@qd.l String str) {
            return e2.this.f37955a.H(this.f37959a, str, e2.this.f37956b.d());
        }

        public final float c(@qd.l String str) {
            return e2.this.f37955a.H(this.f37959a, str, e2.this.f37956b.d());
        }

        public final long d(@qd.l String str) {
            return androidx.compose.ui.unit.b0.v(4294967296L, e2.this.f37955a.H(this.f37959a, str, e2.this.f37956b.d()));
        }

        @qd.l
        public final String e() {
            return this.f37959a;
        }

        public final int f(@qd.l String str) {
            return (int) e2.this.f37955a.H(this.f37959a, str, e2.this.f37956b.d());
        }

        @qd.m
        public final String g() {
            return this.f37960b;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope\n*L\n1#1,178:1\n708#2,4:179\n*E\n"})
    public static final class c extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f37962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2 f37963c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj, Function2 function2) {
            super(1);
            this.f37962b = obj;
            this.f37963c = function2;
        }

        public final void d(@qd.l androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("onStartEndBoundsChanged");
            n2Var.b().c("layoutId", this.f37962b);
            n2Var.b().c("onBoundsChanged", this.f37963c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope$onStartEndBoundsChanged$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1651:1\n1225#2,6:1652\n1225#2,6:1658\n1225#2,3:1664\n1228#2,3:1668\n1225#2,6:1671\n1225#2,6:1677\n1225#2,6:1683\n1#3:1667\n*S KotlinDebug\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutScope$onStartEndBoundsChanged$2\n*L\n715#1:1652,6\n718#1:1658,6\n719#1:1664,3\n719#1:1668,3\n722#1:1671,6\n723#1:1677,6\n727#1:1683,6\n*E\n"})
    static final class d extends Lambda implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, androidx.compose.ui.g0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f37964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e2 f37965c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<o0.j, o0.j, Unit> f37966d;

        /* JADX INFO: compiled from: MotionLayout.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/j0;", "it", "", "d", "(Landroidx/compose/ui/layout/j0;)V"}, k = 3, mv = {1, 8, 0})
        static final class a extends Lambda implements Function1<androidx.compose.ui.layout.j0, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e2 f37967b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f37968c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int[] f37969d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.node.h2<o0.j> f37970e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int[] f37971f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.node.h2<o0.j> f37972g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Function2<o0.j, o0.j, Unit> f37973h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(e2 e2Var, String str, int[] iArr, androidx.compose.ui.node.h2<o0.j> h2Var, int[] iArr2, androidx.compose.ui.node.h2<o0.j> h2Var2, Function2<? super o0.j, ? super o0.j, Unit> function2) {
                super(1);
                this.f37967b = e2Var;
                this.f37968c = str;
                this.f37969d = iArr;
                this.f37970e = h2Var;
                this.f37971f = iArr2;
                this.f37972g = h2Var2;
                this.f37973h = function2;
            }

            public final void d(androidx.compose.ui.layout.j0 j0Var) {
                boolean z10;
                androidx.constraintlayout.core.state.v vVarR = this.f37967b.f37955a.I().R(this.f37968c);
                int i10 = vVarR.f39777b;
                int[] iArr = this.f37969d;
                boolean z11 = true;
                if (i10 == iArr[0] && vVarR.f39778c == iArr[1] && vVarR.f39779d == iArr[2] && vVarR.f39780e == iArr[3]) {
                    z10 = false;
                } else {
                    iArr[0] = i10;
                    int i11 = vVarR.f39778c;
                    iArr[1] = i11;
                    int i12 = vVarR.f39779d;
                    iArr[2] = i12;
                    int i13 = vVarR.f39780e;
                    iArr[3] = i13;
                    this.f37970e.b(new o0.j(i10, i11, i12, i13));
                    z10 = true;
                }
                androidx.constraintlayout.core.state.v vVarF = this.f37967b.f37955a.I().F(this.f37968c);
                int i14 = vVarF.f39777b;
                int[] iArr2 = this.f37971f;
                if (i14 == iArr2[0] && vVarF.f39778c == iArr2[1] && vVarF.f39779d == iArr2[2] && vVarF.f39780e == iArr2[3]) {
                    z11 = z10;
                } else {
                    iArr2[0] = i14;
                    int i15 = vVarF.f39778c;
                    iArr2[1] = i15;
                    int i16 = vVarF.f39779d;
                    iArr2[2] = i16;
                    int i17 = vVarF.f39780e;
                    iArr2[3] = i17;
                    this.f37972g.b(new o0.j(i14, i15, i16, i17));
                }
                if (z11) {
                    Function2<o0.j, o0.j, Unit> function2 = this.f37973h;
                    o0.j jVar = (o0.j) this.f37970e.a();
                    if (jVar == null) {
                        o0.j.f114495e.getClass();
                        jVar = o0.j.f114497g;
                    }
                    o0.j jVar2 = (o0.j) this.f37972g.a();
                    if (jVar2 == null) {
                        o0.j.f114495e.getClass();
                        jVar2 = o0.j.f114497g;
                    }
                    function2.invoke(jVar, jVar2);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.layout.j0 j0Var) {
                d(j0Var);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Object obj, e2 e2Var, Function2<? super o0.j, ? super o0.j, Unit> function2) {
            super(3);
            this.f37964b = obj;
            this.f37965c = e2Var;
            this.f37966d = function2;
        }

        @androidx.compose.runtime.q
        public final androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-1096247907);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1096247907, i10, -1, "androidx.constraintlayout.compose.MotionLayoutScope.onStartEndBoundsChanged.<anonymous> (MotionLayout.kt:714)");
            }
            boolean zM = h0Var.M(this.f37964b);
            Object obj = this.f37964b;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = obj.toString();
                h0Var.h0(objR0);
            }
            String str = (String) objR0;
            Object objR02 = h0Var.r0();
            Object obj2 = objR02;
            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                int[] iArr = new int[4];
                for (int i11 = 0; i11 < 4; i11++) {
                    iArr[i11] = 0;
                }
                h0Var.h0(iArr);
                obj2 = iArr;
            }
            int[] iArr2 = (int[]) obj2;
            Object objR03 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            Object obj3 = objR03;
            if (objR03 == aVar.a()) {
                androidx.compose.ui.node.h2 h2Var = new androidx.compose.ui.node.h2();
                o0.j.f114495e.getClass();
                h2Var.b(o0.j.f114497g);
                h0Var.h0(h2Var);
                obj3 = h2Var;
            }
            androidx.compose.ui.node.h2 h2Var2 = (androidx.compose.ui.node.h2) obj3;
            Object objR04 = h0Var.r0();
            Object obj4 = objR04;
            if (objR04 == aVar.a()) {
                int[] iArr3 = new int[4];
                for (int i12 = 0; i12 < 4; i12++) {
                    iArr3[i12] = 0;
                }
                h0Var.h0(iArr3);
                obj4 = iArr3;
            }
            int[] iArr4 = (int[]) obj4;
            Object objR05 = h0Var.r0();
            h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
            Object obj5 = objR05;
            if (objR05 == aVar2.a()) {
                androidx.compose.ui.node.h2 h2Var3 = new androidx.compose.ui.node.h2();
                o0.j.f114495e.getClass();
                h2Var3.b(o0.j.f114497g);
                h0Var.h0(h2Var3);
                obj5 = h2Var3;
            }
            androidx.compose.ui.node.h2 h2Var4 = (androidx.compose.ui.node.h2) obj5;
            boolean zT0 = h0Var.t0(this.f37965c) | h0Var.M(str) | h0Var.t0(iArr2) | h0Var.t0(h2Var2) | h0Var.t0(iArr4) | h0Var.t0(h2Var4) | h0Var.M(this.f37966d);
            e2 e2Var = this.f37965c;
            Function2<o0.j, o0.j, Unit> function2 = this.f37966d;
            Object objR06 = h0Var.r0();
            if (zT0 || objR06 == aVar2.a()) {
                Object aVar3 = new a(e2Var, str, iArr2, h2Var2, iArr4, h2Var4, function2);
                h0Var.h0(aVar3);
                objR06 = aVar3;
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.e2.a(g0Var, (Function1) objR06);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return g0VarA;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.g0 r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    public e2(@qd.l g2 g2Var, @qd.l b5 b5Var) {
        this.f37955a = g2Var;
        this.f37956b = b5Var;
    }

    public final long c(@qd.l String str, @qd.l String str2) {
        return this.f37955a.G(str, str2, this.f37956b.d());
    }

    public final float d(@qd.l String str, @qd.l String str2) {
        return this.f37955a.H(str, str2, this.f37956b.d());
    }

    public final float e(@qd.l String str, @qd.l String str2) {
        return this.f37955a.H(str, str2, this.f37956b.d());
    }

    public final long f(@qd.l String str, @qd.l String str2) {
        return androidx.compose.ui.unit.b0.v(4294967296L, this.f37955a.H(str, str2, this.f37956b.d()));
    }

    public final int g(@qd.l String str, @qd.l String str2) {
        return (int) this.f37955a.H(str, str2, this.f37956b.d());
    }

    @qd.l
    public final a h(@qd.l String str) {
        return new a(str);
    }

    @Deprecated(message = "Deprecated for naming consistency", replaceWith = @ReplaceWith(expression = "customColor(id, name)", imports = {}))
    public final long i(@qd.l String str, @qd.l String str2) {
        return this.f37955a.G(str, str2, this.f37956b.d());
    }

    @Deprecated(message = "Deprecated for naming consistency", replaceWith = @ReplaceWith(expression = "customDistance(id, name)", imports = {}))
    public final float j(@qd.l String str, @qd.l String str2) {
        return this.f37955a.H(str, str2, this.f37956b.d());
    }

    @Deprecated(message = "Deprecated for naming consistency", replaceWith = @ReplaceWith(expression = "customFloat(id, name)", imports = {}))
    public final float k(@qd.l String str, @qd.l String str2) {
        return this.f37955a.H(str, str2, this.f37956b.d());
    }

    @Deprecated(message = "Deprecated for naming consistency", replaceWith = @ReplaceWith(expression = "customFontSize(id, name)", imports = {}))
    public final long l(@qd.l String str, @qd.l String str2) {
        return androidx.compose.ui.unit.b0.v(4294967296L, this.f37955a.H(str, str2, this.f37956b.d()));
    }

    @Deprecated(message = "Deprecated for naming consistency", replaceWith = @ReplaceWith(expression = "customInt(id, name)", imports = {}))
    public final int m(@qd.l String str, @qd.l String str2) {
        return (int) this.f37955a.H(str, str2, this.f37956b.d());
    }

    @Deprecated(message = "Unnecessary composable, name is also inconsistent for custom properties", replaceWith = @ReplaceWith(expression = "customProperties(id)", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final d9<b> n(@qd.l String str, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1417298021, i10, -1, "androidx.constraintlayout.compose.MotionLayoutScope.motionProperties (MotionLayout.kt:873)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(str)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.l(new b(str, null), null, 2, null);
            h0Var.h0(objR0);
        }
        e5 e5Var = (e5) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e5Var;
    }

    @Deprecated(message = "Deprecated for naming consistency", replaceWith = @ReplaceWith(expression = "customProperties(id)", imports = {}))
    @qd.l
    public final b o(@qd.l String str, @qd.l String str2) {
        return new b(str, str2);
    }

    @qd.l
    public final androidx.compose.ui.g0 p(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Object obj, @qd.l Function2<? super o0.j, ? super o0.j, Unit> function2) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new c(obj, function2) : androidx.compose.ui.platform.l2.b(), new d(obj, this, function2));
    }
}