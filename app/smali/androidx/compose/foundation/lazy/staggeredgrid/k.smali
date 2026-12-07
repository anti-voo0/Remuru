.class public final Landroidx/compose/foundation/lazy/staggeredgrid/k;
.super Ljava/lang/Object;
.source "LazyStaggeredGridDsl.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,512:1\n118#2:513\n118#2:514\n118#2:515\n118#2:516\n118#2:517\n118#2:518\n118#2:525\n118#2:526\n118#2:527\n118#2:528\n118#2:529\n118#2:530\n1047#3,6:519\n1047#3,6:531\n1#4:537\n97#5,4:538\n97#5,4:543\n49#6:542\n49#6:547\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt\n*L\n74#1:513\n76#1:514\n77#1:515\n105#1:516\n107#1:517\n108#1:518\n195#1:525\n197#1:526\n198#1:527\n226#1:528\n228#1:529\n229#1:530\n135#1:519,6\n256#1:531,6\n137#1:538,4\n258#1:543,4\n141#1:542\n262#1:547\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0005\u001a\u008c\u0001\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00082\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u00a2\u0006\u0002\u0008\u0016H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u0080\u0001\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00082\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u00a2\u0006\u0002\u0008\u0016H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a\'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a\u008c\u0001\u0010#\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010!\u001a\u00020 2\u0008\u0008\u0002\u0010\"\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00082\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u00a2\u0006\u0002\u0008\u0016H\u0007\u00a2\u0006\u0004\u0008#\u0010$\u001a\u0080\u0001\u0010%\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010!\u001a\u00020 2\u0008\u0008\u0002\u0010\"\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00082\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u00a2\u0006\u0002\u0008\u0016H\u0007\u00a2\u0006\u0004\u0008%\u0010&\u001a\'\u0010\'\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u00a2\u0006\u0004\u0008\'\u0010(\u001a\u00d2\u0001\u00108\u001a\u00020\u0015\"\u0004\u0008\u0000\u0010)*\u00020\u00142\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00028\u00000*2%\u0008\n\u00100\u001a\u001f\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u00020/\u0018\u00010\u00132%\u0008\u0006\u00101\u001a\u001f\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00132%\u0008\n\u00103\u001a\u001f\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u000202\u0018\u00010\u001323\u0008\u0004\u00107\u001a-\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u00020\u001504\u00a2\u0006\u0002\u00086\u00a2\u0006\u0002\u0008\u0016H\u0087\u0008\u00a2\u0006\u0004\u00088\u00109\u001a\u00a6\u0002\u0010=\u001a\u00020\u0015\"\u0004\u0008\u0000\u0010)*\u00020\u00142\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00028\u00000*2:\u0008\n\u00100\u001a4\u0012\u0013\u0012\u00110:\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(;\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u00020/\u0018\u0001042:\u0008\u0006\u00101\u001a4\u0012\u0013\u0012\u00110:\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(;\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0006\u0012\u0004\u0018\u00010/042:\u0008\n\u00103\u001a4\u0012\u0013\u0012\u00110:\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(;\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u000202\u0018\u0001042H\u0008\u0004\u00107\u001aB\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00110:\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(;\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u00020\u00150<\u00a2\u0006\u0002\u00086\u00a2\u0006\u0002\u0008\u0016H\u0087\u0008\u00a2\u0006\u0004\u0008=\u0010>\u001a\u00d2\u0001\u0010@\u001a\u00020\u0015\"\u0004\u0008\u0000\u0010)*\u00020\u00142\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00028\u00000?2%\u0008\n\u00100\u001a\u001f\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u00020/\u0018\u00010\u00132%\u0008\u0006\u00101\u001a\u001f\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0006\u0012\u0004\u0018\u00010/0\u00132%\u0008\n\u00103\u001a\u001f\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u000202\u0018\u00010\u001323\u0008\u0004\u00107\u001a-\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u00020\u001504\u00a2\u0006\u0002\u00086\u00a2\u0006\u0002\u0008\u0016H\u0087\u0008\u00a2\u0006\u0004\u0008@\u0010A\u001a\u00a6\u0002\u0010B\u001a\u00020\u0015\"\u0004\u0008\u0000\u0010)*\u00020\u00142\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00028\u00000?2:\u0008\n\u00100\u001a4\u0012\u0013\u0012\u00110:\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(;\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u00020/\u0018\u0001042:\u0008\u0006\u00101\u001a4\u0012\u0013\u0012\u00110:\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(;\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0006\u0012\u0004\u0018\u00010/042:\u0008\n\u00103\u001a4\u0012\u0013\u0012\u00110:\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(;\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u000202\u0018\u0001042H\u0008\u0004\u00107\u001aB\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00110:\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(;\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008,\u0012\u0008\u0008-\u0012\u0004\u0008\u0008(.\u0012\u0004\u0012\u00020\u00150<\u00a2\u0006\u0002\u00086\u00a2\u0006\u0002\u0008\u0016H\u0087\u0008\u00a2\u0006\u0004\u0008B\u0010C\u00a8\u0006D"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/staggeredgrid/e1;",
        "columns",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
        "state",
        "Landroidx/compose/foundation/layout/g8;",
        "contentPadding",
        "",
        "reverseLayout",
        "Landroidx/compose/ui/unit/i;",
        "verticalItemSpacing",
        "Landroidx/compose/foundation/layout/t$e;",
        "horizontalArrangement",
        "Landroidx/compose/foundation/gestures/y2;",
        "flingBehavior",
        "userScrollEnabled",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/o0;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "k",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V",
        "l",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/lazy/staggeredgrid/a;",
        "w",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/staggeredgrid/a;",
        "rows",
        "Landroidx/compose/foundation/layout/t$n;",
        "verticalArrangement",
        "horizontalItemSpacing",
        "g",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V",
        "h",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "y",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/staggeredgrid/a;",
        "T",
        "",
        "items",
        "Lkotlin/ParameterName;",
        "name",
        "item",
        "",
        "key",
        "contentType",
        "Landroidx/compose/foundation/lazy/staggeredgrid/f1;",
        "span",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/x;",
        "Landroidx/compose/runtime/q;",
        "itemContent",
        "o",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/o0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V",
        "",
        "index",
        "Lkotlin/Function3;",
        "s",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/o0;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V",
        "",
        "p",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/o0;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V",
        "t",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/o0;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLazyStaggeredGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,512:1\n118#2:513\n118#2:514\n118#2:515\n118#2:516\n118#2:517\n118#2:518\n118#2:525\n118#2:526\n118#2:527\n118#2:528\n118#2:529\n118#2:530\n1047#3,6:519\n1047#3,6:531\n1#4:537\n97#5,4:538\n97#5,4:543\n49#6:542\n49#6:547\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridDsl.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridDslKt\n*L\n74#1:513\n76#1:514\n77#1:515\n105#1:516\n107#1:517\n108#1:518\n195#1:525\n197#1:526\n198#1:527\n226#1:528\n228#1:529\n229#1:530\n135#1:519,6\n256#1:531,6\n137#1:538,4\n258#1:543,4\n141#1:542\n262#1:547\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->i(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->n(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->m(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/staggeredgrid/v0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->x(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/staggeredgrid/v0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->z(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->j(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final g(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V
    .locals 31
    .param p0    # Landroidx/compose/foundation/lazy/staggeredgrid/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/staggeredgrid/a1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2725
        key = -0x27fa9d1c
        startOffset = 0x22a2
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/staggeredgrid/e1;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
            "Landroidx/compose/foundation/layout/g8;",
            "Z",
            "Landroidx/compose/foundation/layout/t$n;",
            "F",
            "Landroidx/compose/foundation/gestures/y2;",
            "Z",
            "Landroidx/compose/foundation/f5;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/staggeredgrid/o0;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v12, p12

    .line 5
    move/from16 v14, p14

    .line 7
    const v0, -0x27fa9d1c

    .line 10
    move-object/from16 v2, p11

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v3, v12, 0x6

    .line 18
    if-nez v3, :cond_1

    .line 20
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x2

    .line 29
    :goto_0
    or-int/2addr v3, v12

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v3, v12

    .line 32
    :goto_1
    and-int/lit8 v6, v14, 0x2

    .line 34
    if-eqz v6, :cond_3

    .line 36
    or-int/lit8 v3, v3, 0x30

    .line 38
    :cond_2
    move-object/from16 v7, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v7, v12, 0x30

    .line 43
    if-nez v7, :cond_2

    .line 45
    move-object/from16 v7, p1

    .line 47
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v8

    .line 51
    if-eqz v8, :cond_4

    .line 53
    const/16 v8, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v8, 0x10

    .line 58
    :goto_2
    or-int/2addr v3, v8

    .line 59
    :goto_3
    and-int/lit16 v8, v12, 0x180

    .line 61
    if-nez v8, :cond_7

    .line 63
    and-int/lit8 v8, v14, 0x4

    .line 65
    if-nez v8, :cond_5

    .line 67
    move-object/from16 v8, p2

    .line 69
    invoke-interface {v2, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 72
    move-result v9

    .line 73
    if-eqz v9, :cond_6

    .line 75
    const/16 v9, 0x100

    .line 77
    goto :goto_4

    .line 78
    :cond_5
    move-object/from16 v8, p2

    .line 80
    :cond_6
    const/16 v9, 0x80

    .line 82
    :goto_4
    or-int/2addr v3, v9

    .line 83
    goto :goto_5

    .line 84
    :cond_7
    move-object/from16 v8, p2

    .line 86
    :goto_5
    and-int/lit8 v9, v14, 0x8

    .line 88
    if-eqz v9, :cond_9

    .line 90
    or-int/lit16 v3, v3, 0xc00

    .line 92
    :cond_8
    move-object/from16 v10, p3

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v10, v12, 0xc00

    .line 97
    if-nez v10, :cond_8

    .line 99
    move-object/from16 v10, p3

    .line 101
    invoke-interface {v2, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 104
    move-result v11

    .line 105
    if-eqz v11, :cond_a

    .line 107
    const/16 v11, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v11, 0x400

    .line 112
    :goto_6
    or-int/2addr v3, v11

    .line 113
    :goto_7
    and-int/lit8 v11, v14, 0x10

    .line 115
    if-eqz v11, :cond_c

    .line 117
    or-int/lit16 v3, v3, 0x6000

    .line 119
    :cond_b
    move/from16 v13, p4

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v13, v12, 0x6000

    .line 124
    if-nez v13, :cond_b

    .line 126
    move/from16 v13, p4

    .line 128
    invoke-interface {v2, v13}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 131
    move-result v15

    .line 132
    if-eqz v15, :cond_d

    .line 134
    const/16 v15, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v15, 0x2000

    .line 139
    :goto_8
    or-int/2addr v3, v15

    .line 140
    :goto_9
    and-int/lit8 v15, v14, 0x20

    .line 142
    const/high16 v16, 0x30000

    .line 144
    if-eqz v15, :cond_e

    .line 146
    or-int v3, v3, v16

    .line 148
    move-object/from16 v5, p5

    .line 150
    goto :goto_b

    .line 151
    :cond_e
    and-int v16, v12, v16

    .line 153
    move-object/from16 v5, p5

    .line 155
    if-nez v16, :cond_10

    .line 157
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 160
    move-result v16

    .line 161
    if-eqz v16, :cond_f

    .line 163
    const/high16 v16, 0x20000

    .line 165
    goto :goto_a

    .line 166
    :cond_f
    const/high16 v16, 0x10000

    .line 168
    :goto_a
    or-int v3, v3, v16

    .line 170
    :cond_10
    :goto_b
    and-int/lit8 v16, v14, 0x40

    .line 172
    const/high16 v17, 0x180000

    .line 174
    if-eqz v16, :cond_11

    .line 176
    or-int v3, v3, v17

    .line 178
    move/from16 v0, p6

    .line 180
    goto :goto_d

    .line 181
    :cond_11
    and-int v17, v12, v17

    .line 183
    move/from16 v0, p6

    .line 185
    if-nez v17, :cond_13

    .line 187
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 190
    move-result v18

    .line 191
    if-eqz v18, :cond_12

    .line 193
    const/high16 v18, 0x100000

    .line 195
    goto :goto_c

    .line 196
    :cond_12
    const/high16 v18, 0x80000

    .line 198
    :goto_c
    or-int v3, v3, v18

    .line 200
    :cond_13
    :goto_d
    const/high16 v18, 0xc00000

    .line 202
    and-int v18, v12, v18

    .line 204
    if-nez v18, :cond_16

    .line 206
    and-int/lit16 v4, v14, 0x80

    .line 208
    if-nez v4, :cond_14

    .line 210
    move-object/from16 v4, p7

    .line 212
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 215
    move-result v19

    .line 216
    if-eqz v19, :cond_15

    .line 218
    const/high16 v19, 0x800000

    .line 220
    goto :goto_e

    .line 221
    :cond_14
    move-object/from16 v4, p7

    .line 223
    :cond_15
    const/high16 v19, 0x400000

    .line 225
    :goto_e
    or-int v3, v3, v19

    .line 227
    goto :goto_f

    .line 228
    :cond_16
    move-object/from16 v4, p7

    .line 230
    :goto_f
    and-int/lit16 v0, v14, 0x100

    .line 232
    const/high16 v19, 0x6000000

    .line 234
    if-eqz v0, :cond_18

    .line 236
    or-int v3, v3, v19

    .line 238
    :cond_17
    move/from16 v19, v0

    .line 240
    move/from16 v0, p8

    .line 242
    goto :goto_11

    .line 243
    :cond_18
    and-int v19, v12, v19

    .line 245
    if-nez v19, :cond_17

    .line 247
    move/from16 v19, v0

    .line 249
    move/from16 v0, p8

    .line 251
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 254
    move-result v20

    .line 255
    if-eqz v20, :cond_19

    .line 257
    const/high16 v20, 0x4000000

    .line 259
    goto :goto_10

    .line 260
    :cond_19
    const/high16 v20, 0x2000000

    .line 262
    :goto_10
    or-int v3, v3, v20

    .line 264
    :goto_11
    const/high16 v20, 0x30000000

    .line 266
    and-int v20, v12, v20

    .line 268
    if-nez v20, :cond_1c

    .line 270
    and-int/lit16 v0, v14, 0x200

    .line 272
    if-nez v0, :cond_1a

    .line 274
    move-object/from16 v0, p9

    .line 276
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 279
    move-result v20

    .line 280
    if-eqz v20, :cond_1b

    .line 282
    const/high16 v20, 0x20000000

    .line 284
    goto :goto_12

    .line 285
    :cond_1a
    move-object/from16 v0, p9

    .line 287
    :cond_1b
    const/high16 v20, 0x10000000

    .line 289
    :goto_12
    or-int v3, v3, v20

    .line 291
    goto :goto_13

    .line 292
    :cond_1c
    move-object/from16 v0, p9

    .line 294
    :goto_13
    and-int/lit8 v20, p13, 0x6

    .line 296
    move-object/from16 v0, p10

    .line 298
    if-nez v20, :cond_1e

    .line 300
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 303
    move-result v20

    .line 304
    if-eqz v20, :cond_1d

    .line 306
    const/16 v20, 0x4

    .line 308
    goto :goto_14

    .line 309
    :cond_1d
    const/16 v20, 0x2

    .line 311
    :goto_14
    or-int v20, p13, v20

    .line 313
    move/from16 v0, v20

    .line 315
    goto :goto_15

    .line 316
    :cond_1e
    move/from16 v0, p13

    .line 318
    :goto_15
    const v20, 0x12492493

    .line 321
    and-int v4, v3, v20

    .line 323
    const/16 v20, 0x1

    .line 325
    const v5, 0x12492492

    .line 328
    move/from16 p11, v6

    .line 330
    const/4 v6, 0x0

    .line 331
    if-ne v4, v5, :cond_20

    .line 333
    and-int/lit8 v4, v0, 0x3

    .line 335
    const/4 v5, 0x2

    .line 336
    if-eq v4, v5, :cond_1f

    .line 338
    goto :goto_16

    .line 339
    :cond_1f
    move v4, v6

    .line 340
    goto :goto_17

    .line 341
    :cond_20
    :goto_16
    move/from16 v4, v20

    .line 343
    :goto_17
    and-int/lit8 v5, v3, 0x1

    .line 345
    invoke-interface {v2, v4, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 348
    move-result v4

    .line 349
    if-eqz v4, :cond_31

    .line 351
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 354
    and-int/lit8 v4, v12, 0x1

    .line 356
    const/4 v5, 0x3

    .line 357
    const v18, -0x70000001

    .line 360
    const v21, -0x1c00001

    .line 363
    if-eqz v4, :cond_25

    .line 365
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 368
    move-result v4

    .line 369
    if-eqz v4, :cond_21

    .line 371
    goto :goto_19

    .line 372
    :cond_21
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 375
    and-int/lit8 v4, v14, 0x4

    .line 377
    if-eqz v4, :cond_22

    .line 379
    and-int/lit16 v3, v3, -0x381

    .line 381
    :cond_22
    and-int/lit16 v4, v14, 0x80

    .line 383
    if-eqz v4, :cond_23

    .line 385
    and-int v3, v3, v21

    .line 387
    :cond_23
    and-int/lit16 v4, v14, 0x200

    .line 389
    if-eqz v4, :cond_24

    .line 391
    and-int v3, v3, v18

    .line 393
    :cond_24
    move-object/from16 v9, p5

    .line 395
    move/from16 v24, p6

    .line 397
    move-object/from16 v21, p7

    .line 399
    move/from16 v22, p8

    .line 401
    move-object/from16 v23, p9

    .line 403
    move-object/from16 v18, v7

    .line 405
    move-object v15, v8

    .line 406
    move-object v8, v10

    .line 407
    :goto_18
    move/from16 v20, v13

    .line 409
    goto/16 :goto_22

    .line 411
    :cond_25
    :goto_19
    if-eqz p11, :cond_26

    .line 413
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 415
    goto :goto_1a

    .line 416
    :cond_26
    move-object v4, v7

    .line 417
    :goto_1a
    and-int/lit8 v7, v14, 0x4

    .line 419
    if-eqz v7, :cond_27

    .line 421
    invoke-static {v6, v6, v2, v6, v5}, Landroidx/compose/foundation/lazy/staggeredgrid/c1;->b(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 424
    move-result-object v7

    .line 425
    and-int/lit16 v3, v3, -0x381

    .line 427
    goto :goto_1b

    .line 428
    :cond_27
    move-object v7, v8

    .line 429
    :goto_1b
    if-eqz v9, :cond_28

    .line 431
    int-to-float v8, v6

    .line 432
    invoke-static {v8}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 435
    move-result-object v8

    .line 436
    goto :goto_1c

    .line 437
    :cond_28
    move-object v8, v10

    .line 438
    :goto_1c
    if-eqz v11, :cond_29

    .line 440
    move v13, v6

    .line 441
    :cond_29
    if-eqz v15, :cond_2a

    .line 443
    sget-object v9, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 445
    int-to-float v10, v6

    .line 446
    invoke-virtual {v9, v10}, Landroidx/compose/foundation/layout/t;->G(F)Landroidx/compose/foundation/layout/t$f;

    .line 449
    move-result-object v9

    .line 450
    goto :goto_1d

    .line 451
    :cond_2a
    move-object/from16 v9, p5

    .line 453
    :goto_1d
    if-eqz v16, :cond_2b

    .line 455
    int-to-float v10, v6

    .line 456
    goto :goto_1e

    .line 457
    :cond_2b
    move/from16 v10, p6

    .line 459
    :goto_1e
    and-int/lit16 v11, v14, 0x80

    .line 461
    if-eqz v11, :cond_2c

    .line 463
    sget-object v11, Landroidx/compose/foundation/gestures/q4;->a:Landroidx/compose/foundation/gestures/q4;

    .line 465
    const/4 v15, 0x6

    .line 466
    invoke-virtual {v11, v2, v15}, Landroidx/compose/foundation/gestures/q4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;

    .line 469
    move-result-object v11

    .line 470
    and-int v3, v3, v21

    .line 472
    goto :goto_1f

    .line 473
    :cond_2c
    move-object/from16 v11, p7

    .line 475
    :goto_1f
    if-eqz v19, :cond_2d

    .line 477
    goto :goto_20

    .line 478
    :cond_2d
    move/from16 v20, p8

    .line 480
    :goto_20
    and-int/lit16 v15, v14, 0x200

    .line 482
    if-eqz v15, :cond_2e

    .line 484
    invoke-static {v2, v6}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 487
    move-result-object v6

    .line 488
    and-int v3, v3, v18

    .line 490
    move-object/from16 v18, v4

    .line 492
    move-object/from16 v23, v6

    .line 494
    :goto_21
    move-object v15, v7

    .line 495
    move/from16 v24, v10

    .line 497
    move-object/from16 v21, v11

    .line 499
    move/from16 v22, v20

    .line 501
    goto :goto_18

    .line 502
    :cond_2e
    move-object/from16 v23, p9

    .line 504
    move-object/from16 v18, v4

    .line 506
    goto :goto_21

    .line 507
    :goto_22
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 510
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 513
    move-result v4

    .line 514
    if-eqz v4, :cond_2f

    .line 516
    const-string v4, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:202)"

    .line 518
    const v6, -0x27fa9d1c

    .line 521
    invoke-static {v6, v3, v0, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 524
    :cond_2f
    sget-object v16, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 526
    invoke-interface {v9}, Landroidx/compose/foundation/layout/t$n;->a()F

    .line 529
    move-result v25

    .line 530
    and-int/lit8 v4, v3, 0xe

    .line 532
    shr-int/lit8 v6, v3, 0xc

    .line 534
    and-int/lit8 v6, v6, 0x70

    .line 536
    or-int/2addr v4, v6

    .line 537
    shr-int/lit8 v6, v3, 0x3

    .line 539
    and-int/lit16 v7, v6, 0x380

    .line 541
    or-int/2addr v4, v7

    .line 542
    invoke-static {v1, v9, v8, v2, v4}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->y(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/staggeredgrid/a;

    .line 545
    move-result-object v17

    .line 546
    shr-int/lit8 v4, v3, 0x6

    .line 548
    and-int/lit8 v4, v4, 0xe

    .line 550
    or-int/lit8 v4, v4, 0x30

    .line 552
    shl-int/lit8 v7, v3, 0x6

    .line 554
    and-int/lit16 v7, v7, 0x1c00

    .line 556
    or-int/2addr v4, v7

    .line 557
    shl-int/lit8 v7, v3, 0x3

    .line 559
    const v10, 0xe000

    .line 562
    and-int/2addr v10, v7

    .line 563
    or-int/2addr v4, v10

    .line 564
    const/high16 v10, 0x70000

    .line 566
    and-int/2addr v7, v10

    .line 567
    or-int/2addr v4, v7

    .line 568
    const/high16 v7, 0x380000

    .line 570
    and-int/2addr v7, v6

    .line 571
    or-int/2addr v4, v7

    .line 572
    const/high16 v7, 0x1c00000

    .line 574
    and-int/2addr v7, v6

    .line 575
    or-int/2addr v4, v7

    .line 576
    const/high16 v7, 0xe000000

    .line 578
    and-int/2addr v6, v7

    .line 579
    or-int/2addr v4, v6

    .line 580
    shl-int/lit8 v3, v3, 0x9

    .line 582
    const/high16 v6, 0x70000000

    .line 584
    and-int/2addr v3, v6

    .line 585
    or-int v28, v4, v3

    .line 587
    shl-int/2addr v0, v5

    .line 588
    and-int/lit8 v29, v0, 0x70

    .line 590
    const/16 v30, 0x0

    .line 592
    move-object/from16 v26, p10

    .line 594
    move-object/from16 v27, v2

    .line 596
    move-object/from16 v19, v8

    .line 598
    invoke-static/range {v15 .. v30}, Landroidx/compose/foundation/lazy/staggeredgrid/a0;->b(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/lazy/staggeredgrid/a;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;FFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 601
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 604
    move-result v0

    .line 605
    if-eqz v0, :cond_30

    .line 607
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 610
    :cond_30
    move-object v6, v9

    .line 611
    move-object v3, v15

    .line 612
    move-object/from16 v2, v18

    .line 614
    move-object/from16 v4, v19

    .line 616
    move/from16 v5, v20

    .line 618
    move-object/from16 v8, v21

    .line 620
    move/from16 v9, v22

    .line 622
    move-object/from16 v10, v23

    .line 624
    move/from16 v7, v24

    .line 626
    goto :goto_23

    .line 627
    :cond_31
    move-object/from16 v27, v2

    .line 629
    invoke-interface/range {v27 .. v27}, Landroidx/compose/runtime/h0;->E()V

    .line 632
    move-object/from16 v6, p5

    .line 634
    move/from16 v9, p8

    .line 636
    move-object v2, v7

    .line 637
    move-object v3, v8

    .line 638
    move-object v4, v10

    .line 639
    move v5, v13

    .line 640
    move/from16 v7, p6

    .line 642
    move-object/from16 v8, p7

    .line 644
    move-object/from16 v10, p9

    .line 646
    :goto_23
    invoke-interface/range {v27 .. v27}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 649
    move-result-object v15

    .line 650
    if-eqz v15, :cond_32

    .line 652
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;

    .line 654
    move-object/from16 v11, p10

    .line 656
    move/from16 v13, p13

    .line 658
    invoke-direct/range {v0 .. v14}, Landroidx/compose/foundation/lazy/staggeredgrid/i;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;III)V

    .line 661
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 663
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 666
    :cond_32
    return-void
.end method

.method public static final h(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 28
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2b6f
        key = -0x843bda
        startOffset = 0x2783
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use the non deprecated overload"
    .end annotation

    .prologue
    .line 1
    move/from16 v11, p11

    .line 3
    move/from16 v12, p12

    .line 5
    const v0, -0x843bda

    .line 8
    move-object/from16 v1, p10

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v11, 0x6

    .line 16
    move-object/from16 v13, p0

    .line 18
    if-nez v2, :cond_1

    .line 20
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    const/4 v2, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v2, 0x2

    .line 29
    :goto_0
    or-int/2addr v2, v11

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v11

    .line 32
    :goto_1
    and-int/lit8 v3, v12, 0x2

    .line 34
    if-eqz v3, :cond_3

    .line 36
    or-int/lit8 v2, v2, 0x30

    .line 38
    :cond_2
    move-object/from16 v4, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v4, v11, 0x30

    .line 43
    if-nez v4, :cond_2

    .line 45
    move-object/from16 v4, p1

    .line 47
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_4

    .line 53
    const/16 v5, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v5, 0x10

    .line 58
    :goto_2
    or-int/2addr v2, v5

    .line 59
    :goto_3
    and-int/lit16 v5, v11, 0x180

    .line 61
    if-nez v5, :cond_7

    .line 63
    and-int/lit8 v5, v12, 0x4

    .line 65
    if-nez v5, :cond_5

    .line 67
    move-object/from16 v5, p2

    .line 69
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_6

    .line 75
    const/16 v6, 0x100

    .line 77
    goto :goto_4

    .line 78
    :cond_5
    move-object/from16 v5, p2

    .line 80
    :cond_6
    const/16 v6, 0x80

    .line 82
    :goto_4
    or-int/2addr v2, v6

    .line 83
    goto :goto_5

    .line 84
    :cond_7
    move-object/from16 v5, p2

    .line 86
    :goto_5
    and-int/lit8 v6, v12, 0x8

    .line 88
    if-eqz v6, :cond_9

    .line 90
    or-int/lit16 v2, v2, 0xc00

    .line 92
    :cond_8
    move-object/from16 v7, p3

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v7, v11, 0xc00

    .line 97
    if-nez v7, :cond_8

    .line 99
    move-object/from16 v7, p3

    .line 101
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 104
    move-result v8

    .line 105
    if-eqz v8, :cond_a

    .line 107
    const/16 v8, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v8, 0x400

    .line 112
    :goto_6
    or-int/2addr v2, v8

    .line 113
    :goto_7
    and-int/lit8 v8, v12, 0x10

    .line 115
    if-eqz v8, :cond_c

    .line 117
    or-int/lit16 v2, v2, 0x6000

    .line 119
    :cond_b
    move/from16 v9, p4

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v9, v11, 0x6000

    .line 124
    if-nez v9, :cond_b

    .line 126
    move/from16 v9, p4

    .line 128
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 131
    move-result v10

    .line 132
    if-eqz v10, :cond_d

    .line 134
    const/16 v10, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v10, 0x2000

    .line 139
    :goto_8
    or-int/2addr v2, v10

    .line 140
    :goto_9
    and-int/lit8 v10, v12, 0x20

    .line 142
    const/high16 v14, 0x30000

    .line 144
    if-eqz v10, :cond_f

    .line 146
    or-int/2addr v2, v14

    .line 147
    :cond_e
    move-object/from16 v14, p5

    .line 149
    goto :goto_b

    .line 150
    :cond_f
    and-int/2addr v14, v11

    .line 151
    if-nez v14, :cond_e

    .line 153
    move-object/from16 v14, p5

    .line 155
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 158
    move-result v15

    .line 159
    if-eqz v15, :cond_10

    .line 161
    const/high16 v15, 0x20000

    .line 163
    goto :goto_a

    .line 164
    :cond_10
    const/high16 v15, 0x10000

    .line 166
    :goto_a
    or-int/2addr v2, v15

    .line 167
    :goto_b
    and-int/lit8 v15, v12, 0x40

    .line 169
    const/high16 v16, 0x180000

    .line 171
    if-eqz v15, :cond_11

    .line 173
    or-int v2, v2, v16

    .line 175
    move/from16 v0, p6

    .line 177
    goto :goto_d

    .line 178
    :cond_11
    and-int v16, v11, v16

    .line 180
    move/from16 v0, p6

    .line 182
    if-nez v16, :cond_13

    .line 184
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 187
    move-result v17

    .line 188
    if-eqz v17, :cond_12

    .line 190
    const/high16 v17, 0x100000

    .line 192
    goto :goto_c

    .line 193
    :cond_12
    const/high16 v17, 0x80000

    .line 195
    :goto_c
    or-int v2, v2, v17

    .line 197
    :cond_13
    :goto_d
    const/high16 v17, 0xc00000

    .line 199
    and-int v17, v11, v17

    .line 201
    if-nez v17, :cond_16

    .line 203
    and-int/lit16 v0, v12, 0x80

    .line 205
    if-nez v0, :cond_14

    .line 207
    move-object/from16 v0, p7

    .line 209
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 212
    move-result v17

    .line 213
    if-eqz v17, :cond_15

    .line 215
    const/high16 v17, 0x800000

    .line 217
    goto :goto_e

    .line 218
    :cond_14
    move-object/from16 v0, p7

    .line 220
    :cond_15
    const/high16 v17, 0x400000

    .line 222
    :goto_e
    or-int v2, v2, v17

    .line 224
    goto :goto_f

    .line 225
    :cond_16
    move-object/from16 v0, p7

    .line 227
    :goto_f
    and-int/lit16 v0, v12, 0x100

    .line 229
    const/high16 v17, 0x6000000

    .line 231
    if-eqz v0, :cond_18

    .line 233
    or-int v2, v2, v17

    .line 235
    :cond_17
    move/from16 v17, v0

    .line 237
    move/from16 v0, p8

    .line 239
    goto :goto_11

    .line 240
    :cond_18
    and-int v17, v11, v17

    .line 242
    if-nez v17, :cond_17

    .line 244
    move/from16 v17, v0

    .line 246
    move/from16 v0, p8

    .line 248
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 251
    move-result v18

    .line 252
    if-eqz v18, :cond_19

    .line 254
    const/high16 v18, 0x4000000

    .line 256
    goto :goto_10

    .line 257
    :cond_19
    const/high16 v18, 0x2000000

    .line 259
    :goto_10
    or-int v2, v2, v18

    .line 261
    :goto_11
    const/high16 v18, 0x30000000

    .line 263
    and-int v18, v11, v18

    .line 265
    move-object/from16 v0, p9

    .line 267
    if-nez v18, :cond_1b

    .line 269
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 272
    move-result v18

    .line 273
    if-eqz v18, :cond_1a

    .line 275
    const/high16 v18, 0x20000000

    .line 277
    goto :goto_12

    .line 278
    :cond_1a
    const/high16 v18, 0x10000000

    .line 280
    :goto_12
    or-int v2, v2, v18

    .line 282
    :cond_1b
    const v18, 0x12492493

    .line 285
    and-int v0, v2, v18

    .line 287
    const/16 v18, 0x1

    .line 289
    move/from16 p10, v3

    .line 291
    const v3, 0x12492492

    .line 294
    const/4 v4, 0x0

    .line 295
    if-eq v0, v3, :cond_1c

    .line 297
    move/from16 v0, v18

    .line 299
    goto :goto_13

    .line 300
    :cond_1c
    move v0, v4

    .line 301
    :goto_13
    and-int/lit8 v3, v2, 0x1

    .line 303
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 306
    move-result v0

    .line 307
    if-eqz v0, :cond_2b

    .line 309
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 312
    and-int/lit8 v0, v11, 0x1

    .line 314
    const v3, -0x1c00001

    .line 317
    if-eqz v0, :cond_20

    .line 319
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 322
    move-result v0

    .line 323
    if-eqz v0, :cond_1d

    .line 325
    goto :goto_14

    .line 326
    :cond_1d
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 329
    and-int/lit8 v0, v12, 0x4

    .line 331
    if-eqz v0, :cond_1e

    .line 333
    and-int/lit16 v2, v2, -0x381

    .line 335
    :cond_1e
    and-int/lit16 v0, v12, 0x80

    .line 337
    if-eqz v0, :cond_1f

    .line 339
    and-int/2addr v2, v3

    .line 340
    :cond_1f
    move/from16 v19, p6

    .line 342
    move-object/from16 v20, p7

    .line 344
    move/from16 v21, p8

    .line 346
    move-object v15, v5

    .line 347
    move-object/from16 v16, v7

    .line 349
    move/from16 v17, v9

    .line 351
    move-object/from16 v18, v14

    .line 353
    const v0, -0x843bda

    .line 356
    move-object/from16 v14, p1

    .line 358
    goto/16 :goto_1a

    .line 360
    :cond_20
    :goto_14
    if-eqz p10, :cond_21

    .line 362
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 364
    goto :goto_15

    .line 365
    :cond_21
    move-object/from16 v0, p1

    .line 367
    :goto_15
    and-int/lit8 v19, v12, 0x4

    .line 369
    if-eqz v19, :cond_22

    .line 371
    const/4 v5, 0x3

    .line 372
    invoke-static {v4, v4, v1, v4, v5}, Landroidx/compose/foundation/lazy/staggeredgrid/c1;->b(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 375
    move-result-object v5

    .line 376
    and-int/lit16 v2, v2, -0x381

    .line 378
    :cond_22
    if-eqz v6, :cond_23

    .line 380
    int-to-float v6, v4

    .line 381
    invoke-static {v6}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 384
    move-result-object v6

    .line 385
    goto :goto_16

    .line 386
    :cond_23
    move-object v6, v7

    .line 387
    :goto_16
    if-eqz v8, :cond_24

    .line 389
    move v9, v4

    .line 390
    :cond_24
    if-eqz v10, :cond_25

    .line 392
    sget-object v7, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 394
    int-to-float v8, v4

    .line 395
    invoke-virtual {v7, v8}, Landroidx/compose/foundation/layout/t;->G(F)Landroidx/compose/foundation/layout/t$f;

    .line 398
    move-result-object v7

    .line 399
    goto :goto_17

    .line 400
    :cond_25
    move-object v7, v14

    .line 401
    :goto_17
    if-eqz v15, :cond_26

    .line 403
    int-to-float v8, v4

    .line 404
    goto :goto_18

    .line 405
    :cond_26
    move/from16 v8, p6

    .line 407
    :goto_18
    and-int/lit16 v10, v12, 0x80

    .line 409
    if-eqz v10, :cond_27

    .line 411
    sget-object v10, Landroidx/compose/foundation/gestures/q4;->a:Landroidx/compose/foundation/gestures/q4;

    .line 413
    const/4 v14, 0x6

    .line 414
    invoke-virtual {v10, v1, v14}, Landroidx/compose/foundation/gestures/q4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;

    .line 417
    move-result-object v10

    .line 418
    and-int/2addr v2, v3

    .line 419
    goto :goto_19

    .line 420
    :cond_27
    move-object/from16 v10, p7

    .line 422
    :goto_19
    if-eqz v17, :cond_28

    .line 424
    move-object v14, v0

    .line 425
    move-object v15, v5

    .line 426
    move-object/from16 v16, v6

    .line 428
    move/from16 v19, v8

    .line 430
    move/from16 v17, v9

    .line 432
    move-object/from16 v20, v10

    .line 434
    move/from16 v21, v18

    .line 436
    const v0, -0x843bda

    .line 439
    move-object/from16 v18, v7

    .line 441
    goto :goto_1a

    .line 442
    :cond_28
    move/from16 v21, p8

    .line 444
    move-object v14, v0

    .line 445
    move-object v15, v5

    .line 446
    move-object/from16 v16, v6

    .line 448
    move-object/from16 v18, v7

    .line 450
    move/from16 v19, v8

    .line 452
    move/from16 v17, v9

    .line 454
    move-object/from16 v20, v10

    .line 456
    const v0, -0x843bda

    .line 459
    :goto_1a
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 462
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 465
    move-result v3

    .line 466
    if-eqz v3, :cond_29

    .line 468
    const/4 v3, -0x1

    .line 469
    const-string v5, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:232)"

    .line 471
    invoke-static {v0, v2, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 474
    :cond_29
    invoke-static {v1, v4}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 477
    move-result-object v22

    .line 478
    const v0, 0xffffffe

    .line 481
    and-int v25, v2, v0

    .line 483
    shr-int/lit8 v0, v2, 0x1b

    .line 485
    and-int/lit8 v26, v0, 0xe

    .line 487
    const/16 v27, 0x0

    .line 489
    move-object/from16 v23, p9

    .line 491
    move-object/from16 v24, v1

    .line 493
    invoke-static/range {v13 .. v27}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->g(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 496
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 499
    move-result v0

    .line 500
    if-eqz v0, :cond_2a

    .line 502
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 505
    :cond_2a
    move-object v2, v14

    .line 506
    move-object v3, v15

    .line 507
    move-object/from16 v4, v16

    .line 509
    move/from16 v5, v17

    .line 511
    move-object/from16 v6, v18

    .line 513
    move/from16 v7, v19

    .line 515
    move-object/from16 v8, v20

    .line 517
    move/from16 v9, v21

    .line 519
    goto :goto_1b

    .line 520
    :cond_2b
    move-object/from16 v24, v1

    .line 522
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->E()V

    .line 525
    move-object/from16 v2, p1

    .line 527
    move-object/from16 v8, p7

    .line 529
    move-object v3, v5

    .line 530
    move-object v4, v7

    .line 531
    move v5, v9

    .line 532
    move-object v6, v14

    .line 533
    move/from16 v7, p6

    .line 535
    move/from16 v9, p8

    .line 537
    :goto_1b
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 540
    move-result-object v13

    .line 541
    if-eqz v13, :cond_2c

    .line 543
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/h;

    .line 545
    move-object/from16 v1, p0

    .line 547
    move-object/from16 v10, p9

    .line 549
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/lazy/staggeredgrid/h;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;II)V

    .line 552
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 554
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 557
    :cond_2c
    return-void
.end method

.method private static final i(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    or-int/lit8 v0, p11, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v13

    .line 7
    invoke-static/range {p12 .. p12}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v14

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move-object/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move/from16 v15, p13

    .line 35
    move-object/from16 v12, p14

    .line 37
    invoke-static/range {v1 .. v15}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->g(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final j(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    or-int/lit8 v0, p10, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v12

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object/from16 v3, p2

    .line 11
    move-object/from16 v4, p3

    .line 13
    move/from16 v5, p4

    .line 15
    move-object/from16 v6, p5

    .line 17
    move/from16 v7, p6

    .line 19
    move-object/from16 v8, p7

    .line 21
    move/from16 v9, p8

    .line 23
    move-object/from16 v10, p9

    .line 25
    move/from16 v13, p11

    .line 27
    move-object/from16 v11, p12

    .line 29
    invoke-static/range {v1 .. v13}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->h(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method public static final k(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V
    .locals 31
    .param p0    # Landroidx/compose/foundation/lazy/staggeredgrid/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/staggeredgrid/a1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x11b7
        key = -0x2281ca08
        startOffset = 0xd2b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/staggeredgrid/e1;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
            "Landroidx/compose/foundation/layout/g8;",
            "ZF",
            "Landroidx/compose/foundation/layout/t$e;",
            "Landroidx/compose/foundation/gestures/y2;",
            "Z",
            "Landroidx/compose/foundation/f5;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/staggeredgrid/o0;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v12, p12

    .line 5
    move/from16 v14, p14

    .line 7
    const v0, -0x2281ca08

    .line 10
    move-object/from16 v2, p11

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v3, v12, 0x6

    .line 18
    if-nez v3, :cond_1

    .line 20
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x2

    .line 29
    :goto_0
    or-int/2addr v3, v12

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v3, v12

    .line 32
    :goto_1
    and-int/lit8 v6, v14, 0x2

    .line 34
    if-eqz v6, :cond_3

    .line 36
    or-int/lit8 v3, v3, 0x30

    .line 38
    :cond_2
    move-object/from16 v7, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v7, v12, 0x30

    .line 43
    if-nez v7, :cond_2

    .line 45
    move-object/from16 v7, p1

    .line 47
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v8

    .line 51
    if-eqz v8, :cond_4

    .line 53
    const/16 v8, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v8, 0x10

    .line 58
    :goto_2
    or-int/2addr v3, v8

    .line 59
    :goto_3
    and-int/lit16 v8, v12, 0x180

    .line 61
    if-nez v8, :cond_7

    .line 63
    and-int/lit8 v8, v14, 0x4

    .line 65
    if-nez v8, :cond_5

    .line 67
    move-object/from16 v8, p2

    .line 69
    invoke-interface {v2, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 72
    move-result v9

    .line 73
    if-eqz v9, :cond_6

    .line 75
    const/16 v9, 0x100

    .line 77
    goto :goto_4

    .line 78
    :cond_5
    move-object/from16 v8, p2

    .line 80
    :cond_6
    const/16 v9, 0x80

    .line 82
    :goto_4
    or-int/2addr v3, v9

    .line 83
    goto :goto_5

    .line 84
    :cond_7
    move-object/from16 v8, p2

    .line 86
    :goto_5
    and-int/lit8 v9, v14, 0x8

    .line 88
    if-eqz v9, :cond_9

    .line 90
    or-int/lit16 v3, v3, 0xc00

    .line 92
    :cond_8
    move-object/from16 v10, p3

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v10, v12, 0xc00

    .line 97
    if-nez v10, :cond_8

    .line 99
    move-object/from16 v10, p3

    .line 101
    invoke-interface {v2, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 104
    move-result v11

    .line 105
    if-eqz v11, :cond_a

    .line 107
    const/16 v11, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v11, 0x400

    .line 112
    :goto_6
    or-int/2addr v3, v11

    .line 113
    :goto_7
    and-int/lit8 v11, v14, 0x10

    .line 115
    if-eqz v11, :cond_c

    .line 117
    or-int/lit16 v3, v3, 0x6000

    .line 119
    :cond_b
    move/from16 v13, p4

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v13, v12, 0x6000

    .line 124
    if-nez v13, :cond_b

    .line 126
    move/from16 v13, p4

    .line 128
    invoke-interface {v2, v13}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 131
    move-result v15

    .line 132
    if-eqz v15, :cond_d

    .line 134
    const/16 v15, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v15, 0x2000

    .line 139
    :goto_8
    or-int/2addr v3, v15

    .line 140
    :goto_9
    and-int/lit8 v15, v14, 0x20

    .line 142
    const/high16 v16, 0x30000

    .line 144
    if-eqz v15, :cond_e

    .line 146
    or-int v3, v3, v16

    .line 148
    move/from16 v5, p5

    .line 150
    goto :goto_b

    .line 151
    :cond_e
    and-int v16, v12, v16

    .line 153
    move/from16 v5, p5

    .line 155
    if-nez v16, :cond_10

    .line 157
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 160
    move-result v16

    .line 161
    if-eqz v16, :cond_f

    .line 163
    const/high16 v16, 0x20000

    .line 165
    goto :goto_a

    .line 166
    :cond_f
    const/high16 v16, 0x10000

    .line 168
    :goto_a
    or-int v3, v3, v16

    .line 170
    :cond_10
    :goto_b
    and-int/lit8 v16, v14, 0x40

    .line 172
    const/high16 v17, 0x180000

    .line 174
    if-eqz v16, :cond_11

    .line 176
    or-int v3, v3, v17

    .line 178
    move-object/from16 v0, p6

    .line 180
    goto :goto_d

    .line 181
    :cond_11
    and-int v17, v12, v17

    .line 183
    move-object/from16 v0, p6

    .line 185
    if-nez v17, :cond_13

    .line 187
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 190
    move-result v18

    .line 191
    if-eqz v18, :cond_12

    .line 193
    const/high16 v18, 0x100000

    .line 195
    goto :goto_c

    .line 196
    :cond_12
    const/high16 v18, 0x80000

    .line 198
    :goto_c
    or-int v3, v3, v18

    .line 200
    :cond_13
    :goto_d
    const/high16 v18, 0xc00000

    .line 202
    and-int v18, v12, v18

    .line 204
    if-nez v18, :cond_16

    .line 206
    and-int/lit16 v4, v14, 0x80

    .line 208
    if-nez v4, :cond_14

    .line 210
    move-object/from16 v4, p7

    .line 212
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 215
    move-result v19

    .line 216
    if-eqz v19, :cond_15

    .line 218
    const/high16 v19, 0x800000

    .line 220
    goto :goto_e

    .line 221
    :cond_14
    move-object/from16 v4, p7

    .line 223
    :cond_15
    const/high16 v19, 0x400000

    .line 225
    :goto_e
    or-int v3, v3, v19

    .line 227
    goto :goto_f

    .line 228
    :cond_16
    move-object/from16 v4, p7

    .line 230
    :goto_f
    and-int/lit16 v0, v14, 0x100

    .line 232
    const/high16 v19, 0x6000000

    .line 234
    if-eqz v0, :cond_18

    .line 236
    or-int v3, v3, v19

    .line 238
    :cond_17
    move/from16 v19, v0

    .line 240
    move/from16 v0, p8

    .line 242
    goto :goto_11

    .line 243
    :cond_18
    and-int v19, v12, v19

    .line 245
    if-nez v19, :cond_17

    .line 247
    move/from16 v19, v0

    .line 249
    move/from16 v0, p8

    .line 251
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 254
    move-result v20

    .line 255
    if-eqz v20, :cond_19

    .line 257
    const/high16 v20, 0x4000000

    .line 259
    goto :goto_10

    .line 260
    :cond_19
    const/high16 v20, 0x2000000

    .line 262
    :goto_10
    or-int v3, v3, v20

    .line 264
    :goto_11
    const/high16 v20, 0x30000000

    .line 266
    and-int v20, v12, v20

    .line 268
    if-nez v20, :cond_1c

    .line 270
    and-int/lit16 v0, v14, 0x200

    .line 272
    if-nez v0, :cond_1a

    .line 274
    move-object/from16 v0, p9

    .line 276
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 279
    move-result v20

    .line 280
    if-eqz v20, :cond_1b

    .line 282
    const/high16 v20, 0x20000000

    .line 284
    goto :goto_12

    .line 285
    :cond_1a
    move-object/from16 v0, p9

    .line 287
    :cond_1b
    const/high16 v20, 0x10000000

    .line 289
    :goto_12
    or-int v3, v3, v20

    .line 291
    goto :goto_13

    .line 292
    :cond_1c
    move-object/from16 v0, p9

    .line 294
    :goto_13
    and-int/lit8 v20, p13, 0x6

    .line 296
    move-object/from16 v0, p10

    .line 298
    if-nez v20, :cond_1e

    .line 300
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 303
    move-result v20

    .line 304
    if-eqz v20, :cond_1d

    .line 306
    const/16 v20, 0x4

    .line 308
    goto :goto_14

    .line 309
    :cond_1d
    const/16 v20, 0x2

    .line 311
    :goto_14
    or-int v20, p13, v20

    .line 313
    move/from16 v0, v20

    .line 315
    goto :goto_15

    .line 316
    :cond_1e
    move/from16 v0, p13

    .line 318
    :goto_15
    const v20, 0x12492493

    .line 321
    and-int v4, v3, v20

    .line 323
    const/16 v20, 0x1

    .line 325
    const v5, 0x12492492

    .line 328
    move/from16 p11, v6

    .line 330
    const/4 v6, 0x0

    .line 331
    if-ne v4, v5, :cond_20

    .line 333
    and-int/lit8 v4, v0, 0x3

    .line 335
    const/4 v5, 0x2

    .line 336
    if-eq v4, v5, :cond_1f

    .line 338
    goto :goto_16

    .line 339
    :cond_1f
    move v4, v6

    .line 340
    goto :goto_17

    .line 341
    :cond_20
    :goto_16
    move/from16 v4, v20

    .line 343
    :goto_17
    and-int/lit8 v5, v3, 0x1

    .line 345
    invoke-interface {v2, v4, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 348
    move-result v4

    .line 349
    if-eqz v4, :cond_31

    .line 351
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 354
    and-int/lit8 v4, v12, 0x1

    .line 356
    const/4 v5, 0x3

    .line 357
    const v18, -0x70000001

    .line 360
    const v21, -0x1c00001

    .line 363
    if-eqz v4, :cond_25

    .line 365
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 368
    move-result v4

    .line 369
    if-eqz v4, :cond_21

    .line 371
    goto :goto_18

    .line 372
    :cond_21
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 375
    and-int/lit8 v4, v14, 0x4

    .line 377
    if-eqz v4, :cond_22

    .line 379
    and-int/lit16 v3, v3, -0x381

    .line 381
    :cond_22
    and-int/lit16 v4, v14, 0x80

    .line 383
    if-eqz v4, :cond_23

    .line 385
    and-int v3, v3, v21

    .line 387
    :cond_23
    and-int/lit16 v4, v14, 0x200

    .line 389
    if-eqz v4, :cond_24

    .line 391
    and-int v3, v3, v18

    .line 393
    :cond_24
    move/from16 v24, p5

    .line 395
    move-object/from16 v21, p7

    .line 397
    move/from16 v22, p8

    .line 399
    move-object/from16 v23, p9

    .line 401
    move-object/from16 v18, v7

    .line 403
    move-object v15, v8

    .line 404
    move-object v8, v10

    .line 405
    move/from16 v20, v13

    .line 407
    move-object/from16 v10, p6

    .line 409
    goto/16 :goto_21

    .line 411
    :cond_25
    :goto_18
    if-eqz p11, :cond_26

    .line 413
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 415
    goto :goto_19

    .line 416
    :cond_26
    move-object v4, v7

    .line 417
    :goto_19
    and-int/lit8 v7, v14, 0x4

    .line 419
    if-eqz v7, :cond_27

    .line 421
    invoke-static {v6, v6, v2, v6, v5}, Landroidx/compose/foundation/lazy/staggeredgrid/c1;->b(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 424
    move-result-object v7

    .line 425
    and-int/lit16 v3, v3, -0x381

    .line 427
    goto :goto_1a

    .line 428
    :cond_27
    move-object v7, v8

    .line 429
    :goto_1a
    if-eqz v9, :cond_28

    .line 431
    int-to-float v8, v6

    .line 432
    invoke-static {v8}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 435
    move-result-object v8

    .line 436
    goto :goto_1b

    .line 437
    :cond_28
    move-object v8, v10

    .line 438
    :goto_1b
    if-eqz v11, :cond_29

    .line 440
    move v13, v6

    .line 441
    :cond_29
    if-eqz v15, :cond_2a

    .line 443
    int-to-float v9, v6

    .line 444
    goto :goto_1c

    .line 445
    :cond_2a
    move/from16 v9, p5

    .line 447
    :goto_1c
    if-eqz v16, :cond_2b

    .line 449
    sget-object v10, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 451
    int-to-float v11, v6

    .line 452
    invoke-virtual {v10, v11}, Landroidx/compose/foundation/layout/t;->G(F)Landroidx/compose/foundation/layout/t$f;

    .line 455
    move-result-object v10

    .line 456
    goto :goto_1d

    .line 457
    :cond_2b
    move-object/from16 v10, p6

    .line 459
    :goto_1d
    and-int/lit16 v11, v14, 0x80

    .line 461
    if-eqz v11, :cond_2c

    .line 463
    sget-object v11, Landroidx/compose/foundation/gestures/q4;->a:Landroidx/compose/foundation/gestures/q4;

    .line 465
    const/4 v15, 0x6

    .line 466
    invoke-virtual {v11, v2, v15}, Landroidx/compose/foundation/gestures/q4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;

    .line 469
    move-result-object v11

    .line 470
    and-int v3, v3, v21

    .line 472
    goto :goto_1e

    .line 473
    :cond_2c
    move-object/from16 v11, p7

    .line 475
    :goto_1e
    if-eqz v19, :cond_2d

    .line 477
    goto :goto_1f

    .line 478
    :cond_2d
    move/from16 v20, p8

    .line 480
    :goto_1f
    and-int/lit16 v15, v14, 0x200

    .line 482
    if-eqz v15, :cond_2e

    .line 484
    invoke-static {v2, v6}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 487
    move-result-object v6

    .line 488
    and-int v3, v3, v18

    .line 490
    move-object/from16 v18, v4

    .line 492
    move-object/from16 v23, v6

    .line 494
    :goto_20
    move-object v15, v7

    .line 495
    move/from16 v24, v9

    .line 497
    move-object/from16 v21, v11

    .line 499
    move/from16 v22, v20

    .line 501
    move/from16 v20, v13

    .line 503
    goto :goto_21

    .line 504
    :cond_2e
    move-object/from16 v23, p9

    .line 506
    move-object/from16 v18, v4

    .line 508
    goto :goto_20

    .line 509
    :goto_21
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 512
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 515
    move-result v4

    .line 516
    if-eqz v4, :cond_2f

    .line 518
    const-string v4, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:81)"

    .line 520
    const v6, -0x2281ca08

    .line 523
    invoke-static {v6, v3, v0, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 526
    :cond_2f
    sget-object v16, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 528
    invoke-interface {v10}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 531
    move-result v25

    .line 532
    and-int/lit8 v4, v3, 0xe

    .line 534
    shr-int/lit8 v6, v3, 0xf

    .line 536
    and-int/lit8 v6, v6, 0x70

    .line 538
    or-int/2addr v4, v6

    .line 539
    shr-int/lit8 v6, v3, 0x3

    .line 541
    and-int/lit16 v7, v6, 0x380

    .line 543
    or-int/2addr v4, v7

    .line 544
    invoke-static {v1, v10, v8, v2, v4}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->w(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/staggeredgrid/a;

    .line 547
    move-result-object v17

    .line 548
    shr-int/lit8 v4, v3, 0x6

    .line 550
    and-int/lit8 v4, v4, 0xe

    .line 552
    or-int/lit8 v4, v4, 0x30

    .line 554
    shl-int/lit8 v7, v3, 0x6

    .line 556
    and-int/lit16 v7, v7, 0x1c00

    .line 558
    or-int/2addr v4, v7

    .line 559
    shl-int/lit8 v7, v3, 0x3

    .line 561
    const v9, 0xe000

    .line 564
    and-int/2addr v9, v7

    .line 565
    or-int/2addr v4, v9

    .line 566
    const/high16 v9, 0x70000

    .line 568
    and-int/2addr v7, v9

    .line 569
    or-int/2addr v4, v7

    .line 570
    const/high16 v7, 0x380000

    .line 572
    and-int/2addr v7, v6

    .line 573
    or-int/2addr v4, v7

    .line 574
    const/high16 v7, 0x1c00000

    .line 576
    and-int/2addr v7, v6

    .line 577
    or-int/2addr v4, v7

    .line 578
    const/high16 v7, 0xe000000

    .line 580
    and-int/2addr v6, v7

    .line 581
    or-int/2addr v4, v6

    .line 582
    shl-int/lit8 v3, v3, 0xc

    .line 584
    const/high16 v6, 0x70000000

    .line 586
    and-int/2addr v3, v6

    .line 587
    or-int v28, v4, v3

    .line 589
    shl-int/2addr v0, v5

    .line 590
    and-int/lit8 v29, v0, 0x70

    .line 592
    const/16 v30, 0x0

    .line 594
    move-object/from16 v26, p10

    .line 596
    move-object/from16 v27, v2

    .line 598
    move-object/from16 v19, v8

    .line 600
    invoke-static/range {v15 .. v30}, Landroidx/compose/foundation/lazy/staggeredgrid/a0;->b(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/lazy/staggeredgrid/a;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;FFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 603
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 606
    move-result v0

    .line 607
    if-eqz v0, :cond_30

    .line 609
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 612
    :cond_30
    move-object v7, v10

    .line 613
    move-object v3, v15

    .line 614
    move-object/from16 v2, v18

    .line 616
    move-object/from16 v4, v19

    .line 618
    move/from16 v5, v20

    .line 620
    move-object/from16 v8, v21

    .line 622
    move/from16 v9, v22

    .line 624
    move-object/from16 v10, v23

    .line 626
    move/from16 v6, v24

    .line 628
    goto :goto_22

    .line 629
    :cond_31
    move-object/from16 v27, v2

    .line 631
    invoke-interface/range {v27 .. v27}, Landroidx/compose/runtime/h0;->E()V

    .line 634
    move/from16 v6, p5

    .line 636
    move/from16 v9, p8

    .line 638
    move-object v2, v7

    .line 639
    move-object v3, v8

    .line 640
    move-object v4, v10

    .line 641
    move v5, v13

    .line 642
    move-object/from16 v7, p6

    .line 644
    move-object/from16 v8, p7

    .line 646
    move-object/from16 v10, p9

    .line 648
    :goto_22
    invoke-interface/range {v27 .. v27}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 651
    move-result-object v15

    .line 652
    if-eqz v15, :cond_32

    .line 654
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/e;

    .line 656
    move-object/from16 v11, p10

    .line 658
    move/from16 v13, p13

    .line 660
    invoke-direct/range {v0 .. v14}, Landroidx/compose/foundation/lazy/staggeredgrid/e;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;III)V

    .line 663
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 665
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 668
    :cond_32
    return-void
.end method

.method public static final l(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 28
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1608
        key = 0x650c9692
        startOffset = 0x1215
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use the non deprecated overload"
    .end annotation

    .prologue
    .line 1
    move/from16 v11, p11

    .line 3
    move/from16 v12, p12

    .line 5
    const v0, 0x650c9692

    .line 8
    move-object/from16 v1, p10

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v11, 0x6

    .line 16
    move-object/from16 v13, p0

    .line 18
    if-nez v2, :cond_1

    .line 20
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    const/4 v2, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v2, 0x2

    .line 29
    :goto_0
    or-int/2addr v2, v11

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v11

    .line 32
    :goto_1
    and-int/lit8 v3, v12, 0x2

    .line 34
    if-eqz v3, :cond_3

    .line 36
    or-int/lit8 v2, v2, 0x30

    .line 38
    :cond_2
    move-object/from16 v4, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v4, v11, 0x30

    .line 43
    if-nez v4, :cond_2

    .line 45
    move-object/from16 v4, p1

    .line 47
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_4

    .line 53
    const/16 v5, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v5, 0x10

    .line 58
    :goto_2
    or-int/2addr v2, v5

    .line 59
    :goto_3
    and-int/lit16 v5, v11, 0x180

    .line 61
    if-nez v5, :cond_7

    .line 63
    and-int/lit8 v5, v12, 0x4

    .line 65
    if-nez v5, :cond_5

    .line 67
    move-object/from16 v5, p2

    .line 69
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_6

    .line 75
    const/16 v6, 0x100

    .line 77
    goto :goto_4

    .line 78
    :cond_5
    move-object/from16 v5, p2

    .line 80
    :cond_6
    const/16 v6, 0x80

    .line 82
    :goto_4
    or-int/2addr v2, v6

    .line 83
    goto :goto_5

    .line 84
    :cond_7
    move-object/from16 v5, p2

    .line 86
    :goto_5
    and-int/lit8 v6, v12, 0x8

    .line 88
    if-eqz v6, :cond_9

    .line 90
    or-int/lit16 v2, v2, 0xc00

    .line 92
    :cond_8
    move-object/from16 v7, p3

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v7, v11, 0xc00

    .line 97
    if-nez v7, :cond_8

    .line 99
    move-object/from16 v7, p3

    .line 101
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 104
    move-result v8

    .line 105
    if-eqz v8, :cond_a

    .line 107
    const/16 v8, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v8, 0x400

    .line 112
    :goto_6
    or-int/2addr v2, v8

    .line 113
    :goto_7
    and-int/lit8 v8, v12, 0x10

    .line 115
    if-eqz v8, :cond_c

    .line 117
    or-int/lit16 v2, v2, 0x6000

    .line 119
    :cond_b
    move/from16 v9, p4

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v9, v11, 0x6000

    .line 124
    if-nez v9, :cond_b

    .line 126
    move/from16 v9, p4

    .line 128
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 131
    move-result v10

    .line 132
    if-eqz v10, :cond_d

    .line 134
    const/16 v10, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v10, 0x2000

    .line 139
    :goto_8
    or-int/2addr v2, v10

    .line 140
    :goto_9
    and-int/lit8 v10, v12, 0x20

    .line 142
    const/high16 v14, 0x30000

    .line 144
    if-eqz v10, :cond_f

    .line 146
    or-int/2addr v2, v14

    .line 147
    :cond_e
    move/from16 v14, p5

    .line 149
    goto :goto_b

    .line 150
    :cond_f
    and-int/2addr v14, v11

    .line 151
    if-nez v14, :cond_e

    .line 153
    move/from16 v14, p5

    .line 155
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 158
    move-result v15

    .line 159
    if-eqz v15, :cond_10

    .line 161
    const/high16 v15, 0x20000

    .line 163
    goto :goto_a

    .line 164
    :cond_10
    const/high16 v15, 0x10000

    .line 166
    :goto_a
    or-int/2addr v2, v15

    .line 167
    :goto_b
    and-int/lit8 v15, v12, 0x40

    .line 169
    const/high16 v16, 0x180000

    .line 171
    if-eqz v15, :cond_11

    .line 173
    or-int v2, v2, v16

    .line 175
    move-object/from16 v0, p6

    .line 177
    goto :goto_d

    .line 178
    :cond_11
    and-int v16, v11, v16

    .line 180
    move-object/from16 v0, p6

    .line 182
    if-nez v16, :cond_13

    .line 184
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 187
    move-result v17

    .line 188
    if-eqz v17, :cond_12

    .line 190
    const/high16 v17, 0x100000

    .line 192
    goto :goto_c

    .line 193
    :cond_12
    const/high16 v17, 0x80000

    .line 195
    :goto_c
    or-int v2, v2, v17

    .line 197
    :cond_13
    :goto_d
    const/high16 v17, 0xc00000

    .line 199
    and-int v17, v11, v17

    .line 201
    if-nez v17, :cond_16

    .line 203
    and-int/lit16 v0, v12, 0x80

    .line 205
    if-nez v0, :cond_14

    .line 207
    move-object/from16 v0, p7

    .line 209
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 212
    move-result v17

    .line 213
    if-eqz v17, :cond_15

    .line 215
    const/high16 v17, 0x800000

    .line 217
    goto :goto_e

    .line 218
    :cond_14
    move-object/from16 v0, p7

    .line 220
    :cond_15
    const/high16 v17, 0x400000

    .line 222
    :goto_e
    or-int v2, v2, v17

    .line 224
    goto :goto_f

    .line 225
    :cond_16
    move-object/from16 v0, p7

    .line 227
    :goto_f
    and-int/lit16 v0, v12, 0x100

    .line 229
    const/high16 v17, 0x6000000

    .line 231
    if-eqz v0, :cond_18

    .line 233
    or-int v2, v2, v17

    .line 235
    :cond_17
    move/from16 v17, v0

    .line 237
    move/from16 v0, p8

    .line 239
    goto :goto_11

    .line 240
    :cond_18
    and-int v17, v11, v17

    .line 242
    if-nez v17, :cond_17

    .line 244
    move/from16 v17, v0

    .line 246
    move/from16 v0, p8

    .line 248
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 251
    move-result v18

    .line 252
    if-eqz v18, :cond_19

    .line 254
    const/high16 v18, 0x4000000

    .line 256
    goto :goto_10

    .line 257
    :cond_19
    const/high16 v18, 0x2000000

    .line 259
    :goto_10
    or-int v2, v2, v18

    .line 261
    :goto_11
    const/high16 v18, 0x30000000

    .line 263
    and-int v18, v11, v18

    .line 265
    move-object/from16 v0, p9

    .line 267
    if-nez v18, :cond_1b

    .line 269
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 272
    move-result v18

    .line 273
    if-eqz v18, :cond_1a

    .line 275
    const/high16 v18, 0x20000000

    .line 277
    goto :goto_12

    .line 278
    :cond_1a
    const/high16 v18, 0x10000000

    .line 280
    :goto_12
    or-int v2, v2, v18

    .line 282
    :cond_1b
    const v18, 0x12492493

    .line 285
    and-int v0, v2, v18

    .line 287
    const/16 v18, 0x1

    .line 289
    move/from16 p10, v3

    .line 291
    const v3, 0x12492492

    .line 294
    const/4 v4, 0x0

    .line 295
    if-eq v0, v3, :cond_1c

    .line 297
    move/from16 v0, v18

    .line 299
    goto :goto_13

    .line 300
    :cond_1c
    move v0, v4

    .line 301
    :goto_13
    and-int/lit8 v3, v2, 0x1

    .line 303
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 306
    move-result v0

    .line 307
    if-eqz v0, :cond_2b

    .line 309
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 312
    and-int/lit8 v0, v11, 0x1

    .line 314
    const v3, -0x1c00001

    .line 317
    if-eqz v0, :cond_20

    .line 319
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 322
    move-result v0

    .line 323
    if-eqz v0, :cond_1d

    .line 325
    goto :goto_14

    .line 326
    :cond_1d
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 329
    and-int/lit8 v0, v12, 0x4

    .line 331
    if-eqz v0, :cond_1e

    .line 333
    and-int/lit16 v2, v2, -0x381

    .line 335
    :cond_1e
    and-int/lit16 v0, v12, 0x80

    .line 337
    if-eqz v0, :cond_1f

    .line 339
    and-int/2addr v2, v3

    .line 340
    :cond_1f
    move-object/from16 v19, p6

    .line 342
    move-object/from16 v20, p7

    .line 344
    move/from16 v21, p8

    .line 346
    move-object v15, v5

    .line 347
    move-object/from16 v16, v7

    .line 349
    move/from16 v17, v9

    .line 351
    move/from16 v18, v14

    .line 353
    const v0, 0x650c9692

    .line 356
    move-object/from16 v14, p1

    .line 358
    goto/16 :goto_1a

    .line 360
    :cond_20
    :goto_14
    if-eqz p10, :cond_21

    .line 362
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 364
    goto :goto_15

    .line 365
    :cond_21
    move-object/from16 v0, p1

    .line 367
    :goto_15
    and-int/lit8 v19, v12, 0x4

    .line 369
    if-eqz v19, :cond_22

    .line 371
    const/4 v5, 0x3

    .line 372
    invoke-static {v4, v4, v1, v4, v5}, Landroidx/compose/foundation/lazy/staggeredgrid/c1;->b(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 375
    move-result-object v5

    .line 376
    and-int/lit16 v2, v2, -0x381

    .line 378
    :cond_22
    if-eqz v6, :cond_23

    .line 380
    int-to-float v6, v4

    .line 381
    invoke-static {v6}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 384
    move-result-object v6

    .line 385
    goto :goto_16

    .line 386
    :cond_23
    move-object v6, v7

    .line 387
    :goto_16
    if-eqz v8, :cond_24

    .line 389
    move v9, v4

    .line 390
    :cond_24
    if-eqz v10, :cond_25

    .line 392
    int-to-float v7, v4

    .line 393
    goto :goto_17

    .line 394
    :cond_25
    move v7, v14

    .line 395
    :goto_17
    if-eqz v15, :cond_26

    .line 397
    sget-object v8, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 399
    int-to-float v10, v4

    .line 400
    invoke-virtual {v8, v10}, Landroidx/compose/foundation/layout/t;->G(F)Landroidx/compose/foundation/layout/t$f;

    .line 403
    move-result-object v8

    .line 404
    goto :goto_18

    .line 405
    :cond_26
    move-object/from16 v8, p6

    .line 407
    :goto_18
    and-int/lit16 v10, v12, 0x80

    .line 409
    if-eqz v10, :cond_27

    .line 411
    sget-object v10, Landroidx/compose/foundation/gestures/q4;->a:Landroidx/compose/foundation/gestures/q4;

    .line 413
    const/4 v14, 0x6

    .line 414
    invoke-virtual {v10, v1, v14}, Landroidx/compose/foundation/gestures/q4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;

    .line 417
    move-result-object v10

    .line 418
    and-int/2addr v2, v3

    .line 419
    goto :goto_19

    .line 420
    :cond_27
    move-object/from16 v10, p7

    .line 422
    :goto_19
    if-eqz v17, :cond_28

    .line 424
    move-object v14, v0

    .line 425
    move-object v15, v5

    .line 426
    move-object/from16 v16, v6

    .line 428
    move-object/from16 v19, v8

    .line 430
    move/from16 v17, v9

    .line 432
    move-object/from16 v20, v10

    .line 434
    move/from16 v21, v18

    .line 436
    const v0, 0x650c9692

    .line 439
    move/from16 v18, v7

    .line 441
    goto :goto_1a

    .line 442
    :cond_28
    move/from16 v21, p8

    .line 444
    move-object v14, v0

    .line 445
    move-object v15, v5

    .line 446
    move-object/from16 v16, v6

    .line 448
    move/from16 v18, v7

    .line 450
    move-object/from16 v19, v8

    .line 452
    move/from16 v17, v9

    .line 454
    move-object/from16 v20, v10

    .line 456
    const v0, 0x650c9692

    .line 459
    :goto_1a
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 462
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 465
    move-result v3

    .line 466
    if-eqz v3, :cond_29

    .line 468
    const/4 v3, -0x1

    .line 469
    const-string v5, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:111)"

    .line 471
    invoke-static {v0, v2, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 474
    :cond_29
    invoke-static {v1, v4}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 477
    move-result-object v22

    .line 478
    const v0, 0xffffffe

    .line 481
    and-int v25, v2, v0

    .line 483
    shr-int/lit8 v0, v2, 0x1b

    .line 485
    and-int/lit8 v26, v0, 0xe

    .line 487
    const/16 v27, 0x0

    .line 489
    move-object/from16 v23, p9

    .line 491
    move-object/from16 v24, v1

    .line 493
    invoke-static/range {v13 .. v27}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->k(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 496
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 499
    move-result v0

    .line 500
    if-eqz v0, :cond_2a

    .line 502
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 505
    :cond_2a
    move-object v2, v14

    .line 506
    move-object v3, v15

    .line 507
    move-object/from16 v4, v16

    .line 509
    move/from16 v5, v17

    .line 511
    move/from16 v6, v18

    .line 513
    move-object/from16 v7, v19

    .line 515
    move-object/from16 v8, v20

    .line 517
    move/from16 v9, v21

    .line 519
    goto :goto_1b

    .line 520
    :cond_2b
    move-object/from16 v24, v1

    .line 522
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->E()V

    .line 525
    move-object/from16 v2, p1

    .line 527
    move-object/from16 v8, p7

    .line 529
    move-object v3, v5

    .line 530
    move-object v4, v7

    .line 531
    move v5, v9

    .line 532
    move v6, v14

    .line 533
    move-object/from16 v7, p6

    .line 535
    move/from16 v9, p8

    .line 537
    :goto_1b
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 540
    move-result-object v13

    .line 541
    if-eqz v13, :cond_2c

    .line 543
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/j;

    .line 545
    move-object/from16 v1, p0

    .line 547
    move-object/from16 v10, p9

    .line 549
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/lazy/staggeredgrid/j;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;II)V

    .line 552
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 554
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 557
    :cond_2c
    return-void
.end method

.method private static final m(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    or-int/lit8 v0, p11, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v13

    .line 7
    invoke-static/range {p12 .. p12}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v14

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move/from16 v5, p4

    .line 21
    move/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move-object/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move/from16 v15, p13

    .line 35
    move-object/from16 v12, p14

    .line 37
    invoke-static/range {v1 .. v15}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->k(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final n(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    or-int/lit8 v0, p10, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v12

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object/from16 v3, p2

    .line 11
    move-object/from16 v4, p3

    .line 13
    move/from16 v5, p4

    .line 15
    move/from16 v6, p5

    .line 17
    move-object/from16 v7, p6

    .line 19
    move-object/from16 v8, p7

    .line 21
    move/from16 v9, p8

    .line 23
    move-object/from16 v10, p9

    .line 25
    move/from16 v13, p11

    .line 27
    move-object/from16 v11, p12

    .line 29
    invoke-static/range {v1 .. v13}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->l(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZFLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method public static final o(Landroidx/compose/foundation/lazy/staggeredgrid/o0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    .locals 3
    .param p0    # Landroidx/compose/foundation/lazy/staggeredgrid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/lazy/staggeredgrid/o0;",
            "Ljava/util/List<",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Landroidx/compose/foundation/lazy/staggeredgrid/f1;",
            ">;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/lazy/staggeredgrid/x;",
            "-TT;-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 5
    move-result p1

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz p2, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/foundation/lazy/staggeredgrid/k$c;

    .line 11
    invoke-direct {v2, p2, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$c;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;)V

    .line 14
    move-object p2, v2

    .line 15
    :goto_0
    move-object v2, p3

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    move-object p2, v1

    .line 18
    goto :goto_0

    .line 19
    :goto_1
    new-instance p3, Landroidx/compose/foundation/lazy/staggeredgrid/k$d;

    .line 21
    invoke-direct {p3, v2, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$d;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;)V

    .line 24
    if-eqz p4, :cond_1

    .line 26
    new-instance v1, Landroidx/compose/foundation/lazy/staggeredgrid/k$e;

    .line 28
    invoke-direct {v1, p4, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$e;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;)V

    .line 31
    :cond_1
    move-object p4, v1

    .line 32
    new-instance v1, Landroidx/compose/foundation/lazy/staggeredgrid/k$f;

    .line 34
    invoke-direct {v1, p5, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$f;-><init>(Lkotlin/jvm/functions/Function4;Ljava/util/List;)V

    .line 37
    new-instance p5, Landroidx/compose/runtime/internal/z;

    .line 39
    const v0, -0x13f780b2

    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-direct {p5, v0, v2, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 46
    invoke-interface/range {p0 .. p5}, Landroidx/compose/foundation/lazy/staggeredgrid/o0;->j(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 49
    return-void
.end method

.method public static final p(Landroidx/compose/foundation/lazy/staggeredgrid/o0;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    .locals 3
    .param p0    # Landroidx/compose/foundation/lazy/staggeredgrid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/lazy/staggeredgrid/o0;",
            "[TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Landroidx/compose/foundation/lazy/staggeredgrid/f1;",
            ">;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/lazy/staggeredgrid/x;",
            "-TT;-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    array-length p1, v0

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 6
    new-instance v2, Landroidx/compose/foundation/lazy/staggeredgrid/k$h;

    .line 8
    invoke-direct {v2, p2, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$h;-><init>(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;)V

    .line 11
    move-object p2, v2

    .line 12
    :goto_0
    move-object v2, p3

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    move-object p2, v1

    .line 15
    goto :goto_0

    .line 16
    :goto_1
    new-instance p3, Landroidx/compose/foundation/lazy/staggeredgrid/k$i;

    .line 18
    invoke-direct {p3, v2, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$i;-><init>(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;)V

    .line 21
    if-eqz p4, :cond_1

    .line 23
    new-instance v1, Landroidx/compose/foundation/lazy/staggeredgrid/k$j;

    .line 25
    invoke-direct {v1, p4, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$j;-><init>(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;)V

    .line 28
    :cond_1
    move-object p4, v1

    .line 29
    new-instance v1, Landroidx/compose/foundation/lazy/staggeredgrid/k$a;

    .line 31
    invoke-direct {v1, p5, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$a;-><init>(Lkotlin/jvm/functions/Function4;[Ljava/lang/Object;)V

    .line 34
    new-instance p5, Landroidx/compose/runtime/internal/z;

    .line 36
    const v0, -0x69db5f53

    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-direct {p5, v0, v2, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 43
    invoke-interface/range {p0 .. p5}, Landroidx/compose/foundation/lazy/staggeredgrid/o0;->j(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 46
    return-void
.end method

.method public static q(Landroidx/compose/foundation/lazy/staggeredgrid/o0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;ILjava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p7, :cond_0

    .line 6
    move-object p2, v0

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x4

    .line 9
    if-eqz p7, :cond_1

    .line 11
    sget-object p3, Landroidx/compose/foundation/lazy/staggeredgrid/k$b;->a:Landroidx/compose/foundation/lazy/staggeredgrid/k$b;

    .line 13
    :cond_1
    and-int/lit8 p6, p6, 0x8

    .line 15
    if-eqz p6, :cond_2

    .line 17
    move-object p4, v0

    .line 18
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    move-result v2

    .line 22
    if-eqz p2, :cond_3

    .line 24
    new-instance p6, Landroidx/compose/foundation/lazy/staggeredgrid/k$c;

    .line 26
    invoke-direct {p6, p2, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$c;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;)V

    .line 29
    move-object v3, p6

    .line 30
    goto :goto_0

    .line 31
    :cond_3
    move-object v3, v0

    .line 32
    :goto_0
    new-instance v4, Landroidx/compose/foundation/lazy/staggeredgrid/k$d;

    .line 34
    invoke-direct {v4, p3, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$d;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;)V

    .line 37
    if-eqz p4, :cond_4

    .line 39
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/k$e;

    .line 41
    invoke-direct {v0, p4, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$e;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;)V

    .line 44
    :cond_4
    move-object v5, v0

    .line 45
    new-instance p2, Landroidx/compose/foundation/lazy/staggeredgrid/k$f;

    .line 47
    invoke-direct {p2, p5, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$f;-><init>(Lkotlin/jvm/functions/Function4;Ljava/util/List;)V

    .line 50
    new-instance v6, Landroidx/compose/runtime/internal/z;

    .line 52
    const p1, -0x13f780b2

    .line 55
    const/4 p3, 0x1

    .line 56
    invoke-direct {v6, p1, p3, p2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 59
    move-object v1, p0

    .line 60
    invoke-interface/range {v1 .. v6}, Landroidx/compose/foundation/lazy/staggeredgrid/o0;->j(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 63
    return-void
.end method

.method public static r(Landroidx/compose/foundation/lazy/staggeredgrid/o0;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;ILjava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p7, :cond_0

    .line 6
    move-object p2, v0

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x4

    .line 9
    if-eqz p7, :cond_1

    .line 11
    sget-object p3, Landroidx/compose/foundation/lazy/staggeredgrid/k$g;->a:Landroidx/compose/foundation/lazy/staggeredgrid/k$g;

    .line 13
    :cond_1
    and-int/lit8 p6, p6, 0x8

    .line 15
    if-eqz p6, :cond_2

    .line 17
    move-object p4, v0

    .line 18
    :cond_2
    array-length v2, p1

    .line 19
    if-eqz p2, :cond_3

    .line 21
    new-instance p6, Landroidx/compose/foundation/lazy/staggeredgrid/k$h;

    .line 23
    invoke-direct {p6, p2, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$h;-><init>(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;)V

    .line 26
    move-object v3, p6

    .line 27
    goto :goto_0

    .line 28
    :cond_3
    move-object v3, v0

    .line 29
    :goto_0
    new-instance v4, Landroidx/compose/foundation/lazy/staggeredgrid/k$i;

    .line 31
    invoke-direct {v4, p3, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$i;-><init>(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;)V

    .line 34
    if-eqz p4, :cond_4

    .line 36
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/k$j;

    .line 38
    invoke-direct {v0, p4, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$j;-><init>(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;)V

    .line 41
    :cond_4
    move-object v5, v0

    .line 42
    new-instance p2, Landroidx/compose/foundation/lazy/staggeredgrid/k$a;

    .line 44
    invoke-direct {p2, p5, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$a;-><init>(Lkotlin/jvm/functions/Function4;[Ljava/lang/Object;)V

    .line 47
    new-instance v6, Landroidx/compose/runtime/internal/z;

    .line 49
    const p1, -0x69db5f53

    .line 52
    const/4 p3, 0x1

    .line 53
    invoke-direct {v6, p1, p3, p2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 56
    move-object v1, p0

    .line 57
    invoke-interface/range {v1 .. v6}, Landroidx/compose/foundation/lazy/staggeredgrid/o0;->j(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 60
    return-void
.end method

.method public static final s(Landroidx/compose/foundation/lazy/staggeredgrid/o0;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V
    .locals 3
    .param p0    # Landroidx/compose/foundation/lazy/staggeredgrid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/lazy/staggeredgrid/o0;",
            "Ljava/util/List<",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;",
            "Landroidx/compose/foundation/lazy/staggeredgrid/f1;",
            ">;",
            "Lkotlin/jvm/functions/Function5<",
            "-",
            "Landroidx/compose/foundation/lazy/staggeredgrid/x;",
            "-",
            "Ljava/lang/Integer;",
            "-TT;-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 5
    move-result p1

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz p2, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/foundation/lazy/staggeredgrid/k$m;

    .line 11
    invoke-direct {v2, p2, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$m;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 14
    move-object p2, v2

    .line 15
    :goto_0
    move-object v2, p3

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    move-object p2, v1

    .line 18
    goto :goto_0

    .line 19
    :goto_1
    new-instance p3, Landroidx/compose/foundation/lazy/staggeredgrid/k$n;

    .line 21
    invoke-direct {p3, v2, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$n;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 24
    if-eqz p4, :cond_1

    .line 26
    new-instance v1, Landroidx/compose/foundation/lazy/staggeredgrid/k$o;

    .line 28
    invoke-direct {v1, p4, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$o;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 31
    :cond_1
    move-object p4, v1

    .line 32
    new-instance v1, Landroidx/compose/foundation/lazy/staggeredgrid/k$p;

    .line 34
    invoke-direct {v1, p5, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$p;-><init>(Lkotlin/jvm/functions/Function5;Ljava/util/List;)V

    .line 37
    new-instance p5, Landroidx/compose/runtime/internal/z;

    .line 39
    const v0, -0x5768657b

    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-direct {p5, v0, v2, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 46
    invoke-interface/range {p0 .. p5}, Landroidx/compose/foundation/lazy/staggeredgrid/o0;->j(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 49
    return-void
.end method

.method public static final t(Landroidx/compose/foundation/lazy/staggeredgrid/o0;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V
    .locals 3
    .param p0    # Landroidx/compose/foundation/lazy/staggeredgrid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # [Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/foundation/lazy/staggeredgrid/o0;",
            "[TT;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;",
            "Landroidx/compose/foundation/lazy/staggeredgrid/f1;",
            ">;",
            "Lkotlin/jvm/functions/Function5<",
            "-",
            "Landroidx/compose/foundation/lazy/staggeredgrid/x;",
            "-",
            "Ljava/lang/Integer;",
            "-TT;-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    array-length p1, v0

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 6
    new-instance v2, Landroidx/compose/foundation/lazy/staggeredgrid/k$r;

    .line 8
    invoke-direct {v2, p2, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$r;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 11
    move-object p2, v2

    .line 12
    :goto_0
    move-object v2, p3

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    move-object p2, v1

    .line 15
    goto :goto_0

    .line 16
    :goto_1
    new-instance p3, Landroidx/compose/foundation/lazy/staggeredgrid/k$s;

    .line 18
    invoke-direct {p3, v2, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$s;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 21
    if-eqz p4, :cond_1

    .line 23
    new-instance v1, Landroidx/compose/foundation/lazy/staggeredgrid/k$t;

    .line 25
    invoke-direct {v1, p4, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$t;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 28
    :cond_1
    move-object p4, v1

    .line 29
    new-instance v1, Landroidx/compose/foundation/lazy/staggeredgrid/k$k;

    .line 31
    invoke-direct {v1, p5, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k$k;-><init>(Lkotlin/jvm/functions/Function5;[Ljava/lang/Object;)V

    .line 34
    new-instance p5, Landroidx/compose/runtime/internal/z;

    .line 36
    const v0, 0x1961e84e

    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-direct {p5, v0, v2, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 43
    invoke-interface/range {p0 .. p5}, Landroidx/compose/foundation/lazy/staggeredgrid/o0;->j(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 46
    return-void
.end method

.method public static u(Landroidx/compose/foundation/lazy/staggeredgrid/o0;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;ILjava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p7, :cond_0

    .line 6
    move-object p2, v0

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x4

    .line 9
    if-eqz p7, :cond_1

    .line 11
    sget-object p3, Landroidx/compose/foundation/lazy/staggeredgrid/k$l;->a:Landroidx/compose/foundation/lazy/staggeredgrid/k$l;

    .line 13
    :cond_1
    and-int/lit8 p6, p6, 0x8

    .line 15
    if-eqz p6, :cond_2

    .line 17
    move-object p4, v0

    .line 18
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    move-result v2

    .line 22
    if-eqz p2, :cond_3

    .line 24
    new-instance p6, Landroidx/compose/foundation/lazy/staggeredgrid/k$m;

    .line 26
    invoke-direct {p6, p2, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$m;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 29
    move-object v3, p6

    .line 30
    goto :goto_0

    .line 31
    :cond_3
    move-object v3, v0

    .line 32
    :goto_0
    new-instance v4, Landroidx/compose/foundation/lazy/staggeredgrid/k$n;

    .line 34
    invoke-direct {v4, p3, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$n;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 37
    if-eqz p4, :cond_4

    .line 39
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/k$o;

    .line 41
    invoke-direct {v0, p4, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$o;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 44
    :cond_4
    move-object v5, v0

    .line 45
    new-instance p2, Landroidx/compose/foundation/lazy/staggeredgrid/k$p;

    .line 47
    invoke-direct {p2, p5, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$p;-><init>(Lkotlin/jvm/functions/Function5;Ljava/util/List;)V

    .line 50
    new-instance v6, Landroidx/compose/runtime/internal/z;

    .line 52
    const p1, -0x5768657b

    .line 55
    const/4 p3, 0x1

    .line 56
    invoke-direct {v6, p1, p3, p2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 59
    move-object v1, p0

    .line 60
    invoke-interface/range {v1 .. v6}, Landroidx/compose/foundation/lazy/staggeredgrid/o0;->j(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 63
    return-void
.end method

.method public static v(Landroidx/compose/foundation/lazy/staggeredgrid/o0;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;ILjava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p7, :cond_0

    .line 6
    move-object p2, v0

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x4

    .line 9
    if-eqz p7, :cond_1

    .line 11
    sget-object p3, Landroidx/compose/foundation/lazy/staggeredgrid/k$q;->a:Landroidx/compose/foundation/lazy/staggeredgrid/k$q;

    .line 13
    :cond_1
    and-int/lit8 p6, p6, 0x8

    .line 15
    if-eqz p6, :cond_2

    .line 17
    move-object p4, v0

    .line 18
    :cond_2
    array-length v2, p1

    .line 19
    if-eqz p2, :cond_3

    .line 21
    new-instance p6, Landroidx/compose/foundation/lazy/staggeredgrid/k$r;

    .line 23
    invoke-direct {p6, p2, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$r;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 26
    move-object v3, p6

    .line 27
    goto :goto_0

    .line 28
    :cond_3
    move-object v3, v0

    .line 29
    :goto_0
    new-instance v4, Landroidx/compose/foundation/lazy/staggeredgrid/k$s;

    .line 31
    invoke-direct {v4, p3, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$s;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 34
    if-eqz p4, :cond_4

    .line 36
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/k$t;

    .line 38
    invoke-direct {v0, p4, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$t;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 41
    :cond_4
    move-object v5, v0

    .line 42
    new-instance p2, Landroidx/compose/foundation/lazy/staggeredgrid/k$k;

    .line 44
    invoke-direct {p2, p5, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k$k;-><init>(Lkotlin/jvm/functions/Function5;[Ljava/lang/Object;)V

    .line 47
    new-instance v6, Landroidx/compose/runtime/internal/z;

    .line 49
    const p1, 0x1961e84e

    .line 52
    const/4 p3, 0x1

    .line 53
    invoke-direct {v6, p1, p3, p2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 56
    move-object v1, p0

    .line 57
    invoke-interface/range {v1 .. v6}, Landroidx/compose/foundation/lazy/staggeredgrid/o0;->j(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 60
    return-void
.end method

.method private static final w(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/staggeredgrid/a;
    .locals 5
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1ba3
        key = -0x4b860ee9
        startOffset = 0x1661
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.foundation.lazy.staggeredgrid.rememberColumnSlots (LazyStaggeredGridDsl.kt:134)"

    .line 9
    const v1, -0x4b860ee9

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p4, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 v0, p4, 0xe

    .line 18
    xor-int/lit8 v0, v0, 0x6

    .line 20
    const/4 v1, 0x4

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x1

    .line 23
    if-le v0, v1, :cond_1

    .line 25
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2

    .line 31
    :cond_1
    and-int/lit8 v0, p4, 0x6

    .line 33
    if-ne v0, v1, :cond_3

    .line 35
    :cond_2
    move v0, v3

    .line 36
    goto :goto_0

    .line 37
    :cond_3
    move v0, v2

    .line 38
    :goto_0
    and-int/lit8 v1, p4, 0x70

    .line 40
    xor-int/lit8 v1, v1, 0x30

    .line 42
    const/16 v4, 0x20

    .line 44
    if-le v1, v4, :cond_4

    .line 46
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 52
    :cond_4
    and-int/lit8 v1, p4, 0x30

    .line 54
    if-ne v1, v4, :cond_6

    .line 56
    :cond_5
    move v1, v3

    .line 57
    goto :goto_1

    .line 58
    :cond_6
    move v1, v2

    .line 59
    :goto_1
    or-int/2addr v0, v1

    .line 60
    and-int/lit16 v1, p4, 0x380

    .line 62
    xor-int/lit16 v1, v1, 0x180

    .line 64
    const/16 v4, 0x100

    .line 66
    if-le v1, v4, :cond_7

    .line 68
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_8

    .line 74
    :cond_7
    and-int/lit16 p4, p4, 0x180

    .line 76
    if-ne p4, v4, :cond_9

    .line 78
    :cond_8
    move v2, v3

    .line 79
    :cond_9
    or-int p4, v0, v2

    .line 81
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 84
    move-result-object v0

    .line 85
    if-nez p4, :cond_a

    .line 87
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 89
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 92
    move-result-object p4

    .line 93
    if-ne v0, p4, :cond_b

    .line 95
    :cond_a
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/u0;

    .line 97
    new-instance p4, Landroidx/compose/foundation/lazy/staggeredgrid/f;

    .line 99
    invoke-direct {p4, p2, p0, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/f;-><init>(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$e;)V

    .line 102
    invoke-direct {v0, p4}, Landroidx/compose/foundation/lazy/staggeredgrid/u0;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 105
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 108
    :cond_b
    check-cast v0, Landroidx/compose/foundation/lazy/staggeredgrid/a;

    .line 110
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 113
    move-result p0

    .line 114
    if-eqz p0, :cond_c

    .line 116
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 119
    :cond_c
    return-object v0
.end method

.method private static final x(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/staggeredgrid/v0;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p4}, Landroidx/compose/ui/unit/c;->x()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 8
    move-result v0

    .line 9
    const v1, 0x7fffffff

    .line 12
    if-eq v0, v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v0, "LazyVerticalStaggeredGrid\'s width should be bound by parent."

    .line 17
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 20
    :goto_0
    sget-object v5, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 22
    invoke-static {p0, v5}, Landroidx/compose/foundation/layout/d8;->o(Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/unit/x;)F

    .line 25
    move-result v0

    .line 26
    invoke-static {p0, v5}, Landroidx/compose/foundation/layout/d8;->n(Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/unit/x;)F

    .line 29
    move-result p0

    .line 30
    add-float/2addr p0, v0

    .line 31
    invoke-virtual {p4}, Landroidx/compose/ui/unit/c;->x()J

    .line 34
    move-result-wide v0

    .line 35
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 38
    move-result p4

    .line 39
    invoke-interface {p3, p0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 42
    move-result p0

    .line 43
    sub-int v3, p4, p0

    .line 45
    invoke-interface {p2}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 48
    move-result p0

    .line 49
    invoke-interface {p3, p0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 52
    move-result p0

    .line 53
    invoke-interface {p1, p3, v3, p0}, Landroidx/compose/foundation/lazy/staggeredgrid/e1;->a(Landroidx/compose/ui/unit/e;II)[I

    .line 56
    move-result-object v4

    .line 57
    array-length p0, v4

    .line 58
    new-array v6, p0, [I

    .line 60
    move-object v1, p2

    .line 61
    move-object v2, p3

    .line 62
    invoke-interface/range {v1 .. v6}, Landroidx/compose/foundation/layout/t$e;->c(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V

    .line 65
    new-instance p0, Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 67
    invoke-direct {p0, v6, v4}, Landroidx/compose/foundation/lazy/staggeredgrid/v0;-><init>([I[I)V

    .line 70
    return-object p0
.end method

.method private static final y(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/staggeredgrid/a;
    .locals 5
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x300f
        key = -0x5b564f4d
        startOffset = 0x2bc5
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.foundation.lazy.staggeredgrid.rememberRowSlots (LazyStaggeredGridDsl.kt:255)"

    .line 9
    const v1, -0x5b564f4d

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p4, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 v0, p4, 0xe

    .line 18
    xor-int/lit8 v0, v0, 0x6

    .line 20
    const/4 v1, 0x4

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x1

    .line 23
    if-le v0, v1, :cond_1

    .line 25
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2

    .line 31
    :cond_1
    and-int/lit8 v0, p4, 0x6

    .line 33
    if-ne v0, v1, :cond_3

    .line 35
    :cond_2
    move v0, v3

    .line 36
    goto :goto_0

    .line 37
    :cond_3
    move v0, v2

    .line 38
    :goto_0
    and-int/lit8 v1, p4, 0x70

    .line 40
    xor-int/lit8 v1, v1, 0x30

    .line 42
    const/16 v4, 0x20

    .line 44
    if-le v1, v4, :cond_4

    .line 46
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 52
    :cond_4
    and-int/lit8 v1, p4, 0x30

    .line 54
    if-ne v1, v4, :cond_6

    .line 56
    :cond_5
    move v1, v3

    .line 57
    goto :goto_1

    .line 58
    :cond_6
    move v1, v2

    .line 59
    :goto_1
    or-int/2addr v0, v1

    .line 60
    and-int/lit16 v1, p4, 0x380

    .line 62
    xor-int/lit16 v1, v1, 0x180

    .line 64
    const/16 v4, 0x100

    .line 66
    if-le v1, v4, :cond_7

    .line 68
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_8

    .line 74
    :cond_7
    and-int/lit16 p4, p4, 0x180

    .line 76
    if-ne p4, v4, :cond_9

    .line 78
    :cond_8
    move v2, v3

    .line 79
    :cond_9
    or-int p4, v0, v2

    .line 81
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 84
    move-result-object v0

    .line 85
    if-nez p4, :cond_a

    .line 87
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 89
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 92
    move-result-object p4

    .line 93
    if-ne v0, p4, :cond_b

    .line 95
    :cond_a
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/u0;

    .line 97
    new-instance p4, Landroidx/compose/foundation/lazy/staggeredgrid/g;

    .line 99
    invoke-direct {p4, p2, p0, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/g;-><init>(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$n;)V

    .line 102
    invoke-direct {v0, p4}, Landroidx/compose/foundation/lazy/staggeredgrid/u0;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 105
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 108
    :cond_b
    check-cast v0, Landroidx/compose/foundation/lazy/staggeredgrid/a;

    .line 110
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 113
    move-result p0

    .line 114
    if-eqz p0, :cond_c

    .line 116
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 119
    :cond_c
    return-object v0
.end method

.method private static final z(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/staggeredgrid/v0;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p4}, Landroidx/compose/ui/unit/c;->x()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 8
    move-result v0

    .line 9
    const v1, 0x7fffffff

    .line 12
    if-eq v0, v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v0, "LazyHorizontalStaggeredGrid\'s height should be bound by parent."

    .line 17
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 20
    :goto_0
    invoke-interface {p0}, Landroidx/compose/foundation/layout/g8;->d()F

    .line 23
    move-result v0

    .line 24
    invoke-interface {p0}, Landroidx/compose/foundation/layout/g8;->a()F

    .line 27
    move-result p0

    .line 28
    add-float/2addr p0, v0

    .line 29
    invoke-virtual {p4}, Landroidx/compose/ui/unit/c;->x()J

    .line 32
    move-result-wide v0

    .line 33
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 36
    move-result p4

    .line 37
    invoke-interface {p3, p0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 40
    move-result p0

    .line 41
    sub-int/2addr p4, p0

    .line 42
    invoke-interface {p2}, Landroidx/compose/foundation/layout/t$n;->a()F

    .line 45
    move-result p0

    .line 46
    invoke-interface {p3, p0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 49
    move-result p0

    .line 50
    invoke-interface {p1, p3, p4, p0}, Landroidx/compose/foundation/lazy/staggeredgrid/e1;->a(Landroidx/compose/ui/unit/e;II)[I

    .line 53
    move-result-object p0

    .line 54
    array-length p1, p0

    .line 55
    new-array p1, p1, [I

    .line 57
    invoke-interface {p2, p3, p4, p0, p1}, Landroidx/compose/foundation/layout/t$n;->f(Landroidx/compose/ui/unit/e;I[I[I)V

    .line 60
    new-instance p2, Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 62
    invoke-direct {p2, p1, p0}, Landroidx/compose/foundation/lazy/staggeredgrid/v0;-><init>([I[I)V

    .line 65
    return-object p2
.end method
