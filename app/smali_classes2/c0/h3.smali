.class public final Lc0/h3;
.super Ljava/lang/Object;
.source "TypographyTokens.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0001\u0010\u0002\u001a\u0004\u0008\u0001\u0010\u0003\"\u001a\u0010\t\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/ui/text/style/j;",
        "a",
        "Landroidx/compose/ui/text/style/j;",
        "()Landroidx/compose/ui/text/style/j;",
        "DefaultLineHeightStyle",
        "Landroidx/compose/ui/text/v4;",
        "b",
        "Landroidx/compose/ui/text/v4;",
        "()Landroidx/compose/ui/text/v4;",
        "DefaultTextStyle",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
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


# direct methods
.method static constructor <clinit>()V
    .locals 33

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
    sput-object v0, Lc0/h3;->a:Landroidx/compose/ui/text/style/j;

    .line 27
    sget-object v1, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 35
    move-result-object v1

    .line 36
    invoke-static {}, Landroidx/compose/material3/internal/u1;->a()Landroidx/compose/ui/text/b1;

    .line 39
    move-result-object v26

    .line 40
    const v31, 0xe7ffff

    .line 43
    const/16 v32, 0x0

    .line 45
    const-wide/16 v2, 0x0

    .line 47
    const-wide/16 v4, 0x0

    .line 49
    const/4 v6, 0x0

    .line 50
    const/4 v7, 0x0

    .line 51
    const/4 v8, 0x0

    .line 52
    const/4 v9, 0x0

    .line 53
    const/4 v10, 0x0

    .line 54
    const-wide/16 v11, 0x0

    .line 56
    const/4 v13, 0x0

    .line 57
    const/4 v14, 0x0

    .line 58
    const/4 v15, 0x0

    .line 59
    const-wide/16 v16, 0x0

    .line 61
    const/16 v18, 0x0

    .line 63
    const/16 v19, 0x0

    .line 65
    const/16 v20, 0x0

    .line 67
    const/16 v21, 0x0

    .line 69
    const/16 v22, 0x0

    .line 71
    const-wide/16 v23, 0x0

    .line 73
    const/16 v25, 0x0

    .line 75
    const/16 v28, 0x0

    .line 77
    const/16 v29, 0x0

    .line 79
    const/16 v30, 0x0

    .line 81
    move-object/from16 v27, v0

    .line 83
    invoke-static/range {v1 .. v32}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Lc0/h3;->b:Landroidx/compose/ui/text/v4;

    .line 89
    return-void
.end method

.method public static final a()Landroidx/compose/ui/text/style/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lc0/h3;->a:Landroidx/compose/ui/text/style/j;

    .line 3
    return-object v0
.end method

.method public static final b()Landroidx/compose/ui/text/v4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lc0/h3;->b:Landroidx/compose/ui/text/v4;

    .line 3
    return-object v0
.end method
