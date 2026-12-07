.class public final Landroidx/compose/ui/platform/j3;
.super Ljava/lang/Object;
.source "RenderNodeApi23.android.kt"

# interfaces
.implements Landroidx/compose/ui/platform/u1;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x17
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/j3$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRenderNodeApi23.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeApi23.android.kt\nandroidx/compose/ui/platform/RenderNodeApi23\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,454:1\n1#2:455\n45#3,5:456\n*S KotlinDebug\n*F\n+ 1 RenderNodeApi23.android.kt\nandroidx/compose/ui/platform/RenderNodeApi23\n*L\n316#1:456,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0010\u0007\n\u0002\u00081\u0008\u0001\u0018\u0000 \\2\u00020\u0001:\u0001DB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u0006*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0008J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\u000bJ\u0019\u0010\u001f\u001a\u00020\u00062\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J/\u0010%\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010\'\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010\'\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008*\u0010)J5\u00102\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+2\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00060/H\u0016\u00a2\u0006\u0004\u00082\u00103J\u0017\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0016\u00a2\u0006\u0004\u00086\u00107J\u0017\u00108\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0016\u00a2\u0006\u0004\u00088\u00107J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u0017\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u000f\u0010A\u001a\u00020@H\u0016\u00a2\u0006\u0004\u0008A\u0010BJ\u000f\u0010C\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008C\u0010\u0008R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008D\u0010E\u001a\u0004\u0008F\u0010GR\u0014\u0010\u0016\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0016\u0010K\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\"\u0010!\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008O\u0010J\u001a\u0004\u0008P\u0010\u001b\"\u0004\u0008Q\u0010)R\"\u0010\"\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008R\u0010J\u001a\u0004\u0008O\u0010\u001b\"\u0004\u0008S\u0010)R\"\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008T\u0010J\u001a\u0004\u0008U\u0010\u001b\"\u0004\u0008V\u0010)R\"\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008W\u0010J\u001a\u0004\u0008H\u0010\u001b\"\u0004\u0008X\u0010)R$\u0010`\u001a\u0004\u0018\u00010Y8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008Z\u0010[\u001a\u0004\u0008\\\u0010]\"\u0004\u0008^\u0010_R*\u0010e\u001a\u00020\t2\u0006\u0010a\u001a\u00020\t8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u0010b\u001a\u0004\u0008L\u0010\u000b\"\u0004\u0008c\u0010dR*\u0010h\u001a\u00020f2\u0006\u0010a\u001a\u00020f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008g\u0010J\u001a\u0004\u0008W\u0010\u001b\"\u0004\u0008R\u0010)R.\u0010m\u001a\u0004\u0018\u00010i2\u0008\u0010a\u001a\u0004\u0018\u00010i8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008c\u0010j\u001a\u0004\u0008T\u0010k\"\u0004\u0008g\u0010lR\u0014\u0010p\u001a\u00020n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Z\u0010oR\u0014\u0010r\u001a\u00020\u00198VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008q\u0010\u001bR\u0014\u0010t\u001a\u00020\u00198VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008s\u0010\u001bR$\u0010z\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008v\u0010w\"\u0004\u0008x\u0010yR$\u0010|\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008J\u0010w\"\u0004\u0008{\u0010yR$\u0010\u007f\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008}\u0010w\"\u0004\u0008~\u0010yR\'\u0010\u0082\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0080\u0001\u0010w\"\u0005\u0008\u0081\u0001\u0010yR\'\u0010\u0085\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0083\u0001\u0010w\"\u0005\u0008\u0084\u0001\u0010yR&\u0010\u0087\u0001\u001a\u00020\u00192\u0006\u0010a\u001a\u00020\u00198V@VX\u0096\u000e\u00a2\u0006\r\u001a\u0005\u0008\u0086\u0001\u0010\u001b\"\u0004\u0008b\u0010)R\'\u0010\u008a\u0001\u001a\u00020\u00192\u0006\u0010a\u001a\u00020\u00198V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0088\u0001\u0010\u001b\"\u0005\u0008\u0089\u0001\u0010)R\'\u0010\u008d\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u008b\u0001\u0010w\"\u0005\u0008\u008c\u0001\u0010yR\'\u0010\u0090\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u008e\u0001\u0010w\"\u0005\u0008\u008f\u0001\u0010yR\'\u0010\u0093\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0091\u0001\u0010w\"\u0005\u0008\u0092\u0001\u0010yR\'\u0010\u0096\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0094\u0001\u0010w\"\u0005\u0008\u0095\u0001\u0010yR\'\u0010\u0099\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0097\u0001\u0010w\"\u0005\u0008\u0098\u0001\u0010yR\'\u0010\u009c\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u009a\u0001\u0010w\"\u0005\u0008\u009b\u0001\u0010yR\'\u0010\u009f\u0001\u001a\u00020\t2\u0006\u0010a\u001a\u00020\t8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u009d\u0001\u0010\u000b\"\u0005\u0008\u009e\u0001\u0010dR\'\u0010\u00a2\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00a0\u0001\u0010w\"\u0005\u0008\u00a1\u0001\u0010yR&\u0010\u0012\u001a\u00020\u00112\u0006\u0010a\u001a\u00020\u00118V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00a3\u0001\u0010\u001b\"\u0005\u0008\u00a4\u0001\u0010)R\u0015\u0010\u00a5\u0001\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010\u000b\u00a8\u0006\u00a6\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/platform/j3;",
        "Landroidx/compose/ui/platform/u1;",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "ownerView",
        "<init>",
        "(Landroidx/compose/ui/platform/AndroidComposeView;)V",
        "",
        "r0",
        "()V",
        "",
        "l0",
        "()Z",
        "m0",
        "Landroidx/compose/ui/graphics/a4;",
        "k0",
        "()Landroidx/compose/ui/graphics/a4;",
        "Landroid/view/RenderNode;",
        "Landroidx/compose/ui/graphics/y2;",
        "compositingStrategy",
        "f0",
        "(Landroid/view/RenderNode;I)V",
        "g0",
        "renderNode",
        "s0",
        "(Landroid/view/RenderNode;)V",
        "",
        "h0",
        "()I",
        "j0",
        "Landroid/graphics/Outline;",
        "outline",
        "S",
        "(Landroid/graphics/Outline;)V",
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
        "i0",
        "()Landroidx/compose/ui/platform/AndroidComposeView;",
        "b",
        "Landroid/view/RenderNode;",
        "I",
        "internalCompositingStrategy",
        "d",
        "Landroidx/compose/ui/graphics/a4;",
        "layerPaint",
        "e",
        "H",
        "o0",
        "f",
        "q0",
        "g",
        "G",
        "p0",
        "h",
        "n0",
        "Landroidx/compose/ui/graphics/x4;",
        "i",
        "Landroidx/compose/ui/graphics/x4;",
        "m",
        "()Landroidx/compose/ui/graphics/x4;",
        "B",
        "(Landroidx/compose/ui/graphics/x4;)V",
        "renderEffect",
        "value",
        "Z",
        "l",
        "(Z)V",
        "clipToBounds",
        "Landroidx/compose/ui/graphics/n1;",
        "k",
        "blendMode",
        "Landroidx/compose/ui/graphics/i2;",
        "Landroidx/compose/ui/graphics/i2;",
        "()Landroidx/compose/ui/graphics/i2;",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "colorFilter",
        "",
        "()J",
        "uniqueId",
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
        "clipToOutline",
        "getAlpha",
        "setAlpha",
        "alpha",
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
        "SMAP\nRenderNodeApi23.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeApi23.android.kt\nandroidx/compose/ui/platform/RenderNodeApi23\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,454:1\n1#2:455\n45#3,5:456\n*S KotlinDebug\n*F\n+ 1 RenderNodeApi23.android.kt\nandroidx/compose/ui/platform/RenderNodeApi23\n*L\n316#1:456,5\n*E\n"
    }
.end annotation


# static fields
.field public static final m:Landroidx/compose/ui/platform/j3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final n:I = 0x8

.field private static o:Z = false

.field private static p:Z = true


# instance fields
.field private final a:Landroidx/compose/ui/platform/AndroidComposeView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroid/view/RenderNode;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:I

.field private d:Landroidx/compose/ui/graphics/a4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:Landroidx/compose/ui/graphics/x4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Z

.field private k:I

.field private l:Landroidx/compose/ui/graphics/i2;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/platform/j3$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/platform/j3;->m:Landroidx/compose/ui/platform/j3$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/platform/AndroidComposeView;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/j3;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 6
    const-string v0, "Compose"

    .line 8
    invoke-static {v0, p1}, Landroid/view/RenderNode;->create(Ljava/lang/String;Landroid/view/View;)Landroid/view/RenderNode;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 14
    sget-object v0, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->a()I

    .line 22
    move-result v0

    .line 23
    iput v0, p0, Landroidx/compose/ui/platform/j3;->c:I

    .line 25
    sget-boolean v0, Landroidx/compose/ui/platform/j3;->p:Z

    .line 27
    if-eqz v0, :cond_0

    .line 29
    invoke-virtual {p1}, Landroid/view/RenderNode;->getScaleX()F

    .line 32
    move-result v0

    .line 33
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setScaleX(F)Z

    .line 36
    invoke-virtual {p1}, Landroid/view/RenderNode;->getScaleY()F

    .line 39
    move-result v0

    .line 40
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setScaleY(F)Z

    .line 43
    invoke-virtual {p1}, Landroid/view/RenderNode;->getTranslationX()F

    .line 46
    move-result v0

    .line 47
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setTranslationX(F)Z

    .line 50
    invoke-virtual {p1}, Landroid/view/RenderNode;->getTranslationY()F

    .line 53
    move-result v0

    .line 54
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setTranslationY(F)Z

    .line 57
    invoke-virtual {p1}, Landroid/view/RenderNode;->getElevation()F

    .line 60
    move-result v0

    .line 61
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setElevation(F)Z

    .line 64
    invoke-virtual {p1}, Landroid/view/RenderNode;->getRotation()F

    .line 67
    move-result v0

    .line 68
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setRotation(F)Z

    .line 71
    invoke-virtual {p1}, Landroid/view/RenderNode;->getRotationX()F

    .line 74
    move-result v0

    .line 75
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setRotationX(F)Z

    .line 78
    invoke-virtual {p1}, Landroid/view/RenderNode;->getRotationY()F

    .line 81
    move-result v0

    .line 82
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setRotationY(F)Z

    .line 85
    invoke-virtual {p1}, Landroid/view/RenderNode;->getCameraDistance()F

    .line 88
    move-result v0

    .line 89
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setCameraDistance(F)Z

    .line 92
    invoke-virtual {p1}, Landroid/view/RenderNode;->getPivotX()F

    .line 95
    move-result v0

    .line 96
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setPivotX(F)Z

    .line 99
    invoke-virtual {p1}, Landroid/view/RenderNode;->getPivotY()F

    .line 102
    move-result v0

    .line 103
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setPivotY(F)Z

    .line 106
    invoke-virtual {p1}, Landroid/view/RenderNode;->getClipToOutline()Z

    .line 109
    move-result v0

    .line 110
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setClipToOutline(Z)Z

    .line 113
    const/4 v0, 0x0

    .line 114
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setClipToBounds(Z)Z

    .line 117
    invoke-virtual {p1}, Landroid/view/RenderNode;->getAlpha()F

    .line 120
    move-result v1

    .line 121
    invoke-virtual {p1, v1}, Landroid/view/RenderNode;->setAlpha(F)Z

    .line 124
    invoke-virtual {p1}, Landroid/view/RenderNode;->isValid()Z

    .line 127
    invoke-virtual {p1, v0, v0, v0, v0}, Landroid/view/RenderNode;->setLeftTopRightBottom(IIII)Z

    .line 130
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->offsetLeftAndRight(I)Z

    .line 133
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->offsetTopAndBottom(I)Z

    .line 136
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/j3;->s0(Landroid/view/RenderNode;)V

    .line 139
    invoke-direct {p0}, Landroidx/compose/ui/platform/j3;->g0()V

    .line 142
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->setLayerType(I)Z

    .line 145
    invoke-virtual {p1}, Landroid/view/RenderNode;->hasOverlappingRendering()Z

    .line 148
    move-result v1

    .line 149
    invoke-virtual {p1, v1}, Landroid/view/RenderNode;->setHasOverlappingRendering(Z)Z

    .line 152
    sput-boolean v0, Landroidx/compose/ui/platform/j3;->p:Z

    .line 154
    :cond_0
    sget-boolean p1, Landroidx/compose/ui/platform/j3;->o:Z

    .line 156
    if-nez p1, :cond_1

    .line 158
    sget-object p1, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 160
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 166
    move-result p1

    .line 167
    iput p1, p0, Landroidx/compose/ui/platform/j3;->k:I

    .line 169
    return-void

    .line 170
    :cond_1
    new-instance p1, Ljava/lang/NoClassDefFoundError;

    .line 172
    invoke-direct {p1}, Ljava/lang/NoClassDefFoundError;-><init>()V

    .line 175
    throw p1
.end method

.method public static final synthetic d0()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/ui/platform/j3;->o:Z

    .line 3
    return v0
.end method

.method public static final synthetic e0(Z)V
    .locals 0

    .prologue
    .line 1
    sput-boolean p0, Landroidx/compose/ui/platform/j3;->o:Z

    .line 3
    return-void
.end method

.method private final f0(Landroid/view/RenderNode;I)V
    .locals 3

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
    const/4 v2, 0x1

    .line 11
    if-ne p2, v1, :cond_1

    .line 13
    const/4 p2, 0x2

    .line 14
    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setLayerType(I)Z

    .line 17
    iget-object p2, p0, Landroidx/compose/ui/platform/j3;->d:Landroidx/compose/ui/graphics/a4;

    .line 19
    if-eqz p2, :cond_0

    .line 21
    invoke-static {p2}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 24
    move-result-object p2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p2, 0x0

    .line 27
    :goto_0
    invoke-virtual {p1, p2}, Landroid/view/RenderNode;->setLayerPaint(Landroid/graphics/Paint;)Z

    .line 30
    invoke-virtual {p1, v2}, Landroid/view/RenderNode;->setHasOverlappingRendering(Z)Z

    .line 33
    return-void

    .line 34
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->b()I

    .line 40
    move-result v0

    .line 41
    const/4 v1, 0x0

    .line 42
    if-ne p2, v0, :cond_2

    .line 44
    invoke-virtual {p1, v1}, Landroid/view/RenderNode;->setLayerType(I)Z

    .line 47
    invoke-virtual {p1, v1}, Landroid/view/RenderNode;->setHasOverlappingRendering(Z)Z

    .line 50
    return-void

    .line 51
    :cond_2
    invoke-virtual {p1, v1}, Landroid/view/RenderNode;->setLayerType(I)Z

    .line 54
    invoke-virtual {p1, v2}, Landroid/view/RenderNode;->setHasOverlappingRendering(Z)Z

    .line 57
    return-void
.end method

.method private final g0()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/platform/p4;->a:Landroidx/compose/ui/platform/p4;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/p4;->a(Landroid/view/RenderNode;)V

    .line 8
    return-void
.end method

.method private final k0()Landroidx/compose/ui/graphics/a4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->d:Landroidx/compose/ui/graphics/a4;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/graphics/t0;

    .line 7
    invoke-direct {v0}, Landroidx/compose/ui/graphics/t0;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/platform/j3;->d:Landroidx/compose/ui/graphics/a4;

    .line 12
    :cond_0
    return-object v0
.end method

.method private final l0()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->c:I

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
    invoke-direct {p0}, Landroidx/compose/ui/platform/j3;->m0()Z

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

.method private final m0()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->k:I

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
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->l:Landroidx/compose/ui/graphics/i2;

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

.method private final r0()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/j3;->l0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->c()I

    .line 17
    move-result v1

    .line 18
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/platform/j3;->f0(Landroid/view/RenderNode;I)V

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 24
    iget v1, p0, Landroidx/compose/ui/platform/j3;->c:I

    .line 26
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/platform/j3;->f0(Landroid/view/RenderNode;I)V

    .line 29
    return-void
.end method

.method private final s0(Landroid/view/RenderNode;)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/platform/q4;->a:Landroidx/compose/ui/platform/q4;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/compose/ui/platform/q4;->a(Landroid/view/RenderNode;)I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, p1, v1}, Landroidx/compose/ui/platform/q4;->c(Landroid/view/RenderNode;I)V

    .line 16
    invoke-virtual {v0, p1}, Landroidx/compose/ui/platform/q4;->b(Landroid/view/RenderNode;)I

    .line 19
    move-result v1

    .line 20
    invoke-virtual {v0, p1, v1}, Landroidx/compose/ui/platform/q4;->d(Landroid/view/RenderNode;I)V

    .line 23
    :cond_0
    return-void
.end method


# virtual methods
.method public A(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setScaleX(F)Z

    .line 6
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
    iput-object p1, p0, Landroidx/compose/ui/platform/j3;->i:Landroidx/compose/ui/graphics/x4;

    .line 3
    return-void
.end method

.method public C()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getScaleX()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public D(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setScaleY(F)Z

    .line 6
    return-void
.end method

.method public E()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getRotationX()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public F(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setTranslationX(F)Z

    .line 6
    return-void
.end method

.method public G()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->g:I

    .line 3
    return v0
.end method

.method public H()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->e:I

    .line 3
    return v0
.end method

.method public I()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getScaleY()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public J()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getPivotY()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public K(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/j3;->c:I

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/platform/j3;->r0()V

    .line 6
    return-void
.end method

.method public L()Landroidx/compose/ui/platform/v1;
    .locals 31
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/compose/ui/platform/v1;

    .line 5
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 7
    invoke-virtual {v2}, Landroid/view/RenderNode;->getScaleX()F

    .line 10
    move-result v10

    .line 11
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 13
    invoke-virtual {v2}, Landroid/view/RenderNode;->getScaleY()F

    .line 16
    move-result v11

    .line 17
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 19
    invoke-virtual {v2}, Landroid/view/RenderNode;->getTranslationX()F

    .line 22
    move-result v12

    .line 23
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 25
    invoke-virtual {v2}, Landroid/view/RenderNode;->getTranslationY()F

    .line 28
    move-result v13

    .line 29
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 31
    invoke-virtual {v2}, Landroid/view/RenderNode;->getElevation()F

    .line 34
    move-result v14

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/platform/j3;->X()I

    .line 38
    move-result v15

    .line 39
    invoke-virtual {v0}, Landroidx/compose/ui/platform/j3;->Y()I

    .line 42
    move-result v16

    .line 43
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 45
    invoke-virtual {v2}, Landroid/view/RenderNode;->getRotation()F

    .line 48
    move-result v17

    .line 49
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 51
    invoke-virtual {v2}, Landroid/view/RenderNode;->getRotationX()F

    .line 54
    move-result v18

    .line 55
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 57
    invoke-virtual {v2}, Landroid/view/RenderNode;->getRotationY()F

    .line 60
    move-result v19

    .line 61
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 63
    invoke-virtual {v2}, Landroid/view/RenderNode;->getCameraDistance()F

    .line 66
    move-result v20

    .line 67
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 69
    invoke-virtual {v2}, Landroid/view/RenderNode;->getPivotX()F

    .line 72
    move-result v21

    .line 73
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 75
    invoke-virtual {v2}, Landroid/view/RenderNode;->getPivotY()F

    .line 78
    move-result v22

    .line 79
    iget-object v2, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 81
    invoke-virtual {v2}, Landroid/view/RenderNode;->getClipToOutline()Z

    .line 84
    move-result v23

    .line 85
    iget-boolean v2, v0, Landroidx/compose/ui/platform/j3;->j:Z

    .line 87
    iget-object v3, v0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 89
    invoke-virtual {v3}, Landroid/view/RenderNode;->getAlpha()F

    .line 92
    move-result v25

    .line 93
    iget-object v3, v0, Landroidx/compose/ui/platform/j3;->i:Landroidx/compose/ui/graphics/x4;

    .line 95
    iget v4, v0, Landroidx/compose/ui/platform/j3;->k:I

    .line 97
    iget-object v5, v0, Landroidx/compose/ui/platform/j3;->l:Landroidx/compose/ui/graphics/i2;

    .line 99
    iget v6, v0, Landroidx/compose/ui/platform/j3;->c:I

    .line 101
    const/16 v30, 0x0

    .line 103
    move/from16 v24, v2

    .line 105
    move-object/from16 v26, v3

    .line 107
    const-wide/16 v2, 0x0

    .line 109
    move/from16 v27, v4

    .line 111
    const/4 v4, 0x0

    .line 112
    move-object/from16 v28, v5

    .line 114
    const/4 v5, 0x0

    .line 115
    move/from16 v29, v6

    .line 117
    const/4 v6, 0x0

    .line 118
    const/4 v7, 0x0

    .line 119
    const/4 v8, 0x0

    .line 120
    const/4 v9, 0x0

    .line 121
    invoke-direct/range {v1 .. v30}, Landroidx/compose/ui/platform/v1;-><init>(JIIIIIIFFFFFIIFFFFFFZZFLandroidx/compose/ui/graphics/x4;ILandroidx/compose/ui/graphics/i2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 124
    return-object v1
.end method

.method public M()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getClipToOutline()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public N(Z)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setHasOverlappingRendering(Z)Z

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
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->getMatrix(Landroid/graphics/Matrix;)V

    .line 6
    return-void
.end method

.method public P(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->e:I

    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Landroidx/compose/ui/platform/j3;->e:I

    .line 6
    iget v0, p0, Landroidx/compose/ui/platform/j3;->g:I

    .line 8
    add-int/2addr v0, p1

    .line 9
    iput v0, p0, Landroidx/compose/ui/platform/j3;->g:I

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 13
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->offsetLeftAndRight(I)Z

    .line 16
    return-void
.end method

.method public Q(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setPivotX(F)Z

    .line 6
    return-void
.end method

.method public R(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setPivotY(F)Z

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
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setOutline(Landroid/graphics/Outline;)Z

    .line 6
    return-void
.end method

.method public T(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setClipToOutline(Z)Z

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
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->getInverseMatrix(Landroid/graphics/Matrix;)V

    .line 6
    return-void
.end method

.method public V()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->c:I

    .line 3
    return v0
.end method

.method public W(IIII)Z
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/j3;->e:I

    .line 3
    iput p2, p0, Landroidx/compose/ui/platform/j3;->f:I

    .line 5
    iput p3, p0, Landroidx/compose/ui/platform/j3;->g:I

    .line 7
    iput p4, p0, Landroidx/compose/ui/platform/j3;->h:I

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 11
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/view/RenderNode;->setLeftTopRightBottom(IIII)Z

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public X()I
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/platform/q4;->a:Landroidx/compose/ui/platform/q4;

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/q4;->a(Landroid/view/RenderNode;)I

    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    const/high16 v0, -0x1000000

    .line 18
    return v0
.end method

.method public Y()I
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/platform/q4;->a:Landroidx/compose/ui/platform/q4;

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/q4;->b(Landroid/view/RenderNode;)I

    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    const/high16 v0, -0x1000000

    .line 18
    return v0
.end method

.method public Z(I)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/platform/q4;->a:Landroidx/compose/ui/platform/q4;

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 11
    invoke-virtual {v0, v1, p1}, Landroidx/compose/ui/platform/q4;->c(Landroid/view/RenderNode;I)V

    .line 14
    :cond_0
    return-void
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->isValid()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public a0(Landroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/d4;Lkotlin/jvm/functions/Function1;)V
    .locals 6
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
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/platform/j3;->getWidth()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/platform/j3;->getHeight()I

    .line 10
    move-result v2

    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/view/RenderNode;->start(II)Landroid/view/DisplayListCanvas;

    .line 14
    move-result-object v0

    .line 15
    move-object v1, v0

    .line 16
    check-cast v1, Landroid/graphics/Canvas;

    .line 18
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/g0;->T()Landroid/graphics/Canvas;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3, v1}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V

    .line 33
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 36
    move-result-object v1

    .line 37
    if-eqz p2, :cond_0

    .line 39
    invoke-interface {v1}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 42
    const/4 v3, 0x2

    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    invoke-static {v1, p2, v5, v3, v4}, Landroidx/compose/ui/graphics/z1;->z(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/d4;IILjava/lang/Object;)V

    .line 48
    :cond_0
    invoke-interface {p3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    if-eqz p2, :cond_1

    .line 53
    invoke-interface {v1}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 56
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/a2;->b()Landroidx/compose/ui/graphics/g0;

    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1, v2}, Landroidx/compose/ui/graphics/g0;->V(Landroid/graphics/Canvas;)V

    .line 63
    iget-object p1, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 65
    invoke-virtual {p1, v0}, Landroid/view/RenderNode;->end(Landroid/view/DisplayListCanvas;)V

    .line 68
    return-void
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->h:I

    .line 3
    return v0
.end method

.method public b0(I)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/platform/q4;->a:Landroidx/compose/ui/platform/q4;

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 11
    invoke-virtual {v0, v1, p1}, Landroidx/compose/ui/platform/q4;->d(Landroid/view/RenderNode;I)V

    .line 14
    :cond_0
    return-void
.end method

.method public c()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/j3;->g0()V

    .line 4
    return-void
.end method

.method public c0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getElevation()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/j3;->j:Z

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->f:I

    .line 3
    return v0
.end method

.method public f(I)V
    .locals 1

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/j3;->k:I

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/platform/j3;->k0()Landroidx/compose/ui/graphics/a4;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/ui/graphics/a4;->f(I)V

    .line 10
    invoke-direct {p0}, Landroidx/compose/ui/platform/j3;->r0()V

    .line 13
    return-void
.end method

.method public g()Landroidx/compose/ui/graphics/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->l:Landroidx/compose/ui/graphics/i2;

    .line 3
    return-object v0
.end method

.method public getAlpha()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getAlpha()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getHeight()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->h:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/platform/j3;->f:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public getWidth()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->g:I

    .line 3
    iget v1, p0, Landroidx/compose/ui/platform/j3;->e:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->k:I

    .line 3
    return v0
.end method

.method public final h0()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->c:I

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
    const/4 v0, 0x2

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public i()J
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    return-wide v0
.end method

.method public final i0()Landroidx/compose/ui/platform/AndroidComposeView;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    return-object v0
.end method

.method public j(Landroid/graphics/Canvas;)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type android.view.DisplayListCanvas"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Landroid/view/DisplayListCanvas;

    .line 8
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 10
    invoke-virtual {p1, v0}, Landroid/view/DisplayListCanvas;->drawRenderNode(Landroid/view/RenderNode;)V

    .line 13
    return-void
.end method

.method public final j0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->hasOverlappingRendering()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k(Landroidx/compose/ui/graphics/i2;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/j3;->l:Landroidx/compose/ui/graphics/i2;

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/platform/j3;->k0()Landroidx/compose/ui/graphics/a4;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/ui/graphics/a4;->k(Landroidx/compose/ui/graphics/i2;)V

    .line 10
    invoke-direct {p0}, Landroidx/compose/ui/platform/j3;->r0()V

    .line 13
    return-void
.end method

.method public l(Z)V
    .locals 1

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/platform/j3;->j:Z

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 5
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setClipToBounds(Z)Z

    .line 8
    return-void
.end method

.method public m()Landroidx/compose/ui/graphics/x4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->i:Landroidx/compose/ui/graphics/x4;

    .line 3
    return-object v0
.end method

.method public n(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setTranslationY(F)Z

    .line 6
    return-void
.end method

.method public n0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/j3;->h:I

    .line 3
    return-void
.end method

.method public o(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setElevation(F)Z

    .line 6
    return-void
.end method

.method public o0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/j3;->e:I

    .line 3
    return-void
.end method

.method public p()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getCameraDistance()F

    .line 6
    move-result v0

    .line 7
    neg-float v0, v0

    .line 8
    return v0
.end method

.method public p0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/j3;->g:I

    .line 3
    return-void
.end method

.method public q(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    neg-float p1, p1

    .line 4
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setCameraDistance(F)Z

    .line 7
    return-void
.end method

.method public q0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/j3;->f:I

    .line 3
    return-void
.end method

.method public r(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setRotationX(F)Z

    .line 6
    return-void
.end method

.method public s(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setRotationY(F)Z

    .line 6
    return-void
.end method

.method public setAlpha(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setAlpha(F)Z

    .line 6
    return-void
.end method

.method public t(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->setRotation(F)Z

    .line 6
    return-void
.end method

.method public u()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getTranslationY()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public v()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getTranslationX()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/j3;->f:I

    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Landroidx/compose/ui/platform/j3;->f:I

    .line 6
    iget v0, p0, Landroidx/compose/ui/platform/j3;->h:I

    .line 8
    add-int/2addr v0, p1

    .line 9
    iput v0, p0, Landroidx/compose/ui/platform/j3;->h:I

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 13
    invoke-virtual {v0, p1}, Landroid/view/RenderNode;->offsetTopAndBottom(I)Z

    .line 16
    return-void
.end method

.method public x()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getRotationY()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public y()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getRotation()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public z()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/j3;->b:Landroid/view/RenderNode;

    .line 3
    invoke-virtual {v0}, Landroid/view/RenderNode;->getPivotX()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method
