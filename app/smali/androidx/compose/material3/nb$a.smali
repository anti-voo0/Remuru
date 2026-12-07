.class public final Landroidx/compose/material3/nb$a;
.super Ljava/lang/Object;
.source "DateRangePicker.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/material3/nb;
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
        "Landroidx/compose/material3/nb$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/material3/xw;",
        "selectableDates",
        "Ljava/util/Locale;",
        "Landroidx/compose/material3/CalendarLocale;",
        "locale",
        "Landroidx/compose/runtime/saveable/d0;",
        "Landroidx/compose/material3/nb;",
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

.method public static synthetic a(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/nb;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/nb$a;->d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/nb;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material3/xw;Ljava/util/Locale;Ljava/util/List;)Landroidx/compose/material3/nb;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/nb$a;->e(Landroidx/compose/material3/xw;Ljava/util/Locale;Ljava/util/List;)Landroidx/compose/material3/nb;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/nb;)Ljava/util/List;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/nb;->k()Ljava/lang/Long;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/material3/nb;->h()Ljava/lang/Long;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/material3/m2;->f()J

    .line 12
    move-result-wide v2

    .line 13
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p1}, Landroidx/compose/material3/m2;->c()Lkotlin/ranges/IntRange;

    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Lkotlin/ranges/IntProgression;->j()I

    .line 24
    move-result p0

    .line 25
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {p1}, Landroidx/compose/material3/m2;->c()Lkotlin/ranges/IntRange;

    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Lkotlin/ranges/IntProgression;->l()I

    .line 36
    move-result p0

    .line 37
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {p1}, Landroidx/compose/material3/nb;->e()I

    .line 44
    move-result p0

    .line 45
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    move-result-object v5

    .line 49
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 52
    move-result-object p0

    .line 53
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method

.method private static final e(Landroidx/compose/material3/xw;Ljava/util/Locale;Ljava/util/List;)Landroidx/compose/material3/nb;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/nb;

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
    const/4 v4, 0x2

    .line 18
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Ljava/lang/Long;

    .line 24
    move v5, v2

    .line 25
    move-object v2, v3

    .line 26
    move-object v3, v4

    .line 27
    new-instance v4, Lkotlin/ranges/IntRange;

    .line 29
    const/4 v6, 0x3

    .line 30
    invoke-interface {p2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v6

    .line 34
    const-string v7, "null cannot be cast to non-null type kotlin.Int"

    .line 36
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    check-cast v6, Ljava/lang/Integer;

    .line 41
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 44
    move-result v6

    .line 45
    const/4 v8, 0x4

    .line 46
    invoke-interface {p2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    move-result-object v8

    .line 50
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    check-cast v8, Ljava/lang/Integer;

    .line 55
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 58
    move-result v8

    .line 59
    invoke-direct {v4, v6, v8, v5}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 62
    const/4 v5, 0x5

    .line 63
    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    move-result-object p2

    .line 67
    invoke-static {p2, v7}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    check-cast p2, Ljava/lang/Integer;

    .line 72
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 75
    move-result v5

    .line 76
    const/4 v8, 0x0

    .line 77
    move-object v6, p0

    .line 78
    move-object v7, p1

    .line 79
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/nb;-><init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 82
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
            "Landroidx/compose/material3/nb;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/lb;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/material3/mb;

    .line 8
    invoke-direct {v1, p1, p2}, Landroidx/compose/material3/mb;-><init>(Landroidx/compose/material3/xw;Ljava/util/Locale;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/b;->b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
