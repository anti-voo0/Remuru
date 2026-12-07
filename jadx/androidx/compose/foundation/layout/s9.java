package androidx.compose.foundation.layout;

import android.graphics.Insets;
import androidx.compose.foundation.layout.cc;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bc\u0018\u0000 \f2\u00020\u0001:\u0001\fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007H&¢\u0006\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/s9;", "", "Landroid/graphics/Insets;", "insets", "", "f", "(Landroid/graphics/Insets;)I", "", "x", "y", "d", "(FF)F", "a", "b", "oldInsets", "newValue", "e", "(Landroid/graphics/Insets;I)Landroid/graphics/Insets;", "Lo0/g;", "available", "c", "(J)J", "Landroidx/compose/ui/unit/d0;", "remaining", "g", "(JF)J", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(30)
interface s9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f10409a = a.f10410a;

    /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0004\u000b\u000f\u0013\u0017\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/s9$a;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/cc;", "side", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/foundation/layout/s9;", "a", "(ILandroidx/compose/ui/unit/x;)Landroidx/compose/foundation/layout/s9;", "androidx/compose/foundation/layout/s9$a$b", "b", "Landroidx/compose/foundation/layout/s9$a$b;", "LeftSideCalculator", "androidx/compose/foundation/layout/s9$a$d", "c", "Landroidx/compose/foundation/layout/s9$a$d;", "TopSideCalculator", "androidx/compose/foundation/layout/s9$a$c", "d", "Landroidx/compose/foundation/layout/s9$a$c;", "RightSideCalculator", "androidx/compose/foundation/layout/s9$a$a", "e", "Landroidx/compose/foundation/layout/s9$a$a;", "BottomSideCalculator", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f10410a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final b f10411b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final d f10412c = new d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final c f10413d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final C0074a f10414e = new C0074a();

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.s9$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"androidx/compose/foundation/layout/s9$a$a", "Landroidx/compose/foundation/layout/s9;", "Landroid/graphics/Insets;", "insets", "", "f", "(Landroid/graphics/Insets;)I", "", "x", "y", "d", "(FF)F", "oldInsets", "newValue", "e", "(Landroid/graphics/Insets;I)Landroid/graphics/Insets;", "Lo0/g;", "available", "c", "(J)J", "Landroidx/compose/ui/unit/d0;", "remaining", "g", "(JF)J", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/SideCalculator$Companion$BottomSideCalculator$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,708:1\n69#2:709\n70#3:710\n53#3,3:713\n23#4:711\n30#5:712\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/SideCalculator$Companion$BottomSideCalculator$1\n*L\n548#1:709\n548#1:710\n548#1:713,3\n548#1:711\n548#1:712\n*E\n"})
        public static final class C0074a implements s9 {
            C0074a() {
            }

            @Override // androidx.compose.foundation.layout.s9
            public long c(long j10) {
                return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
            }

            @Override // androidx.compose.foundation.layout.s9
            public float d(float f10, float f11) {
                return -f11;
            }

            @Override // androidx.compose.foundation.layout.s9
            public Insets e(Insets insets, int i10) {
                return Insets.of(androidx.appcompat.widget.p0.a(insets), androidx.appcompat.widget.q0.a(insets), androidx.appcompat.widget.r0.a(insets), i10);
            }

            @Override // androidx.compose.foundation.layout.s9
            public int f(Insets insets) {
                return androidx.appcompat.widget.s0.a(insets);
            }

            @Override // androidx.compose.foundation.layout.s9
            public long g(long j10, float f10) {
                return androidx.compose.ui.unit.e0.a(0.0f, androidx.compose.ui.unit.d0.n(j10) + f10);
            }
        }

        /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"androidx/compose/foundation/layout/s9$a$b", "Landroidx/compose/foundation/layout/s9;", "Landroid/graphics/Insets;", "insets", "", "f", "(Landroid/graphics/Insets;)I", "", "x", "y", "d", "(FF)F", "oldInsets", "newValue", "e", "(Landroid/graphics/Insets;I)Landroid/graphics/Insets;", "Lo0/g;", "available", "c", "(J)J", "Landroidx/compose/ui/unit/d0;", "remaining", "g", "(JF)J", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/SideCalculator$Companion$LeftSideCalculator$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,708:1\n65#2:709\n60#3:710\n53#3,3:713\n23#4:711\n30#5:712\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/SideCalculator$Companion$LeftSideCalculator$1\n*L\n503#1:709\n503#1:710\n503#1:713,3\n503#1:711\n503#1:712\n*E\n"})
        public static final class b implements s9 {
            b() {
            }

            @Override // androidx.compose.foundation.layout.s9
            public long c(long j10) {
                return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
            }

            @Override // androidx.compose.foundation.layout.s9
            public float d(float f10, float f11) {
                return f10;
            }

            @Override // androidx.compose.foundation.layout.s9
            public Insets e(Insets insets, int i10) {
                return Insets.of(i10, androidx.appcompat.widget.q0.a(insets), androidx.appcompat.widget.r0.a(insets), androidx.appcompat.widget.s0.a(insets));
            }

            @Override // androidx.compose.foundation.layout.s9
            public int f(Insets insets) {
                return androidx.appcompat.widget.p0.a(insets);
            }

            @Override // androidx.compose.foundation.layout.s9
            public long g(long j10, float f10) {
                return androidx.compose.ui.unit.e0.a(androidx.compose.ui.unit.d0.l(j10) - f10, 0.0f);
            }
        }

        /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"androidx/compose/foundation/layout/s9$a$c", "Landroidx/compose/foundation/layout/s9;", "Landroid/graphics/Insets;", "insets", "", "f", "(Landroid/graphics/Insets;)I", "", "x", "y", "d", "(FF)F", "oldInsets", "newValue", "e", "(Landroid/graphics/Insets;I)Landroid/graphics/Insets;", "Lo0/g;", "available", "c", "(J)J", "Landroidx/compose/ui/unit/d0;", "remaining", "g", "(JF)J", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/SideCalculator$Companion$RightSideCalculator$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,708:1\n65#2:709\n60#3:710\n53#3,3:713\n23#4:711\n30#5:712\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/SideCalculator$Companion$RightSideCalculator$1\n*L\n533#1:709\n533#1:710\n533#1:713,3\n533#1:711\n533#1:712\n*E\n"})
        public static final class c implements s9 {
            c() {
            }

            @Override // androidx.compose.foundation.layout.s9
            public long c(long j10) {
                return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
            }

            @Override // androidx.compose.foundation.layout.s9
            public float d(float f10, float f11) {
                return -f10;
            }

            @Override // androidx.compose.foundation.layout.s9
            public Insets e(Insets insets, int i10) {
                return Insets.of(androidx.appcompat.widget.p0.a(insets), androidx.appcompat.widget.q0.a(insets), i10, androidx.appcompat.widget.s0.a(insets));
            }

            @Override // androidx.compose.foundation.layout.s9
            public int f(Insets insets) {
                return androidx.appcompat.widget.r0.a(insets);
            }

            @Override // androidx.compose.foundation.layout.s9
            public long g(long j10, float f10) {
                return androidx.compose.ui.unit.e0.a(androidx.compose.ui.unit.d0.l(j10) + f10, 0.0f);
            }
        }

        /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"androidx/compose/foundation/layout/s9$a$d", "Landroidx/compose/foundation/layout/s9;", "Landroid/graphics/Insets;", "insets", "", "f", "(Landroid/graphics/Insets;)I", "", "x", "y", "d", "(FF)F", "oldInsets", "newValue", "e", "(Landroid/graphics/Insets;I)Landroid/graphics/Insets;", "Lo0/g;", "available", "c", "(J)J", "Landroidx/compose/ui/unit/d0;", "remaining", "g", "(JF)J", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/SideCalculator$Companion$TopSideCalculator$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,708:1\n69#2:709\n70#3:710\n53#3,3:713\n23#4:711\n30#5:712\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/SideCalculator$Companion$TopSideCalculator$1\n*L\n518#1:709\n518#1:710\n518#1:713,3\n518#1:711\n518#1:712\n*E\n"})
        public static final class d implements s9 {
            d() {
            }

            @Override // androidx.compose.foundation.layout.s9
            public long c(long j10) {
                return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
            }

            @Override // androidx.compose.foundation.layout.s9
            public float d(float f10, float f11) {
                return f11;
            }

            @Override // androidx.compose.foundation.layout.s9
            public Insets e(Insets insets, int i10) {
                return Insets.of(androidx.appcompat.widget.p0.a(insets), i10, androidx.appcompat.widget.r0.a(insets), androidx.appcompat.widget.s0.a(insets));
            }

            @Override // androidx.compose.foundation.layout.s9
            public int f(Insets insets) {
                return androidx.appcompat.widget.q0.a(insets);
            }

            @Override // androidx.compose.foundation.layout.s9
            public long g(long j10, float f10) {
                return androidx.compose.ui.unit.e0.a(0.0f, androidx.compose.ui.unit.d0.n(j10) - f10);
            }
        }

        private a() {
        }

        @qd.l
        public final s9 a(int i10, @qd.l androidx.compose.ui.unit.x xVar) {
            cc.a aVar = cc.f9823b;
            aVar.getClass();
            if (i10 == cc.h()) {
                return f10411b;
            }
            aVar.getClass();
            if (i10 == cc.k()) {
                return f10412c;
            }
            aVar.getClass();
            if (i10 == cc.i()) {
                return f10413d;
            }
            aVar.getClass();
            if (i10 == cc.e()) {
                return f10414e;
            }
            aVar.getClass();
            if (i10 == cc.j()) {
                return xVar == androidx.compose.ui.unit.x.Ltr ? f10411b : f10413d;
            }
            aVar.getClass();
            if (i10 == cc.f()) {
                return xVar == androidx.compose.ui.unit.x.Ltr ? f10413d : f10411b;
            }
            throw new IllegalStateException("Only Left, Top, Right, Bottom, Start and End are allowed");
        }
    }

    default float a(float f10, float f11) {
        float fD = d(f10, f11);
        if (fD < 0.0f) {
            return 0.0f;
        }
        return fD;
    }

    default float b(float f10, float f11) {
        float fD = d(f10, f11);
        if (fD > 0.0f) {
            return 0.0f;
        }
        return fD;
    }

    long c(long j10);

    float d(float f10, float f11);

    @qd.l
    Insets e(@qd.l Insets insets, int i10);

    int f(@qd.l Insets insets);

    long g(long j10, float f10);
}