.class public final Laa/o;
.super Ljava/lang/Object;
.source "SnapshotDataEntity.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation build Landroidx/room/w;
    tableName = "SnapshotData"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0014\n\u0002\u0010\u000b\n\u0002\u0008\u000f\u0008\u0087\u0008\u0018\u00002\u00020\u0001BW\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000bH\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJd\u0010\u001b\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00022\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00022\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00022\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000bH\u00c6\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tH\u00d6\u0001\u00a2\u0006\u0004\u0008\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001e\u0010\u0010J\u001a\u0010!\u001a\u00020 2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010#\u001a\u0004\u0008$\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010#\u001a\u0004\u0008%\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010#\u001a\u0004\u0008&\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\'\u001a\u0004\u0008(\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010#\u001a\u0004\u0008)\u0010\u0010R\u001c\u0010\u0008\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\'\u001a\u0004\u0008*\u0010\u0014R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010+\u001a\u0004\u0008,\u0010\u0018R\u001a\u0010\u000c\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010-\u001a\u0004\u0008.\u0010\u001a\u00a8\u0006/"
    }
    d2 = {
        "Laa/o;",
        "",
        "",
        "id",
        "snapshotType",
        "timingType",
        "cameraType",
        "status",
        "failReason",
        "",
        "snapshotId",
        "",
        "triggerAt",
        "<init>",
        "(IIILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;J)V",
        "a",
        "()I",
        "b",
        "c",
        "d",
        "()Ljava/lang/Integer;",
        "e",
        "f",
        "g",
        "()Ljava/lang/String;",
        "h",
        "()J",
        "i",
        "(IIILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;J)Laa/o;",
        "toString",
        "hashCode",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "I",
        "m",
        "o",
        "q",
        "Ljava/lang/Integer;",
        "k",
        "p",
        "l",
        "Ljava/lang/String;",
        "n",
        "J",
        "r",
        "AirDroid_Kids_1.8.7.0_intlRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final i:I


# instance fields
.field private final a:I
    .annotation build Landroidx/room/c1;
        autoGenerate = true
    .end annotation
.end field

.field private final b:I
    .annotation build Landroidx/room/j;
        name = "SnapshotType"
    .end annotation
.end field

.field private final c:I
    .annotation build Landroidx/room/j;
        name = "TimingType"
    .end annotation
.end field

.field private final d:Ljava/lang/Integer;
    .annotation build Landroidx/room/j;
        name = "CameraType"
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final e:I
    .annotation build Landroidx/room/j;
        name = "Status"
    .end annotation
.end field

.field private final f:Ljava/lang/Integer;
    .annotation build Landroidx/room/j;
        name = "FailReason"
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:Ljava/lang/String;
    .annotation build Landroidx/room/j;
        name = "SnapshotId"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:J
    .annotation build Landroidx/room/j;
        name = "TriggerAt"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(IIILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;J)V
    .locals 1
    .param p4    # Ljava/lang/Integer;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Integer;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "snapshotId"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Laa/o;->a:I

    .line 3
    iput p2, p0, Laa/o;->b:I

    .line 4
    iput p3, p0, Laa/o;->c:I

    .line 5
    iput-object p4, p0, Laa/o;->d:Ljava/lang/Integer;

    .line 6
    iput p5, p0, Laa/o;->e:I

    .line 7
    iput-object p6, p0, Laa/o;->f:Ljava/lang/Integer;

    .line 8
    iput-object p7, p0, Laa/o;->g:Ljava/lang/String;

    .line 9
    iput-wide p8, p0, Laa/o;->h:J

    return-void
.end method

.method public synthetic constructor <init>(IIILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p11, p10, 0x1

    if-eqz p11, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p11, p10, 0x8

    const/4 v0, 0x0

    if-eqz p11, :cond_1

    move-object p4, v0

    :cond_1
    and-int/lit8 p11, p10, 0x10

    if-eqz p11, :cond_2

    .line 10
    sget-object p5, Laa/r;->Init:Laa/r;

    invoke-virtual {p5}, Laa/r;->c()I

    move-result p5

    :cond_2
    and-int/lit8 p11, p10, 0x20

    if-eqz p11, :cond_3

    move-object p6, v0

    :cond_3
    and-int/lit8 p11, p10, 0x40

    if-eqz p11, :cond_4

    .line 11
    const-string p7, ""

    :cond_4
    and-int/lit16 p10, p10, 0x80

    if-eqz p10, :cond_5

    .line 12
    sget-object p8, Lcom/sand/airdroidkid/common/base/i5;->d:Lcom/sand/airdroidkid/common/base/i5$a;

    invoke-virtual {p8}, Lcom/sand/airdroidkid/common/base/i5$a;->e()J

    move-result-wide p8

    :cond_5
    move-wide p10, p8

    move-object p8, p6

    move-object p9, p7

    move-object p6, p4

    move p7, p5

    move p4, p2

    move p5, p3

    move-object p2, p0

    move p3, p1

    .line 13
    invoke-direct/range {p2 .. p11}, Laa/o;-><init>(IIILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;J)V

    return-void
.end method

.method public static synthetic j(Laa/o;IIILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;JILjava/lang/Object;)Laa/o;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p11, p10, 0x1

    .line 3
    if-eqz p11, :cond_0

    .line 5
    iget p1, p0, Laa/o;->a:I

    .line 7
    :cond_0
    and-int/lit8 p11, p10, 0x2

    .line 9
    if-eqz p11, :cond_1

    .line 11
    iget p2, p0, Laa/o;->b:I

    .line 13
    :cond_1
    and-int/lit8 p11, p10, 0x4

    .line 15
    if-eqz p11, :cond_2

    .line 17
    iget p3, p0, Laa/o;->c:I

    .line 19
    :cond_2
    and-int/lit8 p11, p10, 0x8

    .line 21
    if-eqz p11, :cond_3

    .line 23
    iget-object p4, p0, Laa/o;->d:Ljava/lang/Integer;

    .line 25
    :cond_3
    and-int/lit8 p11, p10, 0x10

    .line 27
    if-eqz p11, :cond_4

    .line 29
    iget p5, p0, Laa/o;->e:I

    .line 31
    :cond_4
    and-int/lit8 p11, p10, 0x20

    .line 33
    if-eqz p11, :cond_5

    .line 35
    iget-object p6, p0, Laa/o;->f:Ljava/lang/Integer;

    .line 37
    :cond_5
    and-int/lit8 p11, p10, 0x40

    .line 39
    if-eqz p11, :cond_6

    .line 41
    iget-object p7, p0, Laa/o;->g:Ljava/lang/String;

    .line 43
    :cond_6
    and-int/lit16 p10, p10, 0x80

    .line 45
    if-eqz p10, :cond_7

    .line 47
    iget-wide p8, p0, Laa/o;->h:J

    .line 49
    :cond_7
    move-wide p10, p8

    .line 50
    move-object p8, p6

    .line 51
    move-object p9, p7

    .line 52
    move-object p6, p4

    .line 53
    move p7, p5

    .line 54
    move p4, p2

    .line 55
    move p5, p3

    .line 56
    move-object p2, p0

    .line 57
    move p3, p1

    .line 58
    invoke-virtual/range {p2 .. p11}, Laa/o;->i(IIILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;J)Laa/o;

    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method


# virtual methods
.method public final a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/o;->a:I

    .line 3
    return v0
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/o;->b:I

    .line 3
    return v0
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/o;->c:I

    .line 3
    return v0
.end method

.method public final d()Ljava/lang/Integer;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/o;->d:Ljava/lang/Integer;

    .line 3
    return-object v0
.end method

.method public final e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/o;->e:I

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
    instance-of v1, p1, Laa/o;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Laa/o;

    .line 13
    iget v1, p0, Laa/o;->a:I

    .line 15
    iget v3, p1, Laa/o;->a:I

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget v1, p0, Laa/o;->b:I

    .line 22
    iget v3, p1, Laa/o;->b:I

    .line 24
    if-eq v1, v3, :cond_3

    .line 26
    return v2

    .line 27
    :cond_3
    iget v1, p0, Laa/o;->c:I

    .line 29
    iget v3, p1, Laa/o;->c:I

    .line 31
    if-eq v1, v3, :cond_4

    .line 33
    return v2

    .line 34
    :cond_4
    iget-object v1, p0, Laa/o;->d:Ljava/lang/Integer;

    .line 36
    iget-object v3, p1, Laa/o;->d:Ljava/lang/Integer;

    .line 38
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_5

    .line 44
    return v2

    .line 45
    :cond_5
    iget v1, p0, Laa/o;->e:I

    .line 47
    iget v3, p1, Laa/o;->e:I

    .line 49
    if-eq v1, v3, :cond_6

    .line 51
    return v2

    .line 52
    :cond_6
    iget-object v1, p0, Laa/o;->f:Ljava/lang/Integer;

    .line 54
    iget-object v3, p1, Laa/o;->f:Ljava/lang/Integer;

    .line 56
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_7

    .line 62
    return v2

    .line 63
    :cond_7
    iget-object v1, p0, Laa/o;->g:Ljava/lang/String;

    .line 65
    iget-object v3, p1, Laa/o;->g:Ljava/lang/String;

    .line 67
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_8

    .line 73
    return v2

    .line 74
    :cond_8
    iget-wide v3, p0, Laa/o;->h:J

    .line 76
    iget-wide v5, p1, Laa/o;->h:J

    .line 78
    cmp-long p1, v3, v5

    .line 80
    if-eqz p1, :cond_9

    .line 82
    return v2

    .line 83
    :cond_9
    return v0
.end method

.method public final f()Ljava/lang/Integer;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/o;->f:Ljava/lang/Integer;

    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/o;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/o;->h:J

    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Laa/o;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Laa/o;->b:I

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 15
    move-result v0

    .line 16
    iget v2, p0, Laa/o;->c:I

    .line 18
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 21
    move-result v0

    .line 22
    iget-object v2, p0, Laa/o;->d:Ljava/lang/Integer;

    .line 24
    const/4 v3, 0x0

    .line 25
    if-nez v2, :cond_0

    .line 27
    move v2, v3

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 32
    move-result v2

    .line 33
    :goto_0
    add-int/2addr v0, v2

    .line 34
    mul-int/2addr v0, v1

    .line 35
    iget v2, p0, Laa/o;->e:I

    .line 37
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 40
    move-result v0

    .line 41
    iget-object v2, p0, Laa/o;->f:Ljava/lang/Integer;

    .line 43
    if-nez v2, :cond_1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 49
    move-result v3

    .line 50
    :goto_1
    add-int/2addr v0, v3

    .line 51
    mul-int/2addr v0, v1

    .line 52
    iget-object v2, p0, Laa/o;->g:Ljava/lang/String;

    .line 54
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 57
    move-result v0

    .line 58
    iget-wide v1, p0, Laa/o;->h:J

    .line 60
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 63
    move-result v1

    .line 64
    add-int/2addr v1, v0

    .line 65
    return v1
.end method

.method public final i(IIILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;J)Laa/o;
    .locals 11
    .param p4    # Ljava/lang/Integer;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Integer;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "snapshotId"

    .line 3
    move-object/from16 v8, p7

    .line 5
    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance v1, Laa/o;

    .line 10
    move v2, p1

    .line 11
    move v3, p2

    .line 12
    move v4, p3

    .line 13
    move-object v5, p4

    .line 14
    move/from16 v6, p5

    .line 16
    move-object/from16 v7, p6

    .line 18
    move-wide/from16 v9, p8

    .line 20
    invoke-direct/range {v1 .. v10}, Laa/o;-><init>(IIILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;J)V

    .line 23
    return-object v1
.end method

.method public final k()Ljava/lang/Integer;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/o;->d:Ljava/lang/Integer;

    .line 3
    return-object v0
.end method

.method public final l()Ljava/lang/Integer;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/o;->f:Ljava/lang/Integer;

    .line 3
    return-object v0
.end method

.method public final m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/o;->a:I

    .line 3
    return v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/o;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final o()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/o;->b:I

    .line 3
    return v0
.end method

.method public final p()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/o;->e:I

    .line 3
    return v0
.end method

.method public final q()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/o;->c:I

    .line 3
    return v0
.end method

.method public final r()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/o;->h:J

    .line 3
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 12
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Laa/o;->a:I

    .line 3
    iget v1, p0, Laa/o;->b:I

    .line 5
    iget v2, p0, Laa/o;->c:I

    .line 7
    iget-object v3, p0, Laa/o;->d:Ljava/lang/Integer;

    .line 9
    iget v4, p0, Laa/o;->e:I

    .line 11
    iget-object v5, p0, Laa/o;->f:Ljava/lang/Integer;

    .line 13
    iget-object v6, p0, Laa/o;->g:Ljava/lang/String;

    .line 15
    iget-wide v7, p0, Laa/o;->h:J

    .line 17
    const-string v9, "SnapshotDataEntity(id="

    .line 19
    const-string v10, ", snapshotType="

    .line 21
    const-string v11, ", timingType="

    .line 23
    invoke-static {v9, v0, v10, v1, v11}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    const-string v1, ", cameraType="

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    const-string v1, ", status="

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    const-string v1, ", failReason="

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    const-string v1, ", snapshotId="

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    const-string v1, ", triggerAt="

    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 70
    const-string v1, ")"

    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    move-result-object v0

    .line 79
    return-object v0
.end method
