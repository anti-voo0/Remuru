package androidx.compose.ui.graphics.vector;

import androidx.compose.foundation.r0;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.ui.graphics.f4;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.graphics.o5;
import androidx.compose.ui.graphics.x1;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VectorCompose.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0087\u0001\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a£\u0001\u0010%\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010#\u001a\u00020\u00022\b\b\u0002\u0010$\u001a\u00020\u0002H\u0007¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"", "name", "", "rotation", "pivotX", "pivotY", "scaleX", "scaleY", "translationX", "translationY", "", "Landroidx/compose/ui/graphics/vector/h;", "clipPathData", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "Landroidx/compose/ui/graphics/vector/o;", "content", "a", "(Ljava/lang/String;FFFFFFFLjava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "pathData", "Landroidx/compose/ui/graphics/f4;", "pathFillType", "Landroidx/compose/ui/graphics/x1;", "fill", "fillAlpha", "stroke", "strokeAlpha", "strokeLineWidth", "Landroidx/compose/ui/graphics/n5;", "strokeLineCap", "Landroidx/compose/ui/graphics/o5;", "strokeLineJoin", "strokeLineMiter", "trimPathStart", "trimPathEnd", "trimPathOffset", "b", "(Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/x1;FFIIFFFFLandroidx/compose/runtime/h0;III)V", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorCompose.kt\nandroidx/compose/ui/graphics/vector/VectorComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,165:1\n1047#2,6:166\n1047#2,6:184\n364#3,12:172\n293#3,11:190\n*S KotlinDebug\n*F\n+ 1 VectorCompose.kt\nandroidx/compose/ui/graphics/vector/VectorComposeKt\n*L\n60#1:166,6\n117#1:184,6\n59#1:172,12\n116#1:190,11\n*E\n"})
public final class p {

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/graphics/vector/c;", "d", "()Landroidx/compose/ui/graphics/vector/c;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<androidx.compose.ui.graphics.vector.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f33289b = new a(0);

        a() {
            super(0);
        }

        public final androidx.compose.ui.graphics.vector.c d() {
            return new androidx.compose.ui.graphics.vector.c();
        }

        @Override // kotlin.jvm.functions.Function0
        public androidx.compose.ui.graphics.vector.c invoke() {
            return new androidx.compose.ui.graphics.vector.c();
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a0 extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<androidx.compose.ui.graphics.vector.h> f33290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f33291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f33292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ x1 f33293e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f33294f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ x1 f33295g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ float f33296h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f33297i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f33298j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f33299k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f33300l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ float f33301m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ float f33302n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ float f33303o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f33304p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f33305q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f33306r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a0(List<? extends androidx.compose.ui.graphics.vector.h> list, int i10, String str, x1 x1Var, float f10, x1 x1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16, int i13, int i14, int i15) {
            super(2);
            this.f33290b = list;
            this.f33291c = i10;
            this.f33292d = str;
            this.f33293e = x1Var;
            this.f33294f = f10;
            this.f33295g = x1Var2;
            this.f33296h = f11;
            this.f33297i = f12;
            this.f33298j = i11;
            this.f33299k = i12;
            this.f33300l = f13;
            this.f33301m = f14;
            this.f33302n = f15;
            this.f33303o = f16;
            this.f33304p = i13;
            this.f33305q = i14;
            this.f33306r = i15;
        }

        public final void d(h0 h0Var, int i10) {
            p.b(this.f33290b, this.f33291c, this.f33292d, this.f33293e, this.f33294f, this.f33295g, this.f33296h, this.f33297i, this.f33298j, this.f33299k, this.f33300l, this.f33301m, this.f33302n, this.f33303o, h0Var, n6.a(this.f33304p | 1), n6.a(this.f33305q), this.f33306r);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/c;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/c;Ljava/lang/String;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function2<androidx.compose.ui.graphics.vector.c, String, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f33307b = new b(2);

        b() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.c cVar, String str) {
            cVar.A(str);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.c cVar, String str) {
            cVar.A(str);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/c;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/c;F)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function2<androidx.compose.ui.graphics.vector.c, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f33308b = new c(2);

        c() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.c cVar, float f10) {
            cVar.D(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.c cVar, Float f10) {
            cVar.D(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/c;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/c;F)V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function2<androidx.compose.ui.graphics.vector.c, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f33309b = new d(2);

        d() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.c cVar, float f10) {
            cVar.B(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.c cVar, Float f10) {
            cVar.B(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/c;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/c;F)V"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function2<androidx.compose.ui.graphics.vector.c, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f33310b = new e(2);

        e() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.c cVar, float f10) {
            cVar.C(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.c cVar, Float f10) {
            cVar.C(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/c;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/c;F)V"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function2<androidx.compose.ui.graphics.vector.c, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f33311b = new f(2);

        f() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.c cVar, float f10) {
            cVar.E(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.c cVar, Float f10) {
            cVar.E(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/c;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/c;F)V"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function2<androidx.compose.ui.graphics.vector.c, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f33312b = new g(2);

        g() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.c cVar, float f10) {
            cVar.F(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.c cVar, Float f10) {
            cVar.F(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/c;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/c;F)V"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function2<androidx.compose.ui.graphics.vector.c, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f33313b = new h(2);

        h() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.c cVar, float f10) {
            cVar.G(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.c cVar, Float f10) {
            cVar.G(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/c;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/c;F)V"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function2<androidx.compose.ui.graphics.vector.c, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f33314b = new i(2);

        i() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.c cVar, float f10) {
            cVar.H(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.c cVar, Float f10) {
            cVar.H(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/vector/c;", "", "Landroidx/compose/ui/graphics/vector/h;", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/c;Ljava/util/List;)V"}, k = 3, mv = {2, 1, 0})
    static final class j extends Lambda implements Function2<androidx.compose.ui.graphics.vector.c, List<? extends androidx.compose.ui.graphics.vector.h>, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f33315b = new j(2);

        j() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.c cVar, List<? extends androidx.compose.ui.graphics.vector.h> list) {
            cVar.z(list);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.c cVar, List<? extends androidx.compose.ui.graphics.vector.h> list) {
            cVar.z(list);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class k extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f33316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f33317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f33318d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f33319e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f33320f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f33321g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ float f33322h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f33323i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ List<androidx.compose.ui.graphics.vector.h> f33324j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<h0, Integer, Unit> f33325k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f33326l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f33327m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List<? extends androidx.compose.ui.graphics.vector.h> list, Function2<? super h0, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.f33316b = str;
            this.f33317c = f10;
            this.f33318d = f11;
            this.f33319e = f12;
            this.f33320f = f13;
            this.f33321g = f14;
            this.f33322h = f15;
            this.f33323i = f16;
            this.f33324j = list;
            this.f33325k = function2;
            this.f33326l = i10;
            this.f33327m = i11;
        }

        public final void d(h0 h0Var, int i10) {
            p.a(this.f33316b, this.f33317c, this.f33318d, this.f33319e, this.f33320f, this.f33321g, this.f33322h, this.f33323i, this.f33324j, this.f33325k, h0Var, n6.a(this.f33326l | 1), this.f33327m);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "d", "()Landroidx/compose/ui/graphics/vector/g;"}, k = 3, mv = {2, 1, 0})
    static final class l extends Lambda implements Function0<androidx.compose.ui.graphics.vector.g> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f33328b = new l(0);

        l() {
            super(0);
        }

        public final androidx.compose.ui.graphics.vector.g d() {
            return new androidx.compose.ui.graphics.vector.g();
        }

        @Override // kotlin.jvm.functions.Function0
        public androidx.compose.ui.graphics.vector.g invoke() {
            return new androidx.compose.ui.graphics.vector.g();
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "Landroidx/compose/ui/graphics/n5;", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;I)V"}, k = 3, mv = {2, 1, 0})
    static final class m extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, n5, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f33329b = new m(2);

        m() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, int i10) {
            gVar.B(i10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, n5 n5Var) {
            gVar.B(n5Var.j());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;F)V"}, k = 3, mv = {2, 1, 0})
    static final class n extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f33330b = new n(2);

        n() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, float f10) {
            gVar.D(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, Float f10) {
            gVar.D(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;F)V"}, k = 3, mv = {2, 1, 0})
    static final class o extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f33331b = new o(2);

        o() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, float f10) {
            gVar.H(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, Float f10) {
            gVar.H(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.vector.p$p, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;F)V"}, k = 3, mv = {2, 1, 0})
    static final class C0241p extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0241p f33332b = new C0241p(2);

        C0241p() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, float f10) {
            gVar.F(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, Float f10) {
            gVar.F(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;F)V"}, k = 3, mv = {2, 1, 0})
    static final class q extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final q f33333b = new q(2);

        q() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, float f10) {
            gVar.G(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, Float f10) {
            gVar.G(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;Ljava/lang/String;)V"}, k = 3, mv = {2, 1, 0})
    static final class r extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, String, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final r f33334b = new r(2);

        r() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, String str) {
            gVar.w(str);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, String str) {
            gVar.w(str);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "", "Landroidx/compose/ui/graphics/vector/h;", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;Ljava/util/List;)V"}, k = 3, mv = {2, 1, 0})
    static final class s extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, List<? extends androidx.compose.ui.graphics.vector.h>, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final s f33335b = new s(2);

        s() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, List<? extends androidx.compose.ui.graphics.vector.h> list) {
            gVar.x(list);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, List<? extends androidx.compose.ui.graphics.vector.h> list) {
            gVar.x(list);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "Landroidx/compose/ui/graphics/f4;", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;I)V"}, k = 3, mv = {2, 1, 0})
    static final class t extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, f4, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final t f33336b = new t(2);

        t() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, int i10) {
            gVar.y(i10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, f4 f4Var) {
            gVar.y(f4Var.i());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "Landroidx/compose/ui/graphics/x1;", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;Landroidx/compose/ui/graphics/x1;)V"}, k = 3, mv = {2, 1, 0})
    static final class u extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, x1, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final u f33337b = new u(2);

        u() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, x1 x1Var) {
            gVar.u(x1Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, x1 x1Var) {
            gVar.u(x1Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;F)V"}, k = 3, mv = {2, 1, 0})
    static final class v extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final v f33338b = new v(2);

        v() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, float f10) {
            gVar.v(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, Float f10) {
            gVar.v(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "Landroidx/compose/ui/graphics/x1;", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;Landroidx/compose/ui/graphics/x1;)V"}, k = 3, mv = {2, 1, 0})
    static final class w extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, x1, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final w f33339b = new w(2);

        w() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, x1 x1Var) {
            gVar.z(x1Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, x1 x1Var) {
            gVar.z(x1Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;F)V"}, k = 3, mv = {2, 1, 0})
    static final class x extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final x f33340b = new x(2);

        x() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, float f10) {
            gVar.A(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, Float f10) {
            gVar.A(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;F)V"}, k = 3, mv = {2, 1, 0})
    static final class y extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final y f33341b = new y(2);

        y() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, float f10) {
            gVar.E(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, Float f10) {
            gVar.E(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: VectorCompose.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/g;", "Landroidx/compose/ui/graphics/o5;", "it", "", "d", "(Landroidx/compose/ui/graphics/vector/g;I)V"}, k = 3, mv = {2, 1, 0})
    static final class z extends Lambda implements Function2<androidx.compose.ui.graphics.vector.g, o5, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final z f33342b = new z(2);

        z() {
            super(2);
        }

        public final void d(androidx.compose.ui.graphics.vector.g gVar, int i10) {
            gVar.C(i10);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(androidx.compose.ui.graphics.vector.g gVar, o5 o5Var) {
            gVar.C(o5Var.j());
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    @k0(endOffset = 3089, key = -1851426205, startOffset = 2071)
    @androidx.compose.runtime.q
    @androidx.compose.ui.graphics.vector.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(@qd.m String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, @qd.m List<? extends androidx.compose.ui.graphics.vector.h> list, @qd.l Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, int i10, int i11) {
        String str2;
        int i12;
        float f17;
        int i13;
        float f18;
        int i14;
        float f19;
        int i15;
        float f20;
        int i16;
        int i17;
        int i18;
        int i19;
        float f21;
        float f22;
        List<? extends androidx.compose.ui.graphics.vector.h> listH;
        float f23;
        float f24;
        o7 o7VarC0;
        float f25;
        float f26;
        float f27;
        Object objR0;
        h0 h0VarA0 = h0Var.a0(-1851426205);
        int i20 = i11 & 1;
        if (i20 != 0) {
            i12 = i10 | 6;
            str2 = str;
        } else if ((i10 & 6) == 0) {
            str2 = str;
            i12 = (h0VarA0.M(str2) ? 4 : 2) | i10;
        } else {
            str2 = str;
            i12 = i10;
        }
        int i21 = i11 & 2;
        if (i21 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                f17 = f10;
                i12 |= h0VarA0.R(f17) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    f18 = f11;
                    i12 |= h0VarA0.R(f18) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        f19 = f12;
                        i12 |= h0VarA0.R(f19) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 == 0) {
                        i12 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            f20 = f13;
                            i12 |= h0VarA0.R(f20) ? 16384 : 8192;
                        }
                        i16 = i11 & 32;
                        if (i16 != 0) {
                            i12 |= n.c.f61245m;
                        } else if ((i10 & n.c.f61245m) == 0) {
                            i12 |= h0VarA0.R(f14) ? 131072 : 65536;
                        }
                        i17 = i11 & 64;
                        if (i17 != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.R(f15) ? 1048576 : 524288;
                        }
                        i18 = i11 & 128;
                        if (i18 == 0) {
                            if ((i10 & 12582912) == 0) {
                                i19 = i18;
                                i12 |= h0VarA0.R(f16) ? 8388608 : 4194304;
                            }
                            if ((i10 & 100663296) == 0) {
                                i12 |= ((i11 & 256) == 0 && h0VarA0.t0(list)) ? 67108864 : 33554432;
                            }
                            if ((i10 & 805306368) == 0) {
                                i12 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                                h0VarA0.E();
                                f21 = f15;
                                f22 = f16;
                                listH = list;
                                f23 = f17;
                                f24 = f14;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i20 != 0) {
                                        str2 = "";
                                    }
                                    if (i21 != 0) {
                                        f17 = 0.0f;
                                    }
                                    if (i13 != 0) {
                                        f18 = 0.0f;
                                    }
                                    if (i14 != 0) {
                                        f19 = 0.0f;
                                    }
                                    if (i15 != 0) {
                                        f20 = 1.0f;
                                    }
                                    f25 = i16 == 0 ? f14 : 1.0f;
                                    f21 = i17 != 0 ? 0.0f : f15;
                                    f26 = i19 == 0 ? f16 : 0.0f;
                                    if ((i11 & 256) != 0) {
                                        listH = androidx.compose.ui.graphics.vector.s.h();
                                        i12 &= -234881025;
                                    }
                                    h0VarA0.i0();
                                    if (j0.G()) {
                                        f27 = f26;
                                    } else {
                                        f27 = f26;
                                        j0.Q(-1851426205, i12, -1, "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)");
                                    }
                                    objR0 = h0VarA0.r0();
                                    if (objR0 == h0.f30440a.a()) {
                                        objR0 = a.f33289b;
                                        h0VarA0.h0(objR0);
                                    }
                                    Function0 function0 = (Function0) objR0;
                                    if (h0VarA0.b0() instanceof androidx.compose.ui.graphics.vector.m) {
                                        androidx.compose.runtime.a0.r();
                                        throw null;
                                    }
                                    h0VarA0.e0();
                                    if (h0VarA0.Y()) {
                                        h0VarA0.z0(function0);
                                    } else {
                                        h0VarA0.v();
                                    }
                                    q9.o(h0VarA0, str2, b.f33307b);
                                    q9.o(h0VarA0, Float.valueOf(f17), c.f33308b);
                                    q9.o(h0VarA0, Float.valueOf(f18), d.f33309b);
                                    q9.o(h0VarA0, Float.valueOf(f19), e.f33310b);
                                    q9.o(h0VarA0, Float.valueOf(f20), f.f33311b);
                                    q9.o(h0VarA0, Float.valueOf(f25), g.f33312b);
                                    q9.o(h0VarA0, Float.valueOf(f21), h.f33313b);
                                    q9.o(h0VarA0, Float.valueOf(f27), i.f33314b);
                                    q9.o(h0VarA0, listH, j.f33315b);
                                    if (r0.a((i12 >> 27) & 14, function2, h0VarA0)) {
                                        j0.P();
                                    }
                                    f22 = f27;
                                    f23 = f17;
                                    f24 = f25;
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 256) != 0) {
                                        i12 &= -234881025;
                                    }
                                    f25 = f14;
                                    f21 = f15;
                                    f26 = f16;
                                }
                                listH = list;
                                h0VarA0.i0();
                                if (j0.G()) {
                                }
                                objR0 = h0VarA0.r0();
                                if (objR0 == h0.f30440a.a()) {
                                }
                                Function0 function02 = (Function0) objR0;
                                if (h0VarA0.b0() instanceof androidx.compose.ui.graphics.vector.m) {
                                }
                            }
                            float f28 = f19;
                            float f29 = f20;
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((m6) o7VarC0).a(new k(str2, f23, f18, f28, f29, f24, f21, f22, listH, function2, i10, i11));
                                return;
                            }
                            return;
                        }
                        i12 |= 12582912;
                        i19 = i18;
                        if ((i10 & 100663296) == 0) {
                        }
                        if ((i10 & 805306368) == 0) {
                        }
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        }
                        float f282 = f19;
                        float f292 = f20;
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    f20 = f13;
                    i16 = i11 & 32;
                    if (i16 != 0) {
                    }
                    i17 = i11 & 64;
                    if (i17 != 0) {
                    }
                    i18 = i11 & 128;
                    if (i18 == 0) {
                    }
                    i19 = i18;
                    if ((i10 & 100663296) == 0) {
                    }
                    if ((i10 & 805306368) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                    }
                    float f2822 = f19;
                    float f2922 = f20;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                f19 = f12;
                i15 = i11 & 16;
                if (i15 == 0) {
                }
                f20 = f13;
                i16 = i11 & 32;
                if (i16 != 0) {
                }
                i17 = i11 & 64;
                if (i17 != 0) {
                }
                i18 = i11 & 128;
                if (i18 == 0) {
                }
                i19 = i18;
                if ((i10 & 100663296) == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                }
                float f28222 = f19;
                float f29222 = f20;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            f18 = f11;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            f19 = f12;
            i15 = i11 & 16;
            if (i15 == 0) {
            }
            f20 = f13;
            i16 = i11 & 32;
            if (i16 != 0) {
            }
            i17 = i11 & 64;
            if (i17 != 0) {
            }
            i18 = i11 & 128;
            if (i18 == 0) {
            }
            i19 = i18;
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
            }
            float f282222 = f19;
            float f292222 = f20;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        f17 = f10;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        f18 = f11;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        f19 = f12;
        i15 = i11 & 16;
        if (i15 == 0) {
        }
        f20 = f13;
        i16 = i11 & 32;
        if (i16 != 0) {
        }
        i17 = i11 & 64;
        if (i17 != 0) {
        }
        i18 = i11 & 128;
        if (i18 == 0) {
        }
        i19 = i18;
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        float f2822222 = f19;
        float f2922222 = f20;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    @k0(endOffset = 5954, key = -1478270750, startOffset = 4469)
    @androidx.compose.runtime.q
    @androidx.compose.ui.graphics.vector.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@qd.l List<? extends androidx.compose.ui.graphics.vector.h> list, int i10, @qd.m String str, @qd.m x1 x1Var, float f10, @qd.m x1 x1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16, @qd.m h0 h0Var, int i13, int i14, int i15) {
        int i16;
        int i17;
        int i18;
        int i19;
        x1 x1Var3;
        int i20;
        float f17;
        int i21;
        x1 x1Var4;
        int i22;
        float f18;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        String str2;
        float f19;
        float f20;
        float f21;
        h0 h0Var2;
        x1 x1Var5;
        float f22;
        x1 x1Var6;
        int i36;
        float f23;
        int i37;
        int i38;
        float f24;
        float f25;
        o7 o7VarC0;
        Throwable th;
        h0 h0VarA0 = h0Var.a0(-1478270750);
        if ((i13 & 6) == 0) {
            i16 = (h0VarA0.t0(list) ? 4 : 2) | i13;
        } else {
            i16 = i13;
        }
        int i39 = i15 & 2;
        if (i39 != 0) {
            i16 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                i17 = i10;
                i16 |= h0VarA0.T(i17) ? 32 : 16;
            }
            i18 = i15 & 4;
            if (i18 == 0) {
                i16 |= i5.R0;
            } else {
                if ((i13 & i5.R0) == 0) {
                    i16 |= h0VarA0.M(str) ? 256 : 128;
                }
                i19 = i15 & 8;
                if (i19 != 0) {
                    i16 |= 3072;
                } else {
                    if ((i13 & 3072) == 0) {
                        x1Var3 = x1Var;
                        i16 |= h0VarA0.M(x1Var3) ? 2048 : 1024;
                    }
                    i20 = i15 & 16;
                    if (i20 == 0) {
                        i16 |= 24576;
                    } else {
                        if ((i13 & 24576) == 0) {
                            f17 = f10;
                            i16 |= h0VarA0.R(f17) ? 16384 : 8192;
                        }
                        i21 = i15 & 32;
                        if (i21 != 0) {
                            i16 |= n.c.f61245m;
                            x1Var4 = x1Var2;
                        } else {
                            x1Var4 = x1Var2;
                            if ((i13 & n.c.f61245m) == 0) {
                                i16 |= h0VarA0.M(x1Var4) ? 131072 : 65536;
                            }
                        }
                        i22 = i15 & 64;
                        if (i22 != 0) {
                            i16 |= 1572864;
                            f18 = f11;
                        } else {
                            f18 = f11;
                            if ((i13 & 1572864) == 0) {
                                i16 |= h0VarA0.R(f18) ? 1048576 : 524288;
                            }
                        }
                        i23 = i15 & 128;
                        if (i23 != 0) {
                            i16 |= 12582912;
                        } else if ((i13 & 12582912) == 0) {
                            i16 |= h0VarA0.R(f12) ? 8388608 : 4194304;
                        }
                        i24 = i15 & 256;
                        if (i24 != 0) {
                            i16 |= 100663296;
                        } else {
                            if ((i13 & 100663296) == 0) {
                                i25 = i24;
                                i16 |= h0VarA0.T(i11) ? 67108864 : 33554432;
                            }
                            i26 = i15 & 512;
                            if (i26 == 0) {
                                i16 |= 805306368;
                            } else {
                                if ((i13 & 805306368) == 0) {
                                    i27 = i26;
                                    i16 |= h0VarA0.T(i12) ? 536870912 : 268435456;
                                }
                                i28 = i15 & 1024;
                                if (i28 != 0) {
                                    i30 = i14 | 6;
                                    i29 = i28;
                                } else if ((i14 & 6) == 0) {
                                    i29 = i28;
                                    i30 = i14 | (h0VarA0.R(f13) ? 4 : 2);
                                } else {
                                    i29 = i28;
                                    i30 = i14;
                                }
                                i31 = i15 & 2048;
                                if (i31 != 0) {
                                    i30 |= 48;
                                    i32 = i31;
                                } else if ((i14 & 48) == 0) {
                                    i32 = i31;
                                    i30 |= h0VarA0.R(f14) ? 32 : 16;
                                } else {
                                    i32 = i31;
                                }
                                int i40 = i30;
                                i33 = i15 & 4096;
                                if (i33 != 0) {
                                    i34 = i40 | i5.R0;
                                } else {
                                    int i41 = i40;
                                    if ((i14 & i5.R0) == 0) {
                                        i41 |= h0VarA0.R(f15) ? 256 : 128;
                                    }
                                    i34 = i41;
                                }
                                i35 = i15 & 8192;
                                if (i35 == 0) {
                                    if ((i14 & 3072) == 0) {
                                        i34 |= h0VarA0.R(f16) ? 2048 : 1024;
                                    }
                                    if (h0VarA0.r((i16 & 306783379) == 306783378 || (i34 & 1171) != 1170, i16 & 1)) {
                                        h0VarA0.E();
                                        str2 = str;
                                        f19 = f12;
                                        f20 = f14;
                                        f21 = f16;
                                        h0Var2 = h0VarA0;
                                        x1Var5 = x1Var3;
                                        f22 = f17;
                                        x1Var6 = x1Var4;
                                        i36 = i17;
                                        f23 = f18;
                                        i37 = i11;
                                        i38 = i12;
                                        f24 = f13;
                                        f25 = f15;
                                    } else {
                                        int iC = i39 != 0 ? androidx.compose.ui.graphics.vector.s.c() : i17;
                                        String str3 = i18 != 0 ? "" : str;
                                        if (i19 != 0) {
                                            x1Var3 = null;
                                        }
                                        if (i20 != 0) {
                                            f17 = 1.0f;
                                        }
                                        if (i21 != 0) {
                                            x1Var4 = null;
                                        }
                                        if (i22 != 0) {
                                            f18 = 1.0f;
                                        }
                                        float f26 = i23 != 0 ? 0.0f : f12;
                                        int iD = i25 != 0 ? androidx.compose.ui.graphics.vector.s.d() : i11;
                                        int iE = i27 != 0 ? androidx.compose.ui.graphics.vector.s.e() : i12;
                                        float f27 = i29 != 0 ? 4.0f : f13;
                                        float f28 = i32 != 0 ? 0.0f : f14;
                                        float f29 = i33 == 0 ? f15 : 1.0f;
                                        float f30 = i35 == 0 ? f16 : 0.0f;
                                        if (j0.G()) {
                                            th = null;
                                            j0.Q(-1478270750, i16, i34, "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)");
                                        } else {
                                            th = null;
                                        }
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == h0.f30440a.a()) {
                                            objR0 = l.f33328b;
                                            h0VarA0.h0(objR0);
                                        }
                                        Function0 function0 = (Function0) objR0;
                                        if (!(h0VarA0.b0() instanceof androidx.compose.ui.graphics.vector.m)) {
                                            androidx.compose.runtime.a0.r();
                                            throw th;
                                        }
                                        h0VarA0.e0();
                                        if (h0VarA0.Y()) {
                                            h0VarA0.z0(function0);
                                        } else {
                                            h0VarA0.v();
                                        }
                                        q9.o(h0VarA0, str3, r.f33334b);
                                        q9.o(h0VarA0, list, s.f33335b);
                                        q9.o(h0VarA0, f4.c(iC), t.f33336b);
                                        q9.o(h0VarA0, x1Var3, u.f33337b);
                                        q9.o(h0VarA0, Float.valueOf(f17), v.f33338b);
                                        q9.o(h0VarA0, x1Var4, w.f33339b);
                                        q9.o(h0VarA0, Float.valueOf(f18), x.f33340b);
                                        q9.o(h0VarA0, Float.valueOf(f26), y.f33341b);
                                        q9.o(h0VarA0, o5.d(iE), z.f33342b);
                                        q9.o(h0VarA0, n5.d(iD), m.f33329b);
                                        q9.o(h0VarA0, Float.valueOf(f27), n.f33330b);
                                        q9.o(h0VarA0, Float.valueOf(f28), o.f33331b);
                                        q9.o(h0VarA0, Float.valueOf(f29), C0241p.f33332b);
                                        q9.o(h0VarA0, Float.valueOf(f30), q.f33333b);
                                        h0VarA0.y();
                                        if (j0.G()) {
                                            j0.P();
                                        }
                                        str2 = str3;
                                        f22 = f17;
                                        x1Var6 = x1Var4;
                                        f19 = f26;
                                        i37 = iD;
                                        i38 = iE;
                                        i36 = iC;
                                        h0Var2 = h0VarA0;
                                        x1Var5 = x1Var3;
                                        f21 = f30;
                                        f23 = f18;
                                        f20 = f28;
                                        f25 = f29;
                                        f24 = f27;
                                    }
                                    o7VarC0 = h0Var2.c0();
                                    if (o7VarC0 == null) {
                                        ((m6) o7VarC0).a(new a0(list, i36, str2, x1Var5, f22, x1Var6, f23, f19, i37, i38, f24, f20, f25, f21, i13, i14, i15));
                                        return;
                                    }
                                    return;
                                }
                                i34 |= 3072;
                                if (h0VarA0.r((i16 & 306783379) == 306783378 || (i34 & 1171) != 1170, i16 & 1)) {
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 == null) {
                                }
                            }
                            i27 = i26;
                            i28 = i15 & 1024;
                            if (i28 != 0) {
                            }
                            i31 = i15 & 2048;
                            if (i31 != 0) {
                            }
                            int i402 = i30;
                            i33 = i15 & 4096;
                            if (i33 != 0) {
                            }
                            i35 = i15 & 8192;
                            if (i35 == 0) {
                            }
                            if (h0VarA0.r((i16 & 306783379) == 306783378 || (i34 & 1171) != 1170, i16 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                            }
                        }
                        i25 = i24;
                        i26 = i15 & 512;
                        if (i26 == 0) {
                        }
                        i27 = i26;
                        i28 = i15 & 1024;
                        if (i28 != 0) {
                        }
                        i31 = i15 & 2048;
                        if (i31 != 0) {
                        }
                        int i4022 = i30;
                        i33 = i15 & 4096;
                        if (i33 != 0) {
                        }
                        i35 = i15 & 8192;
                        if (i35 == 0) {
                        }
                        if (h0VarA0.r((i16 & 306783379) == 306783378 || (i34 & 1171) != 1170, i16 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    f17 = f10;
                    i21 = i15 & 32;
                    if (i21 != 0) {
                    }
                    i22 = i15 & 64;
                    if (i22 != 0) {
                    }
                    i23 = i15 & 128;
                    if (i23 != 0) {
                    }
                    i24 = i15 & 256;
                    if (i24 != 0) {
                    }
                    i25 = i24;
                    i26 = i15 & 512;
                    if (i26 == 0) {
                    }
                    i27 = i26;
                    i28 = i15 & 1024;
                    if (i28 != 0) {
                    }
                    i31 = i15 & 2048;
                    if (i31 != 0) {
                    }
                    int i40222 = i30;
                    i33 = i15 & 4096;
                    if (i33 != 0) {
                    }
                    i35 = i15 & 8192;
                    if (i35 == 0) {
                    }
                    if (h0VarA0.r((i16 & 306783379) == 306783378 || (i34 & 1171) != 1170, i16 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                x1Var3 = x1Var;
                i20 = i15 & 16;
                if (i20 == 0) {
                }
                f17 = f10;
                i21 = i15 & 32;
                if (i21 != 0) {
                }
                i22 = i15 & 64;
                if (i22 != 0) {
                }
                i23 = i15 & 128;
                if (i23 != 0) {
                }
                i24 = i15 & 256;
                if (i24 != 0) {
                }
                i25 = i24;
                i26 = i15 & 512;
                if (i26 == 0) {
                }
                i27 = i26;
                i28 = i15 & 1024;
                if (i28 != 0) {
                }
                i31 = i15 & 2048;
                if (i31 != 0) {
                }
                int i402222 = i30;
                i33 = i15 & 4096;
                if (i33 != 0) {
                }
                i35 = i15 & 8192;
                if (i35 == 0) {
                }
                if (h0VarA0.r((i16 & 306783379) == 306783378 || (i34 & 1171) != 1170, i16 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            i19 = i15 & 8;
            if (i19 != 0) {
            }
            x1Var3 = x1Var;
            i20 = i15 & 16;
            if (i20 == 0) {
            }
            f17 = f10;
            i21 = i15 & 32;
            if (i21 != 0) {
            }
            i22 = i15 & 64;
            if (i22 != 0) {
            }
            i23 = i15 & 128;
            if (i23 != 0) {
            }
            i24 = i15 & 256;
            if (i24 != 0) {
            }
            i25 = i24;
            i26 = i15 & 512;
            if (i26 == 0) {
            }
            i27 = i26;
            i28 = i15 & 1024;
            if (i28 != 0) {
            }
            i31 = i15 & 2048;
            if (i31 != 0) {
            }
            int i4022222 = i30;
            i33 = i15 & 4096;
            if (i33 != 0) {
            }
            i35 = i15 & 8192;
            if (i35 == 0) {
            }
            if (h0VarA0.r((i16 & 306783379) == 306783378 || (i34 & 1171) != 1170, i16 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        i17 = i10;
        i18 = i15 & 4;
        if (i18 == 0) {
        }
        i19 = i15 & 8;
        if (i19 != 0) {
        }
        x1Var3 = x1Var;
        i20 = i15 & 16;
        if (i20 == 0) {
        }
        f17 = f10;
        i21 = i15 & 32;
        if (i21 != 0) {
        }
        i22 = i15 & 64;
        if (i22 != 0) {
        }
        i23 = i15 & 128;
        if (i23 != 0) {
        }
        i24 = i15 & 256;
        if (i24 != 0) {
        }
        i25 = i24;
        i26 = i15 & 512;
        if (i26 == 0) {
        }
        i27 = i26;
        i28 = i15 & 1024;
        if (i28 != 0) {
        }
        i31 = i15 & 2048;
        if (i31 != 0) {
        }
        int i40222222 = i30;
        i33 = i15 & 4096;
        if (i33 != 0) {
        }
        i35 = i15 & 8192;
        if (i35 == 0) {
        }
        if (h0VarA0.r((i16 & 306783379) == 306783378 || (i34 & 1171) != 1170, i16 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }
}