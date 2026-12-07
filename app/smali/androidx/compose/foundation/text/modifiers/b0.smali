.class public final Landroidx/compose/foundation/text/modifiers/b0;
.super Landroidx/compose/ui/g0$d;
.source "TextAnnotatedStringNode.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/node/k2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/modifiers/b0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextAnnotatedStringNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,595:1\n1#2:596\n27#3,3:597\n31#3:614\n27#4:600\n27#4:601\n54#5:602\n54#5:604\n59#5:606\n59#5:608\n54#5:610\n59#5:612\n54#5:616\n59#5:618\n85#6:603\n85#6:605\n90#6:607\n90#6:609\n85#6:611\n90#6:613\n85#6:617\n90#6:619\n53#6,3:621\n233#7:615\n33#8:620\n635#9:624\n635#9:625\n*S KotlinDebug\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n*L\n424#1:597,3\n424#1:614\n439#1:600\n440#1:601\n451#1:602\n452#1:604\n453#1:606\n454#1:608\n459#1:610\n460#1:612\n535#1:616\n536#1:618\n451#1:603\n452#1:605\n453#1:607\n454#1:609\n459#1:611\n460#1:613\n535#1:617\n536#1:619\n537#1:621,3\n529#1:615\n537#1:620\n559#1:624\n561#1:625\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010!\n\u0002\u0008\u0011\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0090\u0001B\u00d3\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\u0008\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0013\u0012\u0016\u0008\u0002\u0010\u0019\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016\u0012\u001e\u0008\u0002\u0010\u001b\u001a\u0018\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\u0008\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\u0008\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\u0016\u0008\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010\'\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u001f\u00101\u001a\u00020\u00112\u0008\u00100\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u00081\u00102J\u0017\u00103\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u00a2\u0006\u0004\u00083\u0010-J]\u00104\u001a\u00020\u00112\u0006\u0010\u0008\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0008\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\u00084\u00105Ja\u00106\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u00a2\u0006\u0004\u00086\u00107J-\u0010<\u001a\u00020\r2\u0006\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u0011\u00a2\u0006\u0004\u0008<\u0010=J\u000f\u0010>\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008>\u0010/J\u0013\u0010@\u001a\u00020\r*\u00020?H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ%\u0010I\u001a\u00020H2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F\u00a2\u0006\u0004\u0008I\u0010JJ#\u0010K\u001a\u00020H*\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0016\u00a2\u0006\u0004\u0008K\u0010JJ%\u0010P\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013\u00a2\u0006\u0004\u0008P\u0010QJ#\u0010R\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008R\u0010QJ%\u0010T\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013\u00a2\u0006\u0004\u0008T\u0010QJ#\u0010U\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008U\u0010QJ%\u0010V\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013\u00a2\u0006\u0004\u0008V\u0010QJ#\u0010W\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008W\u0010QJ%\u0010X\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013\u00a2\u0006\u0004\u0008X\u0010QJ#\u0010Y\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008Y\u0010QJ\u0015\u0010\\\u001a\u00020\r2\u0006\u0010[\u001a\u00020Z\u00a2\u0006\u0004\u0008\\\u0010]J\u0013\u0010^\u001a\u00020\r*\u00020ZH\u0016\u00a2\u0006\u0004\u0008^\u0010]R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008_\u0010`R\u0016\u0010\u0008\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008a\u0010bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008c\u0010dR$\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008e\u0010fR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008i\u0010jR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008k\u0010hR\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008l\u0010hR$\u0010\u0019\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008m\u0010nR,\u0010\u001b\u001a\u0018\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008o\u0010fR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008p\u0010qR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008r\u0010sR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008t\u0010uR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008v\u0010fR*\u0010|\u001a\u0010\u0012\u0004\u0012\u00020x\u0012\u0004\u0012\u00020\u0013\u0018\u00010w8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008y\u0010z\u0012\u0004\u0008{\u0010/R\u0018\u0010\u007f\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008}\u0010~R-\u0010\u0082\u0001\u001a\u0017\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000c0\u0080\u0001\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0081\u0001\u0010fR+\u0010\u0089\u0001\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0083\u0001\u0010\u0084\u0001\u001a\u0006\u0008\u0085\u0001\u0010\u0086\u0001\"\u0006\u0008\u0087\u0001\u0010\u0088\u0001R\u0017\u0010\u008c\u0001\u001a\u00020(8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u008a\u0001\u0010\u008b\u0001R\u0017\u0010\u008f\u0001\u001a\u00020\u00118VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u008d\u0001\u0010\u008e\u0001\u00a8\u0006\u0091\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/text/modifiers/b0;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/ui/text/f;",
        "text",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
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
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "Lo0/j;",
        "onPlaceholderLayout",
        "Landroidx/compose/foundation/text/modifiers/p;",
        "selectionController",
        "Landroidx/compose/ui/graphics/o2;",
        "overrideColor",
        "Landroidx/compose/foundation/text/m6;",
        "autoSize",
        "Landroidx/compose/foundation/text/modifiers/b0$a;",
        "onShowTranslation",
        "<init>",
        "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/foundation/text/modifiers/h;",
        "uc",
        "(Landroidx/compose/ui/unit/e;)Landroidx/compose/foundation/text/modifiers/h;",
        "updatedText",
        "Dc",
        "(Landroidx/compose/ui/text/f;)Z",
        "wc",
        "()V",
        "color",
        "Gc",
        "(Landroidx/compose/ui/graphics/o2;Landroidx/compose/ui/text/v4;)Z",
        "Ic",
        "Hc",
        "(Landroidx/compose/ui/text/v4;Ljava/util/List;IIZLandroidx/compose/ui/text/font/y$b;ILandroidx/compose/foundation/text/m6;)Z",
        "Fc",
        "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Lkotlin/jvm/functions/Function1;)Z",
        "drawChanged",
        "textChanged",
        "layoutChanged",
        "callbacksChanged",
        "qc",
        "(ZZZZ)V",
        "pc",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "Landroidx/compose/ui/layout/h1;",
        "measureScope",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "zc",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "i",
        "Landroidx/compose/ui/layout/b0;",
        "intrinsicMeasureScope",
        "Landroidx/compose/ui/layout/a0;",
        "height",
        "Cc",
        "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I",
        "Y",
        "width",
        "Bc",
        "q0",
        "yc",
        "b0",
        "xc",
        "j0",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "contentDrawScope",
        "rc",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "S",
        "p",
        "Landroidx/compose/ui/text/f;",
        "q",
        "Landroidx/compose/ui/text/v4;",
        "r",
        "Landroidx/compose/ui/text/font/y$b;",
        "s",
        "Lkotlin/jvm/functions/Function1;",
        "t",
        "I",
        "u",
        "Z",
        "v",
        "w",
        "x",
        "Ljava/util/List;",
        "y",
        "z",
        "Landroidx/compose/foundation/text/modifiers/p;",
        "A",
        "Landroidx/compose/ui/graphics/o2;",
        "B",
        "Landroidx/compose/foundation/text/m6;",
        "C",
        "",
        "Landroidx/compose/ui/layout/a;",
        "D",
        "Ljava/util/Map;",
        "sc",
        "baselineCache",
        "E",
        "Landroidx/compose/foundation/text/modifiers/h;",
        "_layoutCache",
        "",
        "F",
        "semanticsTextLayoutResult",
        "G",
        "Landroidx/compose/foundation/text/modifiers/b0$a;",
        "vc",
        "()Landroidx/compose/foundation/text/modifiers/b0$a;",
        "Ec",
        "(Landroidx/compose/foundation/text/modifiers/b0$a;)V",
        "textSubstitution",
        "tc",
        "()Landroidx/compose/foundation/text/modifiers/h;",
        "layoutCache",
        "Ib",
        "()Z",
        "shouldAutoInvalidate",
        "a",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextAnnotatedStringNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,595:1\n1#2:596\n27#3,3:597\n31#3:614\n27#4:600\n27#4:601\n54#5:602\n54#5:604\n59#5:606\n59#5:608\n54#5:610\n59#5:612\n54#5:616\n59#5:618\n85#6:603\n85#6:605\n90#6:607\n90#6:609\n85#6:611\n90#6:613\n85#6:617\n90#6:619\n53#6,3:621\n233#7:615\n33#8:620\n635#9:624\n635#9:625\n*S KotlinDebug\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n*L\n424#1:597,3\n424#1:614\n439#1:600\n440#1:601\n451#1:602\n452#1:604\n453#1:606\n454#1:608\n459#1:610\n460#1:612\n535#1:616\n536#1:618\n451#1:603\n452#1:605\n453#1:607\n454#1:609\n459#1:611\n460#1:613\n535#1:617\n536#1:619\n537#1:621,3\n529#1:615\n537#1:620\n559#1:624\n561#1:625\n*E\n"
    }
.end annotation


# static fields
.field public static final H:I = 0x8


# instance fields
.field private A:Landroidx/compose/ui/graphics/o2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private B:Landroidx/compose/foundation/text/m6;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private C:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/modifiers/b0$a;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private D:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private E:Landroidx/compose/foundation/text/modifiers/h;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private F:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/m4;",
            ">;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private G:Landroidx/compose/foundation/text/modifiers/b0$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private p:Landroidx/compose/ui/text/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Landroidx/compose/ui/text/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private r:Landroidx/compose/ui/text/font/y$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/m4;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private t:I

.field private u:Z

.field private v:I

.field private w:I

.field private x:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private y:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Lo0/j;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private z:Landroidx/compose/foundation/text/modifiers/p;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "Landroidx/compose/ui/text/font/y$b;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/m4;",
            "Lkotlin/Unit;",
            ">;IZII",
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
            "Landroidx/compose/foundation/text/m6;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/modifiers/b0$a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->p:Landroidx/compose/ui/text/f;

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/b0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 6
    iput-object p4, p0, Landroidx/compose/foundation/text/modifiers/b0;->s:Lkotlin/jvm/functions/Function1;

    .line 7
    iput p5, p0, Landroidx/compose/foundation/text/modifiers/b0;->t:I

    .line 8
    iput-boolean p6, p0, Landroidx/compose/foundation/text/modifiers/b0;->u:Z

    .line 9
    iput p7, p0, Landroidx/compose/foundation/text/modifiers/b0;->v:I

    .line 10
    iput p8, p0, Landroidx/compose/foundation/text/modifiers/b0;->w:I

    .line 11
    iput-object p9, p0, Landroidx/compose/foundation/text/modifiers/b0;->x:Ljava/util/List;

    .line 12
    iput-object p10, p0, Landroidx/compose/foundation/text/modifiers/b0;->y:Lkotlin/jvm/functions/Function1;

    .line 13
    iput-object p11, p0, Landroidx/compose/foundation/text/modifiers/b0;->z:Landroidx/compose/foundation/text/modifiers/p;

    .line 14
    iput-object p12, p0, Landroidx/compose/foundation/text/modifiers/b0;->A:Landroidx/compose/ui/graphics/o2;

    .line 15
    iput-object p13, p0, Landroidx/compose/foundation/text/modifiers/b0;->B:Landroidx/compose/foundation/text/m6;

    .line 16
    iput-object p14, p0, Landroidx/compose/foundation/text/modifiers/b0;->C:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 18

    .prologue
    move/from16 v0, p15

    and-int/lit8 v1, v0, 0x8

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v7, v2

    goto :goto_0

    :cond_0
    move-object/from16 v7, p4

    :goto_0
    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_1

    .line 17
    sget-object v1, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    move-result v1

    move v8, v1

    goto :goto_1

    :cond_1
    move/from16 v8, p5

    :goto_1
    and-int/lit8 v1, v0, 0x20

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    move v9, v3

    goto :goto_2

    :cond_2
    move/from16 v9, p6

    :goto_2
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_3

    const v1, 0x7fffffff

    move v10, v1

    goto :goto_3

    :cond_3
    move/from16 v10, p7

    :goto_3
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_4

    move v11, v3

    goto :goto_4

    :cond_4
    move/from16 v11, p8

    :goto_4
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_5

    move-object v12, v2

    goto :goto_5

    :cond_5
    move-object/from16 v12, p9

    :goto_5
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_6

    move-object v13, v2

    goto :goto_6

    :cond_6
    move-object/from16 v13, p10

    :goto_6
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_7

    move-object v14, v2

    goto :goto_7

    :cond_7
    move-object/from16 v14, p11

    :goto_7
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_8

    move-object v15, v2

    goto :goto_8

    :cond_8
    move-object/from16 v15, p12

    :goto_8
    and-int/lit16 v1, v0, 0x1000

    if-eqz v1, :cond_9

    move-object/from16 v16, v2

    goto :goto_9

    :cond_9
    move-object/from16 v16, p13

    :goto_9
    and-int/lit16 v0, v0, 0x2000

    if-eqz v0, :cond_a

    move-object/from16 v17, v2

    :goto_a
    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    goto :goto_b

    :cond_a
    move-object/from16 v17, p14

    goto :goto_a

    .line 19
    :goto_b
    invoke-direct/range {v3 .. v17}, Landroidx/compose/foundation/text/modifiers/b0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p14}, Landroidx/compose/foundation/text/modifiers/b0;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private static final Ac(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v0, p1

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method private final Dc(Landroidx/compose/ui/text/f;)Z
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/b0$a;->i()Landroidx/compose/ui/text/f;

    .line 8
    move-result-object v2

    .line 9
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 16
    return v3

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/modifiers/b0$a;->m(Landroidx/compose/ui/text/f;)V

    .line 20
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/b0$a;->g()Landroidx/compose/foundation/text/modifiers/h;

    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 28
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/b0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 30
    iget v4, p0, Landroidx/compose/foundation/text/modifiers/b0;->t:I

    .line 32
    iget-boolean v5, p0, Landroidx/compose/foundation/text/modifiers/b0;->u:Z

    .line 34
    iget v6, p0, Landroidx/compose/foundation/text/modifiers/b0;->v:I

    .line 36
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/b0;->w:I

    .line 38
    sget-object v8, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 40
    iget-object v9, p0, Landroidx/compose/foundation/text/modifiers/b0;->B:Landroidx/compose/foundation/text/m6;

    .line 42
    move-object v1, p1

    .line 43
    invoke-virtual/range {v0 .. v9}, Landroidx/compose/foundation/text/modifiers/h;->B(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILjava/util/List;Landroidx/compose/foundation/text/m6;)V

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return v3

    .line 48
    :cond_2
    new-instance v0, Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 50
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/b0;->p:Landroidx/compose/ui/text/f;

    .line 52
    const/16 v5, 0xc

    .line 54
    const/4 v6, 0x0

    .line 55
    const/4 v3, 0x0

    .line 56
    const/4 v4, 0x0

    .line 57
    move-object v2, p1

    .line 58
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/modifiers/b0$a;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/f;ZLandroidx/compose/foundation/text/modifiers/h;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 61
    move-object v11, v0

    .line 62
    new-instance v0, Landroidx/compose/foundation/text/modifiers/h;

    .line 64
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 66
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/b0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 68
    iget v4, p0, Landroidx/compose/foundation/text/modifiers/b0;->t:I

    .line 70
    iget-boolean v5, p0, Landroidx/compose/foundation/text/modifiers/b0;->u:Z

    .line 72
    iget v6, p0, Landroidx/compose/foundation/text/modifiers/b0;->v:I

    .line 74
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/b0;->w:I

    .line 76
    sget-object v8, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 78
    iget-object v9, p0, Landroidx/compose/foundation/text/modifiers/b0;->B:Landroidx/compose/foundation/text/m6;

    .line 80
    const/4 v10, 0x0

    .line 81
    move-object v1, p1

    .line 82
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/text/modifiers/h;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILjava/util/List;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 85
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/b0;->tc()Landroidx/compose/foundation/text/modifiers/h;

    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v1}, Landroidx/compose/foundation/text/modifiers/h;->h()Landroidx/compose/ui/unit/e;

    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/modifiers/h;->w(Landroidx/compose/ui/unit/e;)V

    .line 96
    invoke-virtual {v11, v0}, Landroidx/compose/foundation/text/modifiers/b0$a;->k(Landroidx/compose/foundation/text/modifiers/h;)V

    .line 99
    iput-object v11, p0, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 101
    :goto_0
    const/4 v0, 0x1

    .line 102
    return v0
.end method

.method public static synthetic gc(Landroidx/compose/foundation/text/modifiers/b0;Ljava/util/List;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/modifiers/b0;->lc(Landroidx/compose/foundation/text/modifiers/b0;Ljava/util/List;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic hc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/modifiers/b0;->Ac(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic ic(Landroidx/compose/foundation/text/modifiers/b0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/modifiers/b0;->oc(Landroidx/compose/foundation/text/modifiers/b0;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic jc(Landroidx/compose/foundation/text/modifiers/b0;Landroidx/compose/ui/text/f;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/modifiers/b0;->mc(Landroidx/compose/foundation/text/modifiers/b0;Landroidx/compose/ui/text/f;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic kc(Landroidx/compose/foundation/text/modifiers/b0;Z)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/modifiers/b0;->nc(Landroidx/compose/foundation/text/modifiers/b0;Z)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final lc(Landroidx/compose/foundation/text/modifiers/b0;Ljava/util/List;)Z
    .locals 37

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-direct {v0}, Landroidx/compose/foundation/text/modifiers/b0;->tc()Landroidx/compose/foundation/text/modifiers/h;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroidx/compose/foundation/text/modifiers/h;->l()Landroidx/compose/ui/text/m4;

    .line 10
    move-result-object v2

    .line 11
    if-eqz v2, :cond_1

    .line 13
    new-instance v3, Landroidx/compose/ui/text/l4;

    .line 15
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 22
    move-result-object v4

    .line 23
    iget-object v5, v0, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 25
    iget-object v0, v0, Landroidx/compose/foundation/text/modifiers/b0;->A:Landroidx/compose/ui/graphics/o2;

    .line 27
    if-eqz v0, :cond_0

    .line 29
    invoke-interface {v0}, Landroidx/compose/ui/graphics/o2;->a()J

    .line 32
    move-result-wide v0

    .line 33
    :goto_0
    move-wide v6, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 43
    move-result-wide v0

    .line 44
    goto :goto_0

    .line 45
    :goto_1
    const v35, 0xfffffe

    .line 48
    const/16 v36, 0x0

    .line 50
    const-wide/16 v8, 0x0

    .line 52
    const/4 v10, 0x0

    .line 53
    const/4 v11, 0x0

    .line 54
    const/4 v12, 0x0

    .line 55
    const/4 v13, 0x0

    .line 56
    const/4 v14, 0x0

    .line 57
    const-wide/16 v15, 0x0

    .line 59
    const/16 v17, 0x0

    .line 61
    const/16 v18, 0x0

    .line 63
    const/16 v19, 0x0

    .line 65
    const-wide/16 v20, 0x0

    .line 67
    const/16 v22, 0x0

    .line 69
    const/16 v23, 0x0

    .line 71
    const/16 v24, 0x0

    .line 73
    const/16 v25, 0x0

    .line 75
    const/16 v26, 0x0

    .line 77
    const-wide/16 v27, 0x0

    .line 79
    const/16 v29, 0x0

    .line 81
    const/16 v30, 0x0

    .line 83
    const/16 v31, 0x0

    .line 85
    const/16 v32, 0x0

    .line 87
    const/16 v33, 0x0

    .line 89
    const/16 v34, 0x0

    .line 91
    invoke-static/range {v5 .. v36}, Landroidx/compose/ui/text/v4;->j0(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 94
    move-result-object v5

    .line 95
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->i()Ljava/util/List;

    .line 102
    move-result-object v6

    .line 103
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->g()I

    .line 110
    move-result v7

    .line 111
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->l()Z

    .line 118
    move-result v8

    .line 119
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->h()I

    .line 126
    move-result v9

    .line 127
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->d()Landroidx/compose/ui/unit/e;

    .line 134
    move-result-object v10

    .line 135
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->f()Landroidx/compose/ui/unit/x;

    .line 142
    move-result-object v11

    .line 143
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->e()Landroidx/compose/ui/text/font/y$b;

    .line 150
    move-result-object v12

    .line 151
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->c()J

    .line 158
    move-result-wide v13

    .line 159
    const/4 v15, 0x0

    .line 160
    invoke-direct/range {v3 .. v15}, Landroidx/compose/ui/text/l4;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 163
    const/4 v6, 0x2

    .line 164
    const/4 v7, 0x0

    .line 165
    const-wide/16 v4, 0x0

    .line 167
    invoke-static/range {v2 .. v7}, Landroidx/compose/ui/text/m4;->b(Landroidx/compose/ui/text/m4;Landroidx/compose/ui/text/l4;JILjava/lang/Object;)Landroidx/compose/ui/text/m4;

    .line 170
    move-result-object v0

    .line 171
    move-object/from16 v1, p1

    .line 173
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 176
    goto :goto_2

    .line 177
    :cond_1
    const/4 v0, 0x0

    .line 178
    :goto_2
    if-eqz v0, :cond_2

    .line 180
    const/4 v0, 0x1

    .line 181
    return v0

    .line 182
    :cond_2
    const/4 v0, 0x0

    .line 183
    return v0
.end method

.method private static final mc(Landroidx/compose/foundation/text/modifiers/b0;Landroidx/compose/ui/text/f;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/b0;->Dc(Landroidx/compose/ui/text/f;)Z

    .line 4
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/b0;->wc()V

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0
.end method

.method private static final nc(Landroidx/compose/foundation/text/modifiers/b0;Z)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/b0;->C:Lkotlin/jvm/functions/Function1;

    .line 9
    if-eqz v1, :cond_1

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 19
    if-eqz v0, :cond_2

    .line 21
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/modifiers/b0$a;->l(Z)V

    .line 24
    :cond_2
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/b0;->wc()V

    .line 27
    const/4 p0, 0x1

    .line 28
    return p0
.end method

.method private static final oc(Landroidx/compose/foundation/text/modifiers/b0;)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 4
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/b0;->wc()V

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0
.end method

.method private static synthetic sc()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final tc()Landroidx/compose/foundation/text/modifiers/h;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->E:Landroidx/compose/foundation/text/modifiers/h;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v1, Landroidx/compose/foundation/text/modifiers/h;

    .line 7
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/b0;->p:Landroidx/compose/ui/text/f;

    .line 9
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 11
    iget-object v4, p0, Landroidx/compose/foundation/text/modifiers/b0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 13
    iget v5, p0, Landroidx/compose/foundation/text/modifiers/b0;->t:I

    .line 15
    iget-boolean v6, p0, Landroidx/compose/foundation/text/modifiers/b0;->u:Z

    .line 17
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/b0;->v:I

    .line 19
    iget v8, p0, Landroidx/compose/foundation/text/modifiers/b0;->w:I

    .line 21
    iget-object v9, p0, Landroidx/compose/foundation/text/modifiers/b0;->x:Ljava/util/List;

    .line 23
    iget-object v10, p0, Landroidx/compose/foundation/text/modifiers/b0;->B:Landroidx/compose/foundation/text/m6;

    .line 25
    const/4 v11, 0x0

    .line 26
    invoke-direct/range {v1 .. v11}, Landroidx/compose/foundation/text/modifiers/h;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILjava/util/List;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 29
    iput-object v1, p0, Landroidx/compose/foundation/text/modifiers/b0;->E:Landroidx/compose/foundation/text/modifiers/h;

    .line 31
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->E:Landroidx/compose/foundation/text/modifiers/h;

    .line 33
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 36
    return-object v0
.end method

.method private final uc(Landroidx/compose/ui/unit/e;)Landroidx/compose/foundation/text/modifiers/h;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/b0$a;->j()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/b0$a;->g()Landroidx/compose/foundation/text/modifiers/h;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/modifiers/h;->w(Landroidx/compose/ui/unit/e;)V

    .line 20
    return-object v0

    .line 21
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/b0;->tc()Landroidx/compose/foundation/text/modifiers/h;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/modifiers/h;->w(Landroidx/compose/ui/unit/e;)V

    .line 28
    return-object v0
.end method

.method private final wc()V
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->i1()V

    .line 8
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->f1()V

    .line 15
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 18
    return-void
.end method


# virtual methods
.method public final Bc(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/text/modifiers/b0;->q0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final Cc(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/text/modifiers/b0;->Y(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final Ec(Landroidx/compose/foundation/text/modifiers/b0$a;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/modifiers/b0$a;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 3
    return-void
.end method

.method public final Fc(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Lkotlin/jvm/functions/Function1;)Z
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/modifiers/p;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/m4;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Lo0/j;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/text/modifiers/p;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/modifiers/b0$a;",
            "Lkotlin/Unit;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->s:Lkotlin/jvm/functions/Function1;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, p1, :cond_0

    .line 6
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->s:Lkotlin/jvm/functions/Function1;

    .line 8
    move p1, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->y:Lkotlin/jvm/functions/Function1;

    .line 13
    if-eq v0, p2, :cond_1

    .line 15
    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/b0;->y:Lkotlin/jvm/functions/Function1;

    .line 17
    move p1, v1

    .line 18
    :cond_1
    iget-object p2, p0, Landroidx/compose/foundation/text/modifiers/b0;->z:Landroidx/compose/foundation/text/modifiers/p;

    .line 20
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    move-result p2

    .line 24
    if-nez p2, :cond_2

    .line 26
    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/b0;->z:Landroidx/compose/foundation/text/modifiers/p;

    .line 28
    move p1, v1

    .line 29
    :cond_2
    iget-object p2, p0, Landroidx/compose/foundation/text/modifiers/b0;->C:Lkotlin/jvm/functions/Function1;

    .line 31
    if-eq p2, p4, :cond_3

    .line 33
    iput-object p4, p0, Landroidx/compose/foundation/text/modifiers/b0;->C:Lkotlin/jvm/functions/Function1;

    .line 35
    return v1

    .line 36
    :cond_3
    return p1
.end method

.method public final Gc(Landroidx/compose/ui/graphics/o2;Landroidx/compose/ui/text/v4;)Z
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/o2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->A:Landroidx/compose/ui/graphics/o2;

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->A:Landroidx/compose/ui/graphics/o2;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-object p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 13
    invoke-virtual {p2, p1}, Landroidx/compose/ui/text/v4;->Z(Landroidx/compose/ui/text/v4;)Z

    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return p1

    .line 22
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 23
    return p1
.end method

.method public final Hc(Landroidx/compose/ui/text/v4;Ljava/util/List;IIZLandroidx/compose/ui/text/font/y$b;ILandroidx/compose/foundation/text/m6;)Z
    .locals 2
    .param p1    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/m6;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/v4;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;IIZ",
            "Landroidx/compose/ui/text/font/y$b;",
            "I",
            "Landroidx/compose/foundation/text/m6;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/v4;->a0(Landroidx/compose/ui/text/v4;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    xor-int/2addr v0, v1

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 11
    iget-object p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->x:Ljava/util/List;

    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 19
    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/b0;->x:Ljava/util/List;

    .line 21
    move v0, v1

    .line 22
    :cond_0
    iget p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->w:I

    .line 24
    if-eq p1, p3, :cond_1

    .line 26
    iput p3, p0, Landroidx/compose/foundation/text/modifiers/b0;->w:I

    .line 28
    move v0, v1

    .line 29
    :cond_1
    iget p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->v:I

    .line 31
    if-eq p1, p4, :cond_2

    .line 33
    iput p4, p0, Landroidx/compose/foundation/text/modifiers/b0;->v:I

    .line 35
    move v0, v1

    .line 36
    :cond_2
    iget-boolean p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->u:Z

    .line 38
    if-eq p1, p5, :cond_3

    .line 40
    iput-boolean p5, p0, Landroidx/compose/foundation/text/modifiers/b0;->u:Z

    .line 42
    move v0, v1

    .line 43
    :cond_3
    iget-object p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 45
    invoke-static {p1, p6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_4

    .line 51
    iput-object p6, p0, Landroidx/compose/foundation/text/modifiers/b0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 53
    move v0, v1

    .line 54
    :cond_4
    iget p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->t:I

    .line 56
    if-ne p1, p7, :cond_5

    .line 58
    goto :goto_0

    .line 59
    :cond_5
    iput p7, p0, Landroidx/compose/foundation/text/modifiers/b0;->t:I

    .line 61
    move v0, v1

    .line 62
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->B:Landroidx/compose/foundation/text/m6;

    .line 64
    invoke-static {p1, p8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_6

    .line 70
    iput-object p8, p0, Landroidx/compose/foundation/text/modifiers/b0;->B:Landroidx/compose/foundation/text/m6;

    .line 72
    return v1

    .line 73
    :cond_6
    return v0
.end method

.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final Ic(Landroidx/compose/ui/text/f;)Z
    .locals 2
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->p:Landroidx/compose/ui/text/f;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/b0;->p:Landroidx/compose/ui/text/f;

    .line 17
    invoke-virtual {v1, p1}, Landroidx/compose/ui/text/f;->p(Landroidx/compose/ui/text/f;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v0, :cond_1

    .line 23
    if-nez v1, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x0

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 29
    :goto_1
    if-eqz v1, :cond_2

    .line 31
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->p:Landroidx/compose/ui/text/f;

    .line 33
    :cond_2
    if-nez v0, :cond_3

    .line 35
    const/4 p1, 0x0

    .line 36
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 38
    :cond_3
    return v1
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 18
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto/16 :goto_8

    .line 11
    :cond_0
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->z:Landroidx/compose/foundation/text/modifiers/p;

    .line 13
    move-object/from16 v2, p1

    .line 15
    if-eqz v0, :cond_1

    .line 17
    invoke-virtual {v0, v2}, Landroidx/compose/foundation/text/modifiers/p;->d(Landroidx/compose/ui/graphics/drawscope/f;)V

    .line 20
    :cond_1
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 27
    move-result-object v4

    .line 28
    invoke-direct/range {p0 .. p1}, Landroidx/compose/foundation/text/modifiers/b0;->uc(Landroidx/compose/ui/unit/e;)Landroidx/compose/foundation/text/modifiers/h;

    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/h;->m()Landroidx/compose/ui/text/m4;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->i()Z

    .line 43
    move-result v5

    .line 44
    const/4 v13, 0x1

    .line 45
    const/4 v14, 0x0

    .line 46
    if-eqz v5, :cond_3

    .line 48
    iget v5, v1, Landroidx/compose/foundation/text/modifiers/b0;->t:I

    .line 50
    sget-object v6, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 52
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Landroidx/compose/ui/text/style/z;->e()I

    .line 58
    move-result v6

    .line 59
    if-ne v5, v6, :cond_2

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move v15, v13

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    :goto_0
    move v15, v14

    .line 65
    :goto_1
    if-eqz v15, :cond_4

    .line 67
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->C()J

    .line 70
    move-result-wide v5

    .line 71
    const/16 v7, 0x20

    .line 73
    shr-long/2addr v5, v7

    .line 74
    long-to-int v5, v5

    .line 75
    int-to-float v5, v5

    .line 76
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->C()J

    .line 79
    move-result-wide v8

    .line 80
    const-wide v10, 0xffffffffL

    .line 85
    and-long/2addr v8, v10

    .line 86
    long-to-int v0, v8

    .line 87
    int-to-float v0, v0

    .line 88
    sget-object v6, Lo0/g;->b:Lo0/g$a;

    .line 90
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    invoke-static {}, Lo0/g;->c()J

    .line 96
    move-result-wide v8

    .line 97
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 100
    move-result v5

    .line 101
    int-to-long v5, v5

    .line 102
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 105
    move-result v0

    .line 106
    move-wide/from16 v16, v10

    .line 108
    int-to-long v10, v0

    .line 109
    shl-long/2addr v5, v7

    .line 110
    and-long v10, v10, v16

    .line 112
    or-long/2addr v5, v10

    .line 113
    invoke-static {v8, v9, v5, v6}, Lo0/k;->c(JJ)Lo0/j;

    .line 116
    move-result-object v0

    .line 117
    invoke-interface {v4}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 120
    const/4 v5, 0x2

    .line 121
    const/4 v6, 0x0

    .line 122
    invoke-static {v4, v0, v14, v5, v6}, Landroidx/compose/ui/graphics/z1;->f(Landroidx/compose/ui/graphics/z1;Lo0/j;IILjava/lang/Object;)V

    .line 125
    :cond_4
    :try_start_0
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 127
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->S()Landroidx/compose/ui/text/style/n;

    .line 130
    move-result-object v0

    .line 131
    if-nez v0, :cond_5

    .line 133
    sget-object v0, Landroidx/compose/ui/text/style/n;->b:Landroidx/compose/ui/text/style/n$a;

    .line 135
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    invoke-static {}, Landroidx/compose/ui/text/style/n;->b()Landroidx/compose/ui/text/style/n;

    .line 141
    move-result-object v0

    .line 142
    :cond_5
    move-object v8, v0

    .line 143
    goto :goto_2

    .line 144
    :catchall_0
    move-exception v0

    .line 145
    goto/16 :goto_a

    .line 147
    :goto_2
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 149
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->N()Landroidx/compose/ui/graphics/h5;

    .line 152
    move-result-object v0

    .line 153
    if-nez v0, :cond_6

    .line 155
    sget-object v0, Landroidx/compose/ui/graphics/h5;->d:Landroidx/compose/ui/graphics/h5$a;

    .line 157
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    invoke-static {}, Landroidx/compose/ui/graphics/h5;->a()Landroidx/compose/ui/graphics/h5;

    .line 163
    move-result-object v0

    .line 164
    :cond_6
    move-object v7, v0

    .line 165
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 167
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->u()Landroidx/compose/ui/graphics/drawscope/i;

    .line 170
    move-result-object v0

    .line 171
    if-nez v0, :cond_7

    .line 173
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 175
    :cond_7
    move-object v9, v0

    .line 176
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 178
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->s()Landroidx/compose/ui/graphics/x1;

    .line 181
    move-result-object v5

    .line 182
    if-eqz v5, :cond_8

    .line 184
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 186
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->p()F

    .line 189
    move-result v6

    .line 190
    const/4 v12, 0x0

    .line 191
    const/4 v10, 0x0

    .line 192
    const/16 v11, 0x40

    .line 194
    invoke-static/range {v3 .. v12}, Landroidx/compose/ui/text/g0;->T(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V

    .line 197
    goto :goto_5

    .line 198
    :cond_8
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->A:Landroidx/compose/ui/graphics/o2;

    .line 200
    if-eqz v0, :cond_9

    .line 202
    invoke-interface {v0}, Landroidx/compose/ui/graphics/o2;->a()J

    .line 205
    move-result-wide v5

    .line 206
    goto :goto_3

    .line 207
    :cond_9
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 209
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 215
    move-result-wide v5

    .line 216
    :goto_3
    const-wide/16 v10, 0x10

    .line 218
    cmp-long v0, v5, v10

    .line 220
    if-eqz v0, :cond_a

    .line 222
    goto :goto_4

    .line 223
    :cond_a
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 225
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->t()J

    .line 228
    move-result-wide v5

    .line 229
    cmp-long v0, v5, v10

    .line 231
    if-eqz v0, :cond_b

    .line 233
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 235
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->t()J

    .line 238
    move-result-wide v5

    .line 239
    goto :goto_4

    .line 240
    :cond_b
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 242
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 248
    move-result-wide v5

    .line 249
    :goto_4
    const/4 v12, 0x0

    .line 250
    const/4 v10, 0x0

    .line 251
    const/16 v11, 0x20

    .line 253
    invoke-static/range {v3 .. v12}, Landroidx/compose/ui/text/g0;->P(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 256
    :goto_5
    if-eqz v15, :cond_c

    .line 258
    invoke-interface {v4}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 261
    :cond_c
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 263
    if-eqz v0, :cond_d

    .line 265
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/b0$a;->j()Z

    .line 268
    move-result v0

    .line 269
    if-ne v0, v13, :cond_d

    .line 271
    move v0, v14

    .line 272
    goto :goto_6

    .line 273
    :cond_d
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->p:Landroidx/compose/ui/text/f;

    .line 275
    invoke-static {v0}, Landroidx/compose/foundation/text/modifiers/c0;->a(Landroidx/compose/ui/text/f;)Z

    .line 278
    move-result v0

    .line 279
    :goto_6
    if-nez v0, :cond_11

    .line 281
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/b0;->x:Ljava/util/List;

    .line 283
    check-cast v0, Ljava/util/Collection;

    .line 285
    if-eqz v0, :cond_f

    .line 287
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 290
    move-result v0

    .line 291
    if-eqz v0, :cond_e

    .line 293
    goto :goto_7

    .line 294
    :cond_e
    move v13, v14

    .line 295
    :cond_f
    :goto_7
    if-nez v13, :cond_10

    .line 297
    goto :goto_9

    .line 298
    :cond_10
    :goto_8
    return-void

    .line 299
    :cond_11
    :goto_9
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 302
    return-void

    .line 303
    :goto_a
    if-eqz v15, :cond_12

    .line 305
    invoke-interface {v4}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 308
    :cond_12
    throw v0
.end method

.method public Y(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/b0;->uc(Landroidx/compose/ui/unit/e;)Landroidx/compose/foundation/text/modifiers/h;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/text/modifiers/h;->t(Landroidx/compose/ui/unit/x;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public b0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/b0;->uc(Landroidx/compose/ui/unit/e;)Landroidx/compose/foundation/text/modifiers/h;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/text/modifiers/h;->s(Landroidx/compose/ui/unit/x;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 9
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "TextAnnotatedStringNode:measure"

    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    :try_start_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/b0;->uc(Landroidx/compose/ui/unit/e;)Landroidx/compose/foundation/text/modifiers/h;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, p3, p4, v1}, Landroidx/compose/foundation/text/modifiers/h;->p(JLandroidx/compose/ui/unit/x;)Z

    .line 17
    move-result p3

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/h;->m()Landroidx/compose/ui/text/m4;

    .line 21
    move-result-object p4

    .line 22
    invoke-virtual {p4}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroidx/compose/ui/text/g0;->m()Landroidx/compose/ui/text/j0;

    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/text/j0;->a()Z

    .line 33
    if-eqz p3, :cond_3

    .line 35
    const/4 p3, 0x2

    .line 36
    invoke-static {p0, p3}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->f7()V

    .line 43
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->s:Lkotlin/jvm/functions/Function1;

    .line 45
    if-eqz v0, :cond_0

    .line 47
    invoke-interface {v0, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto/16 :goto_1

    .line 54
    :cond_0
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->z:Landroidx/compose/foundation/text/modifiers/p;

    .line 56
    if-eqz v0, :cond_1

    .line 58
    invoke-virtual {v0, p4}, Landroidx/compose/foundation/text/modifiers/p;->k(Landroidx/compose/ui/text/m4;)V

    .line 61
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->D:Ljava/util/Map;

    .line 63
    if-nez v0, :cond_2

    .line 65
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 67
    invoke-direct {v0, p3}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 70
    :cond_2
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 73
    move-result-object p3

    .line 74
    invoke-virtual {p4}, Landroidx/compose/ui/text/m4;->h()F

    .line 77
    move-result v1

    .line 78
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 81
    move-result v1

    .line 82
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    move-result-object v1

    .line 86
    invoke-interface {v0, p3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 92
    move-result-object p3

    .line 93
    invoke-virtual {p4}, Landroidx/compose/ui/text/m4;->k()F

    .line 96
    move-result v1

    .line 97
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 100
    move-result v1

    .line 101
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    move-result-object v1

    .line 105
    invoke-interface {v0, p3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->D:Ljava/util/Map;

    .line 110
    :cond_3
    iget-object p3, p0, Landroidx/compose/foundation/text/modifiers/b0;->y:Lkotlin/jvm/functions/Function1;

    .line 112
    if-eqz p3, :cond_4

    .line 114
    invoke-virtual {p4}, Landroidx/compose/ui/text/m4;->B()Ljava/util/List;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    :cond_4
    sget-object p3, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 123
    invoke-virtual {p4}, Landroidx/compose/ui/text/m4;->C()J

    .line 126
    move-result-wide v0

    .line 127
    const/16 v2, 0x20

    .line 129
    shr-long/2addr v0, v2

    .line 130
    long-to-int v0, v0

    .line 131
    invoke-virtual {p4}, Landroidx/compose/ui/text/m4;->C()J

    .line 134
    move-result-wide v3

    .line 135
    shr-long/2addr v3, v2

    .line 136
    long-to-int v1, v3

    .line 137
    invoke-virtual {p4}, Landroidx/compose/ui/text/m4;->C()J

    .line 140
    move-result-wide v3

    .line 141
    const-wide v5, 0xffffffffL

    .line 146
    and-long/2addr v3, v5

    .line 147
    long-to-int v3, v3

    .line 148
    invoke-virtual {p4}, Landroidx/compose/ui/text/m4;->C()J

    .line 151
    move-result-wide v7

    .line 152
    and-long/2addr v7, v5

    .line 153
    long-to-int v4, v7

    .line 154
    invoke-virtual {p3, v0, v1, v3, v4}, Landroidx/compose/ui/unit/c$a;->b(IIII)J

    .line 157
    move-result-wide v0

    .line 158
    invoke-interface {p2, v0, v1}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 161
    move-result-object p2

    .line 162
    invoke-virtual {p4}, Landroidx/compose/ui/text/m4;->C()J

    .line 165
    move-result-wide v0

    .line 166
    shr-long/2addr v0, v2

    .line 167
    long-to-int p3, v0

    .line 168
    invoke-virtual {p4}, Landroidx/compose/ui/text/m4;->C()J

    .line 171
    move-result-wide v0

    .line 172
    and-long/2addr v0, v5

    .line 173
    long-to-int p4, v0

    .line 174
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->D:Ljava/util/Map;

    .line 176
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 179
    new-instance v1, Landroidx/compose/foundation/text/modifiers/w;

    .line 181
    invoke-direct {v1, p2}, Landroidx/compose/foundation/text/modifiers/w;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 184
    invoke-interface {p1, p3, p4, v0, v1}, Landroidx/compose/ui/layout/h1;->k9(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;

    .line 187
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 188
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 191
    return-object p1

    .line 192
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 195
    throw p1
.end method

.method public j0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/b0;->uc(Landroidx/compose/ui/unit/e;)Landroidx/compose/foundation/text/modifiers/h;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p3, p1}, Landroidx/compose/foundation/text/modifiers/h;->n(ILandroidx/compose/ui/unit/x;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final pc()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 4
    return-void
.end method

.method public q0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/modifiers/b0;->uc(Landroidx/compose/ui/unit/e;)Landroidx/compose/foundation/text/modifiers/h;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p3, p1}, Landroidx/compose/foundation/text/modifiers/h;->n(ILandroidx/compose/ui/unit/x;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final qc(ZZZZ)V
    .locals 10

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    if-nez p3, :cond_0

    .line 5
    if-eqz p4, :cond_1

    .line 7
    :cond_0
    invoke-direct {p0}, Landroidx/compose/foundation/text/modifiers/b0;->tc()Landroidx/compose/foundation/text/modifiers/h;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/b0;->p:Landroidx/compose/ui/text/f;

    .line 13
    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/b0;->q:Landroidx/compose/ui/text/v4;

    .line 15
    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/b0;->r:Landroidx/compose/ui/text/font/y$b;

    .line 17
    iget v4, p0, Landroidx/compose/foundation/text/modifiers/b0;->t:I

    .line 19
    iget-boolean v5, p0, Landroidx/compose/foundation/text/modifiers/b0;->u:Z

    .line 21
    iget v6, p0, Landroidx/compose/foundation/text/modifiers/b0;->v:I

    .line 23
    iget v7, p0, Landroidx/compose/foundation/text/modifiers/b0;->w:I

    .line 25
    iget-object v8, p0, Landroidx/compose/foundation/text/modifiers/b0;->x:Ljava/util/List;

    .line 27
    iget-object v9, p0, Landroidx/compose/foundation/text/modifiers/b0;->B:Landroidx/compose/foundation/text/m6;

    .line 29
    invoke-virtual/range {v0 .. v9}, Landroidx/compose/foundation/text/modifiers/h;->B(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILjava/util/List;Landroidx/compose/foundation/text/m6;)V

    .line 32
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_2

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    if-nez p2, :cond_3

    .line 41
    if-eqz p1, :cond_4

    .line 43
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->F:Lkotlin/jvm/functions/Function1;

    .line 45
    if-eqz v0, :cond_4

    .line 47
    :cond_3
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->i1()V

    .line 54
    :cond_4
    if-nez p2, :cond_5

    .line 56
    if-nez p3, :cond_5

    .line 58
    if-eqz p4, :cond_6

    .line 60
    :cond_5
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->f1()V

    .line 67
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 70
    :cond_6
    if-eqz p1, :cond_7

    .line 72
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 75
    :cond_7
    :goto_0
    return-void
.end method

.method public final rc(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/modifiers/b0;->S(Landroidx/compose/ui/graphics/drawscope/c;)V

    .line 4
    return-void
.end method

.method public final vc()Landroidx/compose/foundation/text/modifiers/b0$a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 3
    return-object v0
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->F:Lkotlin/jvm/functions/Function1;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/text/modifiers/x;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/modifiers/x;-><init>(Landroidx/compose/foundation/text/modifiers/b0;)V

    .line 10
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/b0;->F:Lkotlin/jvm/functions/Function1;

    .line 12
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/b0;->p:Landroidx/compose/ui/text/f;

    .line 14
    invoke-static {p1, v1}, Landroidx/compose/ui/semantics/h0;->d2(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)V

    .line 17
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/b0;->G:Landroidx/compose/foundation/text/modifiers/b0$a;

    .line 19
    if-eqz v1, :cond_1

    .line 21
    invoke-virtual {v1}, Landroidx/compose/foundation/text/modifiers/b0$a;->i()Landroidx/compose/ui/text/f;

    .line 24
    move-result-object v2

    .line 25
    invoke-static {p1, v2}, Landroidx/compose/ui/semantics/h0;->i2(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)V

    .line 28
    invoke-virtual {v1}, Landroidx/compose/foundation/text/modifiers/b0$a;->j()Z

    .line 31
    move-result v1

    .line 32
    invoke-static {p1, v1}, Landroidx/compose/ui/semantics/h0;->a2(Landroidx/compose/ui/semantics/k0;Z)V

    .line 35
    :cond_1
    new-instance v1, Landroidx/compose/foundation/text/modifiers/y;

    .line 37
    invoke-direct {v1, p0}, Landroidx/compose/foundation/text/modifiers/y;-><init>(Landroidx/compose/foundation/text/modifiers/b0;)V

    .line 40
    const/4 v2, 0x0

    .line 41
    const/4 v3, 0x1

    .line 42
    invoke-static {p1, v2, v1, v3, v2}, Landroidx/compose/ui/semantics/h0;->k2(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 45
    new-instance v1, Landroidx/compose/foundation/text/modifiers/z;

    .line 47
    invoke-direct {v1, p0}, Landroidx/compose/foundation/text/modifiers/z;-><init>(Landroidx/compose/foundation/text/modifiers/b0;)V

    .line 50
    invoke-static {p1, v2, v1, v3, v2}, Landroidx/compose/ui/semantics/h0;->q2(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 53
    new-instance v1, Landroidx/compose/foundation/text/modifiers/a0;

    .line 55
    invoke-direct {v1, p0}, Landroidx/compose/foundation/text/modifiers/a0;-><init>(Landroidx/compose/foundation/text/modifiers/b0;)V

    .line 58
    invoke-static {p1, v2, v1, v3, v2}, Landroidx/compose/ui/semantics/h0;->f(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 61
    invoke-static {p1, v2, v0, v3, v2}, Landroidx/compose/ui/semantics/h0;->r0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 64
    return-void
.end method

.method public final xc(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/text/modifiers/b0;->j0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final yc(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/text/modifiers/b0;->b0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final zc(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/modifiers/b0;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
