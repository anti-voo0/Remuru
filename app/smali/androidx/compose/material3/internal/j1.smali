.class public final Landroidx/compose/material3/internal/j1;
.super Ljava/lang/Object;
.source "CalendarModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\u00088\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "",
        "localeFormat",
        "Landroidx/compose/material3/internal/t1;",
        "a",
        "(Ljava/lang/String;)Landroidx/compose/material3/internal/t1;",
        "",
        "I",
        "DaysInWeek",
        "",
        "b",
        "J",
        "MillisecondsIn24Hours",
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
.field public static final a:I = 0x7

.field public static final b:J = 0x5265c00L


# direct methods
.method public static final a(Ljava/lang/String;)Landroidx/compose/material3/internal/t1;
    .locals 8
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/text/Regex;

    .line 3
    const-string v1, "[^dMy/\\-.]"

    .line 5
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 8
    const-string v1, ""

    .line 10
    invoke-virtual {v0, p0, v1}, Lkotlin/text/Regex;->p(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    move-result-object p0

    .line 14
    new-instance v0, Lkotlin/text/Regex;

    .line 16
    const-string v1, "d{1,2}"

    .line 18
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 21
    const-string v1, "dd"

    .line 23
    invoke-virtual {v0, p0, v1}, Lkotlin/text/Regex;->p(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    new-instance v0, Lkotlin/text/Regex;

    .line 29
    const-string v1, "M{1,2}"

    .line 31
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 34
    const-string v1, "MM"

    .line 36
    invoke-virtual {v0, p0, v1}, Lkotlin/text/Regex;->p(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    move-result-object p0

    .line 40
    new-instance v0, Lkotlin/text/Regex;

    .line 42
    const-string v1, "y{1,4}"

    .line 44
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 47
    const-string v1, "yyyy"

    .line 49
    invoke-virtual {v0, p0, v1}, Lkotlin/text/Regex;->p(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    move-result-object v2

    .line 53
    const-string v4, "M/y"

    .line 55
    const/4 v5, 0x0

    .line 56
    const-string v3, "My"

    .line 58
    const/4 v6, 0x4

    .line 59
    const/4 v7, 0x0

    .line 60
    invoke-static/range {v2 .. v7}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 63
    move-result-object p0

    .line 64
    const-string v0, "."

    .line 66
    invoke-static {p0, v0}, Lkotlin/text/StringsKt;->D4(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 69
    move-result-object p0

    .line 70
    new-instance v0, Lkotlin/text/Regex;

    .line 72
    const-string v1, "[/\\-.]"

    .line 74
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 77
    const/4 v1, 0x0

    .line 78
    invoke-virtual {v0, p0, v1}, Lkotlin/text/Regex;->d(Ljava/lang/CharSequence;I)Lkotlin/text/MatchResult;

    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 85
    invoke-interface {v0}, Lkotlin/text/MatchResult;->a()Lkotlin/text/MatchGroupCollection;

    .line 88
    move-result-object v0

    .line 89
    invoke-interface {v0, v1}, Lkotlin/text/MatchGroupCollection;->get(I)Lkotlin/text/MatchGroup;

    .line 92
    move-result-object v0

    .line 93
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 96
    invoke-virtual {v0}, Lkotlin/text/MatchGroup;->f()Ljava/lang/String;

    .line 99
    move-result-object v0

    .line 100
    new-instance v2, Landroidx/compose/material3/internal/t1;

    .line 102
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 105
    move-result v0

    .line 106
    invoke-direct {v2, p0, v0}, Landroidx/compose/material3/internal/t1;-><init>(Ljava/lang/String;C)V

    .line 109
    return-object v2
.end method
