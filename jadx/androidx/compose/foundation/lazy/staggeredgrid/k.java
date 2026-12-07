package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.f5;
import androidx.compose.foundation.gestures.q4;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.gestures.y2;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.foundation.layout.t;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\u001a\u008c\u0001\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0080\u0001\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u008c\u0001\u0010#\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b#\u0010$\u001a\u0080\u0001\u0010%\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b%\u0010&\u001a'\u0010'\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b'\u0010(\u001aÒ\u0001\u00108\u001a\u00020\u0015\"\u0004\b\u0000\u0010)*\u00020\u00142\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*2%\b\n\u00100\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020/\u0018\u00010\u00132%\b\u0006\u00101\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00132%\b\n\u00103\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u000202\u0018\u00010\u001323\b\u0004\u00107\u001a-\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u001504¢\u0006\u0002\b6¢\u0006\u0002\b\u0016H\u0087\b¢\u0006\u0004\b8\u00109\u001a¦\u0002\u0010=\u001a\u00020\u0015\"\u0004\b\u0000\u0010)*\u00020\u00142\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*2:\b\n\u00100\u001a4\u0012\u0013\u0012\u00110:¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(;\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020/\u0018\u0001042:\b\u0006\u00101\u001a4\u0012\u0013\u0012\u00110:¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(;\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0006\u0012\u0004\u0018\u00010/042:\b\n\u00103\u001a4\u0012\u0013\u0012\u00110:¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(;\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u000202\u0018\u0001042H\b\u0004\u00107\u001aB\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00110:¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(;\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u00150<¢\u0006\u0002\b6¢\u0006\u0002\b\u0016H\u0087\b¢\u0006\u0004\b=\u0010>\u001aÒ\u0001\u0010@\u001a\u00020\u0015\"\u0004\b\u0000\u0010)*\u00020\u00142\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000?2%\b\n\u00100\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020/\u0018\u00010\u00132%\b\u0006\u00101\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00132%\b\n\u00103\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u000202\u0018\u00010\u001323\b\u0004\u00107\u001a-\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u001504¢\u0006\u0002\b6¢\u0006\u0002\b\u0016H\u0087\b¢\u0006\u0004\b@\u0010A\u001a¦\u0002\u0010B\u001a\u00020\u0015\"\u0004\b\u0000\u0010)*\u00020\u00142\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000?2:\b\n\u00100\u001a4\u0012\u0013\u0012\u00110:¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(;\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020/\u0018\u0001042:\b\u0006\u00101\u001a4\u0012\u0013\u0012\u00110:¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(;\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0006\u0012\u0004\u0018\u00010/042:\b\n\u00103\u001a4\u0012\u0013\u0012\u00110:¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(;\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u000202\u0018\u0001042H\b\u0004\u00107\u001aB\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00110:¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(;\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u00150<¢\u0006\u0002\b6¢\u0006\u0002\b\u0016H\u0087\b¢\u0006\u0004\bB\u0010C¨\u0006D"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/e1;", "columns", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "state", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "", "reverseLayout", "Landroidx/compose/ui/unit/i;", "verticalItemSpacing", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/o0;", "", "Lkotlin/ExtensionFunctionType;", "content", "k", "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V", "l", "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/lazy/staggeredgrid/a;", "w", "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/staggeredgrid/a;", "rows", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "horizontalItemSpacing", "g", "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V", "h", "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "y", "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/staggeredgrid/a;", "T", "", "items", "Lkotlin/ParameterName;", "name", "item", "", "key", "contentType", "Landroidx/compose/foundation/lazy/staggeredgrid/f1;", "span", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/staggeredgrid/x;", "Landroidx/compose/runtime/q;", "itemContent", "o", "(Landroidx/compose/foundation/lazy/staggeredgrid/o0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "", "index", "Lkotlin/Function3;", "s", "(Landroidx/compose/foundation/lazy/staggeredgrid/o0;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "", "p", "(Landroidx/compose/foundation/lazy/staggeredgrid/o0;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "t", "(Landroidx/compose/foundation/lazy/staggeredgrid/o0;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,512:1\n118#2:513\n118#2:514\n118#2:515\n118#2:516\n118#2:517\n118#2:518\n118#2:525\n118#2:526\n118#2:527\n118#2:528\n118#2:529\n118#2:530\n1047#3,6:519\n1047#3,6:531\n1#4:537\n97#5,4:538\n97#5,4:543\n49#6:542\n49#6:547\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt\n*L\n74#1:513\n76#1:514\n77#1:515\n105#1:516\n107#1:517\n108#1:518\n195#1:525\n197#1:526\n198#1:527\n226#1:528\n228#1:529\n229#1:530\n135#1:519,6\n256#1:531,6\n137#1:538,4\n258#1:543,4\n141#1:542\n262#1:547\n*E\n"})
public final class k {

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$10\n*L\n1#1,512:1\n*E\n"})
    public static final class a implements Function4<x, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function4<x, T, androidx.compose.runtime.h0, Integer, Unit> f12036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f12037b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function4<? super x, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, T[] tArr) {
            this.f12036a = function4;
            this.f12037b = tArr;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(x xVar, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(xVar, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @androidx.compose.runtime.internal.k0(endOffset = 22333, key = -1775984467, startOffset = 22295)
        @androidx.compose.runtime.q
        public final void d(x xVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(xVar) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= h0Var.T(i10) ? 32 : 16;
            }
            if (!h0Var.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1775984467, i12, -1, "androidx.compose.foundation.lazy.staggeredgrid.items.<anonymous> (LazyStaggeredGridDsl.kt:472)");
            }
            this.f12036a.H(xVar, this.f12037b[i10], h0Var, Integer.valueOf(i12 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$1\n*L\n1#1,512:1\n*E\n"})
    public static final class b implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f12038a = new b();

        public final Void d(Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$2$1\n*L\n1#1,512:1\n*E\n"})
    public static final class c implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f12039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f12040b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super T, ? extends Object> function1, List<? extends T> list) {
            this.f12039a = function1;
            this.f12040b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f12039a.invoke((T) this.f12040b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$3\n*L\n1#1,512:1\n*E\n"})
    public static final class d implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f12041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f12042b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super T, ? extends Object> function1, List<? extends T> list) {
            this.f12041a = function1;
            this.f12042b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f12041a.invoke((T) this.f12042b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$4$1\n*L\n1#1,512:1\n*E\n"})
    public static final class e implements Function1<Integer, f1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, f1> f12043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f12044b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super T, f1> function1, List<? extends T> list) {
            this.f12043a = function1;
            this.f12044b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final f1 d(int i10) {
            return this.f12043a.invoke((T) this.f12044b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ f1 invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$5\n*L\n1#1,512:1\n*E\n"})
    public static final class f implements Function4<x, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function4<x, T, androidx.compose.runtime.h0, Integer, Unit> f12045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f12046b;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Function4<? super x, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, List<? extends T> list) {
            this.f12045a = function4;
            this.f12046b = list;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(x xVar, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(xVar, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @androidx.compose.runtime.internal.k0(endOffset = 18585, key = -334987442, startOffset = 18547)
        @androidx.compose.runtime.q
        public final void d(x xVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(xVar) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= h0Var.T(i10) ? 32 : 16;
            }
            if (!h0Var.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-334987442, i12, -1, "androidx.compose.foundation.lazy.staggeredgrid.items.<anonymous> (LazyStaggeredGridDsl.kt:400)");
            }
            this.f12045a.H(xVar, (T) this.f12046b.get(i10), h0Var, Integer.valueOf(i12 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$6\n*L\n1#1,512:1\n*E\n"})
    public static final class g implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f12047a = new g();

        public final Void d(Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$7$1\n*L\n1#1,512:1\n*E\n"})
    public static final class h implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f12048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f12049b;

        /* JADX WARN: Multi-variable type inference failed */
        public h(Function1<? super T, ? extends Object> function1, T[] tArr) {
            this.f12048a = function1;
            this.f12049b = tArr;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object d(int i10) {
            return this.f12048a.invoke(this.f12049b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$8\n*L\n1#1,512:1\n*E\n"})
    public static final class i implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f12050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f12051b;

        /* JADX WARN: Multi-variable type inference failed */
        public i(Function1<? super T, ? extends Object> function1, T[] tArr) {
            this.f12050a = function1;
            this.f12051b = tArr;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object d(int i10) {
            return this.f12050a.invoke(this.f12051b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$items$9$1\n*L\n1#1,512:1\n*E\n"})
    public static final class j implements Function1<Integer, f1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, f1> f12052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f12053b;

        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super T, f1> function1, T[] tArr) {
            this.f12052a = function1;
            this.f12053b = tArr;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final f1 d(int i10) {
            return this.f12052a.invoke(this.f12053b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ f1 invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.k$k, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$10\n*L\n1#1,512:1\n*E\n"})
    public static final class C0087k implements Function4<x, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function5<x, Integer, T, androidx.compose.runtime.h0, Integer, Unit> f12054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f12055b;

        /* JADX WARN: Multi-variable type inference failed */
        public C0087k(Function5<? super x, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5, T[] tArr) {
            this.f12054a = function5;
            this.f12055b = tArr;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(x xVar, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(xVar, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @androidx.compose.runtime.internal.k0(endOffset = 24267, key = 425846862, startOffset = 24222)
        @androidx.compose.runtime.q
        public final void d(x xVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(xVar) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= h0Var.T(i10) ? 32 : 16;
            }
            if (!h0Var.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(425846862, i12, -1, "androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed.<anonymous> (LazyStaggeredGridDsl.kt:508)");
            }
            this.f12054a.v(xVar, Integer.valueOf(i10), this.f12055b[i10], h0Var, Integer.valueOf(i12 & 126));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$1\n*L\n1#1,512:1\n*E\n"})
    public static final class l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f12056a = new l();

        public final Void d(int i10, Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            ((Number) obj).intValue();
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$2$1\n*L\n1#1,512:1\n*E\n"})
    public static final class m implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f12057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f12058b;

        /* JADX WARN: Multi-variable type inference failed */
        public m(Function2<? super Integer, ? super T, ? extends Object> function2, List<? extends T> list) {
            this.f12057a = function2;
            this.f12058b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f12057a.invoke(Integer.valueOf(i10), (T) this.f12058b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$3\n*L\n1#1,512:1\n*E\n"})
    public static final class n implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f12059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f12060b;

        /* JADX WARN: Multi-variable type inference failed */
        public n(Function2<? super Integer, ? super T, ? extends Object> function2, List<? extends T> list) {
            this.f12059a = function2;
            this.f12060b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f12059a.invoke(Integer.valueOf(i10), (T) this.f12060b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$4$1\n*L\n1#1,512:1\n*E\n"})
    public static final class o implements Function1<Integer, f1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, f1> f12061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f12062b;

        /* JADX WARN: Multi-variable type inference failed */
        public o(Function2<? super Integer, ? super T, f1> function2, List<? extends T> list) {
            this.f12061a = function2;
            this.f12062b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final f1 d(int i10) {
            return this.f12061a.invoke(Integer.valueOf(i10), (T) this.f12062b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ f1 invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$5\n*L\n1#1,512:1\n*E\n"})
    public static final class p implements Function4<x, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function5<x, Integer, T, androidx.compose.runtime.h0, Integer, Unit> f12063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f12064b;

        /* JADX WARN: Multi-variable type inference failed */
        public p(Function5<? super x, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5, List<? extends T> list) {
            this.f12063a = function5;
            this.f12064b = list;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(x xVar, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(xVar, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @androidx.compose.runtime.internal.k0(endOffset = 20515, key = -1466459515, startOffset = 20470)
        @androidx.compose.runtime.q
        public final void d(x xVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(xVar) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= h0Var.T(i10) ? 32 : 16;
            }
            if (!h0Var.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1466459515, i12, -1, "androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed.<anonymous> (LazyStaggeredGridDsl.kt:436)");
            }
            this.f12063a.v(xVar, Integer.valueOf(i10), (T) this.f12064b.get(i10), h0Var, Integer.valueOf(i12 & 126));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$6\n*L\n1#1,512:1\n*E\n"})
    public static final class q implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f12065a = new q();

        public final Void d(int i10, Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            ((Number) obj).intValue();
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$7$1\n*L\n1#1,512:1\n*E\n"})
    public static final class r implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f12066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f12067b;

        /* JADX WARN: Multi-variable type inference failed */
        public r(Function2<? super Integer, ? super T, ? extends Object> function2, T[] tArr) {
            this.f12066a = function2;
            this.f12067b = tArr;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object d(int i10) {
            return this.f12066a.invoke(Integer.valueOf(i10), this.f12067b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$8\n*L\n1#1,512:1\n*E\n"})
    public static final class s implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f12068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f12069b;

        /* JADX WARN: Multi-variable type inference failed */
        public s(Function2<? super Integer, ? super T, ? extends Object> function2, T[] tArr) {
            this.f12068a = function2;
            this.f12069b = tArr;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object d(int i10) {
            return this.f12068a.invoke(Integer.valueOf(i10), this.f12069b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt$itemsIndexed$9$1\n*L\n1#1,512:1\n*E\n"})
    public static final class t implements Function1<Integer, f1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, f1> f12070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f12071b;

        /* JADX WARN: Multi-variable type inference failed */
        public t(Function2<? super Integer, ? super T, f1> function2, T[] tArr) {
            this.f12070a = function2;
            this.f12071b = tArr;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final f1 d(int i10) {
            return this.f12070a.invoke(Integer.valueOf(i10), this.f12071b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ f1 invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010d  */
    @androidx.compose.runtime.internal.k0(endOffset = 10021, key = -670735644, startOffset = 8866)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@qd.l final e1 e1Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m a1 a1Var, @qd.m g8 g8Var, boolean z10, @qd.m t.n nVar, float f10, @qd.m y2 y2Var, boolean z11, @qd.m f5 f5Var, @qd.l final Function1<? super o0, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        a1 a1Var2;
        int i14;
        g8 g8Var2;
        int i15;
        boolean z12;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        androidx.compose.runtime.h0 h0Var2;
        final t.n nVar2;
        final boolean z13;
        final androidx.compose.ui.g0 g0Var3;
        final a1 a1Var3;
        final g8 g8Var3;
        final boolean z14;
        final float f11;
        final y2 y2Var2;
        final f5 f5Var2;
        o7 o7VarC0;
        a1 a1VarB;
        g8 g8VarF;
        t.n nVarG;
        y2 y2VarA;
        f5 f5VarE;
        androidx.compose.ui.g0 g0Var4;
        a1 a1Var4;
        float f12;
        y2 y2Var3;
        boolean z15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-670735644);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(e1Var) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i21 = i12 & 2;
        if (i21 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    a1Var2 = a1Var;
                    int i22 = h0VarA0.M(a1Var2) ? 256 : 128;
                    i13 |= i22;
                } else {
                    a1Var2 = a1Var;
                }
                i13 |= i22;
            } else {
                a1Var2 = a1Var;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    g8Var2 = g8Var;
                    i13 |= h0VarA0.M(g8Var2) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        z12 = z10;
                        i13 |= h0VarA0.P(z12) ? 16384 : 8192;
                    }
                    i16 = i12 & 32;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                    } else if ((i10 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.M(nVar) ? 131072 : 65536;
                    }
                    i17 = i12 & 64;
                    if (i17 == 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i13 |= h0VarA0.R(f10) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) == 0) {
                        i13 |= ((i12 & 128) == 0 && h0VarA0.M(y2Var)) ? 8388608 : 4194304;
                    }
                    i18 = i12 & 256;
                    if (i18 != 0) {
                        if ((i10 & 100663296) == 0) {
                            i19 = i18;
                            i13 |= h0VarA0.P(z11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i10 & 805306368) == 0) {
                            i13 |= ((i12 & 512) == 0 && h0VarA0.M(f5Var)) ? 536870912 : 268435456;
                        }
                        if ((i11 & 6) == 0) {
                            i20 = i11 | (h0VarA0.t0(function1) ? 4 : 2);
                        } else {
                            i20 = i11;
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 3) == 2) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i21 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if ((i12 & 4) != 0) {
                                    a1VarB = c1.b(0, 0, h0VarA0, 0, 3);
                                    i13 &= -897;
                                } else {
                                    a1VarB = a1Var2;
                                }
                                g8VarF = i14 != 0 ? d8.f(0) : g8Var2;
                                if (i15 != 0) {
                                    z12 = false;
                                }
                                nVarG = i16 != 0 ? androidx.compose.foundation.layout.t.f10416a.G(0) : nVar;
                                float f13 = i17 != 0 ? 0 : f10;
                                if ((i12 & 128) != 0) {
                                    y2VarA = q4.f8984a.a(h0VarA0, 6);
                                    i13 &= -29360129;
                                } else {
                                    y2VarA = y2Var;
                                }
                                boolean z16 = i19 == 0 ? z11 : true;
                                if ((i12 & 512) != 0) {
                                    i13 &= -1879048193;
                                    g0Var4 = g0Var5;
                                    f5VarE = androidx.compose.foundation.i5.e(h0VarA0, 0);
                                } else {
                                    f5VarE = f5Var;
                                    g0Var4 = g0Var5;
                                }
                                a1Var4 = a1VarB;
                                f12 = f13;
                                y2Var3 = y2VarA;
                                z15 = z16;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                if ((i12 & 512) != 0) {
                                    i13 &= -1879048193;
                                }
                                nVarG = nVar;
                                f12 = f10;
                                y2Var3 = y2Var;
                                z15 = z11;
                                f5VarE = f5Var;
                                g0Var4 = g0Var2;
                                a1Var4 = a1Var2;
                                g8VarF = g8Var2;
                            }
                            boolean z17 = z12;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-670735644, i13, i20, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:202)");
                            }
                            int i23 = i13 >> 3;
                            int i24 = i13 << 3;
                            h0Var2 = h0VarA0;
                            g8 g8Var4 = g8VarF;
                            a0.b(a1Var4, u3.Horizontal, y(e1Var, nVarG, g8VarF, h0VarA0, (i13 & 14) | ((i13 >> 12) & org.objectweb.asm.w.Y1) | (i23 & 896)), g0Var4, g8Var4, z17, y2Var3, z15, f5VarE, f12, nVarG.a(), function1, h0Var2, ((i13 >> 6) & 14) | 48 | ((i13 << 6) & 7168) | (57344 & i24) | (i24 & org.objectweb.asm.w.f117652d) | (3670016 & i23) | (29360128 & i23) | (i23 & 234881024) | ((i13 << 9) & androidx.media3.common.z.J), (i20 << 3) & org.objectweb.asm.w.Y1, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            nVar2 = nVarG;
                            a1Var3 = a1Var4;
                            g0Var3 = g0Var4;
                            g8Var3 = g8Var4;
                            z14 = z17;
                            y2Var2 = y2Var3;
                            z13 = z15;
                            f5Var2 = f5VarE;
                            f11 = f12;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            nVar2 = nVar;
                            z13 = z11;
                            g0Var3 = g0Var2;
                            a1Var3 = a1Var2;
                            g8Var3 = g8Var2;
                            z14 = z12;
                            f11 = f10;
                            y2Var2 = y2Var;
                            f5Var2 = f5Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.i
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return k.i(e1Var, g0Var3, a1Var3, g8Var3, z14, nVar2, f11, y2Var2, z13, f5Var2, function1, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 100663296;
                    i19 = i18;
                    if ((i10 & 805306368) == 0) {
                    }
                    if ((i11 & 6) == 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 3) == 2) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z12 = z10;
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                i17 = i12 & 64;
                if (i17 == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i18 = i12 & 256;
                if (i18 != 0) {
                }
                i19 = i18;
                if ((i10 & 805306368) == 0) {
                }
                if ((i11 & 6) == 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 3) == 2) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g8Var2 = g8Var;
            i15 = i12 & 16;
            if (i15 != 0) {
            }
            z12 = z10;
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            i17 = i12 & 64;
            if (i17 == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i18 = i12 & 256;
            if (i18 != 0) {
            }
            i19 = i18;
            if ((i10 & 805306368) == 0) {
            }
            if ((i11 & 6) == 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 3) == 2) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & i5.R0) != 0) {
        }
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        g8Var2 = g8Var;
        i15 = i12 & 16;
        if (i15 != 0) {
        }
        z12 = z10;
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        i17 = i12 & 64;
        if (i17 == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i18 = i12 & 256;
        if (i18 != 0) {
        }
        i19 = i18;
        if ((i10 & 805306368) == 0) {
        }
        if ((i11 & 6) == 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 3) == 2) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010c  */
    @androidx.compose.runtime.internal.k0(endOffset = 11119, key = -8666074, startOffset = 10115)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final e1 e1Var, androidx.compose.ui.g0 g0Var, a1 a1Var, g8 g8Var, boolean z10, t.n nVar, float f10, y2 y2Var, boolean z11, final Function1 function1, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        a1 a1VarB;
        int i13;
        g8 g8Var2;
        int i14;
        boolean z12;
        int i15;
        t.n nVar2;
        int i16;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final y2 y2Var2;
        final a1 a1Var2;
        final g8 g8Var3;
        final boolean z13;
        final t.n nVar3;
        final float f11;
        final boolean z14;
        o7 o7VarC0;
        y2 y2VarA;
        boolean z15;
        androidx.compose.ui.g0 g0Var3;
        a1 a1Var3;
        g8 g8Var4;
        t.n nVar4;
        float f12;
        boolean z16;
        y2 y2Var3;
        int i19;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-8666074);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(e1Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i10 & i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    a1VarB = a1Var;
                    int i21 = h0VarA0.M(a1VarB) ? 256 : 128;
                    i12 |= i21;
                } else {
                    a1VarB = a1Var;
                }
                i12 |= i21;
            } else {
                a1VarB = a1Var;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    g8Var2 = g8Var;
                    i12 |= h0VarA0.M(g8Var2) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        z12 = z10;
                        i12 |= h0VarA0.P(z12) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            nVar2 = nVar;
                            i12 |= h0VarA0.M(nVar2) ? 131072 : 65536;
                        }
                        i16 = i11 & 64;
                        if (i16 != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.R(f10) ? 1048576 : 524288;
                        }
                        if ((i10 & 12582912) == 0) {
                            i12 |= ((i11 & 128) == 0 && h0VarA0.M(y2Var)) ? 8388608 : 4194304;
                        }
                        i17 = i11 & 256;
                        if (i17 == 0) {
                            if ((i10 & 100663296) == 0) {
                                i18 = i17;
                                i12 |= h0VarA0.P(z11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if ((i10 & 805306368) == 0) {
                                i12 |= h0VarA0.t0(function1) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g0Var2 = g0Var;
                                y2Var2 = y2Var;
                                a1Var2 = a1VarB;
                                g8Var3 = g8Var2;
                                z13 = z12;
                                nVar3 = nVar2;
                                f11 = f10;
                                z14 = z11;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var4 = i20 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                    if ((i11 & 4) != 0) {
                                        a1VarB = c1.b(0, 0, h0VarA0, 0, 3);
                                        i12 &= -897;
                                    }
                                    g8 g8VarF = i13 != 0 ? d8.f(0) : g8Var2;
                                    if (i14 != 0) {
                                        z12 = false;
                                    }
                                    t.n nVarG = i15 != 0 ? androidx.compose.foundation.layout.t.f10416a.G(0) : nVar2;
                                    float f13 = i16 != 0 ? 0 : f10;
                                    if ((i11 & 128) != 0) {
                                        y2VarA = q4.f8984a.a(h0VarA0, 6);
                                        i12 &= -29360129;
                                    } else {
                                        y2VarA = y2Var;
                                    }
                                    if (i18 != 0) {
                                        g0Var3 = g0Var4;
                                        a1Var3 = a1VarB;
                                        g8Var4 = g8VarF;
                                        f12 = f13;
                                        z16 = z12;
                                        y2Var3 = y2VarA;
                                        z15 = true;
                                        i19 = -8666074;
                                        nVar4 = nVarG;
                                    } else {
                                        z15 = z11;
                                        g0Var3 = g0Var4;
                                        a1Var3 = a1VarB;
                                        g8Var4 = g8VarF;
                                        nVar4 = nVarG;
                                        f12 = f13;
                                        z16 = z12;
                                        y2Var3 = y2VarA;
                                        i19 = -8666074;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 4) != 0) {
                                        i12 &= -897;
                                    }
                                    if ((i11 & 128) != 0) {
                                        i12 &= -29360129;
                                    }
                                    f12 = f10;
                                    y2Var3 = y2Var;
                                    z15 = z11;
                                    a1Var3 = a1VarB;
                                    g8Var4 = g8Var2;
                                    z16 = z12;
                                    nVar4 = nVar2;
                                    i19 = -8666074;
                                    g0Var3 = g0Var;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(i19, i12, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:232)");
                                }
                                h0Var2 = h0VarA0;
                                g(e1Var, g0Var3, a1Var3, g8Var4, z16, nVar4, f12, y2Var3, z15, androidx.compose.foundation.i5.e(h0VarA0, 0), function1, h0Var2, i12 & 268435454, (i12 >> 27) & 14, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var2 = g0Var3;
                                a1Var2 = a1Var3;
                                g8Var3 = g8Var4;
                                z13 = z16;
                                nVar3 = nVar4;
                                f11 = f12;
                                y2Var2 = y2Var3;
                                z14 = z15;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.h
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return k.j(e1Var, g0Var2, a1Var2, g8Var3, z13, nVar3, f11, y2Var2, z14, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 100663296;
                        i18 = i17;
                        if ((i10 & 805306368) == 0) {
                        }
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    nVar2 = nVar;
                    i16 = i11 & 64;
                    if (i16 != 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    i17 = i11 & 256;
                    if (i17 == 0) {
                    }
                    i18 = i17;
                    if ((i10 & 805306368) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                z12 = z10;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                nVar2 = nVar;
                i16 = i11 & 64;
                if (i16 != 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i17 = i11 & 256;
                if (i17 == 0) {
                }
                i18 = i17;
                if ((i10 & 805306368) == 0) {
                }
                if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            g8Var2 = g8Var;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            z12 = z10;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            nVar2 = nVar;
            i16 = i11 & 64;
            if (i16 != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i17 = i11 & 256;
            if (i17 == 0) {
            }
            i18 = i17;
            if ((i10 & 805306368) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        if ((i10 & i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        g8Var2 = g8Var;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        z12 = z10;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        nVar2 = nVar;
        i16 = i11 & 64;
        if (i16 != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i17 = i11 & 256;
        if (i17 == 0) {
        }
        i18 = i17;
        if ((i10 & 805306368) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(e1 e1Var, androidx.compose.ui.g0 g0Var, a1 a1Var, g8 g8Var, boolean z10, t.n nVar, float f10, y2 y2Var, boolean z11, f5 f5Var, Function1 function1, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        g(e1Var, g0Var, a1Var, g8Var, z10, nVar, f10, y2Var, z11, f5Var, function1, h0Var, n6.a(i10 | 1), n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(e1 e1Var, androidx.compose.ui.g0 g0Var, a1 a1Var, g8 g8Var, boolean z10, t.n nVar, float f10, y2 y2Var, boolean z11, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(e1Var, g0Var, a1Var, g8Var, z10, nVar, f10, y2Var, z11, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010d  */
    @androidx.compose.runtime.internal.k0(endOffset = 4535, key = -578931208, startOffset = 3371)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.l final e1 e1Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m a1 a1Var, @qd.m g8 g8Var, boolean z10, float f10, @qd.m t.e eVar, @qd.m y2 y2Var, boolean z11, @qd.m f5 f5Var, @qd.l final Function1<? super o0, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        a1 a1Var2;
        int i14;
        g8 g8Var2;
        int i15;
        boolean z12;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        androidx.compose.runtime.h0 h0Var2;
        final float f11;
        final boolean z13;
        final androidx.compose.ui.g0 g0Var3;
        final a1 a1Var3;
        final g8 g8Var3;
        final boolean z14;
        final t.e eVar2;
        final y2 y2Var2;
        final f5 f5Var2;
        o7 o7VarC0;
        a1 a1VarB;
        g8 g8VarF;
        t.e eVarG;
        y2 y2VarA;
        f5 f5VarE;
        androidx.compose.ui.g0 g0Var4;
        a1 a1Var4;
        float f12;
        y2 y2Var3;
        boolean z15;
        boolean z16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-578931208);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(e1Var) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i21 = i12 & 2;
        if (i21 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    a1Var2 = a1Var;
                    int i22 = h0VarA0.M(a1Var2) ? 256 : 128;
                    i13 |= i22;
                } else {
                    a1Var2 = a1Var;
                }
                i13 |= i22;
            } else {
                a1Var2 = a1Var;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    g8Var2 = g8Var;
                    i13 |= h0VarA0.M(g8Var2) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        z12 = z10;
                        i13 |= h0VarA0.P(z12) ? 16384 : 8192;
                    }
                    i16 = i12 & 32;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                    } else if ((i10 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.R(f10) ? 131072 : 65536;
                    }
                    i17 = i12 & 64;
                    if (i17 == 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i13 |= h0VarA0.M(eVar) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) == 0) {
                        i13 |= ((i12 & 128) == 0 && h0VarA0.M(y2Var)) ? 8388608 : 4194304;
                    }
                    i18 = i12 & 256;
                    if (i18 != 0) {
                        if ((i10 & 100663296) == 0) {
                            i19 = i18;
                            i13 |= h0VarA0.P(z11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i10 & 805306368) == 0) {
                            i13 |= ((i12 & 512) == 0 && h0VarA0.M(f5Var)) ? 536870912 : 268435456;
                        }
                        if ((i11 & 6) == 0) {
                            i20 = i11 | (h0VarA0.t0(function1) ? 4 : 2);
                        } else {
                            i20 = i11;
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 3) == 2) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i21 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if ((i12 & 4) != 0) {
                                    a1VarB = c1.b(0, 0, h0VarA0, 0, 3);
                                    i13 &= -897;
                                } else {
                                    a1VarB = a1Var2;
                                }
                                g8VarF = i14 != 0 ? d8.f(0) : g8Var2;
                                if (i15 != 0) {
                                    z12 = false;
                                }
                                float f13 = i16 != 0 ? 0 : f10;
                                eVarG = i17 != 0 ? androidx.compose.foundation.layout.t.f10416a.G(0) : eVar;
                                if ((i12 & 128) != 0) {
                                    y2VarA = q4.f8984a.a(h0VarA0, 6);
                                    i13 &= -29360129;
                                } else {
                                    y2VarA = y2Var;
                                }
                                boolean z17 = i19 == 0 ? z11 : true;
                                if ((i12 & 512) != 0) {
                                    i13 &= -1879048193;
                                    g0Var4 = g0Var5;
                                    f5VarE = androidx.compose.foundation.i5.e(h0VarA0, 0);
                                } else {
                                    f5VarE = f5Var;
                                    g0Var4 = g0Var5;
                                }
                                a1Var4 = a1VarB;
                                f12 = f13;
                                y2Var3 = y2VarA;
                                z15 = z17;
                                z16 = z12;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                if ((i12 & 512) != 0) {
                                    i13 &= -1879048193;
                                }
                                f12 = f10;
                                y2Var3 = y2Var;
                                z15 = z11;
                                f5VarE = f5Var;
                                g0Var4 = g0Var2;
                                a1Var4 = a1Var2;
                                g8VarF = g8Var2;
                                z16 = z12;
                                eVarG = eVar;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-578931208, i13, i20, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:81)");
                            }
                            int i23 = i13 >> 3;
                            int i24 = i13 << 3;
                            h0Var2 = h0VarA0;
                            g8 g8Var4 = g8VarF;
                            a0.b(a1Var4, u3.Vertical, w(e1Var, eVarG, g8VarF, h0VarA0, (i13 & 14) | ((i13 >> 15) & org.objectweb.asm.w.Y1) | (i23 & 896)), g0Var4, g8Var4, z16, y2Var3, z15, f5VarE, f12, eVarG.a(), function1, h0Var2, ((i13 >> 6) & 14) | 48 | ((i13 << 6) & 7168) | (57344 & i24) | (i24 & org.objectweb.asm.w.f117652d) | (3670016 & i23) | (29360128 & i23) | (i23 & 234881024) | ((i13 << 12) & androidx.media3.common.z.J), (i20 << 3) & org.objectweb.asm.w.Y1, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            eVar2 = eVarG;
                            a1Var3 = a1Var4;
                            g0Var3 = g0Var4;
                            g8Var3 = g8Var4;
                            z14 = z16;
                            y2Var2 = y2Var3;
                            z13 = z15;
                            f5Var2 = f5VarE;
                            f11 = f12;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            f11 = f10;
                            z13 = z11;
                            g0Var3 = g0Var2;
                            a1Var3 = a1Var2;
                            g8Var3 = g8Var2;
                            z14 = z12;
                            eVar2 = eVar;
                            y2Var2 = y2Var;
                            f5Var2 = f5Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.e
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return k.m(e1Var, g0Var3, a1Var3, g8Var3, z14, f11, eVar2, y2Var2, z13, f5Var2, function1, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 100663296;
                    i19 = i18;
                    if ((i10 & 805306368) == 0) {
                    }
                    if ((i11 & 6) == 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 3) == 2) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z12 = z10;
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                i17 = i12 & 64;
                if (i17 == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i18 = i12 & 256;
                if (i18 != 0) {
                }
                i19 = i18;
                if ((i10 & 805306368) == 0) {
                }
                if ((i11 & 6) == 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 3) == 2) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g8Var2 = g8Var;
            i15 = i12 & 16;
            if (i15 != 0) {
            }
            z12 = z10;
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            i17 = i12 & 64;
            if (i17 == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i18 = i12 & 256;
            if (i18 != 0) {
            }
            i19 = i18;
            if ((i10 & 805306368) == 0) {
            }
            if ((i11 & 6) == 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 3) == 2) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & i5.R0) != 0) {
        }
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        g8Var2 = g8Var;
        i15 = i12 & 16;
        if (i15 != 0) {
        }
        z12 = z10;
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        i17 = i12 & 64;
        if (i17 == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i18 = i12 & 256;
        if (i18 != 0) {
        }
        i19 = i18;
        if ((i10 & 805306368) == 0) {
        }
        if ((i11 & 6) == 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 3) == 2) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010c  */
    @androidx.compose.runtime.internal.k0(endOffset = 5640, key = 1695323794, startOffset = 4629)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(final e1 e1Var, androidx.compose.ui.g0 g0Var, a1 a1Var, g8 g8Var, boolean z10, float f10, t.e eVar, y2 y2Var, boolean z11, final Function1 function1, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        a1 a1VarB;
        int i13;
        g8 g8Var2;
        int i14;
        boolean z12;
        int i15;
        float f11;
        int i16;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final y2 y2Var2;
        final a1 a1Var2;
        final g8 g8Var3;
        final boolean z13;
        final float f12;
        final t.e eVar2;
        final boolean z14;
        o7 o7VarC0;
        y2 y2VarA;
        boolean z15;
        androidx.compose.ui.g0 g0Var3;
        a1 a1Var3;
        g8 g8Var4;
        float f13;
        t.e eVar3;
        boolean z16;
        y2 y2Var3;
        int i19;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1695323794);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(e1Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i10 & i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    a1VarB = a1Var;
                    int i21 = h0VarA0.M(a1VarB) ? 256 : 128;
                    i12 |= i21;
                } else {
                    a1VarB = a1Var;
                }
                i12 |= i21;
            } else {
                a1VarB = a1Var;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    g8Var2 = g8Var;
                    i12 |= h0VarA0.M(g8Var2) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        z12 = z10;
                        i12 |= h0VarA0.P(z12) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            f11 = f10;
                            i12 |= h0VarA0.R(f11) ? 131072 : 65536;
                        }
                        i16 = i11 & 64;
                        if (i16 != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.M(eVar) ? 1048576 : 524288;
                        }
                        if ((i10 & 12582912) == 0) {
                            i12 |= ((i11 & 128) == 0 && h0VarA0.M(y2Var)) ? 8388608 : 4194304;
                        }
                        i17 = i11 & 256;
                        if (i17 == 0) {
                            if ((i10 & 100663296) == 0) {
                                i18 = i17;
                                i12 |= h0VarA0.P(z11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if ((i10 & 805306368) == 0) {
                                i12 |= h0VarA0.t0(function1) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g0Var2 = g0Var;
                                y2Var2 = y2Var;
                                a1Var2 = a1VarB;
                                g8Var3 = g8Var2;
                                z13 = z12;
                                f12 = f11;
                                eVar2 = eVar;
                                z14 = z11;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var4 = i20 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                    if ((i11 & 4) != 0) {
                                        a1VarB = c1.b(0, 0, h0VarA0, 0, 3);
                                        i12 &= -897;
                                    }
                                    g8 g8VarF = i13 != 0 ? d8.f(0) : g8Var2;
                                    if (i14 != 0) {
                                        z12 = false;
                                    }
                                    float f14 = i15 != 0 ? 0 : f11;
                                    t.e eVarG = i16 != 0 ? androidx.compose.foundation.layout.t.f10416a.G(0) : eVar;
                                    if ((i11 & 128) != 0) {
                                        y2VarA = q4.f8984a.a(h0VarA0, 6);
                                        i12 &= -29360129;
                                    } else {
                                        y2VarA = y2Var;
                                    }
                                    if (i18 != 0) {
                                        g0Var3 = g0Var4;
                                        a1Var3 = a1VarB;
                                        g8Var4 = g8VarF;
                                        eVar3 = eVarG;
                                        z16 = z12;
                                        y2Var3 = y2VarA;
                                        z15 = true;
                                        i19 = 1695323794;
                                        f13 = f14;
                                    } else {
                                        z15 = z11;
                                        g0Var3 = g0Var4;
                                        a1Var3 = a1VarB;
                                        g8Var4 = g8VarF;
                                        f13 = f14;
                                        eVar3 = eVarG;
                                        z16 = z12;
                                        y2Var3 = y2VarA;
                                        i19 = 1695323794;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 4) != 0) {
                                        i12 &= -897;
                                    }
                                    if ((i11 & 128) != 0) {
                                        i12 &= -29360129;
                                    }
                                    eVar3 = eVar;
                                    y2Var3 = y2Var;
                                    z15 = z11;
                                    a1Var3 = a1VarB;
                                    g8Var4 = g8Var2;
                                    z16 = z12;
                                    f13 = f11;
                                    i19 = 1695323794;
                                    g0Var3 = g0Var;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(i19, i12, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:111)");
                                }
                                h0Var2 = h0VarA0;
                                k(e1Var, g0Var3, a1Var3, g8Var4, z16, f13, eVar3, y2Var3, z15, androidx.compose.foundation.i5.e(h0VarA0, 0), function1, h0Var2, i12 & 268435454, (i12 >> 27) & 14, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var2 = g0Var3;
                                a1Var2 = a1Var3;
                                g8Var3 = g8Var4;
                                z13 = z16;
                                f12 = f13;
                                eVar2 = eVar3;
                                y2Var2 = y2Var3;
                                z14 = z15;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.j
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return k.n(e1Var, g0Var2, a1Var2, g8Var3, z13, f12, eVar2, y2Var2, z14, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 100663296;
                        i18 = i17;
                        if ((i10 & 805306368) == 0) {
                        }
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    f11 = f10;
                    i16 = i11 & 64;
                    if (i16 != 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    i17 = i11 & 256;
                    if (i17 == 0) {
                    }
                    i18 = i17;
                    if ((i10 & 805306368) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                z12 = z10;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                f11 = f10;
                i16 = i11 & 64;
                if (i16 != 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i17 = i11 & 256;
                if (i17 == 0) {
                }
                i18 = i17;
                if ((i10 & 805306368) == 0) {
                }
                if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            g8Var2 = g8Var;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            z12 = z10;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            f11 = f10;
            i16 = i11 & 64;
            if (i16 != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i17 = i11 & 256;
            if (i17 == 0) {
            }
            i18 = i17;
            if ((i10 & 805306368) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        if ((i10 & i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        g8Var2 = g8Var;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        z12 = z10;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        f11 = f10;
        i16 = i11 & 64;
        if (i16 != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i17 = i11 & 256;
        if (i17 == 0) {
        }
        i18 = i17;
        if ((i10 & 805306368) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(e1 e1Var, androidx.compose.ui.g0 g0Var, a1 a1Var, g8 g8Var, boolean z10, float f10, t.e eVar, y2 y2Var, boolean z11, f5 f5Var, Function1 function1, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        k(e1Var, g0Var, a1Var, g8Var, z10, f10, eVar, y2Var, z11, f5Var, function1, h0Var, n6.a(i10 | 1), n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(e1 e1Var, androidx.compose.ui.g0 g0Var, a1 a1Var, g8 g8Var, boolean z10, float f10, t.e eVar, y2 y2Var, boolean z11, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        l(e1Var, g0Var, a1Var, g8Var, z10, f10, eVar, y2Var, z11, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void o(@qd.l o0 o0Var, @qd.l List<? extends T> list, @qd.m Function1<? super T, ? extends Object> function1, @qd.l Function1<? super T, ? extends Object> function12, @qd.m Function1<? super T, f1> function13, @qd.l Function4<? super x, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        o0Var.j(list.size(), function1 != null ? new c(function1, list) : null, new d(function12, list), function13 != null ? new e(function13, list) : null, new androidx.compose.runtime.internal.z(-334987442, true, new f(function4, list)));
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void p(@qd.l o0 o0Var, @qd.l T[] tArr, @qd.m Function1<? super T, ? extends Object> function1, @qd.l Function1<? super T, ? extends Object> function12, @qd.m Function1<? super T, f1> function13, @qd.l Function4<? super x, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        o0Var.j(tArr.length, function1 != null ? new h(function1, tArr) : null, new i(function12, tArr), function13 != null ? new j(function13, tArr) : null, new androidx.compose.runtime.internal.z(-1775984467, true, new a(function4, tArr)));
    }

    public static void q(o0 o0Var, List list, Function1 function1, Function1 function12, Function1 function13, Function4 function4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            function12 = b.f12038a;
        }
        if ((i10 & 8) != 0) {
            function13 = null;
        }
        o0Var.j(list.size(), function1 != null ? new c(function1, list) : null, new d(function12, list), function13 != null ? new e(function13, list) : null, new androidx.compose.runtime.internal.z(-334987442, true, new f(function4, list)));
    }

    public static void r(o0 o0Var, Object[] objArr, Function1 function1, Function1 function12, Function1 function13, Function4 function4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            function12 = g.f12047a;
        }
        if ((i10 & 8) != 0) {
            function13 = null;
        }
        o0Var.j(objArr.length, function1 != null ? new h(function1, objArr) : null, new i(function12, objArr), function13 != null ? new j(function13, objArr) : null, new androidx.compose.runtime.internal.z(-1775984467, true, new a(function4, objArr)));
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void s(@qd.l o0 o0Var, @qd.l List<? extends T> list, @qd.m Function2<? super Integer, ? super T, ? extends Object> function2, @qd.l Function2<? super Integer, ? super T, ? extends Object> function22, @qd.m Function2<? super Integer, ? super T, f1> function23, @qd.l Function5<? super x, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5) {
        o0Var.j(list.size(), function2 != null ? new m(function2, list) : null, new n(function22, list), function23 != null ? new o(function23, list) : null, new androidx.compose.runtime.internal.z(-1466459515, true, new p(function5, list)));
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void t(@qd.l o0 o0Var, @qd.l T[] tArr, @qd.m Function2<? super Integer, ? super T, ? extends Object> function2, @qd.l Function2<? super Integer, ? super T, ? extends Object> function22, @qd.m Function2<? super Integer, ? super T, f1> function23, @qd.l Function5<? super x, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5) {
        o0Var.j(tArr.length, function2 != null ? new r(function2, tArr) : null, new s(function22, tArr), function23 != null ? new t(function23, tArr) : null, new androidx.compose.runtime.internal.z(425846862, true, new C0087k(function5, tArr)));
    }

    public static void u(o0 o0Var, List list, Function2 function2, Function2 function22, Function2 function23, Function5 function5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        if ((i10 & 4) != 0) {
            function22 = l.f12056a;
        }
        if ((i10 & 8) != 0) {
            function23 = null;
        }
        o0Var.j(list.size(), function2 != null ? new m(function2, list) : null, new n(function22, list), function23 != null ? new o(function23, list) : null, new androidx.compose.runtime.internal.z(-1466459515, true, new p(function5, list)));
    }

    public static void v(o0 o0Var, Object[] objArr, Function2 function2, Function2 function22, Function2 function23, Function5 function5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        if ((i10 & 4) != 0) {
            function22 = q.f12065a;
        }
        if ((i10 & 8) != 0) {
            function23 = null;
        }
        o0Var.j(objArr.length, function2 != null ? new r(function2, objArr) : null, new s(function22, objArr), function23 != null ? new t(function23, objArr) : null, new androidx.compose.runtime.internal.z(425846862, true, new C0087k(function5, objArr)));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7075, key = -1267076841, startOffset = 5729)
    @androidx.compose.runtime.q
    private static final androidx.compose.foundation.lazy.staggeredgrid.a w(final e1 e1Var, final t.e eVar, final g8 g8Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1267076841, i10, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberColumnSlots (LazyStaggeredGridDsl.kt:134)");
        }
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(e1Var)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(eVar)) || (i10 & 48) == 32) | ((((i10 & 896) ^ i5.R0) > 256 && h0Var.M(g8Var)) || (i10 & i5.R0) == 256);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new u0(new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k.x(g8Var, e1Var, eVar, (androidx.compose.ui.unit.e) obj, (androidx.compose.ui.unit.c) obj2);
                }
            });
            h0Var.h0(objR0);
        }
        androidx.compose.foundation.lazy.staggeredgrid.a aVar = (androidx.compose.foundation.lazy.staggeredgrid.a) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 x(g8 g8Var, e1 e1Var, t.e eVar, androidx.compose.ui.unit.e eVar2, androidx.compose.ui.unit.c cVar) {
        if (androidx.compose.ui.unit.c.p(cVar.x()) == Integer.MAX_VALUE) {
            androidx.compose.foundation.internal.g.g("LazyVerticalStaggeredGrid's width should be bound by parent.");
        }
        androidx.compose.ui.unit.x xVar = androidx.compose.ui.unit.x.Ltr;
        int iP = androidx.compose.ui.unit.c.p(cVar.x()) - eVar2.f8(d8.n(g8Var, xVar) + d8.o(g8Var, xVar));
        int[] iArrA = e1Var.a(eVar2, iP, eVar2.f8(eVar.a()));
        int[] iArr = new int[iArrA.length];
        eVar.c(eVar2, iP, iArrA, xVar, iArr);
        return new v0(iArr, iArrA);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12303, key = -1532383053, startOffset = 11205)
    @androidx.compose.runtime.q
    private static final androidx.compose.foundation.lazy.staggeredgrid.a y(final e1 e1Var, final t.n nVar, final g8 g8Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1532383053, i10, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberRowSlots (LazyStaggeredGridDsl.kt:255)");
        }
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(e1Var)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(nVar)) || (i10 & 48) == 32) | ((((i10 & 896) ^ i5.R0) > 256 && h0Var.M(g8Var)) || (i10 & i5.R0) == 256);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new u0(new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k.z(g8Var, e1Var, nVar, (androidx.compose.ui.unit.e) obj, (androidx.compose.ui.unit.c) obj2);
                }
            });
            h0Var.h0(objR0);
        }
        androidx.compose.foundation.lazy.staggeredgrid.a aVar = (androidx.compose.foundation.lazy.staggeredgrid.a) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 z(g8 g8Var, e1 e1Var, t.n nVar, androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.c cVar) {
        if (androidx.compose.ui.unit.c.o(cVar.x()) == Integer.MAX_VALUE) {
            androidx.compose.foundation.internal.g.g("LazyHorizontalStaggeredGrid's height should be bound by parent.");
        }
        int iO = androidx.compose.ui.unit.c.o(cVar.x()) - eVar.f8(g8Var.a() + g8Var.d());
        int[] iArrA = e1Var.a(eVar, iO, eVar.f8(nVar.a()));
        int[] iArr = new int[iArrA.length];
        nVar.f(eVar, iO, iArrA, iArr);
        return new v0(iArr, iArrA);
    }
}