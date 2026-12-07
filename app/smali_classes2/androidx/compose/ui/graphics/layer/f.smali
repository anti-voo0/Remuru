.class public final Landroidx/compose/ui/graphics/layer/f;
.super Ljava/lang/Object;
.source "GraphicsLayerV23.android.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/layer/d;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x17
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/layer/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nGraphicsLayerV23.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerV23.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV23\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,426:1\n1#2:427\n278#3:428\n54#4:429\n59#4:431\n54#4:439\n59#4:441\n54#4:443\n59#4:445\n54#4:447\n59#4:449\n85#5:430\n90#5:432\n60#5:434\n70#5:437\n85#5:440\n90#5:442\n85#5:444\n90#5:446\n85#5:448\n90#5:450\n65#6:433\n69#6:436\n23#7:435\n23#7:438\n45#8,3:451\n48#8,2:480\n305#9,26:454\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerV23.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV23\n*L\n181#1:428\n183#1:429\n184#1:431\n295#1:439\n295#1:441\n298#1:443\n299#1:445\n325#1:447\n326#1:449\n183#1:430\n184#1:432\n187#1:434\n188#1:437\n295#1:440\n295#1:442\n298#1:444\n299#1:446\n325#1:448\n326#1:450\n187#1:433\n188#1:436\n187#1:435\n188#1:438\n329#1:451,3\n329#1:480,2\n330#1:454,26\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u0000 #2\u00020\u0001:\u0002\u0099\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\'\u0010#\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008#\u0010$J!\u0010(\u001a\u00020\u00112\u0008\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\'\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008(\u0010)J@\u00104\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001100\u00a2\u0006\u0002\u00082H\u0016\u00a2\u0006\u0004\u00084\u00105J\u0017\u00108\u001a\u00020\u00112\u0006\u00107\u001a\u000206H\u0016\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010;\u001a\u00020:H\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010=\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008=\u0010\u0018J\u000f\u0010>\u001a\u00020\u0011H\u0000\u00a2\u0006\u0004\u0008>\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008?\u0010@\u001a\u0004\u0008A\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008=\u0010CR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010@R\u0018\u0010K\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008I\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0016\u0010Q\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\u0016\u0010\'\u001a\u00020!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010@R*\u0010\u0010\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020\u000f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010T\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010\u0013R*\u0010Z\u001a\u00020X2\u0006\u0010R\u001a\u00020X8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008Y\u0010T\u001a\u0004\u0008L\u0010V\"\u0004\u0008H\u0010\u0013R.\u0010`\u001a\u0004\u0018\u00010[2\u0008\u0010R\u001a\u0004\u0018\u00010[8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\\\u0010]\u001a\u0004\u0008I\u0010^\"\u0004\u0008S\u0010_R*\u0010h\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010c\u001a\u0004\u0008d\u0010e\"\u0004\u0008f\u0010gR\u0016\u0010i\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010PR*\u0010n\u001a\u00020j2\u0006\u0010R\u001a\u00020j8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008k\u0010@\u001a\u0004\u0008@\u0010B\"\u0004\u0008l\u0010mR*\u0010r\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008o\u0010c\u001a\u0004\u0008p\u0010e\"\u0004\u0008q\u0010gR*\u0010u\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008s\u0010c\u001a\u0004\u0008T\u0010e\"\u0004\u0008t\u0010gR*\u0010x\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008v\u0010c\u001a\u0004\u0008w\u0010e\"\u0004\u0008c\u0010gR*\u0010{\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008y\u0010c\u001a\u0004\u0008z\u0010e\"\u0004\u0008b\u0010gR*\u0010~\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008z\u0010c\u001a\u0004\u0008|\u0010e\"\u0004\u0008}\u0010gR-\u0010\u0082\u0001\u001a\u00020\u007f2\u0006\u0010R\u001a\u00020\u007f8\u0016@VX\u0096\u000e\u00a2\u0006\u0014\n\u0004\u0008w\u0010@\u001a\u0005\u0008\u0080\u0001\u0010B\"\u0005\u0008\u0081\u0001\u0010mR-\u0010\u0085\u0001\u001a\u00020\u007f2\u0006\u0010R\u001a\u00020\u007f8\u0016@VX\u0096\u000e\u00a2\u0006\u0014\n\u0004\u00088\u0010@\u001a\u0005\u0008\u0083\u0001\u0010B\"\u0005\u0008\u0084\u0001\u0010mR,\u0010\u0087\u0001\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e\u00a2\u0006\u0013\n\u0004\u0008\u001f\u0010c\u001a\u0005\u0008\u0086\u0001\u0010e\"\u0004\u0008s\u0010gR+\u0010\u0088\u0001\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008 \u0010c\u001a\u0004\u0008\u001f\u0010e\"\u0004\u0008v\u0010gR+\u0010\u0089\u0001\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00084\u0010c\u001a\u0004\u0008 \u0010e\"\u0004\u0008y\u0010gR+\u0010\u008a\u0001\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008q\u0010c\u001a\u0004\u0008k\u0010e\"\u0004\u0008o\u0010gR.\u0010\u008e\u0001\u001a\u00020\u00142\u0006\u0010R\u001a\u00020\u00148\u0016@VX\u0096\u000e\u00a2\u0006\u0015\n\u0005\u0008\u008b\u0001\u0010P\u001a\u0004\u0008D\u0010\u0016\"\u0006\u0008\u008c\u0001\u0010\u008d\u0001R\u0017\u0010\u008f\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008p\u0010PR\u0017\u0010\u0090\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008t\u0010PR+\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0017\n\u0006\u0008\u0086\u0001\u0010\u0092\u0001\u001a\u0005\u0008\\\u0010\u0093\u0001\"\u0006\u0008\u008b\u0001\u0010\u0094\u0001R%\u0010\u0097\u0001\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0014\n\u0004\u0008c\u0010P\u001a\u0004\u0008O\u0010\u0016\"\u0006\u0008\u0096\u0001\u0010\u008d\u0001R\u001b\u0010\u0098\u0001\u001a\u00020\u00048\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008U\u0010@\u001a\u0004\u0008F\u0010BR\u0016\u0010\u009a\u0001\u001a\u00020\u00148VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u0099\u0001\u0010\u0016\u00a8\u0006\u009b\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/layer/f;",
        "Landroidx/compose/ui/graphics/layer/d;",
        "Landroid/view/View;",
        "ownerView",
        "",
        "ownerId",
        "Landroidx/compose/ui/graphics/a2;",
        "canvasHolder",
        "Landroidx/compose/ui/graphics/drawscope/a;",
        "canvasDrawScope",
        "<init>",
        "(Landroid/view/View;JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V",
        "Landroid/graphics/Paint;",
        "V",
        "()Landroid/graphics/Paint;",
        "Landroidx/compose/ui/graphics/layer/b;",
        "compositingStrategy",
        "",
        "S",
        "(I)V",
        "",
        "W",
        "()Z",
        "X",
        "()V",
        "R",
        "Landroid/view/RenderNode;",
        "renderNode",
        "Y",
        "(Landroid/view/RenderNode;)V",
        "",
        "x",
        "y",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "H",
        "(IIJ)V",
        "Landroid/graphics/Outline;",
        "outline",
        "outlineSize",
        "o",
        "(Landroid/graphics/Outline;J)V",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/graphics/layer/c;",
        "layer",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "z",
        "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/graphics/z1;",
        "canvas",
        "w",
        "(Landroidx/compose/ui/graphics/z1;)V",
        "Landroid/graphics/Matrix;",
        "j",
        "()Landroid/graphics/Matrix;",
        "c",
        "T",
        "b",
        "J",
        "L",
        "()J",
        "Landroidx/compose/ui/graphics/a2;",
        "d",
        "Landroidx/compose/ui/graphics/drawscope/a;",
        "e",
        "Landroid/view/RenderNode;",
        "f",
        "g",
        "Landroid/graphics/Paint;",
        "layerPaint",
        "h",
        "Landroid/graphics/Matrix;",
        "matrix",
        "i",
        "Z",
        "outlineIsProvided",
        "value",
        "k",
        "I",
        "G",
        "()I",
        "O",
        "Landroidx/compose/ui/graphics/n1;",
        "l",
        "blendMode",
        "Landroidx/compose/ui/graphics/i2;",
        "m",
        "Landroidx/compose/ui/graphics/i2;",
        "()Landroidx/compose/ui/graphics/i2;",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "colorFilter",
        "",
        "n",
        "F",
        "getAlpha",
        "()F",
        "setAlpha",
        "(F)V",
        "alpha",
        "shouldManuallySetCenterPivot",
        "Lo0/g;",
        "p",
        "M",
        "(J)V",
        "pivotOffset",
        "q",
        "C",
        "A",
        "scaleX",
        "r",
        "D",
        "scaleY",
        "s",
        "v",
        "translationX",
        "t",
        "u",
        "translationY",
        "f0",
        "U",
        "shadowElevation",
        "Landroidx/compose/ui/graphics/h2;",
        "k0",
        "m0",
        "ambientShadowColor",
        "N",
        "o0",
        "spotShadowColor",
        "E",
        "rotationX",
        "rotationY",
        "rotationZ",
        "cameraDistance",
        "B",
        "Q",
        "(Z)V",
        "clip",
        "clipToBounds",
        "clipToOutline",
        "Landroidx/compose/ui/graphics/x4;",
        "Landroidx/compose/ui/graphics/x4;",
        "()Landroidx/compose/ui/graphics/x4;",
        "(Landroidx/compose/ui/graphics/x4;)V",
        "renderEffect",
        "K",
        "isInvalidated",
        "layerId",
        "a",
        "hasDisplayList",
        "ui-graphics"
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
        "SMAP\nGraphicsLayerV23.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerV23.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV23\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,426:1\n1#2:427\n278#3:428\n54#4:429\n59#4:431\n54#4:439\n59#4:441\n54#4:443\n59#4:445\n54#4:447\n59#4:449\n85#5:430\n90#5:432\n60#5:434\n70#5:437\n85#5:440\n90#5:442\n85#5:444\n90#5:446\n85#5:448\n90#5:450\n65#6:433\n69#6:436\n23#7:435\n23#7:438\n45#8,3:451\n48#8,2:480\n305#9,26:454\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerV23.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV23\n*L\n181#1:428\n183#1:429\n184#1:431\n295#1:439\n295#1:441\n298#1:443\n299#1:445\n325#1:447\n326#1:449\n183#1:430\n184#1:432\n187#1:434\n188#1:437\n295#1:440\n295#1:442\n298#1:444\n299#1:446\n325#1:448\n326#1:450\n187#1:433\n188#1:436\n187#1:435\n188#1:438\n329#1:451,3\n329#1:480,2\n330#1:454,26\n*E\n"
    }
.end annotation


# static fields
.field public static final H:Landroidx/compose/ui/graphics/layer/f$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final I:I = 0x8

.field private static J:Z

.field private static final K:Ljava/util/concurrent/atomic/AtomicBoolean;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private A:F

.field private B:Z

.field private C:Z

.field private D:Z

.field private E:Landroidx/compose/ui/graphics/x4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private F:Z

.field private final G:J

.field private final b:J

.field private final c:Landroidx/compose/ui/graphics/a2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/graphics/drawscope/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroid/view/RenderNode;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:J

.field private g:Landroid/graphics/Paint;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Landroid/graphics/Matrix;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Z

.field private j:J

.field private k:I

.field private l:I

.field private m:Landroidx/compose/ui/graphics/i2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:F

.field private o:Z

.field private p:J

.field private q:F

.field private r:F

.field private s:F

.field private t:F

.field private u:F

.field private v:J

.field private w:J

.field private x:F

.field private y:F

.field private z:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/layer/f$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/graphics/layer/f;->H:Landroidx/compose/ui/graphics/layer/f$a;

    .line 8
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 14
    sput-object v0, Landroidx/compose/ui/graphics/layer/f;->K:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/view/View;JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/drawscope/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p2, p0, Landroidx/compose/ui/graphics/layer/f;->b:J

    .line 3
    iput-object p4, p0, Landroidx/compose/ui/graphics/layer/f;->c:Landroidx/compose/ui/graphics/a2;

    .line 4
    iput-object p5, p0, Landroidx/compose/ui/graphics/layer/f;->d:Landroidx/compose/ui/graphics/drawscope/a;

    .line 5
    const-string p2, "Compose"

    invoke-static {p2, p1}, Landroid/view/RenderNode;->create(Ljava/lang/String;Landroid/view/View;)Landroid/view/RenderNode;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 6
    sget-object p2, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    move-result-wide p3

    .line 8
    iput-wide p3, p0, Landroidx/compose/ui/graphics/layer/f;->f:J

    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    move-result-wide p2

    .line 11
    iput-wide p2, p0, Landroidx/compose/ui/graphics/layer/f;->j:J

    .line 12
    sget-object p2, Landroidx/compose/ui/graphics/layer/f;->K:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 13
    invoke-virtual {p1}, Landroid/view/RenderNode;->getScaleX()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setScaleX(F)Z

    .line 14
    invoke-virtual {p1}, Landroid/view/RenderNode;->getScaleY()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setScaleY(F)Z

    .line 15
    invoke-virtual {p1}, Landroid/view/RenderNode;->getTranslationX()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setTranslationX(F)Z

    .line 16
    invoke-virtual {p1}, Landroid/view/RenderNode;->getTranslationY()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setTranslationY(F)Z

    .line 17
    invoke-virtual {p1}, Landroid/view/RenderNode;->getElevation()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setElevation(F)Z

    .line 18
    invoke-virtual {p1}, Landroid/view/RenderNode;->getRotation()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setRotation(F)Z

    .line 19
    invoke-virtual {p1}, Landroid/view/RenderNode;->getRotationX()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setRotationX(F)Z

    .line 20
    invoke-virtual {p1}, Landroid/view/RenderNode;->getRotationY()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setRotationY(F)Z

    .line 21
    invoke-virtual {p1}, Landroid/view/RenderNode;->getCameraDistance()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setCameraDistance(F)Z

    .line 22
    invoke-virtual {p1}, Landroid/view/RenderNode;->getPivotX()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setPivotX(F)Z

    .line 23
    invoke-virtual {p1}, Landroid/view/RenderNode;->getPivotY()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setPivotY(F)Z

    .line 24
    invoke-virtual {p1}, Landroid/view/RenderNode;->getClipToOutline()Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setClipToOutline(Z)Z

    .line 25
    invoke-virtual {p1, p3}, Landroid/view/RenderNode;->setClipToBounds(Z)Z

    .line 26
    invoke-virtual {p1}, Landroid/view/RenderNode;->getAlpha()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setAlpha(F)Z

    .line 27
    invoke-virtual {p1}, Landroid/view/RenderNode;->isValid()Z

    .line 28
    invoke-virtual {p1, p3, p3, p3, p3}, Landroid/view/RenderNode;->setLeftTopRightBottom(IIII)Z

    .line 29
    invoke-virtual {p1, p3}, Landroid/view/RenderNode;->offsetLeftAndRight(I)Z

    .line 30
    invoke-virtual {p1, p3}, Landroid/view/RenderNode;->offsetTopAndBottom(I)Z

    .line 31
    invoke-direct {p0, p1}, Landroidx/compose/ui/graphics/layer/f;->Y(Landroid/view/RenderNode;)V

    .line 32
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/layer/f;->T()V

    .line 33
    invoke-virtual {p1, p3}, Landroid/view/RenderNode;->setLayerType(I)Z

    .line 34
    invoke-virtual {p1}, Landroid/view/RenderNode;->hasOverlappingRendering()Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setHasOverlappingRendering(Z)Z

    .line 35
    :cond_0
    sget-boolean p2, Landroidx/compose/ui/graphics/layer/f;->J:Z

    if-nez p2, :cond_1

    .line 36
    invoke-virtual {p1, p3}, Landroid/view/RenderNode;->setClipToBounds(Z)Z

    .line 37
    sget-object p1, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->a()I

    move-result p2

    .line 39
    invoke-direct {p0, p2}, Landroidx/compose/ui/graphics/layer/f;->S(I)V

    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->a()I

    move-result p1

    .line 42
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->k:I

    .line 43
    sget-object p1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    move-result p1

    .line 45
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->l:I

    const/high16 p1, 0x3f800000    # 1.0f

    .line 46
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->n:F

    .line 47
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Lo0/g;->b()J

    move-result-wide p2

    .line 49
    iput-wide p2, p0, Landroidx/compose/ui/graphics/layer/f;->p:J

    .line 50
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->q:F

    .line 51
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->r:F

    .line 52
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    move-result-wide p2

    .line 54
    iput-wide p2, p0, Landroidx/compose/ui/graphics/layer/f;->v:J

    .line 55
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    move-result-wide p1

    .line 57
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/f;->w:J

    const/high16 p1, 0x41000000    # 8.0f

    .line 58
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->A:F

    const/4 p1, 0x1

    .line 59
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/f;->F:Z

    return-void

    .line 60
    :cond_1
    new-instance p1, Ljava/lang/NoClassDefFoundError;

    invoke-direct {p1}, Ljava/lang/NoClassDefFoundError;-><init>()V

    throw p1
.end method

.method public synthetic constructor <init>(Landroid/view/View;JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    .prologue
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 61
    new-instance p4, Landroidx/compose/ui/graphics/a2;

    invoke-direct {p4}, Landroidx/compose/ui/graphics/a2;-><init>()V

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p6, 0x8

    if-eqz p4, :cond_1

    .line 62
    new-instance p5, Landroidx/compose/ui/graphics/drawscope/a;

    invoke-direct {p5}, Landroidx/compose/ui/graphics/drawscope/a;-><init>()V

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move-object v5, p5

    .line 63
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/graphics/layer/f;-><init>(Landroid/view/View;JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V

    return-void
.end method

.method public static final synthetic P(Z)V
    .locals 0

    .prologue
    .line 1
    sput-boolean p0, Landroidx/compose/ui/graphics/layer/f;->J:Z

    .line 3
    return-void
.end method

.method private final R()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f;->B:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-boolean v3, p0, Landroidx/compose/ui/graphics/layer/f;->i:Z

    .line 9
    if-nez v3, :cond_0

    .line 11
    move v3, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v3, v1

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 16
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f;->i:Z

    .line 18
    if-eqz v0, :cond_1

    .line 20
    move v1, v2

    .line 21
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f;->C:Z

    .line 23
    if-eq v3, v0, :cond_2

    .line 25
    iput-boolean v3, p0, Landroidx/compose/ui/graphics/layer/f;->C:Z

    .line 27
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 29
    invoke-virtual {v0, v3}, Landroid/view/RenderNode;->setClipToBounds(Z)Z

    .line 32
    :cond_2
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f;->D:Z

    .line 34
    if-eq v1, v0, :cond_3

    .line 36
    iput-boolean v1, p0, Landroidx/compose/ui/graphics/layer/f;->D:Z

    .line 38
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/RenderNode;->setClipToOutline(Z)Z

    .line 43
    :cond_3
    return-void
.end method

.method private final S(I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 3
    sget-object v1, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->c()I

    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x1

    .line 13
    if-ne p1, v2, :cond_0

    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setLayerType(I)Z

    .line 19
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f;->g:Landroid/graphics/Paint;

    .line 21
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setLayerPaint(Landroid/graphics/Paint;)Z

    .line 24
    invoke-virtual {v0, v3}, Landroid/view/RenderNode;->setHasOverlappingRendering(Z)Z

    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->b()I

    .line 34
    move-result v1

    .line 35
    const/4 v2, 0x0

    .line 36
    if-ne p1, v1, :cond_1

    .line 38
    invoke-virtual {v0, v2}, Landroid/view/RenderNode;->setLayerType(I)Z

    .line 41
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f;->g:Landroid/graphics/Paint;

    .line 43
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setLayerPaint(Landroid/graphics/Paint;)Z

    .line 46
    invoke-virtual {v0, v2}, Landroid/view/RenderNode;->setHasOverlappingRendering(Z)Z

    .line 49
    return-void

    .line 50
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/RenderNode;->setLayerType(I)Z

    .line 53
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f;->g:Landroid/graphics/Paint;

    .line 55
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setLayerPaint(Landroid/graphics/Paint;)Z

    .line 58
    invoke-virtual {v0, v3}, Landroid/view/RenderNode;->setHasOverlappingRendering(Z)Z

    .line 61
    return-void
.end method

.method private final V()Landroid/graphics/Paint;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->g:Landroid/graphics/Paint;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroid/graphics/Paint;

    .line 7
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->g:Landroid/graphics/Paint;

    .line 12
    :cond_0
    return-object v0
.end method

.method private final W()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->k:I

    .line 3
    sget-object v1, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->c()I

    .line 11
    move-result v1

    .line 12
    if-ne v0, v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->l:I

    .line 17
    sget-object v1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 25
    move-result v1

    .line 26
    if-ne v0, v1, :cond_2

    .line 28
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->m:Landroidx/compose/ui/graphics/i2;

    .line 30
    if-eqz v0, :cond_1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    return v0

    .line 35
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 36
    return v0
.end method

.method private final X()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f;->W()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->c()I

    .line 15
    move-result v0

    .line 16
    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/layer/f;->S(I)V

    .line 19
    return-void

    .line 20
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->k:I

    .line 22
    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/layer/f;->S(I)V

    .line 25
    return-void
.end method

.method private final Y(Landroid/view/RenderNode;)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/graphics/layer/s0;->a:Landroidx/compose/ui/graphics/layer/s0;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/layer/s0;->a(Landroid/view/RenderNode;)I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, p1, v1}, Landroidx/compose/ui/graphics/layer/s0;->c(Landroid/view/RenderNode;I)V

    .line 16
    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/layer/s0;->b(Landroid/view/RenderNode;)I

    .line 19
    move-result v1

    .line 20
    invoke-virtual {v0, p1, v1}, Landroidx/compose/ui/graphics/layer/s0;->d(Landroid/view/RenderNode;I)V

    .line 23
    :cond_0
    return-void
.end method

.method public static final synthetic b()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/ui/graphics/layer/f;->J:Z

    .line 3
    return v0
.end method


# virtual methods
.method public A(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->q:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setScaleX(F)Z

    .line 8
    return-void
.end method

.method public B(Landroidx/compose/ui/graphics/x4;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/x4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/layer/f;->E:Landroidx/compose/ui/graphics/x4;

    .line 3
    return-void
.end method

.method public C()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->q:F

    .line 3
    return v0
.end method

.method public D(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->r:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setScaleY(F)Z

    .line 8
    return-void
.end method

.method public E()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->x:F

    .line 3
    return v0
.end method

.method public F(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->s:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setTranslationX(F)Z

    .line 8
    return-void
.end method

.method public G()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->k:I

    .line 3
    return v0
.end method

.method public H(IIJ)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 3
    const/16 v1, 0x20

    .line 5
    shr-long v1, p3, v1

    .line 7
    long-to-int v1, v1

    .line 8
    add-int v2, p1, v1

    .line 10
    const-wide v3, 0xffffffffL

    .line 15
    and-long/2addr v3, p3

    .line 16
    long-to-int v3, v3

    .line 17
    add-int v4, p2, v3

    .line 19
    invoke-virtual {v0, p1, p2, v2, v4}, Landroid/view/RenderNode;->setLeftTopRightBottom(IIII)Z

    .line 22
    iget-wide p1, p0, Landroidx/compose/ui/graphics/layer/f;->f:J

    .line 24
    invoke-static {p1, p2, p3, p4}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_1

    .line 30
    iget-boolean p1, p0, Landroidx/compose/ui/graphics/layer/f;->o:Z

    .line 32
    if-eqz p1, :cond_0

    .line 34
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 36
    int-to-float p2, v1

    .line 37
    const/high16 v0, 0x40000000    # 2.0f

    .line 39
    div-float/2addr p2, v0

    .line 40
    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setPivotX(F)Z

    .line 43
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 45
    int-to-float p2, v3

    .line 46
    div-float/2addr p2, v0

    .line 47
    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setPivotY(F)Z

    .line 50
    :cond_0
    iput-wide p3, p0, Landroidx/compose/ui/graphics/layer/f;->f:J

    .line 52
    :cond_1
    return-void
.end method

.method public I()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->r:F

    .line 3
    return v0
.end method

.method public J()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/f;->p:J

    .line 3
    return-wide v0
.end method

.method public K(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/f;->F:Z

    .line 3
    return-void
.end method

.method public L()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/f;->b:J

    .line 3
    return-wide v0
.end method

.method public M(J)V
    .locals 6

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/f;->p:J

    .line 3
    const-wide v0, 0x7fffffff7fffffffL

    .line 8
    and-long/2addr v0, p1

    .line 9
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 14
    cmp-long v0, v0, v2

    .line 16
    const-wide v1, 0xffffffffL

    .line 21
    const/16 v3, 0x20

    .line 23
    if-nez v0, :cond_0

    .line 25
    const/4 p1, 0x1

    .line 26
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/f;->o:Z

    .line 28
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 30
    iget-wide v4, p0, Landroidx/compose/ui/graphics/layer/f;->f:J

    .line 32
    shr-long v3, v4, v3

    .line 34
    long-to-int p2, v3

    .line 35
    int-to-float p2, p2

    .line 36
    const/high16 v0, 0x40000000    # 2.0f

    .line 38
    div-float/2addr p2, v0

    .line 39
    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setPivotX(F)Z

    .line 42
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 44
    iget-wide v3, p0, Landroidx/compose/ui/graphics/layer/f;->f:J

    .line 46
    and-long/2addr v1, v3

    .line 47
    long-to-int p2, v1

    .line 48
    int-to-float p2, p2

    .line 49
    div-float/2addr p2, v0

    .line 50
    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setPivotY(F)Z

    .line 53
    return-void

    .line 54
    :cond_0
    const/4 v0, 0x0

    .line 55
    iput-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f;->o:Z

    .line 57
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 59
    shr-long v3, p1, v3

    .line 61
    long-to-int v3, v3

    .line 62
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 65
    move-result v3

    .line 66
    invoke-virtual {v0, v3}, Landroid/view/RenderNode;->setPivotX(F)Z

    .line 69
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 71
    and-long/2addr p1, v1

    .line 72
    long-to-int p1, p1

    .line 73
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 76
    move-result p1

    .line 77
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setPivotY(F)Z

    .line 80
    return-void
.end method

.method public N()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/f;->w:J

    .line 3
    return-wide v0
.end method

.method public O(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->k:I

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f;->X()V

    .line 6
    return-void
.end method

.method public Q(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/f;->B:Z

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f;->R()V

    .line 6
    return-void
.end method

.method public final T()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/layer/r0;->a:Landroidx/compose/ui/graphics/layer/r0;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/ui/graphics/layer/r0;->a(Landroid/view/RenderNode;)V

    .line 8
    return-void
.end method

.method public U(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->u:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setElevation(F)Z

    .line 8
    return-void
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->isValid()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/layer/f;->T()V

    .line 4
    return-void
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f;->B:Z

    .line 3
    return v0
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/f;->G:J

    .line 3
    return-wide v0
.end method

.method public f(I)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->l:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->l:I

    .line 8
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f;->V()Landroid/graphics/Paint;

    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Landroid/graphics/PorterDuffXfermode;

    .line 14
    invoke-static {p1}, Landroidx/compose/ui/graphics/f0;->d(I)Landroid/graphics/PorterDuff$Mode;

    .line 17
    move-result-object p1

    .line 18
    invoke-direct {v1, p1}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 21
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 24
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f;->X()V

    .line 27
    return-void
.end method

.method public f0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->u:F

    .line 3
    return v0
.end method

.method public g()Landroidx/compose/ui/graphics/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->m:Landroidx/compose/ui/graphics/i2;

    .line 3
    return-object v0
.end method

.method public getAlpha()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->n:F

    .line 3
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->l:I

    .line 3
    return v0
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f;->F:Z

    .line 3
    return v0
.end method

.method public j()Landroid/graphics/Matrix;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->h:Landroid/graphics/Matrix;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroid/graphics/Matrix;

    .line 7
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->h:Landroid/graphics/Matrix;

    .line 12
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 14
    invoke-virtual {v1, v0}, Landroid/view/RenderNode;->getMatrix(Landroid/graphics/Matrix;)V

    .line 17
    return-object v0
.end method

.method public k(Landroidx/compose/ui/graphics/i2;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/layer/f;->m:Landroidx/compose/ui/graphics/i2;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->c()I

    .line 13
    move-result v0

    .line 14
    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/layer/f;->S(I)V

    .line 17
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 19
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f;->V()Landroid/graphics/Paint;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/i2;->a()Landroid/graphics/ColorFilter;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 30
    invoke-virtual {v0, v1}, Landroid/view/RenderNode;->setLayerPaint(Landroid/graphics/Paint;)Z

    .line 33
    return-void

    .line 34
    :cond_0
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f;->X()V

    .line 37
    return-void
.end method

.method public k0()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/f;->v:J

    .line 3
    return-wide v0
.end method

.method public m()Landroidx/compose/ui/graphics/x4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->E:Landroidx/compose/ui/graphics/x4;

    .line 3
    return-object v0
.end method

.method public m0(J)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/f;->v:J

    .line 9
    sget-object v0, Landroidx/compose/ui/graphics/layer/s0;->a:Landroidx/compose/ui/graphics/layer/s0;

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 13
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 16
    move-result p1

    .line 17
    invoke-virtual {v0, v1, p1}, Landroidx/compose/ui/graphics/layer/s0;->c(Landroid/view/RenderNode;I)V

    .line 20
    :cond_0
    return-void
.end method

.method public n(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->t:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setTranslationY(F)Z

    .line 8
    return-void
.end method

.method public o(Landroid/graphics/Outline;J)V
    .locals 0
    .param p1    # Landroid/graphics/Outline;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-wide p2, p0, Landroidx/compose/ui/graphics/layer/f;->j:J

    .line 3
    iget-object p2, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {p2, p1}, Landroid/view/RenderNode;->setOutline(Landroid/graphics/Outline;)Z

    .line 8
    if-eqz p1, :cond_0

    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/f;->i:Z

    .line 15
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f;->R()V

    .line 18
    return-void
.end method

.method public o0(J)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/f;->w:J

    .line 9
    sget-object v0, Landroidx/compose/ui/graphics/layer/s0;->a:Landroidx/compose/ui/graphics/layer/s0;

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 13
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 16
    move-result p1

    .line 17
    invoke-virtual {v0, v1, p1}, Landroidx/compose/ui/graphics/layer/s0;->d(Landroid/view/RenderNode;I)V

    .line 20
    :cond_0
    return-void
.end method

.method public p()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->A:F

    .line 3
    return v0
.end method

.method public q(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->A:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    neg-float p1, p1

    .line 6
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setCameraDistance(F)Z

    .line 9
    return-void
.end method

.method public r(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->x:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setRotationX(F)Z

    .line 8
    return-void
.end method

.method public s(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->y:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setRotationY(F)Z

    .line 8
    return-void
.end method

.method public setAlpha(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->n:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setAlpha(F)Z

    .line 8
    return-void
.end method

.method public t(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f;->z:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setRotation(F)Z

    .line 8
    return-void
.end method

.method public u()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->t:F

    .line 3
    return v0
.end method

.method public v()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->s:F

    .line 3
    return v0
.end method

.method public w(Landroidx/compose/ui/graphics/z1;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/graphics/h0;->e(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "null cannot be cast to non-null type android.view.DisplayListCanvas"

    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    check-cast p1, Landroid/view/DisplayListCanvas;

    .line 12
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/DisplayListCanvas;->drawRenderNode(Landroid/view/RenderNode;)V

    .line 17
    return-void
.end method

.method public x()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->y:F

    .line 3
    return v0
.end method

.method public y()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f;->z:F

    .line 3
    return v0
.end method

.method public z(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V
    .locals 16
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/unit/x;",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 5
    iget-wide v2, v1, Landroidx/compose/ui/graphics/layer/f;->f:J

    .line 7
    const/16 v4, 0x20

    .line 9
    shr-long/2addr v2, v4

    .line 10
    long-to-int v2, v2

    .line 11
    iget-wide v5, v1, Landroidx/compose/ui/graphics/layer/f;->j:J

    .line 13
    shr-long v3, v5, v4

    .line 15
    long-to-int v3, v3

    .line 16
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 19
    move-result v2

    .line 20
    iget-wide v3, v1, Landroidx/compose/ui/graphics/layer/f;->f:J

    .line 22
    const-wide v5, 0xffffffffL

    .line 27
    and-long/2addr v3, v5

    .line 28
    long-to-int v3, v3

    .line 29
    iget-wide v7, v1, Landroidx/compose/ui/graphics/layer/f;->j:J

    .line 31
    and-long v4, v7, v5

    .line 33
    long-to-int v4, v4

    .line 34
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 37
    move-result v3

    .line 38
    invoke-virtual {v0, v2, v3}, Landroid/view/RenderNode;->start(II)Landroid/view/DisplayListCanvas;

    .line 41
    move-result-object v2

    .line 42
    :try_start_0
    iget-object v0, v1, Landroidx/compose/ui/graphics/layer/f;->c:Landroidx/compose/ui/graphics/a2;

    .line 44
    move-object v3, v2

    .line 45
    check-cast v3, Landroid/graphics/Canvas;

    .line 47
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/g0;->T()Landroid/graphics/Canvas;

    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v5, v3}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V

    .line 62
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 65
    move-result-object v3

    .line 66
    iget-object v5, v1, Landroidx/compose/ui/graphics/layer/f;->d:Landroidx/compose/ui/graphics/drawscope/a;

    .line 68
    iget-wide v6, v1, Landroidx/compose/ui/graphics/layer/f;->f:J

    .line 70
    invoke-static {v6, v7}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 73
    move-result-wide v6

    .line 74
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 77
    move-result-object v8

    .line 78
    invoke-interface {v8}, Landroidx/compose/ui/graphics/drawscope/d;->a()Landroidx/compose/ui/unit/e;

    .line 81
    move-result-object v8

    .line 82
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 85
    move-result-object v9

    .line 86
    invoke-interface {v9}, Landroidx/compose/ui/graphics/drawscope/d;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 89
    move-result-object v9

    .line 90
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 93
    move-result-object v10

    .line 94
    invoke-interface {v10}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 97
    move-result-object v10

    .line 98
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 101
    move-result-object v11

    .line 102
    invoke-interface {v11}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 105
    move-result-wide v11

    .line 106
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 109
    move-result-object v13

    .line 110
    invoke-interface {v13}, Landroidx/compose/ui/graphics/drawscope/d;->i()Landroidx/compose/ui/graphics/layer/c;

    .line 113
    move-result-object v13

    .line 114
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 117
    move-result-object v14

    .line 118
    move-object/from16 v15, p1

    .line 120
    invoke-interface {v14, v15}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 123
    move-object/from16 v15, p2

    .line 125
    invoke-interface {v14, v15}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 128
    invoke-interface {v14, v3}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 131
    invoke-interface {v14, v6, v7}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 134
    move-object/from16 v6, p3

    .line 136
    invoke-interface {v14, v6}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 139
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/g0;->I()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 142
    move-object/from16 v6, p4

    .line 144
    :try_start_1
    invoke-interface {v6, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 147
    :try_start_2
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/g0;->x()V

    .line 150
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 153
    move-result-object v3

    .line 154
    invoke-interface {v3, v8}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 157
    invoke-interface {v3, v9}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 160
    invoke-interface {v3, v10}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 163
    invoke-interface {v3, v11, v12}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 166
    invoke-interface {v3, v13}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 169
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 172
    move-result-object v0

    .line 173
    invoke-virtual {v0, v4}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 176
    iget-object v0, v1, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 178
    invoke-virtual {v0, v2}, Landroid/view/RenderNode;->end(Landroid/view/DisplayListCanvas;)V

    .line 181
    const/4 v0, 0x0

    .line 182
    iput-boolean v0, v1, Landroidx/compose/ui/graphics/layer/f;->F:Z

    .line 184
    return-void

    .line 185
    :catchall_0
    move-exception v0

    .line 186
    goto :goto_0

    .line 187
    :catchall_1
    move-exception v0

    .line 188
    :try_start_3
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/g0;->x()V

    .line 191
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 194
    move-result-object v3

    .line 195
    invoke-interface {v3, v8}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 198
    invoke-interface {v3, v9}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 201
    invoke-interface {v3, v10}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 204
    invoke-interface {v3, v11, v12}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 207
    invoke-interface {v3, v13}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 210
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 211
    :goto_0
    iget-object v3, v1, Landroidx/compose/ui/graphics/layer/f;->e:Landroid/view/RenderNode;

    .line 213
    invoke-virtual {v3, v2}, Landroid/view/RenderNode;->end(Landroid/view/DisplayListCanvas;)V

    .line 216
    throw v0
.end method
