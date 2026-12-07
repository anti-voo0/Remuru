.class public final Landroidx/compose/foundation/lazy/grid/p;
.super Ljava/lang/Object;
.source "LazyGridDsl.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,653:1\n118#2:654\n118#2:655\n118#2:656\n118#2:657\n1047#3,6:658\n1047#3,6:664\n1#4:670\n97#5,4:671\n97#5,4:675\n*S KotlinDebug\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n71#1:654\n103#1:655\n160#1:656\n192#1:657\n222#1:658,6\n246#1:664,6\n224#1:671,4\n248#1:675,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0005\u001a\u008c\u0001\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00082\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u00a2\u0006\u0002\u0008\u0016H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u0080\u0001\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00082\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u00a2\u0006\u0002\u0008\u0016H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a\u008c\u0001\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00082\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u00a2\u0006\u0002\u0008\u0016H\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a\u0080\u0001\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00082\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u00a2\u0006\u0002\u0008\u0016H\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 \u001a\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000cH\u0003\u00a2\u0006\u0004\u0008\"\u0010#\u001a\u001f\u0010$\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0003\u00a2\u0006\u0004\u0008$\u0010%\u001a-\u0010+\u001a\u0008\u0012\u0004\u0012\u00020&0*2\u0006\u0010\'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008+\u0010,\u001a\u00dd\u0001\u0010<\u001a\u00020\u0015\"\u0004\u0008\u0000\u0010-*\u00020\u00142\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00028\u00000*2%\u0008\n\u00103\u001a\u001f\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u000202\u0018\u00010\u001320\u0008\n\u00107\u001a*\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u000206\u0018\u000104\u00a2\u0006\u0002\u0008\u00162%\u0008\n\u00108\u001a\u001f\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0006\u0012\u0004\u0018\u0001020\u001323\u0008\u0004\u0010;\u001a-\u0012\u0004\u0012\u000209\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u00020\u001504\u00a2\u0006\u0002\u0008:\u00a2\u0006\u0002\u0008\u0016H\u0087\u0008\u00a2\u0006\u0004\u0008<\u0010=\u001a\u00b1\u0002\u0010@\u001a\u00020\u0015\"\u0004\u0008\u0000\u0010-*\u00020\u00142\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00028\u00000*2:\u0008\n\u00103\u001a4\u0012\u0013\u0012\u00110&\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(>\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u000202\u0018\u0001042E\u0008\n\u00107\u001a?\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00110&\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(>\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u000206\u0018\u00010?\u00a2\u0006\u0002\u0008\u00162:\u0008\u0006\u00108\u001a4\u0012\u0013\u0012\u00110&\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(>\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0006\u0012\u0004\u0018\u000102042H\u0008\u0004\u0010;\u001aB\u0012\u0004\u0012\u000209\u0012\u0013\u0012\u00110&\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(>\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u00020\u00150?\u00a2\u0006\u0002\u0008:\u00a2\u0006\u0002\u0008\u0016H\u0087\u0008\u00a2\u0006\u0004\u0008@\u0010A\u001a\u00dd\u0001\u0010C\u001a\u00020\u0015\"\u0004\u0008\u0000\u0010-*\u00020\u00142\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00028\u00000B2%\u0008\n\u00103\u001a\u001f\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u000202\u0018\u00010\u001320\u0008\n\u00107\u001a*\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u000206\u0018\u000104\u00a2\u0006\u0002\u0008\u00162%\u0008\n\u00108\u001a\u001f\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0006\u0012\u0004\u0018\u0001020\u001323\u0008\u0004\u0010;\u001a-\u0012\u0004\u0012\u000209\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u00020\u001504\u00a2\u0006\u0002\u0008:\u00a2\u0006\u0002\u0008\u0016H\u0087\u0008\u00a2\u0006\u0004\u0008C\u0010D\u001a\u00b1\u0002\u0010E\u001a\u00020\u0015\"\u0004\u0008\u0000\u0010-*\u00020\u00142\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00028\u00000B2:\u0008\n\u00103\u001a4\u0012\u0013\u0012\u00110&\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(>\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u000202\u0018\u0001042E\u0008\n\u00107\u001a?\u0012\u0004\u0012\u000205\u0012\u0013\u0012\u00110&\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(>\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u000206\u0018\u00010?\u00a2\u0006\u0002\u0008\u00162:\u0008\u0006\u00108\u001a4\u0012\u0013\u0012\u00110&\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(>\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0006\u0012\u0004\u0018\u000102042H\u0008\u0004\u0010;\u001aB\u0012\u0004\u0012\u000209\u0012\u0013\u0012\u00110&\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(>\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008/\u0012\u0008\u00080\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u00020\u00150?\u00a2\u0006\u0002\u0008:\u00a2\u0006\u0002\u0008\u0016H\u0087\u0008\u00a2\u0006\u0004\u0008E\u0010F\u00a8\u0006G"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/grid/b;",
        "columns",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/foundation/lazy/grid/y1;",
        "state",
        "Landroidx/compose/foundation/layout/g8;",
        "contentPadding",
        "",
        "reverseLayout",
        "Landroidx/compose/foundation/layout/t$n;",
        "verticalArrangement",
        "Landroidx/compose/foundation/layout/t$e;",
        "horizontalArrangement",
        "Landroidx/compose/foundation/gestures/y2;",
        "flingBehavior",
        "userScrollEnabled",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/lazy/grid/g1;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "k",
        "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V",
        "l",
        "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "rows",
        "g",
        "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V",
        "h",
        "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/lazy/grid/m1;",
        "y",
        "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/grid/m1;",
        "A",
        "(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/grid/m1;",
        "",
        "gridSize",
        "slotCount",
        "spacing",
        "",
        "p",
        "(III)Ljava/util/List;",
        "T",
        "items",
        "Lkotlin/ParameterName;",
        "name",
        "item",
        "",
        "key",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/lazy/grid/i0;",
        "Landroidx/compose/foundation/lazy/grid/c;",
        "span",
        "contentType",
        "Landroidx/compose/foundation/lazy/grid/g0;",
        "Landroidx/compose/runtime/q;",
        "itemContent",
        "q",
        "(Landroidx/compose/foundation/lazy/grid/g1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V",
        "index",
        "Lkotlin/Function3;",
        "u",
        "(Landroidx/compose/foundation/lazy/grid/g1;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V",
        "",
        "r",
        "(Landroidx/compose/foundation/lazy/grid/g1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V",
        "v",
        "(Landroidx/compose/foundation/lazy/grid/g1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V",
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
        "SMAP\nLazyGridDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,653:1\n118#2:654\n118#2:655\n118#2:656\n118#2:657\n1047#3,6:658\n1047#3,6:664\n1#4:670\n97#5,4:671\n97#5,4:675\n*S KotlinDebug\n*F\n+ 1 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n71#1:654\n103#1:655\n160#1:656\n192#1:657\n222#1:658,6\n246#1:664,6\n224#1:671,4\n248#1:675,4\n*E\n"
    }
.end annotation


# direct methods
.method private static final A(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/grid/m1;
    .locals 5
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2c71
        key = -0x8fd4d60
        startOffset = 0x2911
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
    const-string v0, "androidx.compose.foundation.lazy.grid.rememberRowHeightSums (LazyGridDsl.kt:245)"

    .line 9
    const v1, -0x8fd4d60

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 v0, p3, 0xe

    .line 18
    xor-int/lit8 v0, v0, 0x6

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x1

    .line 22
    const/4 v3, 0x4

    .line 23
    if-le v0, v3, :cond_1

    .line 25
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2

    .line 31
    :cond_1
    and-int/lit8 v0, p3, 0x6

    .line 33
    if-ne v0, v3, :cond_3

    .line 35
    :cond_2
    move v0, v2

    .line 36
    goto :goto_0

    .line 37
    :cond_3
    move v0, v1

    .line 38
    :goto_0
    and-int/lit8 v3, p3, 0x70

    .line 40
    xor-int/lit8 v3, v3, 0x30

    .line 42
    const/16 v4, 0x20

    .line 44
    if-le v3, v4, :cond_4

    .line 46
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_5

    .line 52
    :cond_4
    and-int/lit8 p3, p3, 0x30

    .line 54
    if-ne p3, v4, :cond_6

    .line 56
    :cond_5
    move v1, v2

    .line 57
    :cond_6
    or-int p3, v0, v1

    .line 59
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 62
    move-result-object v0

    .line 63
    if-nez p3, :cond_7

    .line 65
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 67
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 70
    move-result-object p3

    .line 71
    if-ne v0, p3, :cond_8

    .line 73
    :cond_7
    new-instance v0, Landroidx/compose/foundation/lazy/grid/d;

    .line 75
    new-instance p3, Landroidx/compose/foundation/lazy/grid/m;

    .line 77
    invoke-direct {p3, p0, p1}, Landroidx/compose/foundation/lazy/grid/m;-><init>(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$n;)V

    .line 80
    invoke-direct {v0, p3}, Landroidx/compose/foundation/lazy/grid/d;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 83
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 86
    :cond_8
    check-cast v0, Landroidx/compose/foundation/lazy/grid/m1;

    .line 88
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 91
    move-result p0

    .line 92
    if-eqz p0, :cond_9

    .line 94
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 97
    :cond_9
    return-object v0
.end method

.method private static final B(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/grid/l1;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/ui/unit/c;->x()J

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
    const-string v0, "LazyHorizontalGrid\'s height should be bound by parent."

    .line 17
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 20
    :goto_0
    invoke-virtual {p3}, Landroidx/compose/ui/unit/c;->x()J

    .line 23
    move-result-wide v0

    .line 24
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 27
    move-result p3

    .line 28
    invoke-interface {p1}, Landroidx/compose/foundation/layout/t$n;->a()F

    .line 31
    move-result v0

    .line 32
    invoke-interface {p2, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 35
    move-result v0

    .line 36
    invoke-interface {p0, p2, p3, v0}, Landroidx/compose/foundation/lazy/grid/b;->a(Landroidx/compose/ui/unit/e;II)Ljava/util/List;

    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->Z5(Ljava/util/Collection;)[I

    .line 43
    move-result-object p0

    .line 44
    array-length v0, p0

    .line 45
    new-array v0, v0, [I

    .line 47
    invoke-interface {p1, p2, p3, p0, v0}, Landroidx/compose/foundation/layout/t$n;->f(Landroidx/compose/ui/unit/e;I[I[I)V

    .line 50
    new-instance p1, Landroidx/compose/foundation/lazy/grid/l1;

    .line 52
    invoke-direct {p1, p0, v0}, Landroidx/compose/foundation/lazy/grid/l1;-><init>([I[I)V

    .line 55
    return-object p1
.end method

.method public static synthetic a(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/foundation/lazy/grid/p;->i(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/foundation/lazy/grid/p;->n(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/foundation/lazy/grid/p;->m(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/foundation/lazy/grid/p;->j(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/grid/l1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/grid/p;->B(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/grid/l1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/grid/l1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/grid/p;->z(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/grid/l1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final g(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V
    .locals 31
    .param p0    # Landroidx/compose/foundation/lazy/grid/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/grid/y1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/layout/t$n;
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
        endOffset = 0x2071
        key = 0x25e7b320
        startOffset = 0x1bf9
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/grid/b;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/lazy/grid/y1;",
            "Landroidx/compose/foundation/layout/g8;",
            "Z",
            "Landroidx/compose/foundation/layout/t$e;",
            "Landroidx/compose/foundation/layout/t$n;",
            "Landroidx/compose/foundation/gestures/y2;",
            "Z",
            "Landroidx/compose/foundation/f5;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/grid/g1;",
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
    const v0, 0x25e7b320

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
    const/high16 v15, 0x30000

    .line 142
    and-int v16, v12, v15

    .line 144
    if-nez v16, :cond_f

    .line 146
    and-int/lit8 v16, v14, 0x20

    .line 148
    move-object/from16 v5, p5

    .line 150
    if-nez v16, :cond_e

    .line 152
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 155
    move-result v16

    .line 156
    if-eqz v16, :cond_e

    .line 158
    const/high16 v16, 0x20000

    .line 160
    goto :goto_a

    .line 161
    :cond_e
    const/high16 v16, 0x10000

    .line 163
    :goto_a
    or-int v3, v3, v16

    .line 165
    goto :goto_b

    .line 166
    :cond_f
    move-object/from16 v5, p5

    .line 168
    :goto_b
    and-int/lit8 v16, v14, 0x40

    .line 170
    const/high16 v17, 0x180000

    .line 172
    if-eqz v16, :cond_11

    .line 174
    or-int v3, v3, v17

    .line 176
    :cond_10
    move/from16 v17, v15

    .line 178
    move-object/from16 v15, p6

    .line 180
    goto :goto_d

    .line 181
    :cond_11
    and-int v17, v12, v17

    .line 183
    if-nez v17, :cond_10

    .line 185
    move/from16 v17, v15

    .line 187
    move-object/from16 v15, p6

    .line 189
    invoke-interface {v2, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 192
    move-result v18

    .line 193
    if-eqz v18, :cond_12

    .line 195
    const/high16 v18, 0x100000

    .line 197
    goto :goto_c

    .line 198
    :cond_12
    const/high16 v18, 0x80000

    .line 200
    :goto_c
    or-int v3, v3, v18

    .line 202
    :goto_d
    const/high16 v18, 0xc00000

    .line 204
    and-int v18, v12, v18

    .line 206
    if-nez v18, :cond_15

    .line 208
    and-int/lit16 v0, v14, 0x80

    .line 210
    if-nez v0, :cond_13

    .line 212
    move-object/from16 v0, p7

    .line 214
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 217
    move-result v19

    .line 218
    if-eqz v19, :cond_14

    .line 220
    const/high16 v19, 0x800000

    .line 222
    goto :goto_e

    .line 223
    :cond_13
    move-object/from16 v0, p7

    .line 225
    :cond_14
    const/high16 v19, 0x400000

    .line 227
    :goto_e
    or-int v3, v3, v19

    .line 229
    goto :goto_f

    .line 230
    :cond_15
    move-object/from16 v0, p7

    .line 232
    :goto_f
    and-int/lit16 v4, v14, 0x100

    .line 234
    const/high16 v20, 0x6000000

    .line 236
    if-eqz v4, :cond_16

    .line 238
    or-int v3, v3, v20

    .line 240
    move/from16 v0, p8

    .line 242
    goto :goto_11

    .line 243
    :cond_16
    and-int v20, v12, v20

    .line 245
    move/from16 v0, p8

    .line 247
    if-nez v20, :cond_18

    .line 249
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 252
    move-result v20

    .line 253
    if-eqz v20, :cond_17

    .line 255
    const/high16 v20, 0x4000000

    .line 257
    goto :goto_10

    .line 258
    :cond_17
    const/high16 v20, 0x2000000

    .line 260
    :goto_10
    or-int v3, v3, v20

    .line 262
    :cond_18
    :goto_11
    const/high16 v20, 0x30000000

    .line 264
    and-int v20, v12, v20

    .line 266
    if-nez v20, :cond_1b

    .line 268
    and-int/lit16 v0, v14, 0x200

    .line 270
    if-nez v0, :cond_19

    .line 272
    move-object/from16 v0, p9

    .line 274
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 277
    move-result v20

    .line 278
    if-eqz v20, :cond_1a

    .line 280
    const/high16 v20, 0x20000000

    .line 282
    goto :goto_12

    .line 283
    :cond_19
    move-object/from16 v0, p9

    .line 285
    :cond_1a
    const/high16 v20, 0x10000000

    .line 287
    :goto_12
    or-int v3, v3, v20

    .line 289
    goto :goto_13

    .line 290
    :cond_1b
    move-object/from16 v0, p9

    .line 292
    :goto_13
    and-int/lit8 v20, p13, 0x6

    .line 294
    move-object/from16 v0, p10

    .line 296
    if-nez v20, :cond_1d

    .line 298
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 301
    move-result v20

    .line 302
    if-eqz v20, :cond_1c

    .line 304
    const/16 v20, 0x4

    .line 306
    goto :goto_14

    .line 307
    :cond_1c
    const/16 v20, 0x2

    .line 309
    :goto_14
    or-int v20, p13, v20

    .line 311
    move/from16 v0, v20

    .line 313
    goto :goto_15

    .line 314
    :cond_1d
    move/from16 v0, p13

    .line 316
    :goto_15
    const v20, 0x12492493

    .line 319
    move/from16 v21, v4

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
    if-ne v4, v5, :cond_1f

    .line 333
    and-int/lit8 v4, v0, 0x3

    .line 335
    const/4 v5, 0x2

    .line 336
    if-eq v4, v5, :cond_1e

    .line 338
    goto :goto_16

    .line 339
    :cond_1e
    move v4, v6

    .line 340
    goto :goto_17

    .line 341
    :cond_1f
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
    if-eqz v4, :cond_32

    .line 351
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 354
    and-int/lit8 v4, v12, 0x1

    .line 356
    const v19, -0x1c00001

    .line 359
    const v22, -0x70000001

    .line 362
    const/4 v5, 0x3

    .line 363
    const v23, -0x70001

    .line 366
    if-eqz v4, :cond_25

    .line 368
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 371
    move-result v4

    .line 372
    if-eqz v4, :cond_20

    .line 374
    goto :goto_18

    .line 375
    :cond_20
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 378
    and-int/lit8 v4, v14, 0x4

    .line 380
    if-eqz v4, :cond_21

    .line 382
    and-int/lit16 v3, v3, -0x381

    .line 384
    :cond_21
    and-int/lit8 v4, v14, 0x20

    .line 386
    if-eqz v4, :cond_22

    .line 388
    and-int v3, v3, v23

    .line 390
    :cond_22
    and-int/lit16 v4, v14, 0x80

    .line 392
    if-eqz v4, :cond_23

    .line 394
    and-int v3, v3, v19

    .line 396
    :cond_23
    and-int/lit16 v4, v14, 0x200

    .line 398
    if-eqz v4, :cond_24

    .line 400
    and-int v3, v3, v22

    .line 402
    :cond_24
    move-object/from16 v25, p5

    .line 404
    move-object/from16 v21, p7

    .line 406
    move/from16 v22, p8

    .line 408
    move-object/from16 v23, p9

    .line 410
    move-object/from16 v16, v8

    .line 412
    move-object/from16 v18, v10

    .line 414
    move/from16 v19, v13

    .line 416
    move-object v10, v15

    .line 417
    const v4, 0x25e7b320

    .line 420
    move-object v15, v7

    .line 421
    goto/16 :goto_22

    .line 423
    :cond_25
    :goto_18
    if-eqz p11, :cond_26

    .line 425
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 427
    goto :goto_19

    .line 428
    :cond_26
    move-object v4, v7

    .line 429
    :goto_19
    and-int/lit8 v7, v14, 0x4

    .line 431
    if-eqz v7, :cond_27

    .line 433
    invoke-static {v6, v6, v2, v6, v5}, Landroidx/compose/foundation/lazy/grid/f2;->j(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;

    .line 436
    move-result-object v7

    .line 437
    and-int/lit16 v3, v3, -0x381

    .line 439
    goto :goto_1a

    .line 440
    :cond_27
    move-object v7, v8

    .line 441
    :goto_1a
    if-eqz v9, :cond_28

    .line 443
    int-to-float v8, v6

    .line 444
    invoke-static {v8}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 447
    move-result-object v8

    .line 448
    goto :goto_1b

    .line 449
    :cond_28
    move-object v8, v10

    .line 450
    :goto_1b
    if-eqz v11, :cond_29

    .line 452
    move v13, v6

    .line 453
    :cond_29
    and-int/lit8 v9, v14, 0x20

    .line 455
    if-eqz v9, :cond_2b

    .line 457
    sget-object v9, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 459
    if-nez v13, :cond_2a

    .line 461
    invoke-virtual {v9}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 464
    move-result-object v9

    .line 465
    goto :goto_1c

    .line 466
    :cond_2a
    invoke-virtual {v9}, Landroidx/compose/foundation/layout/t;->o()Landroidx/compose/foundation/layout/t$e;

    .line 469
    move-result-object v9

    .line 470
    :goto_1c
    and-int v3, v3, v23

    .line 472
    goto :goto_1d

    .line 473
    :cond_2b
    move-object/from16 v9, p5

    .line 475
    :goto_1d
    if-eqz v16, :cond_2c

    .line 477
    sget-object v10, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 479
    invoke-virtual {v10}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 482
    move-result-object v10

    .line 483
    goto :goto_1e

    .line 484
    :cond_2c
    move-object v10, v15

    .line 485
    :goto_1e
    and-int/lit16 v11, v14, 0x80

    .line 487
    if-eqz v11, :cond_2d

    .line 489
    sget-object v11, Landroidx/compose/foundation/gestures/q4;->a:Landroidx/compose/foundation/gestures/q4;

    .line 491
    const/4 v15, 0x6

    .line 492
    invoke-virtual {v11, v2, v15}, Landroidx/compose/foundation/gestures/q4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;

    .line 495
    move-result-object v11

    .line 496
    and-int v3, v3, v19

    .line 498
    goto :goto_1f

    .line 499
    :cond_2d
    move-object/from16 v11, p7

    .line 501
    :goto_1f
    if-eqz v21, :cond_2e

    .line 503
    goto :goto_20

    .line 504
    :cond_2e
    move/from16 v20, p8

    .line 506
    :goto_20
    and-int/lit16 v15, v14, 0x200

    .line 508
    if-eqz v15, :cond_2f

    .line 510
    invoke-static {v2, v6}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 513
    move-result-object v6

    .line 514
    and-int v3, v3, v22

    .line 516
    move-object v15, v4

    .line 517
    move-object/from16 v23, v6

    .line 519
    :goto_21
    move-object/from16 v16, v7

    .line 521
    move-object/from16 v18, v8

    .line 523
    move-object/from16 v25, v9

    .line 525
    move-object/from16 v21, v11

    .line 527
    move/from16 v19, v13

    .line 529
    move/from16 v22, v20

    .line 531
    const v4, 0x25e7b320

    .line 534
    goto :goto_22

    .line 535
    :cond_2f
    move-object/from16 v23, p9

    .line 537
    move-object v15, v4

    .line 538
    goto :goto_21

    .line 539
    :goto_22
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 542
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 545
    move-result v6

    .line 546
    if-eqz v6, :cond_30

    .line 548
    const-string v6, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:168)"

    .line 550
    invoke-static {v4, v3, v0, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 553
    :cond_30
    and-int/lit8 v4, v3, 0xe

    .line 555
    shr-int/lit8 v6, v3, 0xf

    .line 557
    and-int/lit8 v7, v6, 0x70

    .line 559
    or-int/2addr v4, v7

    .line 560
    invoke-static {v1, v10, v2, v4}, Landroidx/compose/foundation/lazy/grid/p;->A(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/grid/m1;

    .line 563
    move-result-object v4

    .line 564
    shr-int/lit8 v7, v3, 0x3

    .line 566
    and-int/lit8 v8, v7, 0xe

    .line 568
    or-int v8, v8, v17

    .line 570
    and-int/lit8 v9, v7, 0x70

    .line 572
    or-int/2addr v8, v9

    .line 573
    and-int/lit16 v9, v3, 0x1c00

    .line 575
    or-int/2addr v8, v9

    .line 576
    const v9, 0xe000

    .line 579
    and-int/2addr v9, v3

    .line 580
    or-int/2addr v8, v9

    .line 581
    const/high16 v9, 0x380000

    .line 583
    and-int/2addr v9, v7

    .line 584
    or-int/2addr v8, v9

    .line 585
    const/high16 v9, 0x1c00000

    .line 587
    and-int/2addr v9, v7

    .line 588
    or-int/2addr v8, v9

    .line 589
    const/high16 v9, 0xe000000

    .line 591
    and-int/2addr v7, v9

    .line 592
    or-int/2addr v7, v8

    .line 593
    shl-int/lit8 v3, v3, 0x9

    .line 595
    const/high16 v8, 0x70000000

    .line 597
    and-int/2addr v3, v8

    .line 598
    or-int v28, v7, v3

    .line 600
    and-int/lit8 v3, v6, 0xe

    .line 602
    shl-int/2addr v0, v5

    .line 603
    and-int/lit8 v0, v0, 0x70

    .line 605
    or-int v29, v3, v0

    .line 607
    const/16 v30, 0x0

    .line 609
    const/16 v20, 0x0

    .line 611
    move-object/from16 v26, p10

    .line 613
    move-object/from16 v27, v2

    .line 615
    move-object/from16 v17, v4

    .line 617
    move-object/from16 v24, v10

    .line 619
    invoke-static/range {v15 .. v30}, Landroidx/compose/foundation/lazy/grid/n0;->b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/lazy/grid/m1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 622
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 625
    move-result v0

    .line 626
    if-eqz v0, :cond_31

    .line 628
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 631
    :cond_31
    move-object v2, v15

    .line 632
    move-object/from16 v3, v16

    .line 634
    move-object/from16 v4, v18

    .line 636
    move/from16 v5, v19

    .line 638
    move-object/from16 v8, v21

    .line 640
    move/from16 v9, v22

    .line 642
    move-object/from16 v10, v23

    .line 644
    move-object/from16 v7, v24

    .line 646
    move-object/from16 v6, v25

    .line 648
    goto :goto_23

    .line 649
    :cond_32
    move-object/from16 v27, v2

    .line 651
    invoke-interface/range {v27 .. v27}, Landroidx/compose/runtime/h0;->E()V

    .line 654
    move-object/from16 v6, p5

    .line 656
    move/from16 v9, p8

    .line 658
    move-object v2, v7

    .line 659
    move-object v3, v8

    .line 660
    move-object v4, v10

    .line 661
    move v5, v13

    .line 662
    move-object v7, v15

    .line 663
    move-object/from16 v8, p7

    .line 665
    move-object/from16 v10, p9

    .line 667
    :goto_23
    invoke-interface/range {v27 .. v27}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 670
    move-result-object v15

    .line 671
    if-eqz v15, :cond_33

    .line 673
    new-instance v0, Landroidx/compose/foundation/lazy/grid/n;

    .line 675
    move-object/from16 v11, p10

    .line 677
    move/from16 v13, p13

    .line 679
    invoke-direct/range {v0 .. v14}, Landroidx/compose/foundation/lazy/grid/n;-><init>(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;III)V

    .line 682
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 684
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 687
    :cond_33
    return-void
.end method

.method public static final h(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 28
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x24cc
        key = 0x7e93b31a
        startOffset = 0x20cf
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
    const v0, 0x7e93b31a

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
    const/high16 v10, 0x30000

    .line 142
    and-int/2addr v10, v11

    .line 143
    if-nez v10, :cond_10

    .line 145
    and-int/lit8 v10, v12, 0x20

    .line 147
    if-nez v10, :cond_e

    .line 149
    move-object/from16 v10, p5

    .line 151
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 154
    move-result v14

    .line 155
    if-eqz v14, :cond_f

    .line 157
    const/high16 v14, 0x20000

    .line 159
    goto :goto_a

    .line 160
    :cond_e
    move-object/from16 v10, p5

    .line 162
    :cond_f
    const/high16 v14, 0x10000

    .line 164
    :goto_a
    or-int/2addr v2, v14

    .line 165
    goto :goto_b

    .line 166
    :cond_10
    move-object/from16 v10, p5

    .line 168
    :goto_b
    and-int/lit8 v14, v12, 0x40

    .line 170
    const/high16 v15, 0x180000

    .line 172
    if-eqz v14, :cond_12

    .line 174
    or-int/2addr v2, v15

    .line 175
    :cond_11
    move-object/from16 v15, p6

    .line 177
    goto :goto_d

    .line 178
    :cond_12
    and-int/2addr v15, v11

    .line 179
    if-nez v15, :cond_11

    .line 181
    move-object/from16 v15, p6

    .line 183
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 186
    move-result v16

    .line 187
    if-eqz v16, :cond_13

    .line 189
    const/high16 v16, 0x100000

    .line 191
    goto :goto_c

    .line 192
    :cond_13
    const/high16 v16, 0x80000

    .line 194
    :goto_c
    or-int v2, v2, v16

    .line 196
    :goto_d
    const/high16 v16, 0xc00000

    .line 198
    and-int v16, v11, v16

    .line 200
    if-nez v16, :cond_16

    .line 202
    and-int/lit16 v0, v12, 0x80

    .line 204
    if-nez v0, :cond_14

    .line 206
    move-object/from16 v0, p7

    .line 208
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 211
    move-result v17

    .line 212
    if-eqz v17, :cond_15

    .line 214
    const/high16 v17, 0x800000

    .line 216
    goto :goto_e

    .line 217
    :cond_14
    move-object/from16 v0, p7

    .line 219
    :cond_15
    const/high16 v17, 0x400000

    .line 221
    :goto_e
    or-int v2, v2, v17

    .line 223
    goto :goto_f

    .line 224
    :cond_16
    move-object/from16 v0, p7

    .line 226
    :goto_f
    and-int/lit16 v0, v12, 0x100

    .line 228
    const/high16 v17, 0x6000000

    .line 230
    if-eqz v0, :cond_18

    .line 232
    or-int v2, v2, v17

    .line 234
    :cond_17
    move/from16 v17, v0

    .line 236
    move/from16 v0, p8

    .line 238
    goto :goto_11

    .line 239
    :cond_18
    and-int v17, v11, v17

    .line 241
    if-nez v17, :cond_17

    .line 243
    move/from16 v17, v0

    .line 245
    move/from16 v0, p8

    .line 247
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 250
    move-result v18

    .line 251
    if-eqz v18, :cond_19

    .line 253
    const/high16 v18, 0x4000000

    .line 255
    goto :goto_10

    .line 256
    :cond_19
    const/high16 v18, 0x2000000

    .line 258
    :goto_10
    or-int v2, v2, v18

    .line 260
    :goto_11
    const/high16 v18, 0x30000000

    .line 262
    and-int v18, v11, v18

    .line 264
    move-object/from16 v0, p9

    .line 266
    if-nez v18, :cond_1b

    .line 268
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 271
    move-result v18

    .line 272
    if-eqz v18, :cond_1a

    .line 274
    const/high16 v18, 0x20000000

    .line 276
    goto :goto_12

    .line 277
    :cond_1a
    const/high16 v18, 0x10000000

    .line 279
    :goto_12
    or-int v2, v2, v18

    .line 281
    :cond_1b
    const v18, 0x12492493

    .line 284
    and-int v0, v2, v18

    .line 286
    const/16 v18, 0x1

    .line 288
    move/from16 p10, v3

    .line 290
    const v3, 0x12492492

    .line 293
    const/4 v4, 0x0

    .line 294
    if-eq v0, v3, :cond_1c

    .line 296
    move/from16 v0, v18

    .line 298
    goto :goto_13

    .line 299
    :cond_1c
    move v0, v4

    .line 300
    :goto_13
    and-int/lit8 v3, v2, 0x1

    .line 302
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 305
    move-result v0

    .line 306
    if-eqz v0, :cond_2d

    .line 308
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 311
    and-int/lit8 v0, v11, 0x1

    .line 313
    const v3, -0x1c00001

    .line 316
    const v19, -0x70001

    .line 319
    if-eqz v0, :cond_21

    .line 321
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 324
    move-result v0

    .line 325
    if-eqz v0, :cond_1d

    .line 327
    goto :goto_14

    .line 328
    :cond_1d
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 331
    and-int/lit8 v0, v12, 0x4

    .line 333
    if-eqz v0, :cond_1e

    .line 335
    and-int/lit16 v2, v2, -0x381

    .line 337
    :cond_1e
    and-int/lit8 v0, v12, 0x20

    .line 339
    if-eqz v0, :cond_1f

    .line 341
    and-int v2, v2, v19

    .line 343
    :cond_1f
    and-int/lit16 v0, v12, 0x80

    .line 345
    if-eqz v0, :cond_20

    .line 347
    and-int/2addr v2, v3

    .line 348
    :cond_20
    move-object/from16 v14, p1

    .line 350
    move-object/from16 v20, p7

    .line 352
    move/from16 v21, p8

    .line 354
    move-object/from16 v16, v7

    .line 356
    move/from16 v17, v9

    .line 358
    move-object/from16 v18, v10

    .line 360
    move-object/from16 v19, v15

    .line 362
    const v0, 0x7e93b31a

    .line 365
    move-object v15, v5

    .line 366
    goto/16 :goto_1b

    .line 368
    :cond_21
    :goto_14
    if-eqz p10, :cond_22

    .line 370
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 372
    goto :goto_15

    .line 373
    :cond_22
    move-object/from16 v0, p1

    .line 375
    :goto_15
    and-int/lit8 v20, v12, 0x4

    .line 377
    if-eqz v20, :cond_23

    .line 379
    const/4 v5, 0x3

    .line 380
    invoke-static {v4, v4, v1, v4, v5}, Landroidx/compose/foundation/lazy/grid/f2;->j(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;

    .line 383
    move-result-object v5

    .line 384
    and-int/lit16 v2, v2, -0x381

    .line 386
    :cond_23
    if-eqz v6, :cond_24

    .line 388
    int-to-float v6, v4

    .line 389
    invoke-static {v6}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 392
    move-result-object v6

    .line 393
    goto :goto_16

    .line 394
    :cond_24
    move-object v6, v7

    .line 395
    :goto_16
    if-eqz v8, :cond_25

    .line 397
    move v9, v4

    .line 398
    :cond_25
    and-int/lit8 v7, v12, 0x20

    .line 400
    if-eqz v7, :cond_27

    .line 402
    sget-object v7, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 404
    if-nez v9, :cond_26

    .line 406
    invoke-virtual {v7}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 409
    move-result-object v7

    .line 410
    goto :goto_17

    .line 411
    :cond_26
    invoke-virtual {v7}, Landroidx/compose/foundation/layout/t;->o()Landroidx/compose/foundation/layout/t$e;

    .line 414
    move-result-object v7

    .line 415
    :goto_17
    and-int v2, v2, v19

    .line 417
    goto :goto_18

    .line 418
    :cond_27
    move-object v7, v10

    .line 419
    :goto_18
    if-eqz v14, :cond_28

    .line 421
    sget-object v8, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 423
    invoke-virtual {v8}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 426
    move-result-object v8

    .line 427
    goto :goto_19

    .line 428
    :cond_28
    move-object v8, v15

    .line 429
    :goto_19
    and-int/lit16 v10, v12, 0x80

    .line 431
    if-eqz v10, :cond_29

    .line 433
    sget-object v10, Landroidx/compose/foundation/gestures/q4;->a:Landroidx/compose/foundation/gestures/q4;

    .line 435
    const/4 v14, 0x6

    .line 436
    invoke-virtual {v10, v1, v14}, Landroidx/compose/foundation/gestures/q4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;

    .line 439
    move-result-object v10

    .line 440
    and-int/2addr v2, v3

    .line 441
    goto :goto_1a

    .line 442
    :cond_29
    move-object/from16 v10, p7

    .line 444
    :goto_1a
    if-eqz v17, :cond_2a

    .line 446
    move-object v14, v0

    .line 447
    move-object v15, v5

    .line 448
    move-object/from16 v16, v6

    .line 450
    move-object/from16 v19, v8

    .line 452
    move/from16 v17, v9

    .line 454
    move-object/from16 v20, v10

    .line 456
    move/from16 v21, v18

    .line 458
    const v0, 0x7e93b31a

    .line 461
    move-object/from16 v18, v7

    .line 463
    goto :goto_1b

    .line 464
    :cond_2a
    move/from16 v21, p8

    .line 466
    move-object v14, v0

    .line 467
    move-object v15, v5

    .line 468
    move-object/from16 v16, v6

    .line 470
    move-object/from16 v18, v7

    .line 472
    move-object/from16 v19, v8

    .line 474
    move/from16 v17, v9

    .line 476
    move-object/from16 v20, v10

    .line 478
    const v0, 0x7e93b31a

    .line 481
    :goto_1b
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 484
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 487
    move-result v3

    .line 488
    if-eqz v3, :cond_2b

    .line 490
    const/4 v3, -0x1

    .line 491
    const-string v5, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:199)"

    .line 493
    invoke-static {v0, v2, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 496
    :cond_2b
    invoke-static {v1, v4}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 499
    move-result-object v22

    .line 500
    const v0, 0xffffffe

    .line 503
    and-int v25, v2, v0

    .line 505
    shr-int/lit8 v0, v2, 0x1b

    .line 507
    and-int/lit8 v26, v0, 0xe

    .line 509
    const/16 v27, 0x0

    .line 511
    move-object/from16 v23, p9

    .line 513
    move-object/from16 v24, v1

    .line 515
    invoke-static/range {v13 .. v27}, Landroidx/compose/foundation/lazy/grid/p;->g(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 518
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 521
    move-result v0

    .line 522
    if-eqz v0, :cond_2c

    .line 524
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 527
    :cond_2c
    move-object v2, v14

    .line 528
    move-object v3, v15

    .line 529
    move-object/from16 v4, v16

    .line 531
    move/from16 v5, v17

    .line 533
    move-object/from16 v6, v18

    .line 535
    move-object/from16 v7, v19

    .line 537
    move-object/from16 v8, v20

    .line 539
    move/from16 v9, v21

    .line 541
    goto :goto_1c

    .line 542
    :cond_2d
    move-object/from16 v24, v1

    .line 544
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->E()V

    .line 547
    move-object/from16 v2, p1

    .line 549
    move-object/from16 v8, p7

    .line 551
    move-object v3, v5

    .line 552
    move-object v4, v7

    .line 553
    move v5, v9

    .line 554
    move-object v6, v10

    .line 555
    move-object v7, v15

    .line 556
    move/from16 v9, p8

    .line 558
    :goto_1c
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 561
    move-result-object v13

    .line 562
    if-eqz v13, :cond_2e

    .line 564
    new-instance v0, Landroidx/compose/foundation/lazy/grid/o;

    .line 566
    move-object/from16 v1, p0

    .line 568
    move-object/from16 v10, p9

    .line 570
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/lazy/grid/o;-><init>(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;II)V

    .line 573
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 575
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 578
    :cond_2e
    return-void
.end method

.method private static final i(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v1 .. v15}, Landroidx/compose/foundation/lazy/grid/p;->g(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final j(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v1 .. v13}, Landroidx/compose/foundation/lazy/grid/p;->h(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method public static final k(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V
    .locals 31
    .param p0    # Landroidx/compose/foundation/lazy/grid/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/grid/y1;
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
        endOffset = 0x10f0
        key = -0x7b81c7d6
        startOffset = 0xc6e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/grid/b;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/lazy/grid/y1;",
            "Landroidx/compose/foundation/layout/g8;",
            "Z",
            "Landroidx/compose/foundation/layout/t$n;",
            "Landroidx/compose/foundation/layout/t$e;",
            "Landroidx/compose/foundation/gestures/y2;",
            "Z",
            "Landroidx/compose/foundation/f5;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/grid/g1;",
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
    const v0, -0x7b81c7d6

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
    const/high16 v15, 0x30000

    .line 142
    and-int v16, v12, v15

    .line 144
    if-nez v16, :cond_f

    .line 146
    and-int/lit8 v16, v14, 0x20

    .line 148
    move-object/from16 v5, p5

    .line 150
    if-nez v16, :cond_e

    .line 152
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 155
    move-result v16

    .line 156
    if-eqz v16, :cond_e

    .line 158
    const/high16 v16, 0x20000

    .line 160
    goto :goto_a

    .line 161
    :cond_e
    const/high16 v16, 0x10000

    .line 163
    :goto_a
    or-int v3, v3, v16

    .line 165
    goto :goto_b

    .line 166
    :cond_f
    move-object/from16 v5, p5

    .line 168
    :goto_b
    and-int/lit8 v16, v14, 0x40

    .line 170
    const/high16 v17, 0x180000

    .line 172
    if-eqz v16, :cond_11

    .line 174
    or-int v3, v3, v17

    .line 176
    :cond_10
    move/from16 v17, v15

    .line 178
    move-object/from16 v15, p6

    .line 180
    goto :goto_d

    .line 181
    :cond_11
    and-int v17, v12, v17

    .line 183
    if-nez v17, :cond_10

    .line 185
    move/from16 v17, v15

    .line 187
    move-object/from16 v15, p6

    .line 189
    invoke-interface {v2, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 192
    move-result v18

    .line 193
    if-eqz v18, :cond_12

    .line 195
    const/high16 v18, 0x100000

    .line 197
    goto :goto_c

    .line 198
    :cond_12
    const/high16 v18, 0x80000

    .line 200
    :goto_c
    or-int v3, v3, v18

    .line 202
    :goto_d
    const/high16 v18, 0xc00000

    .line 204
    and-int v18, v12, v18

    .line 206
    if-nez v18, :cond_15

    .line 208
    and-int/lit16 v0, v14, 0x80

    .line 210
    if-nez v0, :cond_13

    .line 212
    move-object/from16 v0, p7

    .line 214
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 217
    move-result v19

    .line 218
    if-eqz v19, :cond_14

    .line 220
    const/high16 v19, 0x800000

    .line 222
    goto :goto_e

    .line 223
    :cond_13
    move-object/from16 v0, p7

    .line 225
    :cond_14
    const/high16 v19, 0x400000

    .line 227
    :goto_e
    or-int v3, v3, v19

    .line 229
    goto :goto_f

    .line 230
    :cond_15
    move-object/from16 v0, p7

    .line 232
    :goto_f
    and-int/lit16 v4, v14, 0x100

    .line 234
    const/high16 v20, 0x6000000

    .line 236
    if-eqz v4, :cond_16

    .line 238
    or-int v3, v3, v20

    .line 240
    move/from16 v0, p8

    .line 242
    goto :goto_11

    .line 243
    :cond_16
    and-int v20, v12, v20

    .line 245
    move/from16 v0, p8

    .line 247
    if-nez v20, :cond_18

    .line 249
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 252
    move-result v20

    .line 253
    if-eqz v20, :cond_17

    .line 255
    const/high16 v20, 0x4000000

    .line 257
    goto :goto_10

    .line 258
    :cond_17
    const/high16 v20, 0x2000000

    .line 260
    :goto_10
    or-int v3, v3, v20

    .line 262
    :cond_18
    :goto_11
    const/high16 v20, 0x30000000

    .line 264
    and-int v20, v12, v20

    .line 266
    if-nez v20, :cond_1b

    .line 268
    and-int/lit16 v0, v14, 0x200

    .line 270
    if-nez v0, :cond_19

    .line 272
    move-object/from16 v0, p9

    .line 274
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 277
    move-result v20

    .line 278
    if-eqz v20, :cond_1a

    .line 280
    const/high16 v20, 0x20000000

    .line 282
    goto :goto_12

    .line 283
    :cond_19
    move-object/from16 v0, p9

    .line 285
    :cond_1a
    const/high16 v20, 0x10000000

    .line 287
    :goto_12
    or-int v3, v3, v20

    .line 289
    goto :goto_13

    .line 290
    :cond_1b
    move-object/from16 v0, p9

    .line 292
    :goto_13
    and-int/lit8 v20, p13, 0x6

    .line 294
    move-object/from16 v0, p10

    .line 296
    if-nez v20, :cond_1d

    .line 298
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 301
    move-result v20

    .line 302
    if-eqz v20, :cond_1c

    .line 304
    const/16 v20, 0x4

    .line 306
    goto :goto_14

    .line 307
    :cond_1c
    const/16 v20, 0x2

    .line 309
    :goto_14
    or-int v20, p13, v20

    .line 311
    move/from16 v0, v20

    .line 313
    goto :goto_15

    .line 314
    :cond_1d
    move/from16 v0, p13

    .line 316
    :goto_15
    const v20, 0x12492493

    .line 319
    move/from16 v21, v4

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
    if-ne v4, v5, :cond_1f

    .line 333
    and-int/lit8 v4, v0, 0x3

    .line 335
    const/4 v5, 0x2

    .line 336
    if-eq v4, v5, :cond_1e

    .line 338
    goto :goto_16

    .line 339
    :cond_1e
    move v4, v6

    .line 340
    goto :goto_17

    .line 341
    :cond_1f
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
    if-eqz v4, :cond_32

    .line 351
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 354
    and-int/lit8 v4, v12, 0x1

    .line 356
    const v19, -0x1c00001

    .line 359
    const v22, -0x70000001

    .line 362
    const/4 v5, 0x3

    .line 363
    const v23, -0x70001

    .line 366
    if-eqz v4, :cond_25

    .line 368
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 371
    move-result v4

    .line 372
    if-eqz v4, :cond_20

    .line 374
    goto :goto_18

    .line 375
    :cond_20
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 378
    and-int/lit8 v4, v14, 0x4

    .line 380
    if-eqz v4, :cond_21

    .line 382
    and-int/lit16 v3, v3, -0x381

    .line 384
    :cond_21
    and-int/lit8 v4, v14, 0x20

    .line 386
    if-eqz v4, :cond_22

    .line 388
    and-int v3, v3, v23

    .line 390
    :cond_22
    and-int/lit16 v4, v14, 0x80

    .line 392
    if-eqz v4, :cond_23

    .line 394
    and-int v3, v3, v19

    .line 396
    :cond_23
    and-int/lit16 v4, v14, 0x200

    .line 398
    if-eqz v4, :cond_24

    .line 400
    and-int v3, v3, v22

    .line 402
    :cond_24
    move-object/from16 v24, p5

    .line 404
    move-object/from16 v21, p7

    .line 406
    move/from16 v22, p8

    .line 408
    move-object/from16 v23, p9

    .line 410
    move-object/from16 v16, v8

    .line 412
    move-object/from16 v18, v10

    .line 414
    move/from16 v19, v13

    .line 416
    move-object v10, v15

    .line 417
    const v4, -0x7b81c7d6

    .line 420
    move-object v15, v7

    .line 421
    goto/16 :goto_22

    .line 423
    :cond_25
    :goto_18
    if-eqz p11, :cond_26

    .line 425
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 427
    goto :goto_19

    .line 428
    :cond_26
    move-object v4, v7

    .line 429
    :goto_19
    and-int/lit8 v7, v14, 0x4

    .line 431
    if-eqz v7, :cond_27

    .line 433
    invoke-static {v6, v6, v2, v6, v5}, Landroidx/compose/foundation/lazy/grid/f2;->j(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;

    .line 436
    move-result-object v7

    .line 437
    and-int/lit16 v3, v3, -0x381

    .line 439
    goto :goto_1a

    .line 440
    :cond_27
    move-object v7, v8

    .line 441
    :goto_1a
    if-eqz v9, :cond_28

    .line 443
    int-to-float v8, v6

    .line 444
    invoke-static {v8}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 447
    move-result-object v8

    .line 448
    goto :goto_1b

    .line 449
    :cond_28
    move-object v8, v10

    .line 450
    :goto_1b
    if-eqz v11, :cond_29

    .line 452
    move v13, v6

    .line 453
    :cond_29
    and-int/lit8 v9, v14, 0x20

    .line 455
    if-eqz v9, :cond_2b

    .line 457
    sget-object v9, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 459
    if-nez v13, :cond_2a

    .line 461
    invoke-virtual {v9}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 464
    move-result-object v9

    .line 465
    goto :goto_1c

    .line 466
    :cond_2a
    invoke-virtual {v9}, Landroidx/compose/foundation/layout/t;->k()Landroidx/compose/foundation/layout/t$n;

    .line 469
    move-result-object v9

    .line 470
    :goto_1c
    and-int v3, v3, v23

    .line 472
    goto :goto_1d

    .line 473
    :cond_2b
    move-object/from16 v9, p5

    .line 475
    :goto_1d
    if-eqz v16, :cond_2c

    .line 477
    sget-object v10, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 479
    invoke-virtual {v10}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 482
    move-result-object v10

    .line 483
    goto :goto_1e

    .line 484
    :cond_2c
    move-object v10, v15

    .line 485
    :goto_1e
    and-int/lit16 v11, v14, 0x80

    .line 487
    if-eqz v11, :cond_2d

    .line 489
    sget-object v11, Landroidx/compose/foundation/gestures/q4;->a:Landroidx/compose/foundation/gestures/q4;

    .line 491
    const/4 v15, 0x6

    .line 492
    invoke-virtual {v11, v2, v15}, Landroidx/compose/foundation/gestures/q4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;

    .line 495
    move-result-object v11

    .line 496
    and-int v3, v3, v19

    .line 498
    goto :goto_1f

    .line 499
    :cond_2d
    move-object/from16 v11, p7

    .line 501
    :goto_1f
    if-eqz v21, :cond_2e

    .line 503
    goto :goto_20

    .line 504
    :cond_2e
    move/from16 v20, p8

    .line 506
    :goto_20
    and-int/lit16 v15, v14, 0x200

    .line 508
    if-eqz v15, :cond_2f

    .line 510
    invoke-static {v2, v6}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 513
    move-result-object v6

    .line 514
    and-int v3, v3, v22

    .line 516
    move-object v15, v4

    .line 517
    move-object/from16 v23, v6

    .line 519
    :goto_21
    move-object/from16 v16, v7

    .line 521
    move-object/from16 v18, v8

    .line 523
    move-object/from16 v24, v9

    .line 525
    move-object/from16 v21, v11

    .line 527
    move/from16 v19, v13

    .line 529
    move/from16 v22, v20

    .line 531
    const v4, -0x7b81c7d6

    .line 534
    goto :goto_22

    .line 535
    :cond_2f
    move-object/from16 v23, p9

    .line 537
    move-object v15, v4

    .line 538
    goto :goto_21

    .line 539
    :goto_22
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 542
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 545
    move-result v6

    .line 546
    if-eqz v6, :cond_30

    .line 548
    const-string v6, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:79)"

    .line 550
    invoke-static {v4, v3, v0, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 553
    :cond_30
    and-int/lit8 v4, v3, 0xe

    .line 555
    shr-int/lit8 v6, v3, 0xf

    .line 557
    and-int/lit8 v6, v6, 0x70

    .line 559
    or-int/2addr v4, v6

    .line 560
    invoke-static {v1, v10, v2, v4}, Landroidx/compose/foundation/lazy/grid/p;->y(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/grid/m1;

    .line 563
    move-result-object v4

    .line 564
    shr-int/lit8 v6, v3, 0x3

    .line 566
    and-int/lit8 v7, v6, 0xe

    .line 568
    or-int v7, v7, v17

    .line 570
    and-int/lit8 v8, v6, 0x70

    .line 572
    or-int/2addr v7, v8

    .line 573
    and-int/lit16 v8, v3, 0x1c00

    .line 575
    or-int/2addr v7, v8

    .line 576
    const v8, 0xe000

    .line 579
    and-int/2addr v8, v3

    .line 580
    or-int/2addr v7, v8

    .line 581
    const/high16 v8, 0x380000

    .line 583
    and-int/2addr v8, v6

    .line 584
    or-int/2addr v7, v8

    .line 585
    const/high16 v8, 0x1c00000

    .line 587
    and-int/2addr v8, v6

    .line 588
    or-int/2addr v7, v8

    .line 589
    const/high16 v8, 0xe000000

    .line 591
    and-int/2addr v6, v8

    .line 592
    or-int/2addr v6, v7

    .line 593
    shl-int/lit8 v7, v3, 0xc

    .line 595
    const/high16 v8, 0x70000000

    .line 597
    and-int/2addr v7, v8

    .line 598
    or-int v28, v6, v7

    .line 600
    shr-int/lit8 v3, v3, 0x12

    .line 602
    and-int/lit8 v3, v3, 0xe

    .line 604
    shl-int/2addr v0, v5

    .line 605
    and-int/lit8 v0, v0, 0x70

    .line 607
    or-int v29, v3, v0

    .line 609
    const/16 v30, 0x0

    .line 611
    const/16 v20, 0x1

    .line 613
    move-object/from16 v26, p10

    .line 615
    move-object/from16 v27, v2

    .line 617
    move-object/from16 v17, v4

    .line 619
    move-object/from16 v25, v10

    .line 621
    invoke-static/range {v15 .. v30}, Landroidx/compose/foundation/lazy/grid/n0;->b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/lazy/grid/m1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 624
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 627
    move-result v0

    .line 628
    if-eqz v0, :cond_31

    .line 630
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 633
    :cond_31
    move-object v2, v15

    .line 634
    move-object/from16 v3, v16

    .line 636
    move-object/from16 v4, v18

    .line 638
    move/from16 v5, v19

    .line 640
    move-object/from16 v8, v21

    .line 642
    move/from16 v9, v22

    .line 644
    move-object/from16 v10, v23

    .line 646
    move-object/from16 v6, v24

    .line 648
    move-object/from16 v7, v25

    .line 650
    goto :goto_23

    .line 651
    :cond_32
    move-object/from16 v27, v2

    .line 653
    invoke-interface/range {v27 .. v27}, Landroidx/compose/runtime/h0;->E()V

    .line 656
    move-object/from16 v6, p5

    .line 658
    move/from16 v9, p8

    .line 660
    move-object v2, v7

    .line 661
    move-object v3, v8

    .line 662
    move-object v4, v10

    .line 663
    move v5, v13

    .line 664
    move-object v7, v15

    .line 665
    move-object/from16 v8, p7

    .line 667
    move-object/from16 v10, p9

    .line 669
    :goto_23
    invoke-interface/range {v27 .. v27}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 672
    move-result-object v15

    .line 673
    if-eqz v15, :cond_33

    .line 675
    new-instance v0, Landroidx/compose/foundation/lazy/grid/l;

    .line 677
    move-object/from16 v11, p10

    .line 679
    move/from16 v13, p13

    .line 681
    invoke-direct/range {v0 .. v14}, Landroidx/compose/foundation/lazy/grid/l;-><init>(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;III)V

    .line 684
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 686
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 689
    :cond_33
    return-void
.end method

.method public static final l(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
    .locals 28
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1553
        key = 0x588990d0
        startOffset = 0x114e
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
    const v0, 0x588990d0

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
    const/high16 v10, 0x30000

    .line 142
    and-int/2addr v10, v11

    .line 143
    if-nez v10, :cond_10

    .line 145
    and-int/lit8 v10, v12, 0x20

    .line 147
    if-nez v10, :cond_e

    .line 149
    move-object/from16 v10, p5

    .line 151
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 154
    move-result v14

    .line 155
    if-eqz v14, :cond_f

    .line 157
    const/high16 v14, 0x20000

    .line 159
    goto :goto_a

    .line 160
    :cond_e
    move-object/from16 v10, p5

    .line 162
    :cond_f
    const/high16 v14, 0x10000

    .line 164
    :goto_a
    or-int/2addr v2, v14

    .line 165
    goto :goto_b

    .line 166
    :cond_10
    move-object/from16 v10, p5

    .line 168
    :goto_b
    and-int/lit8 v14, v12, 0x40

    .line 170
    const/high16 v15, 0x180000

    .line 172
    if-eqz v14, :cond_12

    .line 174
    or-int/2addr v2, v15

    .line 175
    :cond_11
    move-object/from16 v15, p6

    .line 177
    goto :goto_d

    .line 178
    :cond_12
    and-int/2addr v15, v11

    .line 179
    if-nez v15, :cond_11

    .line 181
    move-object/from16 v15, p6

    .line 183
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 186
    move-result v16

    .line 187
    if-eqz v16, :cond_13

    .line 189
    const/high16 v16, 0x100000

    .line 191
    goto :goto_c

    .line 192
    :cond_13
    const/high16 v16, 0x80000

    .line 194
    :goto_c
    or-int v2, v2, v16

    .line 196
    :goto_d
    const/high16 v16, 0xc00000

    .line 198
    and-int v16, v11, v16

    .line 200
    if-nez v16, :cond_16

    .line 202
    and-int/lit16 v0, v12, 0x80

    .line 204
    if-nez v0, :cond_14

    .line 206
    move-object/from16 v0, p7

    .line 208
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 211
    move-result v17

    .line 212
    if-eqz v17, :cond_15

    .line 214
    const/high16 v17, 0x800000

    .line 216
    goto :goto_e

    .line 217
    :cond_14
    move-object/from16 v0, p7

    .line 219
    :cond_15
    const/high16 v17, 0x400000

    .line 221
    :goto_e
    or-int v2, v2, v17

    .line 223
    goto :goto_f

    .line 224
    :cond_16
    move-object/from16 v0, p7

    .line 226
    :goto_f
    and-int/lit16 v0, v12, 0x100

    .line 228
    const/high16 v17, 0x6000000

    .line 230
    if-eqz v0, :cond_18

    .line 232
    or-int v2, v2, v17

    .line 234
    :cond_17
    move/from16 v17, v0

    .line 236
    move/from16 v0, p8

    .line 238
    goto :goto_11

    .line 239
    :cond_18
    and-int v17, v11, v17

    .line 241
    if-nez v17, :cond_17

    .line 243
    move/from16 v17, v0

    .line 245
    move/from16 v0, p8

    .line 247
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 250
    move-result v18

    .line 251
    if-eqz v18, :cond_19

    .line 253
    const/high16 v18, 0x4000000

    .line 255
    goto :goto_10

    .line 256
    :cond_19
    const/high16 v18, 0x2000000

    .line 258
    :goto_10
    or-int v2, v2, v18

    .line 260
    :goto_11
    const/high16 v18, 0x30000000

    .line 262
    and-int v18, v11, v18

    .line 264
    move-object/from16 v0, p9

    .line 266
    if-nez v18, :cond_1b

    .line 268
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 271
    move-result v18

    .line 272
    if-eqz v18, :cond_1a

    .line 274
    const/high16 v18, 0x20000000

    .line 276
    goto :goto_12

    .line 277
    :cond_1a
    const/high16 v18, 0x10000000

    .line 279
    :goto_12
    or-int v2, v2, v18

    .line 281
    :cond_1b
    const v18, 0x12492493

    .line 284
    and-int v0, v2, v18

    .line 286
    const/16 v18, 0x1

    .line 288
    move/from16 p10, v3

    .line 290
    const v3, 0x12492492

    .line 293
    const/4 v4, 0x0

    .line 294
    if-eq v0, v3, :cond_1c

    .line 296
    move/from16 v0, v18

    .line 298
    goto :goto_13

    .line 299
    :cond_1c
    move v0, v4

    .line 300
    :goto_13
    and-int/lit8 v3, v2, 0x1

    .line 302
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 305
    move-result v0

    .line 306
    if-eqz v0, :cond_2d

    .line 308
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 311
    and-int/lit8 v0, v11, 0x1

    .line 313
    const v3, -0x1c00001

    .line 316
    const v19, -0x70001

    .line 319
    if-eqz v0, :cond_21

    .line 321
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 324
    move-result v0

    .line 325
    if-eqz v0, :cond_1d

    .line 327
    goto :goto_14

    .line 328
    :cond_1d
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 331
    and-int/lit8 v0, v12, 0x4

    .line 333
    if-eqz v0, :cond_1e

    .line 335
    and-int/lit16 v2, v2, -0x381

    .line 337
    :cond_1e
    and-int/lit8 v0, v12, 0x20

    .line 339
    if-eqz v0, :cond_1f

    .line 341
    and-int v2, v2, v19

    .line 343
    :cond_1f
    and-int/lit16 v0, v12, 0x80

    .line 345
    if-eqz v0, :cond_20

    .line 347
    and-int/2addr v2, v3

    .line 348
    :cond_20
    move-object/from16 v14, p1

    .line 350
    move-object/from16 v20, p7

    .line 352
    move/from16 v21, p8

    .line 354
    move-object/from16 v16, v7

    .line 356
    move/from16 v17, v9

    .line 358
    move-object/from16 v18, v10

    .line 360
    move-object/from16 v19, v15

    .line 362
    const v0, 0x588990d0

    .line 365
    move-object v15, v5

    .line 366
    goto/16 :goto_1b

    .line 368
    :cond_21
    :goto_14
    if-eqz p10, :cond_22

    .line 370
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 372
    goto :goto_15

    .line 373
    :cond_22
    move-object/from16 v0, p1

    .line 375
    :goto_15
    and-int/lit8 v20, v12, 0x4

    .line 377
    if-eqz v20, :cond_23

    .line 379
    const/4 v5, 0x3

    .line 380
    invoke-static {v4, v4, v1, v4, v5}, Landroidx/compose/foundation/lazy/grid/f2;->j(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;

    .line 383
    move-result-object v5

    .line 384
    and-int/lit16 v2, v2, -0x381

    .line 386
    :cond_23
    if-eqz v6, :cond_24

    .line 388
    int-to-float v6, v4

    .line 389
    invoke-static {v6}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 392
    move-result-object v6

    .line 393
    goto :goto_16

    .line 394
    :cond_24
    move-object v6, v7

    .line 395
    :goto_16
    if-eqz v8, :cond_25

    .line 397
    move v9, v4

    .line 398
    :cond_25
    and-int/lit8 v7, v12, 0x20

    .line 400
    if-eqz v7, :cond_27

    .line 402
    sget-object v7, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 404
    if-nez v9, :cond_26

    .line 406
    invoke-virtual {v7}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 409
    move-result-object v7

    .line 410
    goto :goto_17

    .line 411
    :cond_26
    invoke-virtual {v7}, Landroidx/compose/foundation/layout/t;->k()Landroidx/compose/foundation/layout/t$n;

    .line 414
    move-result-object v7

    .line 415
    :goto_17
    and-int v2, v2, v19

    .line 417
    goto :goto_18

    .line 418
    :cond_27
    move-object v7, v10

    .line 419
    :goto_18
    if-eqz v14, :cond_28

    .line 421
    sget-object v8, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 423
    invoke-virtual {v8}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 426
    move-result-object v8

    .line 427
    goto :goto_19

    .line 428
    :cond_28
    move-object v8, v15

    .line 429
    :goto_19
    and-int/lit16 v10, v12, 0x80

    .line 431
    if-eqz v10, :cond_29

    .line 433
    sget-object v10, Landroidx/compose/foundation/gestures/q4;->a:Landroidx/compose/foundation/gestures/q4;

    .line 435
    const/4 v14, 0x6

    .line 436
    invoke-virtual {v10, v1, v14}, Landroidx/compose/foundation/gestures/q4;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;

    .line 439
    move-result-object v10

    .line 440
    and-int/2addr v2, v3

    .line 441
    goto :goto_1a

    .line 442
    :cond_29
    move-object/from16 v10, p7

    .line 444
    :goto_1a
    if-eqz v17, :cond_2a

    .line 446
    move-object v14, v0

    .line 447
    move-object v15, v5

    .line 448
    move-object/from16 v16, v6

    .line 450
    move-object/from16 v19, v8

    .line 452
    move/from16 v17, v9

    .line 454
    move-object/from16 v20, v10

    .line 456
    move/from16 v21, v18

    .line 458
    const v0, 0x588990d0

    .line 461
    move-object/from16 v18, v7

    .line 463
    goto :goto_1b

    .line 464
    :cond_2a
    move/from16 v21, p8

    .line 466
    move-object v14, v0

    .line 467
    move-object v15, v5

    .line 468
    move-object/from16 v16, v6

    .line 470
    move-object/from16 v18, v7

    .line 472
    move-object/from16 v19, v8

    .line 474
    move/from16 v17, v9

    .line 476
    move-object/from16 v20, v10

    .line 478
    const v0, 0x588990d0

    .line 481
    :goto_1b
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 484
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 487
    move-result v3

    .line 488
    if-eqz v3, :cond_2b

    .line 490
    const/4 v3, -0x1

    .line 491
    const-string v5, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:110)"

    .line 493
    invoke-static {v0, v2, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 496
    :cond_2b
    invoke-static {v1, v4}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 499
    move-result-object v22

    .line 500
    const v0, 0xffffffe

    .line 503
    and-int v25, v2, v0

    .line 505
    shr-int/lit8 v0, v2, 0x1b

    .line 507
    and-int/lit8 v26, v0, 0xe

    .line 509
    const/16 v27, 0x0

    .line 511
    move-object/from16 v23, p9

    .line 513
    move-object/from16 v24, v1

    .line 515
    invoke-static/range {v13 .. v27}, Landroidx/compose/foundation/lazy/grid/p;->k(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 518
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 521
    move-result v0

    .line 522
    if-eqz v0, :cond_2c

    .line 524
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 527
    :cond_2c
    move-object v2, v14

    .line 528
    move-object v3, v15

    .line 529
    move-object/from16 v4, v16

    .line 531
    move/from16 v5, v17

    .line 533
    move-object/from16 v6, v18

    .line 535
    move-object/from16 v7, v19

    .line 537
    move-object/from16 v8, v20

    .line 539
    move/from16 v9, v21

    .line 541
    goto :goto_1c

    .line 542
    :cond_2d
    move-object/from16 v24, v1

    .line 544
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->E()V

    .line 547
    move-object/from16 v2, p1

    .line 549
    move-object/from16 v8, p7

    .line 551
    move-object v3, v5

    .line 552
    move-object v4, v7

    .line 553
    move v5, v9

    .line 554
    move-object v6, v10

    .line 555
    move-object v7, v15

    .line 556
    move/from16 v9, p8

    .line 558
    :goto_1c
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 561
    move-result-object v13

    .line 562
    if-eqz v13, :cond_2e

    .line 564
    new-instance v0, Landroidx/compose/foundation/lazy/grid/k;

    .line 566
    move-object/from16 v1, p0

    .line 568
    move-object/from16 v10, p9

    .line 570
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/lazy/grid/k;-><init>(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;II)V

    .line 573
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 575
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 578
    :cond_2e
    return-void
.end method

.method private static final m(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v1 .. v15}, Landroidx/compose/foundation/lazy/grid/p;->k(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final n(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v1 .. v13}, Landroidx/compose/foundation/lazy/grid/p;->l(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method public static final synthetic o(III)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/p;->p(III)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final p(III)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    add-int/lit8 v0, p1, -0x1

    .line 3
    mul-int/2addr v0, p2

    .line 4
    sub-int/2addr p0, v0

    .line 5
    div-int p2, p0, p1

    .line 7
    rem-int/2addr p0, p1

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    const/4 v1, 0x0

    .line 14
    move v2, v1

    .line 15
    :goto_0
    if-ge v2, p1, :cond_1

    .line 17
    if-ge v2, p0, :cond_0

    .line 19
    const/4 v3, 0x1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    move v3, v1

    .line 22
    :goto_1
    add-int/2addr v3, p2

    .line 23
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    add-int/lit8 v2, v2, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-object v0
.end method

.method public static final q(Landroidx/compose/foundation/lazy/grid/g1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    .locals 3
    .param p0    # Landroidx/compose/foundation/lazy/grid/g1;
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
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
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
            "Landroidx/compose/foundation/lazy/grid/g1;",
            "Ljava/util/List<",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/foundation/lazy/grid/i0;",
            "-TT;",
            "Landroidx/compose/foundation/lazy/grid/c;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/lazy/grid/g0;",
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
    new-instance v2, Landroidx/compose/foundation/lazy/grid/p$c;

    .line 11
    invoke-direct {v2, p2, v0}, Landroidx/compose/foundation/lazy/grid/p$c;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;)V

    .line 14
    move-object p2, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object p2, v1

    .line 17
    :goto_0
    if-eqz p3, :cond_1

    .line 19
    new-instance v1, Landroidx/compose/foundation/lazy/grid/p$d;

    .line 21
    invoke-direct {v1, p3, v0}, Landroidx/compose/foundation/lazy/grid/p$d;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 24
    :cond_1
    move-object p3, v1

    .line 25
    move-object v1, p4

    .line 26
    new-instance p4, Landroidx/compose/foundation/lazy/grid/p$e;

    .line 28
    invoke-direct {p4, v1, v0}, Landroidx/compose/foundation/lazy/grid/p$e;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;)V

    .line 31
    new-instance v1, Landroidx/compose/foundation/lazy/grid/p$f;

    .line 33
    invoke-direct {v1, p5, v0}, Landroidx/compose/foundation/lazy/grid/p$f;-><init>(Lkotlin/jvm/functions/Function4;Ljava/util/List;)V

    .line 36
    new-instance p5, Landroidx/compose/runtime/internal/z;

    .line 38
    const v0, -0x4297e015

    .line 41
    const/4 v2, 0x1

    .line 42
    invoke-direct {p5, v0, v2, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 45
    invoke-interface/range {p0 .. p5}, Landroidx/compose/foundation/lazy/grid/g1;->m(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 48
    return-void
.end method

.method public static final r(Landroidx/compose/foundation/lazy/grid/g1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    .locals 3
    .param p0    # Landroidx/compose/foundation/lazy/grid/g1;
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
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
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
            "Landroidx/compose/foundation/lazy/grid/g1;",
            "[TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/foundation/lazy/grid/i0;",
            "-TT;",
            "Landroidx/compose/foundation/lazy/grid/c;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/lazy/grid/g0;",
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
    new-instance v2, Landroidx/compose/foundation/lazy/grid/p$h;

    .line 8
    invoke-direct {v2, p2, v0}, Landroidx/compose/foundation/lazy/grid/p$h;-><init>(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;)V

    .line 11
    move-object p2, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p2, v1

    .line 14
    :goto_0
    if-eqz p3, :cond_1

    .line 16
    new-instance v1, Landroidx/compose/foundation/lazy/grid/p$i;

    .line 18
    invoke-direct {v1, p3, v0}, Landroidx/compose/foundation/lazy/grid/p$i;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 21
    :cond_1
    move-object p3, v1

    .line 22
    move-object v1, p4

    .line 23
    new-instance p4, Landroidx/compose/foundation/lazy/grid/p$j;

    .line 25
    invoke-direct {p4, v1, v0}, Landroidx/compose/foundation/lazy/grid/p$j;-><init>(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;)V

    .line 28
    new-instance v1, Landroidx/compose/foundation/lazy/grid/p$a;

    .line 30
    invoke-direct {v1, p5, v0}, Landroidx/compose/foundation/lazy/grid/p$a;-><init>(Lkotlin/jvm/functions/Function4;[Ljava/lang/Object;)V

    .line 33
    new-instance p5, Landroidx/compose/runtime/internal/z;

    .line 35
    const v0, 0x46471afe

    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-direct {p5, v0, v2, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 42
    invoke-interface/range {p0 .. p5}, Landroidx/compose/foundation/lazy/grid/g1;->m(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 45
    return-void
.end method

.method public static s(Landroidx/compose/foundation/lazy/grid/g1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;ILjava/lang/Object;)V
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
    move-object p3, v0

    .line 12
    :cond_1
    and-int/lit8 p6, p6, 0x8

    .line 14
    if-eqz p6, :cond_2

    .line 16
    sget-object p4, Landroidx/compose/foundation/lazy/grid/p$b;->a:Landroidx/compose/foundation/lazy/grid/p$b;

    .line 18
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    move-result v2

    .line 22
    if-eqz p2, :cond_3

    .line 24
    new-instance p6, Landroidx/compose/foundation/lazy/grid/p$c;

    .line 26
    invoke-direct {p6, p2, p1}, Landroidx/compose/foundation/lazy/grid/p$c;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;)V

    .line 29
    move-object v3, p6

    .line 30
    goto :goto_0

    .line 31
    :cond_3
    move-object v3, v0

    .line 32
    :goto_0
    if-eqz p3, :cond_4

    .line 34
    new-instance v0, Landroidx/compose/foundation/lazy/grid/p$d;

    .line 36
    invoke-direct {v0, p3, p1}, Landroidx/compose/foundation/lazy/grid/p$d;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 39
    :cond_4
    move-object v4, v0

    .line 40
    new-instance v5, Landroidx/compose/foundation/lazy/grid/p$e;

    .line 42
    invoke-direct {v5, p4, p1}, Landroidx/compose/foundation/lazy/grid/p$e;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;)V

    .line 45
    new-instance p2, Landroidx/compose/foundation/lazy/grid/p$f;

    .line 47
    invoke-direct {p2, p5, p1}, Landroidx/compose/foundation/lazy/grid/p$f;-><init>(Lkotlin/jvm/functions/Function4;Ljava/util/List;)V

    .line 50
    new-instance v6, Landroidx/compose/runtime/internal/z;

    .line 52
    const p1, -0x4297e015

    .line 55
    const/4 p3, 0x1

    .line 56
    invoke-direct {v6, p1, p3, p2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 59
    move-object v1, p0

    .line 60
    invoke-interface/range {v1 .. v6}, Landroidx/compose/foundation/lazy/grid/g1;->m(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 63
    return-void
.end method

.method public static t(Landroidx/compose/foundation/lazy/grid/g1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;ILjava/lang/Object;)V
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
    move-object p3, v0

    .line 12
    :cond_1
    and-int/lit8 p6, p6, 0x8

    .line 14
    if-eqz p6, :cond_2

    .line 16
    sget-object p4, Landroidx/compose/foundation/lazy/grid/p$g;->a:Landroidx/compose/foundation/lazy/grid/p$g;

    .line 18
    :cond_2
    array-length v2, p1

    .line 19
    if-eqz p2, :cond_3

    .line 21
    new-instance p6, Landroidx/compose/foundation/lazy/grid/p$h;

    .line 23
    invoke-direct {p6, p2, p1}, Landroidx/compose/foundation/lazy/grid/p$h;-><init>(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;)V

    .line 26
    move-object v3, p6

    .line 27
    goto :goto_0

    .line 28
    :cond_3
    move-object v3, v0

    .line 29
    :goto_0
    if-eqz p3, :cond_4

    .line 31
    new-instance v0, Landroidx/compose/foundation/lazy/grid/p$i;

    .line 33
    invoke-direct {v0, p3, p1}, Landroidx/compose/foundation/lazy/grid/p$i;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 36
    :cond_4
    move-object v4, v0

    .line 37
    new-instance v5, Landroidx/compose/foundation/lazy/grid/p$j;

    .line 39
    invoke-direct {v5, p4, p1}, Landroidx/compose/foundation/lazy/grid/p$j;-><init>(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;)V

    .line 42
    new-instance p2, Landroidx/compose/foundation/lazy/grid/p$a;

    .line 44
    invoke-direct {p2, p5, p1}, Landroidx/compose/foundation/lazy/grid/p$a;-><init>(Lkotlin/jvm/functions/Function4;[Ljava/lang/Object;)V

    .line 47
    new-instance v6, Landroidx/compose/runtime/internal/z;

    .line 49
    const p1, 0x46471afe

    .line 52
    const/4 p3, 0x1

    .line 53
    invoke-direct {v6, p1, p3, p2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 56
    move-object v1, p0

    .line 57
    invoke-interface/range {v1 .. v6}, Landroidx/compose/foundation/lazy/grid/g1;->m(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 60
    return-void
.end method

.method public static final u(Landroidx/compose/foundation/lazy/grid/g1;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V
    .locals 3
    .param p0    # Landroidx/compose/foundation/lazy/grid/g1;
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
    .param p3    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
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
            "Landroidx/compose/foundation/lazy/grid/g1;",
            "Ljava/util/List<",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/lazy/grid/i0;",
            "-",
            "Ljava/lang/Integer;",
            "-TT;",
            "Landroidx/compose/foundation/lazy/grid/c;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function5<",
            "-",
            "Landroidx/compose/foundation/lazy/grid/g0;",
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
    new-instance v2, Landroidx/compose/foundation/lazy/grid/p$m;

    .line 11
    invoke-direct {v2, p2, v0}, Landroidx/compose/foundation/lazy/grid/p$m;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 14
    move-object p2, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object p2, v1

    .line 17
    :goto_0
    if-eqz p3, :cond_1

    .line 19
    new-instance v1, Landroidx/compose/foundation/lazy/grid/p$n;

    .line 21
    invoke-direct {v1, p3, v0}, Landroidx/compose/foundation/lazy/grid/p$n;-><init>(Lkotlin/jvm/functions/Function3;Ljava/util/List;)V

    .line 24
    :cond_1
    move-object p3, v1

    .line 25
    move-object v1, p4

    .line 26
    new-instance p4, Landroidx/compose/foundation/lazy/grid/p$o;

    .line 28
    invoke-direct {p4, v1, v0}, Landroidx/compose/foundation/lazy/grid/p$o;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 31
    new-instance v1, Landroidx/compose/foundation/lazy/grid/p$p;

    .line 33
    invoke-direct {v1, p5, v0}, Landroidx/compose/foundation/lazy/grid/p$p;-><init>(Lkotlin/jvm/functions/Function5;Ljava/util/List;)V

    .line 36
    new-instance p5, Landroidx/compose/runtime/internal/z;

    .line 38
    const v0, -0x73c450aa

    .line 41
    const/4 v2, 0x1

    .line 42
    invoke-direct {p5, v0, v2, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 45
    invoke-interface/range {p0 .. p5}, Landroidx/compose/foundation/lazy/grid/g1;->m(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 48
    return-void
.end method

.method public static final v(Landroidx/compose/foundation/lazy/grid/g1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V
    .locals 3
    .param p0    # Landroidx/compose/foundation/lazy/grid/g1;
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
    .param p3    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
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
            "Landroidx/compose/foundation/lazy/grid/g1;",
            "[TT;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/lazy/grid/i0;",
            "-",
            "Ljava/lang/Integer;",
            "-TT;",
            "Landroidx/compose/foundation/lazy/grid/c;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function5<",
            "-",
            "Landroidx/compose/foundation/lazy/grid/g0;",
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
    new-instance v2, Landroidx/compose/foundation/lazy/grid/p$r;

    .line 8
    invoke-direct {v2, p2, v0}, Landroidx/compose/foundation/lazy/grid/p$r;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 11
    move-object p2, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p2, v1

    .line 14
    :goto_0
    if-eqz p3, :cond_1

    .line 16
    new-instance v1, Landroidx/compose/foundation/lazy/grid/p$s;

    .line 18
    invoke-direct {v1, p3, v0}, Landroidx/compose/foundation/lazy/grid/p$s;-><init>(Lkotlin/jvm/functions/Function3;[Ljava/lang/Object;)V

    .line 21
    :cond_1
    move-object p3, v1

    .line 22
    move-object v1, p4

    .line 23
    new-instance p4, Landroidx/compose/foundation/lazy/grid/p$t;

    .line 25
    invoke-direct {p4, v1, v0}, Landroidx/compose/foundation/lazy/grid/p$t;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 28
    new-instance v1, Landroidx/compose/foundation/lazy/grid/p$k;

    .line 30
    invoke-direct {v1, p5, v0}, Landroidx/compose/foundation/lazy/grid/p$k;-><init>(Lkotlin/jvm/functions/Function5;[Ljava/lang/Object;)V

    .line 33
    new-instance p5, Landroidx/compose/runtime/internal/z;

    .line 35
    const v0, 0x2f002eb

    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-direct {p5, v0, v2, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 42
    invoke-interface/range {p0 .. p5}, Landroidx/compose/foundation/lazy/grid/g1;->m(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 45
    return-void
.end method

.method public static w(Landroidx/compose/foundation/lazy/grid/g1;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;ILjava/lang/Object;)V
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
    move-object p3, v0

    .line 12
    :cond_1
    and-int/lit8 p6, p6, 0x8

    .line 14
    if-eqz p6, :cond_2

    .line 16
    sget-object p4, Landroidx/compose/foundation/lazy/grid/p$l;->a:Landroidx/compose/foundation/lazy/grid/p$l;

    .line 18
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    move-result v2

    .line 22
    if-eqz p2, :cond_3

    .line 24
    new-instance p6, Landroidx/compose/foundation/lazy/grid/p$m;

    .line 26
    invoke-direct {p6, p2, p1}, Landroidx/compose/foundation/lazy/grid/p$m;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 29
    move-object v3, p6

    .line 30
    goto :goto_0

    .line 31
    :cond_3
    move-object v3, v0

    .line 32
    :goto_0
    if-eqz p3, :cond_4

    .line 34
    new-instance v0, Landroidx/compose/foundation/lazy/grid/p$n;

    .line 36
    invoke-direct {v0, p3, p1}, Landroidx/compose/foundation/lazy/grid/p$n;-><init>(Lkotlin/jvm/functions/Function3;Ljava/util/List;)V

    .line 39
    :cond_4
    move-object v4, v0

    .line 40
    new-instance v5, Landroidx/compose/foundation/lazy/grid/p$o;

    .line 42
    invoke-direct {v5, p4, p1}, Landroidx/compose/foundation/lazy/grid/p$o;-><init>(Lkotlin/jvm/functions/Function2;Ljava/util/List;)V

    .line 45
    new-instance p2, Landroidx/compose/foundation/lazy/grid/p$p;

    .line 47
    invoke-direct {p2, p5, p1}, Landroidx/compose/foundation/lazy/grid/p$p;-><init>(Lkotlin/jvm/functions/Function5;Ljava/util/List;)V

    .line 50
    new-instance v6, Landroidx/compose/runtime/internal/z;

    .line 52
    const p1, -0x73c450aa

    .line 55
    const/4 p3, 0x1

    .line 56
    invoke-direct {v6, p1, p3, p2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 59
    move-object v1, p0

    .line 60
    invoke-interface/range {v1 .. v6}, Landroidx/compose/foundation/lazy/grid/g1;->m(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 63
    return-void
.end method

.method public static x(Landroidx/compose/foundation/lazy/grid/g1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;ILjava/lang/Object;)V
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
    move-object p3, v0

    .line 12
    :cond_1
    and-int/lit8 p6, p6, 0x8

    .line 14
    if-eqz p6, :cond_2

    .line 16
    sget-object p4, Landroidx/compose/foundation/lazy/grid/p$q;->a:Landroidx/compose/foundation/lazy/grid/p$q;

    .line 18
    :cond_2
    array-length v2, p1

    .line 19
    if-eqz p2, :cond_3

    .line 21
    new-instance p6, Landroidx/compose/foundation/lazy/grid/p$r;

    .line 23
    invoke-direct {p6, p2, p1}, Landroidx/compose/foundation/lazy/grid/p$r;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 26
    move-object v3, p6

    .line 27
    goto :goto_0

    .line 28
    :cond_3
    move-object v3, v0

    .line 29
    :goto_0
    if-eqz p3, :cond_4

    .line 31
    new-instance v0, Landroidx/compose/foundation/lazy/grid/p$s;

    .line 33
    invoke-direct {v0, p3, p1}, Landroidx/compose/foundation/lazy/grid/p$s;-><init>(Lkotlin/jvm/functions/Function3;[Ljava/lang/Object;)V

    .line 36
    :cond_4
    move-object v4, v0

    .line 37
    new-instance v5, Landroidx/compose/foundation/lazy/grid/p$t;

    .line 39
    invoke-direct {v5, p4, p1}, Landroidx/compose/foundation/lazy/grid/p$t;-><init>(Lkotlin/jvm/functions/Function2;[Ljava/lang/Object;)V

    .line 42
    new-instance p2, Landroidx/compose/foundation/lazy/grid/p$k;

    .line 44
    invoke-direct {p2, p5, p1}, Landroidx/compose/foundation/lazy/grid/p$k;-><init>(Lkotlin/jvm/functions/Function5;[Ljava/lang/Object;)V

    .line 47
    new-instance v6, Landroidx/compose/runtime/internal/z;

    .line 49
    const p1, 0x2f002eb

    .line 52
    const/4 p3, 0x1

    .line 53
    invoke-direct {v6, p1, p3, p2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 56
    move-object v1, p0

    .line 57
    invoke-interface/range {v1 .. v6}, Landroidx/compose/foundation/lazy/grid/g1;->m(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 60
    return-void
.end method

.method private static final y(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/grid/m1;
    .locals 5
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x28d0
        key = -0x48f4d41
        startOffset = 0x250f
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
    const-string v0, "androidx.compose.foundation.lazy.grid.rememberColumnWidthSums (LazyGridDsl.kt:221)"

    .line 9
    const v1, -0x48f4d41

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 v0, p3, 0xe

    .line 18
    xor-int/lit8 v0, v0, 0x6

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x1

    .line 22
    const/4 v3, 0x4

    .line 23
    if-le v0, v3, :cond_1

    .line 25
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2

    .line 31
    :cond_1
    and-int/lit8 v0, p3, 0x6

    .line 33
    if-ne v0, v3, :cond_3

    .line 35
    :cond_2
    move v0, v2

    .line 36
    goto :goto_0

    .line 37
    :cond_3
    move v0, v1

    .line 38
    :goto_0
    and-int/lit8 v3, p3, 0x70

    .line 40
    xor-int/lit8 v3, v3, 0x30

    .line 42
    const/16 v4, 0x20

    .line 44
    if-le v3, v4, :cond_4

    .line 46
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_5

    .line 52
    :cond_4
    and-int/lit8 p3, p3, 0x30

    .line 54
    if-ne p3, v4, :cond_6

    .line 56
    :cond_5
    move v1, v2

    .line 57
    :cond_6
    or-int p3, v0, v1

    .line 59
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 62
    move-result-object v0

    .line 63
    if-nez p3, :cond_7

    .line 65
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 67
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 70
    move-result-object p3

    .line 71
    if-ne v0, p3, :cond_8

    .line 73
    :cond_7
    new-instance v0, Landroidx/compose/foundation/lazy/grid/d;

    .line 75
    new-instance p3, Landroidx/compose/foundation/lazy/grid/j;

    .line 77
    invoke-direct {p3, p0, p1}, Landroidx/compose/foundation/lazy/grid/j;-><init>(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$e;)V

    .line 80
    invoke-direct {v0, p3}, Landroidx/compose/foundation/lazy/grid/d;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 83
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 86
    :cond_8
    check-cast v0, Landroidx/compose/foundation/lazy/grid/m1;

    .line 88
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 91
    move-result p0

    .line 92
    if-eqz p0, :cond_9

    .line 94
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 97
    :cond_9
    return-object v0
.end method

.method private static final z(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/grid/l1;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/ui/unit/c;->x()J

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
    const-string v0, "LazyVerticalGrid\'s width should be bound by parent."

    .line 17
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 20
    :goto_0
    invoke-virtual {p3}, Landroidx/compose/ui/unit/c;->x()J

    .line 23
    move-result-wide v0

    .line 24
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 27
    move-result v4

    .line 28
    invoke-interface {p1}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 31
    move-result p3

    .line 32
    invoke-interface {p2, p3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 35
    move-result p3

    .line 36
    invoke-interface {p0, p2, v4, p3}, Landroidx/compose/foundation/lazy/grid/b;->a(Landroidx/compose/ui/unit/e;II)Ljava/util/List;

    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->Z5(Ljava/util/Collection;)[I

    .line 43
    move-result-object v5

    .line 44
    array-length p0, v5

    .line 45
    new-array v7, p0, [I

    .line 47
    sget-object v6, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 49
    move-object v2, p1

    .line 50
    move-object v3, p2

    .line 51
    invoke-interface/range {v2 .. v7}, Landroidx/compose/foundation/layout/t$e;->c(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V

    .line 54
    new-instance p0, Landroidx/compose/foundation/lazy/grid/l1;

    .line 56
    invoke-direct {p0, v5, v7}, Landroidx/compose/foundation/lazy/grid/l1;-><init>([I[I)V

    .line 59
    return-object p0
.end method
