package androidx.compose.material;

import androidx.compose.animation.core.n3;
import androidx.compose.material.en;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Tab.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0087\u0001\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\b2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u007f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\b2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\b2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aw\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u001c\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0014¢\u0006\u0002\b\b¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a:\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\bH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a9\u0010\u001e\u001a\u00020\u00032\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\b2\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010%\u001a\u00020\u0003*\u00020 2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&\u001aK\u0010.\u001a\u00020\u0003*\u00020 2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020#H\u0002¢\u0006\u0004\b.\u0010/\"\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010%\"\u0014\u00104\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010%\"\u0014\u00107\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106\"\u0014\u00109\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00106\"\u0014\u0010;\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u00106\"\u0014\u0010=\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010%\"\u0014\u0010?\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010%\"\u0014\u0010A\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010%\"\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D\"\u0014\u0010G\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010%¨\u0006I²\u0006\f\u0010H\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/g0;", "modifier", "enabled", "Landroidx/compose/runtime/q;", "text", "icon", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/ui/graphics/h2;", "selectedContentColor", "unselectedContentColor", "n", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;JJLandroidx/compose/runtime/h0;II)V", "k", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;JJLandroidx/compose/runtime/h0;II)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "Lkotlin/ExtensionFunctionType;", "content", "o", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "activeColor", "inactiveColor", "r", "(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "p", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/t2;", "textOrIconPlaceable", "", "tabHeight", "F", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;I)V", "Landroidx/compose/ui/unit/e;", "density", "textPlaceable", "iconPlaceable", "tabWidth", "firstBaseline", "lastBaseline", "E", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IIII)V", "Landroidx/compose/ui/unit/i;", "a", "SmallTabHeight", "b", "LargeTabHeight", "c", "I", "TabFadeInAnimationDuration", "d", "TabFadeInAnimationDelay", "e", "TabFadeOutAnimationDuration", "f", "HorizontalTextPadding", "g", "SingleLineTextBaselineWithIcon", "h", "DoubleLineTextBaselineWithIcon", "Landroidx/compose/ui/unit/a0;", "i", "J", "IconDistanceFromBaseline", "j", "TextDistanceFromLeadingIcon", "color", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,427:1\n75#2:428\n75#2:429\n75#2:430\n67#3:431\n65#3,5:432\n71#3:443\n1247#4,6:437\n1047#4,6:451\n1832#5,7:444\n79#6:457\n77#6,8:458\n86#6,3:475\n89#6,2:484\n79#6,6:497\n86#6,3:512\n89#6,2:521\n93#6:526\n79#6,6:538\n86#6,3:553\n89#6,2:562\n93#6:567\n93#6:571\n79#6,6:579\n86#6,3:594\n89#6,2:603\n93#6:608\n79#6,6:616\n86#6,3:631\n89#6,2:640\n93#6:645\n347#7,9:466\n356#7:486\n347#7,9:503\n356#7,3:523\n347#7,9:544\n356#7,3:564\n357#7,2:569\n347#7,9:585\n356#7,3:605\n347#7,9:622\n356#7,3:642\n4206#8,6:478\n4206#8,6:515\n4206#8,6:556\n4206#8,6:597\n4206#8,6:634\n70#9:487\n67#9,9:488\n77#9:527\n70#9:528\n67#9,9:529\n77#9:568\n1#10:572\n99#11,6:573\n106#11:609\n87#12,6:610\n94#12:646\n85#13:647\n113#14:648\n113#14:649\n113#14:650\n113#14:651\n113#14:652\n113#14:653\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt\n*L\n96#1:428\n158#1:429\n227#1:430\n270#1:431\n270#1:432,5\n270#1:443\n270#1:437,6\n306#1:451,6\n270#1:444,7\n299#1:457\n299#1:458,8\n299#1:475,3\n299#1:484,2\n301#1:497,6\n301#1:512,3\n301#1:521,2\n301#1:526\n304#1:538,6\n304#1:553,3\n304#1:562,2\n304#1:567\n299#1:571\n167#1:579,6\n167#1:594,3\n167#1:603,2\n167#1:608\n237#1:616,6\n237#1:631,3\n237#1:640,2\n237#1:645\n299#1:466,9\n299#1:486\n301#1:503,9\n301#1:523,3\n304#1:544,9\n304#1:564,3\n299#1:569,2\n167#1:585,9\n167#1:605,3\n237#1:622,9\n237#1:642,3\n299#1:478,6\n301#1:515,6\n304#1:556,6\n167#1:597,6\n237#1:634,6\n301#1:487\n301#1:488,9\n301#1:527\n304#1:528\n304#1:529,9\n304#1:568\n167#1:573,6\n167#1:609\n237#1:610,6\n237#1:646\n270#1:647\n406#1:648\n407#1:649\n415#1:650\n419#1:651\n422#1:652\n426#1:653\n*E\n"})
public final class en {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f16969c = 150;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f16970d = 100;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f16971e = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f16967a = 48;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16968b = 72;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f16972f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f16973g = 14;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f16974h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f16975i = androidx.compose.ui.unit.b0.m(20);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f16976j = 8;

    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$TabBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,427:1\n563#2,2:428\n34#2,6:430\n565#2:436\n563#2,2:438\n34#2,6:440\n565#2:446\n1#3:437\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$TabBaselineLayout$2$1\n*L\n310#1:428,2\n310#1:430,6\n310#1:436\n320#1:438,2\n320#1:440,6\n320#1:446\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f16977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f16978b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f16977a = function2;
            this.f16978b = function22;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.h1 h1Var, int i10, int i11, Integer num, Integer num2, t2.a aVar) {
            if (t2Var != null && t2Var2 != null) {
                Intrinsics.m(num);
                int iIntValue = num.intValue();
                Intrinsics.m(num2);
                en.E(aVar, h1Var, t2Var, t2Var2, i10, i11, iIntValue, num2.intValue());
            } else if (t2Var != null) {
                en.F(aVar, t2Var, i11);
            } else if (t2Var2 != null) {
                en.F(aVar, t2Var2, i11);
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(final androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            androidx.compose.ui.layout.t2 t2VarZ0;
            androidx.compose.ui.layout.t2 t2VarZ02;
            if (this.f16977a != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    androidx.compose.ui.layout.e1 e1Var = list.get(i10);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "text")) {
                        t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null));
                    }
                }
                throw s2.a("Collection contains no element matching the predicate.");
            }
            t2VarZ0 = null;
            if (this.f16978b != null) {
                int size2 = list.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    androidx.compose.ui.layout.e1 e1Var2 = list.get(i11);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "icon")) {
                        t2VarZ02 = e1Var2.Z0(j10);
                    }
                }
                throw s2.a("Collection contains no element matching the predicate.");
            }
            t2VarZ02 = null;
            final int iMax = Math.max(t2VarZ0 != null ? t2VarZ0.w1() : 0, t2VarZ02 != null ? t2VarZ02.w1() : 0);
            final int iF8 = h1Var.f8((t2VarZ0 == null || t2VarZ02 == null) ? en.f16967a : en.f16968b);
            final Integer numValueOf = t2VarZ0 != null ? Integer.valueOf(t2VarZ0.L(androidx.compose.ui.layout.b.a())) : null;
            final Integer numValueOf2 = t2VarZ0 != null ? Integer.valueOf(t2VarZ0.L(androidx.compose.ui.layout.b.b())) : null;
            final androidx.compose.ui.layout.t2 t2Var = t2VarZ02;
            final androidx.compose.ui.layout.t2 t2Var2 = t2VarZ0;
            return androidx.compose.ui.layout.h1.h8(h1Var, iMax, iF8, null, new Function1() { // from class: androidx.compose.material.dn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return en.a.g(t2Var2, t2Var, h1Var, iMax, iF8, numValueOf, numValueOf2, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(t2.a aVar, androidx.compose.ui.unit.e eVar, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, int i10, int i11, int i12, int i13) {
        int iF8 = eVar.f8(kn.f17952a.j()) + eVar.f8(i12 == i13 ? f16973g : f16974h);
        int iHa = (eVar.Ha(f16975i) + t2Var2.t1()) - i12;
        int i14 = (i11 - i13) - iF8;
        t2.a.e0(aVar, t2Var, o3.a(t2Var, i10, 2), i14, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var2, o3.a(t2Var2, i10, 2), i14 - iHa, 0.0f, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(t2.a aVar, androidx.compose.ui.layout.t2 t2Var, int i10) {
        t2.a.e0(aVar, t2Var, 0, p3.a(t2Var, i10, 2), 0.0f, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fd  */
    @androidx.compose.runtime.internal.k0(endOffset = 8198, key = -524682663, startOffset = 6493)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, long j10, long j11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final long j12;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final androidx.compose.foundation.interaction.j jVar3;
        final long j13;
        androidx.compose.runtime.o7 o7VarC0;
        long jM;
        long j14;
        long jW;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-524682663);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            function23 = function22;
            i12 |= h0VarA0.t0(function23) ? 2048 : 1024;
        } else {
            function23 = function22;
        }
        int i16 = i11 & 16;
        if (i16 != 0) {
            i12 |= 24576;
        } else {
            if ((i10 & 24576) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
            }
            i13 = i11 & 32;
            if (i13 == 0) {
                i12 |= n.c.f61245m;
            } else {
                if ((196608 & i10) == 0) {
                    z12 = z11;
                    i12 |= h0VarA0.P(z12) ? 131072 : 65536;
                }
                i14 = i11 & 64;
                if (i14 == 0) {
                    if ((1572864 & i10) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 1048576 : 524288;
                    }
                    if ((12582912 & i10) != 0) {
                        i15 = i12 | (((i11 & 128) == 0 && h0VarA0.U(j10)) ? 8388608 : 4194304);
                    } else {
                        i15 = i12;
                    }
                    if ((i10 & 100663296) == 0) {
                        i15 |= ((i11 & 256) == 0 && h0VarA0.U(j11)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if (h0VarA0.r((38347923 & i15) == 38347922, i15 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        j12 = j10;
                        g0Var3 = g0Var2;
                        z13 = z12;
                        jVar3 = jVar2;
                        j13 = j11;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i16 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i14 != 0) {
                                jVar2 = null;
                            }
                            if ((i11 & 128) != 0) {
                                jM = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(d7.a())).M();
                                i15 &= -29360129;
                            } else {
                                jM = j10;
                            }
                            if ((i11 & 256) != 0) {
                                long j15 = jM;
                                jW = androidx.compose.ui.graphics.h2.w(j15, a7.f16251a.d(h0VarA0, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                j14 = j15;
                                i15 &= -234881025;
                                final boolean z14 = z12;
                                final androidx.compose.foundation.interaction.j jVar4 = jVar2;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-524682663, i15, -1, "androidx.compose.material.LeadingIconTab (Tab.kt:159)");
                                }
                                final androidx.compose.foundation.e4 e4VarH = jh.h(true, 0.0f, j14, 2, null);
                                final androidx.compose.ui.g0 g0Var4 = g0Var2;
                                final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24 = function23;
                                int i17 = i15 >> 21;
                                long j16 = j14;
                                r(j16, jW, z10, androidx.compose.runtime.internal.a0.e(-1415722219, true, new Function2() { // from class: androidx.compose.material.zm
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return en.l(g0Var4, z10, jVar4, e4VarH, z14, function0, function24, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                }, h0VarA0, 54), h0VarA0, ((i15 << 6) & 896) | (i17 & org.objectweb.asm.w.Y1) | (i17 & 14) | 3072);
                                h0Var2 = h0VarA0;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                jVar3 = jVar4;
                                z13 = z14;
                                j13 = jW;
                                j12 = j14;
                            } else {
                                j14 = jM;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 128) != 0) {
                                i15 &= -29360129;
                            }
                            if ((i11 & 256) != 0) {
                                i15 &= -234881025;
                            }
                            j14 = j10;
                        }
                        jW = j11;
                        final boolean z142 = z12;
                        final androidx.compose.foundation.interaction.j jVar42 = jVar2;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        final androidx.compose.foundation.e4 e4VarH2 = jh.h(true, 0.0f, j14, 2, null);
                        final androidx.compose.ui.g0 g0Var42 = g0Var2;
                        final Function2 function242 = function23;
                        int i172 = i15 >> 21;
                        long j162 = j14;
                        r(j162, jW, z10, androidx.compose.runtime.internal.a0.e(-1415722219, true, new Function2() { // from class: androidx.compose.material.zm
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return en.l(g0Var42, z10, jVar42, e4VarH2, z142, function0, function242, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54), h0VarA0, ((i15 << 6) & 896) | (i172 & org.objectweb.asm.w.Y1) | (i172 & 14) | 3072);
                        h0Var2 = h0VarA0;
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var3 = g0Var42;
                        jVar3 = jVar42;
                        z13 = z142;
                        j13 = jW;
                        j12 = j14;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.an
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return en.m(z10, function0, function2, function22, g0Var3, z13, jVar3, j12, j13, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 1572864;
                jVar2 = jVar;
                if ((12582912 & i10) != 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if (h0VarA0.r((38347923 & i15) == 38347922, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z11;
            i14 = i11 & 64;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if ((12582912 & i10) != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if (h0VarA0.r((38347923 & i15) == 38347922, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 32;
        if (i13 == 0) {
        }
        z12 = z11;
        i14 = i11 & 64;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if ((12582912 & i10) != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if (h0VarA0.r((38347923 & i15) == 38347922, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 8196, key = -1415722219, startOffset = 7275)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit l(androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.e4 e4Var, boolean z11, Function0 function0, Function2 function2, Function2 function22, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1415722219, i10, -1, "androidx.compose.material.LeadingIconTab.<anonymous> (Tab.kt:166)");
            }
            androidx.compose.ui.g0 g0VarI = androidx.compose.foundation.layout.u9.i(g0Var, f16967a);
            androidx.compose.ui.semantics.n.f35988b.getClass();
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.layout.d8.u(androidx.compose.foundation.selection.e.b(g0VarI, z10, jVar, e4Var, z11, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35993g), function0), f16972f, 0.0f, 2, null), 0.0f, 1, null);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.m(), androidx.compose.ui.e.f31990a.q(), h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarH);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = n.a(aVar, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            function2.invoke(h0Var, j.a(aVar, h0Var, g0VarN, 0));
            androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.t(androidx.compose.ui.g0.O, f16976j), h0Var, 6);
            androidx.compose.ui.text.v4 v4VarE = sc.f19294a.c(h0Var, 6).e();
            androidx.compose.ui.text.style.l.f37047b.getClass();
            hq.l(androidx.compose.ui.text.v4.m(v4VarE, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.l.f37050e, 0, 0L, null, null, null, 0, 0, null, 16744447, null), function22, h0Var, 0);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z10, Function0 function0, Function2 function2, Function2 function22, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.foundation.interaction.j jVar, long j10, long j11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        k(z10, function0, function2, function22, g0Var, z11, jVar, j10, j11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011a  */
    @androidx.compose.runtime.internal.k0(endOffset = 4919, key = -610760526, startOffset = 3986)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.foundation.interaction.j jVar, long j10, long j11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        int i14;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i15;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i16;
        int i17;
        int i18;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final long j12;
        final long j13;
        androidx.compose.runtime.o7 o7VarC0;
        long jM;
        androidx.compose.foundation.interaction.j jVar3;
        int i20;
        int i21;
        long j14;
        boolean z14;
        final androidx.compose.runtime.internal.g gVarE;
        long jW;
        int i22;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-610760526);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        int i23 = i11 & 4;
        if (i23 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z11;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function23 = function2;
                        i12 |= h0VarA0.t0(function23) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 != 0) {
                        if ((196608 & i10) == 0) {
                            function24 = function22;
                            i12 |= h0VarA0.t0(function24) ? 131072 : 65536;
                        }
                        i16 = i11 & 64;
                        if (i16 != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.M(jVar) ? 1048576 : 524288;
                        }
                        if ((i10 & 12582912) == 0) {
                            if ((i11 & 128) == 0) {
                                i22 = i12;
                                i18 = i23;
                                int i24 = h0VarA0.U(j10) ? 8388608 : 4194304;
                                i17 = i22 | i24;
                            } else {
                                i22 = i12;
                                i18 = i23;
                            }
                            i17 = i22 | i24;
                        } else {
                            i17 = i12;
                            i18 = i23;
                        }
                        if ((i10 & 100663296) == 0) {
                            i17 |= ((i11 & 256) == 0 && h0VarA0.U(j11)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i19 = i17;
                        if (h0VarA0.r((i19 & 38347923) != 38347922, i19 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i18 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i13 != 0) {
                                    z12 = true;
                                }
                                if (i14 != 0) {
                                    function23 = null;
                                }
                                if (i15 != 0) {
                                    function24 = null;
                                }
                                androidx.compose.foundation.interaction.j jVar4 = i16 != 0 ? null : jVar;
                                if ((i11 & 128) != 0) {
                                    jM = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(d7.a())).M();
                                    i19 &= -29360129;
                                } else {
                                    jM = j10;
                                }
                                if ((i11 & 256) != 0) {
                                    long j15 = jM;
                                    jVar3 = jVar4;
                                    i21 = i19 & (-234881025);
                                    i20 = 12582912;
                                    j14 = j15;
                                    z14 = z12;
                                    gVarE = null;
                                    jW = androidx.compose.ui.graphics.h2.w(j15, a7.f16251a.d(h0VarA0, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-610760526, i21, -1, "androidx.compose.material.Tab (Tab.kt:97)");
                                    }
                                    if (function23 != null) {
                                        h0VarA0.N(-1684876703);
                                        h0VarA0.J();
                                    } else {
                                        h0VarA0.N(-1684876702);
                                        gVarE = androidx.compose.runtime.internal.a0.e(1101313667, true, new Function2() { // from class: androidx.compose.material.wm
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return en.v(function23, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                            }
                                        }, h0VarA0, 54);
                                        h0VarA0.J();
                                    }
                                    androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(-1088373601, true, new Function3() { // from class: androidx.compose.material.xm
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object r(Object obj, Object obj2, Object obj3) {
                                            return en.w(gVarE, function24, (androidx.compose.foundation.layout.s0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, h0VarA0, 54);
                                    int i25 = (i21 & 14) | i20 | (i21 & org.objectweb.asm.w.Y1) | (i21 & 896) | (i21 & 7168);
                                    int i26 = i21 >> 6;
                                    h0Var2 = h0VarA0;
                                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                                    o(z10, function0, g0Var4, z14, jVar3, j14, jW, gVarE2, h0Var2, (57344 & i26) | i25 | (458752 & i26) | (i26 & 3670016), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    function25 = function23;
                                    function26 = function24;
                                    g0Var3 = g0Var4;
                                    z13 = z14;
                                    jVar2 = jVar3;
                                    j12 = j14;
                                    j13 = jW;
                                } else {
                                    jVar3 = jVar4;
                                    i20 = 12582912;
                                    i21 = i19;
                                    j14 = jM;
                                }
                            } else {
                                h0VarA0.E();
                                i21 = (i11 & 128) != 0 ? i19 & (-29360129) : i19;
                                if ((i11 & 256) != 0) {
                                    i21 &= -234881025;
                                }
                                jVar3 = jVar;
                                j14 = j10;
                                i20 = 12582912;
                            }
                            z14 = z12;
                            gVarE = null;
                            jW = j11;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            if (function23 != null) {
                            }
                            androidx.compose.runtime.internal.g gVarE22 = androidx.compose.runtime.internal.a0.e(-1088373601, true, new Function3() { // from class: androidx.compose.material.xm
                                @Override // kotlin.jvm.functions.Function3
                                public final Object r(Object obj, Object obj2, Object obj3) {
                                    return en.w(gVarE, function24, (androidx.compose.foundation.layout.s0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                }
                            }, h0VarA0, 54);
                            int i252 = (i21 & 14) | i20 | (i21 & org.objectweb.asm.w.Y1) | (i21 & 896) | (i21 & 7168);
                            int i262 = i21 >> 6;
                            h0Var2 = h0VarA0;
                            androidx.compose.ui.g0 g0Var42 = g0Var2;
                            o(z10, function0, g0Var42, z14, jVar3, j14, jW, gVarE22, h0Var2, (57344 & i262) | i252 | (458752 & i262) | (i262 & 3670016), 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            function25 = function23;
                            function26 = function24;
                            g0Var3 = g0Var42;
                            z13 = z14;
                            jVar2 = jVar3;
                            j12 = j14;
                            j13 = jW;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            jVar2 = jVar;
                            g0Var3 = g0Var2;
                            z13 = z12;
                            function25 = function23;
                            function26 = function24;
                            j12 = j10;
                            j13 = j11;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ym
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return en.x(z10, function0, g0Var3, z13, function25, function26, jVar2, j12, j13, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= n.c.f61245m;
                    function24 = function22;
                    i16 = i11 & 64;
                    if (i16 != 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    if ((i10 & 100663296) == 0) {
                    }
                    i19 = i17;
                    if (h0VarA0.r((i19 & 38347923) != 38347922, i19 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function23 = function2;
                i15 = i11 & 32;
                if (i15 != 0) {
                }
                function24 = function22;
                i16 = i11 & 64;
                if (i16 != 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                i19 = i17;
                if (h0VarA0.r((i19 & 38347923) != 38347922, i19 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z12 = z11;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            function23 = function2;
            i15 = i11 & 32;
            if (i15 != 0) {
            }
            function24 = function22;
            i16 = i11 & 64;
            if (i16 != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i19 = i17;
            if (h0VarA0.r((i19 & 38347923) != 38347922, i19 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z11;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        function23 = function2;
        i15 = i11 & 32;
        if (i15 != 0) {
        }
        function24 = function22;
        i16 = i11 & 64;
        if (i16 != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i19 = i17;
        if (h0VarA0.r((i19 & 38347923) != 38347922, i19 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e9  */
    @androidx.compose.runtime.internal.k0(endOffset = 11064, key = -1847932236, startOffset = 9715)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, long j10, long j11, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        long jM;
        long j12;
        int i15;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z13;
        final androidx.compose.foundation.interaction.j jVar3;
        final long j13;
        final long j14;
        androidx.compose.runtime.o7 o7VarC0;
        int i16;
        long j15;
        final androidx.compose.ui.g0 g0Var4;
        final boolean z14;
        long jW;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1847932236);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        int i17 = i11 & 4;
        if (i17 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z11;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            jM = j10;
                            int i18 = h0VarA0.U(jM) ? 131072 : 65536;
                            i12 |= i18;
                        } else {
                            jM = j10;
                        }
                        i12 |= i18;
                    } else {
                        jM = j10;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            j12 = j11;
                            int i19 = h0VarA0.U(j12) ? 1048576 : 524288;
                            i12 |= i19;
                        } else {
                            j12 = j11;
                        }
                        i12 |= i19;
                    } else {
                        j12 = j11;
                    }
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                    }
                    i15 = i12;
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i15 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        h0Var2 = h0VarA0;
                        z13 = z12;
                        jVar3 = jVar2;
                        j13 = jM;
                        j14 = j12;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i17 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if (i14 != 0) {
                                jVar2 = null;
                            }
                            if ((i11 & 32) != 0) {
                                jM = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(d7.a())).M();
                                i16 = i15 & (-458753);
                            } else {
                                i16 = i15;
                            }
                            j15 = jM;
                            if ((i11 & 64) != 0) {
                                i16 &= -3670017;
                                g0Var4 = g0Var2;
                                jW = androidx.compose.ui.graphics.h2.w(j15, a7.f16251a.d(h0VarA0, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                z14 = z12;
                                final androidx.compose.foundation.interaction.j jVar4 = jVar2;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-1847932236, i16, -1, "androidx.compose.material.Tab (Tab.kt:229)");
                                }
                                long j16 = j15;
                                final androidx.compose.foundation.e4 e4VarH = jh.h(true, 0.0f, j16, 2, null);
                                int i20 = i16 >> 15;
                                r(j16, jW, z10, androidx.compose.runtime.internal.a0.e(-652402312, true, new Function2() { // from class: androidx.compose.material.bn
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return en.y(g0Var4, z10, jVar4, e4VarH, z14, function0, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                }, h0VarA0, 54), h0VarA0, ((i16 << 6) & 896) | (i20 & org.objectweb.asm.w.Y1) | (i20 & 14) | 3072);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                h0Var2 = h0VarA0;
                                j13 = j16;
                                jVar3 = jVar4;
                                j14 = jW;
                                g0Var3 = g0Var4;
                                z13 = z14;
                            } else {
                                g0Var4 = g0Var2;
                                z14 = z12;
                            }
                        } else {
                            h0VarA0.E();
                            i16 = (i11 & 32) != 0 ? i15 & (-458753) : i15;
                            if ((i11 & 64) != 0) {
                                i16 &= -3670017;
                            }
                            z14 = z12;
                            j15 = jM;
                            g0Var4 = g0Var2;
                        }
                        jW = j12;
                        final androidx.compose.foundation.interaction.j jVar42 = jVar2;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        long j162 = j15;
                        final androidx.compose.foundation.e4 e4VarH2 = jh.h(true, 0.0f, j162, 2, null);
                        int i202 = i16 >> 15;
                        r(j162, jW, z10, androidx.compose.runtime.internal.a0.e(-652402312, true, new Function2() { // from class: androidx.compose.material.bn
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return en.y(g0Var4, z10, jVar42, e4VarH2, z14, function0, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54), h0VarA0, ((i16 << 6) & 896) | (i202 & org.objectweb.asm.w.Y1) | (i202 & 14) | 3072);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        h0Var2 = h0VarA0;
                        j13 = j162;
                        jVar3 = jVar42;
                        j14 = jW;
                        g0Var3 = g0Var4;
                        z13 = z14;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.cn
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return en.z(z10, function0, g0Var3, z13, jVar3, j13, j14, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                jVar2 = jVar;
                if ((196608 & i10) != 0) {
                }
                if ((1572864 & i10) != 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i15 = i12;
                if (h0VarA0.r((i12 & 4793491) == 4793490, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z11;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if ((196608 & i10) != 0) {
            }
            if ((1572864 & i10) != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i15 = i12;
            if (h0VarA0.r((i12 & 4793491) == 4793490, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z11;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i15 = i12;
        if (h0VarA0.r((i12 & 4793491) == 4793490, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 14723, key = 1466813041, startOffset = 12580)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void p(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1466813041);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1466813041, i11, -1, "androidx.compose.material.TabBaselineLayout (Tab.kt:297)");
            }
            int i12 = i11 & 14;
            boolean z10 = (i12 == 4) | ((i11 & org.objectweb.asm.w.Y1) == 32);
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a(function2, function22);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            g0.a aVar = androidx.compose.ui.g0.O;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            if (function2 != null) {
                h0VarA0.N(-1044948645);
                androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(androidx.compose.ui.layout.n0.b(aVar, "text"), f16972f, 0.0f, 2, null);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarU);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B2);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A2 = n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                function2.invoke(h0VarA0, j.a(aVar2, h0VarA0, g0VarN2, i12));
                h0VarA0.y();
                h0VarA0.J();
            } else {
                h0VarA0.N(-1044843896);
                h0VarA0.J();
            }
            if (function22 != null) {
                h0VarA0.N(-1044815097);
                androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar, "icon");
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarB);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar2.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B3);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A3 = n.a(aVar2, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    o.a(iJ3, h0VarA0, iJ3, function2A3);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar2.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i11 >> 3) & 14, function22, h0VarA0);
            } else {
                h0VarA0.N(-1044752632);
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.vm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return en.q(function2, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function2 function2, Function2 function22, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        p(function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12278, key = -1841653376, startOffset = 11340)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    private static final void r(final long j10, final long j11, boolean z10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) throws Throwable {
        int i11;
        final boolean z11;
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1841653376);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.U(j11) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            z11 = z10;
            i11 |= h0VarA0.P(z11) ? 256 : 128;
        } else {
            z11 = z10;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        if (h0VarA0.r((i11 & 1171) != 1170, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1841653376, i11, -1, "androidx.compose.material.TabTransition (Tab.kt:266)");
            }
            int i13 = i11 >> 6;
            androidx.compose.animation.core.n3 n3VarI = androidx.compose.animation.core.y3.I(Boolean.valueOf(z11), null, h0VarA0, i13 & 14, 2);
            tm tmVar = new tm();
            boolean zBooleanValue = ((Boolean) n3VarI.y()).booleanValue();
            h0VarA0.N(90393475);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
            }
            long j12 = zBooleanValue ? j10 : j11;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0VarA0.J();
            androidx.compose.ui.graphics.colorspace.c cVarE = androidx.compose.ui.graphics.h2.E(j12);
            boolean zM = h0VarA0.M(cVarE);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(cVarE);
                h0VarA0.h0(objR0);
            }
            androidx.compose.animation.core.b4 b4Var = (androidx.compose.animation.core.b4) objR0;
            boolean zBooleanValue2 = ((Boolean) n3VarI.p()).booleanValue();
            h0VarA0.N(90393475);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
            }
            long j13 = zBooleanValue2 ? j10 : j11;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0VarA0.J();
            androidx.compose.ui.graphics.h2 h2VarN = androidx.compose.ui.graphics.h2.n(j13);
            boolean zBooleanValue3 = ((Boolean) n3VarI.y()).booleanValue();
            h0VarA0.N(90393475);
            if (androidx.compose.runtime.j0.G()) {
                i12 = i13;
                androidx.compose.runtime.j0.Q(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
            } else {
                i12 = i13;
            }
            long j14 = zBooleanValue3 ? j10 : j11;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0VarA0.J();
            androidx.compose.runtime.d9 d9VarB = androidx.compose.animation.core.y3.B(n3VarI, h2VarN, androidx.compose.ui.graphics.h2.n(j14), (androidx.compose.animation.core.z0) tmVar.r(n3VarI.w(), h0VarA0, 0), b4Var, "ColorAnimation", h0VarA0, 0);
            androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{d7.a().e(androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.h2.w(t(d9VarB), 1.0f, 0.0f, 0.0f, 0.0f, 14, null))), c7.c().e(Float.valueOf(androidx.compose.ui.graphics.h2.A(((androidx.compose.ui.graphics.h2) ((n3.d) d9VarB).getValue()).M())))}, function2, h0VarA0, androidx.compose.runtime.h6.f30453i | (i12 & org.objectweb.asm.w.Y1));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.um
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return en.u(j10, j11, z11, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 12033, key = 297582231, startOffset = 11600)
    @androidx.compose.runtime.q
    public static final androidx.compose.animation.core.z0 s(n3.b bVar, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(297582231);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(297582231, i10, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:271)");
        }
        androidx.compose.animation.core.a4 a4Var = bVar.f(Boolean.FALSE, Boolean.TRUE) ? new androidx.compose.animation.core.a4(150, 100, androidx.compose.animation.core.v0.e()) : androidx.compose.animation.core.o.t(100, 0, androidx.compose.animation.core.v0.e(), 2, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return a4Var;
    }

    private static final long t(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(long j10, long j11, boolean z10, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) throws Throwable {
        r(j10, j11, z10, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4667, key = 1101313667, startOffset = 4501)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit v(Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1101313667, i10, -1, "androidx.compose.material.Tab.<anonymous>.<anonymous> (Tab.kt:101)");
            }
            androidx.compose.ui.text.v4 v4VarE = sc.f19294a.c(h0Var, 6).e();
            androidx.compose.ui.text.style.l.f37047b.getClass();
            hq.l(androidx.compose.ui.text.v4.m(v4VarE, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.l.f37050e, 0, 0L, null, null, null, 0, 0, null, 16744447, null), function2, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4917, key = -1088373601, startOffset = 4852)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit w(Function2 function2, Function2 function22, androidx.compose.foundation.layout.s0 s0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 17) != 16, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1088373601, i10, -1, "androidx.compose.material.Tab.<anonymous> (Tab.kt:114)");
            }
            p(function2, function22, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function2, Function2 function22, androidx.compose.foundation.interaction.j jVar, long j10, long j11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        n(z10, function0, g0Var, z11, function2, function22, jVar, j10, j11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 11062, key = -652402312, startOffset = 10460)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit y(androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.e4 e4Var, boolean z11, Function0 function0, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-652402312, i10, -1, "androidx.compose.material.Tab.<anonymous> (Tab.kt:236)");
            }
            androidx.compose.ui.semantics.n.f35988b.getClass();
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.selection.e.b(g0Var, z10, jVar, e4Var, z11, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35993g), function0), 0.0f, 1, null);
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.m(), androidx.compose.ui.e.f31990a.m(), h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarH);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = n.a(aVar, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, androidx.compose.foundation.layout.u0.f10483a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.foundation.interaction.j jVar, long j10, long j11, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        o(z10, function0, g0Var, z11, jVar, j10, j11, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}