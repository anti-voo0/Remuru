.class public final Landroidx/compose/ui/draw/e0;
.super Landroidx/compose/ui/node/g1;
.source "Shadow.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/ui/graphics/v1;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u000e\u0008\u0081\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ \u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u00a2\u0006\u0002\u0008\u0011H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0010*\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007H\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010!J\u0010\u0010\"\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\"\u0010#J\u0010\u0010$\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008$\u0010#JB\u0010%\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\tH\u00c6\u0001\u00a2\u0006\u0004\u0008%\u0010&J\u0010\u0010(\u001a\u00020\'H\u00d6\u0001\u00a2\u0006\u0004\u0008(\u0010)J\u0010\u0010+\u001a\u00020*H\u00d6\u0001\u00a2\u0006\u0004\u0008+\u0010,J\u001a\u0010/\u001a\u00020\u00072\u0008\u0010.\u001a\u0004\u0018\u00010-H\u00d6\u0003\u00a2\u0006\u0004\u0008/\u00100R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u00101\u001a\u0004\u00082\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u00083\u00104\u001a\u0004\u00085\u0010\u001fR\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u00106\u001a\u0004\u00087\u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u00108\u001a\u0004\u00089\u0010#R\u0017\u0010\u000b\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u00108\u001a\u0004\u0008:\u0010#\u00a8\u0006;"
    }
    d2 = {
        "Landroidx/compose/ui/draw/e0;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/ui/graphics/v1;",
        "Landroidx/compose/ui/unit/i;",
        "elevation",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "",
        "clip",
        "Landroidx/compose/ui/graphics/h2;",
        "ambientColor",
        "spotColor",
        "<init>",
        "(FLandroidx/compose/ui/graphics/j5;ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/j3;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "n",
        "()Lkotlin/jvm/functions/Function1;",
        "m",
        "()Landroidx/compose/ui/graphics/v1;",
        "node",
        "u",
        "(Landroidx/compose/ui/graphics/v1;)V",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "e",
        "()F",
        "f",
        "()Landroidx/compose/ui/graphics/j5;",
        "g",
        "()Z",
        "h",
        "()J",
        "j",
        "k",
        "(FLandroidx/compose/ui/graphics/j5;ZJJ)Landroidx/compose/ui/draw/e0;",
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
        "F",
        "r",
        "d",
        "Landroidx/compose/ui/graphics/j5;",
        "s",
        "Z",
        "q",
        "J",
        "p",
        "t",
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
.field public static final h:I


# instance fields
.field private final c:F

.field private final d:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Z

.field private final f:J

.field private final g:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(FLandroidx/compose/ui/graphics/j5;ZJJ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/ui/draw/e0;->c:F

    .line 4
    iput-object p2, p0, Landroidx/compose/ui/draw/e0;->d:Landroidx/compose/ui/graphics/j5;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/ui/draw/e0;->e:Z

    .line 6
    iput-wide p4, p0, Landroidx/compose/ui/draw/e0;->f:J

    .line 7
    iput-wide p6, p0, Landroidx/compose/ui/draw/e0;->g:J

    return-void
.end method

.method public synthetic constructor <init>(FLandroidx/compose/ui/graphics/j5;ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/compose/ui/draw/e0;-><init>(FLandroidx/compose/ui/graphics/j5;ZJJ)V

    return-void
.end method

.method public static l(Landroidx/compose/ui/draw/e0;FLandroidx/compose/ui/graphics/j5;ZJJILjava/lang/Object;)Landroidx/compose/ui/draw/e0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p9, p8, 0x1

    .line 3
    if-eqz p9, :cond_0

    .line 5
    iget p1, p0, Landroidx/compose/ui/draw/e0;->c:F

    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x2

    .line 9
    if-eqz p9, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/compose/ui/draw/e0;->d:Landroidx/compose/ui/graphics/j5;

    .line 13
    :cond_1
    and-int/lit8 p9, p8, 0x4

    .line 15
    if-eqz p9, :cond_2

    .line 17
    iget-boolean p3, p0, Landroidx/compose/ui/draw/e0;->e:Z

    .line 19
    :cond_2
    and-int/lit8 p9, p8, 0x8

    .line 21
    if-eqz p9, :cond_3

    .line 23
    iget-wide p4, p0, Landroidx/compose/ui/draw/e0;->f:J

    .line 25
    :cond_3
    and-int/lit8 p8, p8, 0x10

    .line 27
    if-eqz p8, :cond_4

    .line 29
    iget-wide p6, p0, Landroidx/compose/ui/draw/e0;->g:J

    .line 31
    :cond_4
    move-wide p8, p6

    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    move-wide p6, p4

    .line 36
    move-object p4, p2

    .line 37
    new-instance p2, Landroidx/compose/ui/draw/e0;

    .line 39
    move p5, p3

    .line 40
    move p3, p1

    .line 41
    invoke-direct/range {p2 .. p9}, Landroidx/compose/ui/draw/e0;-><init>(FLandroidx/compose/ui/graphics/j5;ZJJ)V

    .line 44
    return-object p2
.end method

.method private final n()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/draw/e0$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/draw/e0$a;-><init>(Landroidx/compose/ui/draw/e0;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/draw/e0;->m()Landroidx/compose/ui/graphics/v1;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Landroidx/compose/ui/platform/n2;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/platform/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "shadow"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, Landroidx/compose/ui/draw/e0;->c:F

    .line 12
    const-string v2, "elevation"

    .line 14
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/g4;->a(FLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 17
    move-result-object v0

    .line 18
    const-string v1, "shape"

    .line 20
    iget-object v2, p0, Landroidx/compose/ui/draw/e0;->d:Landroidx/compose/ui/graphics/j5;

    .line 22
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 25
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 28
    move-result-object v0

    .line 29
    iget-boolean v1, p0, Landroidx/compose/ui/draw/e0;->e:Z

    .line 31
    const-string v2, "clip"

    .line 33
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/s1;->a(ZLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 36
    move-result-object v0

    .line 37
    iget-wide v1, p0, Landroidx/compose/ui/draw/e0;->f:J

    .line 39
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 42
    move-result-object v1

    .line 43
    const-string v2, "ambientColor"

    .line 45
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 48
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 51
    move-result-object p1

    .line 52
    iget-wide v0, p0, Landroidx/compose/ui/draw/e0;->g:J

    .line 54
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 57
    move-result-object v0

    .line 58
    const-string v1, "spotColor"

    .line 60
    invoke-virtual {p1, v1, v0}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 63
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/graphics/v1;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/draw/e0;->u(Landroidx/compose/ui/graphics/v1;)V

    .line 6
    return-void
.end method

.method public final e()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/e0;->c:F

    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7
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
    instance-of v1, p1, Landroidx/compose/ui/draw/e0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/ui/draw/e0;

    .line 13
    iget v1, p0, Landroidx/compose/ui/draw/e0;->c:F

    .line 15
    iget v3, p1, Landroidx/compose/ui/draw/e0;->c:F

    .line 17
    invoke-static {v1, v3}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/compose/ui/draw/e0;->d:Landroidx/compose/ui/graphics/j5;

    .line 26
    iget-object v3, p1, Landroidx/compose/ui/draw/e0;->d:Landroidx/compose/ui/graphics/j5;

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
    iget-boolean v1, p0, Landroidx/compose/ui/draw/e0;->e:Z

    .line 37
    iget-boolean v3, p1, Landroidx/compose/ui/draw/e0;->e:Z

    .line 39
    if-eq v1, v3, :cond_4

    .line 41
    return v2

    .line 42
    :cond_4
    iget-wide v3, p0, Landroidx/compose/ui/draw/e0;->f:J

    .line 44
    iget-wide v5, p1, Landroidx/compose/ui/draw/e0;->f:J

    .line 46
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 52
    return v2

    .line 53
    :cond_5
    iget-wide v3, p0, Landroidx/compose/ui/draw/e0;->g:J

    .line 55
    iget-wide v5, p1, Landroidx/compose/ui/draw/e0;->g:J

    .line 57
    invoke-static {v3, v4, v5, v6}, Lkotlin/ULong;->o(JJ)Z

    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_6

    .line 63
    return v2

    .line 64
    :cond_6
    return v0
.end method

.method public final f()Landroidx/compose/ui/graphics/j5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/e0;->d:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-object v0
.end method

.method public final g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/draw/e0;->e:Z

    .line 3
    return v0
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/draw/e0;->f:J

    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/e0;->c:F

    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/ui/draw/e0;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-boolean v0, p0, Landroidx/compose/ui/draw/e0;->e:Z

    .line 20
    invoke-static {v0, v2, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 23
    move-result v0

    .line 24
    iget-wide v2, p0, Landroidx/compose/ui/draw/e0;->f:J

    .line 26
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/h2;->K(J)I

    .line 29
    move-result v2

    .line 30
    add-int/2addr v2, v0

    .line 31
    mul-int/2addr v2, v1

    .line 32
    iget-wide v0, p0, Landroidx/compose/ui/draw/e0;->g:J

    .line 34
    invoke-static {v0, v1}, Lkotlin/ULong;->u(J)I

    .line 37
    move-result v0

    .line 38
    add-int/2addr v0, v2

    .line 39
    return v0
.end method

.method public final j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/draw/e0;->g:J

    .line 3
    return-wide v0
.end method

.method public final k(FLandroidx/compose/ui/graphics/j5;ZJJ)Landroidx/compose/ui/draw/e0;
    .locals 8
    .param p2    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/draw/e0;

    .line 3
    move v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move-wide v4, p4

    .line 7
    move-wide v6, p6

    .line 8
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/draw/e0;-><init>(FLandroidx/compose/ui/graphics/j5;ZJJ)V

    .line 11
    return-object v0
.end method

.method public m()Landroidx/compose/ui/graphics/v1;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/v1;

    .line 3
    new-instance v1, Landroidx/compose/ui/draw/e0$a;

    .line 5
    invoke-direct {v1, p0}, Landroidx/compose/ui/draw/e0$a;-><init>(Landroidx/compose/ui/draw/e0;)V

    .line 8
    invoke-direct {v0, v1}, Landroidx/compose/ui/graphics/v1;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 11
    return-object v0
.end method

.method public final p()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/draw/e0;->f:J

    .line 3
    return-wide v0
.end method

.method public final q()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/draw/e0;->e:Z

    .line 3
    return v0
.end method

.method public final r()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/e0;->c:F

    .line 3
    return v0
.end method

.method public final s()Landroidx/compose/ui/graphics/j5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/e0;->d:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-object v0
.end method

.method public final t()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/draw/e0;->g:J

    .line 3
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "ShadowGraphicsLayerElement(elevation="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/compose/ui/draw/e0;->c:F

    .line 10
    const-string v2, ", shape="

    .line 12
    invoke-static {v1, v0, v2}, Landroidx/compose/foundation/j1;->a(FLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 15
    iget-object v1, p0, Landroidx/compose/ui/draw/e0;->d:Landroidx/compose/ui/graphics/j5;

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    const-string v1, ", clip="

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    iget-boolean v1, p0, Landroidx/compose/ui/draw/e0;->e:Z

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 30
    const-string v1, ", ambientColor="

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    iget-wide v1, p0, Landroidx/compose/ui/draw/e0;->f:J

    .line 37
    const-string v3, ", spotColor="

    .line 39
    invoke-static {v1, v2, v0, v3}, Landroidx/compose/animation/c1;->a(JLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 42
    iget-wide v1, p0, Landroidx/compose/ui/draw/e0;->g:J

    .line 44
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/h2;->L(J)Ljava/lang/String;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    const/16 v1, 0x29

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    move-result-object v0

    .line 60
    return-object v0
.end method

.method public u(Landroidx/compose/ui/graphics/v1;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/v1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/draw/e0$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/draw/e0$a;-><init>(Landroidx/compose/ui/draw/e0;)V

    .line 6
    invoke-virtual {p1, v0}, Landroidx/compose/ui/graphics/v1;->ic(Lkotlin/jvm/functions/Function1;)V

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/v1;->hc()V

    .line 12
    return-void
.end method
