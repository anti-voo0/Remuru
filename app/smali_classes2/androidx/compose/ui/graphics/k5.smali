.class final Landroidx/compose/ui/graphics/k5;
.super Landroidx/compose/ui/g0$d;
.source "GraphicsLayerModifier.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/k2;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u00a9\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\u000c\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u001a\u0012\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001c\u0012\n\u0008\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u00a2\u0006\u0004\u0008 \u0010!J\r\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u0008#\u0010$J#\u0010+\u001a\u00020**\u00020%2\u0006\u0010\'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u0013\u00101\u001a\u00020\"*\u000200H\u0016\u00a2\u0006\u0004\u00081\u00102R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00083\u00104\u001a\u0004\u00085\u00106\"\u0004\u00087\u00108R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00089\u00104\u001a\u0004\u0008:\u00106\"\u0004\u0008;\u00108R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008<\u00104\u001a\u0004\u0008=\u00106\"\u0004\u0008>\u00108R\"\u0010\u0008\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008?\u00104\u001a\u0004\u0008@\u00106\"\u0004\u00084\u00108R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008A\u00104\u001a\u0004\u0008B\u00106\"\u0004\u0008C\u00108R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008B\u00104\u001a\u0004\u0008D\u00106\"\u0004\u0008E\u00108R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008@\u00104\u001a\u0004\u0008F\u00106\"\u0004\u0008<\u00108R\"\u0010\u000c\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008G\u00104\u001a\u0004\u0008H\u00106\"\u0004\u0008?\u00108R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008H\u00104\u001a\u0004\u0008I\u00106\"\u0004\u0008A\u00108R\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u00104\u001a\u0004\u00083\u00106\"\u0004\u00089\u00108R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010M\"\u0004\u0008N\u0010OR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00087\u0010P\u001a\u0004\u0008Q\u0010R\"\u0004\u0008S\u0010TR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008U\u0010V\u001a\u0004\u0008W\u0010X\"\u0004\u0008Y\u0010ZR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00085\u0010[\u001a\u0004\u0008\\\u0010]\"\u0004\u0008U\u0010^R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u0010K\u001a\u0004\u0008_\u0010M\"\u0004\u0008`\u0010OR\"\u0010\u0019\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008F\u0010K\u001a\u0004\u0008a\u0010M\"\u0004\u0008b\u0010OR\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00084\u0010:\u001a\u0004\u0008c\u0010d\"\u0004\u0008e\u0010fR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008g\u0010:\u001a\u0004\u0008h\u0010d\"\u0004\u0008i\u0010fR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008j\u0010k\u001a\u0004\u0008l\u0010m\"\u0004\u0008n\u0010oR\u001a\u0010q\u001a\u00020\u00138\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008:\u0010V\u001a\u0004\u0008p\u0010XR\'\u0010w\u001a\u0013\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\"0r\u00a2\u0006\u0002\u0008t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008u\u0010vR\u0014\u0010y\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008x\u0010X\u00a8\u0006z"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/k5;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/ui/g0$d;",
        "",
        "scaleX",
        "scaleY",
        "alpha",
        "translationX",
        "translationY",
        "shadowElevation",
        "rotationX",
        "rotationY",
        "rotationZ",
        "cameraDistance",
        "Landroidx/compose/ui/graphics/s5;",
        "transformOrigin",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "",
        "clip",
        "Landroidx/compose/ui/graphics/x4;",
        "renderEffect",
        "Landroidx/compose/ui/graphics/h2;",
        "ambientShadowColor",
        "spotShadowColor",
        "Landroidx/compose/ui/graphics/y2;",
        "compositingStrategy",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "Landroidx/compose/ui/graphics/i2;",
        "colorFilter",
        "<init>",
        "(FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "hc",
        "()V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "p",
        "F",
        "C",
        "()F",
        "A",
        "(F)V",
        "q",
        "I",
        "D",
        "r",
        "getAlpha",
        "setAlpha",
        "s",
        "v",
        "t",
        "u",
        "n",
        "f0",
        "U",
        "E",
        "w",
        "x",
        "y",
        "z",
        "J",
        "b8",
        "()J",
        "D2",
        "(J)V",
        "Landroidx/compose/ui/graphics/j5;",
        "w4",
        "()Landroidx/compose/ui/graphics/j5;",
        "Y4",
        "(Landroidx/compose/ui/graphics/j5;)V",
        "B",
        "Z",
        "d",
        "()Z",
        "Q",
        "(Z)V",
        "Landroidx/compose/ui/graphics/x4;",
        "m",
        "()Landroidx/compose/ui/graphics/x4;",
        "(Landroidx/compose/ui/graphics/x4;)V",
        "k0",
        "m0",
        "N",
        "o0",
        "V",
        "()I",
        "K",
        "(I)V",
        "G",
        "h",
        "f",
        "H",
        "Landroidx/compose/ui/graphics/i2;",
        "g",
        "()Landroidx/compose/ui/graphics/i2;",
        "k",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "q6",
        "isImportantForBounds",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/j3;",
        "Lkotlin/ExtensionFunctionType;",
        "L",
        "Lkotlin/jvm/functions/Function1;",
        "layerBlock",
        "Ib",
        "shouldAutoInvalidate",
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


# instance fields
.field private A:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private B:Z

.field private C:Landroidx/compose/ui/graphics/x4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private D:J

.field private E:J

.field private F:I

.field private G:I

.field private H:Landroidx/compose/ui/graphics/i2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final I:Z

.field private L:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private p:F

.field private q:F

.field private r:F

.field private s:F

.field private t:F

.field private u:F

.field private v:F

.field private w:F

.field private x:F

.field private y:F

.field private z:J


# direct methods
.method private constructor <init>(FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->p:F

    .line 4
    iput p2, p0, Landroidx/compose/ui/graphics/k5;->q:F

    .line 5
    iput p3, p0, Landroidx/compose/ui/graphics/k5;->r:F

    .line 6
    iput p4, p0, Landroidx/compose/ui/graphics/k5;->s:F

    .line 7
    iput p5, p0, Landroidx/compose/ui/graphics/k5;->t:F

    .line 8
    iput p6, p0, Landroidx/compose/ui/graphics/k5;->u:F

    .line 9
    iput p7, p0, Landroidx/compose/ui/graphics/k5;->v:F

    .line 10
    iput p8, p0, Landroidx/compose/ui/graphics/k5;->w:F

    .line 11
    iput p9, p0, Landroidx/compose/ui/graphics/k5;->x:F

    .line 12
    iput p10, p0, Landroidx/compose/ui/graphics/k5;->y:F

    .line 13
    iput-wide p11, p0, Landroidx/compose/ui/graphics/k5;->z:J

    .line 14
    iput-object p13, p0, Landroidx/compose/ui/graphics/k5;->A:Landroidx/compose/ui/graphics/j5;

    .line 15
    iput-boolean p14, p0, Landroidx/compose/ui/graphics/k5;->B:Z

    .line 16
    iput-object p15, p0, Landroidx/compose/ui/graphics/k5;->C:Landroidx/compose/ui/graphics/x4;

    move-wide/from16 p1, p16

    .line 17
    iput-wide p1, p0, Landroidx/compose/ui/graphics/k5;->D:J

    move-wide/from16 p1, p18

    .line 18
    iput-wide p1, p0, Landroidx/compose/ui/graphics/k5;->E:J

    move/from16 p1, p20

    .line 19
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->F:I

    move/from16 p1, p21

    .line 20
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->G:I

    move-object/from16 p1, p22

    .line 21
    iput-object p1, p0, Landroidx/compose/ui/graphics/k5;->H:Landroidx/compose/ui/graphics/i2;

    .line 22
    new-instance p1, Landroidx/compose/ui/graphics/k5$a;

    invoke-direct {p1, p0}, Landroidx/compose/ui/graphics/k5$a;-><init>(Landroidx/compose/ui/graphics/k5;)V

    iput-object p1, p0, Landroidx/compose/ui/graphics/k5;->L:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public constructor <init>(FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 24

    .prologue
    const/high16 v0, 0x10000

    and-int v0, p23, v0

    if-eqz v0, :cond_0

    .line 23
    sget-object v0, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->a()I

    move-result v0

    move/from16 v21, v0

    goto :goto_0

    :cond_0
    move/from16 v21, p20

    :goto_0
    const/high16 v0, 0x20000

    and-int v0, p23, v0

    if-eqz v0, :cond_1

    .line 25
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    move-result v0

    move/from16 v22, v0

    goto :goto_1

    :cond_1
    move/from16 v22, p21

    :goto_1
    const/high16 v0, 0x40000

    and-int v0, p23, v0

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    move-object/from16 v23, v0

    :goto_2
    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move/from16 v11, p10

    move-wide/from16 v12, p11

    move-object/from16 v14, p13

    move/from16 v15, p14

    move-object/from16 v16, p15

    move-wide/from16 v17, p16

    move-wide/from16 v19, p18

    goto :goto_3

    :cond_2
    move-object/from16 v23, p22

    goto :goto_2

    .line 27
    :goto_3
    invoke-direct/range {v1 .. v23}, Landroidx/compose/ui/graphics/k5;-><init>(FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;)V

    return-void
.end method

.method public synthetic constructor <init>(FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p22}, Landroidx/compose/ui/graphics/k5;-><init>(FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;)V

    return-void
.end method

.method public static final synthetic gc(Landroidx/compose/ui/graphics/k5;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/graphics/k5;->L:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object p0
.end method


# virtual methods
.method public final A(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->p:F

    .line 3
    return-void
.end method

.method public final B(Landroidx/compose/ui/graphics/x4;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/x4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/k5;->C:Landroidx/compose/ui/graphics/x4;

    .line 3
    return-void
.end method

.method public final C()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->p:F

    .line 3
    return v0
.end method

.method public final D(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->q:F

    .line 3
    return-void
.end method

.method public final D2(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/graphics/k5;->z:J

    .line 3
    return-void
.end method

.method public final E()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->v:F

    .line 3
    return v0
.end method

.method public final F(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->s:F

    .line 3
    return-void
.end method

.method public final I()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->q:F

    .line 3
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

.method public final K(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->F:I

    .line 3
    return-void
.end method

.method public final N()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/k5;->E:J

    .line 3
    return-wide v0
.end method

.method public final Q(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/k5;->B:Z

    .line 3
    return-void
.end method

.method public final U(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->u:F

    .line 3
    return-void
.end method

.method public final V()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->F:I

    .line 3
    return v0
.end method

.method public final Y4(Landroidx/compose/ui/graphics/j5;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/k5;->A:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-void
.end method

.method public final b8()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/k5;->z:J

    .line 3
    return-wide v0
.end method

.method public final d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/k5;->B:Z

    .line 3
    return v0
.end method

.method public final f(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->G:I

    .line 3
    return-void
.end method

.method public final f0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->u:F

    .line 3
    return v0
.end method

.method public final g()Landroidx/compose/ui/graphics/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/k5;->H:Landroidx/compose/ui/graphics/i2;

    .line 3
    return-object v0
.end method

.method public final getAlpha()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->r:F

    .line 3
    return v0
.end method

.method public final h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->G:I

    .line 3
    return v0
.end method

.method public final hc()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/k5;->L:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-static {p0, v0}, Landroidx/compose/ui/node/j0;->f(Landroidx/compose/ui/node/g0;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-void
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 7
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
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 12
    move-result v2

    .line 13
    new-instance v4, Landroidx/compose/ui/graphics/k5$b;

    .line 15
    invoke-direct {v4, p2, p0}, Landroidx/compose/ui/graphics/k5$b;-><init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/graphics/k5;)V

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v5, 0x4

    .line 21
    move-object v0, p1

    .line 22
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final k(Landroidx/compose/ui/graphics/i2;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/k5;->H:Landroidx/compose/ui/graphics/i2;

    .line 3
    return-void
.end method

.method public final k0()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/k5;->D:J

    .line 3
    return-wide v0
.end method

.method public final m()Landroidx/compose/ui/graphics/x4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/k5;->C:Landroidx/compose/ui/graphics/x4;

    .line 3
    return-object v0
.end method

.method public final m0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/graphics/k5;->D:J

    .line 3
    return-void
.end method

.method public final n(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->t:F

    .line 3
    return-void
.end method

.method public final o0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/graphics/k5;->E:J

    .line 3
    return-void
.end method

.method public final p()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->y:F

    .line 3
    return v0
.end method

.method public final q(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->y:F

    .line 3
    return-void
.end method

.method public q6()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/k5;->I:Z

    .line 3
    return v0
.end method

.method public final r(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->v:F

    .line 3
    return-void
.end method

.method public final s(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->w:F

    .line 3
    return-void
.end method

.method public final setAlpha(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->r:F

    .line 3
    return-void
.end method

.method public final t(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/k5;->x:F

    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "SimpleGraphicsLayerModifier(scaleX="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->p:F

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", scaleY="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->q:F

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", alpha = "

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->r:F

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", translationX="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->s:F

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, ", translationY="

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->t:F

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 53
    const-string v1, ", shadowElevation="

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->u:F

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 63
    const-string v1, ", rotationX="

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->v:F

    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 73
    const-string v1, ", rotationY="

    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->w:F

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 83
    const-string v1, ", rotationZ="

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->x:F

    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 93
    const-string v1, ", cameraDistance="

    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->y:F

    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 103
    const-string v1, ", transformOrigin="

    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    iget-wide v1, p0, Landroidx/compose/ui/graphics/k5;->z:J

    .line 110
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/s5;->n(J)Ljava/lang/String;

    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 117
    const-string v1, ", shape="

    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    iget-object v1, p0, Landroidx/compose/ui/graphics/k5;->A:Landroidx/compose/ui/graphics/j5;

    .line 124
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 127
    const-string v1, ", clip="

    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    iget-boolean v1, p0, Landroidx/compose/ui/graphics/k5;->B:Z

    .line 134
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 137
    const-string v1, ", renderEffect="

    .line 139
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    iget-object v1, p0, Landroidx/compose/ui/graphics/k5;->C:Landroidx/compose/ui/graphics/x4;

    .line 144
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    const-string v1, ", ambientShadowColor="

    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    iget-wide v1, p0, Landroidx/compose/ui/graphics/k5;->D:J

    .line 154
    const-string v3, ", spotShadowColor="

    .line 156
    invoke-static {v1, v2, v0, v3}, Landroidx/compose/animation/c1;->a(JLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 159
    iget-wide v1, p0, Landroidx/compose/ui/graphics/k5;->E:J

    .line 161
    const-string v3, ", compositingStrategy="

    .line 163
    invoke-static {v1, v2, v0, v3}, Landroidx/compose/animation/c1;->a(JLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 166
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->F:I

    .line 168
    invoke-static {v1}, Landroidx/compose/ui/graphics/y2;->i(I)Ljava/lang/String;

    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 175
    const-string v1, ", blendMode="

    .line 177
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    iget v1, p0, Landroidx/compose/ui/graphics/k5;->G:I

    .line 182
    invoke-static {v1}, Landroidx/compose/ui/graphics/n1;->I(I)Ljava/lang/String;

    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 189
    const-string v1, ", colorFilter="

    .line 191
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    iget-object v1, p0, Landroidx/compose/ui/graphics/k5;->H:Landroidx/compose/ui/graphics/i2;

    .line 196
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 199
    const/16 v1, 0x29

    .line 201
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 204
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    move-result-object v0

    .line 208
    return-object v0
.end method

.method public final u()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->t:F

    .line 3
    return v0
.end method

.method public final v()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->s:F

    .line 3
    return v0
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/ui/l;->h:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/k5;->B:Z

    .line 8
    if-nez v0, :cond_1

    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/graphics/k5;->A:Landroidx/compose/ui/graphics/j5;

    .line 13
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->Z1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/graphics/j5;)V

    .line 16
    return-void
.end method

.method public final w4()Landroidx/compose/ui/graphics/j5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/k5;->A:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-object v0
.end method

.method public final x()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->w:F

    .line 3
    return v0
.end method

.method public final y()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/k5;->x:F

    .line 3
    return v0
.end method
