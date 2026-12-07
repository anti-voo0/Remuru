.class public final Landroidx/compose/animation/e1;
.super Ljava/lang/Object;
.source "LookaheadAnimationVisualDebugConfig.kt"


# annotations
.annotation build Landroidx/compose/animation/s0;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0008\u0001\u0018\u00002\u00020\u0001B9\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001a\u0010\u000c\u001a\u00020\u00022\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u0018\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0019\u001a\u0004\u0008\u0014\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0019\u001a\u0004\u0008\u001b\u0010\u001aR\u0017\u0010\u0008\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u0015\u001a\u0004\u0008\u001c\u0010\u0017\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/animation/e1;",
        "",
        "",
        "isEnabled",
        "Landroidx/compose/ui/graphics/h2;",
        "overlayColor",
        "multipleMatchesColor",
        "unmatchedElementColor",
        "isShowKeyLabelEnabled",
        "<init>",
        "(ZJJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Z",
        "d",
        "()Z",
        "b",
        "J",
        "()J",
        "c",
        "e",
        "animation"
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
.field public static final f:I


# instance fields
.field private final a:Z

.field private final b:J

.field private final c:J

.field private final d:J

.field private final e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(ZJJJZ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Landroidx/compose/animation/e1;->a:Z

    .line 4
    iput-wide p2, p0, Landroidx/compose/animation/e1;->b:J

    .line 5
    iput-wide p4, p0, Landroidx/compose/animation/e1;->c:J

    .line 6
    iput-wide p6, p0, Landroidx/compose/animation/e1;->d:J

    .line 7
    iput-boolean p8, p0, Landroidx/compose/animation/e1;->e:Z

    return-void
.end method

.method public synthetic constructor <init>(ZJJJZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p10, p9, 0x1

    if-eqz p10, :cond_0

    const/4 p1, 0x1

    :cond_0
    and-int/lit8 p10, p9, 0x2

    if-eqz p10, :cond_1

    const-wide p2, 0x8034a853L

    .line 8
    invoke-static {p2, p3}, Landroidx/compose/ui/graphics/j2;->d(J)J

    move-result-wide p2

    :cond_1
    and-int/lit8 p10, p9, 0x4

    if-eqz p10, :cond_2

    const-wide p4, 0xffea4335L

    .line 9
    invoke-static {p4, p5}, Landroidx/compose/ui/graphics/j2;->d(J)J

    move-result-wide p4

    :cond_2
    and-int/lit8 p10, p9, 0x8

    if-eqz p10, :cond_3

    const-wide p6, 0xff9aa0a6L

    .line 10
    invoke-static {p6, p7}, Landroidx/compose/ui/graphics/j2;->d(J)J

    move-result-wide p6

    :cond_3
    and-int/lit8 p9, p9, 0x10

    if-eqz p9, :cond_4

    const/4 p8, 0x0

    :cond_4
    move p10, p8

    move-wide p8, p6

    move-wide p6, p4

    move-wide p4, p2

    move-object p2, p0

    move p3, p1

    .line 11
    invoke-direct/range {p2 .. p10}, Landroidx/compose/animation/e1;-><init>(ZJJJZ)V

    return-void
.end method

.method public synthetic constructor <init>(ZJJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p8}, Landroidx/compose/animation/e1;-><init>(ZJJJZ)V

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/e1;->c:J

    .line 3
    return-wide v0
.end method

.method public final b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/e1;->b:J

    .line 3
    return-wide v0
.end method

.method public final c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/e1;->d:J

    .line 3
    return-wide v0
.end method

.method public final d()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/animation/e1;->a:Z

    .line 3
    return v0
.end method

.method public final e()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/animation/e1;->e:Z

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
    instance-of v1, p1, Landroidx/compose/animation/e1;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-boolean v1, p0, Landroidx/compose/animation/e1;->a:Z

    .line 13
    check-cast p1, Landroidx/compose/animation/e1;

    .line 15
    iget-boolean v3, p1, Landroidx/compose/animation/e1;->a:Z

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget-wide v3, p0, Landroidx/compose/animation/e1;->b:J

    .line 22
    iget-wide v5, p1, Landroidx/compose/animation/e1;->b:J

    .line 24
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 30
    return v2

    .line 31
    :cond_3
    iget-wide v3, p0, Landroidx/compose/animation/e1;->c:J

    .line 33
    iget-wide v5, p1, Landroidx/compose/animation/e1;->c:J

    .line 35
    invoke-static {v3, v4, v5, v6}, Lkotlin/ULong;->o(JJ)Z

    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 41
    return v2

    .line 42
    :cond_4
    iget-wide v3, p0, Landroidx/compose/animation/e1;->d:J

    .line 44
    iget-wide v5, p1, Landroidx/compose/animation/e1;->d:J

    .line 46
    invoke-static {v3, v4, v5, v6}, Lkotlin/ULong;->o(JJ)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 52
    return v2

    .line 53
    :cond_5
    iget-boolean v1, p0, Landroidx/compose/animation/e1;->e:Z

    .line 55
    iget-boolean p1, p1, Landroidx/compose/animation/e1;->e:Z

    .line 57
    if-eq v1, p1, :cond_6

    .line 59
    return v2

    .line 60
    :cond_6
    return v0
.end method

.method public hashCode()I
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/animation/e1;->a:Z

    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Landroidx/compose/animation/e1;->b:J

    .line 12
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/h2;->K(J)I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-wide v3, p0, Landroidx/compose/animation/e1;->c:J

    .line 20
    invoke-static {v3, v4, v2, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 23
    move-result v0

    .line 24
    iget-wide v2, p0, Landroidx/compose/animation/e1;->d:J

    .line 26
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 29
    move-result v0

    .line 30
    iget-boolean v1, p0, Landroidx/compose/animation/e1;->e:Z

    .line 32
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 35
    move-result v1

    .line 36
    add-int/2addr v1, v0

    .line 37
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "LookaheadAnimationVisualDebugConfig(isEnabled="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-boolean v1, p0, Landroidx/compose/animation/e1;->a:Z

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", overlayColor="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-wide v1, p0, Landroidx/compose/animation/e1;->b:J

    .line 20
    const-string v3, ", multipleMatchesColor="

    .line 22
    invoke-static {v1, v2, v0, v3}, Landroidx/compose/animation/c1;->a(JLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 25
    iget-wide v1, p0, Landroidx/compose/animation/e1;->c:J

    .line 27
    const-string v3, ", unmatchedElementColor="

    .line 29
    invoke-static {v1, v2, v0, v3}, Landroidx/compose/animation/c1;->a(JLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 32
    iget-wide v1, p0, Landroidx/compose/animation/e1;->d:J

    .line 34
    const-string v3, ", isShowKeyLabelEnabled="

    .line 36
    invoke-static {v1, v2, v0, v3}, Landroidx/compose/animation/c1;->a(JLjava/lang/StringBuilder;Ljava/lang/String;)V

    .line 39
    iget-boolean v1, p0, Landroidx/compose/animation/e1;->e:Z

    .line 41
    const/16 v2, 0x29

    .line 43
    invoke-static {v0, v1, v2}, Landroidx/camera/core/impl/r3;->a(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method
