.class public final Landroidx/compose/foundation/text/y1;
.super Ljava/lang/Object;
.source "BasicText.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBasicText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/BasicTextKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,749:1\n75#2:750\n75#2:751\n75#2:764\n75#2:765\n75#2:790\n75#2:791\n75#2:804\n1047#3,6:752\n1047#3,6:758\n1047#3,6:792\n1047#3,6:798\n1047#3,6:829\n1047#3,6:835\n1047#3,6:850\n1047#3,6:856\n1047#3,6:862\n1047#3,6:868\n1047#3,6:874\n1047#3,6:880\n1047#3,6:886\n1047#3,6:892\n1047#3,6:898\n124#4,6:766\n131#4,6:781\n138#4:789\n124#4,6:805\n131#4,6:820\n138#4:828\n81#4,6:904\n88#4,6:919\n96#4:928\n327#5,9:772\n336#5,2:787\n327#5,9:811\n336#5,2:826\n402#5,9:910\n411#5,3:925\n304#6,2:841\n71#6,3:843\n75#6:848\n306#6:849\n1#7:846\n1#7:847\n85#8:929\n117#8,2:930\n*S KotlinDebug\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/BasicTextKt\n*L\n105#1:750\n108#1:751\n120#1:764\n134#1:765\n203#1:790\n206#1:791\n220#1:804\n110#1:752,6\n113#1:758,6\n208#1:792,6\n211#1:798,6\n254#1:829,6\n270#1:835,6\n651#1:850,6\n658#1:856,6\n660#1:862,6\n671#1:868,6\n676#1:874,6\n695#1:880,6\n714#1:886,6\n718#1:892,6\n719#1:898,6\n155#1:766,6\n155#1:781,6\n155#1:789\n231#1:805,6\n231#1:820,6\n231#1:828\n686#1:904,6\n686#1:919,6\n686#1:928\n155#1:772,9\n155#1:787,2\n231#1:811,9\n231#1:826,2\n686#1:910,9\n686#1:925,3\n553#1:841,2\n553#1:843,3\n553#1:848\n553#1:849\n553#1:847\n254#1:929\n254#1:930,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a8\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001a\u0083\u0001\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0016\u0008\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000e2\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a\u0099\u0001\u0010\u001b\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00172\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0016\u0008\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000e2\u0014\u0008\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u00182\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001aw\u0010\u001d\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0016\u0008\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000e2\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a\u008d\u0001\u0010\u001f\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00172\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0016\u0008\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000e2\u0014\u0008\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u00182\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 \u001aa\u0010!\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0016\u0008\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008!\u0010\"\u001aw\u0010#\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00172\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0016\u0008\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0014\u0008\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u0018H\u0007\u00a2\u0006\u0004\u0008#\u0010$\u001ak\u0010%\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0016\u0008\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008%\u0010&\u001a\u0081\u0001\u0010\'\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00172\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0016\u0008\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000e2\u0014\u0008\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u0018H\u0007\u00a2\u0006\u0004\u0008\'\u0010(\u001a%\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0+2\u0008\u0010*\u001a\u0004\u0018\u00010)H\u0002\u00a2\u0006\u0004\u0008-\u0010.\u001aG\u00107\u001a\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u000205\u0012\u000c\u0012\n\u0012\u0004\u0012\u000206\u0018\u00010204\u0018\u00010/2\u000c\u00101\u001a\u0008\u0012\u0004\u0012\u0002000/2\u000c\u00103\u001a\u0008\u0012\u0004\u0012\u00020\u000c02H\u0002\u00a2\u0006\u0004\u00087\u00108\u001a\u00c9\u0001\u0010D\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010:\u001a\u0002092\u0014\u0010=\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020<0;\u0018\u00010/2\u001c\u0010?\u001a\u0018\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010>0/\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0010A\u001a\u0004\u0018\u00010@2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0014\u0010C\u001a\u0010\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002\u00a2\u0006\u0004\u0008D\u0010E\u001a\u00b7\u0001\u0010G\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00172\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0006\u0010F\u001a\u00020\u000c2\u0014\u0008\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010:\u001a\u0002092\u0008\u0010A\u001a\u0004\u0018\u00010@2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0014\u0010C\u001a\u0010\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00062\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003\u00a2\u0006\u0004\u0008G\u0010H\u00a8\u0006J\u00b2\u0006\u000e\u0010I\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "",
        "text",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/text/m4;",
        "",
        "onTextLayout",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "",
        "softWrap",
        "",
        "maxLines",
        "minLines",
        "Landroidx/compose/ui/graphics/o2;",
        "color",
        "Landroidx/compose/foundation/text/m6;",
        "autoSize",
        "A",
        "(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/text/f;",
        "",
        "Landroidx/compose/foundation/text/y4;",
        "inlineContent",
        "y",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V",
        "C",
        "(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/runtime/h0;II)V",
        "z",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/runtime/h0;II)V",
        "x",
        "(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILandroidx/compose/runtime/h0;II)V",
        "v",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;Landroidx/compose/runtime/h0;II)V",
        "w",
        "(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/runtime/h0;II)V",
        "B",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/text/selection/w3;",
        "selectionRegistrar",
        "Landroidx/compose/runtime/saveable/d0;",
        "",
        "b0",
        "(Landroidx/compose/foundation/text/selection/w3;)Landroidx/compose/runtime/saveable/d0;",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "Lkotlin/Function0;",
        "shouldMeasureLinks",
        "Lkotlin/Pair;",
        "Landroidx/compose/ui/layout/t2;",
        "Landroidx/compose/ui/unit/r;",
        "a0",
        "(Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/util/List;",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "Lo0/j;",
        "onPlaceholderLayout",
        "Landroidx/compose/foundation/text/modifiers/p;",
        "selectionController",
        "Landroidx/compose/foundation/text/modifiers/b0$a;",
        "onShowTranslation",
        "e0",
        "(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/text/font/y$b;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;)Landroidx/compose/ui/g0;",
        "hasInlineContent",
        "Q",
        "(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/v4;IZIILandroidx/compose/ui/text/font/y$b;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V",
        "displayedText",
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
        "SMAP\nBasicText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/BasicTextKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,749:1\n75#2:750\n75#2:751\n75#2:764\n75#2:765\n75#2:790\n75#2:791\n75#2:804\n1047#3,6:752\n1047#3,6:758\n1047#3,6:792\n1047#3,6:798\n1047#3,6:829\n1047#3,6:835\n1047#3,6:850\n1047#3,6:856\n1047#3,6:862\n1047#3,6:868\n1047#3,6:874\n1047#3,6:880\n1047#3,6:886\n1047#3,6:892\n1047#3,6:898\n124#4,6:766\n131#4,6:781\n138#4:789\n124#4,6:805\n131#4,6:820\n138#4:828\n81#4,6:904\n88#4,6:919\n96#4:928\n327#5,9:772\n336#5,2:787\n327#5,9:811\n336#5,2:826\n402#5,9:910\n411#5,3:925\n304#6,2:841\n71#6,3:843\n75#6:848\n306#6:849\n1#7:846\n1#7:847\n85#8:929\n117#8,2:930\n*S KotlinDebug\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/BasicTextKt\n*L\n105#1:750\n108#1:751\n120#1:764\n134#1:765\n203#1:790\n206#1:791\n220#1:804\n110#1:752,6\n113#1:758,6\n208#1:792,6\n211#1:798,6\n254#1:829,6\n270#1:835,6\n651#1:850,6\n658#1:856,6\n660#1:862,6\n671#1:868,6\n676#1:874,6\n695#1:880,6\n714#1:886,6\n718#1:892,6\n719#1:898,6\n155#1:766,6\n155#1:781,6\n155#1:789\n231#1:805,6\n231#1:820,6\n231#1:828\n686#1:904,6\n686#1:919,6\n686#1:928\n155#1:772,9\n155#1:787,2\n231#1:811,9\n231#1:826,2\n686#1:910,9\n686#1:925,3\n553#1:841,2\n553#1:843,3\n553#1:848\n553#1:849\n553#1:847\n254#1:929\n254#1:930,2\n*E\n"
    }
.end annotation


# direct methods
.method public static final A(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;II)V
    .locals 38
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/o2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/text/m6;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1d47
        key = -0x3e089999
        startOffset = 0x1377
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/ui/text/v4;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/m4;",
            "Lkotlin/Unit;",
            ">;IZII",
            "Landroidx/compose/ui/graphics/o2;",
            "Landroidx/compose/foundation/text/m6;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p9

    .line 5
    move/from16 v11, p11

    .line 7
    move/from16 v12, p12

    .line 9
    const v2, -0x3e089999

    .line 12
    move-object/from16 v3, p10

    .line 14
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v3

    .line 18
    and-int/lit8 v4, v11, 0x6

    .line 20
    if-nez v4, :cond_1

    .line 22
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 28
    const/4 v4, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v4, 0x2

    .line 31
    :goto_0
    or-int/2addr v4, v11

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v4, v11

    .line 34
    :goto_1
    and-int/lit8 v6, v12, 0x2

    .line 36
    if-eqz v6, :cond_3

    .line 38
    or-int/lit8 v4, v4, 0x30

    .line 40
    :cond_2
    move-object/from16 v7, p1

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v7, v11, 0x30

    .line 45
    if-nez v7, :cond_2

    .line 47
    move-object/from16 v7, p1

    .line 49
    invoke-interface {v3, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 52
    move-result v8

    .line 53
    if-eqz v8, :cond_4

    .line 55
    const/16 v8, 0x20

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v8, 0x10

    .line 60
    :goto_2
    or-int/2addr v4, v8

    .line 61
    :goto_3
    and-int/lit8 v8, v12, 0x4

    .line 63
    if-eqz v8, :cond_6

    .line 65
    or-int/lit16 v4, v4, 0x180

    .line 67
    :cond_5
    move-object/from16 v9, p2

    .line 69
    goto :goto_5

    .line 70
    :cond_6
    and-int/lit16 v9, v11, 0x180

    .line 72
    if-nez v9, :cond_5

    .line 74
    move-object/from16 v9, p2

    .line 76
    invoke-interface {v3, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 79
    move-result v10

    .line 80
    if-eqz v10, :cond_7

    .line 82
    const/16 v10, 0x100

    .line 84
    goto :goto_4

    .line 85
    :cond_7
    const/16 v10, 0x80

    .line 87
    :goto_4
    or-int/2addr v4, v10

    .line 88
    :goto_5
    and-int/lit8 v10, v12, 0x8

    .line 90
    if-eqz v10, :cond_9

    .line 92
    or-int/lit16 v4, v4, 0xc00

    .line 94
    :cond_8
    move-object/from16 v13, p3

    .line 96
    goto :goto_7

    .line 97
    :cond_9
    and-int/lit16 v13, v11, 0xc00

    .line 99
    if-nez v13, :cond_8

    .line 101
    move-object/from16 v13, p3

    .line 103
    invoke-interface {v3, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 106
    move-result v14

    .line 107
    if-eqz v14, :cond_a

    .line 109
    const/16 v14, 0x800

    .line 111
    goto :goto_6

    .line 112
    :cond_a
    const/16 v14, 0x400

    .line 114
    :goto_6
    or-int/2addr v4, v14

    .line 115
    :goto_7
    and-int/lit8 v14, v12, 0x10

    .line 117
    if-eqz v14, :cond_c

    .line 119
    or-int/lit16 v4, v4, 0x6000

    .line 121
    :cond_b
    move/from16 v15, p4

    .line 123
    goto :goto_9

    .line 124
    :cond_c
    and-int/lit16 v15, v11, 0x6000

    .line 126
    if-nez v15, :cond_b

    .line 128
    move/from16 v15, p4

    .line 130
    invoke-interface {v3, v15}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 133
    move-result v16

    .line 134
    if-eqz v16, :cond_d

    .line 136
    const/16 v16, 0x4000

    .line 138
    goto :goto_8

    .line 139
    :cond_d
    const/16 v16, 0x2000

    .line 141
    :goto_8
    or-int v4, v4, v16

    .line 143
    :goto_9
    and-int/lit8 v16, v12, 0x20

    .line 145
    const/high16 v17, 0x30000

    .line 147
    if-eqz v16, :cond_e

    .line 149
    or-int v4, v4, v17

    .line 151
    move/from16 v5, p5

    .line 153
    goto :goto_b

    .line 154
    :cond_e
    and-int v17, v11, v17

    .line 156
    move/from16 v5, p5

    .line 158
    if-nez v17, :cond_10

    .line 160
    invoke-interface {v3, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 163
    move-result v17

    .line 164
    if-eqz v17, :cond_f

    .line 166
    const/high16 v17, 0x20000

    .line 168
    goto :goto_a

    .line 169
    :cond_f
    const/high16 v17, 0x10000

    .line 171
    :goto_a
    or-int v4, v4, v17

    .line 173
    :cond_10
    :goto_b
    and-int/lit8 v17, v12, 0x40

    .line 175
    const/high16 v18, 0x180000

    .line 177
    if-eqz v17, :cond_11

    .line 179
    or-int v4, v4, v18

    .line 181
    move/from16 v2, p6

    .line 183
    goto :goto_d

    .line 184
    :cond_11
    and-int v18, v11, v18

    .line 186
    move/from16 v2, p6

    .line 188
    if-nez v18, :cond_13

    .line 190
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 193
    move-result v19

    .line 194
    if-eqz v19, :cond_12

    .line 196
    const/high16 v19, 0x100000

    .line 198
    goto :goto_c

    .line 199
    :cond_12
    const/high16 v19, 0x80000

    .line 201
    :goto_c
    or-int v4, v4, v19

    .line 203
    :cond_13
    :goto_d
    and-int/lit16 v2, v12, 0x80

    .line 205
    const/high16 v19, 0xc00000

    .line 207
    if-eqz v2, :cond_15

    .line 209
    or-int v4, v4, v19

    .line 211
    :cond_14
    move/from16 v19, v2

    .line 213
    move/from16 v2, p7

    .line 215
    goto :goto_f

    .line 216
    :cond_15
    and-int v19, v11, v19

    .line 218
    if-nez v19, :cond_14

    .line 220
    move/from16 v19, v2

    .line 222
    move/from16 v2, p7

    .line 224
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 227
    move-result v20

    .line 228
    if-eqz v20, :cond_16

    .line 230
    const/high16 v20, 0x800000

    .line 232
    goto :goto_e

    .line 233
    :cond_16
    const/high16 v20, 0x400000

    .line 235
    :goto_e
    or-int v4, v4, v20

    .line 237
    :goto_f
    and-int/lit16 v2, v12, 0x100

    .line 239
    const/high16 v20, 0x6000000

    .line 241
    if-eqz v2, :cond_18

    .line 243
    or-int v4, v4, v20

    .line 245
    :cond_17
    move/from16 v20, v2

    .line 247
    move-object/from16 v2, p8

    .line 249
    goto :goto_11

    .line 250
    :cond_18
    and-int v20, v11, v20

    .line 252
    if-nez v20, :cond_17

    .line 254
    move/from16 v20, v2

    .line 256
    move-object/from16 v2, p8

    .line 258
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 261
    move-result v21

    .line 262
    if-eqz v21, :cond_19

    .line 264
    const/high16 v21, 0x4000000

    .line 266
    goto :goto_10

    .line 267
    :cond_19
    const/high16 v21, 0x2000000

    .line 269
    :goto_10
    or-int v4, v4, v21

    .line 271
    :goto_11
    and-int/lit16 v2, v12, 0x200

    .line 273
    const/high16 v21, 0x30000000

    .line 275
    if-eqz v2, :cond_1a

    .line 277
    :goto_12
    or-int v4, v4, v21

    .line 279
    goto :goto_14

    .line 280
    :cond_1a
    and-int v21, v11, v21

    .line 282
    if-nez v21, :cond_1d

    .line 284
    const/high16 v21, 0x40000000    # 2.0f

    .line 286
    and-int v21, v11, v21

    .line 288
    if-nez v21, :cond_1b

    .line 290
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 293
    move-result v21

    .line 294
    goto :goto_13

    .line 295
    :cond_1b
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 298
    move-result v21

    .line 299
    :goto_13
    if-eqz v21, :cond_1c

    .line 301
    const/high16 v21, 0x20000000

    .line 303
    goto :goto_12

    .line 304
    :cond_1c
    const/high16 v21, 0x10000000

    .line 306
    goto :goto_12

    .line 307
    :cond_1d
    :goto_14
    const v21, 0x12492493

    .line 310
    and-int v0, v4, v21

    .line 312
    const/16 v21, 0x1

    .line 314
    move/from16 v22, v2

    .line 316
    const v2, 0x12492492

    .line 319
    if-eq v0, v2, :cond_1e

    .line 321
    move/from16 v0, v21

    .line 323
    goto :goto_15

    .line 324
    :cond_1e
    const/4 v0, 0x0

    .line 325
    :goto_15
    and-int/lit8 v2, v4, 0x1

    .line 327
    invoke-interface {v3, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 330
    move-result v0

    .line 331
    if-eqz v0, :cond_33

    .line 333
    if-eqz v6, :cond_1f

    .line 335
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 337
    move-object v7, v0

    .line 338
    :cond_1f
    if-eqz v8, :cond_20

    .line 340
    sget-object v0, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 342
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 345
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 348
    move-result-object v0

    .line 349
    move-object v9, v0

    .line 350
    :cond_20
    if-eqz v10, :cond_21

    .line 352
    const/16 v26, 0x0

    .line 354
    goto :goto_16

    .line 355
    :cond_21
    move-object/from16 v26, v13

    .line 357
    :goto_16
    if-eqz v14, :cond_22

    .line 359
    sget-object v2, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 361
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 364
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 367
    move-result v2

    .line 368
    move/from16 v27, v2

    .line 370
    goto :goto_17

    .line 371
    :cond_22
    move/from16 v27, v15

    .line 373
    :goto_17
    if-eqz v16, :cond_23

    .line 375
    move/from16 v28, v21

    .line 377
    goto :goto_18

    .line 378
    :cond_23
    move/from16 v28, p5

    .line 380
    :goto_18
    if-eqz v17, :cond_24

    .line 382
    const v2, 0x7fffffff

    .line 385
    goto :goto_19

    .line 386
    :cond_24
    move/from16 v2, p6

    .line 388
    :goto_19
    if-eqz v19, :cond_25

    .line 390
    move/from16 v6, v21

    .line 392
    goto :goto_1a

    .line 393
    :cond_25
    move/from16 v6, p7

    .line 395
    :goto_1a
    if-eqz v20, :cond_26

    .line 397
    const/16 v35, 0x0

    .line 399
    goto :goto_1b

    .line 400
    :cond_26
    move-object/from16 v35, p8

    .line 402
    :goto_1b
    if-eqz v22, :cond_27

    .line 404
    const/16 v37, 0x0

    .line 406
    goto :goto_1c

    .line 407
    :cond_27
    move-object/from16 v37, p9

    .line 409
    :goto_1c
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 412
    move-result v8

    .line 413
    if-eqz v8, :cond_28

    .line 415
    const/4 v8, -0x1

    .line 416
    const-string v10, "androidx.compose.foundation.text.BasicText (BasicText.kt:102)"

    .line 418
    const v13, -0x3e089999

    .line 421
    invoke-static {v13, v4, v8, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 424
    :cond_28
    invoke-static {v6, v2}, Landroidx/compose/foundation/text/q4;->h(II)V

    .line 427
    invoke-static {}, Landroidx/compose/foundation/text/selection/e4;->c()Landroidx/compose/runtime/g6;

    .line 430
    move-result-object v8

    .line 431
    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 434
    move-result-object v8

    .line 435
    check-cast v8, Landroidx/compose/foundation/text/selection/w3;

    .line 437
    if-eqz v8, :cond_2d

    .line 439
    const v10, 0x153e95a3

    .line 442
    invoke-interface {v3, v10}, Landroidx/compose/runtime/h0;->N(I)V

    .line 445
    invoke-static {}, Landroidx/compose/foundation/text/selection/x5;->c()Landroidx/compose/runtime/g6;

    .line 448
    move-result-object v10

    .line 449
    invoke-interface {v3, v10}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 452
    move-result-object v10

    .line 453
    check-cast v10, Landroidx/compose/foundation/text/selection/v5;

    .line 455
    invoke-virtual {v10}, Landroidx/compose/foundation/text/selection/v5;->a()J

    .line 458
    move-result-wide v13

    .line 459
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 462
    move-result-object v10

    .line 463
    invoke-static {v8}, Landroidx/compose/foundation/text/y1;->b0(Landroidx/compose/foundation/text/selection/w3;)Landroidx/compose/runtime/saveable/d0;

    .line 466
    move-result-object v15

    .line 467
    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 470
    move-result v16

    .line 471
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 474
    move-result-object v0

    .line 475
    if-nez v16, :cond_29

    .line 477
    sget-object v16, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 479
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 482
    move-result-object v5

    .line 483
    if-ne v0, v5, :cond_2a

    .line 485
    :cond_29
    new-instance v0, Landroidx/compose/foundation/text/r1;

    .line 487
    invoke-direct {v0, v8}, Landroidx/compose/foundation/text/r1;-><init>(Landroidx/compose/foundation/text/selection/w3;)V

    .line 490
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 493
    :cond_2a
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 495
    const/4 v5, 0x0

    .line 496
    invoke-static {v10, v15, v0, v3, v5}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 499
    move-result-object v0

    .line 500
    check-cast v0, Ljava/lang/Number;

    .line 502
    move v10, v4

    .line 503
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 506
    move-result-wide v4

    .line 507
    invoke-interface {v3, v4, v5}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 510
    move-result v0

    .line 511
    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 514
    move-result v15

    .line 515
    or-int/2addr v0, v15

    .line 516
    invoke-interface {v3, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 519
    move-result v15

    .line 520
    or-int/2addr v0, v15

    .line 521
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 524
    move-result-object v15

    .line 525
    if-nez v0, :cond_2b

    .line 527
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 529
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 532
    move-result-object v0

    .line 533
    if-ne v15, v0, :cond_2c

    .line 535
    :cond_2b
    new-instance v0, Landroidx/compose/foundation/text/modifiers/p;

    .line 537
    const/4 v15, 0x0

    .line 538
    const/16 v16, 0x0

    .line 540
    const/16 v19, 0x8

    .line 542
    move-object/from16 p1, v0

    .line 544
    move-wide/from16 p2, v4

    .line 546
    move-object/from16 p4, v8

    .line 548
    move-wide/from16 p5, v13

    .line 550
    move-object/from16 p9, v15

    .line 552
    move-object/from16 p7, v16

    .line 554
    move/from16 p8, v19

    .line 556
    invoke-direct/range {p1 .. p9}, Landroidx/compose/foundation/text/modifiers/p;-><init>(JLandroidx/compose/foundation/text/selection/w3;JLandroidx/compose/foundation/text/modifiers/t;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 559
    move-object/from16 v15, p1

    .line 561
    invoke-interface {v3, v15}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 564
    :cond_2c
    move-object v0, v15

    .line 565
    check-cast v0, Landroidx/compose/foundation/text/modifiers/p;

    .line 567
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 570
    move-object/from16 v34, v0

    .line 572
    goto :goto_1d

    .line 573
    :cond_2d
    move v10, v4

    .line 574
    const v0, 0x1546143f    # 4.0001753E-26f

    .line 577
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 580
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 583
    const/16 v34, 0x0

    .line 585
    :goto_1d
    invoke-static {}, Landroidx/compose/ui/platform/o1;->o()Landroidx/compose/runtime/g6;

    .line 588
    move-result-object v0

    .line 589
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 592
    move-result-object v0

    .line 593
    check-cast v0, Landroidx/compose/ui/text/font/y$b;

    .line 595
    and-int/lit8 v4, v10, 0xe

    .line 597
    shr-int/lit8 v5, v10, 0x3

    .line 599
    and-int/lit8 v5, v5, 0x70

    .line 601
    or-int/2addr v4, v5

    .line 602
    invoke-static {v1, v9, v0, v3, v4}, Landroidx/compose/foundation/text/c2;->e(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/runtime/h0;I)V

    .line 605
    if-nez v34, :cond_2e

    .line 607
    if-nez v26, :cond_2e

    .line 609
    if-eqz v37, :cond_2f

    .line 611
    :cond_2e
    move/from16 v29, v2

    .line 613
    move/from16 v30, v6

    .line 615
    move-object/from16 v25, v9

    .line 617
    goto :goto_1e

    .line 618
    :cond_2f
    const v4, 0x1554c093

    .line 621
    invoke-interface {v3, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 624
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 627
    new-instance v4, Landroidx/compose/foundation/text/modifiers/e0;

    .line 629
    const/4 v5, 0x0

    .line 630
    move-object/from16 p4, v0

    .line 632
    move-object/from16 p2, v1

    .line 634
    move/from16 p7, v2

    .line 636
    move-object/from16 p1, v4

    .line 638
    move-object/from16 p10, v5

    .line 640
    move/from16 p8, v6

    .line 642
    move-object/from16 p3, v9

    .line 644
    move/from16 p5, v27

    .line 646
    move/from16 p6, v28

    .line 648
    move-object/from16 p9, v35

    .line 650
    invoke-direct/range {p1 .. p10}, Landroidx/compose/foundation/text/modifiers/e0;-><init>(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILandroidx/compose/ui/graphics/o2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 653
    move-object/from16 v0, p1

    .line 655
    move-object/from16 v25, p3

    .line 657
    move/from16 v29, p7

    .line 659
    move/from16 v30, p8

    .line 661
    invoke-interface {v7, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 664
    move-result-object v0

    .line 665
    move-object/from16 v23, v7

    .line 667
    goto :goto_1f

    .line 668
    :goto_1e
    const v0, 0x154aedf1

    .line 671
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 674
    new-instance v0, Landroidx/compose/ui/text/f;

    .line 676
    const/4 v2, 0x2

    .line 677
    const/4 v4, 0x0

    .line 678
    invoke-direct {v0, v1, v4, v2, v4}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 681
    invoke-static {}, Landroidx/compose/ui/platform/o1;->o()Landroidx/compose/runtime/g6;

    .line 684
    move-result-object v2

    .line 685
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 688
    move-result-object v2

    .line 689
    move-object/from16 v31, v2

    .line 691
    check-cast v31, Landroidx/compose/ui/text/font/y$b;

    .line 693
    const/16 v36, 0x0

    .line 695
    const/16 v32, 0x0

    .line 697
    const/16 v33, 0x0

    .line 699
    move-object/from16 v24, v0

    .line 701
    move-object/from16 v23, v7

    .line 703
    invoke-static/range {v23 .. v37}, Landroidx/compose/foundation/text/y1;->e0(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/text/font/y$b;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;)Landroidx/compose/ui/g0;

    .line 706
    move-result-object v0

    .line 707
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 710
    :goto_1f
    sget-object v2, Landroidx/compose/foundation/text/l4;->a:Landroidx/compose/foundation/text/l4;

    .line 712
    const/4 v5, 0x0

    .line 713
    invoke-static {v3, v5}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 716
    move-result-wide v4

    .line 717
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 720
    move-result v4

    .line 721
    invoke-static {v3, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 724
    move-result-object v0

    .line 725
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 728
    move-result-object v5

    .line 729
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 731
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 734
    move-result-object v7

    .line 735
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 738
    move-result-object v8

    .line 739
    if-eqz v8, :cond_32

    .line 741
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->A()V

    .line 744
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 747
    move-result v8

    .line 748
    if-eqz v8, :cond_30

    .line 750
    invoke-interface {v3, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 753
    goto :goto_20

    .line 754
    :cond_30
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->v()V

    .line 757
    :goto_20
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->f()Lkotlin/jvm/functions/Function2;

    .line 760
    move-result-object v7

    .line 761
    invoke-static {v3, v2, v7}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 764
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->h()Lkotlin/jvm/functions/Function2;

    .line 767
    move-result-object v2

    .line 768
    invoke-static {v3, v5, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 771
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->a()Lkotlin/jvm/functions/Function1;

    .line 774
    move-result-object v2

    .line 775
    invoke-static {v3, v2}, Landroidx/compose/runtime/q9;->l(Landroidx/compose/runtime/h0;Lkotlin/jvm/functions/Function1;)V

    .line 778
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 781
    move-result-object v2

    .line 782
    invoke-static {v3, v0, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 785
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 788
    move-result-object v0

    .line 789
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 792
    move-result-object v2

    .line 793
    invoke-static {v3, v0, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 796
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->y()V

    .line 799
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 802
    move-result v0

    .line 803
    if-eqz v0, :cond_31

    .line 805
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 808
    :cond_31
    move-object v0, v3

    .line 809
    move-object/from16 v2, v23

    .line 811
    move-object/from16 v3, v25

    .line 813
    move-object/from16 v4, v26

    .line 815
    move/from16 v5, v27

    .line 817
    move/from16 v6, v28

    .line 819
    move/from16 v7, v29

    .line 821
    move/from16 v8, v30

    .line 823
    move-object/from16 v9, v35

    .line 825
    move-object/from16 v10, v37

    .line 827
    goto :goto_21

    .line 828
    :cond_32
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 831
    const/16 v17, 0x0

    .line 833
    throw v17

    .line 834
    :cond_33
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->E()V

    .line 837
    move/from16 v6, p5

    .line 839
    move/from16 v8, p7

    .line 841
    move-object/from16 v10, p9

    .line 843
    move-object v0, v3

    .line 844
    move-object v2, v7

    .line 845
    move-object v3, v9

    .line 846
    move-object v4, v13

    .line 847
    move v5, v15

    .line 848
    move/from16 v7, p6

    .line 850
    move-object/from16 v9, p8

    .line 852
    :goto_21
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 855
    move-result-object v13

    .line 856
    if-eqz v13, :cond_34

    .line 858
    new-instance v0, Landroidx/compose/foundation/text/s1;

    .line 860
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/text/s1;-><init>(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;II)V

    .line 863
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 865
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 868
    :cond_34
    return-void
.end method

.method public static final B(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/runtime/h0;II)V
    .locals 28
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x5029
        key = 0x32bf773b
        startOffset = 0x4d94
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compat"
    .end annotation

    .prologue
    .line 1
    move/from16 v10, p10

    .line 3
    move/from16 v11, p11

    .line 5
    const v0, 0x32bf773b

    .line 8
    move-object/from16 v1, p9

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v10, 0x6

    .line 16
    move-object/from16 v12, p0

    .line 18
    if-nez v2, :cond_1

    .line 20
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v10

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v10

    .line 32
    :goto_1
    and-int/lit8 v3, v11, 0x2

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
    and-int/lit8 v4, v10, 0x30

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
    and-int/lit8 v5, v11, 0x4

    .line 61
    if-eqz v5, :cond_6

    .line 63
    or-int/lit16 v2, v2, 0x180

    .line 65
    :cond_5
    move-object/from16 v6, p2

    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v6, v10, 0x180

    .line 70
    if-nez v6, :cond_5

    .line 72
    move-object/from16 v6, p2

    .line 74
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_7

    .line 80
    const/16 v7, 0x100

    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v7, 0x80

    .line 85
    :goto_4
    or-int/2addr v2, v7

    .line 86
    :goto_5
    and-int/lit8 v7, v11, 0x8

    .line 88
    if-eqz v7, :cond_9

    .line 90
    or-int/lit16 v2, v2, 0xc00

    .line 92
    :cond_8
    move-object/from16 v8, p3

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v8, v10, 0xc00

    .line 97
    if-nez v8, :cond_8

    .line 99
    move-object/from16 v8, p3

    .line 101
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 104
    move-result v9

    .line 105
    if-eqz v9, :cond_a

    .line 107
    const/16 v9, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v9, 0x400

    .line 112
    :goto_6
    or-int/2addr v2, v9

    .line 113
    :goto_7
    and-int/lit8 v9, v11, 0x10

    .line 115
    if-eqz v9, :cond_c

    .line 117
    or-int/lit16 v2, v2, 0x6000

    .line 119
    :cond_b
    move/from16 v13, p4

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v13, v10, 0x6000

    .line 124
    if-nez v13, :cond_b

    .line 126
    move/from16 v13, p4

    .line 128
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 131
    move-result v14

    .line 132
    if-eqz v14, :cond_d

    .line 134
    const/16 v14, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v14, 0x2000

    .line 139
    :goto_8
    or-int/2addr v2, v14

    .line 140
    :goto_9
    and-int/lit8 v14, v11, 0x20

    .line 142
    const/high16 v15, 0x30000

    .line 144
    if-eqz v14, :cond_f

    .line 146
    or-int/2addr v2, v15

    .line 147
    :cond_e
    move/from16 v15, p5

    .line 149
    goto :goto_b

    .line 150
    :cond_f
    and-int/2addr v15, v10

    .line 151
    if-nez v15, :cond_e

    .line 153
    move/from16 v15, p5

    .line 155
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 158
    move-result v16

    .line 159
    if-eqz v16, :cond_10

    .line 161
    const/high16 v16, 0x20000

    .line 163
    goto :goto_a

    .line 164
    :cond_10
    const/high16 v16, 0x10000

    .line 166
    :goto_a
    or-int v2, v2, v16

    .line 168
    :goto_b
    and-int/lit8 v16, v11, 0x40

    .line 170
    const/high16 v17, 0x180000

    .line 172
    if-eqz v16, :cond_11

    .line 174
    or-int v2, v2, v17

    .line 176
    move/from16 v0, p6

    .line 178
    goto :goto_d

    .line 179
    :cond_11
    and-int v17, v10, v17

    .line 181
    move/from16 v0, p6

    .line 183
    if-nez v17, :cond_13

    .line 185
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 188
    move-result v18

    .line 189
    if-eqz v18, :cond_12

    .line 191
    const/high16 v18, 0x100000

    .line 193
    goto :goto_c

    .line 194
    :cond_12
    const/high16 v18, 0x80000

    .line 196
    :goto_c
    or-int v2, v2, v18

    .line 198
    :cond_13
    :goto_d
    and-int/lit16 v0, v11, 0x80

    .line 200
    const/high16 v18, 0xc00000

    .line 202
    if-eqz v0, :cond_15

    .line 204
    or-int v2, v2, v18

    .line 206
    :cond_14
    move/from16 v18, v0

    .line 208
    move/from16 v0, p7

    .line 210
    goto :goto_f

    .line 211
    :cond_15
    and-int v18, v10, v18

    .line 213
    if-nez v18, :cond_14

    .line 215
    move/from16 v18, v0

    .line 217
    move/from16 v0, p7

    .line 219
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 222
    move-result v19

    .line 223
    if-eqz v19, :cond_16

    .line 225
    const/high16 v19, 0x800000

    .line 227
    goto :goto_e

    .line 228
    :cond_16
    const/high16 v19, 0x400000

    .line 230
    :goto_e
    or-int v2, v2, v19

    .line 232
    :goto_f
    and-int/lit16 v0, v11, 0x100

    .line 234
    const/high16 v19, 0x6000000

    .line 236
    if-eqz v0, :cond_18

    .line 238
    or-int v2, v2, v19

    .line 240
    :cond_17
    move/from16 v19, v0

    .line 242
    move-object/from16 v0, p8

    .line 244
    goto :goto_11

    .line 245
    :cond_18
    and-int v19, v10, v19

    .line 247
    if-nez v19, :cond_17

    .line 249
    move/from16 v19, v0

    .line 251
    move-object/from16 v0, p8

    .line 253
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 256
    move-result v20

    .line 257
    if-eqz v20, :cond_19

    .line 259
    const/high16 v20, 0x4000000

    .line 261
    goto :goto_10

    .line 262
    :cond_19
    const/high16 v20, 0x2000000

    .line 264
    :goto_10
    or-int v2, v2, v20

    .line 266
    :goto_11
    const v20, 0x2492493

    .line 269
    and-int v0, v2, v20

    .line 271
    move/from16 p9, v3

    .line 273
    const v3, 0x2492492

    .line 276
    const/16 v20, 0x1

    .line 278
    if-eq v0, v3, :cond_1a

    .line 280
    move/from16 v0, v20

    .line 282
    goto :goto_12

    .line 283
    :cond_1a
    const/4 v0, 0x0

    .line 284
    :goto_12
    and-int/lit8 v3, v2, 0x1

    .line 286
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 289
    move-result v0

    .line 290
    if-eqz v0, :cond_25

    .line 292
    if-eqz p9, :cond_1b

    .line 294
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 296
    move-object v13, v0

    .line 297
    goto :goto_13

    .line 298
    :cond_1b
    move-object v13, v4

    .line 299
    :goto_13
    if-eqz v5, :cond_1c

    .line 301
    sget-object v0, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 303
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 309
    move-result-object v0

    .line 310
    move/from16 v27, v14

    .line 312
    move-object v14, v0

    .line 313
    move/from16 v0, v27

    .line 315
    goto :goto_14

    .line 316
    :cond_1c
    move v0, v14

    .line 317
    move-object v14, v6

    .line 318
    :goto_14
    if-eqz v7, :cond_1d

    .line 320
    const/4 v3, 0x0

    .line 321
    move-object v15, v3

    .line 322
    goto :goto_15

    .line 323
    :cond_1d
    move-object v15, v8

    .line 324
    :goto_15
    if-eqz v9, :cond_1e

    .line 326
    sget-object v3, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 328
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 331
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 334
    move-result v3

    .line 335
    move/from16 v27, v16

    .line 337
    move/from16 v16, v3

    .line 339
    move/from16 v3, v27

    .line 341
    goto :goto_16

    .line 342
    :cond_1e
    move/from16 v3, v16

    .line 344
    move/from16 v16, p4

    .line 346
    :goto_16
    if-eqz v0, :cond_1f

    .line 348
    move/from16 v17, v20

    .line 350
    :goto_17
    const v0, 0x32bf773b

    .line 353
    goto :goto_18

    .line 354
    :cond_1f
    move/from16 v17, p5

    .line 356
    goto :goto_17

    .line 357
    :goto_18
    if-eqz v3, :cond_20

    .line 359
    const v3, 0x7fffffff

    .line 362
    move/from16 v27, v18

    .line 364
    move/from16 v18, v3

    .line 366
    move/from16 v3, v27

    .line 368
    goto :goto_19

    .line 369
    :cond_20
    move/from16 v3, v18

    .line 371
    move/from16 v18, p6

    .line 373
    :goto_19
    if-eqz v3, :cond_21

    .line 375
    move/from16 v3, v19

    .line 377
    move/from16 v19, v20

    .line 379
    goto :goto_1a

    .line 380
    :cond_21
    move/from16 v3, v19

    .line 382
    move/from16 v19, p7

    .line 384
    :goto_1a
    if-eqz v3, :cond_22

    .line 386
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 389
    move-result-object v3

    .line 390
    move-object/from16 v20, v3

    .line 392
    goto :goto_1b

    .line 393
    :cond_22
    move-object/from16 v20, p8

    .line 395
    :goto_1b
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 398
    move-result v3

    .line 399
    if-eqz v3, :cond_23

    .line 401
    const/4 v3, -0x1

    .line 402
    const-string v4, "androidx.compose.foundation.text.BasicText (BasicText.kt:448)"

    .line 404
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 407
    :cond_23
    const v0, 0xffffffe

    .line 410
    and-int v24, v2, v0

    .line 412
    const/16 v21, 0x0

    .line 414
    const/16 v22, 0x0

    .line 416
    const/16 v25, 0x0

    .line 418
    const/16 v26, 0x600

    .line 420
    move-object/from16 v23, v1

    .line 422
    invoke-static/range {v12 .. v26}, Landroidx/compose/foundation/text/y1;->y(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V

    .line 425
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 428
    move-result v0

    .line 429
    if-eqz v0, :cond_24

    .line 431
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 434
    :cond_24
    move-object v2, v13

    .line 435
    move-object v3, v14

    .line 436
    move-object v4, v15

    .line 437
    move/from16 v5, v16

    .line 439
    move/from16 v6, v17

    .line 441
    move/from16 v7, v18

    .line 443
    move/from16 v8, v19

    .line 445
    move-object/from16 v9, v20

    .line 447
    goto :goto_1c

    .line 448
    :cond_25
    move-object/from16 v23, v1

    .line 450
    invoke-interface/range {v23 .. v23}, Landroidx/compose/runtime/h0;->E()V

    .line 453
    move/from16 v5, p4

    .line 455
    move/from16 v7, p6

    .line 457
    move-object/from16 v9, p8

    .line 459
    move-object v2, v4

    .line 460
    move-object v3, v6

    .line 461
    move-object v4, v8

    .line 462
    move/from16 v6, p5

    .line 464
    move/from16 v8, p7

    .line 466
    :goto_1c
    invoke-interface/range {v23 .. v23}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 469
    move-result-object v12

    .line 470
    if-eqz v12, :cond_26

    .line 472
    new-instance v0, Landroidx/compose/foundation/text/q1;

    .line 474
    move-object/from16 v1, p0

    .line 476
    invoke-direct/range {v0 .. v11}, Landroidx/compose/foundation/text/q1;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;II)V

    .line 479
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 481
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 484
    :cond_26
    return-void
.end method

.method public static final C(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/runtime/h0;II)V
    .locals 26
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3c36
        key = -0x46bd8e2e
        startOffset = 0x3a7f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v10, p10

    .line 3
    move/from16 v11, p11

    .line 5
    const v0, -0x46bd8e2e

    .line 8
    move-object/from16 v1, p9

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v10, 0x6

    .line 16
    move-object/from16 v12, p0

    .line 18
    if-nez v2, :cond_1

    .line 20
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v10

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v10

    .line 32
    :goto_1
    and-int/lit8 v3, v11, 0x2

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
    and-int/lit8 v4, v10, 0x30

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
    and-int/lit8 v5, v11, 0x4

    .line 61
    if-eqz v5, :cond_6

    .line 63
    or-int/lit16 v2, v2, 0x180

    .line 65
    :cond_5
    move-object/from16 v6, p2

    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v6, v10, 0x180

    .line 70
    if-nez v6, :cond_5

    .line 72
    move-object/from16 v6, p2

    .line 74
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_7

    .line 80
    const/16 v7, 0x100

    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v7, 0x80

    .line 85
    :goto_4
    or-int/2addr v2, v7

    .line 86
    :goto_5
    and-int/lit8 v7, v11, 0x8

    .line 88
    if-eqz v7, :cond_9

    .line 90
    or-int/lit16 v2, v2, 0xc00

    .line 92
    :cond_8
    move-object/from16 v8, p3

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v8, v10, 0xc00

    .line 97
    if-nez v8, :cond_8

    .line 99
    move-object/from16 v8, p3

    .line 101
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 104
    move-result v9

    .line 105
    if-eqz v9, :cond_a

    .line 107
    const/16 v9, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v9, 0x400

    .line 112
    :goto_6
    or-int/2addr v2, v9

    .line 113
    :goto_7
    and-int/lit8 v9, v11, 0x10

    .line 115
    if-eqz v9, :cond_c

    .line 117
    or-int/lit16 v2, v2, 0x6000

    .line 119
    :cond_b
    move/from16 v13, p4

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v13, v10, 0x6000

    .line 124
    if-nez v13, :cond_b

    .line 126
    move/from16 v13, p4

    .line 128
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 131
    move-result v14

    .line 132
    if-eqz v14, :cond_d

    .line 134
    const/16 v14, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v14, 0x2000

    .line 139
    :goto_8
    or-int/2addr v2, v14

    .line 140
    :goto_9
    and-int/lit8 v14, v11, 0x20

    .line 142
    const/high16 v15, 0x30000

    .line 144
    if-eqz v14, :cond_f

    .line 146
    or-int/2addr v2, v15

    .line 147
    :cond_e
    move/from16 v15, p5

    .line 149
    goto :goto_b

    .line 150
    :cond_f
    and-int/2addr v15, v10

    .line 151
    if-nez v15, :cond_e

    .line 153
    move/from16 v15, p5

    .line 155
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 158
    move-result v16

    .line 159
    if-eqz v16, :cond_10

    .line 161
    const/high16 v16, 0x20000

    .line 163
    goto :goto_a

    .line 164
    :cond_10
    const/high16 v16, 0x10000

    .line 166
    :goto_a
    or-int v2, v2, v16

    .line 168
    :goto_b
    and-int/lit8 v16, v11, 0x40

    .line 170
    const/high16 v17, 0x180000

    .line 172
    if-eqz v16, :cond_11

    .line 174
    or-int v2, v2, v17

    .line 176
    move/from16 v0, p6

    .line 178
    goto :goto_d

    .line 179
    :cond_11
    and-int v17, v10, v17

    .line 181
    move/from16 v0, p6

    .line 183
    if-nez v17, :cond_13

    .line 185
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 188
    move-result v18

    .line 189
    if-eqz v18, :cond_12

    .line 191
    const/high16 v18, 0x100000

    .line 193
    goto :goto_c

    .line 194
    :cond_12
    const/high16 v18, 0x80000

    .line 196
    :goto_c
    or-int v2, v2, v18

    .line 198
    :cond_13
    :goto_d
    and-int/lit16 v0, v11, 0x80

    .line 200
    const/high16 v18, 0xc00000

    .line 202
    if-eqz v0, :cond_15

    .line 204
    or-int v2, v2, v18

    .line 206
    :cond_14
    move/from16 v18, v0

    .line 208
    move/from16 v0, p7

    .line 210
    goto :goto_f

    .line 211
    :cond_15
    and-int v18, v10, v18

    .line 213
    if-nez v18, :cond_14

    .line 215
    move/from16 v18, v0

    .line 217
    move/from16 v0, p7

    .line 219
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 222
    move-result v19

    .line 223
    if-eqz v19, :cond_16

    .line 225
    const/high16 v19, 0x800000

    .line 227
    goto :goto_e

    .line 228
    :cond_16
    const/high16 v19, 0x400000

    .line 230
    :goto_e
    or-int v2, v2, v19

    .line 232
    :goto_f
    and-int/lit16 v0, v11, 0x100

    .line 234
    const/high16 v19, 0x6000000

    .line 236
    if-eqz v0, :cond_18

    .line 238
    or-int v2, v2, v19

    .line 240
    :cond_17
    move/from16 v19, v0

    .line 242
    move-object/from16 v0, p8

    .line 244
    goto :goto_11

    .line 245
    :cond_18
    and-int v19, v10, v19

    .line 247
    if-nez v19, :cond_17

    .line 249
    move/from16 v19, v0

    .line 251
    move-object/from16 v0, p8

    .line 253
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 256
    move-result v20

    .line 257
    if-eqz v20, :cond_19

    .line 259
    const/high16 v20, 0x4000000

    .line 261
    goto :goto_10

    .line 262
    :cond_19
    const/high16 v20, 0x2000000

    .line 264
    :goto_10
    or-int v2, v2, v20

    .line 266
    :goto_11
    const v20, 0x2492493

    .line 269
    and-int v0, v2, v20

    .line 271
    move/from16 p9, v3

    .line 273
    const v3, 0x2492492

    .line 276
    const/16 v20, 0x1

    .line 278
    if-eq v0, v3, :cond_1a

    .line 280
    move/from16 v0, v20

    .line 282
    goto :goto_12

    .line 283
    :cond_1a
    const/4 v0, 0x0

    .line 284
    :goto_12
    and-int/lit8 v3, v2, 0x1

    .line 286
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 289
    move-result v0

    .line 290
    if-eqz v0, :cond_25

    .line 292
    if-eqz p9, :cond_1b

    .line 294
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 296
    move-object v13, v0

    .line 297
    goto :goto_13

    .line 298
    :cond_1b
    move-object v13, v4

    .line 299
    :goto_13
    if-eqz v5, :cond_1c

    .line 301
    sget-object v0, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 303
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 309
    move-result-object v0

    .line 310
    move/from16 v25, v14

    .line 312
    move-object v14, v0

    .line 313
    move/from16 v0, v25

    .line 315
    goto :goto_14

    .line 316
    :cond_1c
    move v0, v14

    .line 317
    move-object v14, v6

    .line 318
    :goto_14
    const/4 v3, 0x0

    .line 319
    if-eqz v7, :cond_1d

    .line 321
    move-object v15, v3

    .line 322
    goto :goto_15

    .line 323
    :cond_1d
    move-object v15, v8

    .line 324
    :goto_15
    if-eqz v9, :cond_1e

    .line 326
    sget-object v4, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 328
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 331
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 334
    move-result v4

    .line 335
    move/from16 v25, v16

    .line 337
    move/from16 v16, v4

    .line 339
    move/from16 v4, v25

    .line 341
    goto :goto_16

    .line 342
    :cond_1e
    move/from16 v4, v16

    .line 344
    move/from16 v16, p4

    .line 346
    :goto_16
    if-eqz v0, :cond_1f

    .line 348
    move/from16 v17, v20

    .line 350
    :goto_17
    const v0, -0x46bd8e2e

    .line 353
    goto :goto_18

    .line 354
    :cond_1f
    move/from16 v17, p5

    .line 356
    goto :goto_17

    .line 357
    :goto_18
    if-eqz v4, :cond_20

    .line 359
    const v4, 0x7fffffff

    .line 362
    move/from16 v25, v18

    .line 364
    move/from16 v18, v4

    .line 366
    move/from16 v4, v25

    .line 368
    goto :goto_19

    .line 369
    :cond_20
    move/from16 v4, v18

    .line 371
    move/from16 v18, p6

    .line 373
    :goto_19
    if-eqz v4, :cond_21

    .line 375
    move/from16 v4, v19

    .line 377
    move/from16 v19, v20

    .line 379
    goto :goto_1a

    .line 380
    :cond_21
    move/from16 v4, v19

    .line 382
    move/from16 v19, p7

    .line 384
    :goto_1a
    if-eqz v4, :cond_22

    .line 386
    move-object/from16 v20, v3

    .line 388
    goto :goto_1b

    .line 389
    :cond_22
    move-object/from16 v20, p8

    .line 391
    :goto_1b
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 394
    move-result v3

    .line 395
    if-eqz v3, :cond_23

    .line 397
    const/4 v3, -0x1

    .line 398
    const-string v4, "androidx.compose.foundation.text.BasicText (BasicText.kt:317)"

    .line 400
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 403
    :cond_23
    const v0, 0xffffffe

    .line 406
    and-int v23, v2, v0

    .line 408
    const/16 v24, 0x200

    .line 410
    const/16 v21, 0x0

    .line 412
    move-object/from16 v22, v1

    .line 414
    invoke-static/range {v12 .. v24}, Landroidx/compose/foundation/text/y1;->A(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;II)V

    .line 417
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 420
    move-result v0

    .line 421
    if-eqz v0, :cond_24

    .line 423
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 426
    :cond_24
    move-object v2, v13

    .line 427
    move-object v3, v14

    .line 428
    move-object v4, v15

    .line 429
    move/from16 v5, v16

    .line 431
    move/from16 v6, v17

    .line 433
    move/from16 v7, v18

    .line 435
    move/from16 v8, v19

    .line 437
    move-object/from16 v9, v20

    .line 439
    goto :goto_1c

    .line 440
    :cond_25
    move-object/from16 v22, v1

    .line 442
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/h0;->E()V

    .line 445
    move/from16 v5, p4

    .line 447
    move/from16 v7, p6

    .line 449
    move-object/from16 v9, p8

    .line 451
    move-object v2, v4

    .line 452
    move-object v3, v6

    .line 453
    move-object v4, v8

    .line 454
    move/from16 v6, p5

    .line 456
    move/from16 v8, p7

    .line 458
    :goto_1c
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 461
    move-result-object v12

    .line 462
    if-eqz v12, :cond_26

    .line 464
    new-instance v0, Landroidx/compose/foundation/text/t1;

    .line 466
    move-object/from16 v1, p0

    .line 468
    invoke-direct/range {v0 .. v11}, Landroidx/compose/foundation/text/t1;-><init>(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;II)V

    .line 471
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 473
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 476
    :cond_26
    return-void
.end method

.method private static final D(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move/from16 v5, p4

    .line 13
    move/from16 v6, p5

    .line 15
    move/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/foundation/text/y1;->v(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method private static final E(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move/from16 v5, p4

    .line 13
    move/from16 v6, p5

    .line 15
    move/from16 v7, p6

    .line 17
    move/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/foundation/text/y1;->w(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method private static final F(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    move/from16 v6, p5

    .line 14
    move/from16 v7, p6

    .line 16
    move/from16 v10, p8

    .line 18
    move-object/from16 v8, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/foundation/text/y1;->x(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILandroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final G(Landroidx/compose/foundation/text/selection/w3;)J
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/selection/w3;->e()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method private static final H(Landroidx/compose/runtime/e5;)Landroidx/compose/ui/text/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/f;",
            ">;)",
            "Landroidx/compose/ui/text/f;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/text/f;

    .line 7
    return-object p0
.end method

.method private static final I(Landroidx/compose/runtime/e5;Landroidx/compose/ui/text/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/f;",
            ">;",
            "Landroidx/compose/ui/text/f;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method private static final J(Landroidx/compose/runtime/e5;Landroidx/compose/foundation/text/modifiers/b0$a;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/b0$a;->j()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/b0$a;->i()Landroidx/compose/ui/text/f;

    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/foundation/text/modifiers/b0$a;->h()Landroidx/compose/ui/text/f;

    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    return-object p0
.end method

.method private static final K(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move/from16 v7, p6

    .line 25
    move/from16 v8, p7

    .line 27
    move-object/from16 v9, p8

    .line 29
    move-object/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move/from16 v15, p13

    .line 35
    move-object/from16 v12, p14

    .line 37
    invoke-static/range {v1 .. v15}, Landroidx/compose/foundation/text/y1;->y(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final L(Landroidx/compose/foundation/text/selection/w3;)J
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/selection/w3;->e()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method private static final M(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move/from16 v7, p6

    .line 19
    move/from16 v8, p7

    .line 21
    move-object/from16 v9, p8

    .line 23
    move-object/from16 v10, p9

    .line 25
    move/from16 v13, p11

    .line 27
    move-object/from16 v11, p12

    .line 29
    invoke-static/range {v1 .. v13}, Landroidx/compose/foundation/text/y1;->A(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;II)V

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method private static final N(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move/from16 v7, p6

    .line 19
    move/from16 v8, p7

    .line 21
    move-object/from16 v9, p8

    .line 23
    move-object/from16 v10, p9

    .line 25
    move/from16 v13, p11

    .line 27
    move-object/from16 v11, p12

    .line 29
    invoke-static/range {v1 .. v13}, Landroidx/compose/foundation/text/y1;->z(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/runtime/h0;II)V

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method private static final O(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    or-int/lit8 v0, p9, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v11

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object/from16 v4, p3

    .line 12
    move/from16 v5, p4

    .line 14
    move/from16 v6, p5

    .line 16
    move/from16 v7, p6

    .line 18
    move/from16 v8, p7

    .line 20
    move-object/from16 v9, p8

    .line 22
    move/from16 v12, p10

    .line 24
    move-object/from16 v10, p11

    .line 26
    invoke-static/range {v1 .. v12}, Landroidx/compose/foundation/text/y1;->C(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/runtime/h0;II)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method private static final P(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    or-int/lit8 v0, p9, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v11

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object/from16 v4, p3

    .line 12
    move/from16 v5, p4

    .line 14
    move/from16 v6, p5

    .line 16
    move/from16 v7, p6

    .line 18
    move/from16 v8, p7

    .line 20
    move-object/from16 v9, p8

    .line 22
    move/from16 v12, p10

    .line 24
    move-object/from16 v10, p11

    .line 26
    invoke-static/range {v1 .. v12}, Landroidx/compose/foundation/text/y1;->B(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/runtime/h0;II)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method private static final Q(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/v4;IZIILandroidx/compose/ui/text/font/y$b;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V
    .locals 30
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x74b3
        key = -0x7e46da9f
        startOffset = 0x684e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/ui/text/f;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/m4;",
            "Lkotlin/Unit;",
            ">;Z",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/compose/foundation/text/y4;",
            ">;",
            "Landroidx/compose/ui/text/v4;",
            "IZII",
            "Landroidx/compose/ui/text/font/y$b;",
            "Landroidx/compose/foundation/text/modifiers/p;",
            "Landroidx/compose/ui/graphics/o2;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/modifiers/b0$a;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/m6;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v6, p2

    .line 5
    move/from16 v7, p3

    .line 7
    move-object/from16 v15, p14

    .line 9
    move/from16 v8, p16

    .line 11
    move/from16 v9, p17

    .line 13
    const v1, -0x7e46da9f

    .line 16
    move-object/from16 v2, p15

    .line 18
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 21
    move-result-object v4

    .line 22
    and-int/lit8 v2, v8, 0x6

    .line 24
    move-object/from16 v10, p0

    .line 26
    if-nez v2, :cond_1

    .line 28
    invoke-interface {v4, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 34
    const/4 v2, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v2, 0x2

    .line 37
    :goto_0
    or-int/2addr v2, v8

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v2, v8

    .line 40
    :goto_1
    and-int/lit8 v11, v8, 0x30

    .line 42
    if-nez v11, :cond_3

    .line 44
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 47
    move-result v11

    .line 48
    if-eqz v11, :cond_2

    .line 50
    const/16 v11, 0x20

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v11, 0x10

    .line 55
    :goto_2
    or-int/2addr v2, v11

    .line 56
    :cond_3
    and-int/lit16 v11, v8, 0x180

    .line 58
    if-nez v11, :cond_5

    .line 60
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 63
    move-result v11

    .line 64
    if-eqz v11, :cond_4

    .line 66
    const/16 v11, 0x100

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v11, 0x80

    .line 71
    :goto_3
    or-int/2addr v2, v11

    .line 72
    :cond_5
    and-int/lit16 v11, v8, 0xc00

    .line 74
    const/16 v16, 0x400

    .line 76
    const/16 v17, 0x800

    .line 78
    if-nez v11, :cond_7

    .line 80
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 83
    move-result v11

    .line 84
    if-eqz v11, :cond_6

    .line 86
    move/from16 v11, v17

    .line 88
    goto :goto_4

    .line 89
    :cond_6
    move/from16 v11, v16

    .line 91
    :goto_4
    or-int/2addr v2, v11

    .line 92
    :cond_7
    and-int/lit8 v11, p18, 0x10

    .line 94
    const/16 v18, 0x2000

    .line 96
    const/16 v19, 0x4000

    .line 98
    if-eqz v11, :cond_9

    .line 100
    or-int/lit16 v2, v2, 0x6000

    .line 102
    :cond_8
    move-object/from16 v3, p4

    .line 104
    goto :goto_6

    .line 105
    :cond_9
    and-int/lit16 v3, v8, 0x6000

    .line 107
    if-nez v3, :cond_8

    .line 109
    move-object/from16 v3, p4

    .line 111
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 114
    move-result v21

    .line 115
    if-eqz v21, :cond_a

    .line 117
    move/from16 v21, v19

    .line 119
    goto :goto_5

    .line 120
    :cond_a
    move/from16 v21, v18

    .line 122
    :goto_5
    or-int v2, v2, v21

    .line 124
    :goto_6
    const/high16 v21, 0x30000

    .line 126
    and-int v21, v8, v21

    .line 128
    move-object/from16 v14, p5

    .line 130
    if-nez v21, :cond_c

    .line 132
    invoke-interface {v4, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 135
    move-result v22

    .line 136
    if-eqz v22, :cond_b

    .line 138
    const/high16 v22, 0x20000

    .line 140
    goto :goto_7

    .line 141
    :cond_b
    const/high16 v22, 0x10000

    .line 143
    :goto_7
    or-int v2, v2, v22

    .line 145
    :cond_c
    const/high16 v22, 0x180000

    .line 147
    and-int v22, v8, v22

    .line 149
    move/from16 v12, p6

    .line 151
    if-nez v22, :cond_e

    .line 153
    invoke-interface {v4, v12}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 156
    move-result v23

    .line 157
    if-eqz v23, :cond_d

    .line 159
    const/high16 v23, 0x100000

    .line 161
    goto :goto_8

    .line 162
    :cond_d
    const/high16 v23, 0x80000

    .line 164
    :goto_8
    or-int v2, v2, v23

    .line 166
    :cond_e
    const/high16 v23, 0xc00000

    .line 168
    and-int v23, v8, v23

    .line 170
    move/from16 v5, p7

    .line 172
    if-nez v23, :cond_10

    .line 174
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 177
    move-result v24

    .line 178
    if-eqz v24, :cond_f

    .line 180
    const/high16 v24, 0x800000

    .line 182
    goto :goto_9

    .line 183
    :cond_f
    const/high16 v24, 0x400000

    .line 185
    :goto_9
    or-int v2, v2, v24

    .line 187
    :cond_10
    const/high16 v24, 0x6000000

    .line 189
    and-int v24, v8, v24

    .line 191
    move/from16 v13, p8

    .line 193
    if-nez v24, :cond_12

    .line 195
    invoke-interface {v4, v13}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 198
    move-result v25

    .line 199
    if-eqz v25, :cond_11

    .line 201
    const/high16 v25, 0x4000000

    .line 203
    goto :goto_a

    .line 204
    :cond_11
    const/high16 v25, 0x2000000

    .line 206
    :goto_a
    or-int v2, v2, v25

    .line 208
    :cond_12
    const/high16 v25, 0x30000000

    .line 210
    and-int v25, v8, v25

    .line 212
    move/from16 v1, p9

    .line 214
    if-nez v25, :cond_14

    .line 216
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 219
    move-result v26

    .line 220
    if-eqz v26, :cond_13

    .line 222
    const/high16 v26, 0x20000000

    .line 224
    goto :goto_b

    .line 225
    :cond_13
    const/high16 v26, 0x10000000

    .line 227
    :goto_b
    or-int v2, v2, v26

    .line 229
    :cond_14
    and-int/lit8 v26, v9, 0x6

    .line 231
    move-object/from16 v1, p10

    .line 233
    if-nez v26, :cond_16

    .line 235
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 238
    move-result v26

    .line 239
    if-eqz v26, :cond_15

    .line 241
    const/16 v20, 0x4

    .line 243
    goto :goto_c

    .line 244
    :cond_15
    const/16 v20, 0x2

    .line 246
    :goto_c
    or-int v20, v9, v20

    .line 248
    goto :goto_d

    .line 249
    :cond_16
    move/from16 v20, v9

    .line 251
    :goto_d
    and-int/lit8 v26, v9, 0x30

    .line 253
    move-object/from16 v7, p11

    .line 255
    if-nez v26, :cond_18

    .line 257
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 260
    move-result v26

    .line 261
    if-eqz v26, :cond_17

    .line 263
    const/16 v26, 0x20

    .line 265
    goto :goto_e

    .line 266
    :cond_17
    const/16 v26, 0x10

    .line 268
    :goto_e
    or-int v20, v20, v26

    .line 270
    :cond_18
    and-int/lit16 v1, v9, 0x180

    .line 272
    if-nez v1, :cond_1a

    .line 274
    move-object/from16 v1, p12

    .line 276
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 279
    move-result v26

    .line 280
    if-eqz v26, :cond_19

    .line 282
    const/16 v21, 0x100

    .line 284
    goto :goto_f

    .line 285
    :cond_19
    const/16 v21, 0x80

    .line 287
    :goto_f
    or-int v20, v20, v21

    .line 289
    goto :goto_10

    .line 290
    :cond_1a
    move-object/from16 v1, p12

    .line 292
    :goto_10
    and-int/lit16 v1, v9, 0xc00

    .line 294
    if-nez v1, :cond_1c

    .line 296
    move-object/from16 v1, p13

    .line 298
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 301
    move-result v21

    .line 302
    if-eqz v21, :cond_1b

    .line 304
    move/from16 v16, v17

    .line 306
    :cond_1b
    or-int v20, v20, v16

    .line 308
    goto :goto_11

    .line 309
    :cond_1c
    move-object/from16 v1, p13

    .line 311
    :goto_11
    and-int/lit16 v1, v9, 0x6000

    .line 313
    if-nez v1, :cond_1f

    .line 315
    const v1, 0x8000

    .line 318
    and-int/2addr v1, v9

    .line 319
    if-nez v1, :cond_1d

    .line 321
    invoke-interface {v4, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 324
    move-result v1

    .line 325
    goto :goto_12

    .line 326
    :cond_1d
    invoke-interface {v4, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 329
    move-result v1

    .line 330
    :goto_12
    if-eqz v1, :cond_1e

    .line 332
    move/from16 v18, v19

    .line 334
    :cond_1e
    or-int v20, v20, v18

    .line 336
    :cond_1f
    move/from16 v1, v20

    .line 338
    const v16, 0x12492493

    .line 341
    and-int v3, v2, v16

    .line 343
    const/16 v16, 0x1

    .line 345
    const v5, 0x12492492

    .line 348
    const/4 v7, 0x0

    .line 349
    if-ne v3, v5, :cond_21

    .line 351
    and-int/lit16 v3, v1, 0x2493

    .line 353
    const/16 v5, 0x2492

    .line 355
    if-eq v3, v5, :cond_20

    .line 357
    goto :goto_13

    .line 358
    :cond_20
    move v3, v7

    .line 359
    goto :goto_14

    .line 360
    :cond_21
    :goto_13
    move/from16 v3, v16

    .line 362
    :goto_14
    and-int/lit8 v5, v2, 0x1

    .line 364
    invoke-interface {v4, v3, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 367
    move-result v3

    .line 368
    if-eqz v3, :cond_44

    .line 370
    if-eqz v11, :cond_22

    .line 372
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 375
    move-result-object v3

    .line 376
    move-object v11, v3

    .line 377
    goto :goto_15

    .line 378
    :cond_22
    move-object/from16 v11, p4

    .line 380
    :goto_15
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 383
    move-result v3

    .line 384
    if-eqz v3, :cond_23

    .line 386
    const-string v3, "androidx.compose.foundation.text.LayoutWithLinksAndInlineContent (BasicText.kt:646)"

    .line 388
    const v5, -0x7e46da9f

    .line 391
    invoke-static {v5, v2, v1, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 394
    :cond_23
    invoke-static {v0}, Landroidx/compose/foundation/text/modifiers/c0;->a(Landroidx/compose/ui/text/f;)Z

    .line 397
    move-result v3

    .line 398
    if-eqz v3, :cond_27

    .line 400
    const v3, 0x8ae5063

    .line 403
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 406
    and-int/lit8 v3, v2, 0x70

    .line 408
    const/16 v5, 0x20

    .line 410
    if-ne v3, v5, :cond_24

    .line 412
    move/from16 v3, v16

    .line 414
    goto :goto_16

    .line 415
    :cond_24
    move v3, v7

    .line 416
    :goto_16
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 419
    move-result-object v5

    .line 420
    if-nez v3, :cond_25

    .line 422
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 424
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 427
    move-result-object v3

    .line 428
    if-ne v5, v3, :cond_26

    .line 430
    :cond_25
    new-instance v5, Landroidx/compose/foundation/text/g9;

    .line 432
    invoke-direct {v5, v0}, Landroidx/compose/foundation/text/g9;-><init>(Landroidx/compose/ui/text/f;)V

    .line 435
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 438
    :cond_26
    move-object v3, v5

    .line 439
    check-cast v3, Landroidx/compose/foundation/text/g9;

    .line 441
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 444
    goto :goto_17

    .line 445
    :cond_27
    const v3, 0x8af50dc

    .line 448
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 451
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 454
    const/4 v3, 0x0

    .line 455
    :goto_17
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->length()I

    .line 458
    move-result v5

    .line 459
    invoke-virtual {v0, v7, v5}, Landroidx/compose/ui/text/f;->q(II)Z

    .line 462
    move-result v5

    .line 463
    if-eqz v5, :cond_2b

    .line 465
    const v5, 0x8b25723

    .line 468
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 471
    and-int/lit8 v5, v2, 0x70

    .line 473
    const/16 v7, 0x20

    .line 475
    if-ne v5, v7, :cond_28

    .line 477
    move/from16 v5, v16

    .line 479
    goto :goto_18

    .line 480
    :cond_28
    const/4 v5, 0x0

    .line 481
    :goto_18
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 484
    move-result v7

    .line 485
    or-int/2addr v5, v7

    .line 486
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 489
    move-result-object v7

    .line 490
    if-nez v5, :cond_29

    .line 492
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 494
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 497
    move-result-object v5

    .line 498
    if-ne v7, v5, :cond_2a

    .line 500
    :cond_29
    new-instance v7, Landroidx/compose/foundation/text/f1;

    .line 502
    invoke-direct {v7, v3, v0}, Landroidx/compose/foundation/text/f1;-><init>(Landroidx/compose/foundation/text/g9;Landroidx/compose/ui/text/f;)V

    .line 505
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 508
    :cond_2a
    check-cast v7, Lkotlin/jvm/functions/Function0;

    .line 510
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 513
    goto :goto_1a

    .line 514
    :cond_2b
    const v5, 0x8b3d321

    .line 517
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 520
    and-int/lit8 v5, v2, 0x70

    .line 522
    const/16 v7, 0x20

    .line 524
    if-ne v5, v7, :cond_2c

    .line 526
    move/from16 v5, v16

    .line 528
    goto :goto_19

    .line 529
    :cond_2c
    const/4 v5, 0x0

    .line 530
    :goto_19
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 533
    move-result-object v7

    .line 534
    if-nez v5, :cond_2d

    .line 536
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 538
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 541
    move-result-object v5

    .line 542
    if-ne v7, v5, :cond_2e

    .line 544
    :cond_2d
    new-instance v7, Landroidx/compose/foundation/text/g1;

    .line 546
    invoke-direct {v7, v0}, Landroidx/compose/foundation/text/g1;-><init>(Landroidx/compose/ui/text/f;)V

    .line 549
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 552
    :cond_2e
    check-cast v7, Lkotlin/jvm/functions/Function0;

    .line 554
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 557
    :goto_1a
    if-eqz p3, :cond_2f

    .line 559
    invoke-static {v0, v11}, Landroidx/compose/foundation/text/j;->e(Landroidx/compose/ui/text/f;Ljava/util/Map;)Lkotlin/Pair;

    .line 562
    move-result-object v5

    .line 563
    goto :goto_1b

    .line 564
    :cond_2f
    new-instance v5, Lkotlin/Pair;

    .line 566
    const/4 v0, 0x0

    .line 567
    invoke-direct {v5, v0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 570
    :goto_1b
    invoke-virtual {v5}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 573
    move-result-object v0

    .line 574
    move-object/from16 v17, v0

    .line 576
    check-cast v17, Ljava/util/List;

    .line 578
    invoke-virtual {v5}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 581
    move-result-object v0

    .line 582
    check-cast v0, Ljava/util/List;

    .line 584
    if-eqz p3, :cond_31

    .line 586
    const v5, 0x8b8a5ec

    .line 589
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 592
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 595
    move-result-object v5

    .line 596
    sget-object v18, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 598
    move-object/from16 v19, v0

    .line 600
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 603
    move-result-object v0

    .line 604
    if-ne v5, v0, :cond_30

    .line 606
    move/from16 v18, v1

    .line 608
    const/4 v0, 0x0

    .line 609
    const/4 v1, 0x2

    .line 610
    invoke-static {v0, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 613
    move-result-object v5

    .line 614
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 617
    goto :goto_1c

    .line 618
    :cond_30
    move/from16 v18, v1

    .line 620
    const/4 v0, 0x0

    .line 621
    :goto_1c
    move-object v1, v5

    .line 622
    check-cast v1, Landroidx/compose/runtime/e5;

    .line 624
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 627
    goto :goto_1d

    .line 628
    :cond_31
    move-object/from16 v19, v0

    .line 630
    move/from16 v18, v1

    .line 632
    const/4 v0, 0x0

    .line 633
    const v1, 0x8b9fcbc    # 1.11937E-33f

    .line 636
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 639
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 642
    move-object v1, v0

    .line 643
    :goto_1d
    if-eqz p3, :cond_34

    .line 645
    const v5, 0x8bb68fd

    .line 648
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 651
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 654
    move-result v5

    .line 655
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 658
    move-result-object v0

    .line 659
    if-nez v5, :cond_32

    .line 661
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 663
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 666
    move-result-object v5

    .line 667
    if-ne v0, v5, :cond_33

    .line 669
    :cond_32
    new-instance v0, Landroidx/compose/foundation/text/h1;

    .line 671
    invoke-direct {v0, v1}, Landroidx/compose/foundation/text/h1;-><init>(Landroidx/compose/runtime/e5;)V

    .line 674
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 677
    :cond_33
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 679
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 682
    move/from16 v20, v18

    .line 684
    move-object/from16 v18, v0

    .line 686
    goto :goto_1e

    .line 687
    :cond_34
    const v0, 0x8bc7ffc

    .line 690
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 693
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 696
    move/from16 v20, v18

    .line 698
    const/16 v18, 0x0

    .line 700
    :goto_1e
    shr-int/lit8 v0, v2, 0x3

    .line 702
    and-int/lit8 v0, v0, 0xe

    .line 704
    shr-int/lit8 v5, v2, 0xc

    .line 706
    and-int/lit8 v5, v5, 0x70

    .line 708
    or-int/2addr v5, v0

    .line 709
    move/from16 v21, v0

    .line 711
    shl-int/lit8 v0, v20, 0x6

    .line 713
    and-int/lit16 v0, v0, 0x380

    .line 715
    or-int/2addr v5, v0

    .line 716
    move-object/from16 v0, p1

    .line 718
    move-object/from16 v28, v1

    .line 720
    move-object/from16 p4, v7

    .line 722
    move-object v1, v14

    .line 723
    move-object/from16 v27, v19

    .line 725
    move/from16 v29, v21

    .line 727
    const/16 v23, 0x0

    .line 729
    move v14, v2

    .line 730
    move-object v7, v3

    .line 731
    move-object/from16 v3, v17

    .line 733
    move-object/from16 v2, p10

    .line 735
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/c2;->d(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Landroidx/compose/runtime/h0;I)V

    .line 738
    invoke-interface/range {p4 .. p4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 741
    move-result-object v1

    .line 742
    check-cast v1, Landroidx/compose/ui/text/f;

    .line 744
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 747
    move-result v2

    .line 748
    and-int/lit16 v3, v14, 0x380

    .line 750
    const/16 v5, 0x100

    .line 752
    if-ne v3, v5, :cond_35

    .line 754
    goto :goto_1f

    .line 755
    :cond_35
    const/16 v16, 0x0

    .line 757
    :goto_1f
    or-int v2, v2, v16

    .line 759
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 762
    move-result-object v3

    .line 763
    if-nez v2, :cond_36

    .line 765
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 767
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 770
    move-result-object v2

    .line 771
    if-ne v3, v2, :cond_37

    .line 773
    :cond_36
    new-instance v3, Landroidx/compose/foundation/text/i1;

    .line 775
    invoke-direct {v3, v7, v6}, Landroidx/compose/foundation/text/i1;-><init>(Landroidx/compose/foundation/text/g9;Lkotlin/jvm/functions/Function1;)V

    .line 778
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 781
    :cond_37
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 783
    move-object v8, v11

    .line 784
    move-object v11, v3

    .line 785
    move-object v3, v8

    .line 786
    move-object/from16 v16, p10

    .line 788
    move-object/from16 v19, p11

    .line 790
    move-object/from16 v20, p12

    .line 792
    move-object/from16 v21, p13

    .line 794
    move-object v9, v1

    .line 795
    move-object v8, v10

    .line 796
    move v14, v13

    .line 797
    move-object/from16 v22, v15

    .line 799
    move-object/from16 v10, p5

    .line 801
    move/from16 v13, p7

    .line 803
    move/from16 v15, p9

    .line 805
    invoke-static/range {v8 .. v22}, Landroidx/compose/foundation/text/y1;->e0(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/text/font/y$b;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;)Landroidx/compose/ui/g0;

    .line 808
    move-result-object v1

    .line 809
    if-nez p3, :cond_3a

    .line 811
    const v2, 0x8ce8017

    .line 814
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 817
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 820
    move-result v2

    .line 821
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 824
    move-result-object v5

    .line 825
    if-nez v2, :cond_38

    .line 827
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 829
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 832
    move-result-object v2

    .line 833
    if-ne v5, v2, :cond_39

    .line 835
    :cond_38
    new-instance v5, Landroidx/compose/foundation/text/j1;

    .line 837
    invoke-direct {v5, v7}, Landroidx/compose/foundation/text/j1;-><init>(Landroidx/compose/foundation/text/g9;)V

    .line 840
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 843
    :cond_39
    check-cast v5, Lkotlin/jvm/functions/Function0;

    .line 845
    new-instance v2, Landroidx/compose/foundation/text/v5;

    .line 847
    invoke-direct {v2, v5}, Landroidx/compose/foundation/text/v5;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 850
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 853
    :goto_20
    const/4 v5, 0x0

    .line 854
    goto :goto_21

    .line 855
    :cond_3a
    const v2, 0x8d13291

    .line 858
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 861
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 864
    move-result v2

    .line 865
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 868
    move-result-object v5

    .line 869
    if-nez v2, :cond_3b

    .line 871
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 873
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 876
    move-result-object v2

    .line 877
    if-ne v5, v2, :cond_3c

    .line 879
    :cond_3b
    new-instance v5, Landroidx/compose/foundation/text/k1;

    .line 881
    invoke-direct {v5, v7}, Landroidx/compose/foundation/text/k1;-><init>(Landroidx/compose/foundation/text/g9;)V

    .line 884
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 887
    :cond_3c
    check-cast v5, Lkotlin/jvm/functions/Function0;

    .line 889
    move-object/from16 v2, v28

    .line 891
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 894
    move-result v8

    .line 895
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 898
    move-result-object v9

    .line 899
    if-nez v8, :cond_3d

    .line 901
    sget-object v8, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 903
    invoke-virtual {v8}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 906
    move-result-object v8

    .line 907
    if-ne v9, v8, :cond_3e

    .line 909
    :cond_3d
    new-instance v9, Landroidx/compose/foundation/text/l1;

    .line 911
    invoke-direct {v9, v2}, Landroidx/compose/foundation/text/l1;-><init>(Landroidx/compose/runtime/e5;)V

    .line 914
    invoke-interface {v4, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 917
    :cond_3e
    check-cast v9, Lkotlin/jvm/functions/Function0;

    .line 919
    new-instance v2, Landroidx/compose/foundation/text/j9;

    .line 921
    invoke-direct {v2, v5, v9}, Landroidx/compose/foundation/text/j9;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 924
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 927
    goto :goto_20

    .line 928
    :goto_21
    invoke-static {v4, v5}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 931
    move-result-wide v8

    .line 932
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 935
    move-result v5

    .line 936
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 939
    move-result-object v8

    .line 940
    invoke-static {v4, v1}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 943
    move-result-object v1

    .line 944
    sget-object v9, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 946
    invoke-virtual {v9}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 949
    move-result-object v10

    .line 950
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 953
    move-result-object v11

    .line 954
    if-eqz v11, :cond_43

    .line 956
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->A()V

    .line 959
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 962
    move-result v11

    .line 963
    if-eqz v11, :cond_3f

    .line 965
    invoke-interface {v4, v10}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 968
    goto :goto_22

    .line 969
    :cond_3f
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->v()V

    .line 972
    :goto_22
    invoke-static {v9, v4, v2, v4, v8}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 975
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 978
    move-result-object v2

    .line 979
    invoke-static {v9, v4, v2, v4}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 982
    move-result-object v2

    .line 983
    invoke-static {v4, v1, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 986
    if-nez v7, :cond_40

    .line 988
    const v1, -0x19d78e09

    .line 991
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 994
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 997
    :goto_23
    move-object/from16 v1, v27

    .line 999
    goto :goto_24

    .line 1000
    :cond_40
    const v1, -0x115988b6

    .line 1003
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 1006
    const/4 v5, 0x0

    .line 1007
    invoke-virtual {v7, v4, v5}, Landroidx/compose/foundation/text/g9;->n(Landroidx/compose/runtime/h0;I)V

    .line 1010
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 1013
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1015
    goto :goto_23

    .line 1016
    :goto_24
    if-nez v1, :cond_41

    .line 1018
    const v1, -0x19d6c7af

    .line 1021
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 1024
    :goto_25
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 1027
    goto :goto_26

    .line 1028
    :cond_41
    const v2, -0x19d6c7ae

    .line 1031
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 1034
    move/from16 v2, v29

    .line 1036
    invoke-static {v0, v1, v4, v2}, Landroidx/compose/foundation/text/j;->b(Landroidx/compose/ui/text/f;Ljava/util/List;Landroidx/compose/runtime/h0;I)V

    .line 1039
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1041
    goto :goto_25

    .line 1042
    :goto_26
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->y()V

    .line 1045
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 1048
    move-result v1

    .line 1049
    if-eqz v1, :cond_42

    .line 1051
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 1054
    :cond_42
    move-object v5, v3

    .line 1055
    goto :goto_27

    .line 1056
    :cond_43
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 1059
    throw v23

    .line 1060
    :cond_44
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 1063
    move-object/from16 v5, p4

    .line 1065
    :goto_27
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 1068
    move-result-object v19

    .line 1069
    if-eqz v19, :cond_45

    .line 1071
    new-instance v0, Landroidx/compose/foundation/text/m1;

    .line 1073
    move-object/from16 v1, p0

    .line 1075
    move-object/from16 v2, p1

    .line 1077
    move/from16 v4, p3

    .line 1079
    move/from16 v7, p6

    .line 1081
    move/from16 v8, p7

    .line 1083
    move/from16 v9, p8

    .line 1085
    move/from16 v10, p9

    .line 1087
    move-object/from16 v11, p10

    .line 1089
    move-object/from16 v12, p11

    .line 1091
    move-object/from16 v13, p12

    .line 1093
    move-object/from16 v14, p13

    .line 1095
    move-object/from16 v15, p14

    .line 1097
    move/from16 v16, p16

    .line 1099
    move/from16 v17, p17

    .line 1101
    move/from16 v18, p18

    .line 1103
    move-object v3, v6

    .line 1104
    move-object/from16 v6, p5

    .line 1106
    invoke-direct/range {v0 .. v18}, Landroidx/compose/foundation/text/m1;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/v4;IZIILandroidx/compose/ui/text/font/y$b;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;III)V

    .line 1109
    move-object/from16 v1, v19

    .line 1111
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 1113
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 1116
    :cond_45
    return-void
.end method

.method private static final R(Landroidx/compose/foundation/text/g9;Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/g9;->y()Landroidx/compose/ui/text/f;

    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-object p0

    .line 11
    :cond_1
    :goto_0
    return-object p1
.end method

.method private static final S(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/v4;IZIILandroidx/compose/ui/text/font/y$b;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 20

    .prologue
    .line 1
    or-int/lit8 v0, p15, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v17

    .line 7
    invoke-static/range {p16 .. p16}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v18

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move/from16 v7, p6

    .line 25
    move/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move-object/from16 v14, p13

    .line 39
    move-object/from16 v15, p14

    .line 41
    move/from16 v19, p17

    .line 43
    move-object/from16 v16, p18

    .line 45
    invoke-static/range {v1 .. v19}, Landroidx/compose/foundation/text/y1;->Q(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/v4;IZIILandroidx/compose/ui/text/font/y$b;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V

    .line 48
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    return-object v0
.end method

.method private static final T(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private static final U(Landroidx/compose/runtime/e5;Ljava/util/List;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p0
.end method

.method private static final V(Landroidx/compose/foundation/text/g9;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/m4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/g9;->K(Landroidx/compose/ui/text/m4;)V

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 8
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method private static final W(Landroidx/compose/foundation/text/g9;)Z
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    new-instance v0, Landroidx/compose/foundation/text/v8;

    .line 5
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/v8;-><init>(Landroidx/compose/foundation/text/g9;)V

    .line 8
    invoke-virtual {v0}, Landroidx/compose/foundation/text/v8;->invoke()Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/lang/Boolean;

    .line 14
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method private static final X(Landroidx/compose/foundation/text/g9;)Z
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    new-instance v0, Landroidx/compose/foundation/text/v8;

    .line 5
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/v8;-><init>(Landroidx/compose/foundation/text/g9;)V

    .line 8
    invoke-virtual {v0}, Landroidx/compose/foundation/text/v8;->invoke()Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/lang/Boolean;

    .line 14
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method private static final Y(Landroidx/compose/runtime/e5;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-interface {p0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public static final synthetic Z(Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/y1;->a0(Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic a(Landroidx/compose/runtime/e5;Ljava/util/List;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/y1;->U(Landroidx/compose/runtime/e5;Ljava/util/List;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final a0(Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Landroidx/compose/ui/layout/t2;",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/unit/r;",
            ">;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_1

    .line 13
    new-instance p1, Landroidx/compose/foundation/text/m9;

    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 23
    move-result v1

    .line 24
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    move-object v1, p0

    .line 28
    check-cast v1, Ljava/util/Collection;

    .line 30
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 33
    move-result v1

    .line 34
    const/4 v2, 0x0

    .line 35
    :goto_0
    if-ge v2, v1, :cond_0

    .line 37
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Landroidx/compose/ui/layout/e1;

    .line 43
    invoke-interface {v3}, Landroidx/compose/ui/layout/a0;->i()Ljava/lang/Object;

    .line 46
    move-result-object v4

    .line 47
    const-string v5, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier"

    .line 49
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    check-cast v4, Landroidx/compose/foundation/text/n9;

    .line 54
    invoke-virtual {v4}, Landroidx/compose/foundation/text/n9;->a()Landroidx/compose/foundation/text/o9;

    .line 57
    move-result-object v4

    .line 58
    invoke-interface {v4, p1}, Landroidx/compose/foundation/text/o9;->a(Landroidx/compose/foundation/text/m9;)Landroidx/compose/foundation/text/l9;

    .line 61
    move-result-object v4

    .line 62
    sget-object v5, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 64
    invoke-virtual {v4}, Landroidx/compose/foundation/text/l9;->c()I

    .line 67
    move-result v6

    .line 68
    invoke-virtual {v4}, Landroidx/compose/foundation/text/l9;->c()I

    .line 71
    move-result v7

    .line 72
    invoke-virtual {v4}, Landroidx/compose/foundation/text/l9;->a()I

    .line 75
    move-result v8

    .line 76
    invoke-virtual {v4}, Landroidx/compose/foundation/text/l9;->a()I

    .line 79
    move-result v9

    .line 80
    invoke-virtual {v5, v6, v7, v8, v9}, Landroidx/compose/ui/unit/c$a;->b(IIII)J

    .line 83
    move-result-wide v5

    .line 84
    invoke-interface {v3, v5, v6}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 87
    move-result-object v3

    .line 88
    new-instance v5, Lkotlin/Pair;

    .line 90
    invoke-virtual {v4}, Landroidx/compose/foundation/text/l9;->b()Lkotlin/jvm/functions/Function0;

    .line 93
    move-result-object v4

    .line 94
    invoke-direct {v5, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    add-int/lit8 v2, v2, 0x1

    .line 102
    goto :goto_0

    .line 103
    :cond_0
    return-object v0

    .line 104
    :cond_1
    const/4 p0, 0x0

    .line 105
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/foundation/text/y1;->O(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b0(Landroidx/compose/foundation/text/selection/w3;)Landroidx/compose/runtime/saveable/d0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/w3;",
            ")",
            "Landroidx/compose/runtime/saveable/d0<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/u1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/u1;-><init>(Landroidx/compose/foundation/text/selection/w3;)V

    .line 6
    new-instance p0, Landroidx/compose/foundation/text/v1;

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    invoke-static {v0, p0}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static c(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private static final c0(Landroidx/compose/foundation/text/selection/w3;Landroidx/compose/runtime/saveable/h0;J)Ljava/lang/Long;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p2, p3}, Landroidx/compose/foundation/text/selection/e4;->d(Landroidx/compose/foundation/text/selection/w3;J)Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public static d(J)Ljava/lang/Long;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d0(J)Ljava/lang/Long;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/foundation/text/g9;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/y1;->W(Landroidx/compose/foundation/text/g9;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final e0(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/text/font/y$b;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;)Landroidx/compose/ui/g0;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/m4;",
            "Lkotlin/Unit;",
            ">;IZII",
            "Landroidx/compose/ui/text/font/y$b;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Lo0/j;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/modifiers/p;",
            "Landroidx/compose/ui/graphics/o2;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/modifiers/b0$a;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/m6;",
            ")",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    if-nez p11, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/foundation/text/modifiers/v;

    .line 7
    const/4 v12, 0x0

    .line 8
    const/16 v16, 0x0

    .line 10
    move-object/from16 v2, p1

    .line 12
    move-object/from16 v3, p2

    .line 14
    move-object/from16 v5, p3

    .line 16
    move/from16 v6, p4

    .line 18
    move/from16 v7, p5

    .line 20
    move/from16 v8, p6

    .line 22
    move/from16 v9, p7

    .line 24
    move-object/from16 v4, p8

    .line 26
    move-object/from16 v10, p9

    .line 28
    move-object/from16 v11, p10

    .line 30
    move-object/from16 v13, p12

    .line 32
    move-object/from16 v15, p13

    .line 34
    move-object/from16 v14, p14

    .line 36
    invoke-direct/range {v1 .. v16}, Landroidx/compose/foundation/text/modifiers/v;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 39
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 41
    invoke-interface {v0, v2}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0, v1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 48
    move-result-object v0

    .line 49
    return-object v0

    .line 50
    :cond_0
    new-instance v1, Landroidx/compose/foundation/text/modifiers/k;

    .line 52
    const/4 v15, 0x0

    .line 53
    move-object/from16 v2, p1

    .line 55
    move-object/from16 v3, p2

    .line 57
    move-object/from16 v5, p3

    .line 59
    move/from16 v6, p4

    .line 61
    move/from16 v7, p5

    .line 63
    move/from16 v8, p6

    .line 65
    move/from16 v9, p7

    .line 67
    move-object/from16 v4, p8

    .line 69
    move-object/from16 v10, p9

    .line 71
    move-object/from16 v11, p10

    .line 73
    move-object/from16 v12, p11

    .line 75
    move-object/from16 v13, p12

    .line 77
    move-object/from16 v14, p14

    .line 79
    invoke-direct/range {v1 .. v15}, Landroidx/compose/foundation/text/modifiers/k;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 82
    invoke-virtual/range {p11 .. p11}, Landroidx/compose/foundation/text/modifiers/p;->e()Landroidx/compose/ui/g0;

    .line 85
    move-result-object v2

    .line 86
    invoke-interface {v0, v2}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 89
    move-result-object v0

    .line 90
    invoke-interface {v0, v1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 93
    move-result-object v0

    .line 94
    return-object v0
.end method

.method public static f(Landroidx/compose/foundation/text/selection/w3;)J
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/selection/w3;->e()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static synthetic g(Landroidx/compose/foundation/text/g9;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/m4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/y1;->V(Landroidx/compose/foundation/text/g9;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/m4;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/foundation/text/y1;->F(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/foundation/text/y1;->K(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/foundation/text/y1;->D(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Landroidx/compose/foundation/text/g9;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/y1;->X(Landroidx/compose/foundation/text/g9;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic l(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/foundation/text/y1;->E(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/v4;IZIILandroidx/compose/ui/text/font/y$b;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p19}, Landroidx/compose/foundation/text/y1;->S(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/v4;IZIILandroidx/compose/ui/text/font/y$b;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Landroidx/compose/runtime/e5;Landroidx/compose/foundation/text/modifiers/b0$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/y1;->J(Landroidx/compose/runtime/e5;Landroidx/compose/foundation/text/modifiers/b0$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/foundation/text/y1;->N(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(Landroidx/compose/runtime/e5;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/y1;->Y(Landroidx/compose/runtime/e5;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/foundation/text/y1;->P(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static r(Landroidx/compose/foundation/text/selection/w3;)J
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/selection/w3;->e()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static synthetic s(Landroidx/compose/foundation/text/g9;Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/y1;->R(Landroidx/compose/foundation/text/g9;Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic t(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/foundation/text/y1;->M(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic u(Landroidx/compose/foundation/text/selection/w3;Landroidx/compose/runtime/saveable/h0;J)Ljava/lang/Long;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/y1;->c0(Landroidx/compose/foundation/text/selection/w3;Landroidx/compose/runtime/saveable/h0;J)Ljava/lang/Long;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final v(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;Landroidx/compose/runtime/h0;II)V
    .locals 27
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4b56
        key = -0x26a8f0e8
        startOffset = 0x48dd
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v9, p9

    .line 3
    move/from16 v10, p10

    .line 5
    const v0, -0x26a8f0e8

    .line 8
    move-object/from16 v1, p8

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v9, 0x6

    .line 16
    move-object/from16 v11, p0

    .line 18
    if-nez v2, :cond_1

    .line 20
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v9

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v9

    .line 32
    :goto_1
    and-int/lit8 v3, v10, 0x2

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
    and-int/lit8 v4, v9, 0x30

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
    and-int/lit8 v5, v10, 0x4

    .line 61
    if-eqz v5, :cond_6

    .line 63
    or-int/lit16 v2, v2, 0x180

    .line 65
    :cond_5
    move-object/from16 v6, p2

    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v6, v9, 0x180

    .line 70
    if-nez v6, :cond_5

    .line 72
    move-object/from16 v6, p2

    .line 74
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_7

    .line 80
    const/16 v7, 0x100

    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v7, 0x80

    .line 85
    :goto_4
    or-int/2addr v2, v7

    .line 86
    :goto_5
    and-int/lit8 v7, v10, 0x8

    .line 88
    if-eqz v7, :cond_9

    .line 90
    or-int/lit16 v2, v2, 0xc00

    .line 92
    :cond_8
    move-object/from16 v8, p3

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v8, v9, 0xc00

    .line 97
    if-nez v8, :cond_8

    .line 99
    move-object/from16 v8, p3

    .line 101
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 104
    move-result v12

    .line 105
    if-eqz v12, :cond_a

    .line 107
    const/16 v12, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v12, 0x400

    .line 112
    :goto_6
    or-int/2addr v2, v12

    .line 113
    :goto_7
    and-int/lit8 v12, v10, 0x10

    .line 115
    if-eqz v12, :cond_c

    .line 117
    or-int/lit16 v2, v2, 0x6000

    .line 119
    :cond_b
    move/from16 v13, p4

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v13, v9, 0x6000

    .line 124
    if-nez v13, :cond_b

    .line 126
    move/from16 v13, p4

    .line 128
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 131
    move-result v14

    .line 132
    if-eqz v14, :cond_d

    .line 134
    const/16 v14, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v14, 0x2000

    .line 139
    :goto_8
    or-int/2addr v2, v14

    .line 140
    :goto_9
    and-int/lit8 v14, v10, 0x20

    .line 142
    const/high16 v15, 0x30000

    .line 144
    if-eqz v14, :cond_f

    .line 146
    or-int/2addr v2, v15

    .line 147
    :cond_e
    move/from16 v15, p5

    .line 149
    goto :goto_b

    .line 150
    :cond_f
    and-int/2addr v15, v9

    .line 151
    if-nez v15, :cond_e

    .line 153
    move/from16 v15, p5

    .line 155
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 158
    move-result v16

    .line 159
    if-eqz v16, :cond_10

    .line 161
    const/high16 v16, 0x20000

    .line 163
    goto :goto_a

    .line 164
    :cond_10
    const/high16 v16, 0x10000

    .line 166
    :goto_a
    or-int v2, v2, v16

    .line 168
    :goto_b
    and-int/lit8 v16, v10, 0x40

    .line 170
    const/high16 v17, 0x180000

    .line 172
    if-eqz v16, :cond_11

    .line 174
    or-int v2, v2, v17

    .line 176
    move/from16 v0, p6

    .line 178
    goto :goto_d

    .line 179
    :cond_11
    and-int v17, v9, v17

    .line 181
    move/from16 v0, p6

    .line 183
    if-nez v17, :cond_13

    .line 185
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 188
    move-result v18

    .line 189
    if-eqz v18, :cond_12

    .line 191
    const/high16 v18, 0x100000

    .line 193
    goto :goto_c

    .line 194
    :cond_12
    const/high16 v18, 0x80000

    .line 196
    :goto_c
    or-int v2, v2, v18

    .line 198
    :cond_13
    :goto_d
    and-int/lit16 v0, v10, 0x80

    .line 200
    const/high16 v18, 0xc00000

    .line 202
    if-eqz v0, :cond_15

    .line 204
    or-int v2, v2, v18

    .line 206
    :cond_14
    move/from16 v19, v0

    .line 208
    move-object/from16 v0, p7

    .line 210
    goto :goto_f

    .line 211
    :cond_15
    and-int v19, v9, v18

    .line 213
    if-nez v19, :cond_14

    .line 215
    move/from16 v19, v0

    .line 217
    move-object/from16 v0, p7

    .line 219
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 222
    move-result v20

    .line 223
    if-eqz v20, :cond_16

    .line 225
    const/high16 v20, 0x800000

    .line 227
    goto :goto_e

    .line 228
    :cond_16
    const/high16 v20, 0x400000

    .line 230
    :goto_e
    or-int v2, v2, v20

    .line 232
    :goto_f
    const v20, 0x492493

    .line 235
    and-int v0, v2, v20

    .line 237
    move/from16 p8, v3

    .line 239
    const v3, 0x492492

    .line 242
    const/16 v20, 0x1

    .line 244
    if-eq v0, v3, :cond_17

    .line 246
    move/from16 v0, v20

    .line 248
    goto :goto_10

    .line 249
    :cond_17
    const/4 v0, 0x0

    .line 250
    :goto_10
    and-int/lit8 v3, v2, 0x1

    .line 252
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 255
    move-result v0

    .line 256
    if-eqz v0, :cond_21

    .line 258
    if-eqz p8, :cond_18

    .line 260
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 262
    move/from16 v26, v12

    .line 264
    move-object v12, v0

    .line 265
    move/from16 v0, v26

    .line 267
    goto :goto_11

    .line 268
    :cond_18
    move v0, v12

    .line 269
    move-object v12, v4

    .line 270
    :goto_11
    if-eqz v5, :cond_19

    .line 272
    sget-object v3, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 274
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 280
    move-result-object v3

    .line 281
    move-object v13, v3

    .line 282
    goto :goto_12

    .line 283
    :cond_19
    move-object v13, v6

    .line 284
    :goto_12
    if-eqz v7, :cond_1a

    .line 286
    const/4 v3, 0x0

    .line 287
    move/from16 v26, v14

    .line 289
    move-object v14, v3

    .line 290
    move/from16 v3, v26

    .line 292
    goto :goto_13

    .line 293
    :cond_1a
    move v3, v14

    .line 294
    move-object v14, v8

    .line 295
    :goto_13
    if-eqz v0, :cond_1b

    .line 297
    sget-object v0, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 299
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 302
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 305
    move-result v0

    .line 306
    move v15, v0

    .line 307
    goto :goto_14

    .line 308
    :cond_1b
    move/from16 v15, p4

    .line 310
    :goto_14
    move/from16 v0, v16

    .line 312
    if-eqz v3, :cond_1c

    .line 314
    move/from16 v16, v20

    .line 316
    goto :goto_15

    .line 317
    :cond_1c
    move/from16 v16, p5

    .line 319
    :goto_15
    if-eqz v0, :cond_1d

    .line 321
    const v0, 0x7fffffff

    .line 324
    move/from16 v17, v0

    .line 326
    :goto_16
    const v0, -0x26a8f0e8

    .line 329
    goto :goto_17

    .line 330
    :cond_1d
    move/from16 v17, p6

    .line 332
    goto :goto_16

    .line 333
    :goto_17
    if-eqz v19, :cond_1e

    .line 335
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 338
    move-result-object v3

    .line 339
    move-object/from16 v19, v3

    .line 341
    goto :goto_18

    .line 342
    :cond_1e
    move-object/from16 v19, p7

    .line 344
    :goto_18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 347
    move-result v3

    .line 348
    if-eqz v3, :cond_1f

    .line 350
    const/4 v3, -0x1

    .line 351
    const-string v4, "androidx.compose.foundation.text.BasicText (BasicText.kt:408)"

    .line 353
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 356
    :cond_1f
    and-int/lit8 v0, v2, 0xe

    .line 358
    or-int v0, v0, v18

    .line 360
    and-int/lit8 v3, v2, 0x70

    .line 362
    or-int/2addr v0, v3

    .line 363
    and-int/lit16 v3, v2, 0x380

    .line 365
    or-int/2addr v0, v3

    .line 366
    and-int/lit16 v3, v2, 0x1c00

    .line 368
    or-int/2addr v0, v3

    .line 369
    const v3, 0xe000

    .line 372
    and-int/2addr v3, v2

    .line 373
    or-int/2addr v0, v3

    .line 374
    const/high16 v3, 0x70000

    .line 376
    and-int/2addr v3, v2

    .line 377
    or-int/2addr v0, v3

    .line 378
    const/high16 v3, 0x380000

    .line 380
    and-int/2addr v3, v2

    .line 381
    or-int/2addr v0, v3

    .line 382
    shl-int/lit8 v2, v2, 0x3

    .line 384
    const/high16 v3, 0xe000000

    .line 386
    and-int/2addr v2, v3

    .line 387
    or-int v23, v0, v2

    .line 389
    const/16 v20, 0x0

    .line 391
    const/16 v21, 0x0

    .line 393
    const/16 v18, 0x1

    .line 395
    const/16 v24, 0x0

    .line 397
    const/16 v25, 0x600

    .line 399
    move-object/from16 v22, v1

    .line 401
    invoke-static/range {v11 .. v25}, Landroidx/compose/foundation/text/y1;->y(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V

    .line 404
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 407
    move-result v0

    .line 408
    if-eqz v0, :cond_20

    .line 410
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 413
    :cond_20
    move-object v2, v12

    .line 414
    move-object v3, v13

    .line 415
    move-object v4, v14

    .line 416
    move v5, v15

    .line 417
    move/from16 v6, v16

    .line 419
    move/from16 v7, v17

    .line 421
    move-object/from16 v8, v19

    .line 423
    goto :goto_19

    .line 424
    :cond_21
    move-object/from16 v22, v1

    .line 426
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/h0;->E()V

    .line 429
    move/from16 v5, p4

    .line 431
    move/from16 v7, p6

    .line 433
    move-object v2, v4

    .line 434
    move-object v3, v6

    .line 435
    move-object v4, v8

    .line 436
    move/from16 v6, p5

    .line 438
    move-object/from16 v8, p7

    .line 440
    :goto_19
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 443
    move-result-object v11

    .line 444
    if-eqz v11, :cond_22

    .line 446
    new-instance v0, Landroidx/compose/foundation/text/p1;

    .line 448
    move-object/from16 v1, p0

    .line 450
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/text/p1;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;II)V

    .line 453
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 455
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 458
    :cond_22
    return-void
.end method

.method public static final w(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/runtime/h0;II)V
    .locals 25
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4d39
        key = 0x5bf3fbc9
        startOffset = 0x4bb1
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compat"
    .end annotation

    .prologue
    .line 1
    move/from16 v9, p9

    .line 3
    move/from16 v10, p10

    .line 5
    const v0, 0x5bf3fbc9

    .line 8
    move-object/from16 v1, p8

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v9, 0x6

    .line 16
    move-object/from16 v11, p0

    .line 18
    if-nez v2, :cond_1

    .line 20
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    or-int/2addr v2, v9

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v9

    .line 32
    :goto_1
    and-int/lit8 v3, v10, 0x2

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
    and-int/lit8 v4, v9, 0x30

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
    and-int/lit8 v5, v10, 0x4

    .line 61
    if-eqz v5, :cond_6

    .line 63
    or-int/lit16 v2, v2, 0x180

    .line 65
    :cond_5
    move-object/from16 v6, p2

    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v6, v9, 0x180

    .line 70
    if-nez v6, :cond_5

    .line 72
    move-object/from16 v6, p2

    .line 74
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_7

    .line 80
    const/16 v7, 0x100

    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v7, 0x80

    .line 85
    :goto_4
    or-int/2addr v2, v7

    .line 86
    :goto_5
    and-int/lit8 v7, v10, 0x8

    .line 88
    if-eqz v7, :cond_9

    .line 90
    or-int/lit16 v2, v2, 0xc00

    .line 92
    :cond_8
    move-object/from16 v8, p3

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v8, v9, 0xc00

    .line 97
    if-nez v8, :cond_8

    .line 99
    move-object/from16 v8, p3

    .line 101
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 104
    move-result v12

    .line 105
    if-eqz v12, :cond_a

    .line 107
    const/16 v12, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v12, 0x400

    .line 112
    :goto_6
    or-int/2addr v2, v12

    .line 113
    :goto_7
    and-int/lit8 v12, v10, 0x10

    .line 115
    if-eqz v12, :cond_c

    .line 117
    or-int/lit16 v2, v2, 0x6000

    .line 119
    :cond_b
    move/from16 v13, p4

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v13, v9, 0x6000

    .line 124
    if-nez v13, :cond_b

    .line 126
    move/from16 v13, p4

    .line 128
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 131
    move-result v14

    .line 132
    if-eqz v14, :cond_d

    .line 134
    const/16 v14, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v14, 0x2000

    .line 139
    :goto_8
    or-int/2addr v2, v14

    .line 140
    :goto_9
    and-int/lit8 v14, v10, 0x20

    .line 142
    const/high16 v15, 0x30000

    .line 144
    if-eqz v14, :cond_f

    .line 146
    or-int/2addr v2, v15

    .line 147
    :cond_e
    move/from16 v15, p5

    .line 149
    goto :goto_b

    .line 150
    :cond_f
    and-int/2addr v15, v9

    .line 151
    if-nez v15, :cond_e

    .line 153
    move/from16 v15, p5

    .line 155
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 158
    move-result v16

    .line 159
    if-eqz v16, :cond_10

    .line 161
    const/high16 v16, 0x20000

    .line 163
    goto :goto_a

    .line 164
    :cond_10
    const/high16 v16, 0x10000

    .line 166
    :goto_a
    or-int v2, v2, v16

    .line 168
    :goto_b
    and-int/lit8 v16, v10, 0x40

    .line 170
    const/high16 v17, 0x180000

    .line 172
    if-eqz v16, :cond_11

    .line 174
    or-int v2, v2, v17

    .line 176
    move/from16 v0, p6

    .line 178
    goto :goto_d

    .line 179
    :cond_11
    and-int v17, v9, v17

    .line 181
    move/from16 v0, p6

    .line 183
    if-nez v17, :cond_13

    .line 185
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 188
    move-result v18

    .line 189
    if-eqz v18, :cond_12

    .line 191
    const/high16 v18, 0x100000

    .line 193
    goto :goto_c

    .line 194
    :cond_12
    const/high16 v18, 0x80000

    .line 196
    :goto_c
    or-int v2, v2, v18

    .line 198
    :cond_13
    :goto_d
    and-int/lit16 v0, v10, 0x80

    .line 200
    const/high16 v18, 0xc00000

    .line 202
    if-eqz v0, :cond_15

    .line 204
    or-int v2, v2, v18

    .line 206
    :cond_14
    move/from16 v18, v0

    .line 208
    move/from16 v0, p7

    .line 210
    goto :goto_f

    .line 211
    :cond_15
    and-int v18, v9, v18

    .line 213
    if-nez v18, :cond_14

    .line 215
    move/from16 v18, v0

    .line 217
    move/from16 v0, p7

    .line 219
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 222
    move-result v19

    .line 223
    if-eqz v19, :cond_16

    .line 225
    const/high16 v19, 0x800000

    .line 227
    goto :goto_e

    .line 228
    :cond_16
    const/high16 v19, 0x400000

    .line 230
    :goto_e
    or-int v2, v2, v19

    .line 232
    :goto_f
    const v19, 0x492493

    .line 235
    and-int v0, v2, v19

    .line 237
    move/from16 p8, v3

    .line 239
    const v3, 0x492492

    .line 242
    const/16 v19, 0x1

    .line 244
    if-eq v0, v3, :cond_17

    .line 246
    move/from16 v0, v19

    .line 248
    goto :goto_10

    .line 249
    :cond_17
    const/4 v0, 0x0

    .line 250
    :goto_10
    and-int/lit8 v3, v2, 0x1

    .line 252
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 255
    move-result v0

    .line 256
    if-eqz v0, :cond_21

    .line 258
    if-eqz p8, :cond_18

    .line 260
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 262
    move/from16 v24, v12

    .line 264
    move-object v12, v0

    .line 265
    move/from16 v0, v24

    .line 267
    goto :goto_11

    .line 268
    :cond_18
    move v0, v12

    .line 269
    move-object v12, v4

    .line 270
    :goto_11
    if-eqz v5, :cond_19

    .line 272
    sget-object v3, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 274
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 280
    move-result-object v3

    .line 281
    move-object v13, v3

    .line 282
    goto :goto_12

    .line 283
    :cond_19
    move-object v13, v6

    .line 284
    :goto_12
    if-eqz v7, :cond_1a

    .line 286
    const/4 v3, 0x0

    .line 287
    move/from16 v24, v14

    .line 289
    move-object v14, v3

    .line 290
    move/from16 v3, v24

    .line 292
    goto :goto_13

    .line 293
    :cond_1a
    move v3, v14

    .line 294
    move-object v14, v8

    .line 295
    :goto_13
    if-eqz v0, :cond_1b

    .line 297
    sget-object v0, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 299
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 302
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 305
    move-result v0

    .line 306
    move v15, v0

    .line 307
    goto :goto_14

    .line 308
    :cond_1b
    move/from16 v15, p4

    .line 310
    :goto_14
    move/from16 v0, v16

    .line 312
    if-eqz v3, :cond_1c

    .line 314
    move/from16 v16, v19

    .line 316
    goto :goto_15

    .line 317
    :cond_1c
    move/from16 v16, p5

    .line 319
    :goto_15
    if-eqz v0, :cond_1d

    .line 321
    const v0, 0x7fffffff

    .line 324
    move/from16 v17, v0

    .line 326
    :goto_16
    const v0, 0x5bf3fbc9

    .line 329
    goto :goto_17

    .line 330
    :cond_1d
    move/from16 v17, p6

    .line 332
    goto :goto_16

    .line 333
    :goto_17
    if-eqz v18, :cond_1e

    .line 335
    move/from16 v18, v19

    .line 337
    goto :goto_18

    .line 338
    :cond_1e
    move/from16 v18, p7

    .line 340
    :goto_18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 343
    move-result v3

    .line 344
    if-eqz v3, :cond_1f

    .line 346
    const/4 v3, -0x1

    .line 347
    const-string v4, "androidx.compose.foundation.text.BasicText (BasicText.kt:433)"

    .line 349
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 352
    :cond_1f
    const v0, 0x1fffffe

    .line 355
    and-int v22, v2, v0

    .line 357
    const/16 v19, 0x0

    .line 359
    const/16 v20, 0x0

    .line 361
    const/16 v23, 0x300

    .line 363
    move-object/from16 v21, v1

    .line 365
    invoke-static/range {v11 .. v23}, Landroidx/compose/foundation/text/y1;->A(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;II)V

    .line 368
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 371
    move-result v0

    .line 372
    if-eqz v0, :cond_20

    .line 374
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 377
    :cond_20
    move-object v2, v12

    .line 378
    move-object v3, v13

    .line 379
    move-object v4, v14

    .line 380
    move v5, v15

    .line 381
    move/from16 v6, v16

    .line 383
    move/from16 v7, v17

    .line 385
    move/from16 v8, v18

    .line 387
    goto :goto_19

    .line 388
    :cond_21
    move-object/from16 v21, v1

    .line 390
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->E()V

    .line 393
    move/from16 v5, p4

    .line 395
    move/from16 v7, p6

    .line 397
    move-object v2, v4

    .line 398
    move-object v3, v6

    .line 399
    move-object v4, v8

    .line 400
    move/from16 v6, p5

    .line 402
    move/from16 v8, p7

    .line 404
    :goto_19
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 407
    move-result-object v11

    .line 408
    if-eqz v11, :cond_22

    .line 410
    new-instance v0, Landroidx/compose/foundation/text/d1;

    .line 412
    move-object/from16 v1, p0

    .line 414
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/text/d1;-><init>(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIIII)V

    .line 417
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 419
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 422
    :cond_22
    return-void
.end method

.method public static final x(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILandroidx/compose/runtime/h0;II)V
    .locals 23
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x487b
        key = 0x3cf10926
        startOffset = 0x466f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v8, p8

    .line 3
    const v0, 0x3cf10926

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, v8, 0x6

    .line 14
    move-object/from16 v9, p0

    .line 16
    if-nez v2, :cond_1

    .line 18
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v8

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v8

    .line 30
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 32
    if-eqz v3, :cond_3

    .line 34
    or-int/lit8 v2, v2, 0x30

    .line 36
    :cond_2
    move-object/from16 v4, p1

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v4, v8, 0x30

    .line 41
    if-nez v4, :cond_2

    .line 43
    move-object/from16 v4, p1

    .line 45
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_4

    .line 51
    const/16 v5, 0x20

    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v5, 0x10

    .line 56
    :goto_2
    or-int/2addr v2, v5

    .line 57
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 59
    if-eqz v5, :cond_6

    .line 61
    or-int/lit16 v2, v2, 0x180

    .line 63
    :cond_5
    move-object/from16 v6, p2

    .line 65
    goto :goto_5

    .line 66
    :cond_6
    and-int/lit16 v6, v8, 0x180

    .line 68
    if-nez v6, :cond_5

    .line 70
    move-object/from16 v6, p2

    .line 72
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 75
    move-result v7

    .line 76
    if-eqz v7, :cond_7

    .line 78
    const/16 v7, 0x100

    .line 80
    goto :goto_4

    .line 81
    :cond_7
    const/16 v7, 0x80

    .line 83
    :goto_4
    or-int/2addr v2, v7

    .line 84
    :goto_5
    and-int/lit8 v7, p9, 0x8

    .line 86
    if-eqz v7, :cond_9

    .line 88
    or-int/lit16 v2, v2, 0xc00

    .line 90
    :cond_8
    move-object/from16 v10, p3

    .line 92
    goto :goto_7

    .line 93
    :cond_9
    and-int/lit16 v10, v8, 0xc00

    .line 95
    if-nez v10, :cond_8

    .line 97
    move-object/from16 v10, p3

    .line 99
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 102
    move-result v11

    .line 103
    if-eqz v11, :cond_a

    .line 105
    const/16 v11, 0x800

    .line 107
    goto :goto_6

    .line 108
    :cond_a
    const/16 v11, 0x400

    .line 110
    :goto_6
    or-int/2addr v2, v11

    .line 111
    :goto_7
    and-int/lit8 v11, p9, 0x10

    .line 113
    if-eqz v11, :cond_c

    .line 115
    or-int/lit16 v2, v2, 0x6000

    .line 117
    :cond_b
    move/from16 v12, p4

    .line 119
    goto :goto_9

    .line 120
    :cond_c
    and-int/lit16 v12, v8, 0x6000

    .line 122
    if-nez v12, :cond_b

    .line 124
    move/from16 v12, p4

    .line 126
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 129
    move-result v13

    .line 130
    if-eqz v13, :cond_d

    .line 132
    const/16 v13, 0x4000

    .line 134
    goto :goto_8

    .line 135
    :cond_d
    const/16 v13, 0x2000

    .line 137
    :goto_8
    or-int/2addr v2, v13

    .line 138
    :goto_9
    and-int/lit8 v13, p9, 0x20

    .line 140
    const/high16 v14, 0x30000

    .line 142
    if-eqz v13, :cond_f

    .line 144
    or-int/2addr v2, v14

    .line 145
    :cond_e
    move/from16 v14, p5

    .line 147
    goto :goto_b

    .line 148
    :cond_f
    and-int/2addr v14, v8

    .line 149
    if-nez v14, :cond_e

    .line 151
    move/from16 v14, p5

    .line 153
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 156
    move-result v15

    .line 157
    if-eqz v15, :cond_10

    .line 159
    const/high16 v15, 0x20000

    .line 161
    goto :goto_a

    .line 162
    :cond_10
    const/high16 v15, 0x10000

    .line 164
    :goto_a
    or-int/2addr v2, v15

    .line 165
    :goto_b
    and-int/lit8 v15, p9, 0x40

    .line 167
    const/high16 v16, 0x180000

    .line 169
    if-eqz v15, :cond_11

    .line 171
    or-int v2, v2, v16

    .line 173
    move/from16 v0, p6

    .line 175
    goto :goto_d

    .line 176
    :cond_11
    and-int v16, v8, v16

    .line 178
    move/from16 v0, p6

    .line 180
    if-nez v16, :cond_13

    .line 182
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 185
    move-result v17

    .line 186
    if-eqz v17, :cond_12

    .line 188
    const/high16 v17, 0x100000

    .line 190
    goto :goto_c

    .line 191
    :cond_12
    const/high16 v17, 0x80000

    .line 193
    :goto_c
    or-int v2, v2, v17

    .line 195
    :cond_13
    :goto_d
    const v17, 0x92493

    .line 198
    and-int v0, v2, v17

    .line 200
    move/from16 p7, v3

    .line 202
    const v3, 0x92492

    .line 205
    const/16 v17, 0x1

    .line 207
    if-eq v0, v3, :cond_14

    .line 209
    move/from16 v0, v17

    .line 211
    goto :goto_e

    .line 212
    :cond_14
    const/4 v0, 0x0

    .line 213
    :goto_e
    and-int/lit8 v3, v2, 0x1

    .line 215
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_1d

    .line 221
    if-eqz p7, :cond_15

    .line 223
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 225
    move-object v10, v0

    .line 226
    goto :goto_f

    .line 227
    :cond_15
    move-object v10, v4

    .line 228
    :goto_f
    if-eqz v5, :cond_16

    .line 230
    sget-object v0, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 232
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 238
    move-result-object v0

    .line 239
    move/from16 v22, v11

    .line 241
    move-object v11, v0

    .line 242
    move/from16 v0, v22

    .line 244
    goto :goto_10

    .line 245
    :cond_16
    move v0, v11

    .line 246
    move-object v11, v6

    .line 247
    :goto_10
    if-eqz v7, :cond_17

    .line 249
    const/4 v3, 0x0

    .line 250
    move-object v12, v3

    .line 251
    goto :goto_11

    .line 252
    :cond_17
    move-object/from16 v12, p3

    .line 254
    :goto_11
    if-eqz v0, :cond_18

    .line 256
    sget-object v0, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 258
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 261
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 264
    move-result v0

    .line 265
    move/from16 v22, v13

    .line 267
    move v13, v0

    .line 268
    move/from16 v0, v22

    .line 270
    goto :goto_12

    .line 271
    :cond_18
    move v0, v13

    .line 272
    move/from16 v13, p4

    .line 274
    :goto_12
    if-eqz v0, :cond_19

    .line 276
    move/from16 v14, v17

    .line 278
    :cond_19
    if-eqz v15, :cond_1a

    .line 280
    const v0, 0x7fffffff

    .line 283
    move v15, v0

    .line 284
    goto :goto_13

    .line 285
    :cond_1a
    move/from16 v15, p6

    .line 287
    :goto_13
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 290
    move-result v0

    .line 291
    if-eqz v0, :cond_1b

    .line 293
    const/4 v0, -0x1

    .line 294
    const-string v3, "androidx.compose.foundation.text.BasicText (BasicText.kt:384)"

    .line 296
    const v4, 0x3cf10926

    .line 299
    invoke-static {v4, v2, v0, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 302
    :cond_1b
    and-int/lit8 v0, v2, 0xe

    .line 304
    const/high16 v3, 0xc00000

    .line 306
    or-int/2addr v0, v3

    .line 307
    and-int/lit8 v3, v2, 0x70

    .line 309
    or-int/2addr v0, v3

    .line 310
    and-int/lit16 v3, v2, 0x380

    .line 312
    or-int/2addr v0, v3

    .line 313
    and-int/lit16 v3, v2, 0x1c00

    .line 315
    or-int/2addr v0, v3

    .line 316
    const v3, 0xe000

    .line 319
    and-int/2addr v3, v2

    .line 320
    or-int/2addr v0, v3

    .line 321
    const/high16 v3, 0x70000

    .line 323
    and-int/2addr v3, v2

    .line 324
    or-int/2addr v0, v3

    .line 325
    const/high16 v3, 0x380000

    .line 327
    and-int/2addr v2, v3

    .line 328
    or-int v20, v0, v2

    .line 330
    const/16 v17, 0x0

    .line 332
    const/16 v18, 0x0

    .line 334
    const/16 v16, 0x1

    .line 336
    const/16 v21, 0x300

    .line 338
    move-object/from16 v19, v1

    .line 340
    invoke-static/range {v9 .. v21}, Landroidx/compose/foundation/text/y1;->A(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;II)V

    .line 343
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 346
    move-result v0

    .line 347
    if-eqz v0, :cond_1c

    .line 349
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 352
    :cond_1c
    move-object v2, v10

    .line 353
    move-object v3, v11

    .line 354
    move-object v4, v12

    .line 355
    move v5, v13

    .line 356
    move v7, v15

    .line 357
    :goto_14
    move v6, v14

    .line 358
    goto :goto_15

    .line 359
    :cond_1d
    move-object/from16 v19, v1

    .line 361
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->E()V

    .line 364
    move/from16 v5, p4

    .line 366
    move/from16 v7, p6

    .line 368
    move-object v2, v4

    .line 369
    move-object v3, v6

    .line 370
    move-object/from16 v4, p3

    .line 372
    goto :goto_14

    .line 373
    :goto_15
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 376
    move-result-object v10

    .line 377
    if-eqz v10, :cond_1e

    .line 379
    new-instance v0, Landroidx/compose/foundation/text/n1;

    .line 381
    move-object/from16 v1, p0

    .line 383
    move/from16 v9, p9

    .line 385
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/text/n1;-><init>(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIII)V

    .line 388
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 390
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 393
    :cond_1e
    return-void
.end method

.method public static final y(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V
    .locals 36
    .param p0    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Ljava/util/Map;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/o2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/text/m6;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x33cc
        key = -0x5013ac4b
        startOffset = 0x261b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/ui/text/v4;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/m4;",
            "Lkotlin/Unit;",
            ">;IZII",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/compose/foundation/text/y4;",
            ">;",
            "Landroidx/compose/ui/graphics/o2;",
            "Landroidx/compose/foundation/text/m6;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p10

    .line 5
    move/from16 v15, p12

    .line 7
    move/from16 v2, p14

    .line 9
    const v3, -0x5013ac4b

    .line 12
    move-object/from16 v4, p11

    .line 14
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v4

    .line 18
    and-int/lit8 v5, v15, 0x6

    .line 20
    if-nez v5, :cond_1

    .line 22
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v5

    .line 26
    if-eqz v5, :cond_0

    .line 28
    const/4 v5, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v5, 0x2

    .line 31
    :goto_0
    or-int/2addr v5, v15

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v5, v15

    .line 34
    :goto_1
    and-int/lit8 v8, v2, 0x2

    .line 36
    if-eqz v8, :cond_3

    .line 38
    or-int/lit8 v5, v5, 0x30

    .line 40
    :cond_2
    move-object/from16 v9, p1

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v9, v15, 0x30

    .line 45
    if-nez v9, :cond_2

    .line 47
    move-object/from16 v9, p1

    .line 49
    invoke-interface {v4, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 52
    move-result v10

    .line 53
    if-eqz v10, :cond_4

    .line 55
    const/16 v10, 0x20

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v10, 0x10

    .line 60
    :goto_2
    or-int/2addr v5, v10

    .line 61
    :goto_3
    and-int/lit8 v10, v2, 0x4

    .line 63
    if-eqz v10, :cond_6

    .line 65
    or-int/lit16 v5, v5, 0x180

    .line 67
    :cond_5
    move-object/from16 v11, p2

    .line 69
    goto :goto_5

    .line 70
    :cond_6
    and-int/lit16 v11, v15, 0x180

    .line 72
    if-nez v11, :cond_5

    .line 74
    move-object/from16 v11, p2

    .line 76
    invoke-interface {v4, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 79
    move-result v12

    .line 80
    if-eqz v12, :cond_7

    .line 82
    const/16 v12, 0x100

    .line 84
    goto :goto_4

    .line 85
    :cond_7
    const/16 v12, 0x80

    .line 87
    :goto_4
    or-int/2addr v5, v12

    .line 88
    :goto_5
    and-int/lit8 v12, v2, 0x8

    .line 90
    if-eqz v12, :cond_9

    .line 92
    or-int/lit16 v5, v5, 0xc00

    .line 94
    :cond_8
    move-object/from16 v13, p3

    .line 96
    goto :goto_7

    .line 97
    :cond_9
    and-int/lit16 v13, v15, 0xc00

    .line 99
    if-nez v13, :cond_8

    .line 101
    move-object/from16 v13, p3

    .line 103
    invoke-interface {v4, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 106
    move-result v14

    .line 107
    if-eqz v14, :cond_a

    .line 109
    const/16 v14, 0x800

    .line 111
    goto :goto_6

    .line 112
    :cond_a
    const/16 v14, 0x400

    .line 114
    :goto_6
    or-int/2addr v5, v14

    .line 115
    :goto_7
    and-int/lit8 v14, v2, 0x10

    .line 117
    if-eqz v14, :cond_c

    .line 119
    or-int/lit16 v5, v5, 0x6000

    .line 121
    :cond_b
    move/from16 v6, p4

    .line 123
    goto :goto_9

    .line 124
    :cond_c
    and-int/lit16 v6, v15, 0x6000

    .line 126
    if-nez v6, :cond_b

    .line 128
    move/from16 v6, p4

    .line 130
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 133
    move-result v16

    .line 134
    if-eqz v16, :cond_d

    .line 136
    const/16 v16, 0x4000

    .line 138
    goto :goto_8

    .line 139
    :cond_d
    const/16 v16, 0x2000

    .line 141
    :goto_8
    or-int v5, v5, v16

    .line 143
    :goto_9
    and-int/lit8 v16, v2, 0x20

    .line 145
    const/high16 v17, 0x30000

    .line 147
    if-eqz v16, :cond_e

    .line 149
    or-int v5, v5, v17

    .line 151
    move/from16 v3, p5

    .line 153
    goto :goto_b

    .line 154
    :cond_e
    and-int v17, v15, v17

    .line 156
    move/from16 v3, p5

    .line 158
    if-nez v17, :cond_10

    .line 160
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 163
    move-result v18

    .line 164
    if-eqz v18, :cond_f

    .line 166
    const/high16 v18, 0x20000

    .line 168
    goto :goto_a

    .line 169
    :cond_f
    const/high16 v18, 0x10000

    .line 171
    :goto_a
    or-int v5, v5, v18

    .line 173
    :cond_10
    :goto_b
    and-int/lit8 v18, v2, 0x40

    .line 175
    const/high16 v19, 0x180000

    .line 177
    if-eqz v18, :cond_11

    .line 179
    or-int v5, v5, v19

    .line 181
    move/from16 v7, p6

    .line 183
    goto :goto_d

    .line 184
    :cond_11
    and-int v19, v15, v19

    .line 186
    move/from16 v7, p6

    .line 188
    if-nez v19, :cond_13

    .line 190
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 193
    move-result v20

    .line 194
    if-eqz v20, :cond_12

    .line 196
    const/high16 v20, 0x100000

    .line 198
    goto :goto_c

    .line 199
    :cond_12
    const/high16 v20, 0x80000

    .line 201
    :goto_c
    or-int v5, v5, v20

    .line 203
    :cond_13
    :goto_d
    and-int/lit16 v3, v2, 0x80

    .line 205
    const/high16 v20, 0xc00000

    .line 207
    if-eqz v3, :cond_15

    .line 209
    or-int v5, v5, v20

    .line 211
    :cond_14
    move/from16 v20, v3

    .line 213
    move/from16 v3, p7

    .line 215
    goto :goto_f

    .line 216
    :cond_15
    and-int v20, v15, v20

    .line 218
    if-nez v20, :cond_14

    .line 220
    move/from16 v20, v3

    .line 222
    move/from16 v3, p7

    .line 224
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 227
    move-result v21

    .line 228
    if-eqz v21, :cond_16

    .line 230
    const/high16 v21, 0x800000

    .line 232
    goto :goto_e

    .line 233
    :cond_16
    const/high16 v21, 0x400000

    .line 235
    :goto_e
    or-int v5, v5, v21

    .line 237
    :goto_f
    and-int/lit16 v3, v2, 0x100

    .line 239
    const/high16 v21, 0x6000000

    .line 241
    if-eqz v3, :cond_18

    .line 243
    or-int v5, v5, v21

    .line 245
    :cond_17
    move/from16 v21, v3

    .line 247
    move-object/from16 v3, p8

    .line 249
    goto :goto_11

    .line 250
    :cond_18
    and-int v21, v15, v21

    .line 252
    if-nez v21, :cond_17

    .line 254
    move/from16 v21, v3

    .line 256
    move-object/from16 v3, p8

    .line 258
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 261
    move-result v22

    .line 262
    if-eqz v22, :cond_19

    .line 264
    const/high16 v22, 0x4000000

    .line 266
    goto :goto_10

    .line 267
    :cond_19
    const/high16 v22, 0x2000000

    .line 269
    :goto_10
    or-int v5, v5, v22

    .line 271
    :goto_11
    and-int/lit16 v3, v2, 0x200

    .line 273
    const/high16 v22, 0x30000000

    .line 275
    if-eqz v3, :cond_1b

    .line 277
    or-int v5, v5, v22

    .line 279
    :cond_1a
    move/from16 v22, v3

    .line 281
    move-object/from16 v3, p9

    .line 283
    goto :goto_13

    .line 284
    :cond_1b
    and-int v22, v15, v22

    .line 286
    if-nez v22, :cond_1a

    .line 288
    move/from16 v22, v3

    .line 290
    move-object/from16 v3, p9

    .line 292
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 295
    move-result v23

    .line 296
    if-eqz v23, :cond_1c

    .line 298
    const/high16 v23, 0x20000000

    .line 300
    goto :goto_12

    .line 301
    :cond_1c
    const/high16 v23, 0x10000000

    .line 303
    :goto_12
    or-int v5, v5, v23

    .line 305
    :goto_13
    and-int/lit16 v3, v2, 0x400

    .line 307
    if-eqz v3, :cond_1d

    .line 309
    or-int/lit8 v23, p13, 0x6

    .line 311
    :goto_14
    move/from16 v0, v23

    .line 313
    goto :goto_17

    .line 314
    :cond_1d
    and-int/lit8 v23, p13, 0x6

    .line 316
    if-nez v23, :cond_20

    .line 318
    and-int/lit8 v23, p13, 0x8

    .line 320
    if-nez v23, :cond_1e

    .line 322
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 325
    move-result v23

    .line 326
    goto :goto_15

    .line 327
    :cond_1e
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 330
    move-result v23

    .line 331
    :goto_15
    if-eqz v23, :cond_1f

    .line 333
    const/16 v23, 0x4

    .line 335
    goto :goto_16

    .line 336
    :cond_1f
    const/16 v23, 0x2

    .line 338
    :goto_16
    or-int v23, p13, v23

    .line 340
    goto :goto_14

    .line 341
    :cond_20
    move/from16 v0, p13

    .line 343
    :goto_17
    const v23, 0x12492493

    .line 346
    and-int v2, v5, v23

    .line 348
    const/16 v23, 0x1

    .line 350
    move/from16 v24, v3

    .line 352
    const v3, 0x12492492

    .line 355
    if-ne v2, v3, :cond_22

    .line 357
    and-int/lit8 v2, v0, 0x3

    .line 359
    const/4 v3, 0x2

    .line 360
    if-eq v2, v3, :cond_21

    .line 362
    goto :goto_18

    .line 363
    :cond_21
    const/4 v2, 0x0

    .line 364
    goto :goto_19

    .line 365
    :cond_22
    :goto_18
    move/from16 v2, v23

    .line 367
    :goto_19
    and-int/lit8 v3, v5, 0x1

    .line 369
    invoke-interface {v4, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 372
    move-result v2

    .line 373
    if-eqz v2, :cond_3c

    .line 375
    if-eqz v8, :cond_23

    .line 377
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 379
    goto :goto_1a

    .line 380
    :cond_23
    move-object/from16 v2, p1

    .line 382
    :goto_1a
    if-eqz v10, :cond_24

    .line 384
    sget-object v3, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 386
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 389
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 392
    move-result-object v3

    .line 393
    goto :goto_1b

    .line 394
    :cond_24
    move-object v3, v11

    .line 395
    :goto_1b
    move-object v11, v3

    .line 396
    if-eqz v12, :cond_25

    .line 398
    const/4 v3, 0x0

    .line 399
    goto :goto_1c

    .line 400
    :cond_25
    move-object v3, v13

    .line 401
    :goto_1c
    if-eqz v14, :cond_26

    .line 403
    sget-object v6, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 405
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 408
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 411
    move-result v6

    .line 412
    :cond_26
    if-eqz v16, :cond_27

    .line 414
    move/from16 v10, v23

    .line 416
    goto :goto_1d

    .line 417
    :cond_27
    move/from16 v10, p5

    .line 419
    :goto_1d
    if-eqz v18, :cond_28

    .line 421
    const v7, 0x7fffffff

    .line 424
    :cond_28
    move/from16 v35, v7

    .line 426
    move v7, v6

    .line 427
    move/from16 v6, v35

    .line 429
    move v12, v7

    .line 430
    if-eqz v20, :cond_29

    .line 432
    move/from16 v7, v23

    .line 434
    goto :goto_1e

    .line 435
    :cond_29
    move/from16 v7, p7

    .line 437
    :goto_1e
    if-eqz v21, :cond_2a

    .line 439
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 442
    move-result-object v13

    .line 443
    move-object/from16 v20, v13

    .line 445
    goto :goto_1f

    .line 446
    :cond_2a
    move-object/from16 v20, p8

    .line 448
    :goto_1f
    if-eqz v22, :cond_2b

    .line 450
    const/16 v28, 0x0

    .line 452
    goto :goto_20

    .line 453
    :cond_2b
    move-object/from16 v28, p9

    .line 455
    :goto_20
    if-eqz v24, :cond_2c

    .line 457
    const/4 v14, 0x0

    .line 458
    goto :goto_21

    .line 459
    :cond_2c
    move-object/from16 v14, p10

    .line 461
    :goto_21
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 464
    move-result v13

    .line 465
    if-eqz v13, :cond_2d

    .line 467
    const-string v13, "androidx.compose.foundation.text.BasicText (BasicText.kt:200)"

    .line 469
    const v8, -0x5013ac4b

    .line 472
    invoke-static {v8, v5, v0, v13}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 475
    :cond_2d
    invoke-static {v7, v6}, Landroidx/compose/foundation/text/q4;->h(II)V

    .line 478
    invoke-static {}, Landroidx/compose/foundation/text/selection/e4;->c()Landroidx/compose/runtime/g6;

    .line 481
    move-result-object v8

    .line 482
    invoke-interface {v4, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 485
    move-result-object v8

    .line 486
    check-cast v8, Landroidx/compose/foundation/text/selection/w3;

    .line 488
    if-eqz v8, :cond_32

    .line 490
    const v13, 0x5eab0cd5

    .line 493
    invoke-interface {v4, v13}, Landroidx/compose/runtime/h0;->N(I)V

    .line 496
    invoke-static {}, Landroidx/compose/foundation/text/selection/x5;->c()Landroidx/compose/runtime/g6;

    .line 499
    move-result-object v13

    .line 500
    invoke-interface {v4, v13}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 503
    move-result-object v13

    .line 504
    check-cast v13, Landroidx/compose/foundation/text/selection/v5;

    .line 506
    move/from16 v18, v10

    .line 508
    invoke-virtual {v13}, Landroidx/compose/foundation/text/selection/v5;->a()J

    .line 511
    move-result-wide v9

    .line 512
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 515
    move-result-object v13

    .line 516
    move/from16 v21, v0

    .line 518
    invoke-static {v8}, Landroidx/compose/foundation/text/y1;->b0(Landroidx/compose/foundation/text/selection/w3;)Landroidx/compose/runtime/saveable/d0;

    .line 521
    move-result-object v0

    .line 522
    invoke-interface {v4, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 525
    move-result v22

    .line 526
    move-object/from16 v24, v2

    .line 528
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 531
    move-result-object v2

    .line 532
    if-nez v22, :cond_2e

    .line 534
    sget-object v22, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 536
    move-object/from16 v25, v3

    .line 538
    invoke-virtual/range {v22 .. v22}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 541
    move-result-object v3

    .line 542
    if-ne v2, v3, :cond_2f

    .line 544
    goto :goto_22

    .line 545
    :cond_2e
    move-object/from16 v25, v3

    .line 547
    :goto_22
    new-instance v2, Landroidx/compose/foundation/text/w1;

    .line 549
    invoke-direct {v2, v8}, Landroidx/compose/foundation/text/w1;-><init>(Landroidx/compose/foundation/text/selection/w3;)V

    .line 552
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 555
    :cond_2f
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 557
    const/4 v3, 0x0

    .line 558
    invoke-static {v13, v0, v2, v4, v3}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 561
    move-result-object v0

    .line 562
    check-cast v0, Ljava/lang/Number;

    .line 564
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 567
    move-result-wide v2

    .line 568
    invoke-interface {v4, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 571
    move-result v0

    .line 572
    invoke-interface {v4, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 575
    move-result v13

    .line 576
    or-int/2addr v0, v13

    .line 577
    invoke-interface {v4, v9, v10}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 580
    move-result v13

    .line 581
    or-int/2addr v0, v13

    .line 582
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 585
    move-result-object v13

    .line 586
    if-nez v0, :cond_30

    .line 588
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 590
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 593
    move-result-object v0

    .line 594
    if-ne v13, v0, :cond_31

    .line 596
    :cond_30
    new-instance v0, Landroidx/compose/foundation/text/modifiers/p;

    .line 598
    const/4 v13, 0x0

    .line 599
    const/16 v22, 0x0

    .line 601
    const/16 v26, 0x8

    .line 603
    move-object/from16 p1, v0

    .line 605
    move-wide/from16 p2, v2

    .line 607
    move-object/from16 p4, v8

    .line 609
    move-wide/from16 p5, v9

    .line 611
    move-object/from16 p9, v13

    .line 613
    move-object/from16 p7, v22

    .line 615
    move/from16 p8, v26

    .line 617
    invoke-direct/range {p1 .. p9}, Landroidx/compose/foundation/text/modifiers/p;-><init>(JLandroidx/compose/foundation/text/selection/w3;JLandroidx/compose/foundation/text/modifiers/t;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 620
    move-object/from16 v13, p1

    .line 622
    invoke-interface {v4, v13}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 625
    :cond_31
    check-cast v13, Landroidx/compose/foundation/text/modifiers/p;

    .line 627
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 630
    move-object/from16 v27, v13

    .line 632
    :goto_23
    const/4 v3, 0x2

    .line 633
    goto :goto_24

    .line 634
    :cond_32
    move/from16 v21, v0

    .line 636
    move-object/from16 v24, v2

    .line 638
    move-object/from16 v25, v3

    .line 640
    move/from16 v18, v10

    .line 642
    const v0, 0x5eb28b71

    .line 645
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 648
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 651
    const/16 v27, 0x0

    .line 653
    goto :goto_23

    .line 654
    :goto_24
    invoke-static {v1}, Landroidx/compose/foundation/text/j;->d(Landroidx/compose/ui/text/f;)Z

    .line 657
    move-result v19

    .line 658
    invoke-virtual {v1}, Landroidx/compose/ui/text/f;->length()I

    .line 661
    move-result v0

    .line 662
    const/4 v2, 0x0

    .line 663
    invoke-virtual {v1, v2, v0}, Landroidx/compose/ui/text/f;->q(II)Z

    .line 666
    move-result v0

    .line 667
    invoke-static {}, Landroidx/compose/ui/platform/o1;->o()Landroidx/compose/runtime/g6;

    .line 670
    move-result-object v8

    .line 671
    invoke-interface {v4, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 674
    move-result-object v8

    .line 675
    check-cast v8, Landroidx/compose/ui/text/font/y$b;

    .line 677
    if-nez v19, :cond_35

    .line 679
    if-nez v0, :cond_35

    .line 681
    const v0, 0x5eb64fb6

    .line 684
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 687
    and-int/lit8 v0, v5, 0xe

    .line 689
    or-int/lit16 v0, v0, 0xc00

    .line 691
    shr-int/lit8 v3, v5, 0x3

    .line 693
    and-int/lit8 v3, v3, 0x70

    .line 695
    or-int/2addr v0, v3

    .line 696
    const/4 v3, 0x0

    .line 697
    move/from16 p6, v0

    .line 699
    move-object/from16 p1, v1

    .line 701
    move-object/from16 p4, v3

    .line 703
    move-object/from16 p5, v4

    .line 705
    move-object/from16 p3, v8

    .line 707
    move-object/from16 p2, v11

    .line 709
    invoke-static/range {p1 .. p6}, Landroidx/compose/foundation/text/c2;->d(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Landroidx/compose/runtime/h0;I)V

    .line 712
    move-object/from16 v21, p2

    .line 714
    move-object/from16 v31, p5

    .line 716
    const/4 v13, 0x0

    .line 717
    const/4 v9, 0x0

    .line 718
    const/4 v10, 0x0

    .line 719
    move-object/from16 v1, p0

    .line 721
    move v4, v12

    .line 722
    move/from16 v5, v18

    .line 724
    move-object/from16 v2, v21

    .line 726
    move-object/from16 v0, v24

    .line 728
    move-object/from16 v3, v25

    .line 730
    move-object/from16 v11, v27

    .line 732
    move-object/from16 v12, v28

    .line 734
    move-object/from16 v15, v31

    .line 736
    invoke-static/range {v0 .. v14}, Landroidx/compose/foundation/text/y1;->e0(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/text/font/y$b;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;)Landroidx/compose/ui/g0;

    .line 739
    move-result-object v8

    .line 740
    move-object/from16 v18, v3

    .line 742
    move v0, v5

    .line 743
    sget-object v3, Landroidx/compose/foundation/text/l4;->a:Landroidx/compose/foundation/text/l4;

    .line 745
    const/4 v9, 0x0

    .line 746
    invoke-static {v15, v9}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 749
    move-result-wide v9

    .line 750
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 753
    move-result v5

    .line 754
    invoke-static {v15, v8}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 757
    move-result-object v8

    .line 758
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 761
    move-result-object v9

    .line 762
    sget-object v10, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 764
    invoke-virtual {v10}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 767
    move-result-object v11

    .line 768
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 771
    move-result-object v13

    .line 772
    if-eqz v13, :cond_34

    .line 774
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->A()V

    .line 777
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->Y()Z

    .line 780
    move-result v13

    .line 781
    if-eqz v13, :cond_33

    .line 783
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 786
    goto :goto_25

    .line 787
    :cond_33
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->v()V

    .line 790
    :goto_25
    invoke-virtual {v10}, Landroidx/compose/ui/node/g$a;->f()Lkotlin/jvm/functions/Function2;

    .line 793
    move-result-object v11

    .line 794
    invoke-static {v15, v3, v11}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 797
    invoke-virtual {v10}, Landroidx/compose/ui/node/g$a;->h()Lkotlin/jvm/functions/Function2;

    .line 800
    move-result-object v3

    .line 801
    invoke-static {v15, v9, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 804
    invoke-virtual {v10}, Landroidx/compose/ui/node/g$a;->a()Lkotlin/jvm/functions/Function1;

    .line 807
    move-result-object v3

    .line 808
    invoke-static {v15, v3}, Landroidx/compose/runtime/q9;->l(Landroidx/compose/runtime/h0;Lkotlin/jvm/functions/Function1;)V

    .line 811
    invoke-virtual {v10}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 814
    move-result-object v3

    .line 815
    invoke-static {v15, v8, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 818
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 821
    move-result-object v3

    .line 822
    invoke-virtual {v10}, Landroidx/compose/ui/node/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 825
    move-result-object v5

    .line 826
    invoke-static {v15, v3, v5}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 829
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->y()V

    .line 832
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    .line 835
    move v5, v0

    .line 836
    move-object/from16 v31, v15

    .line 838
    goto/16 :goto_27

    .line 840
    :cond_34
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 843
    const/4 v8, 0x0

    .line 844
    throw v8

    .line 845
    :cond_35
    move v9, v2

    .line 846
    move-object v15, v4

    .line 847
    move-object/from16 v26, v8

    .line 849
    move-object v2, v11

    .line 850
    move v4, v12

    .line 851
    move/from16 v0, v18

    .line 853
    move-object/from16 v18, v25

    .line 855
    move-object/from16 v11, v27

    .line 857
    move-object/from16 v12, v28

    .line 859
    const/4 v8, 0x0

    .line 860
    const v10, 0x5ec5cfb6

    .line 863
    invoke-interface {v15, v10}, Landroidx/compose/runtime/h0;->N(I)V

    .line 866
    and-int/lit8 v10, v5, 0xe

    .line 868
    const/4 v13, 0x4

    .line 869
    if-ne v10, v13, :cond_36

    .line 871
    goto :goto_26

    .line 872
    :cond_36
    move/from16 v23, v9

    .line 874
    :goto_26
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 877
    move-result-object v9

    .line 878
    if-nez v23, :cond_37

    .line 880
    sget-object v10, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 882
    invoke-virtual {v10}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 885
    move-result-object v10

    .line 886
    if-ne v9, v10, :cond_38

    .line 888
    :cond_37
    invoke-static {v1, v8, v3, v8}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 891
    move-result-object v9

    .line 892
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 895
    :cond_38
    check-cast v9, Landroidx/compose/runtime/e5;

    .line 897
    invoke-interface {v9}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 900
    move-result-object v3

    .line 901
    move-object/from16 v17, v3

    .line 903
    check-cast v17, Landroidx/compose/ui/text/f;

    .line 905
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 908
    move-result v3

    .line 909
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 912
    move-result-object v8

    .line 913
    if-nez v3, :cond_39

    .line 915
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 917
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 920
    move-result-object v3

    .line 921
    if-ne v8, v3, :cond_3a

    .line 923
    :cond_39
    new-instance v8, Landroidx/compose/foundation/text/x1;

    .line 925
    invoke-direct {v8, v9}, Landroidx/compose/foundation/text/x1;-><init>(Landroidx/compose/runtime/e5;)V

    .line 928
    invoke-interface {v15, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 931
    :cond_3a
    move-object/from16 v29, v8

    .line 933
    check-cast v29, Lkotlin/jvm/functions/Function1;

    .line 935
    shr-int/lit8 v3, v5, 0x3

    .line 937
    and-int/lit16 v3, v3, 0x38e

    .line 939
    shr-int/lit8 v8, v5, 0xc

    .line 941
    const v9, 0xe000

    .line 944
    and-int/2addr v8, v9

    .line 945
    or-int/2addr v3, v8

    .line 946
    shl-int/lit8 v8, v5, 0x9

    .line 948
    const/high16 v10, 0x70000

    .line 950
    and-int/2addr v8, v10

    .line 951
    or-int/2addr v3, v8

    .line 952
    shl-int/lit8 v8, v5, 0x6

    .line 954
    const/high16 v10, 0x380000

    .line 956
    and-int/2addr v10, v8

    .line 957
    or-int/2addr v3, v10

    .line 958
    const/high16 v10, 0x1c00000

    .line 960
    and-int/2addr v10, v8

    .line 961
    or-int/2addr v3, v10

    .line 962
    const/high16 v10, 0xe000000

    .line 964
    and-int/2addr v10, v8

    .line 965
    or-int/2addr v3, v10

    .line 966
    const/high16 v10, 0x70000000

    .line 968
    and-int/2addr v8, v10

    .line 969
    or-int v32, v3, v8

    .line 971
    shr-int/lit8 v3, v5, 0x15

    .line 973
    and-int/lit16 v3, v3, 0x380

    .line 975
    shl-int/lit8 v5, v21, 0xc

    .line 977
    and-int/2addr v5, v9

    .line 978
    or-int v33, v3, v5

    .line 980
    const/16 v34, 0x0

    .line 982
    move/from16 v23, v0

    .line 984
    move-object/from16 v21, v2

    .line 986
    move/from16 v22, v4

    .line 988
    move/from16 v25, v7

    .line 990
    move-object/from16 v27, v11

    .line 992
    move-object/from16 v28, v12

    .line 994
    move-object/from16 v30, v14

    .line 996
    move-object/from16 v31, v15

    .line 998
    move-object/from16 v16, v24

    .line 1000
    move/from16 v24, v6

    .line 1002
    invoke-static/range {v16 .. v34}, Landroidx/compose/foundation/text/y1;->Q(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/v4;IZIILandroidx/compose/ui/text/font/y$b;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V

    .line 1005
    move/from16 v5, v23

    .line 1007
    move-object/from16 v24, v16

    .line 1009
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/h0;->J()V

    .line 1012
    :goto_27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 1015
    move-result v0

    .line 1016
    if-eqz v0, :cond_3b

    .line 1018
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 1021
    :cond_3b
    move-object v3, v2

    .line 1022
    move v8, v7

    .line 1023
    move-object v10, v12

    .line 1024
    move-object v11, v14

    .line 1025
    move-object/from16 v9, v20

    .line 1027
    move-object/from16 v2, v24

    .line 1029
    move v7, v6

    .line 1030
    move v6, v5

    .line 1031
    move v5, v4

    .line 1032
    move-object/from16 v4, v18

    .line 1034
    goto :goto_28

    .line 1035
    :cond_3c
    move-object/from16 v31, v4

    .line 1037
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/h0;->E()V

    .line 1040
    move-object/from16 v2, p1

    .line 1042
    move/from16 v8, p7

    .line 1044
    move-object/from16 v9, p8

    .line 1046
    move-object/from16 v10, p9

    .line 1048
    move v5, v6

    .line 1049
    move-object v3, v11

    .line 1050
    move-object v4, v13

    .line 1051
    move/from16 v6, p5

    .line 1053
    move-object/from16 v11, p10

    .line 1055
    :goto_28
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 1058
    move-result-object v15

    .line 1059
    if-eqz v15, :cond_3d

    .line 1061
    new-instance v0, Landroidx/compose/foundation/text/e1;

    .line 1063
    move/from16 v12, p12

    .line 1065
    move/from16 v13, p13

    .line 1067
    move/from16 v14, p14

    .line 1069
    invoke-direct/range {v0 .. v14}, Landroidx/compose/foundation/text/e1;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;III)V

    .line 1072
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 1074
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 1077
    :cond_3d
    return-void
.end method

.method public static final z(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/runtime/h0;II)V
    .locals 29
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x460d
        key = -0x3f70023c
        startOffset = 0x43aa
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v11, p11

    .line 3
    move/from16 v12, p12

    .line 5
    const v0, -0x3f70023c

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
    and-int/lit8 v5, v12, 0x4

    .line 61
    if-eqz v5, :cond_6

    .line 63
    or-int/lit16 v2, v2, 0x180

    .line 65
    :cond_5
    move-object/from16 v6, p2

    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v6, v11, 0x180

    .line 70
    if-nez v6, :cond_5

    .line 72
    move-object/from16 v6, p2

    .line 74
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_7

    .line 80
    const/16 v7, 0x100

    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v7, 0x80

    .line 85
    :goto_4
    or-int/2addr v2, v7

    .line 86
    :goto_5
    and-int/lit8 v7, v12, 0x8

    .line 88
    if-eqz v7, :cond_9

    .line 90
    or-int/lit16 v2, v2, 0xc00

    .line 92
    :cond_8
    move-object/from16 v8, p3

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v8, v11, 0xc00

    .line 97
    if-nez v8, :cond_8

    .line 99
    move-object/from16 v8, p3

    .line 101
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 104
    move-result v9

    .line 105
    if-eqz v9, :cond_a

    .line 107
    const/16 v9, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v9, 0x400

    .line 112
    :goto_6
    or-int/2addr v2, v9

    .line 113
    :goto_7
    and-int/lit8 v9, v12, 0x10

    .line 115
    if-eqz v9, :cond_c

    .line 117
    or-int/lit16 v2, v2, 0x6000

    .line 119
    :cond_b
    move/from16 v10, p4

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v10, v11, 0x6000

    .line 124
    if-nez v10, :cond_b

    .line 126
    move/from16 v10, p4

    .line 128
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 131
    move-result v14

    .line 132
    if-eqz v14, :cond_d

    .line 134
    const/16 v14, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v14, 0x2000

    .line 139
    :goto_8
    or-int/2addr v2, v14

    .line 140
    :goto_9
    and-int/lit8 v14, v12, 0x20

    .line 142
    const/high16 v15, 0x30000

    .line 144
    if-eqz v14, :cond_f

    .line 146
    or-int/2addr v2, v15

    .line 147
    :cond_e
    move/from16 v15, p5

    .line 149
    goto :goto_b

    .line 150
    :cond_f
    and-int/2addr v15, v11

    .line 151
    if-nez v15, :cond_e

    .line 153
    move/from16 v15, p5

    .line 155
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 158
    move-result v16

    .line 159
    if-eqz v16, :cond_10

    .line 161
    const/high16 v16, 0x20000

    .line 163
    goto :goto_a

    .line 164
    :cond_10
    const/high16 v16, 0x10000

    .line 166
    :goto_a
    or-int v2, v2, v16

    .line 168
    :goto_b
    and-int/lit8 v16, v12, 0x40

    .line 170
    const/high16 v17, 0x180000

    .line 172
    if-eqz v16, :cond_11

    .line 174
    or-int v2, v2, v17

    .line 176
    move/from16 v0, p6

    .line 178
    goto :goto_d

    .line 179
    :cond_11
    and-int v17, v11, v17

    .line 181
    move/from16 v0, p6

    .line 183
    if-nez v17, :cond_13

    .line 185
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 188
    move-result v18

    .line 189
    if-eqz v18, :cond_12

    .line 191
    const/high16 v18, 0x100000

    .line 193
    goto :goto_c

    .line 194
    :cond_12
    const/high16 v18, 0x80000

    .line 196
    :goto_c
    or-int v2, v2, v18

    .line 198
    :cond_13
    :goto_d
    and-int/lit16 v0, v12, 0x80

    .line 200
    const/high16 v18, 0xc00000

    .line 202
    if-eqz v0, :cond_15

    .line 204
    or-int v2, v2, v18

    .line 206
    :cond_14
    move/from16 v18, v0

    .line 208
    move/from16 v0, p7

    .line 210
    goto :goto_f

    .line 211
    :cond_15
    and-int v18, v11, v18

    .line 213
    if-nez v18, :cond_14

    .line 215
    move/from16 v18, v0

    .line 217
    move/from16 v0, p7

    .line 219
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 222
    move-result v19

    .line 223
    if-eqz v19, :cond_16

    .line 225
    const/high16 v19, 0x800000

    .line 227
    goto :goto_e

    .line 228
    :cond_16
    const/high16 v19, 0x400000

    .line 230
    :goto_e
    or-int v2, v2, v19

    .line 232
    :goto_f
    and-int/lit16 v0, v12, 0x100

    .line 234
    const/high16 v19, 0x6000000

    .line 236
    if-eqz v0, :cond_18

    .line 238
    or-int v2, v2, v19

    .line 240
    :cond_17
    move/from16 v19, v0

    .line 242
    move-object/from16 v0, p8

    .line 244
    goto :goto_11

    .line 245
    :cond_18
    and-int v19, v11, v19

    .line 247
    if-nez v19, :cond_17

    .line 249
    move/from16 v19, v0

    .line 251
    move-object/from16 v0, p8

    .line 253
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 256
    move-result v20

    .line 257
    if-eqz v20, :cond_19

    .line 259
    const/high16 v20, 0x4000000

    .line 261
    goto :goto_10

    .line 262
    :cond_19
    const/high16 v20, 0x2000000

    .line 264
    :goto_10
    or-int v2, v2, v20

    .line 266
    :goto_11
    and-int/lit16 v0, v12, 0x200

    .line 268
    const/high16 v20, 0x30000000

    .line 270
    if-eqz v0, :cond_1b

    .line 272
    or-int v2, v2, v20

    .line 274
    :cond_1a
    move/from16 v20, v0

    .line 276
    move-object/from16 v0, p9

    .line 278
    goto :goto_13

    .line 279
    :cond_1b
    and-int v20, v11, v20

    .line 281
    if-nez v20, :cond_1a

    .line 283
    move/from16 v20, v0

    .line 285
    move-object/from16 v0, p9

    .line 287
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 290
    move-result v21

    .line 291
    if-eqz v21, :cond_1c

    .line 293
    const/high16 v21, 0x20000000

    .line 295
    goto :goto_12

    .line 296
    :cond_1c
    const/high16 v21, 0x10000000

    .line 298
    :goto_12
    or-int v2, v2, v21

    .line 300
    :goto_13
    const v21, 0x12492493

    .line 303
    and-int v0, v2, v21

    .line 305
    move/from16 p10, v3

    .line 307
    const v3, 0x12492492

    .line 310
    const/16 v21, 0x1

    .line 312
    if-eq v0, v3, :cond_1d

    .line 314
    move/from16 v0, v21

    .line 316
    goto :goto_14

    .line 317
    :cond_1d
    const/4 v0, 0x0

    .line 318
    :goto_14
    and-int/lit8 v3, v2, 0x1

    .line 320
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 323
    move-result v0

    .line 324
    if-eqz v0, :cond_29

    .line 326
    if-eqz p10, :cond_1e

    .line 328
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 330
    move/from16 v28, v14

    .line 332
    move-object v14, v0

    .line 333
    move/from16 v0, v28

    .line 335
    goto :goto_15

    .line 336
    :cond_1e
    move v0, v14

    .line 337
    move-object v14, v4

    .line 338
    :goto_15
    if-eqz v5, :cond_1f

    .line 340
    sget-object v3, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 342
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 345
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 348
    move-result-object v3

    .line 349
    move-object v15, v3

    .line 350
    goto :goto_16

    .line 351
    :cond_1f
    move-object v15, v6

    .line 352
    :goto_16
    const/4 v3, 0x0

    .line 353
    move/from16 v4, v16

    .line 355
    if-eqz v7, :cond_20

    .line 357
    move-object/from16 v16, v3

    .line 359
    goto :goto_17

    .line 360
    :cond_20
    move-object/from16 v16, v8

    .line 362
    :goto_17
    if-eqz v9, :cond_21

    .line 364
    sget-object v5, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 366
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 369
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 372
    move-result v5

    .line 373
    move/from16 v17, v5

    .line 375
    :goto_18
    const v5, -0x3f70023c

    .line 378
    goto :goto_19

    .line 379
    :cond_21
    move/from16 v17, v10

    .line 381
    goto :goto_18

    .line 382
    :goto_19
    if-eqz v0, :cond_22

    .line 384
    move/from16 v0, v18

    .line 386
    move/from16 v18, v21

    .line 388
    goto :goto_1a

    .line 389
    :cond_22
    move/from16 v0, v18

    .line 391
    move/from16 v18, p5

    .line 393
    :goto_1a
    if-eqz v4, :cond_23

    .line 395
    const v4, 0x7fffffff

    .line 398
    move/from16 v28, v19

    .line 400
    move/from16 v19, v4

    .line 402
    move/from16 v4, v28

    .line 404
    goto :goto_1b

    .line 405
    :cond_23
    move/from16 v4, v19

    .line 407
    move/from16 v19, p6

    .line 409
    :goto_1b
    if-eqz v0, :cond_24

    .line 411
    move/from16 v0, v20

    .line 413
    move/from16 v20, v21

    .line 415
    goto :goto_1c

    .line 416
    :cond_24
    move/from16 v0, v20

    .line 418
    move/from16 v20, p7

    .line 420
    :goto_1c
    if-eqz v4, :cond_25

    .line 422
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 425
    move-result-object v4

    .line 426
    move-object/from16 v21, v4

    .line 428
    goto :goto_1d

    .line 429
    :cond_25
    move-object/from16 v21, p8

    .line 431
    :goto_1d
    if-eqz v0, :cond_26

    .line 433
    move-object/from16 v22, v3

    .line 435
    goto :goto_1e

    .line 436
    :cond_26
    move-object/from16 v22, p9

    .line 438
    :goto_1e
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 441
    move-result v0

    .line 442
    if-eqz v0, :cond_27

    .line 444
    const/4 v0, -0x1

    .line 445
    const-string v3, "androidx.compose.foundation.text.BasicText (BasicText.kt:359)"

    .line 447
    invoke-static {v5, v2, v0, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 450
    :cond_27
    const v0, 0x7ffffffe

    .line 453
    and-int v25, v2, v0

    .line 455
    const/16 v27, 0x400

    .line 457
    const/16 v23, 0x0

    .line 459
    const/16 v26, 0x0

    .line 461
    move-object/from16 v24, v1

    .line 463
    invoke-static/range {v13 .. v27}, Landroidx/compose/foundation/text/y1;->y(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V

    .line 466
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 469
    move-result v0

    .line 470
    if-eqz v0, :cond_28

    .line 472
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 475
    :cond_28
    move-object v2, v14

    .line 476
    move-object v3, v15

    .line 477
    move-object/from16 v4, v16

    .line 479
    move/from16 v5, v17

    .line 481
    move/from16 v6, v18

    .line 483
    move/from16 v7, v19

    .line 485
    move/from16 v8, v20

    .line 487
    move-object/from16 v9, v21

    .line 489
    move-object/from16 v10, v22

    .line 491
    goto :goto_1f

    .line 492
    :cond_29
    move-object/from16 v24, v1

    .line 494
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->E()V

    .line 497
    move/from16 v7, p6

    .line 499
    move-object/from16 v9, p8

    .line 501
    move-object v2, v4

    .line 502
    move-object v3, v6

    .line 503
    move-object v4, v8

    .line 504
    move v5, v10

    .line 505
    move/from16 v6, p5

    .line 507
    move/from16 v8, p7

    .line 509
    move-object/from16 v10, p9

    .line 511
    :goto_1f
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 514
    move-result-object v13

    .line 515
    if-eqz v13, :cond_2a

    .line 517
    new-instance v0, Landroidx/compose/foundation/text/o1;

    .line 519
    move-object/from16 v1, p0

    .line 521
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/text/o1;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;II)V

    .line 524
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 526
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 529
    :cond_2a
    return-void
.end method
