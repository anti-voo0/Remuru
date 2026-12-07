.class public final Laa/k;
.super Ljava/lang/Object;
.source "KidDrivingEventEntity.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation build Landroidx/room/w;
    indices = {
        .subannotation Landroidx/room/m0;
            value = {
                "TripSessionId"
            }
        .end subannotation,
        .subannotation Landroidx/room/m0;
            value = {
                "CapturedLocationId"
            }
        .end subannotation
    }
    tableName = "DrivingEvent"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0015\n\u0002\u0010\u0008\n\u0002\u0008\u0015\u0008\u0087\u0008\u0018\u00002\u00020\u0001B[\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\nH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\nH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u0014J\u0010\u0010\u001f\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010\u0014J\u0010\u0010 \u001a\u00020\u000fH\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010!Jt\u0010\"\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000fH\u00c6\u0001\u00a2\u0006\u0004\u0008\"\u0010#J\u0010\u0010$\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u0008$\u0010\u0016J\u0010\u0010&\u001a\u00020%H\u00d6\u0001\u00a2\u0006\u0004\u0008&\u0010\'J\u001a\u0010)\u001a\u00020\u000f2\u0008\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008)\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010+\u001a\u0004\u0008,\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010-\u001a\u0004\u0008.\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010+\u001a\u0004\u0008/\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010-\u001a\u0004\u00080\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u00101\u001a\u0004\u00082\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u00103\u001a\u0004\u00084\u0010\u001cR\u0017\u0010\u000c\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u00103\u001a\u0004\u00085\u0010\u001cR\u0017\u0010\r\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010+\u001a\u0004\u00086\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010+\u001a\u0004\u00087\u0010\u0014R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001f\u00108\u001a\u0004\u00089\u0010!\u00a8\u0006:"
    }
    d2 = {
        "Laa/k;",
        "",
        "",
        "Id",
        "",
        "TripSessionId",
        "CapturedLocationId",
        "EventType",
        "",
        "SpeedMps",
        "",
        "Latitude",
        "Longitude",
        "LocationTimeMillis",
        "ReceivedAtMillis",
        "",
        "HasTransitSignal",
        "<init>",
        "(JLjava/lang/String;JLjava/lang/String;FDDJJZ)V",
        "a",
        "()J",
        "c",
        "()Ljava/lang/String;",
        "d",
        "e",
        "f",
        "()F",
        "g",
        "()D",
        "h",
        "i",
        "j",
        "b",
        "()Z",
        "k",
        "(JLjava/lang/String;JLjava/lang/String;FDDJJZ)Laa/k;",
        "toString",
        "",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "J",
        "p",
        "Ljava/lang/String;",
        "v",
        "m",
        "n",
        "F",
        "u",
        "D",
        "q",
        "s",
        "r",
        "t",
        "Z",
        "o",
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
.field public static final k:I


# instance fields
.field private final a:J
    .annotation build Landroidx/room/c1;
        autoGenerate = true
    .end annotation
.end field

.field private final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:J

.field private final d:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:F

.field private final f:D

.field private final g:D

.field private final h:J

.field private final i:J

.field private final j:Z
    .annotation build Landroidx/room/j;
        defaultValue = "0"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(JLjava/lang/String;JLjava/lang/String;FDDJJZ)V
    .locals 1
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "TripSessionId"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "EventType"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Laa/k;->a:J

    .line 3
    iput-object p3, p0, Laa/k;->b:Ljava/lang/String;

    .line 4
    iput-wide p4, p0, Laa/k;->c:J

    .line 5
    iput-object p6, p0, Laa/k;->d:Ljava/lang/String;

    .line 6
    iput p7, p0, Laa/k;->e:F

    .line 7
    iput-wide p8, p0, Laa/k;->f:D

    .line 8
    iput-wide p10, p0, Laa/k;->g:D

    .line 9
    iput-wide p12, p0, Laa/k;->h:J

    move-wide p1, p14

    .line 10
    iput-wide p1, p0, Laa/k;->i:J

    move/from16 p1, p16

    .line 11
    iput-boolean p1, p0, Laa/k;->j:Z

    return-void
.end method

.method public synthetic constructor <init>(JLjava/lang/String;JLjava/lang/String;FDDJJZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 20

    .prologue
    move/from16 v0, p17

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    const-wide/16 v1, 0x0

    move-wide v4, v1

    goto :goto_0

    :cond_0
    move-wide/from16 v4, p1

    :goto_0
    and-int/lit16 v0, v0, 0x200

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    move/from16 v19, v0

    :goto_1
    move-object/from16 v3, p0

    move-object/from16 v6, p3

    move-wide/from16 v7, p4

    move-object/from16 v9, p6

    move/from16 v10, p7

    move-wide/from16 v11, p8

    move-wide/from16 v13, p10

    move-wide/from16 v15, p12

    move-wide/from16 v17, p14

    goto :goto_2

    :cond_1
    move/from16 v19, p16

    goto :goto_1

    .line 12
    :goto_2
    invoke-direct/range {v3 .. v19}, Laa/k;-><init>(JLjava/lang/String;JLjava/lang/String;FDDJJZ)V

    return-void
.end method

.method public static synthetic l(Laa/k;JLjava/lang/String;JLjava/lang/String;FDDJJZILjava/lang/Object;)Laa/k;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p17

    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v0, Laa/k;->a:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide/from16 v2, p1

    .line 14
    :goto_0
    and-int/lit8 v4, v1, 0x2

    .line 16
    if-eqz v4, :cond_1

    .line 18
    iget-object v4, v0, Laa/k;->b:Ljava/lang/String;

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object/from16 v4, p3

    .line 23
    :goto_1
    and-int/lit8 v5, v1, 0x4

    .line 25
    if-eqz v5, :cond_2

    .line 27
    iget-wide v5, v0, Laa/k;->c:J

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide/from16 v5, p4

    .line 32
    :goto_2
    and-int/lit8 v7, v1, 0x8

    .line 34
    if-eqz v7, :cond_3

    .line 36
    iget-object v7, v0, Laa/k;->d:Ljava/lang/String;

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move-object/from16 v7, p6

    .line 41
    :goto_3
    and-int/lit8 v8, v1, 0x10

    .line 43
    if-eqz v8, :cond_4

    .line 45
    iget v8, v0, Laa/k;->e:F

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move/from16 v8, p7

    .line 50
    :goto_4
    and-int/lit8 v9, v1, 0x20

    .line 52
    if-eqz v9, :cond_5

    .line 54
    iget-wide v9, v0, Laa/k;->f:D

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move-wide/from16 v9, p8

    .line 59
    :goto_5
    and-int/lit8 v11, v1, 0x40

    .line 61
    if-eqz v11, :cond_6

    .line 63
    iget-wide v11, v0, Laa/k;->g:D

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move-wide/from16 v11, p10

    .line 68
    :goto_6
    and-int/lit16 v13, v1, 0x80

    .line 70
    if-eqz v13, :cond_7

    .line 72
    iget-wide v13, v0, Laa/k;->h:J

    .line 74
    goto :goto_7

    .line 75
    :cond_7
    move-wide/from16 v13, p12

    .line 77
    :goto_7
    and-int/lit16 v15, v1, 0x100

    .line 79
    if-eqz v15, :cond_8

    .line 81
    move-wide v15, v2

    .line 82
    iget-wide v2, v0, Laa/k;->i:J

    .line 84
    goto :goto_8

    .line 85
    :cond_8
    move-wide v15, v2

    .line 86
    move-wide/from16 v2, p14

    .line 88
    :goto_8
    and-int/lit16 v1, v1, 0x200

    .line 90
    if-eqz v1, :cond_9

    .line 92
    iget-boolean v1, v0, Laa/k;->j:Z

    .line 94
    move/from16 p17, v1

    .line 96
    :goto_9
    move-object/from16 p1, v0

    .line 98
    move-wide/from16 p15, v2

    .line 100
    move-object/from16 p4, v4

    .line 102
    move-wide/from16 p5, v5

    .line 104
    move-object/from16 p7, v7

    .line 106
    move/from16 p8, v8

    .line 108
    move-wide/from16 p9, v9

    .line 110
    move-wide/from16 p11, v11

    .line 112
    move-wide/from16 p13, v13

    .line 114
    move-wide/from16 p2, v15

    .line 116
    goto :goto_a

    .line 117
    :cond_9
    move/from16 p17, p16

    .line 119
    goto :goto_9

    .line 120
    :goto_a
    invoke-virtual/range {p1 .. p17}, Laa/k;->k(JLjava/lang/String;JLjava/lang/String;FDDJJZ)Laa/k;

    .line 123
    move-result-object v0

    .line 124
    return-object v0
.end method


# virtual methods
.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->a:J

    .line 3
    return-wide v0
.end method

.method public final b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Laa/k;->j:Z

    .line 3
    return v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/k;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->c:J

    .line 3
    return-wide v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/k;->d:Ljava/lang/String;

    .line 3
    return-object v0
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
    instance-of v1, p1, Laa/k;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Laa/k;

    .line 13
    iget-wide v3, p0, Laa/k;->a:J

    .line 15
    iget-wide v5, p1, Laa/k;->a:J

    .line 17
    cmp-long v1, v3, v5

    .line 19
    if-eqz v1, :cond_2

    .line 21
    return v2

    .line 22
    :cond_2
    iget-object v1, p0, Laa/k;->b:Ljava/lang/String;

    .line 24
    iget-object v3, p1, Laa/k;->b:Ljava/lang/String;

    .line 26
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_3

    .line 32
    return v2

    .line 33
    :cond_3
    iget-wide v3, p0, Laa/k;->c:J

    .line 35
    iget-wide v5, p1, Laa/k;->c:J

    .line 37
    cmp-long v1, v3, v5

    .line 39
    if-eqz v1, :cond_4

    .line 41
    return v2

    .line 42
    :cond_4
    iget-object v1, p0, Laa/k;->d:Ljava/lang/String;

    .line 44
    iget-object v3, p1, Laa/k;->d:Ljava/lang/String;

    .line 46
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 52
    return v2

    .line 53
    :cond_5
    iget v1, p0, Laa/k;->e:F

    .line 55
    iget v3, p1, Laa/k;->e:F

    .line 57
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_6

    .line 63
    return v2

    .line 64
    :cond_6
    iget-wide v3, p0, Laa/k;->f:D

    .line 66
    iget-wide v5, p1, Laa/k;->f:D

    .line 68
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_7

    .line 74
    return v2

    .line 75
    :cond_7
    iget-wide v3, p0, Laa/k;->g:D

    .line 77
    iget-wide v5, p1, Laa/k;->g:D

    .line 79
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_8

    .line 85
    return v2

    .line 86
    :cond_8
    iget-wide v3, p0, Laa/k;->h:J

    .line 88
    iget-wide v5, p1, Laa/k;->h:J

    .line 90
    cmp-long v1, v3, v5

    .line 92
    if-eqz v1, :cond_9

    .line 94
    return v2

    .line 95
    :cond_9
    iget-wide v3, p0, Laa/k;->i:J

    .line 97
    iget-wide v5, p1, Laa/k;->i:J

    .line 99
    cmp-long v1, v3, v5

    .line 101
    if-eqz v1, :cond_a

    .line 103
    return v2

    .line 104
    :cond_a
    iget-boolean v1, p0, Laa/k;->j:Z

    .line 106
    iget-boolean p1, p1, Laa/k;->j:Z

    .line 108
    if-eq v1, p1, :cond_b

    .line 110
    return v2

    .line 111
    :cond_b
    return v0
.end method

.method public final f()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/k;->e:F

    .line 3
    return v0
.end method

.method public final g()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->f:D

    .line 3
    return-wide v0
.end method

.method public final h()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->g:D

    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Laa/k;->b:Ljava/lang/String;

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Laa/k;->c:J

    .line 18
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 21
    move-result v0

    .line 22
    iget-object v2, p0, Laa/k;->d:Ljava/lang/String;

    .line 24
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 27
    move-result v0

    .line 28
    iget v2, p0, Laa/k;->e:F

    .line 30
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 33
    move-result v0

    .line 34
    iget-wide v2, p0, Laa/k;->f:D

    .line 36
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/graphics/colorspace/l0;->a(DII)I

    .line 39
    move-result v0

    .line 40
    iget-wide v2, p0, Laa/k;->g:D

    .line 42
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/graphics/colorspace/l0;->a(DII)I

    .line 45
    move-result v0

    .line 46
    iget-wide v2, p0, Laa/k;->h:J

    .line 48
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 51
    move-result v0

    .line 52
    iget-wide v2, p0, Laa/k;->i:J

    .line 54
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 57
    move-result v0

    .line 58
    iget-boolean v1, p0, Laa/k;->j:Z

    .line 60
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 63
    move-result v1

    .line 64
    add-int/2addr v1, v0

    .line 65
    return v1
.end method

.method public final i()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->h:J

    .line 3
    return-wide v0
.end method

.method public final j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->i:J

    .line 3
    return-wide v0
.end method

.method public final k(JLjava/lang/String;JLjava/lang/String;FDDJJZ)Laa/k;
    .locals 18
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "TripSessionId"

    .line 3
    move-object/from16 v4, p3

    .line 5
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v0, "EventType"

    .line 10
    move-object/from16 v7, p6

    .line 12
    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    new-instance v1, Laa/k;

    .line 17
    move-wide/from16 v2, p1

    .line 19
    move-wide/from16 v5, p4

    .line 21
    move/from16 v8, p7

    .line 23
    move-wide/from16 v9, p8

    .line 25
    move-wide/from16 v11, p10

    .line 27
    move-wide/from16 v13, p12

    .line 29
    move-wide/from16 v15, p14

    .line 31
    move/from16 v17, p16

    .line 33
    invoke-direct/range {v1 .. v17}, Laa/k;-><init>(JLjava/lang/String;JLjava/lang/String;FDDJJZ)V

    .line 36
    return-object v1
.end method

.method public final m()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->c:J

    .line 3
    return-wide v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/k;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final o()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Laa/k;->j:Z

    .line 3
    return v0
.end method

.method public final p()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->a:J

    .line 3
    return-wide v0
.end method

.method public final q()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->f:D

    .line 3
    return-wide v0
.end method

.method public final r()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->h:J

    .line 3
    return-wide v0
.end method

.method public final s()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->g:D

    .line 3
    return-wide v0
.end method

.method public final t()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/k;->i:J

    .line 3
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 18
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-wide v1, v0, Laa/k;->a:J

    .line 5
    iget-object v3, v0, Laa/k;->b:Ljava/lang/String;

    .line 7
    iget-wide v4, v0, Laa/k;->c:J

    .line 9
    iget-object v6, v0, Laa/k;->d:Ljava/lang/String;

    .line 11
    iget v7, v0, Laa/k;->e:F

    .line 13
    iget-wide v8, v0, Laa/k;->f:D

    .line 15
    iget-wide v10, v0, Laa/k;->g:D

    .line 17
    iget-wide v12, v0, Laa/k;->h:J

    .line 19
    iget-wide v14, v0, Laa/k;->i:J

    .line 21
    move-wide/from16 v16, v14

    .line 23
    iget-boolean v14, v0, Laa/k;->j:Z

    .line 25
    new-instance v15, Ljava/lang/StringBuilder;

    .line 27
    const-string v0, "KidDrivingEventEntity(Id="

    .line 29
    invoke-direct {v15, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    invoke-virtual {v15, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 35
    const-string v0, ", TripSessionId="

    .line 37
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    const-string v0, ", CapturedLocationId="

    .line 45
    const-string v1, ", EventType="

    .line 47
    invoke-static {v15, v0, v4, v5, v1}, Landroidx/media3/exoplayer/audio/t0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 50
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    const-string v0, ", SpeedMps="

    .line 55
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v15, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 61
    const-string v0, ", Latitude="

    .line 63
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {v15, v8, v9}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 69
    const-string v0, ", Longitude="

    .line 71
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v15, v10, v11}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 77
    const-string v0, ", LocationTimeMillis="

    .line 79
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    invoke-virtual {v15, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 85
    const-string v0, ", ReceivedAtMillis="

    .line 87
    const-string v1, ", HasTransitSignal="

    .line 89
    move-wide/from16 v2, v16

    .line 91
    invoke-static {v15, v0, v2, v3, v1}, Landroidx/media3/exoplayer/audio/t0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 94
    const-string v0, ")"

    .line 96
    invoke-static {v15, v14, v0}, Landroidx/appcompat/app/h;->a(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 99
    move-result-object v0

    .line 100
    return-object v0
.end method

.method public final u()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/k;->e:F

    .line 3
    return v0
.end method

.method public final v()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/k;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method
