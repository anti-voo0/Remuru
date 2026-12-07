.class public final Landroidx/compose/ui/graphics/layer/f0;
.super Ljava/lang/Object;
.source "GraphicsViewLayer.android.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/layer/d;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/layer/f0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nGraphicsViewLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsViewLayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,583:1\n1#2:584\n278#3:585\n54#4:586\n59#4:588\n54#4:596\n59#4:598\n54#4:600\n59#4:602\n54#4:604\n59#4:606\n85#5:587\n90#5:589\n60#5:591\n70#5:594\n85#5:597\n90#5:599\n85#5:601\n90#5:603\n85#5:605\n90#5:607\n65#6:590\n69#6:593\n23#7:592\n23#7:595\n45#8,3:608\n48#8,2:637\n45#8,5:639\n305#9,26:611\n*S KotlinDebug\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsViewLayer\n*L\n266#1:585\n271#1:586\n272#1:588\n377#1:596\n377#1:598\n380#1:600\n381#1:602\n437#1:604\n437#1:606\n271#1:587\n272#1:589\n276#1:591\n277#1:594\n377#1:597\n377#1:599\n380#1:601\n381#1:603\n437#1:605\n437#1:607\n276#1:590\n277#1:593\n276#1:592\n277#1:595\n439#1:608,3\n439#1:637,2\n460#1:639,5\n440#1:611,26\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00da\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0001\u0018\u0000 ?2\u00020\u0001:\u0001<B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0012J\'\u0010!\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J!\u0010&\u001a\u00020\u000e2\u0008\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008&\u0010\'J@\u00102\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0017\u00101\u001a\u0013\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000e0.\u00a2\u0006\u0002\u00080H\u0016\u00a2\u0006\u0004\u00082\u00103J\u0017\u00106\u001a\u00020\u000e2\u0006\u00105\u001a\u000204H\u0016\u00a2\u0006\u0004\u00086\u00107J\u000f\u00109\u001a\u000208H\u0016\u00a2\u0006\u0004\u00089\u0010:J\u000f\u0010;\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008;\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008;\u0010>\u001a\u0004\u0008?\u0010@R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010DR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u001c\u0010M\u001a\n J*\u0004\u0018\u00010I0I8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\u0018\u0010T\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR\u0016\u0010X\u001a\u0004\u0018\u00010U8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008V\u0010WR\u0016\u0010Z\u001a\u0004\u0018\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010YR\u0016\u0010\\\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010BR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010^R\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008_\u0010^R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010>R\u0016\u0010a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010\u0011R\"\u0010e\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010\u0011\u001a\u0004\u0008V\u0010\u0018\"\u0004\u0008c\u0010dR\u0016\u0010g\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008f\u0010\u0011R\u0016\u0010i\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008h\u0010\u0011R\u001a\u0010k\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008j\u0010>\u001a\u0004\u0008F\u0010@R*\u0010p\u001a\u00020l2\u0006\u0010m\u001a\u00020l8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008n\u0010^\u001a\u0004\u0008R\u0010o\"\u0004\u0008K\u0010\u0010R.\u0010v\u001a\u0004\u0018\u00010q2\u0008\u0010m\u001a\u0004\u0018\u00010q8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008r\u0010s\u001a\u0004\u0008O\u0010t\"\u0004\u0008[\u0010uR*\u0010\r\u001a\u00020\u000c2\u0006\u0010m\u001a\u00020\u000c8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008w\u0010^\u001a\u0004\u0008x\u0010o\"\u0004\u0008y\u0010\u0010R+\u0010\u0080\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00086\u0010{\u001a\u0004\u0008|\u0010}\"\u0004\u0008~\u0010\u007fR\u0017\u0010\u0081\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u0011R/\u0010\u0085\u0001\u001a\u00030\u0082\u00012\u0007\u0010m\u001a\u00030\u0082\u00018\u0016@VX\u0096\u000e\u00a2\u0006\u0014\n\u0004\u0008\u001e\u0010>\u001a\u0004\u0008>\u0010@\"\u0006\u0008\u0083\u0001\u0010\u0084\u0001R-\u0010\u0088\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e\u00a2\u0006\u0014\n\u0004\u00082\u0010{\u001a\u0005\u0008\u0086\u0001\u0010}\"\u0005\u0008\u0087\u0001\u0010\u007fR-\u0010\u008a\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e\u00a2\u0006\u0014\n\u0005\u0008\u0087\u0001\u0010{\u001a\u0004\u0008^\u0010}\"\u0005\u0008\u0089\u0001\u0010\u007fR,\u0010\u008c\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e\u00a2\u0006\u0013\n\u0005\u0008\u008b\u0001\u0010{\u001a\u0004\u0008w\u0010}\"\u0004\u0008{\u0010\u007fR,\u0010\u008d\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e\u00a2\u0006\u0013\n\u0005\u0008\u0086\u0001\u0010{\u001a\u0004\u0008r\u0010}\"\u0004\u0008`\u0010\u007fR.\u0010\u0090\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0089\u0001\u0010{\u001a\u0005\u0008\u008e\u0001\u0010}\"\u0005\u0008\u008f\u0001\u0010\u007fR1\u0010\u0095\u0001\u001a\u00030\u0091\u00012\u0007\u0010m\u001a\u00030\u0091\u00018\u0016@VX\u0096\u000e\u00a2\u0006\u0016\n\u0005\u0008\u0092\u0001\u0010>\u001a\u0005\u0008\u0093\u0001\u0010@\"\u0006\u0008\u0094\u0001\u0010\u0084\u0001R0\u0010\u0098\u0001\u001a\u00030\u0091\u00012\u0007\u0010m\u001a\u00030\u0091\u00018\u0016@VX\u0096\u000e\u00a2\u0006\u0015\n\u0004\u0008{\u0010>\u001a\u0005\u0008\u0096\u0001\u0010@\"\u0006\u0008\u0097\u0001\u0010\u0084\u0001R,\u0010\u0099\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e\u00a2\u0006\u0013\n\u0004\u0008x\u0010{\u001a\u0005\u0008\u0092\u0001\u0010}\"\u0004\u0008h\u0010\u007fR+\u0010\u009a\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010{\u001a\u0004\u0008\u001d\u0010}\"\u0004\u0008j\u0010\u007fR+\u0010\u009b\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008^\u0010{\u001a\u0004\u0008\u001e\u0010}\"\u0004\u0008n\u0010\u007fR5\u0010\u00a0\u0001\u001a\u0005\u0018\u00010\u009c\u00012\t\u0010m\u001a\u0005\u0018\u00010\u009c\u00018\u0016@VX\u0096\u000e\u00a2\u0006\u0016\n\u0005\u0008>\u0010\u009d\u0001\u001a\u0005\u0008_\u0010\u009e\u0001\"\u0006\u0008\u008b\u0001\u0010\u009f\u0001R\u001b\u0010\u00a1\u0001\u001a\u00020\u00168\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008c\u0010\u0011\u001a\u0004\u0008]\u0010\u0018R%\u0010\u00a2\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008b\u0010}\"\u0004\u0008f\u0010\u007fR&\u0010\u00a4\u0001\u001a\u00020\u00162\u0006\u0010m\u001a\u00020\u00168V@VX\u0096\u000e\u00a2\u0006\r\u001a\u0004\u0008A\u0010\u0018\"\u0005\u0008\u00a3\u0001\u0010d\u00a8\u0006\u00a5\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/layer/f0;",
        "Landroidx/compose/ui/graphics/layer/d;",
        "Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;",
        "layerContainer",
        "",
        "ownerId",
        "Landroidx/compose/ui/graphics/a2;",
        "canvasHolder",
        "Landroidx/compose/ui/graphics/drawscope/a;",
        "canvasDrawScope",
        "<init>",
        "(Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V",
        "Landroidx/compose/ui/graphics/layer/b;",
        "compositingStrategy",
        "",
        "R",
        "(I)V",
        "Z",
        "()V",
        "Landroid/graphics/Paint;",
        "T",
        "()Landroid/graphics/Paint;",
        "",
        "W",
        "()Z",
        "X",
        "V",
        "Y",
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
        "b",
        "Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;",
        "J",
        "L",
        "()J",
        "d",
        "Landroidx/compose/ui/graphics/a2;",
        "S",
        "()Landroidx/compose/ui/graphics/a2;",
        "Landroidx/compose/ui/graphics/layer/ViewLayer;",
        "e",
        "Landroidx/compose/ui/graphics/layer/ViewLayer;",
        "viewLayer",
        "Landroid/content/res/Resources;",
        "kotlin.jvm.PlatformType",
        "f",
        "Landroid/content/res/Resources;",
        "resources",
        "Landroid/graphics/Rect;",
        "g",
        "Landroid/graphics/Rect;",
        "clipRect",
        "h",
        "Landroid/graphics/Paint;",
        "layerPaint",
        "Landroid/graphics/Picture;",
        "i",
        "Landroid/graphics/Picture;",
        "picture",
        "Landroidx/compose/ui/graphics/drawscope/a;",
        "pictureDrawScope",
        "k",
        "pictureCanvasHolder",
        "l",
        "I",
        "m",
        "n",
        "clipBoundsInvalidated",
        "p",
        "K",
        "(Z)V",
        "isInvalidated",
        "q",
        "outlineIsProvided",
        "r",
        "clipToBounds",
        "s",
        "layerId",
        "Landroidx/compose/ui/graphics/n1;",
        "value",
        "t",
        "()I",
        "blendMode",
        "Landroidx/compose/ui/graphics/i2;",
        "u",
        "Landroidx/compose/ui/graphics/i2;",
        "()Landroidx/compose/ui/graphics/i2;",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "colorFilter",
        "v",
        "G",
        "O",
        "",
        "F",
        "getAlpha",
        "()F",
        "setAlpha",
        "(F)V",
        "alpha",
        "shouldManuallySetCenterPivot",
        "Lo0/g;",
        "M",
        "(J)V",
        "pivotOffset",
        "C",
        "A",
        "scaleX",
        "D",
        "scaleY",
        "B",
        "translationX",
        "translationY",
        "f0",
        "U",
        "shadowElevation",
        "Landroidx/compose/ui/graphics/h2;",
        "E",
        "k0",
        "m0",
        "ambientShadowColor",
        "N",
        "o0",
        "spotShadowColor",
        "rotationX",
        "rotationY",
        "rotationZ",
        "Landroidx/compose/ui/graphics/x4;",
        "Landroidx/compose/ui/graphics/x4;",
        "()Landroidx/compose/ui/graphics/x4;",
        "(Landroidx/compose/ui/graphics/x4;)V",
        "renderEffect",
        "supportsSoftwareRendering",
        "cameraDistance",
        "Q",
        "clip",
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
        "SMAP\nGraphicsViewLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsViewLayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,583:1\n1#2:584\n278#3:585\n54#4:586\n59#4:588\n54#4:596\n59#4:598\n54#4:600\n59#4:602\n54#4:604\n59#4:606\n85#5:587\n90#5:589\n60#5:591\n70#5:594\n85#5:597\n90#5:599\n85#5:601\n90#5:603\n85#5:605\n90#5:607\n65#6:590\n69#6:593\n23#7:592\n23#7:595\n45#8,3:608\n48#8,2:637\n45#8,5:639\n305#9,26:611\n*S KotlinDebug\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsViewLayer\n*L\n266#1:585\n271#1:586\n272#1:588\n377#1:596\n377#1:598\n380#1:600\n381#1:602\n437#1:604\n437#1:606\n271#1:587\n272#1:589\n276#1:591\n277#1:594\n377#1:597\n377#1:599\n380#1:601\n381#1:603\n437#1:605\n437#1:607\n276#1:590\n277#1:593\n276#1:592\n277#1:595\n439#1:608,3\n439#1:637,2\n460#1:639,5\n440#1:611,26\n*E\n"
    }
.end annotation


# static fields
.field public static final L:Landroidx/compose/ui/graphics/layer/f0$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final M:I = 0x8

.field private static final N:Z

.field private static final O:Landroid/graphics/Canvas;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private A:F

.field private B:F

.field private C:F

.field private D:F

.field private E:J

.field private F:J

.field private G:F

.field private H:F

.field private I:F

.field private J:Landroidx/compose/ui/graphics/x4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final K:Z

.field private final b:Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:J

.field private final d:Landroidx/compose/ui/graphics/a2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/ui/graphics/layer/ViewLayer;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroid/content/res/Resources;

.field private final g:Landroid/graphics/Rect;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Landroid/graphics/Paint;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:Landroid/graphics/Picture;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final j:Landroidx/compose/ui/graphics/drawscope/a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final k:Landroidx/compose/ui/graphics/a2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private l:I

.field private m:I

.field private n:J

.field private o:Z

.field private p:Z

.field private q:Z

.field private r:Z

.field private final s:J

.field private t:I

.field private u:Landroidx/compose/ui/graphics/i2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private v:I

.field private w:F

.field private x:Z

.field private y:J

.field private z:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/layer/f0$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/graphics/layer/f0;->L:Landroidx/compose/ui/graphics/layer/f0$b;

    .line 8
    sget-object v0, Landroidx/compose/ui/graphics/layer/u0;->a:Landroidx/compose/ui/graphics/layer/u0;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    const/4 v0, 0x0

    .line 14
    sput-boolean v0, Landroidx/compose/ui/graphics/layer/f0;->N:Z

    .line 16
    new-instance v0, Landroidx/compose/ui/graphics/layer/f0$a;

    .line 18
    invoke-direct {v0}, Landroid/graphics/Canvas;-><init>()V

    .line 21
    sput-object v0, Landroidx/compose/ui/graphics/layer/f0;->O:Landroid/graphics/Canvas;

    .line 23
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;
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
    iput-object p1, p0, Landroidx/compose/ui/graphics/layer/f0;->b:Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;

    .line 3
    iput-wide p2, p0, Landroidx/compose/ui/graphics/layer/f0;->c:J

    .line 4
    iput-object p4, p0, Landroidx/compose/ui/graphics/layer/f0;->d:Landroidx/compose/ui/graphics/a2;

    .line 5
    new-instance p2, Landroidx/compose/ui/graphics/layer/ViewLayer;

    invoke-direct {p2, p1, p4, p5}, Landroidx/compose/ui/graphics/layer/ViewLayer;-><init>(Landroid/view/View;Landroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V

    iput-object p2, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/ui/graphics/layer/f0;->f:Landroid/content/res/Resources;

    .line 7
    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, Landroidx/compose/ui/graphics/layer/f0;->g:Landroid/graphics/Rect;

    .line 8
    sget-boolean p3, Landroidx/compose/ui/graphics/layer/f0;->N:Z

    const/4 p4, 0x0

    if-eqz p3, :cond_0

    .line 9
    new-instance p5, Landroid/graphics/Picture;

    invoke-direct {p5}, Landroid/graphics/Picture;-><init>()V

    goto :goto_0

    :cond_0
    move-object p5, p4

    .line 10
    :goto_0
    iput-object p5, p0, Landroidx/compose/ui/graphics/layer/f0;->i:Landroid/graphics/Picture;

    if-eqz p3, :cond_1

    .line 11
    new-instance p5, Landroidx/compose/ui/graphics/drawscope/a;

    invoke-direct {p5}, Landroidx/compose/ui/graphics/drawscope/a;-><init>()V

    goto :goto_1

    :cond_1
    move-object p5, p4

    .line 12
    :goto_1
    iput-object p5, p0, Landroidx/compose/ui/graphics/layer/f0;->j:Landroidx/compose/ui/graphics/drawscope/a;

    if-eqz p3, :cond_2

    .line 13
    new-instance p5, Landroidx/compose/ui/graphics/a2;

    invoke-direct {p5}, Landroidx/compose/ui/graphics/a2;-><init>()V

    goto :goto_2

    :cond_2
    move-object p5, p4

    .line 14
    :goto_2
    iput-object p5, p0, Landroidx/compose/ui/graphics/layer/f0;->k:Landroidx/compose/ui/graphics/a2;

    .line 15
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 16
    invoke-virtual {p2, p4}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 17
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    move-result-wide p1

    .line 19
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/f0;->n:J

    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/f0;->p:Z

    .line 21
    invoke-static {}, Landroid/view/View;->generateViewId()I

    move-result p1

    int-to-long p1, p1

    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/f0;->s:J

    .line 22
    sget-object p1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    move-result p1

    .line 24
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->t:I

    .line 25
    sget-object p1, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->a()I

    move-result p1

    .line 27
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->v:I

    const/high16 p1, 0x3f800000    # 1.0f

    .line 28
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->w:F

    .line 29
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Lo0/g;->c()J

    move-result-wide p4

    .line 31
    iput-wide p4, p0, Landroidx/compose/ui/graphics/layer/f0;->y:J

    .line 32
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->z:F

    .line 33
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->A:F

    .line 34
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    move-result-wide p4

    .line 36
    iput-wide p4, p0, Landroidx/compose/ui/graphics/layer/f0;->E:J

    .line 37
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    move-result-wide p1

    .line 39
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/f0;->F:J

    .line 40
    iput-boolean p3, p0, Landroidx/compose/ui/graphics/layer/f0;->K:Z

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    .prologue
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 41
    new-instance p4, Landroidx/compose/ui/graphics/a2;

    invoke-direct {p4}, Landroidx/compose/ui/graphics/a2;-><init>()V

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p6, 0x8

    if-eqz p4, :cond_1

    .line 42
    new-instance p5, Landroidx/compose/ui/graphics/drawscope/a;

    invoke-direct {p5}, Landroidx/compose/ui/graphics/drawscope/a;-><init>()V

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move-object v5, p5

    .line 43
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/graphics/layer/f0;-><init>(Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V

    return-void
.end method

.method public static final synthetic P()Landroid/graphics/Canvas;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/layer/f0;->O:Landroid/graphics/Canvas;

    .line 3
    return-object v0
.end method

.method private final R(I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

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
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 17
    const/4 v1, 0x2

    .line 18
    iget-object v2, p0, Landroidx/compose/ui/graphics/layer/f0;->h:Landroid/graphics/Paint;

    .line 20
    invoke-virtual {p1, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->b()I

    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x0

    .line 32
    if-ne p1, v1, :cond_1

    .line 34
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 36
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f0;->h:Landroid/graphics/Paint;

    .line 38
    invoke-virtual {p1, v2, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 41
    move v3, v2

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 45
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f0;->h:Landroid/graphics/Paint;

    .line 47
    invoke-virtual {p1, v2, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 50
    :goto_0
    invoke-virtual {v0, v3}, Landroidx/compose/ui/graphics/layer/ViewLayer;->g(Z)V

    .line 53
    return-void
.end method

.method private final T()Landroid/graphics/Paint;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->h:Landroid/graphics/Paint;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroid/graphics/Paint;

    .line 7
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->h:Landroid/graphics/Paint;

    .line 12
    :cond_0
    return-object v0
.end method

.method private final V()V
    .locals 7

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->d:Landroidx/compose/ui/graphics/a2;

    .line 3
    sget-object v1, Landroidx/compose/ui/graphics/layer/f0;->O:Landroid/graphics/Canvas;

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/g0;->T()Landroid/graphics/Canvas;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v3, v1}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 23
    move-result-object v1

    .line 24
    iget-object v3, p0, Landroidx/compose/ui/graphics/layer/f0;->b:Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;

    .line 26
    iget-object v4, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 28
    invoke-virtual {v4}, Landroid/view/View;->getDrawingTime()J

    .line 31
    move-result-wide v5

    .line 32
    invoke-virtual {v3, v1, v4, v5, v6}, Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;->a(Landroidx/compose/ui/graphics/z1;Landroid/view/View;J)V

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v2}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    :catch_0
    return-void
.end method

.method private final W()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->v:I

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
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f0;->X()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    :goto_0
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method private final X()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->t:I

    .line 3
    sget-object v1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 11
    move-result v1

    .line 12
    if-ne v0, v1, :cond_1

    .line 14
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->u:Landroidx/compose/ui/graphics/i2;

    .line 16
    if-eqz v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 22
    return v0
.end method

.method private final Y()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f0;->o:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/layer/f0;->d()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    iget-boolean v1, p0, Landroidx/compose/ui/graphics/layer/f0;->q:Z

    .line 15
    if-nez v1, :cond_0

    .line 17
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f0;->g:Landroid/graphics/Rect;

    .line 19
    const/4 v2, 0x0

    .line 20
    iput v2, v1, Landroid/graphics/Rect;->left:I

    .line 22
    iput v2, v1, Landroid/graphics/Rect;->top:I

    .line 24
    iget-object v2, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 26
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 29
    move-result v2

    .line 30
    iput v2, v1, Landroid/graphics/Rect;->right:I

    .line 32
    iget-object v2, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 34
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 37
    move-result v2

    .line 38
    iput v2, v1, Landroid/graphics/Rect;->bottom:I

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v1, 0x0

    .line 42
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 45
    :cond_1
    return-void
.end method

.method private final Z()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f0;->W()Z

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
    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/layer/f0;->R(I)V

    .line 19
    return-void

    .line 20
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->v:I

    .line 22
    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/layer/f0;->R(I)V

    .line 25
    return-void
.end method

.method public static final synthetic b()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/ui/graphics/layer/f0;->N:Z

    .line 3
    return v0
.end method


# virtual methods
.method public A(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->z:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setScaleX(F)V

    .line 8
    return-void
.end method

.method public B(Landroidx/compose/ui/graphics/x4;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/graphics/x4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/layer/f0;->J:Landroidx/compose/ui/graphics/x4;

    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    const/16 v1, 0x1f

    .line 7
    if-lt v0, v1, :cond_0

    .line 9
    sget-object v0, Landroidx/compose/ui/graphics/layer/b1;->a:Landroidx/compose/ui/graphics/layer/b1;

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 13
    invoke-virtual {v0, v1, p1}, Landroidx/compose/ui/graphics/layer/b1;->a(Landroid/view/View;Landroidx/compose/ui/graphics/x4;)V

    .line 16
    :cond_0
    return-void
.end method

.method public C()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->z:F

    .line 3
    return v0
.end method

.method public D(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->A:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setScaleY(F)V

    .line 8
    return-void
.end method

.method public E()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->G:F

    .line 3
    return v0
.end method

.method public F(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->B:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 8
    return-void
.end method

.method public G()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->v:I

    .line 3
    return v0
.end method

.method public H(IIJ)V
    .locals 5

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/f0;->n:J

    .line 3
    invoke-static {v0, v1, p3, p4}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/layer/f0;->d()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f0;->o:Z

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 20
    const/16 v1, 0x20

    .line 22
    shr-long v1, p3, v1

    .line 24
    long-to-int v1, v1

    .line 25
    add-int v2, p1, v1

    .line 27
    const-wide v3, 0xffffffffL

    .line 32
    and-long/2addr v3, p3

    .line 33
    long-to-int v3, v3

    .line 34
    add-int v4, p2, v3

    .line 36
    invoke-virtual {v0, p1, p2, v2, v4}, Landroid/view/View;->layout(IIII)V

    .line 39
    iput-wide p3, p0, Landroidx/compose/ui/graphics/layer/f0;->n:J

    .line 41
    iget-boolean p3, p0, Landroidx/compose/ui/graphics/layer/f0;->x:Z

    .line 43
    if-eqz p3, :cond_3

    .line 45
    iget-object p3, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 47
    int-to-float p4, v1

    .line 48
    const/high16 v0, 0x40000000    # 2.0f

    .line 50
    div-float/2addr p4, v0

    .line 51
    invoke-virtual {p3, p4}, Landroid/view/View;->setPivotX(F)V

    .line 54
    iget-object p3, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 56
    int-to-float p4, v3

    .line 57
    div-float/2addr p4, v0

    .line 58
    invoke-virtual {p3, p4}, Landroid/view/View;->setPivotY(F)V

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget p3, p0, Landroidx/compose/ui/graphics/layer/f0;->l:I

    .line 64
    if-eq p3, p1, :cond_2

    .line 66
    iget-object p4, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 68
    sub-int p3, p1, p3

    .line 70
    invoke-virtual {p4, p3}, Landroid/view/View;->offsetLeftAndRight(I)V

    .line 73
    :cond_2
    iget p3, p0, Landroidx/compose/ui/graphics/layer/f0;->m:I

    .line 75
    if-eq p3, p2, :cond_3

    .line 77
    iget-object p4, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 79
    sub-int p3, p2, p3

    .line 81
    invoke-virtual {p4, p3}, Landroid/view/View;->offsetTopAndBottom(I)V

    .line 84
    :cond_3
    :goto_0
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->l:I

    .line 86
    iput p2, p0, Landroidx/compose/ui/graphics/layer/f0;->m:I

    .line 88
    return-void
.end method

.method public I()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->A:F

    .line 3
    return v0
.end method

.method public J()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/f0;->y:J

    .line 3
    return-wide v0
.end method

.method public K(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/f0;->p:Z

    .line 3
    return-void
.end method

.method public L()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/f0;->c:J

    .line 3
    return-wide v0
.end method

.method public M(J)V
    .locals 6

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/f0;->y:J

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
    if-nez v0, :cond_1

    .line 25
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 27
    const/16 p2, 0x1c

    .line 29
    if-lt p1, p2, :cond_0

    .line 31
    sget-object p1, Landroidx/compose/ui/graphics/layer/z0;->a:Landroidx/compose/ui/graphics/layer/z0;

    .line 33
    iget-object p2, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {p2}, Landroidx/compose/ui/graphics/layer/x0;->a(Landroid/view/View;)V

    .line 41
    return-void

    .line 42
    :cond_0
    const/4 p1, 0x1

    .line 43
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/f0;->x:Z

    .line 45
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 47
    iget-wide v4, p0, Landroidx/compose/ui/graphics/layer/f0;->n:J

    .line 49
    shr-long v3, v4, v3

    .line 51
    long-to-int p2, v3

    .line 52
    int-to-float p2, p2

    .line 53
    const/high16 v0, 0x40000000    # 2.0f

    .line 55
    div-float/2addr p2, v0

    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->setPivotX(F)V

    .line 59
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 61
    iget-wide v3, p0, Landroidx/compose/ui/graphics/layer/f0;->n:J

    .line 63
    and-long/2addr v1, v3

    .line 64
    long-to-int p2, v1

    .line 65
    int-to-float p2, p2

    .line 66
    div-float/2addr p2, v0

    .line 67
    invoke-virtual {p1, p2}, Landroid/view/View;->setPivotY(F)V

    .line 70
    return-void

    .line 71
    :cond_1
    const/4 v0, 0x0

    .line 72
    iput-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f0;->x:Z

    .line 74
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 76
    shr-long v3, p1, v3

    .line 78
    long-to-int v3, v3

    .line 79
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 82
    move-result v3

    .line 83
    invoke-virtual {v0, v3}, Landroid/view/View;->setPivotX(F)V

    .line 86
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 88
    and-long/2addr p1, v1

    .line 89
    long-to-int p1, p1

    .line 90
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 93
    move-result p1

    .line 94
    invoke-virtual {v0, p1}, Landroid/view/View;->setPivotY(F)V

    .line 97
    return-void
.end method

.method public N()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/f0;->F:J

    .line 3
    return-wide v0
.end method

.method public O(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->v:I

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f0;->Z()V

    .line 6
    return-void
.end method

.method public Q(Z)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget-boolean v2, p0, Landroidx/compose/ui/graphics/layer/f0;->q:Z

    .line 7
    if-nez v2, :cond_0

    .line 9
    move v2, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v2, v0

    .line 12
    :goto_0
    iput-boolean v2, p0, Landroidx/compose/ui/graphics/layer/f0;->r:Z

    .line 14
    iput-boolean v1, p0, Landroidx/compose/ui/graphics/layer/f0;->o:Z

    .line 16
    iget-object v2, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 18
    if-eqz p1, :cond_1

    .line 20
    iget-boolean p1, p0, Landroidx/compose/ui/graphics/layer/f0;->q:Z

    .line 22
    if-eqz p1, :cond_1

    .line 24
    move v0, v1

    .line 25
    :cond_1
    invoke-virtual {v2, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 28
    return-void
.end method

.method public final S()Landroidx/compose/ui/graphics/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->d:Landroidx/compose/ui/graphics/a2;

    .line 3
    return-object v0
.end method

.method public U(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->D:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setElevation(F)V

    .line 8
    return-void
.end method

.method public c()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->b:Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 5
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 8
    return-void
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f0;->r:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getClipToOutline()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/f0;->s:J

    .line 3
    return-wide v0
.end method

.method public f(I)V
    .locals 2

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->t:I

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f0;->T()Landroid/graphics/Paint;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroid/graphics/PorterDuffXfermode;

    .line 9
    invoke-static {p1}, Landroidx/compose/ui/graphics/f0;->d(I)Landroid/graphics/PorterDuff$Mode;

    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v1, p1}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 16
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 19
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f0;->Z()V

    .line 22
    return-void
.end method

.method public f0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->D:F

    .line 3
    return v0
.end method

.method public g()Landroidx/compose/ui/graphics/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->u:Landroidx/compose/ui/graphics/i2;

    .line 3
    return-object v0
.end method

.method public getAlpha()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->w:F

    .line 3
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->t:I

    .line 3
    return v0
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f0;->p:Z

    .line 3
    return v0
.end method

.method public j()Landroid/graphics/Matrix;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k(Landroidx/compose/ui/graphics/i2;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/layer/f0;->u:Landroidx/compose/ui/graphics/i2;

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f0;->T()Landroid/graphics/Paint;

    .line 6
    move-result-object v0

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/i2;->a()Landroid/graphics/ColorFilter;

    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 18
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f0;->Z()V

    .line 21
    return-void
.end method

.method public k0()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/f0;->E:J

    .line 3
    return-wide v0
.end method

.method public l()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f0;->K:Z

    .line 3
    return v0
.end method

.method public m()Landroidx/compose/ui/graphics/x4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->J:Landroidx/compose/ui/graphics/x4;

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
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/f0;->E:J

    .line 9
    sget-object v0, Landroidx/compose/ui/graphics/layer/z0;->a:Landroidx/compose/ui/graphics/layer/z0;

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 13
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 16
    move-result p1

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {v1, p1}, Landroidx/compose/ui/graphics/layer/y0;->a(Landroid/view/View;I)V

    .line 23
    :cond_0
    return-void
.end method

.method public n(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->C:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 8
    return-void
.end method

.method public o(Landroid/graphics/Outline;J)V
    .locals 1
    .param p1    # Landroid/graphics/Outline;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 3
    invoke-virtual {p2, p1}, Landroidx/compose/ui/graphics/layer/ViewLayer;->j(Landroid/graphics/Outline;)Z

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/layer/f0;->d()Z

    .line 9
    move-result p2

    .line 10
    const/4 p3, 0x0

    .line 11
    const/4 v0, 0x1

    .line 12
    if-eqz p2, :cond_0

    .line 14
    if-eqz p1, :cond_0

    .line 16
    iget-object p2, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 18
    invoke-virtual {p2, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 21
    iget-boolean p2, p0, Landroidx/compose/ui/graphics/layer/f0;->r:Z

    .line 23
    if-eqz p2, :cond_0

    .line 25
    iput-boolean p3, p0, Landroidx/compose/ui/graphics/layer/f0;->r:Z

    .line 27
    iput-boolean v0, p0, Landroidx/compose/ui/graphics/layer/f0;->o:Z

    .line 29
    :cond_0
    if-eqz p1, :cond_1

    .line 31
    move p3, v0

    .line 32
    :cond_1
    iput-boolean p3, p0, Landroidx/compose/ui/graphics/layer/f0;->q:Z

    .line 34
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
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/f0;->F:J

    .line 9
    sget-object v0, Landroidx/compose/ui/graphics/layer/z0;->a:Landroidx/compose/ui/graphics/layer/z0;

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 13
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 16
    move-result p1

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {v1, p1}, Landroidx/compose/ui/graphics/layer/w0;->a(Landroid/view/View;I)V

    .line 23
    :cond_0
    return-void
.end method

.method public p()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getCameraDistance()F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f0;->f:Landroid/content/res/Resources;

    .line 9
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 12
    move-result-object v1

    .line 13
    iget v1, v1, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 15
    int-to-float v1, v1

    .line 16
    div-float/2addr v0, v1

    .line 17
    return v0
.end method

.method public q(F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f0;->f:Landroid/content/res/Resources;

    .line 5
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 8
    move-result-object v1

    .line 9
    iget v1, v1, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 11
    int-to-float v1, v1

    .line 12
    mul-float/2addr p1, v1

    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setCameraDistance(F)V

    .line 16
    return-void
.end method

.method public r(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->G:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setRotationX(F)V

    .line 8
    return-void
.end method

.method public s(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->H:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setRotationY(F)V

    .line 8
    return-void
.end method

.method public setAlpha(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->w:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 8
    return-void
.end method

.method public t(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/f0;->I:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setRotation(F)V

    .line 8
    return-void
.end method

.method public u()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->C:F

    .line 3
    return v0
.end method

.method public v()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->B:F

    .line 3
    return v0
.end method

.method public w(Landroidx/compose/ui/graphics/z1;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/f0;->Y()V

    .line 4
    invoke-static {p1}, Landroidx/compose/ui/graphics/h0;->e(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/f0;->b:Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;

    .line 16
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 18
    invoke-virtual {v1}, Landroid/view/View;->getDrawingTime()J

    .line 21
    move-result-wide v2

    .line 22
    invoke-virtual {v0, p1, v1, v2, v3}, Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;->a(Landroidx/compose/ui/graphics/z1;Landroid/view/View;J)V

    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/f0;->i:Landroid/graphics/Picture;

    .line 28
    if-eqz p1, :cond_1

    .line 30
    invoke-virtual {v0, p1}, Landroid/graphics/Canvas;->drawPicture(Landroid/graphics/Picture;)V

    .line 33
    :cond_1
    return-void
.end method

.method public x()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->H:F

    .line 3
    return v0
.end method

.method public y()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/f0;->I:F

    .line 3
    return v0
.end method

.method public z(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V
    .locals 18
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
    move-object/from16 v0, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    move-object/from16 v4, p4

    .line 11
    iget-object v5, v1, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 13
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 16
    move-result-object v5

    .line 17
    if-nez v5, :cond_0

    .line 19
    iget-object v5, v1, Landroidx/compose/ui/graphics/layer/f0;->b:Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;

    .line 21
    iget-object v6, v1, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 23
    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    :cond_0
    iget-object v5, v1, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 28
    invoke-virtual {v5, v0, v2, v3, v4}, Landroidx/compose/ui/graphics/layer/ViewLayer;->h(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V

    .line 31
    iget-object v5, v1, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 33
    invoke-virtual {v5}, Landroid/view/View;->isAttachedToWindow()Z

    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_3

    .line 39
    iget-object v5, v1, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 41
    const/4 v6, 0x4

    .line 42
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 45
    iget-object v5, v1, Landroidx/compose/ui/graphics/layer/f0;->e:Landroidx/compose/ui/graphics/layer/ViewLayer;

    .line 47
    const/4 v6, 0x0

    .line 48
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 51
    invoke-direct {v1}, Landroidx/compose/ui/graphics/layer/f0;->V()V

    .line 54
    iget-object v5, v1, Landroidx/compose/ui/graphics/layer/f0;->i:Landroid/graphics/Picture;

    .line 56
    if-eqz v5, :cond_3

    .line 58
    iget-wide v6, v1, Landroidx/compose/ui/graphics/layer/f0;->n:J

    .line 60
    const/16 v8, 0x20

    .line 62
    shr-long v8, v6, v8

    .line 64
    long-to-int v8, v8

    .line 65
    const-wide v9, 0xffffffffL

    .line 70
    and-long/2addr v6, v9

    .line 71
    long-to-int v6, v6

    .line 72
    invoke-virtual {v5, v8, v6}, Landroid/graphics/Picture;->beginRecording(II)Landroid/graphics/Canvas;

    .line 75
    move-result-object v6

    .line 76
    :try_start_0
    iget-object v7, v1, Landroidx/compose/ui/graphics/layer/f0;->k:Landroidx/compose/ui/graphics/a2;

    .line 78
    if-eqz v7, :cond_2

    .line 80
    invoke-virtual {v7}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 83
    move-result-object v8

    .line 84
    invoke-virtual {v8}, Landroidx/compose/ui/graphics/g0;->T()Landroid/graphics/Canvas;

    .line 87
    move-result-object v8

    .line 88
    invoke-virtual {v7}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 91
    move-result-object v9

    .line 92
    invoke-virtual {v9, v6}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V

    .line 95
    invoke-virtual {v7}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 98
    move-result-object v6

    .line 99
    iget-object v9, v1, Landroidx/compose/ui/graphics/layer/f0;->j:Landroidx/compose/ui/graphics/drawscope/a;

    .line 101
    if-eqz v9, :cond_1

    .line 103
    iget-wide v10, v1, Landroidx/compose/ui/graphics/layer/f0;->n:J

    .line 105
    invoke-static {v10, v11}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 108
    move-result-wide v10

    .line 109
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 112
    move-result-object v12

    .line 113
    invoke-interface {v12}, Landroidx/compose/ui/graphics/drawscope/d;->a()Landroidx/compose/ui/unit/e;

    .line 116
    move-result-object v12

    .line 117
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 120
    move-result-object v13

    .line 121
    invoke-interface {v13}, Landroidx/compose/ui/graphics/drawscope/d;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 124
    move-result-object v13

    .line 125
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 128
    move-result-object v14

    .line 129
    invoke-interface {v14}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 132
    move-result-object v14

    .line 133
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 136
    move-result-object v15

    .line 137
    move-object/from16 v16, v7

    .line 139
    move-object/from16 v17, v8

    .line 141
    invoke-interface {v15}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 144
    move-result-wide v7

    .line 145
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 148
    move-result-object v15

    .line 149
    invoke-interface {v15}, Landroidx/compose/ui/graphics/drawscope/d;->i()Landroidx/compose/ui/graphics/layer/c;

    .line 152
    move-result-object v15

    .line 153
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 156
    move-result-object v1

    .line 157
    invoke-interface {v1, v0}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 160
    invoke-interface {v1, v2}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 163
    invoke-interface {v1, v6}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 166
    invoke-interface {v1, v10, v11}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 169
    invoke-interface {v1, v3}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 172
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/g0;->I()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 175
    :try_start_1
    invoke-interface {v4, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 178
    :try_start_2
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/g0;->x()V

    .line 181
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 184
    move-result-object v0

    .line 185
    invoke-interface {v0, v12}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 188
    invoke-interface {v0, v13}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 191
    invoke-interface {v0, v14}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 194
    invoke-interface {v0, v7, v8}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 197
    invoke-interface {v0, v15}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 200
    goto :goto_0

    .line 201
    :catchall_0
    move-exception v0

    .line 202
    goto :goto_1

    .line 203
    :catchall_1
    move-exception v0

    .line 204
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/g0;->x()V

    .line 207
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 210
    move-result-object v1

    .line 211
    invoke-interface {v1, v12}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 214
    invoke-interface {v1, v13}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 217
    invoke-interface {v1, v14}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 220
    invoke-interface {v1, v7, v8}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 223
    invoke-interface {v1, v15}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 226
    throw v0

    .line 227
    :cond_1
    move-object/from16 v16, v7

    .line 229
    move-object/from16 v17, v8

    .line 231
    :goto_0
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 234
    move-result-object v0

    .line 235
    move-object/from16 v1, v17

    .line 237
    invoke-virtual {v0, v1}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V

    .line 240
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 242
    :cond_2
    invoke-virtual {v5}, Landroid/graphics/Picture;->endRecording()V

    .line 245
    return-void

    .line 246
    :goto_1
    invoke-virtual {v5}, Landroid/graphics/Picture;->endRecording()V

    .line 249
    throw v0

    .line 250
    :cond_3
    return-void
.end method
