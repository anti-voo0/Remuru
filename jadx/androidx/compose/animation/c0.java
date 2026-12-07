package androidx.compose.animation;

import androidx.compose.animation.core.b4;
import androidx.compose.animation.core.v4;
import androidx.compose.ui.graphics.h2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ColorVectorConverter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\";\u0010\n\u001a)\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"<\u0010\r\u001a)\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0000*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\b\u0010\f¨\u0006\u000e"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/graphics/colorspace/c;", "Lkotlin/ParameterName;", "name", "colorSpace", "Landroidx/compose/animation/core/b4;", "Landroidx/compose/ui/graphics/h2;", "Landroidx/compose/animation/core/u;", "a", "Lkotlin/jvm/functions/Function1;", "ColorToVector", "Landroidx/compose/ui/graphics/h2$a;", "(Landroidx/compose/ui/graphics/h2$a;)Lkotlin/jvm/functions/Function1;", "VectorConverter", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function1<androidx.compose.ui.graphics.colorspace.c, b4<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u>> f6349a = a.f6350b;

    /* JADX INFO: compiled from: ColorVectorConverter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/c;", "colorSpace", "Landroidx/compose/animation/core/b4;", "Landroidx/compose/ui/graphics/h2;", "Landroidx/compose/animation/core/u;", "d", "(Landroidx/compose/ui/graphics/colorspace/c;)Landroidx/compose/animation/core/b4;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.graphics.colorspace.c, b4<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f6350b = new a(1);

        /* JADX INFO: renamed from: androidx.compose.animation.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ColorVectorConverter.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/animation/core/u;", "d", "(J)Landroidx/compose/animation/core/u;"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nColorVectorConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorVectorConverter.kt\nandroidx/compose/animation/ColorVectorConverterKt$ColorToVector$1$1\n+ 2 Color.kt\nandroidx/compose/ui/graphics/Color\n*L\n1#1,59:1\n219#2,7:60\n*S KotlinDebug\n*F\n+ 1 ColorVectorConverter.kt\nandroidx/compose/animation/ColorVectorConverterKt$ColorToVector$1$1\n*L\n35#1:60,7\n*E\n"})
        static final class C0034a extends Lambda implements Function1<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0034a f6351b = new C0034a(1);

            C0034a() {
                super(1);
            }

            public final androidx.compose.animation.core.u d(long j10) {
                long jU = androidx.compose.ui.graphics.h2.u(j10, androidx.compose.ui.graphics.colorspace.k.f32281a.H());
                return new androidx.compose.animation.core.u(androidx.compose.ui.graphics.h2.A(jU), androidx.compose.ui.graphics.h2.I(jU), androidx.compose.ui.graphics.h2.G(jU), androidx.compose.ui.graphics.h2.C(jU));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ androidx.compose.animation.core.u invoke(androidx.compose.ui.graphics.h2 h2Var) {
                return d(h2Var.M());
            }
        }

        /* JADX INFO: compiled from: ColorVectorConverter.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/u;", "vector", "Landroidx/compose/ui/graphics/h2;", "d", "(Landroidx/compose/animation/core/u;)J"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nColorVectorConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorVectorConverter.kt\nandroidx/compose/animation/ColorVectorConverterKt$ColorToVector$1$2\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,59:1\n65#2,10:60\n65#2,10:70\n65#2,10:80\n65#2,10:90\n*S KotlinDebug\n*F\n+ 1 ColorVectorConverter.kt\nandroidx/compose/animation/ColorVectorConverterKt$ColorToVector$1$2\n*L\n40#1:60,10\n41#1:70,10\n42#1:80,10\n43#1:90,10\n*E\n"})
        static final class b extends Lambda implements Function1<androidx.compose.animation.core.u, androidx.compose.ui.graphics.h2> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.graphics.colorspace.c f6352b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.compose.ui.graphics.colorspace.c cVar) {
                super(1);
                this.f6352b = cVar;
            }

            public final long d(androidx.compose.animation.core.u uVar) {
                float fG = uVar.g();
                if (fG < 0.0f) {
                    fG = 0.0f;
                }
                if (fG > 1.0f) {
                    fG = 1.0f;
                }
                float fH = uVar.h();
                if (fH < -0.5f) {
                    fH = -0.5f;
                }
                if (fH > 0.5f) {
                    fH = 0.5f;
                }
                float fI = uVar.i();
                float f10 = fI >= -0.5f ? fI : -0.5f;
                float f11 = f10 <= 0.5f ? f10 : 0.5f;
                float f12 = uVar.f();
                float f13 = f12 >= 0.0f ? f12 : 0.0f;
                return androidx.compose.ui.graphics.h2.u(androidx.compose.ui.graphics.j2.a(fG, fH, f11, f13 <= 1.0f ? f13 : 1.0f, androidx.compose.ui.graphics.colorspace.k.f32281a.H()), this.f6352b);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.h2 invoke(androidx.compose.animation.core.u uVar) {
                return androidx.compose.ui.graphics.h2.n(d(uVar));
            }
        }

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final b4<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> invoke(androidx.compose.ui.graphics.colorspace.c cVar) {
            return v4.K(C0034a.f6351b, new b(cVar));
        }
    }

    @qd.l
    public static final Function1<androidx.compose.ui.graphics.colorspace.c, b4<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u>> a(@qd.l h2.a aVar) {
        return f6349a;
    }
}