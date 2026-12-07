.class public final Landroidx/compose/material3/xv$a;
.super Ljava/lang/Object;
.source "SearchBar.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/material3/xv;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J3\u0010\n\u001a\u000c\u0012\u0004\u0012\u00020\t\u0012\u0002\u0008\u00030\u00082\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u000c\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/material3/xv$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/animation/core/n;",
        "",
        "animationSpecForExpand",
        "animationSpecForCollapse",
        "Landroidx/compose/runtime/saveable/d0;",
        "Landroidx/compose/material3/xv;",
        "c",
        "(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)Landroidx/compose/runtime/saveable/d0;",
        "Collapsed",
        "F",
        "Expanded",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/xv;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/xv$a;->d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/xv;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Ljava/util/List;)Landroidx/compose/material3/xv;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/xv$a;->e(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Ljava/util/List;)Landroidx/compose/material3/xv;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/xv;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/xv;->g()F

    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static final e(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Ljava/util/List;)Landroidx/compose/material3/xv;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/xv;

    .line 3
    new-instance v1, Landroidx/compose/animation/core/c;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    move-result-object v2

    .line 10
    sget-object p2, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    .line 12
    invoke-static {p2}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 15
    move-result-object v3

    .line 16
    const/16 v6, 0xc

    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    invoke-direct/range {v1 .. v7}, Landroidx/compose/animation/core/c;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-direct {v0, v1, p0, p1, p2}, Landroidx/compose/material3/xv;-><init>(Landroidx/compose/animation/core/c;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 28
    return-object v0
.end method


# virtual methods
.method public final c(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)Landroidx/compose/runtime/saveable/d0;
    .locals 2
    .param p1    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;)",
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/material3/xv;",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/vv;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/material3/wv;

    .line 8
    invoke-direct {v1, p1, p2}, Landroidx/compose/material3/wv;-><init>(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/b;->b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
