.class public final Landroidx/compose/ui/input/pointer/i0;
.super Ljava/lang/Object;
.source "InternalPointerInput.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0017\u0008\u0081\u0008\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t\u0012\u000e\u0008\u0002\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u000bH\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010!J\u0010\u0010\"\u001a\u00020\rH\u00c6\u0003\u00a2\u0006\u0004\u0008\"\u0010#J\u0010\u0010$\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008$\u0010\u001fJ\u0016\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010H\u00c6\u0003\u00a2\u0006\u0004\u0008%\u0010&J\u0010\u0010\'\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\'\u0010\u001aJ\u0010\u0010(\u001a\u00020\u000bH\u00c6\u0003\u00a2\u0006\u0004\u0008(\u0010!J\u0010\u0010)\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008)\u0010\u001aJ\u0010\u0010*\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008*\u0010\u001aJ\u0098\u0001\u0010+\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00062\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t2\u000e\u0008\u0002\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00102\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0006H\u00c6\u0001\u00a2\u0006\u0004\u0008+\u0010,J\u0010\u0010.\u001a\u00020-H\u00d6\u0001\u00a2\u0006\u0004\u0008.\u0010/J\u0010\u00101\u001a\u000200H\u00d6\u0001\u00a2\u0006\u0004\u00081\u0010#J\u001a\u00103\u001a\u00020\t2\u0008\u00102\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u00083\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u00105\u001a\u0004\u00086\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u00105\u001a\u0004\u00087\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u00105\u001a\u0004\u00088\u0010\u001aR\u0017\u0010\u0008\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u00105\u001a\u0004\u00089\u0010\u001aR\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010:\u001a\u0004\u0008;\u0010\u001fR\u0017\u0010\u000c\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010<\u001a\u0004\u0008=\u0010!R\u0017\u0010\u000e\u001a\u00020\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010>\u001a\u0004\u0008?\u0010#R\u0017\u0010\u000f\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010:\u001a\u0004\u0008@\u0010\u001fR\u001d\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010A\u001a\u0004\u0008B\u0010&R\u0017\u0010\u0013\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u00105\u001a\u0004\u0008C\u0010\u001aR\u0017\u0010\u0014\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010<\u001a\u0004\u0008D\u0010!R\u0017\u0010\u0015\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u00105\u001a\u0004\u0008E\u0010\u001aR\u0017\u0010\u0016\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u00105\u001a\u0004\u0008F\u0010\u001a\u00a8\u0006G"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/i0;",
        "",
        "Landroidx/compose/ui/input/pointer/e0;",
        "id",
        "",
        "uptime",
        "Lo0/g;",
        "positionOnScreen",
        "position",
        "",
        "down",
        "",
        "pressure",
        "Landroidx/compose/ui/input/pointer/t0;",
        "type",
        "activeHover",
        "",
        "Landroidx/compose/ui/input/pointer/e;",
        "historical",
        "scrollDelta",
        "scaleGestureFactor",
        "panGestureOffset",
        "originalEventPosition",
        "<init>",
        "(JJJJZFIZLjava/util/List;JFJJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "a",
        "()J",
        "f",
        "g",
        "h",
        "i",
        "()Z",
        "j",
        "()F",
        "k",
        "()I",
        "l",
        "m",
        "()Ljava/util/List;",
        "b",
        "c",
        "d",
        "e",
        "n",
        "(JJJJZFIZLjava/util/List;JFJJ)Landroidx/compose/ui/input/pointer/i0;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "J",
        "s",
        "B",
        "w",
        "v",
        "Z",
        "q",
        "F",
        "x",
        "I",
        "A",
        "p",
        "Ljava/util/List;",
        "r",
        "z",
        "y",
        "u",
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
.field public static final n:I = 0x8


# instance fields
.field private final a:J

.field private final b:J

.field private final c:J

.field private final d:J

.field private final e:Z

.field private final f:F

.field private final g:I

.field private final h:Z

.field private final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:J

.field private final k:F

.field private final l:J

.field private final m:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(JJJJZFIZLjava/util/List;JFJJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJZFIZ",
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;JFJJ)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/ui/input/pointer/i0;->a:J

    .line 4
    iput-wide p3, p0, Landroidx/compose/ui/input/pointer/i0;->b:J

    .line 5
    iput-wide p5, p0, Landroidx/compose/ui/input/pointer/i0;->c:J

    .line 6
    iput-wide p7, p0, Landroidx/compose/ui/input/pointer/i0;->d:J

    .line 7
    iput-boolean p9, p0, Landroidx/compose/ui/input/pointer/i0;->e:Z

    .line 8
    iput p10, p0, Landroidx/compose/ui/input/pointer/i0;->f:F

    .line 9
    iput p11, p0, Landroidx/compose/ui/input/pointer/i0;->g:I

    .line 10
    iput-boolean p12, p0, Landroidx/compose/ui/input/pointer/i0;->h:Z

    .line 11
    iput-object p13, p0, Landroidx/compose/ui/input/pointer/i0;->i:Ljava/util/List;

    .line 12
    iput-wide p14, p0, Landroidx/compose/ui/input/pointer/i0;->j:J

    move/from16 p1, p16

    .line 13
    iput p1, p0, Landroidx/compose/ui/input/pointer/i0;->k:F

    move-wide/from16 p1, p17

    .line 14
    iput-wide p1, p0, Landroidx/compose/ui/input/pointer/i0;->l:J

    move-wide/from16 p1, p19

    .line 15
    iput-wide p1, p0, Landroidx/compose/ui/input/pointer/i0;->m:J

    return-void
.end method

.method public constructor <init>(JJJJZFIZLjava/util/List;JFJJILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 23

    .prologue
    move/from16 v0, p21

    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    move v14, v1

    goto :goto_0

    :cond_0
    move/from16 v14, p12

    :goto_0
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_1

    .line 16
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    move-object v15, v1

    goto :goto_1

    :cond_1
    move-object/from16 v15, p13

    :goto_1
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_2

    .line 17
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v1

    move-wide/from16 v16, v1

    goto :goto_2

    :cond_2
    move-wide/from16 v16, p14

    :goto_2
    and-int/lit16 v0, v0, 0x1000

    if-eqz v0, :cond_3

    .line 19
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v0

    move-wide/from16 v21, v0

    :goto_3
    move-object/from16 v2, p0

    move-wide/from16 v3, p1

    move-wide/from16 v5, p3

    move-wide/from16 v7, p5

    move-wide/from16 v9, p7

    move/from16 v11, p9

    move/from16 v12, p10

    move/from16 v13, p11

    move/from16 v18, p16

    move-wide/from16 v19, p17

    goto :goto_4

    :cond_3
    move-wide/from16 v21, p19

    goto :goto_3

    .line 21
    :goto_4
    invoke-direct/range {v2 .. v22}, Landroidx/compose/ui/input/pointer/i0;-><init>(JJJJZFIZLjava/util/List;JFJJ)V

    return-void
.end method

.method public synthetic constructor <init>(JJJJZFIZLjava/util/List;JFJJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p20}, Landroidx/compose/ui/input/pointer/i0;-><init>(JJJJZFIZLjava/util/List;JFJJ)V

    return-void
.end method

.method public static o(Landroidx/compose/ui/input/pointer/i0;JJJJZFIZLjava/util/List;JFJJILjava/lang/Object;)Landroidx/compose/ui/input/pointer/i0;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p21

    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v0, Landroidx/compose/ui/input/pointer/i0;->a:J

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
    iget-wide v4, v0, Landroidx/compose/ui/input/pointer/i0;->b:J

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v4, p3

    .line 23
    :goto_1
    and-int/lit8 v6, v1, 0x4

    .line 25
    if-eqz v6, :cond_2

    .line 27
    iget-wide v6, v0, Landroidx/compose/ui/input/pointer/i0;->c:J

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide/from16 v6, p5

    .line 32
    :goto_2
    and-int/lit8 v8, v1, 0x8

    .line 34
    if-eqz v8, :cond_3

    .line 36
    iget-wide v8, v0, Landroidx/compose/ui/input/pointer/i0;->d:J

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move-wide/from16 v8, p7

    .line 41
    :goto_3
    and-int/lit8 v10, v1, 0x10

    .line 43
    if-eqz v10, :cond_4

    .line 45
    iget-boolean v10, v0, Landroidx/compose/ui/input/pointer/i0;->e:Z

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move/from16 v10, p9

    .line 50
    :goto_4
    and-int/lit8 v11, v1, 0x20

    .line 52
    if-eqz v11, :cond_5

    .line 54
    iget v11, v0, Landroidx/compose/ui/input/pointer/i0;->f:F

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move/from16 v11, p10

    .line 59
    :goto_5
    and-int/lit8 v12, v1, 0x40

    .line 61
    if-eqz v12, :cond_6

    .line 63
    iget v12, v0, Landroidx/compose/ui/input/pointer/i0;->g:I

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move/from16 v12, p11

    .line 68
    :goto_6
    and-int/lit16 v13, v1, 0x80

    .line 70
    if-eqz v13, :cond_7

    .line 72
    iget-boolean v13, v0, Landroidx/compose/ui/input/pointer/i0;->h:Z

    .line 74
    goto :goto_7

    .line 75
    :cond_7
    move/from16 v13, p12

    .line 77
    :goto_7
    and-int/lit16 v14, v1, 0x100

    .line 79
    if-eqz v14, :cond_8

    .line 81
    iget-object v14, v0, Landroidx/compose/ui/input/pointer/i0;->i:Ljava/util/List;

    .line 83
    goto :goto_8

    .line 84
    :cond_8
    move-object/from16 v14, p13

    .line 86
    :goto_8
    and-int/lit16 v15, v1, 0x200

    .line 88
    move-wide/from16 p1, v2

    .line 90
    if-eqz v15, :cond_9

    .line 92
    iget-wide v2, v0, Landroidx/compose/ui/input/pointer/i0;->j:J

    .line 94
    goto :goto_9

    .line 95
    :cond_9
    move-wide/from16 v2, p14

    .line 97
    :goto_9
    and-int/lit16 v15, v1, 0x400

    .line 99
    if-eqz v15, :cond_a

    .line 101
    iget v15, v0, Landroidx/compose/ui/input/pointer/i0;->k:F

    .line 103
    goto :goto_a

    .line 104
    :cond_a
    move/from16 v15, p16

    .line 106
    :goto_a
    move-wide/from16 p14, v2

    .line 108
    and-int/lit16 v2, v1, 0x800

    .line 110
    if-eqz v2, :cond_b

    .line 112
    iget-wide v2, v0, Landroidx/compose/ui/input/pointer/i0;->l:J

    .line 114
    goto :goto_b

    .line 115
    :cond_b
    move-wide/from16 v2, p17

    .line 117
    :goto_b
    and-int/lit16 v1, v1, 0x1000

    .line 119
    move-wide/from16 p17, v2

    .line 121
    if-eqz v1, :cond_c

    .line 123
    iget-wide v1, v0, Landroidx/compose/ui/input/pointer/i0;->m:J

    .line 125
    goto :goto_c

    .line 126
    :cond_c
    move-wide/from16 v1, p19

    .line 128
    :goto_c
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    new-instance v0, Landroidx/compose/ui/input/pointer/i0;

    .line 133
    move-object/from16 p0, v0

    .line 135
    move-wide/from16 p19, v1

    .line 137
    move-wide/from16 p3, v4

    .line 139
    move-wide/from16 p5, v6

    .line 141
    move-wide/from16 p7, v8

    .line 143
    move/from16 p9, v10

    .line 145
    move/from16 p10, v11

    .line 147
    move/from16 p11, v12

    .line 149
    move/from16 p12, v13

    .line 151
    move-object/from16 p13, v14

    .line 153
    move/from16 p16, v15

    .line 155
    invoke-direct/range {p0 .. p20}, Landroidx/compose/ui/input/pointer/i0;-><init>(JJJJZFIZLjava/util/List;JFJJ)V

    .line 158
    move-object/from16 v0, p0

    .line 160
    return-object v0
.end method


# virtual methods
.method public final A()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/input/pointer/i0;->g:I

    .line 3
    return v0
.end method

.method public final B()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->b:J

    .line 3
    return-wide v0
.end method

.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->a:J

    .line 3
    return-wide v0
.end method

.method public final b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->j:J

    .line 3
    return-wide v0
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/input/pointer/i0;->k:F

    .line 3
    return v0
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->l:J

    .line 3
    return-wide v0
.end method

.method public final e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->m:J

    .line 3
    return-wide v0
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
    instance-of v1, p1, Landroidx/compose/ui/input/pointer/i0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/ui/input/pointer/i0;

    .line 13
    iget-wide v3, p0, Landroidx/compose/ui/input/pointer/i0;->a:J

    .line 15
    iget-wide v5, p1, Landroidx/compose/ui/input/pointer/i0;->a:J

    .line 17
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/ui/input/pointer/e0;->d(JJ)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-wide v3, p0, Landroidx/compose/ui/input/pointer/i0;->b:J

    .line 26
    iget-wide v5, p1, Landroidx/compose/ui/input/pointer/i0;->b:J

    .line 28
    cmp-long v1, v3, v5

    .line 30
    if-eqz v1, :cond_3

    .line 32
    return v2

    .line 33
    :cond_3
    iget-wide v3, p0, Landroidx/compose/ui/input/pointer/i0;->c:J

    .line 35
    iget-wide v5, p1, Landroidx/compose/ui/input/pointer/i0;->c:J

    .line 37
    invoke-static {v3, v4, v5, v6}, Lo0/g;->l(JJ)Z

    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_4

    .line 43
    return v2

    .line 44
    :cond_4
    iget-wide v3, p0, Landroidx/compose/ui/input/pointer/i0;->d:J

    .line 46
    iget-wide v5, p1, Landroidx/compose/ui/input/pointer/i0;->d:J

    .line 48
    invoke-static {v3, v4, v5, v6}, Lo0/g;->l(JJ)Z

    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_5

    .line 54
    return v2

    .line 55
    :cond_5
    iget-boolean v1, p0, Landroidx/compose/ui/input/pointer/i0;->e:Z

    .line 57
    iget-boolean v3, p1, Landroidx/compose/ui/input/pointer/i0;->e:Z

    .line 59
    if-eq v1, v3, :cond_6

    .line 61
    return v2

    .line 62
    :cond_6
    iget v1, p0, Landroidx/compose/ui/input/pointer/i0;->f:F

    .line 64
    iget v3, p1, Landroidx/compose/ui/input/pointer/i0;->f:F

    .line 66
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_7

    .line 72
    return v2

    .line 73
    :cond_7
    iget v1, p0, Landroidx/compose/ui/input/pointer/i0;->g:I

    .line 75
    iget v3, p1, Landroidx/compose/ui/input/pointer/i0;->g:I

    .line 77
    if-ne v1, v3, :cond_e

    .line 79
    iget-boolean v1, p0, Landroidx/compose/ui/input/pointer/i0;->h:Z

    .line 81
    iget-boolean v3, p1, Landroidx/compose/ui/input/pointer/i0;->h:Z

    .line 83
    if-eq v1, v3, :cond_8

    .line 85
    return v2

    .line 86
    :cond_8
    iget-object v1, p0, Landroidx/compose/ui/input/pointer/i0;->i:Ljava/util/List;

    .line 88
    iget-object v3, p1, Landroidx/compose/ui/input/pointer/i0;->i:Ljava/util/List;

    .line 90
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_9

    .line 96
    return v2

    .line 97
    :cond_9
    iget-wide v3, p0, Landroidx/compose/ui/input/pointer/i0;->j:J

    .line 99
    iget-wide v5, p1, Landroidx/compose/ui/input/pointer/i0;->j:J

    .line 101
    invoke-static {v3, v4, v5, v6}, Lo0/g;->l(JJ)Z

    .line 104
    move-result v1

    .line 105
    if-nez v1, :cond_a

    .line 107
    return v2

    .line 108
    :cond_a
    iget v1, p0, Landroidx/compose/ui/input/pointer/i0;->k:F

    .line 110
    iget v3, p1, Landroidx/compose/ui/input/pointer/i0;->k:F

    .line 112
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_b

    .line 118
    return v2

    .line 119
    :cond_b
    iget-wide v3, p0, Landroidx/compose/ui/input/pointer/i0;->l:J

    .line 121
    iget-wide v5, p1, Landroidx/compose/ui/input/pointer/i0;->l:J

    .line 123
    invoke-static {v3, v4, v5, v6}, Lo0/g;->l(JJ)Z

    .line 126
    move-result v1

    .line 127
    if-nez v1, :cond_c

    .line 129
    return v2

    .line 130
    :cond_c
    iget-wide v3, p0, Landroidx/compose/ui/input/pointer/i0;->m:J

    .line 132
    iget-wide v5, p1, Landroidx/compose/ui/input/pointer/i0;->m:J

    .line 134
    invoke-static {v3, v4, v5, v6}, Lo0/g;->l(JJ)Z

    .line 137
    move-result p1

    .line 138
    if-nez p1, :cond_d

    .line 140
    return v2

    .line 141
    :cond_d
    return v0

    .line 142
    :cond_e
    return v2
.end method

.method public final f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->b:J

    .line 3
    return-wide v0
.end method

.method public final g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->c:J

    .line 3
    return-wide v0
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->d:J

    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Landroidx/compose/ui/input/pointer/i0;->b:J

    .line 12
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Landroidx/compose/ui/input/pointer/i0;->c:J

    .line 18
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 21
    move-result v0

    .line 22
    iget-wide v2, p0, Landroidx/compose/ui/input/pointer/i0;->d:J

    .line 24
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 27
    move-result v0

    .line 28
    iget-boolean v2, p0, Landroidx/compose/ui/input/pointer/i0;->e:Z

    .line 30
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 33
    move-result v0

    .line 34
    iget v2, p0, Landroidx/compose/ui/input/pointer/i0;->f:F

    .line 36
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 39
    move-result v0

    .line 40
    iget v2, p0, Landroidx/compose/ui/input/pointer/i0;->g:I

    .line 42
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 45
    move-result v0

    .line 46
    iget-boolean v2, p0, Landroidx/compose/ui/input/pointer/i0;->h:Z

    .line 48
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 51
    move-result v0

    .line 52
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/i0;->i:Ljava/util/List;

    .line 54
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/layout/c5;->a(Ljava/util/List;II)I

    .line 57
    move-result v0

    .line 58
    iget-wide v2, p0, Landroidx/compose/ui/input/pointer/i0;->j:J

    .line 60
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 63
    move-result v0

    .line 64
    iget v2, p0, Landroidx/compose/ui/input/pointer/i0;->k:F

    .line 66
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 69
    move-result v0

    .line 70
    iget-wide v2, p0, Landroidx/compose/ui/input/pointer/i0;->l:J

    .line 72
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 75
    move-result v0

    .line 76
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/i0;->m:J

    .line 78
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 81
    move-result v1

    .line 82
    add-int/2addr v1, v0

    .line 83
    return v1
.end method

.method public final i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/i0;->e:Z

    .line 3
    return v0
.end method

.method public final j()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/input/pointer/i0;->f:F

    .line 3
    return v0
.end method

.method public final k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/input/pointer/i0;->g:I

    .line 3
    return v0
.end method

.method public final l()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/i0;->h:Z

    .line 3
    return v0
.end method

.method public final m()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/i0;->i:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final n(JJJJZFIZLjava/util/List;JFJJ)Landroidx/compose/ui/input/pointer/i0;
    .locals 21
    .param p13    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJZFIZ",
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;JFJJ)",
            "Landroidx/compose/ui/input/pointer/i0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/input/pointer/i0;

    .line 3
    move-wide/from16 v1, p1

    .line 5
    move-wide/from16 v3, p3

    .line 7
    move-wide/from16 v5, p5

    .line 9
    move-wide/from16 v7, p7

    .line 11
    move/from16 v9, p9

    .line 13
    move/from16 v10, p10

    .line 15
    move/from16 v11, p11

    .line 17
    move/from16 v12, p12

    .line 19
    move-object/from16 v13, p13

    .line 21
    move-wide/from16 v14, p14

    .line 23
    move/from16 v16, p16

    .line 25
    move-wide/from16 v17, p17

    .line 27
    move-wide/from16 v19, p19

    .line 29
    invoke-direct/range {v0 .. v20}, Landroidx/compose/ui/input/pointer/i0;-><init>(JJJJZFIZLjava/util/List;JFJJ)V

    .line 32
    return-object v0
.end method

.method public final p()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/i0;->h:Z

    .line 3
    return v0
.end method

.method public final q()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/i0;->e:Z

    .line 3
    return v0
.end method

.method public final r()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/i0;->i:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final s()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->a:J

    .line 3
    return-wide v0
.end method

.method public final t()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->m:J

    .line 3
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "PointerInputEventData(id="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/i0;->a:J

    .line 10
    invoke-static {v1, v2}, Landroidx/compose/ui/input/pointer/e0;->g(J)Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, ", uptime="

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/i0;->b:J

    .line 24
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, ", positionOnScreen="

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/i0;->c:J

    .line 34
    invoke-static {v1, v2}, Lo0/g;->z(J)Ljava/lang/String;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    const-string v1, ", position="

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/i0;->d:J

    .line 48
    invoke-static {v1, v2}, Lo0/g;->z(J)Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    const-string v1, ", down="

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    iget-boolean v1, p0, Landroidx/compose/ui/input/pointer/i0;->e:Z

    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 65
    const-string v1, ", pressure="

    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    iget v1, p0, Landroidx/compose/ui/input/pointer/i0;->f:F

    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 75
    const-string v1, ", type="

    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    iget v1, p0, Landroidx/compose/ui/input/pointer/i0;->g:I

    .line 82
    invoke-static {v1}, Landroidx/compose/ui/input/pointer/t0;->k(I)Ljava/lang/String;

    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 89
    const-string v1, ", activeHover="

    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    iget-boolean v1, p0, Landroidx/compose/ui/input/pointer/i0;->h:Z

    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 99
    const-string v1, ", historical="

    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    iget-object v1, p0, Landroidx/compose/ui/input/pointer/i0;->i:Ljava/util/List;

    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    const-string v1, ", scrollDelta="

    .line 111
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/i0;->j:J

    .line 116
    invoke-static {v1, v2}, Lo0/g;->z(J)Ljava/lang/String;

    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 123
    const-string v1, ", scaleGestureFactor="

    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    iget v1, p0, Landroidx/compose/ui/input/pointer/i0;->k:F

    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 133
    const-string v1, ", panGestureOffset="

    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/i0;->l:J

    .line 140
    invoke-static {v1, v2}, Lo0/g;->z(J)Ljava/lang/String;

    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    const-string v1, ", originalEventPosition="

    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/i0;->m:J

    .line 154
    invoke-static {v1, v2}, Lo0/g;->z(J)Ljava/lang/String;

    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 161
    const/16 v1, 0x29

    .line 163
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 166
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    move-result-object v0

    .line 170
    return-object v0
.end method

.method public final u()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->l:J

    .line 3
    return-wide v0
.end method

.method public final v()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->d:J

    .line 3
    return-wide v0
.end method

.method public final w()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->c:J

    .line 3
    return-wide v0
.end method

.method public final x()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/input/pointer/i0;->f:F

    .line 3
    return v0
.end method

.method public final y()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/input/pointer/i0;->k:F

    .line 3
    return v0
.end method

.method public final z()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/i0;->j:J

    .line 3
    return-wide v0
.end method
