.class final Landroidx/compose/foundation/text/l6;
.super Ljava/lang/Object;
.source "TextLinkScope.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J%\u0010\u000c\u001a\u00020\u000b2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0005\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/compose/foundation/text/l6;",
        "",
        "Landroidx/compose/ui/text/f;",
        "initialText",
        "<init>",
        "(Landroidx/compose/ui/text/f;)V",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/c0;",
        "linkRange",
        "Landroidx/compose/ui/text/z3;",
        "newStyle",
        "",
        "c",
        "(Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/text/z3;)V",
        "a",
        "Landroidx/compose/ui/text/f;",
        "b",
        "()Landroidx/compose/ui/text/f;",
        "e",
        "styledText",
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


# instance fields
.field private final a:Landroidx/compose/ui/text/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/text/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/text/f;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/l6;->a:Landroidx/compose/ui/text/f;

    .line 6
    iput-object p1, p0, Landroidx/compose/foundation/text/l6;->b:Landroidx/compose/ui/text/f;

    .line 8
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/l6;->d(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;
    .locals 25

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 5
    if-eqz v1, :cond_1

    .line 7
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    instance-of v1, v1, Landroidx/compose/ui/text/z3;

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/ui/text/f$e;->i()I

    .line 18
    move-result v1

    .line 19
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/f$e;->i()I

    .line 22
    move-result v2

    .line 23
    if-ne v1, v2, :cond_1

    .line 25
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/ui/text/f$e;->g()I

    .line 28
    move-result v1

    .line 29
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/f$e;->g()I

    .line 32
    move-result v2

    .line 33
    if-ne v1, v2, :cond_1

    .line 35
    new-instance v1, Landroidx/compose/ui/text/f$e;

    .line 37
    if-nez p2, :cond_0

    .line 39
    new-instance v2, Landroidx/compose/ui/text/z3;

    .line 41
    const v23, 0xffff

    .line 44
    const/16 v24, 0x0

    .line 46
    const-wide/16 v3, 0x0

    .line 48
    const-wide/16 v5, 0x0

    .line 50
    const/4 v7, 0x0

    .line 51
    const/4 v8, 0x0

    .line 52
    const/4 v9, 0x0

    .line 53
    const/4 v10, 0x0

    .line 54
    const/4 v11, 0x0

    .line 55
    const-wide/16 v12, 0x0

    .line 57
    const/4 v14, 0x0

    .line 58
    const/4 v15, 0x0

    .line 59
    const/16 v16, 0x0

    .line 61
    const-wide/16 v17, 0x0

    .line 63
    const/16 v19, 0x0

    .line 65
    const/16 v20, 0x0

    .line 67
    const/16 v21, 0x0

    .line 69
    const/16 v22, 0x0

    .line 71
    invoke-direct/range {v2 .. v24}, Landroidx/compose/ui/text/z3;-><init>(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/z0;Landroidx/compose/ui/graphics/drawscope/i;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    move-object/from16 v2, p2

    .line 77
    :goto_0
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/ui/text/f$e;->i()I

    .line 80
    move-result v3

    .line 81
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/ui/text/f$e;->g()I

    .line 84
    move-result v4

    .line 85
    invoke-direct {v1, v2, v3, v4}, Landroidx/compose/ui/text/f$e;-><init>(Ljava/lang/Object;II)V

    .line 88
    move-object/from16 v3, p3

    .line 90
    :goto_1
    move-object/from16 v2, p1

    .line 92
    goto :goto_2

    .line 93
    :cond_1
    move-object/from16 v1, p3

    .line 95
    move-object v3, v1

    .line 96
    goto :goto_1

    .line 97
    :goto_2
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    move-result v2

    .line 101
    iput-boolean v2, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 103
    return-object v1
.end method


# virtual methods
.method public final b()Landroidx/compose/ui/text/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/l6;->b:Landroidx/compose/ui/text/f;

    .line 3
    return-object v0
.end method

.method public final c(Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/text/z3;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/text/f$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/z3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/c0;",
            ">;",
            "Landroidx/compose/ui/text/z3;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/compose/foundation/text/l6;->a:Landroidx/compose/ui/text/f;

    .line 8
    new-instance v2, Landroidx/compose/foundation/text/k6;

    .line 10
    invoke-direct {v2, v0, p1, p2}, Landroidx/compose/foundation/text/k6;-><init>(Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/ui/text/f$e;Landroidx/compose/ui/text/z3;)V

    .line 13
    invoke-virtual {v1, v2}, Landroidx/compose/ui/text/f;->s(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/f;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Landroidx/compose/foundation/text/l6;->b:Landroidx/compose/ui/text/f;

    .line 19
    return-void
.end method

.method public final e(Landroidx/compose/ui/text/f;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/l6;->b:Landroidx/compose/ui/text/f;

    .line 3
    return-void
.end method
