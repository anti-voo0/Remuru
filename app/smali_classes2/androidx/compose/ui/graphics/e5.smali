.class public final Landroidx/compose/ui/graphics/e5;
.super Ljava/lang/Object;
.source "GraphicsLayerScope.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/j3;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0002\u0008\u001a\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0003R\"\u0010\u000e\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000b\"\u0004\u0008\u000c\u0010\rR*\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R*\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0012\u001a\u0004\u0008\t\u0010\u0014\"\u0004\u0008\u0019\u0010\u0016R*\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010\u0012\u001a\u0004\u0008\u001c\u0010\u0014\"\u0004\u0008\u001d\u0010\u0016R*\u0010!\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010\u0012\u001a\u0004\u0008 \u0010\u0014\"\u0004\u0008\u0012\u0010\u0016R*\u0010%\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010\u0012\u001a\u0004\u0008#\u0010\u0014\"\u0004\u0008$\u0010\u0016R*\u0010)\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008&\u0010\u0012\u001a\u0004\u0008\'\u0010\u0014\"\u0004\u0008(\u0010\u0016R*\u00101\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020*8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.\"\u0004\u0008/\u00100R*\u00105\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020*8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00082\u0010,\u001a\u0004\u00083\u0010.\"\u0004\u00084\u00100R*\u00109\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00086\u0010\u0012\u001a\u0004\u00087\u0010\u0014\"\u0004\u00088\u0010\u0016R*\u0010=\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008:\u0010\u0012\u001a\u0004\u0008;\u0010\u0014\"\u0004\u0008<\u0010\u0016R*\u0010A\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010\u0012\u001a\u0004\u0008?\u0010\u0014\"\u0004\u0008@\u0010\u0016R*\u0010E\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008B\u0010\u0012\u001a\u0004\u0008C\u0010\u0014\"\u0004\u0008D\u0010\u0016R*\u0010I\u001a\u00020F2\u0006\u0010\u0010\u001a\u00020F8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010,\u001a\u0004\u0008G\u0010.\"\u0004\u0008H\u00100R*\u0010Q\u001a\u00020J2\u0006\u0010\u0010\u001a\u00020J8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008K\u0010L\u001a\u0004\u0008M\u0010N\"\u0004\u0008O\u0010PR*\u0010W\u001a\u00020R2\u0006\u0010\u0010\u001a\u00020R8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008C\u0010S\u001a\u0004\u0008\u001b\u0010T\"\u0004\u0008U\u0010VR*\u0010[\u001a\u00020X2\u0006\u0010\u0010\u001a\u00020X8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008D\u0010\t\u001a\u0004\u0008Y\u0010\u000b\"\u0004\u0008Z\u0010\rR\"\u0010^\u001a\u00020\\8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00088\u0010,\u001a\u0004\u0008\u001f\u0010.\"\u0004\u0008]\u00100R\"\u0010d\u001a\u00020_8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008<\u0010`\u001a\u0004\u00082\u0010a\"\u0004\u0008b\u0010cR\"\u0010j\u001a\u00020e8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008@\u0010f\u001a\u0004\u0008K\u0010g\"\u0004\u0008h\u0010iR.\u0010p\u001a\u0004\u0018\u00010k2\u0008\u0010\u0010\u001a\u0004\u0018\u00010k8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010l\u001a\u0004\u0008B\u0010m\"\u0004\u0008n\u0010oR.\u0010u\u001a\u0004\u0018\u00010q2\u0008\u0010\u0010\u001a\u0004\u0018\u00010q8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008 \u0010r\u001a\u0004\u0008&\u0010s\"\u0004\u0008:\u0010tR*\u0010w\u001a\u00020v2\u0006\u0010\u0010\u001a\u00020v8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\t\u001a\u0004\u0008+\u0010\u000b\"\u0004\u0008\"\u0010\rR$\u0010~\u001a\u0004\u0018\u00010x8\u0000@\u0001X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u0010y\u001a\u0004\u0008z\u0010{\"\u0004\u0008|\u0010}R\u0014\u0010\u007f\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\u0014R\u0016\u0010\u0081\u0001\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u0080\u0001\u0010\u0014\u00a8\u0006\u0082\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/e5;",
        "Landroidx/compose/ui/graphics/j3;",
        "<init>",
        "()V",
        "",
        "G",
        "T",
        "",
        "a",
        "I",
        "w",
        "()I",
        "O",
        "(I)V",
        "mutatedFields",
        "",
        "value",
        "b",
        "F",
        "C",
        "()F",
        "A",
        "(F)V",
        "scaleX",
        "c",
        "D",
        "scaleY",
        "d",
        "getAlpha",
        "setAlpha",
        "alpha",
        "e",
        "v",
        "translationX",
        "f",
        "u",
        "n",
        "translationY",
        "g",
        "f0",
        "U",
        "shadowElevation",
        "Landroidx/compose/ui/graphics/h2;",
        "h",
        "J",
        "k0",
        "()J",
        "m0",
        "(J)V",
        "ambientShadowColor",
        "i",
        "N",
        "o0",
        "spotShadowColor",
        "j",
        "E",
        "r",
        "rotationX",
        "k",
        "x",
        "s",
        "rotationY",
        "l",
        "y",
        "t",
        "rotationZ",
        "m",
        "p",
        "q",
        "cameraDistance",
        "Landroidx/compose/ui/graphics/s5;",
        "b8",
        "D2",
        "transformOrigin",
        "Landroidx/compose/ui/graphics/j5;",
        "o",
        "Landroidx/compose/ui/graphics/j5;",
        "w4",
        "()Landroidx/compose/ui/graphics/j5;",
        "Y4",
        "(Landroidx/compose/ui/graphics/j5;)V",
        "shape",
        "",
        "Z",
        "()Z",
        "Q",
        "(Z)V",
        "clip",
        "Landroidx/compose/ui/graphics/y2;",
        "V",
        "K",
        "compositingStrategy",
        "Lo0/n;",
        "S",
        "size",
        "Landroidx/compose/ui/unit/e;",
        "Landroidx/compose/ui/unit/e;",
        "()Landroidx/compose/ui/unit/e;",
        "L",
        "(Landroidx/compose/ui/unit/e;)V",
        "graphicsDensity",
        "Landroidx/compose/ui/unit/x;",
        "Landroidx/compose/ui/unit/x;",
        "()Landroidx/compose/ui/unit/x;",
        "M",
        "(Landroidx/compose/ui/unit/x;)V",
        "layoutDirection",
        "Landroidx/compose/ui/graphics/x4;",
        "Landroidx/compose/ui/graphics/x4;",
        "()Landroidx/compose/ui/graphics/x4;",
        "B",
        "(Landroidx/compose/ui/graphics/x4;)V",
        "renderEffect",
        "Landroidx/compose/ui/graphics/i2;",
        "Landroidx/compose/ui/graphics/i2;",
        "()Landroidx/compose/ui/graphics/i2;",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "colorFilter",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "Landroidx/compose/ui/graphics/y3;",
        "Landroidx/compose/ui/graphics/y3;",
        "z",
        "()Landroidx/compose/ui/graphics/y3;",
        "P",
        "(Landroidx/compose/ui/graphics/y3;)V",
        "outline",
        "density",
        "s0",
        "fontScale",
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


# static fields
.field public static final y:I


# instance fields
.field private a:I

.field private b:F

.field private c:F

.field private d:F

.field private e:F

.field private f:F

.field private g:F

.field private h:J

.field private i:J

.field private j:F

.field private k:F

.field private l:F

.field private m:F

.field private n:J

.field private o:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private p:Z

.field private q:I

.field private r:J

.field private s:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Landroidx/compose/ui/graphics/x4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private v:Landroidx/compose/ui/graphics/i2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:I

.field private x:Landroidx/compose/ui/graphics/y3;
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

.method public constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->b:F

    .line 8
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->c:F

    .line 10
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->d:F

    .line 12
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 15
    move-result-wide v1

    .line 16
    iput-wide v1, p0, Landroidx/compose/ui/graphics/e5;->h:J

    .line 18
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 21
    move-result-wide v1

    .line 22
    iput-wide v1, p0, Landroidx/compose/ui/graphics/e5;->i:J

    .line 24
    const/high16 v1, 0x41000000    # 8.0f

    .line 26
    iput v1, p0, Landroidx/compose/ui/graphics/e5;->m:F

    .line 28
    sget-object v1, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 36
    move-result-wide v1

    .line 37
    iput-wide v1, p0, Landroidx/compose/ui/graphics/e5;->n:J

    .line 39
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Landroidx/compose/ui/graphics/e5;->o:Landroidx/compose/ui/graphics/j5;

    .line 45
    sget-object v1, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->a()I

    .line 53
    move-result v1

    .line 54
    iput v1, p0, Landroidx/compose/ui/graphics/e5;->q:I

    .line 56
    sget-object v1, Lo0/n;->b:Lo0/n$a;

    .line 58
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    invoke-static {}, Lo0/n;->a()J

    .line 64
    move-result-wide v1

    .line 65
    iput-wide v1, p0, Landroidx/compose/ui/graphics/e5;->r:J

    .line 67
    const/4 v1, 0x2

    .line 68
    const/4 v2, 0x0

    .line 69
    const/4 v3, 0x0

    .line 70
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/ui/unit/g;->b(FFILjava/lang/Object;)Landroidx/compose/ui/unit/e;

    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Landroidx/compose/ui/graphics/e5;->s:Landroidx/compose/ui/unit/e;

    .line 76
    sget-object v0, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 78
    iput-object v0, p0, Landroidx/compose/ui/graphics/e5;->t:Landroidx/compose/ui/unit/x;

    .line 80
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 82
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 88
    move-result v0

    .line 89
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->w:I

    .line 91
    return-void
.end method


# virtual methods
.method public A(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->b:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 10
    or-int/lit8 v0, v0, 0x1

    .line 12
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 14
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->b:F

    .line 16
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
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->u:Landroidx/compose/ui/graphics/x4;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 11
    const/high16 v1, 0x20000

    .line 13
    or-int/2addr v0, v1

    .line 14
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 16
    iput-object p1, p0, Landroidx/compose/ui/graphics/e5;->u:Landroidx/compose/ui/graphics/x4;

    .line 18
    :cond_0
    return-void
.end method

.method public C()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->b:F

    .line 3
    return v0
.end method

.method public D(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->c:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 10
    or-int/lit8 v0, v0, 0x2

    .line 12
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 14
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->c:F

    .line 16
    return-void
.end method

.method public D2(J)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/e5;->n:J

    .line 3
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/graphics/s5;->i(JJ)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 11
    or-int/lit16 v0, v0, 0x1000

    .line 13
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 15
    iput-wide p1, p0, Landroidx/compose/ui/graphics/e5;->n:J

    .line 17
    :cond_0
    return-void
.end method

.method public E()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->j:F

    .line 3
    return v0
.end method

.method public F(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->e:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 10
    or-int/lit8 v0, v0, 0x8

    .line 12
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 14
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->e:F

    .line 16
    return-void
.end method

.method public final G()V
    .locals 4

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->A(F)V

    .line 6
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->D(F)V

    .line 9
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->setAlpha(F)V

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->F(F)V

    .line 16
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->n(F)V

    .line 19
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->U(F)V

    .line 22
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 25
    move-result-wide v1

    .line 26
    invoke-virtual {p0, v1, v2}, Landroidx/compose/ui/graphics/e5;->m0(J)V

    .line 29
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 32
    move-result-wide v1

    .line 33
    invoke-virtual {p0, v1, v2}, Landroidx/compose/ui/graphics/e5;->o0(J)V

    .line 36
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->r(F)V

    .line 39
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->s(F)V

    .line 42
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->t(F)V

    .line 45
    const/high16 v0, 0x41000000    # 8.0f

    .line 47
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->q(F)V

    .line 50
    sget-object v0, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 52
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 58
    move-result-wide v0

    .line 59
    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/graphics/e5;->D2(J)V

    .line 62
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->Y4(Landroidx/compose/ui/graphics/j5;)V

    .line 69
    const/4 v0, 0x0

    .line 70
    invoke-virtual {p0, v0}, Landroidx/compose/ui/graphics/e5;->Q(Z)V

    .line 73
    const/4 v1, 0x0

    .line 74
    invoke-virtual {p0, v1}, Landroidx/compose/ui/graphics/e5;->B(Landroidx/compose/ui/graphics/x4;)V

    .line 77
    invoke-virtual {p0, v1}, Landroidx/compose/ui/graphics/e5;->k(Landroidx/compose/ui/graphics/i2;)V

    .line 80
    sget-object v2, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 82
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 88
    move-result v2

    .line 89
    invoke-virtual {p0, v2}, Landroidx/compose/ui/graphics/e5;->f(I)V

    .line 92
    sget-object v2, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 94
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->a()I

    .line 100
    move-result v2

    .line 101
    invoke-virtual {p0, v2}, Landroidx/compose/ui/graphics/e5;->K(I)V

    .line 104
    sget-object v2, Lo0/n;->b:Lo0/n$a;

    .line 106
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    invoke-static {}, Lo0/n;->a()J

    .line 112
    move-result-wide v2

    .line 113
    iput-wide v2, p0, Landroidx/compose/ui/graphics/e5;->r:J

    .line 115
    iput-object v1, p0, Landroidx/compose/ui/graphics/e5;->x:Landroidx/compose/ui/graphics/y3;

    .line 117
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 119
    return-void
.end method

.method public I()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->c:F

    .line 3
    return v0
.end method

.method public K(I)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->q:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 8
    const v1, 0x8000

    .line 11
    or-int/2addr v0, v1

    .line 12
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 14
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->q:I

    .line 16
    return-void
.end method

.method public final L(Landroidx/compose/ui/unit/e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/e5;->s:Landroidx/compose/ui/unit/e;

    .line 3
    return-void
.end method

.method public final M(Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/e5;->t:Landroidx/compose/ui/unit/x;

    .line 3
    return-void
.end method

.method public N()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/e5;->i:J

    .line 3
    return-wide v0
.end method

.method public final O(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 3
    return-void
.end method

.method public final P(Landroidx/compose/ui/graphics/y3;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/y3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/e5;->x:Landroidx/compose/ui/graphics/y3;

    .line 3
    return-void
.end method

.method public Q(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/e5;->p:Z

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 7
    or-int/lit16 v0, v0, 0x4000

    .line 9
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 11
    iput-boolean p1, p0, Landroidx/compose/ui/graphics/e5;->p:Z

    .line 13
    :cond_0
    return-void
.end method

.method public S(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/graphics/e5;->r:J

    .line 3
    return-void
.end method

.method public final T()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->o:Landroidx/compose/ui/graphics/j5;

    .line 3
    iget-wide v1, p0, Landroidx/compose/ui/graphics/e5;->r:J

    .line 5
    iget-object v3, p0, Landroidx/compose/ui/graphics/e5;->t:Landroidx/compose/ui/unit/x;

    .line 7
    iget-object v4, p0, Landroidx/compose/ui/graphics/e5;->s:Landroidx/compose/ui/unit/e;

    .line 9
    invoke-interface {v0, v1, v2, v3, v4}, Landroidx/compose/ui/graphics/j5;->a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Landroidx/compose/ui/graphics/e5;->x:Landroidx/compose/ui/graphics/y3;

    .line 15
    return-void
.end method

.method public U(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->g:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 10
    or-int/lit8 v0, v0, 0x20

    .line 12
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 14
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->g:F

    .line 16
    return-void
.end method

.method public V()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->q:I

    .line 3
    return v0
.end method

.method public Y4(Landroidx/compose/ui/graphics/j5;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->o:Landroidx/compose/ui/graphics/j5;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 11
    or-int/lit16 v0, v0, 0x2000

    .line 13
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 15
    iput-object p1, p0, Landroidx/compose/ui/graphics/e5;->o:Landroidx/compose/ui/graphics/j5;

    .line 17
    :cond_0
    return-void
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->s:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b8()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/e5;->n:J

    .line 3
    return-wide v0
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/graphics/e5;->p:Z

    .line 3
    return v0
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/e5;->r:J

    .line 3
    return-wide v0
.end method

.method public f(I)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->w:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 8
    const/high16 v1, 0x80000

    .line 10
    or-int/2addr v0, v1

    .line 11
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 13
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->w:I

    .line 15
    return-void
.end method

.method public f0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->g:F

    .line 3
    return v0
.end method

.method public g()Landroidx/compose/ui/graphics/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->v:Landroidx/compose/ui/graphics/i2;

    .line 3
    return-object v0
.end method

.method public getAlpha()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->d:F

    .line 3
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->w:I

    .line 3
    return v0
.end method

.method public final i()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->s:Landroidx/compose/ui/unit/e;

    .line 3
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
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->v:Landroidx/compose/ui/graphics/i2;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 11
    const/high16 v1, 0x40000

    .line 13
    or-int/2addr v0, v1

    .line 14
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 16
    iput-object p1, p0, Landroidx/compose/ui/graphics/e5;->v:Landroidx/compose/ui/graphics/i2;

    .line 18
    :cond_0
    return-void
.end method

.method public k0()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/e5;->h:J

    .line 3
    return-wide v0
.end method

.method public m()Landroidx/compose/ui/graphics/x4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->u:Landroidx/compose/ui/graphics/x4;

    .line 3
    return-object v0
.end method

.method public m0(J)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/e5;->h:J

    .line 3
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 11
    or-int/lit8 v0, v0, 0x40

    .line 13
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 15
    iput-wide p1, p0, Landroidx/compose/ui/graphics/e5;->h:J

    .line 17
    :cond_0
    return-void
.end method

.method public n(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->f:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 10
    or-int/lit8 v0, v0, 0x10

    .line 12
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 14
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->f:F

    .line 16
    return-void
.end method

.method public final o()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->t:Landroidx/compose/ui/unit/x;

    .line 3
    return-object v0
.end method

.method public o0(J)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/e5;->i:J

    .line 3
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 11
    or-int/lit16 v0, v0, 0x80

    .line 13
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 15
    iput-wide p1, p0, Landroidx/compose/ui/graphics/e5;->i:J

    .line 17
    :cond_0
    return-void
.end method

.method public p()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->m:F

    .line 3
    return v0
.end method

.method public q(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->m:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 10
    or-int/lit16 v0, v0, 0x800

    .line 12
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 14
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->m:F

    .line 16
    return-void
.end method

.method public r(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->j:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 10
    or-int/lit16 v0, v0, 0x100

    .line 12
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 14
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->j:F

    .line 16
    return-void
.end method

.method public s(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->k:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 10
    or-int/lit16 v0, v0, 0x200

    .line 12
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 14
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->k:F

    .line 16
    return-void
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->s:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public setAlpha(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->d:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 10
    or-int/lit8 v0, v0, 0x4

    .line 12
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 14
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->d:F

    .line 16
    return-void
.end method

.method public t(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->l:F

    .line 3
    cmpg-float v0, v0, p1

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 10
    or-int/lit16 v0, v0, 0x400

    .line 12
    iput v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 14
    iput p1, p0, Landroidx/compose/ui/graphics/e5;->l:F

    .line 16
    return-void
.end method

.method public u()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->f:F

    .line 3
    return v0
.end method

.method public v()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->e:F

    .line 3
    return v0
.end method

.method public final w()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->a:I

    .line 3
    return v0
.end method

.method public w4()Landroidx/compose/ui/graphics/j5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->o:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-object v0
.end method

.method public x()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->k:F

    .line 3
    return v0
.end method

.method public y()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/e5;->l:F

    .line 3
    return v0
.end method

.method public final z()Landroidx/compose/ui/graphics/y3;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/e5;->x:Landroidx/compose/ui/graphics/y3;

    .line 3
    return-object v0
.end method
