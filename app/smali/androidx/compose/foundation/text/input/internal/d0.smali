.class public final Landroidx/compose/foundation/text/input/internal/d0;
.super Landroidx/compose/ui/node/g1;
.source "CoreTextFieldSemanticsModifier.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/foundation/text/input/internal/r0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0018\u0008\u0081\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001a*\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010!J\u0010\u0010\"\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\"\u0010#J\u0010\u0010$\u001a\u00020\u0007H\u00c6\u0003\u00a2\u0006\u0004\u0008$\u0010%J\u0010\u0010&\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008&\u0010\'J\u0010\u0010(\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008(\u0010\'J\u0010\u0010)\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008)\u0010\'J\u0010\u0010*\u001a\u00020\rH\u00c6\u0003\u00a2\u0006\u0004\u0008*\u0010+J\u0010\u0010,\u001a\u00020\u000fH\u00c6\u0003\u00a2\u0006\u0004\u0008,\u0010-J\u0010\u0010.\u001a\u00020\u0011H\u00c6\u0003\u00a2\u0006\u0004\u0008.\u0010/J\u0010\u00100\u001a\u00020\u0013H\u00c6\u0003\u00a2\u0006\u0004\u00080\u00101Jt\u00102\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0013H\u00c6\u0001\u00a2\u0006\u0004\u00082\u00103J\u0010\u00105\u001a\u000204H\u00d6\u0001\u00a2\u0006\u0004\u00085\u00106J\u0010\u00108\u001a\u000207H\u00d6\u0001\u00a2\u0006\u0004\u00088\u00109J\u001a\u0010<\u001a\u00020\t2\u0008\u0010;\u001a\u0004\u0018\u00010:H\u00d6\u0003\u00a2\u0006\u0004\u0008<\u0010=R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010>\u001a\u0004\u0008?\u0010!R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010#R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010C\u001a\u0004\u0008D\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u00080\u0010E\u001a\u0004\u0008F\u0010\'R\u0017\u0010\u000b\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010E\u001a\u0004\u0008G\u0010\'R\u0017\u0010\u000c\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010E\u001a\u0004\u0008H\u0010\'R\u0017\u0010\u000e\u001a\u00020\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008I\u0010J\u001a\u0004\u0008K\u0010+R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010L\u001a\u0004\u0008M\u0010-R\u0017\u0010\u0012\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010N\u001a\u0004\u0008O\u0010/R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010P\u001a\u0004\u0008Q\u00101\u00a8\u0006R"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/d0;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/foundation/text/input/internal/r0;",
        "Landroidx/compose/ui/text/input/h1;",
        "transformedText",
        "Landroidx/compose/ui/text/input/y0;",
        "value",
        "Landroidx/compose/foundation/text/s5;",
        "state",
        "",
        "readOnly",
        "enabled",
        "isPassword",
        "Landroidx/compose/ui/text/input/m0;",
        "offsetMapping",
        "Landroidx/compose/foundation/text/selection/s4;",
        "manager",
        "Landroidx/compose/ui/text/input/u;",
        "imeOptions",
        "Landroidx/compose/ui/focus/k0;",
        "focusRequester",
        "<init>",
        "(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)V",
        "s",
        "()Landroidx/compose/foundation/text/input/internal/r0;",
        "node",
        "",
        "E",
        "(Landroidx/compose/foundation/text/input/internal/r0;)V",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "e",
        "()Landroidx/compose/ui/text/input/h1;",
        "g",
        "()Landroidx/compose/ui/text/input/y0;",
        "h",
        "()Landroidx/compose/foundation/text/s5;",
        "j",
        "()Z",
        "k",
        "l",
        "m",
        "()Landroidx/compose/ui/text/input/m0;",
        "n",
        "()Landroidx/compose/foundation/text/selection/s4;",
        "p",
        "()Landroidx/compose/ui/text/input/u;",
        "f",
        "()Landroidx/compose/ui/focus/k0;",
        "q",
        "(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)Landroidx/compose/foundation/text/input/internal/d0;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Landroidx/compose/ui/text/input/h1;",
        "B",
        "d",
        "Landroidx/compose/ui/text/input/y0;",
        "C",
        "Landroidx/compose/foundation/text/s5;",
        "A",
        "Z",
        "y",
        "t",
        "D",
        "i",
        "Landroidx/compose/ui/text/input/m0;",
        "x",
        "Landroidx/compose/foundation/text/selection/s4;",
        "v",
        "Landroidx/compose/ui/text/input/u;",
        "u",
        "Landroidx/compose/ui/focus/k0;",
        "J1",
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


# static fields
.field public static final m:I


# instance fields
.field private final c:Landroidx/compose/ui/text/input/h1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/text/input/y0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/foundation/text/s5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Z

.field private final g:Z

.field private final h:Z

.field private final i:Landroidx/compose/ui/text/input/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/foundation/text/selection/s4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/ui/text/input/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/ui/focus/k0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/input/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/s5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/text/input/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/selection/s4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/text/input/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/d0;->c:Landroidx/compose/ui/text/input/h1;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/d0;->d:Landroidx/compose/ui/text/input/y0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/d0;->e:Landroidx/compose/foundation/text/s5;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/text/input/internal/d0;->f:Z

    .line 12
    iput-boolean p5, p0, Landroidx/compose/foundation/text/input/internal/d0;->g:Z

    .line 14
    iput-boolean p6, p0, Landroidx/compose/foundation/text/input/internal/d0;->h:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/text/input/internal/d0;->i:Landroidx/compose/ui/text/input/m0;

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/text/input/internal/d0;->j:Landroidx/compose/foundation/text/selection/s4;

    .line 20
    iput-object p9, p0, Landroidx/compose/foundation/text/input/internal/d0;->k:Landroidx/compose/ui/text/input/u;

    .line 22
    iput-object p10, p0, Landroidx/compose/foundation/text/input/internal/d0;->l:Landroidx/compose/ui/focus/k0;

    .line 24
    return-void
.end method

.method public static r(Landroidx/compose/foundation/text/input/internal/d0;Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/internal/d0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p12, p11, 0x1

    .line 3
    if-eqz p12, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/d0;->c:Landroidx/compose/ui/text/input/h1;

    .line 7
    :cond_0
    and-int/lit8 p12, p11, 0x2

    .line 9
    if-eqz p12, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/d0;->d:Landroidx/compose/ui/text/input/y0;

    .line 13
    :cond_1
    and-int/lit8 p12, p11, 0x4

    .line 15
    if-eqz p12, :cond_2

    .line 17
    iget-object p3, p0, Landroidx/compose/foundation/text/input/internal/d0;->e:Landroidx/compose/foundation/text/s5;

    .line 19
    :cond_2
    and-int/lit8 p12, p11, 0x8

    .line 21
    if-eqz p12, :cond_3

    .line 23
    iget-boolean p4, p0, Landroidx/compose/foundation/text/input/internal/d0;->f:Z

    .line 25
    :cond_3
    and-int/lit8 p12, p11, 0x10

    .line 27
    if-eqz p12, :cond_4

    .line 29
    iget-boolean p5, p0, Landroidx/compose/foundation/text/input/internal/d0;->g:Z

    .line 31
    :cond_4
    and-int/lit8 p12, p11, 0x20

    .line 33
    if-eqz p12, :cond_5

    .line 35
    iget-boolean p6, p0, Landroidx/compose/foundation/text/input/internal/d0;->h:Z

    .line 37
    :cond_5
    and-int/lit8 p12, p11, 0x40

    .line 39
    if-eqz p12, :cond_6

    .line 41
    iget-object p7, p0, Landroidx/compose/foundation/text/input/internal/d0;->i:Landroidx/compose/ui/text/input/m0;

    .line 43
    :cond_6
    and-int/lit16 p12, p11, 0x80

    .line 45
    if-eqz p12, :cond_7

    .line 47
    iget-object p8, p0, Landroidx/compose/foundation/text/input/internal/d0;->j:Landroidx/compose/foundation/text/selection/s4;

    .line 49
    :cond_7
    and-int/lit16 p12, p11, 0x100

    .line 51
    if-eqz p12, :cond_8

    .line 53
    iget-object p9, p0, Landroidx/compose/foundation/text/input/internal/d0;->k:Landroidx/compose/ui/text/input/u;

    .line 55
    :cond_8
    and-int/lit16 p11, p11, 0x200

    .line 57
    if-eqz p11, :cond_9

    .line 59
    iget-object p10, p0, Landroidx/compose/foundation/text/input/internal/d0;->l:Landroidx/compose/ui/focus/k0;

    .line 61
    :cond_9
    move-object p12, p10

    .line 62
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    move-object p10, p8

    .line 66
    move p8, p6

    .line 67
    move p6, p4

    .line 68
    move-object p4, p2

    .line 69
    new-instance p2, Landroidx/compose/foundation/text/input/internal/d0;

    .line 71
    move-object p11, p9

    .line 72
    move-object p9, p7

    .line 73
    move p7, p5

    .line 74
    move-object p5, p3

    .line 75
    move-object p3, p1

    .line 76
    invoke-direct/range {p2 .. p12}, Landroidx/compose/foundation/text/input/internal/d0;-><init>(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)V

    .line 79
    return-object p2
.end method


# virtual methods
.method public final A()Landroidx/compose/foundation/text/s5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->e:Landroidx/compose/foundation/text/s5;

    .line 3
    return-object v0
.end method

.method public final B()Landroidx/compose/ui/text/input/h1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->c:Landroidx/compose/ui/text/input/h1;

    .line 3
    return-object v0
.end method

.method public final C()Landroidx/compose/ui/text/input/y0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->d:Landroidx/compose/ui/text/input/y0;

    .line 3
    return-object v0
.end method

.method public final D()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->h:Z

    .line 3
    return v0
.end method

.method public E(Landroidx/compose/foundation/text/input/internal/r0;)V
    .locals 11
    .param p1    # Landroidx/compose/foundation/text/input/internal/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->c:Landroidx/compose/ui/text/input/h1;

    .line 3
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/d0;->d:Landroidx/compose/ui/text/input/y0;

    .line 5
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/d0;->e:Landroidx/compose/foundation/text/s5;

    .line 7
    iget-boolean v4, p0, Landroidx/compose/foundation/text/input/internal/d0;->f:Z

    .line 9
    iget-boolean v5, p0, Landroidx/compose/foundation/text/input/internal/d0;->g:Z

    .line 11
    iget-boolean v6, p0, Landroidx/compose/foundation/text/input/internal/d0;->h:Z

    .line 13
    iget-object v7, p0, Landroidx/compose/foundation/text/input/internal/d0;->i:Landroidx/compose/ui/text/input/m0;

    .line 15
    iget-object v8, p0, Landroidx/compose/foundation/text/input/internal/d0;->j:Landroidx/compose/foundation/text/selection/s4;

    .line 17
    iget-object v9, p0, Landroidx/compose/foundation/text/input/internal/d0;->k:Landroidx/compose/ui/text/input/u;

    .line 19
    iget-object v10, p0, Landroidx/compose/foundation/text/input/internal/d0;->l:Landroidx/compose/ui/focus/k0;

    .line 21
    move-object v0, p1

    .line 22
    invoke-virtual/range {v0 .. v10}, Landroidx/compose/foundation/text/input/internal/r0;->kd(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)V

    .line 25
    return-void
.end method

.method public final J1()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->l:Landroidx/compose/ui/focus/k0;

    .line 3
    return-object v0
.end method

.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/d0;->s()Landroidx/compose/foundation/text/input/internal/r0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Landroidx/compose/ui/platform/n2;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/platform/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/text/input/internal/r0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/d0;->E(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 6
    return-void
.end method

.method public final e()Landroidx/compose/ui/text/input/h1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->c:Landroidx/compose/ui/text/input/h1;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/text/input/internal/d0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/foundation/text/input/internal/d0;

    .line 13
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->c:Landroidx/compose/ui/text/input/h1;

    .line 15
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/d0;->c:Landroidx/compose/ui/text/input/h1;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->d:Landroidx/compose/ui/text/input/y0;

    .line 26
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/d0;->d:Landroidx/compose/ui/text/input/y0;

    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->e:Landroidx/compose/foundation/text/s5;

    .line 37
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/d0;->e:Landroidx/compose/foundation/text/s5;

    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 45
    return v2

    .line 46
    :cond_4
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->f:Z

    .line 48
    iget-boolean v3, p1, Landroidx/compose/foundation/text/input/internal/d0;->f:Z

    .line 50
    if-eq v1, v3, :cond_5

    .line 52
    return v2

    .line 53
    :cond_5
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->g:Z

    .line 55
    iget-boolean v3, p1, Landroidx/compose/foundation/text/input/internal/d0;->g:Z

    .line 57
    if-eq v1, v3, :cond_6

    .line 59
    return v2

    .line 60
    :cond_6
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->h:Z

    .line 62
    iget-boolean v3, p1, Landroidx/compose/foundation/text/input/internal/d0;->h:Z

    .line 64
    if-eq v1, v3, :cond_7

    .line 66
    return v2

    .line 67
    :cond_7
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->i:Landroidx/compose/ui/text/input/m0;

    .line 69
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/d0;->i:Landroidx/compose/ui/text/input/m0;

    .line 71
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_8

    .line 77
    return v2

    .line 78
    :cond_8
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->j:Landroidx/compose/foundation/text/selection/s4;

    .line 80
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/d0;->j:Landroidx/compose/foundation/text/selection/s4;

    .line 82
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    move-result v1

    .line 86
    if-nez v1, :cond_9

    .line 88
    return v2

    .line 89
    :cond_9
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->k:Landroidx/compose/ui/text/input/u;

    .line 91
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/d0;->k:Landroidx/compose/ui/text/input/u;

    .line 93
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_a

    .line 99
    return v2

    .line 100
    :cond_a
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->l:Landroidx/compose/ui/focus/k0;

    .line 102
    iget-object p1, p1, Landroidx/compose/foundation/text/input/internal/d0;->l:Landroidx/compose/ui/focus/k0;

    .line 104
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    move-result p1

    .line 108
    if-nez p1, :cond_b

    .line 110
    return v2

    .line 111
    :cond_b
    return v0
.end method

.method public final f()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->l:Landroidx/compose/ui/focus/k0;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/ui/text/input/y0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->d:Landroidx/compose/ui/text/input/y0;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/compose/foundation/text/s5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->e:Landroidx/compose/foundation/text/s5;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->c:Landroidx/compose/ui/text/input/h1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/h1;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/d0;->d:Landroidx/compose/ui/text/input/y0;

    .line 12
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/y0;->hashCode()I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->e:Landroidx/compose/foundation/text/s5;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v2

    .line 25
    mul-int/2addr v0, v1

    .line 26
    iget-boolean v2, p0, Landroidx/compose/foundation/text/input/internal/d0;->f:Z

    .line 28
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 31
    move-result v0

    .line 32
    iget-boolean v2, p0, Landroidx/compose/foundation/text/input/internal/d0;->g:Z

    .line 34
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 37
    move-result v0

    .line 38
    iget-boolean v2, p0, Landroidx/compose/foundation/text/input/internal/d0;->h:Z

    .line 40
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 43
    move-result v0

    .line 44
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/d0;->i:Landroidx/compose/ui/text/input/m0;

    .line 46
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 49
    move-result v2

    .line 50
    add-int/2addr v2, v0

    .line 51
    mul-int/2addr v2, v1

    .line 52
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->j:Landroidx/compose/foundation/text/selection/s4;

    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 57
    move-result v0

    .line 58
    add-int/2addr v0, v2

    .line 59
    mul-int/2addr v0, v1

    .line 60
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/d0;->k:Landroidx/compose/ui/text/input/u;

    .line 62
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/u;->hashCode()I

    .line 65
    move-result v2

    .line 66
    add-int/2addr v2, v0

    .line 67
    mul-int/2addr v2, v1

    .line 68
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->l:Landroidx/compose/ui/focus/k0;

    .line 70
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 73
    move-result v0

    .line 74
    add-int/2addr v0, v2

    .line 75
    return v0
.end method

.method public final j()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->f:Z

    .line 3
    return v0
.end method

.method public final k()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->g:Z

    .line 3
    return v0
.end method

.method public final l()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->h:Z

    .line 3
    return v0
.end method

.method public final m()Landroidx/compose/ui/text/input/m0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->i:Landroidx/compose/ui/text/input/m0;

    .line 3
    return-object v0
.end method

.method public final n()Landroidx/compose/foundation/text/selection/s4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->j:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    return-object v0
.end method

.method public final p()Landroidx/compose/ui/text/input/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->k:Landroidx/compose/ui/text/input/u;

    .line 3
    return-object v0
.end method

.method public final q(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)Landroidx/compose/foundation/text/input/internal/d0;
    .locals 11
    .param p1    # Landroidx/compose/ui/text/input/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/s5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/text/input/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/selection/s4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/text/input/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/d0;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move v4, p4

    .line 7
    move/from16 v5, p5

    .line 9
    move/from16 v6, p6

    .line 11
    move-object/from16 v7, p7

    .line 13
    move-object/from16 v8, p8

    .line 15
    move-object/from16 v9, p9

    .line 17
    move-object/from16 v10, p10

    .line 19
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/text/input/internal/d0;-><init>(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)V

    .line 22
    return-object v0
.end method

.method public s()Landroidx/compose/foundation/text/input/internal/r0;
    .locals 11
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/r0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->c:Landroidx/compose/ui/text/input/h1;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/d0;->d:Landroidx/compose/ui/text/input/y0;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/d0;->e:Landroidx/compose/foundation/text/s5;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/foundation/text/input/internal/d0;->f:Z

    .line 11
    iget-boolean v5, p0, Landroidx/compose/foundation/text/input/internal/d0;->g:Z

    .line 13
    iget-boolean v6, p0, Landroidx/compose/foundation/text/input/internal/d0;->h:Z

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/text/input/internal/d0;->i:Landroidx/compose/ui/text/input/m0;

    .line 17
    iget-object v8, p0, Landroidx/compose/foundation/text/input/internal/d0;->j:Landroidx/compose/foundation/text/selection/s4;

    .line 19
    iget-object v9, p0, Landroidx/compose/foundation/text/input/internal/d0;->k:Landroidx/compose/ui/text/input/u;

    .line 21
    iget-object v10, p0, Landroidx/compose/foundation/text/input/internal/d0;->l:Landroidx/compose/ui/focus/k0;

    .line 23
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/text/input/internal/r0;-><init>(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)V

    .line 26
    return-object v0
.end method

.method public final t()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->g:Z

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "CoreTextFieldSemanticsModifier(transformedText="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->c:Landroidx/compose/ui/text/input/h1;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", value="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->d:Landroidx/compose/ui/text/input/y0;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", state="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->e:Landroidx/compose/foundation/text/s5;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", readOnly="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->f:Z

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, ", enabled="

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->g:Z

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 53
    const-string v1, ", isPassword="

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->h:Z

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 63
    const-string v1, ", offsetMapping="

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->i:Landroidx/compose/ui/text/input/m0;

    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    const-string v1, ", manager="

    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->j:Landroidx/compose/foundation/text/selection/s4;

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    const-string v1, ", imeOptions="

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->k:Landroidx/compose/ui/text/input/u;

    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    const-string v1, ", focusRequester="

    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d0;->l:Landroidx/compose/ui/focus/k0;

    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    const/16 v1, 0x29

    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    move-result-object v0

    .line 112
    return-object v0
.end method

.method public final u()Landroidx/compose/ui/text/input/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->k:Landroidx/compose/ui/text/input/u;

    .line 3
    return-object v0
.end method

.method public final v()Landroidx/compose/foundation/text/selection/s4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->j:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    return-object v0
.end method

.method public final x()Landroidx/compose/ui/text/input/m0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->i:Landroidx/compose/ui/text/input/m0;

    .line 3
    return-object v0
.end method

.method public final y()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/d0;->f:Z

    .line 3
    return v0
.end method
