.class public final Landroidx/compose/ui/platform/l4;
.super Ljava/lang/Object;
.source "RenderNodeApi29.android.kt"

# interfaces
.implements Landroidx/compose/ui/platform/u1;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1d
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRenderNodeApi29.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeApi29.android.kt\nandroidx/compose/ui/platform/RenderNodeApi29\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,319:1\n1#2:320\n45#3,5:321\n*S KotlinDebug\n*F\n+ 1 RenderNodeApi29.android.kt\nandroidx/compose/ui/platform/RenderNodeApi29\n*L\n248#1:321,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0002\u0008\t\n\u0002\u0010\u0007\n\u0002\u0008:\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u0006*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u000bJ\u000f\u0010\u0016\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u000bJ\u0019\u0010\u0019\u001a\u00020\u00062\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ/\u0010 \u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008%\u0010$J5\u0010-\u001a\u00020\u00062\u0006\u0010\'\u001a\u00020&2\u0008\u0010)\u001a\u0004\u0018\u00010(2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00060*H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/H\u0016\u00a2\u0006\u0004\u00081\u00102J\u0017\u00103\u001a\u00020\u00062\u0006\u00100\u001a\u00020/H\u0016\u00a2\u0006\u0004\u00083\u00102J\u0017\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0016\u00a2\u0006\u0004\u00086\u00107J\u0017\u00109\u001a\u00020\t2\u0006\u00108\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u00089\u0010:J\u000f\u0010<\u001a\u00020;H\u0016\u00a2\u0006\u0004\u0008<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008>\u0010\u0008R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008?\u0010@\u001a\u0004\u0008A\u0010BR\u0014\u0010E\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010GR\u0016\u0010K\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008I\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR*\u0010T\u001a\u00020O2\u0006\u0010P\u001a\u00020O8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008Q\u0010J\u001a\u0004\u0008R\u0010S\"\u0004\u0008Q\u0010$R.\u0010[\u001a\u0004\u0018\u00010U2\u0008\u0010P\u001a\u0004\u0018\u00010U8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008V\u0010W\u001a\u0004\u0008V\u0010X\"\u0004\u0008Y\u0010ZR\u0014\u0010_\u001a\u00020\\8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008]\u0010^R\u0014\u0010\u001c\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010SR\u0014\u0010\u001d\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010SR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008a\u0010SR\u0014\u0010\u001f\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010SR\u0014\u0010c\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008b\u0010SR\u0014\u0010e\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010SR$\u0010k\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008g\u0010h\"\u0004\u0008i\u0010jR$\u0010m\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008J\u0010h\"\u0004\u0008l\u0010jR$\u0010p\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008n\u0010h\"\u0004\u0008o\u0010jR$\u0010s\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008q\u0010h\"\u0004\u0008r\u0010jR$\u0010v\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008t\u0010h\"\u0004\u0008u\u0010jR$\u0010y\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020\u001b8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008w\u0010S\"\u0004\u0008x\u0010$R$\u0010|\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020\u001b8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008z\u0010S\"\u0004\u0008{\u0010$R$\u0010\u007f\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008}\u0010h\"\u0004\u0008~\u0010jR\'\u0010\u0082\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0080\u0001\u0010h\"\u0005\u0008\u0081\u0001\u0010jR\'\u0010\u0085\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0083\u0001\u0010h\"\u0005\u0008\u0084\u0001\u0010jR\'\u0010\u0088\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0086\u0001\u0010h\"\u0005\u0008\u0087\u0001\u0010jR\'\u0010\u008b\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0089\u0001\u0010h\"\u0005\u0008\u008a\u0001\u0010jR\'\u0010\u008e\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u008c\u0001\u0010h\"\u0005\u0008\u008d\u0001\u0010jR(\u0010\u0092\u0001\u001a\u00020\t2\u0006\u0010P\u001a\u00020\t8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u008f\u0001\u0010\u000b\"\u0006\u0008\u0090\u0001\u0010\u0091\u0001R\'\u0010\u0094\u0001\u001a\u00020\t2\u0006\u0010P\u001a\u00020\t8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0004\u0008I\u0010\u000b\"\u0006\u0008\u0093\u0001\u0010\u0091\u0001R\'\u0010\u0097\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0095\u0001\u0010h\"\u0005\u0008\u0096\u0001\u0010jR-\u0010\u009c\u0001\u001a\u0004\u0018\u00010F2\u0008\u0010P\u001a\u0004\u0018\u00010F8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0098\u0001\u0010\u0099\u0001\"\u0006\u0008\u009a\u0001\u0010\u009b\u0001R&\u0010\u0012\u001a\u00020\u00112\u0006\u0010P\u001a\u00020\u00118V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u009d\u0001\u0010S\"\u0005\u0008\u009e\u0001\u0010$R\u0015\u0010\u009f\u0001\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008?\u0010\u000b\u00a8\u0006\u00a0\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/platform/l4;",
        "Landroidx/compose/ui/platform/u1;",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "ownerView",
        "<init>",
        "(Landroidx/compose/ui/platform/AndroidComposeView;)V",
        "",
        "k0",
        "()V",
        "",
        "i0",
        "()Z",
        "j0",
        "Landroidx/compose/ui/graphics/a4;",
        "h0",
        "()Landroidx/compose/ui/graphics/a4;",
        "Landroid/graphics/RenderNode;",
        "Landroidx/compose/ui/graphics/y2;",
        "compositingStrategy",
        "d0",
        "(Landroid/graphics/RenderNode;I)V",
        "g0",
        "f0",
        "Landroid/graphics/Outline;",
        "outline",
        "S",
        "(Landroid/graphics/Outline;)V",
        "",
        "left",
        "top",
        "right",
        "bottom",
        "W",
        "(IIII)Z",
        "offset",
        "P",
        "(I)V",
        "w",
        "Landroidx/compose/ui/graphics/a2;",
        "canvasHolder",
        "Landroidx/compose/ui/graphics/d4;",
        "clipPath",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/z1;",
        "drawBlock",
        "a0",
        "(Landroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/d4;Lkotlin/jvm/functions/Function1;)V",
        "Landroid/graphics/Matrix;",
        "matrix",
        "O",
        "(Landroid/graphics/Matrix;)V",
        "U",
        "Landroid/graphics/Canvas;",
        "canvas",
        "j",
        "(Landroid/graphics/Canvas;)V",
        "hasOverlappingRendering",
        "N",
        "(Z)Z",
        "Landroidx/compose/ui/platform/v1;",
        "L",
        "()Landroidx/compose/ui/platform/v1;",
        "c",
        "a",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "e0",
        "()Landroidx/compose/ui/platform/AndroidComposeView;",
        "b",
        "Landroid/graphics/RenderNode;",
        "renderNode",
        "Landroidx/compose/ui/graphics/x4;",
        "Landroidx/compose/ui/graphics/x4;",
        "internalRenderEffect",
        "d",
        "I",
        "internalCompositingStrategy",
        "e",
        "Landroidx/compose/ui/graphics/a4;",
        "layerPaint",
        "Landroidx/compose/ui/graphics/n1;",
        "value",
        "f",
        "h",
        "()I",
        "blendMode",
        "Landroidx/compose/ui/graphics/i2;",
        "g",
        "Landroidx/compose/ui/graphics/i2;",
        "()Landroidx/compose/ui/graphics/i2;",
        "k",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "colorFilter",
        "",
        "i",
        "()J",
        "uniqueId",
        "H",
        "G",
        "getWidth",
        "width",
        "getHeight",
        "height",
        "",
        "C",
        "()F",
        "A",
        "(F)V",
        "scaleX",
        "D",
        "scaleY",
        "v",
        "F",
        "translationX",
        "u",
        "n",
        "translationY",
        "c0",
        "o",
        "elevation",
        "X",
        "Z",
        "ambientShadowColor",
        "Y",
        "b0",
        "spotShadowColor",
        "y",
        "t",
        "rotationZ",
        "E",
        "r",
        "rotationX",
        "x",
        "s",
        "rotationY",
        "p",
        "q",
        "cameraDistance",
        "z",
        "Q",
        "pivotX",
        "J",
        "R",
        "pivotY",
        "M",
        "T",
        "(Z)V",
        "clipToOutline",
        "l",
        "clipToBounds",
        "getAlpha",
        "setAlpha",
        "alpha",
        "m",
        "()Landroidx/compose/ui/graphics/x4;",
        "B",
        "(Landroidx/compose/ui/graphics/x4;)V",
        "renderEffect",
        "V",
        "K",
        "hasDisplayList",
        "ui"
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
        "SMAP\nRenderNodeApi29.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeApi29.android.kt\nandroidx/compose/ui/platform/RenderNodeApi29\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,319:1\n1#2:320\n45#3,5:321\n*S KotlinDebug\n*F\n+ 1 RenderNodeApi29.android.kt\nandroidx/compose/ui/platform/RenderNodeApi29\n*L\n248#1:321,5\n*E\n"
    }
.end annotation


# static fields
.field public static final h:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/platform/AndroidComposeView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroid/graphics/RenderNode;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/graphics/x4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:I

.field private e:Landroidx/compose/ui/graphics/a4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:I

.field private g:Landroidx/compose/ui/graphics/i2;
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

.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/platform/AndroidComposeView;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/l4;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 6
    const-string p1, "Compose"

    .line 8
    invoke-static {p1}, Landroidx/compose/foundation/w6;->a(Ljava/lang/String;)Landroid/graphics/RenderNode;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 14
    sget-object p1, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->a()I

    .line 22
    move-result p1

    .line 23
    iput p1, p0, Landroidx/compose/ui/platform/l4;->d:I

    .line 25
    sget-object p1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 33
    move-result p1

    .line 34
    iput p1, p0, Landroidx/compose/ui/platform/l4;->f:I

    .line 36
    return-void
.end method

.method private final d0(Landroid/graphics/RenderNode;I)V
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->c()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne p2, v1, :cond_1

    .line 14
    iget-object p2, p0, Landroidx/compose/ui/platform/l4;->e:Landroidx/compose/ui/graphics/a4;

    .line 16
    if-eqz p2, :cond_0

    .line 18
    invoke-static {p2}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 21
    move-result-object v2

    .line 22
    :cond_0
    invoke-static {p1, v3, v2}, Landroidx/compose/ui/graphics/layer/o;->a(Landroid/graphics/RenderNode;ZLandroid/graphics/Paint;)Z

    .line 25
    invoke-static {p1, v3}, Landroidx/compose/ui/graphics/layer/p;->a(Landroid/graphics/RenderNode;Z)Z

    .line 28
    return-void

    .line 29
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->b()I

    .line 35
    move-result v0

    .line 36
    const/4 v1, 0x0

    .line 37
    if-ne p2, v0, :cond_2

    .line 39
    invoke-static {p1, v1, v2}, Landroidx/compose/ui/graphics/layer/o;->a(Landroid/graphics/RenderNode;ZLandroid/graphics/Paint;)Z

    .line 42
    invoke-static {p1, v1}, Landroidx/compose/ui/graphics/layer/p;->a(Landroid/graphics/RenderNode;Z)Z

    .line 45
    return-void

    .line 46
    :cond_2
    invoke-static {p1, v1, v2}, Landroidx/compose/ui/graphics/layer/o;->a(Landroid/graphics/RenderNode;ZLandroid/graphics/Paint;)Z

    .line 49
    invoke-static {p1, v3}, Landroidx/compose/ui/graphics/layer/p;->a(Landroid/graphics/RenderNode;Z)Z

    .line 52
    return-void
.end method

.method private final h0()Landroidx/compose/ui/graphics/a4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->e:Landroidx/compose/ui/graphics/a4;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/graphics/t0;

    .line 7
    invoke-direct {v0}, Landroidx/compose/ui/graphics/t0;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/platform/l4;->e:Landroidx/compose/ui/graphics/a4;

    .line 12
    :cond_0
    return-object v0
.end method

.method private final i0()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/l4;->d:I

    .line 3
    sget-object v1, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->c()I

    .line 11
    move-result v1

    .line 12
    if-ne v0, v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-direct {p0}, Landroidx/compose/ui/platform/l4;->j0()Z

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

.method private final j0()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/l4;->f:I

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
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->g:Landroidx/compose/ui/graphics/i2;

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

.method private final k0()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/l4;->i0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->c()I

    .line 17
    move-result v1

    .line 18
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/platform/l4;->d0(Landroid/graphics/RenderNode;I)V

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 24
    iget v1, p0, Landroidx/compose/ui/platform/l4;->d:I

    .line 26
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/platform/l4;->d0(Landroid/graphics/RenderNode;I)V

    .line 29
    return-void
.end method


# virtual methods
.method public A(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/m;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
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
    iput-object p1, p0, Landroidx/compose/ui/platform/l4;->c:Landroidx/compose/ui/graphics/x4;

    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    const/16 v1, 0x1f

    .line 7
    if-lt v0, v1, :cond_0

    .line 9
    sget-object v0, Landroidx/compose/ui/platform/m4;->a:Landroidx/compose/ui/platform/m4;

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 13
    invoke-virtual {v0, v1, p1}, Landroidx/compose/ui/platform/m4;->a(Landroid/graphics/RenderNode;Landroidx/compose/ui/graphics/x4;)V

    .line 16
    :cond_0
    return-void
.end method

.method public C()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/u3;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public D(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/r;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
    return-void
.end method

.method public E()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/g4;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public F(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/y;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
    return-void
.end method

.method public G()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/q3;->a(Landroid/graphics/RenderNode;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public H()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/l3;->a(Landroid/graphics/RenderNode;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public I()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/w3;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public J()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/k4;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public K(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/l4;->d:I

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/platform/l4;->k0()V

    .line 6
    return-void
.end method

.method public L()Landroidx/compose/ui/platform/v1;
    .locals 32
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/compose/ui/platform/v1;

    .line 5
    iget-object v2, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 7
    invoke-static {v2}, Landroidx/compose/ui/graphics/layer/g;->a(Landroid/graphics/RenderNode;)J

    .line 10
    move-result-wide v2

    .line 11
    iget-object v4, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 13
    invoke-static {v4}, Landroidx/compose/ui/platform/l3;->a(Landroid/graphics/RenderNode;)I

    .line 16
    move-result v4

    .line 17
    iget-object v5, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 19
    invoke-static {v5}, Landroidx/compose/ui/platform/p3;->a(Landroid/graphics/RenderNode;)I

    .line 22
    move-result v5

    .line 23
    iget-object v6, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 25
    invoke-static {v6}, Landroidx/compose/ui/platform/q3;->a(Landroid/graphics/RenderNode;)I

    .line 28
    move-result v6

    .line 29
    iget-object v7, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 31
    invoke-static {v7}, Landroidx/compose/ui/platform/r3;->a(Landroid/graphics/RenderNode;)I

    .line 34
    move-result v7

    .line 35
    iget-object v8, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 37
    invoke-static {v8}, Landroidx/compose/ui/platform/s3;->a(Landroid/graphics/RenderNode;)I

    .line 40
    move-result v8

    .line 41
    iget-object v9, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 43
    invoke-static {v9}, Landroidx/compose/ui/platform/t3;->a(Landroid/graphics/RenderNode;)I

    .line 46
    move-result v9

    .line 47
    iget-object v10, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 49
    invoke-static {v10}, Landroidx/compose/ui/platform/u3;->a(Landroid/graphics/RenderNode;)F

    .line 52
    move-result v10

    .line 53
    iget-object v11, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 55
    invoke-static {v11}, Landroidx/compose/ui/platform/w3;->a(Landroid/graphics/RenderNode;)F

    .line 58
    move-result v11

    .line 59
    iget-object v12, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 61
    invoke-static {v12}, Landroidx/compose/ui/platform/x3;->a(Landroid/graphics/RenderNode;)F

    .line 64
    move-result v12

    .line 65
    iget-object v13, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 67
    invoke-static {v13}, Landroidx/compose/ui/platform/k3;->a(Landroid/graphics/RenderNode;)F

    .line 70
    move-result v13

    .line 71
    iget-object v14, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 73
    invoke-static {v14}, Landroidx/compose/ui/platform/v3;->a(Landroid/graphics/RenderNode;)F

    .line 76
    move-result v14

    .line 77
    iget-object v15, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 79
    invoke-static {v15}, Landroidx/compose/ui/platform/d4;->a(Landroid/graphics/RenderNode;)I

    .line 82
    move-result v15

    .line 83
    move-object/from16 v16, v1

    .line 85
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 87
    invoke-static {v1}, Landroidx/compose/ui/platform/e4;->a(Landroid/graphics/RenderNode;)I

    .line 90
    move-result v1

    .line 91
    move/from16 v17, v1

    .line 93
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 95
    invoke-static {v1}, Landroidx/compose/ui/platform/f4;->a(Landroid/graphics/RenderNode;)F

    .line 98
    move-result v1

    .line 99
    move/from16 v18, v1

    .line 101
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 103
    invoke-static {v1}, Landroidx/compose/ui/platform/g4;->a(Landroid/graphics/RenderNode;)F

    .line 106
    move-result v1

    .line 107
    move/from16 v19, v1

    .line 109
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 111
    invoke-static {v1}, Landroidx/compose/ui/platform/h4;->a(Landroid/graphics/RenderNode;)F

    .line 114
    move-result v1

    .line 115
    move/from16 v20, v1

    .line 117
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 119
    invoke-static {v1}, Landroidx/compose/ui/platform/i4;->a(Landroid/graphics/RenderNode;)F

    .line 122
    move-result v1

    .line 123
    move/from16 v21, v1

    .line 125
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 127
    invoke-static {v1}, Landroidx/compose/ui/platform/j4;->a(Landroid/graphics/RenderNode;)F

    .line 130
    move-result v1

    .line 131
    move/from16 v22, v1

    .line 133
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 135
    invoke-static {v1}, Landroidx/compose/ui/platform/k4;->a(Landroid/graphics/RenderNode;)F

    .line 138
    move-result v1

    .line 139
    move/from16 v23, v1

    .line 141
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 143
    invoke-static {v1}, Landroidx/compose/ui/platform/m3;->a(Landroid/graphics/RenderNode;)Z

    .line 146
    move-result v1

    .line 147
    move/from16 v24, v1

    .line 149
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 151
    invoke-static {v1}, Landroidx/compose/ui/platform/n3;->a(Landroid/graphics/RenderNode;)Z

    .line 154
    move-result v1

    .line 155
    move/from16 v25, v1

    .line 157
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 159
    invoke-static {v1}, Landroidx/compose/ui/platform/o3;->a(Landroid/graphics/RenderNode;)F

    .line 162
    move-result v1

    .line 163
    move/from16 v26, v1

    .line 165
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->c:Landroidx/compose/ui/graphics/x4;

    .line 167
    move-object/from16 v27, v1

    .line 169
    iget v1, v0, Landroidx/compose/ui/platform/l4;->f:I

    .line 171
    move/from16 v28, v1

    .line 173
    iget-object v1, v0, Landroidx/compose/ui/platform/l4;->g:Landroidx/compose/ui/graphics/i2;

    .line 175
    move-object/from16 v29, v1

    .line 177
    iget v1, v0, Landroidx/compose/ui/platform/l4;->d:I

    .line 179
    const/16 v30, 0x0

    .line 181
    move-object/from16 v31, v29

    .line 183
    move/from16 v29, v1

    .line 185
    move-object/from16 v1, v16

    .line 187
    move/from16 v16, v17

    .line 189
    move/from16 v17, v18

    .line 191
    move/from16 v18, v19

    .line 193
    move/from16 v19, v20

    .line 195
    move/from16 v20, v21

    .line 197
    move/from16 v21, v22

    .line 199
    move/from16 v22, v23

    .line 201
    move/from16 v23, v24

    .line 203
    move/from16 v24, v25

    .line 205
    move/from16 v25, v26

    .line 207
    move-object/from16 v26, v27

    .line 209
    move/from16 v27, v28

    .line 211
    move-object/from16 v28, v31

    .line 213
    invoke-direct/range {v1 .. v30}, Landroidx/compose/ui/platform/v1;-><init>(JIIIIIIFFFFFIIFFFFFFZZFLandroidx/compose/ui/graphics/x4;ILandroidx/compose/ui/graphics/i2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 216
    move-object/from16 v16, v1

    .line 218
    return-object v16
.end method

.method public M()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/m3;->a(Landroid/graphics/RenderNode;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public N(Z)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/p;->a(Landroid/graphics/RenderNode;Z)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public O(Landroid/graphics/Matrix;)V
    .locals 1
    .param p1    # Landroid/graphics/Matrix;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/k;->a(Landroid/graphics/RenderNode;Landroid/graphics/Matrix;)V

    .line 6
    return-void
.end method

.method public P(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/platform/z3;->a(Landroid/graphics/RenderNode;I)Z

    .line 6
    return-void
.end method

.method public Q(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/t;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
    return-void
.end method

.method public R(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/u;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
    return-void
.end method

.method public S(Landroid/graphics/Outline;)V
    .locals 1
    .param p1    # Landroid/graphics/Outline;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/l;->a(Landroid/graphics/RenderNode;Landroid/graphics/Outline;)Z

    .line 6
    return-void
.end method

.method public T(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/h;->a(Landroid/graphics/RenderNode;Z)Z

    .line 6
    return-void
.end method

.method public U(Landroid/graphics/Matrix;)V
    .locals 1
    .param p1    # Landroid/graphics/Matrix;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/platform/a4;->a(Landroid/graphics/RenderNode;Landroid/graphics/Matrix;)V

    .line 6
    return-void
.end method

.method public V()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/l4;->d:I

    .line 3
    return v0
.end method

.method public W(IIII)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1, p2, p3, p4}, Landroidx/compose/foundation/s6;->a(Landroid/graphics/RenderNode;IIII)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public X()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/d4;->a(Landroid/graphics/RenderNode;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Y()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/e4;->a(Landroid/graphics/RenderNode;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Z(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/x;->a(Landroid/graphics/RenderNode;I)Z

    .line 6
    return-void
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/layer/i;->a(Landroid/graphics/RenderNode;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public a0(Landroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/d4;Lkotlin/jvm/functions/Function1;)V
    .locals 5
    .param p1    # Landroidx/compose/ui/graphics/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/a2;",
            "Landroidx/compose/ui/graphics/d4;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/z1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/t6;->a(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/g0;->T()Landroid/graphics/Canvas;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2, v0}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V

    .line 22
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 25
    move-result-object v0

    .line 26
    if-eqz p2, :cond_0

    .line 28
    invoke-interface {v0}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 31
    const/4 v2, 0x2

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-static {v0, p2, v4, v2, v3}, Landroidx/compose/ui/graphics/z1;->z(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/d4;IILjava/lang/Object;)V

    .line 37
    :cond_0
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    if-eqz p2, :cond_1

    .line 42
    invoke-interface {v0}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 45
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1, v1}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V

    .line 52
    iget-object p1, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 54
    invoke-static {p1}, Landroidx/compose/foundation/u6;->a(Landroid/graphics/RenderNode;)V

    .line 57
    return-void
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/r3;->a(Landroid/graphics/RenderNode;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/b0;->a(Landroid/graphics/RenderNode;I)Z

    .line 6
    return-void
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/layer/n;->a(Landroid/graphics/RenderNode;)V

    .line 6
    return-void
.end method

.method public c0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/v3;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/n3;->a(Landroid/graphics/RenderNode;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/p3;->a(Landroid/graphics/RenderNode;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final e0()Landroidx/compose/ui/platform/AndroidComposeView;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    return-object v0
.end method

.method public f(I)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/l4;->f:I

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/platform/l4;->h0()Landroidx/compose/ui/graphics/a4;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/ui/graphics/a4;->f(I)V

    .line 10
    invoke-direct {p0}, Landroidx/compose/ui/platform/l4;->k0()V

    .line 13
    return-void
.end method

.method public final f0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/y3;->a(Landroid/graphics/RenderNode;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public g()Landroidx/compose/ui/graphics/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->g:Landroidx/compose/ui/graphics/i2;

    .line 3
    return-object v0
.end method

.method public final g0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/c4;->a(Landroid/graphics/RenderNode;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getAlpha()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/o3;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getHeight()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/t3;->a(Landroid/graphics/RenderNode;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getWidth()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/s3;->a(Landroid/graphics/RenderNode;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/l4;->f:I

    .line 3
    return v0
.end method

.method public i()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/graphics/layer/g;->a(Landroid/graphics/RenderNode;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public j(Landroid/graphics/Canvas;)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {p1, v0}, Landroidx/compose/foundation/v6;->a(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    .line 6
    return-void
.end method

.method public k(Landroidx/compose/ui/graphics/i2;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/l4;->g:Landroidx/compose/ui/graphics/i2;

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/platform/l4;->h0()Landroidx/compose/ui/graphics/a4;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/ui/graphics/a4;->k(Landroidx/compose/ui/graphics/i2;)V

    .line 10
    invoke-direct {p0}, Landroidx/compose/ui/platform/l4;->k0()V

    .line 13
    return-void
.end method

.method public l(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/d0;->a(Landroid/graphics/RenderNode;Z)Z

    .line 6
    return-void
.end method

.method public m()Landroidx/compose/ui/graphics/x4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->c:Landroidx/compose/ui/graphics/x4;

    .line 3
    return-object v0
.end method

.method public n(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/c0;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
    return-void
.end method

.method public o(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/w;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
    return-void
.end method

.method public p()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/i4;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public q(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/v;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
    return-void
.end method

.method public r(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/q;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
    return-void
.end method

.method public s(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/z;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
    return-void
.end method

.method public setAlpha(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/j;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
    return-void
.end method

.method public t(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/layer/a0;->a(Landroid/graphics/RenderNode;F)Z

    .line 6
    return-void
.end method

.method public u()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/k3;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public v()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/x3;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/ui/platform/b4;->a(Landroid/graphics/RenderNode;I)Z

    .line 6
    return-void
.end method

.method public x()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/h4;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public y()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/f4;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public z()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/l4;->b:Landroid/graphics/RenderNode;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/platform/j4;->a(Landroid/graphics/RenderNode;)F

    .line 6
    move-result v0

    .line 7
    return v0
.end method
