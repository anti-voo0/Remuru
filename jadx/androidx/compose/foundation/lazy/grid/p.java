package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.f5;
import androidx.compose.foundation.gestures.q4;
import androidx.compose.foundation.gestures.y2;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.foundation.layout.t;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\u001a\u008c\u0001\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0080\u0001\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u008c\u0001\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0080\u0001\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010$\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b$\u0010%\u001a-\u0010+\u001a\b\u0012\u0004\u0012\u00020&0*2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\b+\u0010,\u001aÝ\u0001\u0010<\u001a\u00020\u0015\"\u0004\b\u0000\u0010-*\u00020\u00142\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000*2%\b\n\u00103\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000202\u0018\u00010\u001320\b\n\u00107\u001a*\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000206\u0018\u000104¢\u0006\u0002\b\u00162%\b\n\u00108\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0006\u0012\u0004\u0018\u0001020\u001323\b\u0004\u0010;\u001a-\u0012\u0004\u0012\u000209\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u001504¢\u0006\u0002\b:¢\u0006\u0002\b\u0016H\u0087\b¢\u0006\u0004\b<\u0010=\u001a±\u0002\u0010@\u001a\u00020\u0015\"\u0004\b\u0000\u0010-*\u00020\u00142\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000*2:\b\n\u00103\u001a4\u0012\u0013\u0012\u00110&¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(>\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000202\u0018\u0001042E\b\n\u00107\u001a?\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00110&¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(>\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000206\u0018\u00010?¢\u0006\u0002\b\u00162:\b\u0006\u00108\u001a4\u0012\u0013\u0012\u00110&¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(>\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0006\u0012\u0004\u0018\u000102042H\b\u0004\u0010;\u001aB\u0012\u0004\u0012\u000209\u0012\u0013\u0012\u00110&¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(>\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u00150?¢\u0006\u0002\b:¢\u0006\u0002\b\u0016H\u0087\b¢\u0006\u0004\b@\u0010A\u001aÝ\u0001\u0010C\u001a\u00020\u0015\"\u0004\b\u0000\u0010-*\u00020\u00142\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000B2%\b\n\u00103\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000202\u0018\u00010\u001320\b\n\u00107\u001a*\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000206\u0018\u000104¢\u0006\u0002\b\u00162%\b\n\u00108\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0006\u0012\u0004\u0018\u0001020\u001323\b\u0004\u0010;\u001a-\u0012\u0004\u0012\u000209\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u001504¢\u0006\u0002\b:¢\u0006\u0002\b\u0016H\u0087\b¢\u0006\u0004\bC\u0010D\u001a±\u0002\u0010E\u001a\u00020\u0015\"\u0004\b\u0000\u0010-*\u00020\u00142\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000B2:\b\n\u00103\u001a4\u0012\u0013\u0012\u00110&¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(>\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000202\u0018\u0001042E\b\n\u00107\u001a?\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00110&¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(>\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000206\u0018\u00010?¢\u0006\u0002\b\u00162:\b\u0006\u00108\u001a4\u0012\u0013\u0012\u00110&¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(>\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0006\u0012\u0004\u0018\u000102042H\b\u0004\u0010;\u001aB\u0012\u0004\u0012\u000209\u0012\u0013\u0012\u00110&¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(>\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u00150?¢\u0006\u0002\b:¢\u0006\u0002\b\u0016H\u0087\b¢\u0006\u0004\bE\u0010F¨\u0006G"}, d2 = {"Landroidx/compose/foundation/lazy/grid/b;", "columns", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/lazy/grid/y1;", "state", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/g1;", "", "Lkotlin/ExtensionFunctionType;", "content", "k", "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V", "l", "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "rows", "g", "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V", "h", "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/lazy/grid/m1;", "y", "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/grid/m1;", "A", "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/grid/m1;", "", "gridSize", "slotCount", "spacing", "", "p", "(III)Ljava/util/List;", "T", "items", "Lkotlin/ParameterName;", "name", "item", "", "key", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/grid/i0;", "Landroidx/compose/foundation/lazy/grid/c;", "span", "contentType", "Landroidx/compose/foundation/lazy/grid/g0;", "Landroidx/compose/runtime/q;", "itemContent", "q", "(Landroidx/compose/foundation/lazy/grid/g1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "index", "Lkotlin/Function3;", "u", "(Landroidx/compose/foundation/lazy/grid/g1;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "", "r", "(Landroidx/compose/foundation/lazy/grid/g1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "v", "(Landroidx/compose/foundation/lazy/grid/g1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,653:1\n118#2:654\n118#2:655\n118#2:656\n118#2:657\n1047#3,6:658\n1047#3,6:664\n1#4:670\n97#5,4:671\n97#5,4:675\n*S KotlinDebug\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n71#1:654\n103#1:655\n160#1:656\n192#1:657\n222#1:658,6\n246#1:664,6\n224#1:671,4\n248#1:675,4\n*E\n"})
public final class p {

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$10\n*L\n1#1,653:1\n*E\n"})
    public static final class a implements Function4<g0, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function4<g0, T, androidx.compose.runtime.h0, Integer, Unit> f11041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11042b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function4<? super g0, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, T[] tArr) {
            this.f11041a = function4;
            this.f11042b = tArr;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(g0 g0Var, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(g0Var, num.intValue(), h0Var, num2.intValue());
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
        @androidx.compose.runtime.internal.k0(endOffset = 27769, key = 1179065086, startOffset = 27731)
        @androidx.compose.runtime.q
        public final void d(g0 g0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(g0Var) ? 4 : 2) | i11;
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
                androidx.compose.runtime.j0.Q(1179065086, i12, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:613)");
            }
            this.f11041a.H(g0Var, this.f11042b[i10], h0Var, Integer.valueOf(i12 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$1\n*L\n1#1,653:1\n*E\n"})
    public static final class b implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f11043a = new b();

        public final Void d(Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$2\n*L\n1#1,653:1\n*E\n"})
    public static final class c implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f11044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11045b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super T, ? extends Object> function1, List<? extends T> list) {
            this.f11044a = function1;
            this.f11045b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f11044a.invoke((T) this.f11045b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$3\n*L\n1#1,653:1\n*E\n"})
    public static final class d implements Function2<i0, Integer, androidx.compose.foundation.lazy.grid.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<i0, T, androidx.compose.foundation.lazy.grid.c> f11046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11047b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function2<? super i0, ? super T, androidx.compose.foundation.lazy.grid.c> function2, List<? extends T> list) {
            this.f11046a = function2;
            this.f11047b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final long d(i0 i0Var, int i10) {
            return this.f11046a.invoke(i0Var, (T) this.f11047b.get(i10)).h();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.grid.c invoke(i0 i0Var, Integer num) {
            return androidx.compose.foundation.lazy.grid.c.a(d(i0Var, num.intValue()));
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$4\n*L\n1#1,653:1\n*E\n"})
    public static final class e implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f11048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11049b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super T, ? extends Object> function1, List<? extends T> list) {
            this.f11048a = function1;
            this.f11049b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f11048a.invoke((T) this.f11049b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$5\n*L\n1#1,653:1\n*E\n"})
    public static final class f implements Function4<g0, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function4<g0, T, androidx.compose.runtime.h0, Integer, Unit> f11050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11051b;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Function4<? super g0, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, List<? extends T> list) {
            this.f11050a = function4;
            this.f11051b = list;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(g0 g0Var, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(g0Var, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @androidx.compose.runtime.internal.k0(endOffset = 24016, key = -1117249557, startOffset = 23978)
        @androidx.compose.runtime.q
        public final void d(g0 g0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(g0Var) ? 4 : 2) | i11;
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
                androidx.compose.runtime.j0.Q(-1117249557, i12, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:539)");
            }
            this.f11050a.H(g0Var, (T) this.f11051b.get(i10), h0Var, Integer.valueOf(i12 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$6\n*L\n1#1,653:1\n*E\n"})
    public static final class g implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f11052a = new g();

        public final Void d(Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$7\n*L\n1#1,653:1\n*E\n"})
    public static final class h implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f11053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11054b;

        /* JADX WARN: Multi-variable type inference failed */
        public h(Function1<? super T, ? extends Object> function1, T[] tArr) {
            this.f11053a = function1;
            this.f11054b = tArr;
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
            return this.f11053a.invoke(this.f11054b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$8\n*L\n1#1,653:1\n*E\n"})
    public static final class i implements Function2<i0, Integer, androidx.compose.foundation.lazy.grid.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<i0, T, androidx.compose.foundation.lazy.grid.c> f11055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11056b;

        /* JADX WARN: Multi-variable type inference failed */
        public i(Function2<? super i0, ? super T, androidx.compose.foundation.lazy.grid.c> function2, T[] tArr) {
            this.f11055a = function2;
            this.f11056b = tArr;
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
        public final long d(i0 i0Var, int i10) {
            return this.f11055a.invoke(i0Var, this.f11056b[i10]).h();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.grid.c invoke(i0 i0Var, Integer num) {
            return androidx.compose.foundation.lazy.grid.c.a(d(i0Var, num.intValue()));
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$items$9\n*L\n1#1,653:1\n*E\n"})
    public static final class j implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f11057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11058b;

        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super T, ? extends Object> function1, T[] tArr) {
            this.f11057a = function1;
            this.f11058b = tArr;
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
            return this.f11057a.invoke(this.f11058b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$10\n*L\n1#1,653:1\n*E\n"})
    public static final class k implements Function4<g0, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function5<g0, Integer, T, androidx.compose.runtime.h0, Integer, Unit> f11059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11060b;

        /* JADX WARN: Multi-variable type inference failed */
        public k(Function5<? super g0, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5, T[] tArr) {
            this.f11059a = function5;
            this.f11060b = tArr;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(g0 g0Var, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(g0Var, num.intValue(), h0Var, num2.intValue());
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
        @androidx.compose.runtime.internal.k0(endOffset = 29715, key = 49283819, startOffset = 29673)
        @androidx.compose.runtime.q
        public final void d(g0 g0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(g0Var) ? 4 : 2) | i11;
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
                androidx.compose.runtime.j0.Q(49283819, i12, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:650)");
            }
            this.f11059a.v(g0Var, Integer.valueOf(i10), this.f11060b[i10], h0Var, Integer.valueOf(i12 & 126));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$1\n*L\n1#1,653:1\n*E\n"})
    public static final class l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f11061a = new l();

        public final Void d(int i10, Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            ((Number) obj).intValue();
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$2\n*L\n1#1,653:1\n*E\n"})
    public static final class m implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f11062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11063b;

        /* JADX WARN: Multi-variable type inference failed */
        public m(Function2<? super Integer, ? super T, ? extends Object> function2, List<? extends T> list) {
            this.f11062a = function2;
            this.f11063b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f11062a.invoke(Integer.valueOf(i10), (T) this.f11063b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$3\n*L\n1#1,653:1\n*E\n"})
    public static final class n implements Function2<i0, Integer, androidx.compose.foundation.lazy.grid.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<i0, Integer, T, androidx.compose.foundation.lazy.grid.c> f11064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11065b;

        /* JADX WARN: Multi-variable type inference failed */
        public n(Function3<? super i0, ? super Integer, ? super T, androidx.compose.foundation.lazy.grid.c> function3, List<? extends T> list) {
            this.f11064a = function3;
            this.f11065b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final long d(i0 i0Var, int i10) {
            return this.f11064a.r(i0Var, Integer.valueOf(i10), (T) this.f11065b.get(i10)).h();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.grid.c invoke(i0 i0Var, Integer num) {
            return androidx.compose.foundation.lazy.grid.c.a(d(i0Var, num.intValue()));
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$4\n*L\n1#1,653:1\n*E\n"})
    public static final class o implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f11066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11067b;

        /* JADX WARN: Multi-variable type inference failed */
        public o(Function2<? super Integer, ? super T, ? extends Object> function2, List<? extends T> list) {
            this.f11066a = function2;
            this.f11067b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f11066a.invoke(Integer.valueOf(i10), (T) this.f11067b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.p$p, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$5\n*L\n1#1,653:1\n*E\n"})
    public static final class C0079p implements Function4<g0, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function5<g0, Integer, T, androidx.compose.runtime.h0, Integer, Unit> f11068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11069b;

        /* JADX WARN: Multi-variable type inference failed */
        public C0079p(Function5<? super g0, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5, List<? extends T> list) {
            this.f11068a = function5;
            this.f11069b = list;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(g0 g0Var, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(g0Var, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @androidx.compose.runtime.internal.k0(endOffset = 25958, key = -1942245546, startOffset = 25916)
        @androidx.compose.runtime.q
        public final void d(g0 g0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(g0Var) ? 4 : 2) | i11;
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
                androidx.compose.runtime.j0.Q(-1942245546, i12, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:576)");
            }
            this.f11068a.v(g0Var, Integer.valueOf(i10), (T) this.f11069b.get(i10), h0Var, Integer.valueOf(i12 & 126));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$6\n*L\n1#1,653:1\n*E\n"})
    public static final class q implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f11070a = new q();

        public final Void d(int i10, Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            ((Number) obj).intValue();
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$7\n*L\n1#1,653:1\n*E\n"})
    public static final class r implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f11071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11072b;

        /* JADX WARN: Multi-variable type inference failed */
        public r(Function2<? super Integer, ? super T, ? extends Object> function2, T[] tArr) {
            this.f11071a = function2;
            this.f11072b = tArr;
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
            return this.f11071a.invoke(Integer.valueOf(i10), this.f11072b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$8\n*L\n1#1,653:1\n*E\n"})
    public static final class s implements Function2<i0, Integer, androidx.compose.foundation.lazy.grid.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<i0, Integer, T, androidx.compose.foundation.lazy.grid.c> f11073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11074b;

        /* JADX WARN: Multi-variable type inference failed */
        public s(Function3<? super i0, ? super Integer, ? super T, androidx.compose.foundation.lazy.grid.c> function3, T[] tArr) {
            this.f11073a = function3;
            this.f11074b = tArr;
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
        public final long d(i0 i0Var, int i10) {
            return this.f11073a.r(i0Var, Integer.valueOf(i10), this.f11074b[i10]).h();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.grid.c invoke(i0 i0Var, Integer num) {
            return androidx.compose.foundation.lazy.grid.c.a(d(i0Var, num.intValue()));
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$9\n*L\n1#1,653:1\n*E\n"})
    public static final class t implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f11075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11076b;

        /* JADX WARN: Multi-variable type inference failed */
        public t(Function2<? super Integer, ? super T, ? extends Object> function2, T[] tArr) {
            this.f11075a = function2;
            this.f11076b = tArr;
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
            return this.f11075a.invoke(Integer.valueOf(i10), this.f11076b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 11377, key = -150818144, startOffset = 10513)
    @androidx.compose.runtime.q
    private static final m1 A(final androidx.compose.foundation.lazy.grid.b bVar, final t.n nVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-150818144, i10, -1, "androidx.compose.foundation.lazy.grid.rememberRowHeightSums (LazyGridDsl.kt:245)");
        }
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(bVar)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(nVar)) || (i10 & 48) == 32);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new androidx.compose.foundation.lazy.grid.d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return p.B(bVar, nVar, (androidx.compose.ui.unit.e) obj, (androidx.compose.ui.unit.c) obj2);
                }
            });
            h0Var.h0(objR0);
        }
        m1 m1Var = (m1) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return m1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 B(androidx.compose.foundation.lazy.grid.b bVar, t.n nVar, androidx.compose.ui.unit.e eVar, androidx.compose.ui.unit.c cVar) {
        if (androidx.compose.ui.unit.c.o(cVar.x()) == Integer.MAX_VALUE) {
            androidx.compose.foundation.internal.g.g("LazyHorizontalGrid's height should be bound by parent.");
        }
        int iO = androidx.compose.ui.unit.c.o(cVar.x());
        int[] iArrZ5 = CollectionsKt.Z5(bVar.a(eVar, iO, eVar.f8(nVar.a())));
        int[] iArr = new int[iArrZ5.length];
        nVar.f(eVar, iO, iArrZ5, iArr);
        return new l1(iArrZ5, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010b  */
    @androidx.compose.runtime.internal.k0(endOffset = 8305, key = 635941664, startOffset = 7161)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@qd.l final androidx.compose.foundation.lazy.grid.b bVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m y1 y1Var, @qd.m g8 g8Var, boolean z10, @qd.m t.e eVar, @qd.m t.n nVar, @qd.m y2 y2Var, boolean z11, @qd.m f5 f5Var, @qd.l final Function1<? super g1, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        y1 y1Var2;
        int i14;
        g8 g8Var2;
        int i15;
        boolean z12;
        int i16;
        int i17;
        t.n nVar2;
        int i18;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final t.e eVar2;
        final boolean z13;
        final androidx.compose.ui.g0 g0Var3;
        final y1 y1Var3;
        final g8 g8Var3;
        final boolean z14;
        final t.n nVar3;
        final y2 y2Var2;
        final f5 f5Var2;
        o7 o7VarC0;
        y1 y1VarJ;
        t.e eVarW;
        t.n nVarY;
        y2 y2VarA;
        f5 f5VarE;
        androidx.compose.ui.g0 g0Var4;
        y1 y1Var4;
        g8 g8Var4;
        t.e eVar3;
        y2 y2Var3;
        boolean z15;
        boolean z16;
        int i20;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(635941664);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(bVar) ? 4 : 2) | i10;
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
                    y1Var2 = y1Var;
                    int i22 = h0VarA0.M(y1Var2) ? 256 : 128;
                    i13 |= i22;
                } else {
                    y1Var2 = y1Var;
                }
                i13 |= i22;
            } else {
                y1Var2 = y1Var;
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
                    if ((i10 & n.c.f61245m) == 0) {
                        i13 |= ((i12 & 32) == 0 && h0VarA0.M(eVar)) ? 131072 : 65536;
                    }
                    i16 = i12 & 64;
                    if (i16 != 0) {
                        if ((i10 & 1572864) == 0) {
                            i17 = 196608;
                            nVar2 = nVar;
                            i13 |= h0VarA0.M(nVar2) ? 1048576 : 524288;
                        }
                        if ((i10 & 12582912) == 0) {
                            i13 |= ((i12 & 128) == 0 && h0VarA0.M(y2Var)) ? 8388608 : 4194304;
                        }
                        i18 = i12 & 256;
                        if (i18 != 0) {
                            i13 |= 100663296;
                        } else if ((i10 & 100663296) == 0) {
                            i13 |= h0VarA0.P(z11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i10 & 805306368) == 0) {
                            i13 |= ((i12 & 512) == 0 && h0VarA0.M(f5Var)) ? 536870912 : 268435456;
                        }
                        if ((i11 & 6) == 0) {
                            i19 = i11 | (h0VarA0.t0(function1) ? 4 : 2);
                        } else {
                            i19 = i11;
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 3) == 2) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i21 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if ((i12 & 4) != 0) {
                                    y1VarJ = f2.j(0, 0, h0VarA0, 0, 3);
                                    i13 &= -897;
                                } else {
                                    y1VarJ = y1Var2;
                                }
                                g8 g8VarF = i14 != 0 ? d8.f(0) : g8Var2;
                                if (i15 != 0) {
                                    z12 = false;
                                }
                                if ((i12 & 32) != 0) {
                                    androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                                    eVarW = !z12 ? tVar.w() : tVar.o();
                                    i13 &= -458753;
                                } else {
                                    eVarW = eVar;
                                }
                                nVarY = i16 != 0 ? androidx.compose.foundation.layout.t.f10416a.y() : nVar2;
                                if ((i12 & 128) != 0) {
                                    y2VarA = q4.f8984a.a(h0VarA0, 6);
                                    i13 &= -29360129;
                                } else {
                                    y2VarA = y2Var;
                                }
                                boolean z17 = i18 == 0 ? z11 : true;
                                if ((i12 & 512) != 0) {
                                    i13 &= -1879048193;
                                    g0Var4 = g0Var5;
                                    f5VarE = androidx.compose.foundation.i5.e(h0VarA0, 0);
                                } else {
                                    f5VarE = f5Var;
                                    g0Var4 = g0Var5;
                                }
                                y1Var4 = y1VarJ;
                                g8Var4 = g8VarF;
                                eVar3 = eVarW;
                                y2Var3 = y2VarA;
                                z15 = z12;
                                z16 = z17;
                                i20 = 635941664;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 32) != 0) {
                                    i13 &= -458753;
                                }
                                if ((i12 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                if ((i12 & 512) != 0) {
                                    i13 &= -1879048193;
                                }
                                eVar3 = eVar;
                                y2Var3 = y2Var;
                                z16 = z11;
                                f5VarE = f5Var;
                                y1Var4 = y1Var2;
                                g8Var4 = g8Var2;
                                z15 = z12;
                                nVarY = nVar2;
                                i20 = 635941664;
                                g0Var4 = g0Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i20, i13, i19, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:168)");
                            }
                            int i23 = i13 >> 15;
                            int i24 = i13 >> 3;
                            h0Var2 = h0VarA0;
                            t.n nVar4 = nVarY;
                            n0.b(g0Var4, y1Var4, A(bVar, nVarY, h0VarA0, (i13 & 14) | (i23 & org.objectweb.asm.w.Y1)), g8Var4, z15, false, y2Var3, z16, f5VarE, nVar4, eVar3, function1, h0Var2, (i24 & 234881024) | (i24 & 14) | i17 | (i24 & org.objectweb.asm.w.Y1) | (i13 & 7168) | (57344 & i13) | (3670016 & i24) | (29360128 & i24) | ((i13 << 9) & androidx.media3.common.z.J), (i23 & 14) | ((i19 << 3) & org.objectweb.asm.w.Y1), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            y1Var3 = y1Var4;
                            g8Var3 = g8Var4;
                            z14 = z15;
                            y2Var2 = y2Var3;
                            z13 = z16;
                            f5Var2 = f5VarE;
                            nVar3 = nVar4;
                            eVar2 = eVar3;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            eVar2 = eVar;
                            z13 = z11;
                            g0Var3 = g0Var2;
                            y1Var3 = y1Var2;
                            g8Var3 = g8Var2;
                            z14 = z12;
                            nVar3 = nVar2;
                            y2Var2 = y2Var;
                            f5Var2 = f5Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.grid.n
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return p.i(bVar, g0Var3, y1Var3, g8Var3, z14, eVar2, nVar3, y2Var2, z13, f5Var2, function1, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 1572864;
                    i17 = 196608;
                    nVar2 = nVar;
                    if ((i10 & 12582912) == 0) {
                    }
                    i18 = i12 & 256;
                    if (i18 != 0) {
                    }
                    if ((i10 & 805306368) == 0) {
                    }
                    if ((i11 & 6) == 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 3) == 2) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z12 = z10;
                if ((i10 & n.c.f61245m) == 0) {
                }
                i16 = i12 & 64;
                if (i16 != 0) {
                }
                i17 = 196608;
                nVar2 = nVar;
                if ((i10 & 12582912) == 0) {
                }
                i18 = i12 & 256;
                if (i18 != 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                if ((i11 & 6) == 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 3) == 2) ? false : true, i13 & 1)) {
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
            if ((i10 & n.c.f61245m) == 0) {
            }
            i16 = i12 & 64;
            if (i16 != 0) {
            }
            i17 = 196608;
            nVar2 = nVar;
            if ((i10 & 12582912) == 0) {
            }
            i18 = i12 & 256;
            if (i18 != 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            if ((i11 & 6) == 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 3) == 2) ? false : true, i13 & 1)) {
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
        if ((i10 & n.c.f61245m) == 0) {
        }
        i16 = i12 & 64;
        if (i16 != 0) {
        }
        i17 = 196608;
        nVar2 = nVar;
        if ((i10 & 12582912) == 0) {
        }
        i18 = i12 & 256;
        if (i18 != 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        if ((i11 & 6) == 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 3) == 2) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ee  */
    @androidx.compose.runtime.internal.k0(endOffset = 9420, key = 2123608858, startOffset = 8399)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final androidx.compose.foundation.lazy.grid.b bVar, androidx.compose.ui.g0 g0Var, y1 y1Var, g8 g8Var, boolean z10, t.e eVar, t.n nVar, y2 y2Var, boolean z11, final Function1 function1, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        y1 y1VarJ;
        int i13;
        g8 g8Var2;
        int i14;
        boolean z12;
        t.e eVar2;
        int i15;
        t.n nVar2;
        int i16;
        int i17;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final y2 y2Var2;
        final y1 y1Var2;
        final g8 g8Var3;
        final boolean z13;
        final t.e eVar3;
        final t.n nVar3;
        final boolean z14;
        o7 o7VarC0;
        t.e eVarW;
        y2 y2VarA;
        boolean z15;
        androidx.compose.ui.g0 g0Var3;
        y1 y1Var3;
        g8 g8Var4;
        t.e eVar4;
        t.n nVar4;
        boolean z16;
        y2 y2Var3;
        int i18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2123608858);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(bVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i10 & i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    y1VarJ = y1Var;
                    int i20 = h0VarA0.M(y1VarJ) ? 256 : 128;
                    i12 |= i20;
                } else {
                    y1VarJ = y1Var;
                }
                i12 |= i20;
            } else {
                y1VarJ = y1Var;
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
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            eVar2 = eVar;
                            int i21 = h0VarA0.M(eVar2) ? 131072 : 65536;
                            i12 |= i21;
                        } else {
                            eVar2 = eVar;
                        }
                        i12 |= i21;
                    } else {
                        eVar2 = eVar;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else {
                        if ((1572864 & i10) == 0) {
                            nVar2 = nVar;
                            i12 |= h0VarA0.M(nVar2) ? 1048576 : 524288;
                        }
                        if ((i10 & 12582912) == 0) {
                            i12 |= ((i11 & 128) == 0 && h0VarA0.M(y2Var)) ? 8388608 : 4194304;
                        }
                        i16 = i11 & 256;
                        if (i16 == 0) {
                            if ((i10 & 100663296) == 0) {
                                i17 = i16;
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
                                y1Var2 = y1VarJ;
                                g8Var3 = g8Var2;
                                z13 = z12;
                                eVar3 = eVar2;
                                nVar3 = nVar2;
                                z14 = z11;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var4 = i19 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                    if ((i11 & 4) != 0) {
                                        y1VarJ = f2.j(0, 0, h0VarA0, 0, 3);
                                        i12 &= -897;
                                    }
                                    g8 g8VarF = i13 != 0 ? d8.f(0) : g8Var2;
                                    if (i14 != 0) {
                                        z12 = false;
                                    }
                                    if ((i11 & 32) != 0) {
                                        androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                                        eVarW = !z12 ? tVar.w() : tVar.o();
                                        i12 &= -458753;
                                    } else {
                                        eVarW = eVar2;
                                    }
                                    t.n nVarY = i15 != 0 ? androidx.compose.foundation.layout.t.f10416a.y() : nVar2;
                                    if ((i11 & 128) != 0) {
                                        y2VarA = q4.f8984a.a(h0VarA0, 6);
                                        i12 &= -29360129;
                                    } else {
                                        y2VarA = y2Var;
                                    }
                                    if (i17 != 0) {
                                        g0Var3 = g0Var4;
                                        y1Var3 = y1VarJ;
                                        g8Var4 = g8VarF;
                                        nVar4 = nVarY;
                                        z16 = z12;
                                        y2Var3 = y2VarA;
                                        z15 = true;
                                        i18 = 2123608858;
                                        eVar4 = eVarW;
                                    } else {
                                        z15 = z11;
                                        g0Var3 = g0Var4;
                                        y1Var3 = y1VarJ;
                                        g8Var4 = g8VarF;
                                        eVar4 = eVarW;
                                        nVar4 = nVarY;
                                        z16 = z12;
                                        y2Var3 = y2VarA;
                                        i18 = 2123608858;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 4) != 0) {
                                        i12 &= -897;
                                    }
                                    if ((i11 & 32) != 0) {
                                        i12 &= -458753;
                                    }
                                    if ((i11 & 128) != 0) {
                                        i12 &= -29360129;
                                    }
                                    g0Var3 = g0Var;
                                    y2Var3 = y2Var;
                                    z15 = z11;
                                    g8Var4 = g8Var2;
                                    z16 = z12;
                                    eVar4 = eVar2;
                                    nVar4 = nVar2;
                                    i18 = 2123608858;
                                    y1Var3 = y1VarJ;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(i18, i12, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:199)");
                                }
                                h0Var2 = h0VarA0;
                                g(bVar, g0Var3, y1Var3, g8Var4, z16, eVar4, nVar4, y2Var3, z15, androidx.compose.foundation.i5.e(h0VarA0, 0), function1, h0Var2, i12 & 268435454, (i12 >> 27) & 14, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var2 = g0Var3;
                                y1Var2 = y1Var3;
                                g8Var3 = g8Var4;
                                z13 = z16;
                                eVar3 = eVar4;
                                nVar3 = nVar4;
                                y2Var2 = y2Var3;
                                z14 = z15;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.grid.o
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return p.j(bVar, g0Var2, y1Var2, g8Var3, z13, eVar3, nVar3, y2Var2, z14, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 100663296;
                        i17 = i16;
                        if ((i10 & 805306368) == 0) {
                        }
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    nVar2 = nVar;
                    if ((i10 & 12582912) == 0) {
                    }
                    i16 = i11 & 256;
                    if (i16 == 0) {
                    }
                    i17 = i16;
                    if ((i10 & 805306368) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                z12 = z10;
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                nVar2 = nVar;
                if ((i10 & 12582912) == 0) {
                }
                i16 = i11 & 256;
                if (i16 == 0) {
                }
                i17 = i16;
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
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            nVar2 = nVar;
            if ((i10 & 12582912) == 0) {
            }
            i16 = i11 & 256;
            if (i16 == 0) {
            }
            i17 = i16;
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
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        nVar2 = nVar;
        if ((i10 & 12582912) == 0) {
        }
        i16 = i11 & 256;
        if (i16 == 0) {
        }
        i17 = i16;
        if ((i10 & 805306368) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.foundation.lazy.grid.b bVar, androidx.compose.ui.g0 g0Var, y1 y1Var, g8 g8Var, boolean z10, t.e eVar, t.n nVar, y2 y2Var, boolean z11, f5 f5Var, Function1 function1, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        g(bVar, g0Var, y1Var, g8Var, z10, eVar, nVar, y2Var, z11, f5Var, function1, h0Var, n6.a(i10 | 1), n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.foundation.lazy.grid.b bVar, androidx.compose.ui.g0 g0Var, y1 y1Var, g8 g8Var, boolean z10, t.e eVar, t.n nVar, y2 y2Var, boolean z11, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(bVar, g0Var, y1Var, g8Var, z10, eVar, nVar, y2Var, z11, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010b  */
    @androidx.compose.runtime.internal.k0(endOffset = 4336, key = -2072102870, startOffset = 3182)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.l final androidx.compose.foundation.lazy.grid.b bVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m y1 y1Var, @qd.m g8 g8Var, boolean z10, @qd.m t.n nVar, @qd.m t.e eVar, @qd.m y2 y2Var, boolean z11, @qd.m f5 f5Var, @qd.l final Function1<? super g1, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        y1 y1Var2;
        int i14;
        g8 g8Var2;
        int i15;
        boolean z12;
        int i16;
        int i17;
        t.e eVar2;
        int i18;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final t.n nVar2;
        final boolean z13;
        final androidx.compose.ui.g0 g0Var3;
        final y1 y1Var3;
        final g8 g8Var3;
        final boolean z14;
        final t.e eVar3;
        final y2 y2Var2;
        final f5 f5Var2;
        o7 o7VarC0;
        y1 y1VarJ;
        t.n nVarY;
        t.e eVarW;
        y2 y2VarA;
        f5 f5VarE;
        androidx.compose.ui.g0 g0Var4;
        y1 y1Var4;
        g8 g8Var4;
        t.n nVar3;
        y2 y2Var3;
        boolean z15;
        boolean z16;
        int i20;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2072102870);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(bVar) ? 4 : 2) | i10;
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
                    y1Var2 = y1Var;
                    int i22 = h0VarA0.M(y1Var2) ? 256 : 128;
                    i13 |= i22;
                } else {
                    y1Var2 = y1Var;
                }
                i13 |= i22;
            } else {
                y1Var2 = y1Var;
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
                    if ((i10 & n.c.f61245m) == 0) {
                        i13 |= ((i12 & 32) == 0 && h0VarA0.M(nVar)) ? 131072 : 65536;
                    }
                    i16 = i12 & 64;
                    if (i16 != 0) {
                        if ((i10 & 1572864) == 0) {
                            i17 = 196608;
                            eVar2 = eVar;
                            i13 |= h0VarA0.M(eVar2) ? 1048576 : 524288;
                        }
                        if ((i10 & 12582912) == 0) {
                            i13 |= ((i12 & 128) == 0 && h0VarA0.M(y2Var)) ? 8388608 : 4194304;
                        }
                        i18 = i12 & 256;
                        if (i18 != 0) {
                            i13 |= 100663296;
                        } else if ((i10 & 100663296) == 0) {
                            i13 |= h0VarA0.P(z11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i10 & 805306368) == 0) {
                            i13 |= ((i12 & 512) == 0 && h0VarA0.M(f5Var)) ? 536870912 : 268435456;
                        }
                        if ((i11 & 6) == 0) {
                            i19 = i11 | (h0VarA0.t0(function1) ? 4 : 2);
                        } else {
                            i19 = i11;
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 3) == 2) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i21 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if ((i12 & 4) != 0) {
                                    y1VarJ = f2.j(0, 0, h0VarA0, 0, 3);
                                    i13 &= -897;
                                } else {
                                    y1VarJ = y1Var2;
                                }
                                g8 g8VarF = i14 != 0 ? d8.f(0) : g8Var2;
                                if (i15 != 0) {
                                    z12 = false;
                                }
                                if ((i12 & 32) != 0) {
                                    androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                                    nVarY = !z12 ? tVar.y() : tVar.k();
                                    i13 &= -458753;
                                } else {
                                    nVarY = nVar;
                                }
                                eVarW = i16 != 0 ? androidx.compose.foundation.layout.t.f10416a.w() : eVar2;
                                if ((i12 & 128) != 0) {
                                    y2VarA = q4.f8984a.a(h0VarA0, 6);
                                    i13 &= -29360129;
                                } else {
                                    y2VarA = y2Var;
                                }
                                boolean z17 = i18 == 0 ? z11 : true;
                                if ((i12 & 512) != 0) {
                                    i13 &= -1879048193;
                                    g0Var4 = g0Var5;
                                    f5VarE = androidx.compose.foundation.i5.e(h0VarA0, 0);
                                } else {
                                    f5VarE = f5Var;
                                    g0Var4 = g0Var5;
                                }
                                y1Var4 = y1VarJ;
                                g8Var4 = g8VarF;
                                nVar3 = nVarY;
                                y2Var3 = y2VarA;
                                z15 = z12;
                                z16 = z17;
                                i20 = -2072102870;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 32) != 0) {
                                    i13 &= -458753;
                                }
                                if ((i12 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                if ((i12 & 512) != 0) {
                                    i13 &= -1879048193;
                                }
                                nVar3 = nVar;
                                y2Var3 = y2Var;
                                z16 = z11;
                                f5VarE = f5Var;
                                y1Var4 = y1Var2;
                                g8Var4 = g8Var2;
                                z15 = z12;
                                eVarW = eVar2;
                                i20 = -2072102870;
                                g0Var4 = g0Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i20, i13, i19, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:79)");
                            }
                            int i23 = i13 >> 3;
                            h0Var2 = h0VarA0;
                            t.e eVar4 = eVarW;
                            n0.b(g0Var4, y1Var4, y(bVar, eVarW, h0VarA0, (i13 & 14) | ((i13 >> 15) & org.objectweb.asm.w.Y1)), g8Var4, z15, true, y2Var3, z16, f5VarE, nVar3, eVar4, function1, h0Var2, (i23 & 234881024) | (i23 & 14) | i17 | (i23 & org.objectweb.asm.w.Y1) | (i13 & 7168) | (57344 & i13) | (3670016 & i23) | (29360128 & i23) | ((i13 << 12) & androidx.media3.common.z.J), ((i13 >> 18) & 14) | ((i19 << 3) & org.objectweb.asm.w.Y1), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            y1Var3 = y1Var4;
                            g8Var3 = g8Var4;
                            z14 = z15;
                            y2Var2 = y2Var3;
                            z13 = z16;
                            f5Var2 = f5VarE;
                            nVar2 = nVar3;
                            eVar3 = eVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            nVar2 = nVar;
                            z13 = z11;
                            g0Var3 = g0Var2;
                            y1Var3 = y1Var2;
                            g8Var3 = g8Var2;
                            z14 = z12;
                            eVar3 = eVar2;
                            y2Var2 = y2Var;
                            f5Var2 = f5Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.grid.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return p.m(bVar, g0Var3, y1Var3, g8Var3, z14, nVar2, eVar3, y2Var2, z13, f5Var2, function1, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 1572864;
                    i17 = 196608;
                    eVar2 = eVar;
                    if ((i10 & 12582912) == 0) {
                    }
                    i18 = i12 & 256;
                    if (i18 != 0) {
                    }
                    if ((i10 & 805306368) == 0) {
                    }
                    if ((i11 & 6) == 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 3) == 2) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z12 = z10;
                if ((i10 & n.c.f61245m) == 0) {
                }
                i16 = i12 & 64;
                if (i16 != 0) {
                }
                i17 = 196608;
                eVar2 = eVar;
                if ((i10 & 12582912) == 0) {
                }
                i18 = i12 & 256;
                if (i18 != 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                if ((i11 & 6) == 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 3) == 2) ? false : true, i13 & 1)) {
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
            if ((i10 & n.c.f61245m) == 0) {
            }
            i16 = i12 & 64;
            if (i16 != 0) {
            }
            i17 = 196608;
            eVar2 = eVar;
            if ((i10 & 12582912) == 0) {
            }
            i18 = i12 & 256;
            if (i18 != 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            if ((i11 & 6) == 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 3) == 2) ? false : true, i13 & 1)) {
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
        if ((i10 & n.c.f61245m) == 0) {
        }
        i16 = i12 & 64;
        if (i16 != 0) {
        }
        i17 = 196608;
        eVar2 = eVar;
        if ((i10 & 12582912) == 0) {
        }
        i18 = i12 & 256;
        if (i18 != 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        if ((i11 & 6) == 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i19 & 3) == 2) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ee  */
    @androidx.compose.runtime.internal.k0(endOffset = 5459, key = 1485410512, startOffset = 4430)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(final androidx.compose.foundation.lazy.grid.b bVar, androidx.compose.ui.g0 g0Var, y1 y1Var, g8 g8Var, boolean z10, t.n nVar, t.e eVar, y2 y2Var, boolean z11, final Function1 function1, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        y1 y1VarJ;
        int i13;
        g8 g8Var2;
        int i14;
        boolean z12;
        t.n nVar2;
        int i15;
        t.e eVar2;
        int i16;
        int i17;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final y2 y2Var2;
        final y1 y1Var2;
        final g8 g8Var3;
        final boolean z13;
        final t.n nVar3;
        final t.e eVar3;
        final boolean z14;
        o7 o7VarC0;
        t.n nVarY;
        y2 y2VarA;
        boolean z15;
        androidx.compose.ui.g0 g0Var3;
        y1 y1Var3;
        g8 g8Var4;
        t.n nVar4;
        t.e eVar4;
        boolean z16;
        y2 y2Var3;
        int i18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1485410512);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(bVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i10 & i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    y1VarJ = y1Var;
                    int i20 = h0VarA0.M(y1VarJ) ? 256 : 128;
                    i12 |= i20;
                } else {
                    y1VarJ = y1Var;
                }
                i12 |= i20;
            } else {
                y1VarJ = y1Var;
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
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            nVar2 = nVar;
                            int i21 = h0VarA0.M(nVar2) ? 131072 : 65536;
                            i12 |= i21;
                        } else {
                            nVar2 = nVar;
                        }
                        i12 |= i21;
                    } else {
                        nVar2 = nVar;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else {
                        if ((1572864 & i10) == 0) {
                            eVar2 = eVar;
                            i12 |= h0VarA0.M(eVar2) ? 1048576 : 524288;
                        }
                        if ((i10 & 12582912) == 0) {
                            i12 |= ((i11 & 128) == 0 && h0VarA0.M(y2Var)) ? 8388608 : 4194304;
                        }
                        i16 = i11 & 256;
                        if (i16 == 0) {
                            if ((i10 & 100663296) == 0) {
                                i17 = i16;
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
                                y1Var2 = y1VarJ;
                                g8Var3 = g8Var2;
                                z13 = z12;
                                nVar3 = nVar2;
                                eVar3 = eVar2;
                                z14 = z11;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var4 = i19 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                    if ((i11 & 4) != 0) {
                                        y1VarJ = f2.j(0, 0, h0VarA0, 0, 3);
                                        i12 &= -897;
                                    }
                                    g8 g8VarF = i13 != 0 ? d8.f(0) : g8Var2;
                                    if (i14 != 0) {
                                        z12 = false;
                                    }
                                    if ((i11 & 32) != 0) {
                                        androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                                        nVarY = !z12 ? tVar.y() : tVar.k();
                                        i12 &= -458753;
                                    } else {
                                        nVarY = nVar2;
                                    }
                                    t.e eVarW = i15 != 0 ? androidx.compose.foundation.layout.t.f10416a.w() : eVar2;
                                    if ((i11 & 128) != 0) {
                                        y2VarA = q4.f8984a.a(h0VarA0, 6);
                                        i12 &= -29360129;
                                    } else {
                                        y2VarA = y2Var;
                                    }
                                    if (i17 != 0) {
                                        g0Var3 = g0Var4;
                                        y1Var3 = y1VarJ;
                                        g8Var4 = g8VarF;
                                        eVar4 = eVarW;
                                        z16 = z12;
                                        y2Var3 = y2VarA;
                                        z15 = true;
                                        i18 = 1485410512;
                                        nVar4 = nVarY;
                                    } else {
                                        z15 = z11;
                                        g0Var3 = g0Var4;
                                        y1Var3 = y1VarJ;
                                        g8Var4 = g8VarF;
                                        nVar4 = nVarY;
                                        eVar4 = eVarW;
                                        z16 = z12;
                                        y2Var3 = y2VarA;
                                        i18 = 1485410512;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 4) != 0) {
                                        i12 &= -897;
                                    }
                                    if ((i11 & 32) != 0) {
                                        i12 &= -458753;
                                    }
                                    if ((i11 & 128) != 0) {
                                        i12 &= -29360129;
                                    }
                                    g0Var3 = g0Var;
                                    y2Var3 = y2Var;
                                    z15 = z11;
                                    g8Var4 = g8Var2;
                                    z16 = z12;
                                    nVar4 = nVar2;
                                    eVar4 = eVar2;
                                    i18 = 1485410512;
                                    y1Var3 = y1VarJ;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(i18, i12, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:110)");
                                }
                                h0Var2 = h0VarA0;
                                k(bVar, g0Var3, y1Var3, g8Var4, z16, nVar4, eVar4, y2Var3, z15, androidx.compose.foundation.i5.e(h0VarA0, 0), function1, h0Var2, i12 & 268435454, (i12 >> 27) & 14, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var2 = g0Var3;
                                y1Var2 = y1Var3;
                                g8Var3 = g8Var4;
                                z13 = z16;
                                nVar3 = nVar4;
                                eVar3 = eVar4;
                                y2Var2 = y2Var3;
                                z14 = z15;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.grid.k
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return p.n(bVar, g0Var2, y1Var2, g8Var3, z13, nVar3, eVar3, y2Var2, z14, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 100663296;
                        i17 = i16;
                        if ((i10 & 805306368) == 0) {
                        }
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    eVar2 = eVar;
                    if ((i10 & 12582912) == 0) {
                    }
                    i16 = i11 & 256;
                    if (i16 == 0) {
                    }
                    i17 = i16;
                    if ((i10 & 805306368) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                z12 = z10;
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                eVar2 = eVar;
                if ((i10 & 12582912) == 0) {
                }
                i16 = i11 & 256;
                if (i16 == 0) {
                }
                i17 = i16;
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
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            eVar2 = eVar;
            if ((i10 & 12582912) == 0) {
            }
            i16 = i11 & 256;
            if (i16 == 0) {
            }
            i17 = i16;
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
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        eVar2 = eVar;
        if ((i10 & 12582912) == 0) {
        }
        i16 = i11 & 256;
        if (i16 == 0) {
        }
        i17 = i16;
        if ((i10 & 805306368) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.foundation.lazy.grid.b bVar, androidx.compose.ui.g0 g0Var, y1 y1Var, g8 g8Var, boolean z10, t.n nVar, t.e eVar, y2 y2Var, boolean z11, f5 f5Var, Function1 function1, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        k(bVar, g0Var, y1Var, g8Var, z10, nVar, eVar, y2Var, z11, f5Var, function1, h0Var, n6.a(i10 | 1), n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(androidx.compose.foundation.lazy.grid.b bVar, androidx.compose.ui.g0 g0Var, y1 y1Var, g8 g8Var, boolean z10, t.n nVar, t.e eVar, y2 y2Var, boolean z11, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        l(bVar, g0Var, y1Var, g8Var, z10, nVar, eVar, y2Var, z11, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> p(int i10, int i11, int i12) {
        int i13 = i10 - ((i11 - 1) * i12);
        int i14 = i13 / i11;
        int i15 = i13 % i11;
        ArrayList arrayList = new ArrayList(i11);
        int i16 = 0;
        while (i16 < i11) {
            arrayList.add(Integer.valueOf((i16 < i15 ? 1 : 0) + i14));
            i16++;
        }
        return arrayList;
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void q(@qd.l g1 g1Var, @qd.l List<? extends T> list, @qd.m Function1<? super T, ? extends Object> function1, @qd.m Function2<? super i0, ? super T, androidx.compose.foundation.lazy.grid.c> function2, @qd.l Function1<? super T, ? extends Object> function12, @qd.l Function4<? super g0, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        g1Var.m(list.size(), function1 != null ? new c(function1, list) : null, function2 != null ? new d(function2, list) : null, new e(function12, list), new androidx.compose.runtime.internal.z(-1117249557, true, new f(function4, list)));
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void r(@qd.l g1 g1Var, @qd.l T[] tArr, @qd.m Function1<? super T, ? extends Object> function1, @qd.m Function2<? super i0, ? super T, androidx.compose.foundation.lazy.grid.c> function2, @qd.l Function1<? super T, ? extends Object> function12, @qd.l Function4<? super g0, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        g1Var.m(tArr.length, function1 != null ? new h(function1, tArr) : null, function2 != null ? new i(function2, tArr) : null, new j(function12, tArr), new androidx.compose.runtime.internal.z(1179065086, true, new a(function4, tArr)));
    }

    public static void s(g1 g1Var, List list, Function1 function1, Function2 function2, Function1 function12, Function4 function4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            function2 = null;
        }
        if ((i10 & 8) != 0) {
            function12 = b.f11043a;
        }
        g1Var.m(list.size(), function1 != null ? new c(function1, list) : null, function2 != null ? new d(function2, list) : null, new e(function12, list), new androidx.compose.runtime.internal.z(-1117249557, true, new f(function4, list)));
    }

    public static void t(g1 g1Var, Object[] objArr, Function1 function1, Function2 function2, Function1 function12, Function4 function4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            function2 = null;
        }
        if ((i10 & 8) != 0) {
            function12 = g.f11052a;
        }
        g1Var.m(objArr.length, function1 != null ? new h(function1, objArr) : null, function2 != null ? new i(function2, objArr) : null, new j(function12, objArr), new androidx.compose.runtime.internal.z(1179065086, true, new a(function4, objArr)));
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void u(@qd.l g1 g1Var, @qd.l List<? extends T> list, @qd.m Function2<? super Integer, ? super T, ? extends Object> function2, @qd.m Function3<? super i0, ? super Integer, ? super T, androidx.compose.foundation.lazy.grid.c> function3, @qd.l Function2<? super Integer, ? super T, ? extends Object> function22, @qd.l Function5<? super g0, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5) {
        g1Var.m(list.size(), function2 != null ? new m(function2, list) : null, function3 != null ? new n(function3, list) : null, new o(function22, list), new androidx.compose.runtime.internal.z(-1942245546, true, new C0079p(function5, list)));
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void v(@qd.l g1 g1Var, @qd.l T[] tArr, @qd.m Function2<? super Integer, ? super T, ? extends Object> function2, @qd.m Function3<? super i0, ? super Integer, ? super T, androidx.compose.foundation.lazy.grid.c> function3, @qd.l Function2<? super Integer, ? super T, ? extends Object> function22, @qd.l Function5<? super g0, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5) {
        g1Var.m(tArr.length, function2 != null ? new r(function2, tArr) : null, function3 != null ? new s(function3, tArr) : null, new t(function22, tArr), new androidx.compose.runtime.internal.z(49283819, true, new k(function5, tArr)));
    }

    public static void w(g1 g1Var, List list, Function2 function2, Function3 function3, Function2 function22, Function5 function5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        if ((i10 & 4) != 0) {
            function3 = null;
        }
        if ((i10 & 8) != 0) {
            function22 = l.f11061a;
        }
        g1Var.m(list.size(), function2 != null ? new m(function2, list) : null, function3 != null ? new n(function3, list) : null, new o(function22, list), new androidx.compose.runtime.internal.z(-1942245546, true, new C0079p(function5, list)));
    }

    public static void x(g1 g1Var, Object[] objArr, Function2 function2, Function3 function3, Function2 function22, Function5 function5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        if ((i10 & 4) != 0) {
            function3 = null;
        }
        if ((i10 & 8) != 0) {
            function22 = q.f11070a;
        }
        g1Var.m(objArr.length, function2 != null ? new r(function2, objArr) : null, function3 != null ? new s(function3, objArr) : null, new t(function22, objArr), new androidx.compose.runtime.internal.z(49283819, true, new k(function5, objArr)));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10448, key = -76500289, startOffset = 9487)
    @androidx.compose.runtime.q
    private static final m1 y(final androidx.compose.foundation.lazy.grid.b bVar, final t.e eVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-76500289, i10, -1, "androidx.compose.foundation.lazy.grid.rememberColumnWidthSums (LazyGridDsl.kt:221)");
        }
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(bVar)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(eVar)) || (i10 & 48) == 32);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new androidx.compose.foundation.lazy.grid.d(new Function2() { // from class: androidx.compose.foundation.lazy.grid.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return p.z(bVar, eVar, (androidx.compose.ui.unit.e) obj, (androidx.compose.ui.unit.c) obj2);
                }
            });
            h0Var.h0(objR0);
        }
        m1 m1Var = (m1) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return m1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 z(androidx.compose.foundation.lazy.grid.b bVar, t.e eVar, androidx.compose.ui.unit.e eVar2, androidx.compose.ui.unit.c cVar) {
        if (androidx.compose.ui.unit.c.p(cVar.x()) == Integer.MAX_VALUE) {
            androidx.compose.foundation.internal.g.g("LazyVerticalGrid's width should be bound by parent.");
        }
        int iP = androidx.compose.ui.unit.c.p(cVar.x());
        int[] iArrZ5 = CollectionsKt.Z5(bVar.a(eVar2, iP, eVar2.f8(eVar.a())));
        int[] iArr = new int[iArrZ5.length];
        eVar.c(eVar2, iP, iArrZ5, androidx.compose.ui.unit.x.Ltr, iArr);
        return new l1(iArrZ5, iArr);
    }
}