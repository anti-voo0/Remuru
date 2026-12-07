.class public final Landroidx/compose/material/tq;
.super Ljava/lang/Object;
.source "Typography.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\"\u001a\u0010\u000f\u001a\u00020\u00008\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\" \u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00108\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/ui/text/v4;",
        "Landroidx/compose/ui/text/font/y;",
        "default",
        "g",
        "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y;)Landroidx/compose/ui/text/v4;",
        "Landroidx/compose/ui/text/style/j;",
        "a",
        "Landroidx/compose/ui/text/style/j;",
        "d",
        "()Landroidx/compose/ui/text/style/j;",
        "DefaultLineHeightStyle",
        "b",
        "Landroidx/compose/ui/text/v4;",
        "e",
        "()Landroidx/compose/ui/text/v4;",
        "DefaultTextStyle",
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/material/rq;",
        "c",
        "Landroidx/compose/runtime/g6;",
        "f",
        "()Landroidx/compose/runtime/g6;",
        "LocalTypography",
        "material"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Landroidx/compose/ui/text/style/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/ui/text/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material/rq;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 34

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/style/j;

    .line 3
    sget-object v1, Landroidx/compose/ui/text/style/j$a;->b:Landroidx/compose/ui/text/style/j$a$a;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/text/style/j$a;->b()F

    .line 11
    move-result v1

    .line 12
    sget-object v2, Landroidx/compose/ui/text/style/j$d;->b:Landroidx/compose/ui/text/style/j$d$a;

    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/text/style/j$d;->d()I

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-direct {v0, v1, v2, v3}, Landroidx/compose/ui/text/style/j;-><init>(FILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    sput-object v0, Landroidx/compose/material/tq;->a:Landroidx/compose/ui/text/style/j;

    .line 27
    sget-object v1, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 35
    move-result-object v1

    .line 36
    invoke-static {}, Landroidx/compose/material/k7;->a()Landroidx/compose/ui/text/b1;

    .line 39
    move-result-object v26

    .line 40
    const v31, 0xe7ffff

    .line 43
    const/16 v32, 0x0

    .line 45
    move-object v4, v3

    .line 46
    const-wide/16 v2, 0x0

    .line 48
    move-object v6, v4

    .line 49
    const-wide/16 v4, 0x0

    .line 51
    move-object v7, v6

    .line 52
    const/4 v6, 0x0

    .line 53
    move-object v8, v7

    .line 54
    const/4 v7, 0x0

    .line 55
    move-object v9, v8

    .line 56
    const/4 v8, 0x0

    .line 57
    move-object v10, v9

    .line 58
    const/4 v9, 0x0

    .line 59
    move-object v11, v10

    .line 60
    const/4 v10, 0x0

    .line 61
    move-object v13, v11

    .line 62
    const-wide/16 v11, 0x0

    .line 64
    move-object v14, v13

    .line 65
    const/4 v13, 0x0

    .line 66
    move-object v15, v14

    .line 67
    const/4 v14, 0x0

    .line 68
    move-object/from16 v16, v15

    .line 70
    const/4 v15, 0x0

    .line 71
    move-object/from16 v18, v16

    .line 73
    const-wide/16 v16, 0x0

    .line 75
    move-object/from16 v19, v18

    .line 77
    const/16 v18, 0x0

    .line 79
    move-object/from16 v20, v19

    .line 81
    const/16 v19, 0x0

    .line 83
    move-object/from16 v21, v20

    .line 85
    const/16 v20, 0x0

    .line 87
    move-object/from16 v22, v21

    .line 89
    const/16 v21, 0x0

    .line 91
    move-object/from16 v23, v22

    .line 93
    const/16 v22, 0x0

    .line 95
    move-object/from16 v25, v23

    .line 97
    const-wide/16 v23, 0x0

    .line 99
    move-object/from16 v27, v25

    .line 101
    const/16 v25, 0x0

    .line 103
    const/16 v28, 0x0

    .line 105
    const/16 v29, 0x0

    .line 107
    const/16 v30, 0x0

    .line 109
    move-object/from16 v33, v27

    .line 111
    move-object/from16 v27, v0

    .line 113
    move-object/from16 v0, v33

    .line 115
    invoke-static/range {v1 .. v32}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 118
    move-result-object v1

    .line 119
    sput-object v1, Landroidx/compose/material/tq;->b:Landroidx/compose/ui/text/v4;

    .line 121
    new-instance v1, Landroidx/compose/material/sq;

    .line 123
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 126
    new-instance v2, Landroidx/compose/runtime/e9;

    .line 128
    invoke-direct {v2, v1, v0}, Landroidx/compose/runtime/r0;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 131
    sput-object v2, Landroidx/compose/material/tq;->c:Landroidx/compose/runtime/g6;

    .line 133
    return-void
.end method

.method public static synthetic a()Landroidx/compose/material/rq;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/material/tq;->b()Landroidx/compose/material/rq;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final b()Landroidx/compose/material/rq;
    .locals 17

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/rq;

    .line 3
    const/16 v15, 0x3fff

    .line 5
    const/16 v16, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x0

    .line 16
    const/4 v10, 0x0

    .line 17
    const/4 v11, 0x0

    .line 18
    const/4 v12, 0x0

    .line 19
    const/4 v13, 0x0

    .line 20
    const/4 v14, 0x0

    .line 21
    invoke-direct/range {v0 .. v16}, Landroidx/compose/material/rq;-><init>(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 24
    return-object v0
.end method

.method public static final synthetic c(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y;)Landroidx/compose/ui/text/v4;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/tq;->g(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y;)Landroidx/compose/ui/text/v4;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final d()Landroidx/compose/ui/text/style/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/tq;->a:Landroidx/compose/ui/text/style/j;

    .line 3
    return-object v0
.end method

.method public static final e()Landroidx/compose/ui/text/v4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/tq;->b:Landroidx/compose/ui/text/v4;

    .line 3
    return-object v0
.end method

.method public static final f()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material/rq;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/tq;->c:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method private static final g(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y;)Landroidx/compose/ui/text/v4;
    .locals 33

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/text/v4;->v()Landroidx/compose/ui/text/font/y;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    const v31, 0xffffdf

    .line 11
    const/16 v32, 0x0

    .line 13
    const-wide/16 v2, 0x0

    .line 15
    const-wide/16 v4, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v8, 0x0

    .line 20
    const/4 v10, 0x0

    .line 21
    const-wide/16 v11, 0x0

    .line 23
    const/4 v13, 0x0

    .line 24
    const/4 v14, 0x0

    .line 25
    const/4 v15, 0x0

    .line 26
    const-wide/16 v16, 0x0

    .line 28
    const/16 v18, 0x0

    .line 30
    const/16 v19, 0x0

    .line 32
    const/16 v20, 0x0

    .line 34
    const/16 v21, 0x0

    .line 36
    const/16 v22, 0x0

    .line 38
    const-wide/16 v23, 0x0

    .line 40
    const/16 v25, 0x0

    .line 42
    const/16 v26, 0x0

    .line 44
    const/16 v27, 0x0

    .line 46
    const/16 v28, 0x0

    .line 48
    const/16 v29, 0x0

    .line 50
    const/16 v30, 0x0

    .line 52
    move-object/from16 v1, p0

    .line 54
    move-object/from16 v9, p1

    .line 56
    invoke-static/range {v1 .. v32}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 59
    move-result-object v0

    .line 60
    return-object v0
.end method
