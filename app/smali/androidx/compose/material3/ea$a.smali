.class public final Landroidx/compose/material3/ea$a;
.super Ljava/lang/Object;
.source "DatePicker.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/material3/ea;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0008\u001a\u00060\u0006j\u0002`\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/compose/material3/ea$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/material3/xw;",
        "selectableDates",
        "Ljava/util/Locale;",
        "Landroidx/compose/material3/CalendarLocale;",
        "locale",
        "Landroidx/compose/runtime/saveable/d0;",
        "Landroidx/compose/material3/ea;",
        "c",
        "(Landroidx/compose/material3/xw;Ljava/util/Locale;)Landroidx/compose/runtime/saveable/d0;",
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

.method public static synthetic a(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/ea;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/ea$a;->d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/ea;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material3/xw;Ljava/util/Locale;Ljava/util/List;)Landroidx/compose/material3/ea;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/ea$a;->e(Landroidx/compose/material3/xw;Ljava/util/Locale;Ljava/util/List;)Landroidx/compose/material3/ea;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/ea;)Ljava/util/List;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/ea;->j()Ljava/lang/Long;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/material3/m2;->f()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, Landroidx/compose/material3/m2;->c()Lkotlin/ranges/IntRange;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lkotlin/ranges/IntProgression;->j()I

    .line 20
    move-result v1

    .line 21
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p1}, Landroidx/compose/material3/m2;->c()Lkotlin/ranges/IntRange;

    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->l()I

    .line 32
    move-result v2

    .line 33
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {p1}, Landroidx/compose/material3/ea;->e()I

    .line 40
    move-result p1

    .line 41
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    move-result-object p1

    .line 45
    filled-new-array {p0, v0, v1, v2, p1}, [Ljava/lang/Object;

    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 52
    move-result-object p0

    .line 53
    return-object p0
.end method

.method private static final e(Landroidx/compose/material3/xw;Ljava/util/Locale;Ljava/util/List;)Landroidx/compose/material3/ea;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/ea;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Ljava/lang/Long;

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v3

    .line 15
    check-cast v3, Ljava/lang/Long;

    .line 17
    move v4, v2

    .line 18
    move-object v2, v3

    .line 19
    new-instance v3, Lkotlin/ranges/IntRange;

    .line 21
    const/4 v5, 0x2

    .line 22
    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v5

    .line 26
    const-string v6, "null cannot be cast to non-null type kotlin.Int"

    .line 28
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    check-cast v5, Ljava/lang/Integer;

    .line 33
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 36
    move-result v5

    .line 37
    const/4 v7, 0x3

    .line 38
    invoke-interface {p2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v7

    .line 42
    invoke-static {v7, v6}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    check-cast v7, Ljava/lang/Integer;

    .line 47
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 50
    move-result v7

    .line 51
    invoke-direct {v3, v5, v7, v4}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 54
    const/4 v4, 0x4

    .line 55
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    move-result-object p2

    .line 59
    invoke-static {p2, v6}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    check-cast p2, Ljava/lang/Integer;

    .line 64
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 67
    move-result v4

    .line 68
    const/4 v7, 0x0

    .line 69
    move-object v5, p0

    .line 70
    move-object v6, p1

    .line 71
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/ea;-><init>(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 74
    return-object v0
.end method


# virtual methods
.method public final c(Landroidx/compose/material3/xw;Ljava/util/Locale;)Landroidx/compose/runtime/saveable/d0;
    .locals 2
    .param p1    # Landroidx/compose/material3/xw;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/Locale;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/xw;",
            "Ljava/util/Locale;",
            ")",
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/material3/ea;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/ca;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/material3/da;

    .line 8
    invoke-direct {v1, p1, p2}, Landroidx/compose/material3/da;-><init>(Landroidx/compose/material3/xw;Ljava/util/Locale;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/b;->b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
