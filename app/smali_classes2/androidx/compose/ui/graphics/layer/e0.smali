.class public final Landroidx/compose/ui/graphics/layer/e0;
.super Ljava/lang/Object;
.source "GraphicsLayerV29.android.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/layer/d;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1d
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nGraphicsLayerV29.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerV29.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV29\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,298:1\n1#2:299\n278#3:300\n65#4:301\n69#4:304\n60#5:302\n70#5:305\n85#5:308\n90#5:310\n23#6:303\n23#6:306\n54#7:307\n59#7:309\n45#8,5:311\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerV29.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV29\n*L\n86#1:300\n89#1:301\n90#1:304\n89#1:302\n90#1:305\n222#1:308\n222#1:310\n89#1:303\n90#1:306\n222#1:307\n222#1:309\n243#1:311,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001b\u0010\u0010\u001a\u00020\n*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u000cJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\'\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J!\u0010$\u001a\u00020\n2\u0008\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008$\u0010%J@\u00100\u001a\u00020\n2\u0006\u0010\'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\n0,\u00a2\u0006\u0002\u0008.H\u0016\u00a2\u0006\u0004\u00080\u00101J\u0017\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202H\u0016\u00a2\u0006\u0004\u00084\u00105J\u000f\u00107\u001a\u000206H\u0016\u00a2\u0006\u0004\u00087\u00108J\u000f\u00109\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00089\u0010\u000cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010:\u001a\u0004\u0008;\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0014\u0010B\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0016\u0010\u001e\u001a\u00020C8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010:R\u0018\u0010G\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0018\u0010J\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0016\u0010M\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR*\u0010U\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00087\u0010P\u001a\u0004\u0008Q\u0010R\"\u0004\u0008S\u0010TR*\u0010[\u001a\u00020V2\u0006\u0010O\u001a\u00020V8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008W\u0010X\u001a\u0004\u0008H\u0010Y\"\u0004\u0008D\u0010ZR.\u0010a\u001a\u0004\u0018\u00010\\2\u0008\u0010O\u001a\u0004\u0018\u00010\\8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008]\u0010^\u001a\u0004\u0008E\u0010_\"\u0004\u0008W\u0010`R*\u0010f\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008c\u0010:\u001a\u0004\u0008:\u0010<\"\u0004\u0008d\u0010eR*\u0010j\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008g\u0010P\u001a\u0004\u0008h\u0010R\"\u0004\u0008i\u0010TR*\u0010l\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010P\u001a\u0004\u0008X\u0010R\"\u0004\u0008k\u0010TR*\u0010o\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008m\u0010P\u001a\u0004\u0008n\u0010R\"\u0004\u0008P\u0010TR*\u0010r\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008p\u0010P\u001a\u0004\u0008q\u0010R\"\u0004\u0008g\u0010TR*\u0010v\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008s\u0010P\u001a\u0004\u0008t\u0010R\"\u0004\u0008u\u0010TR*\u0010{\u001a\u00020w2\u0006\u0010O\u001a\u00020w8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008x\u0010:\u001a\u0004\u0008y\u0010<\"\u0004\u0008z\u0010eR*\u0010\u007f\u001a\u00020w2\u0006\u0010O\u001a\u00020w8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008|\u0010:\u001a\u0004\u0008}\u0010<\"\u0004\u0008~\u0010eR,\u0010\u0081\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e\u00a2\u0006\u0013\n\u0004\u0008q\u0010P\u001a\u0005\u0008\u0080\u0001\u0010R\"\u0004\u0008s\u0010TR+\u0010\u0082\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008n\u0010P\u001a\u0004\u0008\u001b\u0010R\"\u0004\u0008x\u0010TR+\u0010\u0083\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00084\u0010P\u001a\u0004\u0008\u001c\u0010R\"\u0004\u0008|\u0010TR+\u0010\u0084\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010P\u001a\u0004\u0008m\u0010R\"\u0004\u0008p\u0010TR-\u0010\u0087\u0001\u001a\u00020\u00162\u0006\u0010O\u001a\u00020\u00168\u0016@VX\u0096\u000e\u00a2\u0006\u0014\n\u0004\u0008\u001c\u0010L\u001a\u0004\u0008>\u0010\u0018\"\u0006\u0008\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u0088\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010LR\u0017\u0010\u0089\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008i\u0010LR6\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008a\u00012\t\u0010O\u001a\u0005\u0018\u00010\u008a\u00018\u0016@VX\u0096\u000e\u00a2\u0006\u0017\n\u0006\u0008\u008b\u0001\u0010\u008c\u0001\u001a\u0005\u0008c\u0010\u008d\u0001\"\u0006\u0008\u008b\u0001\u0010\u008e\u0001R,\u0010\u000f\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020\u000e8\u0016@VX\u0096\u000e\u00a2\u0006\u0014\n\u0004\u0008h\u0010X\u001a\u0005\u0008\u0090\u0001\u0010Y\"\u0005\u0008\u0091\u0001\u0010ZR%\u0010\u0093\u0001\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0014\n\u0004\u0008k\u0010L\u001a\u0004\u0008K\u0010\u0018\"\u0006\u0008\u0092\u0001\u0010\u0086\u0001R\u0016\u0010\u0095\u0001\u001a\u00020\u00168VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u0094\u0001\u0010\u0018R\u0015\u0010\u0096\u0001\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008@\u0010<\u00a8\u0006\u0097\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/layer/e0;",
        "Landroidx/compose/ui/graphics/layer/d;",
        "",
        "ownerId",
        "Landroidx/compose/ui/graphics/a2;",
        "canvasHolder",
        "Landroidx/compose/ui/graphics/drawscope/a;",
        "canvasDrawScope",
        "<init>",
        "(JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V",
        "",
        "b",
        "()V",
        "Landroid/graphics/RenderNode;",
        "Landroidx/compose/ui/graphics/layer/b;",
        "compositingStrategy",
        "P",
        "(Landroid/graphics/RenderNode;I)V",
        "V",
        "Landroid/graphics/Paint;",
        "R",
        "()Landroid/graphics/Paint;",
        "",
        "S",
        "()Z",
        "T",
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
        "J",
        "L",
        "()J",
        "Landroidx/compose/ui/graphics/a2;",
        "d",
        "Landroidx/compose/ui/graphics/drawscope/a;",
        "e",
        "Landroid/graphics/RenderNode;",
        "renderNode",
        "Lo0/n;",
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
        "",
        "value",
        "F",
        "getAlpha",
        "()F",
        "setAlpha",
        "(F)V",
        "alpha",
        "Landroidx/compose/ui/graphics/n1;",
        "k",
        "I",
        "()I",
        "(I)V",
        "blendMode",
        "Landroidx/compose/ui/graphics/i2;",
        "l",
        "Landroidx/compose/ui/graphics/i2;",
        "()Landroidx/compose/ui/graphics/i2;",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "colorFilter",
        "Lo0/g;",
        "m",
        "M",
        "(J)V",
        "pivotOffset",
        "n",
        "C",
        "A",
        "scaleX",
        "D",
        "scaleY",
        "p",
        "v",
        "translationX",
        "q",
        "u",
        "translationY",
        "r",
        "f0",
        "U",
        "shadowElevation",
        "Landroidx/compose/ui/graphics/h2;",
        "s",
        "k0",
        "m0",
        "ambientShadowColor",
        "t",
        "N",
        "o0",
        "spotShadowColor",
        "E",
        "rotationX",
        "rotationY",
        "rotationZ",
        "cameraDistance",
        "Q",
        "(Z)V",
        "clip",
        "clipToBounds",
        "clipToOutline",
        "Landroidx/compose/ui/graphics/x4;",
        "B",
        "Landroidx/compose/ui/graphics/x4;",
        "()Landroidx/compose/ui/graphics/x4;",
        "(Landroidx/compose/ui/graphics/x4;)V",
        "renderEffect",
        "G",
        "O",
        "K",
        "isInvalidated",
        "a",
        "hasDisplayList",
        "layerId",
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
        "SMAP\nGraphicsLayerV29.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerV29.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV29\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,298:1\n1#2:299\n278#3:300\n65#4:301\n69#4:304\n60#5:302\n70#5:305\n85#5:308\n90#5:310\n23#6:303\n23#6:306\n54#7:307\n59#7:309\n45#8,5:311\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerV29.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV29\n*L\n86#1:300\n89#1:301\n90#1:304\n89#1:302\n90#1:305\n222#1:308\n222#1:310\n89#1:303\n90#1:306\n222#1:307\n222#1:309\n243#1:311,5\n*E\n"
    }
.end annotation


# static fields
.field public static final E:I = 0x8


# instance fields
.field private A:Z

.field private B:Landroidx/compose/ui/graphics/x4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private C:I

.field private D:Z

.field private final b:J

.field private final c:Landroidx/compose/ui/graphics/a2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/graphics/drawscope/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroid/graphics/RenderNode;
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

.field private j:F

.field private k:I

.field private l:Landroidx/compose/ui/graphics/i2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private m:J

.field private n:F

.field private o:F

.field private p:F

.field private q:F

.field private r:F

.field private s:J

.field private t:J

.field private u:F

.field private v:F

.field private w:F

.field private x:F

.field private y:Z

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V
    .locals 0
    .param p3    # Landroidx/compose/ui/graphics/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/drawscope/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/e0;->b:J

    .line 3
    iput-object p3, p0, Landroidx/compose/ui/graphics/layer/e0;->c:Landroidx/compose/ui/graphics/a2;

    .line 4
    iput-object p4, p0, Landroidx/compose/ui/graphics/layer/e0;->d:Landroidx/compose/ui/graphics/drawscope/a;

    .line 5
    const-string p1, "graphicsLayer"

    invoke-static {p1}, Landroidx/compose/foundation/w6;->a(Ljava/lang/String;)Landroid/graphics/RenderNode;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 6
    sget-object p2, Lo0/n;->b:Lo0/n$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    invoke-static {}, Lo0/n;->b()J

    move-result-wide p2

    .line 8
    iput-wide p2, p0, Landroidx/compose/ui/graphics/layer/e0;->f:J

    const/4 p2, 0x0

    .line 9
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/layer/d0;->a(Landroid/graphics/RenderNode;Z)Z

    .line 10
    sget-object p2, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->a()I

    move-result p3

    .line 12
    invoke-direct {p0, p1, p3}, Landroidx/compose/ui/graphics/layer/e0;->P(Landroid/graphics/RenderNode;I)V

    const/high16 p1, 0x3f800000    # 1.0f

    .line 13
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->j:F

    .line 14
    sget-object p3, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    move-result p3

    .line 16
    iput p3, p0, Landroidx/compose/ui/graphics/layer/e0;->k:I

    .line 17
    sget-object p3, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Lo0/g;->b()J

    move-result-wide p3

    .line 19
    iput-wide p3, p0, Landroidx/compose/ui/graphics/layer/e0;->m:J

    .line 20
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->n:F

    .line 21
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->o:F

    .line 22
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    move-result-wide p3

    .line 24
    iput-wide p3, p0, Landroidx/compose/ui/graphics/layer/e0;->s:J

    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    move-result-wide p3

    .line 27
    iput-wide p3, p0, Landroidx/compose/ui/graphics/layer/e0;->t:J

    const/high16 p1, 0x41000000    # 8.0f

    .line 28
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->x:F

    .line 29
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->a()I

    move-result p1

    .line 31
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->C:I

    const/4 p1, 0x1

    .line 32
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/e0;->D:Z

    return-void
.end method

.method public synthetic constructor <init>(JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    .line 33
    new-instance p3, Landroidx/compose/ui/graphics/a2;

    invoke-direct {p3}, Landroidx/compose/ui/graphics/a2;-><init>()V

    :cond_0
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_1

    .line 34
    new-instance p4, Landroidx/compose/ui/graphics/drawscope/a;

    invoke-direct {p4}, Landroidx/compose/ui/graphics/drawscope/a;-><init>()V

    .line 35
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/layer/e0;-><init>(JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V

    return-void
.end method

.method private final P(Landroid/graphics/RenderNode;I)V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->c()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne p2, v1, :cond_0

    .line 13
    iget-object p2, p0, Landroidx/compose/ui/graphics/layer/e0;->g:Landroid/graphics/Paint;

    .line 15
    invoke-static {p1, v2, p2}, Landroidx/compose/ui/graphics/layer/o;->a(Landroid/graphics/RenderNode;ZLandroid/graphics/Paint;)Z

    .line 18
    invoke-static {p1, v2}, Landroidx/compose/ui/graphics/layer/p;->a(Landroid/graphics/RenderNode;Z)Z

    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->b()I

    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x0

    .line 30
    if-ne p2, v0, :cond_1

    .line 32
    iget-object p2, p0, Landroidx/compose/ui/graphics/layer/e0;->g:Landroid/graphics/Paint;

    .line 34
    invoke-static {p1, v1, p2}, Landroidx/compose/ui/graphics/layer/o;->a(Landroid/graphics/RenderNode;ZLandroid/graphics/Paint;)Z

    .line 37
    invoke-static {p1, v1}, Landroidx/compose/ui/graphics/layer/p;->a(Landroid/graphics/RenderNode;Z)Z

    .line 40
    return-void

    .line 41
    :cond_1
    iget-object p2, p0, Landroidx/compose/ui/graphics/layer/e0;->g:Landroid/graphics/Paint;

    .line 43
    invoke-static {p1, v1, p2}, Landroidx/compose/ui/graphics/layer/o;->a(Landroid/graphics/RenderNode;ZLandroid/graphics/Paint;)Z

    .line 46
    invoke-static {p1, v2}, Landroidx/compose/ui/graphics/layer/p;->a(Landroid/graphics/RenderNode;Z)Z

    .line 49
    return-void
.end method

.method private final R()Landroid/graphics/Paint;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->g:Landroid/graphics/Paint;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroid/graphics/Paint;

    .line 7
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->g:Landroid/graphics/Paint;

    .line 12
    :cond_0
    return-object v0
.end method

.method private final S()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->C:I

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
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/e0;->T()Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 21
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->B:Landroidx/compose/ui/graphics/x4;

    .line 23
    if-eqz v0, :cond_1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    return v0

    .line 28
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 29
    return v0
.end method

.method private final T()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->k:I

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
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->l:Landroidx/compose/ui/graphics/i2;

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

.method private final V()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/e0;->S()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/layer/b;->b:Landroidx/compose/ui/graphics/layer/b$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/layer/b;->c()I

    .line 17
    move-result v1

    .line 18
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/graphics/layer/e0;->P(Landroid/graphics/RenderNode;I)V

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 24
    iget v1, p0, Landroidx/compose/ui/graphics/layer/e0;->C:I

    .line 26
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/graphics/layer/e0;->P(Landroid/graphics/RenderNode;I)V

    .line 29
    return-void
.end method

.method private final b()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/e0;->y:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-boolean v3, p0, Landroidx/compose/ui/graphics/layer/e0;->i:Z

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
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/e0;->i:Z

    .line 18
    if-eqz v0, :cond_1

    .line 20
    move v1, v2

    .line 21
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/e0;->z:Z

    .line 23
    if-eq v3, v0, :cond_2

    .line 25
    iput-boolean v3, p0, Landroidx/compose/ui/graphics/layer/e0;->z:Z

    .line 27
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 29
    invoke-static {v0, v3}, Landroidx/compose/ui/graphics/layer/d0;->a(Landroid/graphics/RenderNode;Z)Z

    .line 32
    :cond_2
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/e0;->A:Z

    .line 34
    if-eq v1, v0, :cond_3

    .line 36
    iput-boolean v1, p0, Landroidx/compose/ui/graphics/layer/e0;->A:Z

    .line 38
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 40
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/layer/h;->a(Landroid/graphics/RenderNode;Z)Z

    .line 43
    :cond_3
    return-void
.end method


# virtual methods
.method public A(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->n:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/m;->a(Landroid/graphics/RenderNode;F)Z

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
    iput-object p1, p0, Landroidx/compose/ui/graphics/layer/e0;->B:Landroidx/compose/ui/graphics/x4;

    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    const/16 v1, 0x1f

    .line 7
    if-lt v0, v1, :cond_0

    .line 9
    sget-object v0, Landroidx/compose/ui/graphics/layer/t0;->a:Landroidx/compose/ui/graphics/layer/t0;

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 13
    invoke-virtual {v0, v1, p1}, Landroidx/compose/ui/graphics/layer/t0;->a(Landroid/graphics/RenderNode;Landroidx/compose/ui/graphics/x4;)V

    .line 16
    :cond_0
    return-void
.end method

.method public C()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->n:F

    .line 3
    return v0
.end method

.method public D(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->o:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/r;->a(Landroid/graphics/RenderNode;F)Z

    .line 8
    return-void
.end method

.method public E()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->u:F

    .line 3
    return v0
.end method

.method public F(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->p:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/y;->a(Landroid/graphics/RenderNode;F)Z

    .line 8
    return-void
.end method

.method public G()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->C:I

    .line 3
    return v0
.end method

.method public H(IIJ)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 3
    const/16 v1, 0x20

    .line 5
    shr-long v1, p3, v1

    .line 7
    long-to-int v1, v1

    .line 8
    add-int/2addr v1, p1

    .line 9
    const-wide v2, 0xffffffffL

    .line 14
    and-long/2addr v2, p3

    .line 15
    long-to-int v2, v2

    .line 16
    add-int/2addr v2, p2

    .line 17
    invoke-static {v0, p1, p2, v1, v2}, Landroidx/compose/foundation/s6;->a(Landroid/graphics/RenderNode;IIII)Z

    .line 20
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 23
    move-result-wide p1

    .line 24
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/e0;->f:J

    .line 26
    return-void
.end method

.method public I()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->o:F

    .line 3
    return v0
.end method

.method public J()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/e0;->m:J

    .line 3
    return-wide v0
.end method

.method public K(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/e0;->D:Z

    .line 3
    return-void
.end method

.method public L()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/e0;->b:J

    .line 3
    return-wide v0
.end method

.method public M(J)V
    .locals 4

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/e0;->m:J

    .line 3
    const-wide v0, 0x7fffffff7fffffffL

    .line 8
    and-long/2addr v0, p1

    .line 9
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 14
    cmp-long v0, v0, v2

    .line 16
    if-nez v0, :cond_0

    .line 18
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 20
    invoke-static {p1}, Landroidx/compose/ui/graphics/layer/s;->a(Landroid/graphics/RenderNode;)Z

    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 26
    const/16 v1, 0x20

    .line 28
    shr-long v1, p1, v1

    .line 30
    long-to-int v1, v1

    .line 31
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    move-result v1

    .line 35
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/layer/t;->a(Landroid/graphics/RenderNode;F)Z

    .line 38
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 40
    const-wide v1, 0xffffffffL

    .line 45
    and-long/2addr p1, v1

    .line 46
    long-to-int p1, p1

    .line 47
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 50
    move-result p1

    .line 51
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/u;->a(Landroid/graphics/RenderNode;F)Z

    .line 54
    return-void
.end method

.method public N()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/e0;->t:J

    .line 3
    return-wide v0
.end method

.method public O(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->C:I

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/e0;->V()V

    .line 6
    return-void
.end method

.method public Q(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/e0;->y:Z

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/e0;->b()V

    .line 6
    return-void
.end method

.method public U(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->r:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/w;->a(Landroid/graphics/RenderNode;F)Z

    .line 8
    return-void
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/layer/i;->a(Landroid/graphics/RenderNode;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/layer/n;->a(Landroid/graphics/RenderNode;)V

    .line 6
    return-void
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/e0;->y:Z

    .line 3
    return v0
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/layer/g;->a(Landroid/graphics/RenderNode;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public f(I)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->k:I

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/e0;->R()Landroid/graphics/Paint;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1}, Landroidx/compose/ui/graphics/f0;->b(I)Landroid/graphics/BlendMode;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/x5;->a(Landroid/graphics/Paint;Landroid/graphics/BlendMode;)V

    .line 14
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/e0;->V()V

    .line 17
    return-void
.end method

.method public f0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->r:F

    .line 3
    return v0
.end method

.method public g()Landroidx/compose/ui/graphics/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->l:Landroidx/compose/ui/graphics/i2;

    .line 3
    return-object v0
.end method

.method public getAlpha()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->j:F

    .line 3
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->k:I

    .line 3
    return v0
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/layer/e0;->D:Z

    .line 3
    return v0
.end method

.method public j()Landroid/graphics/Matrix;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->h:Landroid/graphics/Matrix;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroid/graphics/Matrix;

    .line 7
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->h:Landroid/graphics/Matrix;

    .line 12
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 14
    invoke-static {v1, v0}, Landroidx/compose/ui/graphics/layer/k;->a(Landroid/graphics/RenderNode;Landroid/graphics/Matrix;)V

    .line 17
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
    iput-object p1, p0, Landroidx/compose/ui/graphics/layer/e0;->l:Landroidx/compose/ui/graphics/i2;

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/e0;->R()Landroid/graphics/Paint;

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
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/e0;->V()V

    .line 21
    return-void
.end method

.method public k0()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/layer/e0;->s:J

    .line 3
    return-wide v0
.end method

.method public m()Landroidx/compose/ui/graphics/x4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->B:Landroidx/compose/ui/graphics/x4;

    .line 3
    return-object v0
.end method

.method public m0(J)V
    .locals 1

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/e0;->s:J

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/x;->a(Landroid/graphics/RenderNode;I)Z

    .line 12
    return-void
.end method

.method public n(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->q:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/c0;->a(Landroid/graphics/RenderNode;F)Z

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
    iget-object p2, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {p2, p1}, Landroidx/compose/ui/graphics/layer/l;->a(Landroid/graphics/RenderNode;Landroid/graphics/Outline;)Z

    .line 6
    if-eqz p1, :cond_0

    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/e0;->i:Z

    .line 13
    invoke-direct {p0}, Landroidx/compose/ui/graphics/layer/e0;->b()V

    .line 16
    return-void
.end method

.method public o0(J)V
    .locals 1

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/graphics/layer/e0;->t:J

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 8
    move-result p1

    .line 9
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/b0;->a(Landroid/graphics/RenderNode;I)Z

    .line 12
    return-void
.end method

.method public p()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->x:F

    .line 3
    return v0
.end method

.method public q(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->x:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/v;->a(Landroid/graphics/RenderNode;F)Z

    .line 8
    return-void
.end method

.method public r(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->u:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/q;->a(Landroid/graphics/RenderNode;F)Z

    .line 8
    return-void
.end method

.method public s(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->v:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/z;->a(Landroid/graphics/RenderNode;F)Z

    .line 8
    return-void
.end method

.method public setAlpha(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->j:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/j;->a(Landroid/graphics/RenderNode;F)Z

    .line 8
    return-void
.end method

.method public t(F)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/layer/e0;->w:F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/a0;->a(Landroid/graphics/RenderNode;F)Z

    .line 8
    return-void
.end method

.method public u()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->q:F

    .line 3
    return v0
.end method

.method public v()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->p:F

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
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 7
    invoke-static {p1, v0}, Landroidx/compose/foundation/v6;->a(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 10
    return-void
.end method

.method public x()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->v:F

    .line 3
    return v0
.end method

.method public y()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/layer/e0;->w:F

    .line 3
    return v0
.end method

.method public z(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V
    .locals 4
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
    iget-object v0, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/t6;->a(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    iget-object v1, p0, Landroidx/compose/ui/graphics/layer/e0;->c:Landroidx/compose/ui/graphics/a2;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/g0;->T()Landroid/graphics/Canvas;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v3, v0}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V

    .line 24
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 27
    move-result-object v0

    .line 28
    iget-object v3, p0, Landroidx/compose/ui/graphics/layer/e0;->d:Landroidx/compose/ui/graphics/drawscope/a;

    .line 30
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/drawscope/a;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 33
    move-result-object v3

    .line 34
    invoke-interface {v3, p1}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 37
    invoke-interface {v3, p2}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 40
    invoke-interface {v3, p3}, Landroidx/compose/ui/graphics/drawscope/d;->k(Landroidx/compose/ui/graphics/layer/c;)V

    .line 43
    iget-wide p1, p0, Landroidx/compose/ui/graphics/layer/e0;->f:J

    .line 45
    invoke-interface {v3, p1, p2}, Landroidx/compose/ui/graphics/drawscope/d;->h(J)V

    .line 48
    invoke-interface {v3, v0}, Landroidx/compose/ui/graphics/drawscope/d;->l(Landroidx/compose/ui/graphics/z1;)V

    .line 51
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/e0;->d:Landroidx/compose/ui/graphics/drawscope/a;

    .line 53
    invoke-interface {p4, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1, v2}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    iget-object p1, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 65
    invoke-static {p1}, Landroidx/compose/foundation/u6;->a(Landroid/graphics/RenderNode;)V

    .line 68
    const/4 p1, 0x0

    .line 69
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/layer/e0;->D:Z

    .line 71
    return-void

    .line 72
    :catchall_0
    move-exception p1

    .line 73
    iget-object p2, p0, Landroidx/compose/ui/graphics/layer/e0;->e:Landroid/graphics/RenderNode;

    .line 75
    invoke-static {p2}, Landroidx/compose/foundation/u6;->a(Landroid/graphics/RenderNode;)V

    .line 78
    throw p1
.end method
