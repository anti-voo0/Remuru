.class public final Laa/f;
.super Ljava/lang/Object;
.source "KidBrowserHistoryEntity.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation build Landroidx/room/w;
    tableName = "BrowserHistory"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u001b\n\u0002\u0010\u000b\n\u0002\u0008\u0011\u0008\u0087\u0008\u0018\u00002\u00020\u0001Bc\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\u000c\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u0015J\u0010\u0010\u001d\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u0015J\u0010\u0010\u001f\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010\u0013J~\u0010 \u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00042\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00042\u0008\u0008\u0002\u0010\r\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008 \u0010!J\u0010\u0010\"\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u0008\"\u0010\u0015J\u0010\u0010#\u001a\u00020\tH\u00d6\u0001\u00a2\u0006\u0004\u0008#\u0010\u001aJ\u001a\u0010&\u001a\u00020%2\u0008\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008&\u0010\'R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010(\u001a\u0004\u0008)\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010*\u001a\u0004\u0008+\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010*\u001a\u0004\u0008,\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010*\u001a\u0004\u0008-\u0010\u0015R\u001a\u0010\u0008\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010*\u001a\u0004\u0008.\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010/\u001a\u0004\u00080\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010*\u001a\u0004\u00081\u0010\u0015R\u001a\u0010\u000c\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010*\u001a\u0004\u00082\u0010\u0015R\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010*\u001a\u0004\u00083\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010*\u001a\u0004\u00084\u0010\u0015R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010(\u001a\u0004\u00085\u0010\u0013\u00a8\u00066"
    }
    d2 = {
        "Laa/f;",
        "",
        "",
        "id",
        "",
        "url",
        "iconUrl",
        "domain",
        "title",
        "",
        "intercept",
        "category",
        "categoryIn",
        "cCategory",
        "cCategoryIn",
        "accessed",
        "<init>",
        "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V",
        "a",
        "()J",
        "d",
        "()Ljava/lang/String;",
        "e",
        "f",
        "g",
        "h",
        "()I",
        "i",
        "j",
        "k",
        "b",
        "c",
        "l",
        "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Laa/f;",
        "toString",
        "hashCode",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "J",
        "u",
        "Ljava/lang/String;",
        "x",
        "t",
        "s",
        "w",
        "I",
        "v",
        "q",
        "r",
        "o",
        "p",
        "n",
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
.field public static final l:I


# instance fields
.field private final a:J
    .annotation build Landroidx/room/c1;
        autoGenerate = true
    .end annotation

    .annotation build Landroidx/room/j;
        name = "Id"
    .end annotation
.end field

.field private final b:Ljava/lang/String;
    .annotation build Landroidx/room/j;
        name = "Url"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/lang/String;
    .annotation build Landroidx/room/j;
        name = "IconUrl"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Ljava/lang/String;
    .annotation build Landroidx/room/j;
        name = "Domain"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Ljava/lang/String;
    .annotation build Landroidx/room/j;
        name = "Title"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:I
    .annotation build Landroidx/room/j;
        name = "Intercept"
    .end annotation
.end field

.field private final g:Ljava/lang/String;
    .annotation build Landroidx/room/j;
        name = "Category"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Ljava/lang/String;
    .annotation build Landroidx/room/j;
        name = "CategoryIn"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Ljava/lang/String;
    .annotation build Landroidx/room/j;
        name = "CCategory"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Ljava/lang/String;
    .annotation build Landroidx/room/j;
        name = "CCategoryIn"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:J
    .annotation build Landroidx/room/j;
        name = "Accessed"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 1
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "url"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "iconUrl"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "domain"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "title"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "category"

    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "categoryIn"

    invoke-static {p9, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cCategory"

    invoke-static {p10, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cCategoryIn"

    invoke-static {p11, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Laa/f;->a:J

    .line 3
    iput-object p3, p0, Laa/f;->b:Ljava/lang/String;

    .line 4
    iput-object p4, p0, Laa/f;->c:Ljava/lang/String;

    .line 5
    iput-object p5, p0, Laa/f;->d:Ljava/lang/String;

    .line 6
    iput-object p6, p0, Laa/f;->e:Ljava/lang/String;

    .line 7
    iput p7, p0, Laa/f;->f:I

    .line 8
    iput-object p8, p0, Laa/f;->g:Ljava/lang/String;

    .line 9
    iput-object p9, p0, Laa/f;->h:Ljava/lang/String;

    .line 10
    iput-object p10, p0, Laa/f;->i:Ljava/lang/String;

    .line 11
    iput-object p11, p0, Laa/f;->j:Ljava/lang/String;

    .line 12
    iput-wide p12, p0, Laa/f;->k:J

    return-void
.end method

.method public synthetic constructor <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 16

    .prologue
    and-int/lit8 v0, p14, 0x1

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x0

    move-wide v3, v0

    goto :goto_0

    :cond_0
    move-wide/from16 v3, p1

    :goto_0
    and-int/lit8 v0, p14, 0x4

    if-eqz v0, :cond_1

    .line 13
    const-string v0, ""

    move-object v6, v0

    :goto_1
    move-object/from16 v2, p0

    move-object/from16 v5, p3

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    move-object/from16 v12, p10

    move-object/from16 v13, p11

    move-wide/from16 v14, p12

    goto :goto_2

    :cond_1
    move-object/from16 v6, p4

    goto :goto_1

    .line 14
    :goto_2
    invoke-direct/range {v2 .. v15}, Laa/f;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method

.method public static synthetic m(Laa/f;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Laa/f;
    .locals 14

    .prologue
    .line 1
    move/from16 v0, p14

    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 5
    if-eqz v1, :cond_0

    .line 7
    iget-wide v1, p0, Laa/f;->a:J

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-wide v1, p1

    .line 11
    :goto_0
    and-int/lit8 v3, v0, 0x2

    .line 13
    if-eqz v3, :cond_1

    .line 15
    iget-object v3, p0, Laa/f;->b:Ljava/lang/String;

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move-object/from16 v3, p3

    .line 20
    :goto_1
    and-int/lit8 v4, v0, 0x4

    .line 22
    if-eqz v4, :cond_2

    .line 24
    iget-object v4, p0, Laa/f;->c:Ljava/lang/String;

    .line 26
    goto :goto_2

    .line 27
    :cond_2
    move-object/from16 v4, p4

    .line 29
    :goto_2
    and-int/lit8 v5, v0, 0x8

    .line 31
    if-eqz v5, :cond_3

    .line 33
    iget-object v5, p0, Laa/f;->d:Ljava/lang/String;

    .line 35
    goto :goto_3

    .line 36
    :cond_3
    move-object/from16 v5, p5

    .line 38
    :goto_3
    and-int/lit8 v6, v0, 0x10

    .line 40
    if-eqz v6, :cond_4

    .line 42
    iget-object v6, p0, Laa/f;->e:Ljava/lang/String;

    .line 44
    goto :goto_4

    .line 45
    :cond_4
    move-object/from16 v6, p6

    .line 47
    :goto_4
    and-int/lit8 v7, v0, 0x20

    .line 49
    if-eqz v7, :cond_5

    .line 51
    iget v7, p0, Laa/f;->f:I

    .line 53
    goto :goto_5

    .line 54
    :cond_5
    move/from16 v7, p7

    .line 56
    :goto_5
    and-int/lit8 v8, v0, 0x40

    .line 58
    if-eqz v8, :cond_6

    .line 60
    iget-object v8, p0, Laa/f;->g:Ljava/lang/String;

    .line 62
    goto :goto_6

    .line 63
    :cond_6
    move-object/from16 v8, p8

    .line 65
    :goto_6
    and-int/lit16 v9, v0, 0x80

    .line 67
    if-eqz v9, :cond_7

    .line 69
    iget-object v9, p0, Laa/f;->h:Ljava/lang/String;

    .line 71
    goto :goto_7

    .line 72
    :cond_7
    move-object/from16 v9, p9

    .line 74
    :goto_7
    and-int/lit16 v10, v0, 0x100

    .line 76
    if-eqz v10, :cond_8

    .line 78
    iget-object v10, p0, Laa/f;->i:Ljava/lang/String;

    .line 80
    goto :goto_8

    .line 81
    :cond_8
    move-object/from16 v10, p10

    .line 83
    :goto_8
    and-int/lit16 v11, v0, 0x200

    .line 85
    if-eqz v11, :cond_9

    .line 87
    iget-object v11, p0, Laa/f;->j:Ljava/lang/String;

    .line 89
    goto :goto_9

    .line 90
    :cond_9
    move-object/from16 v11, p11

    .line 92
    :goto_9
    and-int/lit16 v0, v0, 0x400

    .line 94
    if-eqz v0, :cond_a

    .line 96
    iget-wide v12, p0, Laa/f;->k:J

    .line 98
    move-wide/from16 p13, v12

    .line 100
    :goto_a
    move-object p1, p0

    .line 101
    move-wide/from16 p2, v1

    .line 103
    move-object/from16 p4, v3

    .line 105
    move-object/from16 p5, v4

    .line 107
    move-object/from16 p6, v5

    .line 109
    move-object/from16 p7, v6

    .line 111
    move/from16 p8, v7

    .line 113
    move-object/from16 p9, v8

    .line 115
    move-object/from16 p10, v9

    .line 117
    move-object/from16 p11, v10

    .line 119
    move-object/from16 p12, v11

    .line 121
    goto :goto_b

    .line 122
    :cond_a
    move-wide/from16 p13, p12

    .line 124
    goto :goto_a

    .line 125
    :goto_b
    invoke-virtual/range {p1 .. p14}, Laa/f;->l(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Laa/f;

    .line 128
    move-result-object p0

    .line 129
    return-object p0
.end method


# virtual methods
.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/f;->a:J

    .line 3
    return-wide v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->j:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/f;->k:J

    .line 3
    return-wide v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->c:Ljava/lang/String;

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
    instance-of v1, p1, Laa/f;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Laa/f;

    .line 13
    iget-wide v3, p0, Laa/f;->a:J

    .line 15
    iget-wide v5, p1, Laa/f;->a:J

    .line 17
    cmp-long v1, v3, v5

    .line 19
    if-eqz v1, :cond_2

    .line 21
    return v2

    .line 22
    :cond_2
    iget-object v1, p0, Laa/f;->b:Ljava/lang/String;

    .line 24
    iget-object v3, p1, Laa/f;->b:Ljava/lang/String;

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
    iget-object v1, p0, Laa/f;->c:Ljava/lang/String;

    .line 35
    iget-object v3, p1, Laa/f;->c:Ljava/lang/String;

    .line 37
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_4

    .line 43
    return v2

    .line 44
    :cond_4
    iget-object v1, p0, Laa/f;->d:Ljava/lang/String;

    .line 46
    iget-object v3, p1, Laa/f;->d:Ljava/lang/String;

    .line 48
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_5

    .line 54
    return v2

    .line 55
    :cond_5
    iget-object v1, p0, Laa/f;->e:Ljava/lang/String;

    .line 57
    iget-object v3, p1, Laa/f;->e:Ljava/lang/String;

    .line 59
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_6

    .line 65
    return v2

    .line 66
    :cond_6
    iget v1, p0, Laa/f;->f:I

    .line 68
    iget v3, p1, Laa/f;->f:I

    .line 70
    if-eq v1, v3, :cond_7

    .line 72
    return v2

    .line 73
    :cond_7
    iget-object v1, p0, Laa/f;->g:Ljava/lang/String;

    .line 75
    iget-object v3, p1, Laa/f;->g:Ljava/lang/String;

    .line 77
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    move-result v1

    .line 81
    if-nez v1, :cond_8

    .line 83
    return v2

    .line 84
    :cond_8
    iget-object v1, p0, Laa/f;->h:Ljava/lang/String;

    .line 86
    iget-object v3, p1, Laa/f;->h:Ljava/lang/String;

    .line 88
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_9

    .line 94
    return v2

    .line 95
    :cond_9
    iget-object v1, p0, Laa/f;->i:Ljava/lang/String;

    .line 97
    iget-object v3, p1, Laa/f;->i:Ljava/lang/String;

    .line 99
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    move-result v1

    .line 103
    if-nez v1, :cond_a

    .line 105
    return v2

    .line 106
    :cond_a
    iget-object v1, p0, Laa/f;->j:Ljava/lang/String;

    .line 108
    iget-object v3, p1, Laa/f;->j:Ljava/lang/String;

    .line 110
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    move-result v1

    .line 114
    if-nez v1, :cond_b

    .line 116
    return v2

    .line 117
    :cond_b
    iget-wide v3, p0, Laa/f;->k:J

    .line 119
    iget-wide v5, p1, Laa/f;->k:J

    .line 121
    cmp-long p1, v3, v5

    .line 123
    if-eqz p1, :cond_c

    .line 125
    return v2

    .line 126
    :cond_c
    return v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/f;->f:I

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Laa/f;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Laa/f;->b:Ljava/lang/String;

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Laa/f;->c:Ljava/lang/String;

    .line 18
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 21
    move-result v0

    .line 22
    iget-object v2, p0, Laa/f;->d:Ljava/lang/String;

    .line 24
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 27
    move-result v0

    .line 28
    iget-object v2, p0, Laa/f;->e:Ljava/lang/String;

    .line 30
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 33
    move-result v0

    .line 34
    iget v2, p0, Laa/f;->f:I

    .line 36
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 39
    move-result v0

    .line 40
    iget-object v2, p0, Laa/f;->g:Ljava/lang/String;

    .line 42
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 45
    move-result v0

    .line 46
    iget-object v2, p0, Laa/f;->h:Ljava/lang/String;

    .line 48
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 51
    move-result v0

    .line 52
    iget-object v2, p0, Laa/f;->i:Ljava/lang/String;

    .line 54
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 57
    move-result v0

    .line 58
    iget-object v2, p0, Laa/f;->j:Ljava/lang/String;

    .line 60
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 63
    move-result v0

    .line 64
    iget-wide v1, p0, Laa/f;->k:J

    .line 66
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 69
    move-result v1

    .line 70
    add-int/2addr v1, v0

    .line 71
    return v1
.end method

.method public final i()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->h:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->i:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final l(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Laa/f;
    .locals 15
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "url"

    .line 3
    move-object/from16 v4, p3

    .line 5
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v0, "iconUrl"

    .line 10
    move-object/from16 v5, p4

    .line 12
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    const-string v0, "domain"

    .line 17
    move-object/from16 v6, p5

    .line 19
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    const-string v0, "title"

    .line 24
    move-object/from16 v7, p6

    .line 26
    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    const-string v0, "category"

    .line 31
    move-object/from16 v9, p8

    .line 33
    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    const-string v0, "categoryIn"

    .line 38
    move-object/from16 v10, p9

    .line 40
    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    const-string v0, "cCategory"

    .line 45
    move-object/from16 v11, p10

    .line 47
    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    const-string v0, "cCategoryIn"

    .line 52
    move-object/from16 v12, p11

    .line 54
    invoke-static {v12, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    new-instance v1, Laa/f;

    .line 59
    move-wide/from16 v2, p1

    .line 61
    move/from16 v8, p7

    .line 63
    move-wide/from16 v13, p12

    .line 65
    invoke-direct/range {v1 .. v14}, Laa/f;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 68
    return-object v1
.end method

.method public final n()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/f;->k:J

    .line 3
    return-wide v0
.end method

.method public final o()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->i:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final p()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->j:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final q()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final r()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->h:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final s()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final t()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 15
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Laa/f;->a:J

    .line 3
    iget-object v2, p0, Laa/f;->b:Ljava/lang/String;

    .line 5
    iget-object v3, p0, Laa/f;->c:Ljava/lang/String;

    .line 7
    iget-object v4, p0, Laa/f;->d:Ljava/lang/String;

    .line 9
    iget-object v5, p0, Laa/f;->e:Ljava/lang/String;

    .line 11
    iget v6, p0, Laa/f;->f:I

    .line 13
    iget-object v7, p0, Laa/f;->g:Ljava/lang/String;

    .line 15
    iget-object v8, p0, Laa/f;->h:Ljava/lang/String;

    .line 17
    iget-object v9, p0, Laa/f;->i:Ljava/lang/String;

    .line 19
    iget-object v10, p0, Laa/f;->j:Ljava/lang/String;

    .line 21
    iget-wide v11, p0, Laa/f;->k:J

    .line 23
    new-instance v13, Ljava/lang/StringBuilder;

    .line 25
    const-string v14, "KidBrowserHistoryEntity(id="

    .line 27
    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    invoke-virtual {v13, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 33
    const-string v0, ", url="

    .line 35
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    const-string v0, ", iconUrl="

    .line 43
    const-string v1, ", domain="

    .line 45
    invoke-static {v13, v0, v3, v1, v4}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    const-string v0, ", title="

    .line 50
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    const-string v0, ", intercept="

    .line 58
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    const-string v0, ", category="

    .line 66
    const-string v1, ", categoryIn="

    .line 68
    invoke-static {v13, v0, v7, v1, v8}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    const-string v0, ", cCategory="

    .line 73
    const-string v1, ", cCategoryIn="

    .line 75
    invoke-static {v13, v0, v9, v1, v10}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    const-string v0, ", accessed="

    .line 80
    const-string v1, ")"

    .line 82
    invoke-static {v13, v0, v11, v12, v1}, Landroidx/exifinterface/media/a;->a(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    .line 85
    move-result-object v0

    .line 86
    return-object v0
.end method

.method public final u()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Laa/f;->a:J

    .line 3
    return-wide v0
.end method

.method public final v()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Laa/f;->f:I

    .line 3
    return v0
.end method

.method public final w()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final x()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Laa/f;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method
