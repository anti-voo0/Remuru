.class public final Landroidx/activity/result/p;
.super Ljava/lang/Object;
.source "PickVisualMediaRequest.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0003\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a5\u0010\r\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0003\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a=\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0003\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001aA\u0010\u0015\u001a\u00020\u00022\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0003\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000bH\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001aI\u0010\u0017\u001a\u00020\u00022\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0003\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000bH\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lb/b$j$h;",
        "mediaType",
        "Landroidx/activity/result/o;",
        "d",
        "(Lb/b$j$h;)Landroidx/activity/result/o;",
        "",
        "maxItems",
        "e",
        "(Lb/b$j$h;I)Landroidx/activity/result/o;",
        "",
        "isOrderedSelection",
        "Lb/b$j$b;",
        "defaultTab",
        "f",
        "(Lb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;",
        "",
        "accentColor",
        "a",
        "(JLb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;",
        "Lb/b$j$e;",
        "mediaCapabilitiesForTranscoding",
        "c",
        "(Lb/b$j$e;Lb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;",
        "b",
        "(Lb/b$j$e;JLb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;",
        "activity"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(JLb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;
    .locals 1
    .param p2    # Lb/b$j$h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x2L
        .end annotation
    .end param
    .param p5    # Lb/b$j$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "mediaType"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "defaultTab"

    .line 8
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/activity/result/o$a;

    .line 13
    invoke-direct {v0}, Landroidx/activity/result/o$a;-><init>()V

    .line 16
    invoke-virtual {v0, p2}, Landroidx/activity/result/o$a;->f(Lb/b$j$h;)Landroidx/activity/result/o$a;

    .line 19
    invoke-virtual {v0, p3}, Landroidx/activity/result/o$a;->d(I)Landroidx/activity/result/o$a;

    .line 22
    invoke-virtual {v0, p4}, Landroidx/activity/result/o$a;->g(Z)Landroidx/activity/result/o$a;

    .line 25
    invoke-virtual {v0, p5}, Landroidx/activity/result/o$a;->c(Lb/b$j$b;)Landroidx/activity/result/o$a;

    .line 28
    invoke-virtual {v0, p0, p1}, Landroidx/activity/result/o$a;->b(J)Landroidx/activity/result/o$a;

    .line 31
    invoke-virtual {v0}, Landroidx/activity/result/o$a;->a()Landroidx/activity/result/o;

    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static final b(Lb/b$j$e;JLb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;
    .locals 1
    .param p0    # Lb/b$j$e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lb/b$j$h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x2L
        .end annotation
    .end param
    .param p6    # Lb/b$j$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x21
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "mediaType"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "defaultTab"

    .line 8
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/activity/result/o$a;

    .line 13
    invoke-direct {v0}, Landroidx/activity/result/o$a;-><init>()V

    .line 16
    invoke-virtual {v0, p3}, Landroidx/activity/result/o$a;->f(Lb/b$j$h;)Landroidx/activity/result/o$a;

    .line 19
    invoke-virtual {v0, p4}, Landroidx/activity/result/o$a;->d(I)Landroidx/activity/result/o$a;

    .line 22
    invoke-virtual {v0, p5}, Landroidx/activity/result/o$a;->g(Z)Landroidx/activity/result/o$a;

    .line 25
    invoke-virtual {v0, p6}, Landroidx/activity/result/o$a;->c(Lb/b$j$b;)Landroidx/activity/result/o$a;

    .line 28
    invoke-virtual {v0, p1, p2}, Landroidx/activity/result/o$a;->b(J)Landroidx/activity/result/o$a;

    .line 31
    invoke-virtual {v0, p0}, Landroidx/activity/result/o$a;->e(Lb/b$j$e;)Landroidx/activity/result/o$a;

    .line 34
    invoke-virtual {v0}, Landroidx/activity/result/o$a;->a()Landroidx/activity/result/o;

    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public static final c(Lb/b$j$e;Lb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;
    .locals 1
    .param p0    # Lb/b$j$e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lb/b$j$h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x2L
        .end annotation
    .end param
    .param p4    # Lb/b$j$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x21
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "mediaType"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "defaultTab"

    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/activity/result/o$a;

    .line 13
    invoke-direct {v0}, Landroidx/activity/result/o$a;-><init>()V

    .line 16
    invoke-virtual {v0, p1}, Landroidx/activity/result/o$a;->f(Lb/b$j$h;)Landroidx/activity/result/o$a;

    .line 19
    invoke-virtual {v0, p2}, Landroidx/activity/result/o$a;->d(I)Landroidx/activity/result/o$a;

    .line 22
    invoke-virtual {v0, p3}, Landroidx/activity/result/o$a;->g(Z)Landroidx/activity/result/o$a;

    .line 25
    invoke-virtual {v0, p4}, Landroidx/activity/result/o$a;->c(Lb/b$j$b;)Landroidx/activity/result/o$a;

    .line 28
    invoke-virtual {v0, p0}, Landroidx/activity/result/o$a;->e(Lb/b$j$e;)Landroidx/activity/result/o$a;

    .line 31
    invoke-virtual {v0}, Landroidx/activity/result/o$a;->a()Landroidx/activity/result/o;

    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static final synthetic d(Lb/b$j$h;)Landroidx/activity/result/o;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Superseded by PickVisualMediaRequest that takes an optional maxItems"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mediaType"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/activity/result/o$a;

    .line 8
    invoke-direct {v0}, Landroidx/activity/result/o$a;-><init>()V

    .line 11
    invoke-virtual {v0, p0}, Landroidx/activity/result/o$a;->f(Lb/b$j$h;)Landroidx/activity/result/o$a;

    .line 14
    invoke-virtual {v0}, Landroidx/activity/result/o$a;->a()Landroidx/activity/result/o;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final synthetic e(Lb/b$j$h;I)Landroidx/activity/result/o;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x2L
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Superseded by PickVisualMediaRequest that take optional isOrderedSelection and defaultTab"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mediaType"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/activity/result/o$a;

    .line 8
    invoke-direct {v0}, Landroidx/activity/result/o$a;-><init>()V

    .line 11
    invoke-virtual {v0, p0}, Landroidx/activity/result/o$a;->f(Lb/b$j$h;)Landroidx/activity/result/o$a;

    .line 14
    invoke-virtual {v0, p1}, Landroidx/activity/result/o$a;->d(I)Landroidx/activity/result/o$a;

    .line 17
    invoke-virtual {v0}, Landroidx/activity/result/o$a;->a()Landroidx/activity/result/o;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static final f(Lb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;
    .locals 1
    .param p0    # Lb/b$j$h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x2L
        .end annotation
    .end param
    .param p3    # Lb/b$j$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "mediaType"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "defaultTab"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/activity/result/o$a;

    .line 13
    invoke-direct {v0}, Landroidx/activity/result/o$a;-><init>()V

    .line 16
    invoke-virtual {v0, p0}, Landroidx/activity/result/o$a;->f(Lb/b$j$h;)Landroidx/activity/result/o$a;

    .line 19
    invoke-virtual {v0, p1}, Landroidx/activity/result/o$a;->d(I)Landroidx/activity/result/o$a;

    .line 22
    invoke-virtual {v0, p2}, Landroidx/activity/result/o$a;->g(Z)Landroidx/activity/result/o$a;

    .line 25
    invoke-virtual {v0, p3}, Landroidx/activity/result/o$a;->c(Lb/b$j$b;)Landroidx/activity/result/o$a;

    .line 28
    invoke-virtual {v0}, Landroidx/activity/result/o$a;->a()Landroidx/activity/result/o;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static synthetic g(JLb/b$j$h;IZLb/b$j$b;ILjava/lang/Object;)Landroidx/activity/result/o;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    if-eqz p7, :cond_0

    .line 5
    sget-object p2, Lb/b$j$c;->a:Lb/b$j$c;

    .line 7
    :cond_0
    move-object v2, p2

    .line 8
    and-int/lit8 p2, p6, 0x4

    .line 10
    if-eqz p2, :cond_1

    .line 12
    sget-object p2, Lb/b$i;->b:Lb/b$i$a;

    .line 14
    invoke-virtual {p2}, Lb/b$i$a;->a()I

    .line 17
    move-result p3

    .line 18
    :cond_1
    move v3, p3

    .line 19
    and-int/lit8 p2, p6, 0x8

    .line 21
    if-eqz p2, :cond_2

    .line 23
    const/4 p4, 0x0

    .line 24
    :cond_2
    move v4, p4

    .line 25
    and-int/lit8 p2, p6, 0x10

    .line 27
    if-eqz p2, :cond_3

    .line 29
    sget-object p5, Lb/b$j$b$b;->a:Lb/b$j$b$b;

    .line 31
    :cond_3
    move-wide v0, p0

    .line 32
    move-object v5, p5

    .line 33
    invoke-static/range {v0 .. v5}, Landroidx/activity/result/p;->a(JLb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;

    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public static synthetic h(Lb/b$j$e;JLb/b$j$h;IZLb/b$j$b;ILjava/lang/Object;)Landroidx/activity/result/o;
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x4

    .line 3
    if-eqz p8, :cond_0

    .line 5
    sget-object p3, Lb/b$j$c;->a:Lb/b$j$c;

    .line 7
    :cond_0
    move-object v3, p3

    .line 8
    and-int/lit8 p3, p7, 0x8

    .line 10
    if-eqz p3, :cond_1

    .line 12
    sget-object p3, Lb/b$i;->b:Lb/b$i$a;

    .line 14
    invoke-virtual {p3}, Lb/b$i$a;->a()I

    .line 17
    move-result p4

    .line 18
    :cond_1
    move v4, p4

    .line 19
    and-int/lit8 p3, p7, 0x10

    .line 21
    if-eqz p3, :cond_2

    .line 23
    const/4 p5, 0x0

    .line 24
    :cond_2
    move v5, p5

    .line 25
    and-int/lit8 p3, p7, 0x20

    .line 27
    if-eqz p3, :cond_3

    .line 29
    sget-object p6, Lb/b$j$b$b;->a:Lb/b$j$b$b;

    .line 31
    :cond_3
    move-object v0, p0

    .line 32
    move-wide v1, p1

    .line 33
    move-object v6, p6

    .line 34
    invoke-static/range {v0 .. v6}, Landroidx/activity/result/p;->b(Lb/b$j$e;JLb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;

    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public static synthetic i(Lb/b$j$e;Lb/b$j$h;IZLb/b$j$b;ILjava/lang/Object;)Landroidx/activity/result/o;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    if-eqz p6, :cond_0

    .line 5
    sget-object p1, Lb/b$j$c;->a:Lb/b$j$c;

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 9
    if-eqz p6, :cond_1

    .line 11
    sget-object p2, Lb/b$i;->b:Lb/b$i$a;

    .line 13
    invoke-virtual {p2}, Lb/b$i$a;->a()I

    .line 16
    move-result p2

    .line 17
    :cond_1
    and-int/lit8 p6, p5, 0x8

    .line 19
    if-eqz p6, :cond_2

    .line 21
    const/4 p3, 0x0

    .line 22
    :cond_2
    and-int/lit8 p5, p5, 0x10

    .line 24
    if-eqz p5, :cond_3

    .line 26
    sget-object p4, Lb/b$j$b$b;->a:Lb/b$j$b$b;

    .line 28
    :cond_3
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/activity/result/p;->c(Lb/b$j$e;Lb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static synthetic j(Lb/b$j$h;IILjava/lang/Object;)Landroidx/activity/result/o;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p2, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p0, Lb/b$j$c;->a:Lb/b$j$c;

    .line 7
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 9
    if-eqz p2, :cond_1

    .line 11
    sget-object p1, Lb/b$i;->b:Lb/b$i$a;

    .line 13
    invoke-virtual {p1}, Lb/b$i$a;->a()I

    .line 16
    move-result p1

    .line 17
    :cond_1
    invoke-static {p0, p1}, Landroidx/activity/result/p;->e(Lb/b$j$h;I)Landroidx/activity/result/o;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static synthetic k(Lb/b$j$h;ILjava/lang/Object;)Landroidx/activity/result/o;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 5
    sget-object p0, Lb/b$j$c;->a:Lb/b$j$c;

    .line 7
    :cond_0
    invoke-static {p0}, Landroidx/activity/result/p;->d(Lb/b$j$h;)Landroidx/activity/result/o;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic l(Lb/b$j$h;IZLb/b$j$b;ILjava/lang/Object;)Landroidx/activity/result/o;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    sget-object p0, Lb/b$j$c;->a:Lb/b$j$c;

    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 9
    if-eqz p5, :cond_1

    .line 11
    sget-object p1, Lb/b$i;->b:Lb/b$i$a;

    .line 13
    invoke-virtual {p1}, Lb/b$i$a;->a()I

    .line 16
    move-result p1

    .line 17
    :cond_1
    and-int/lit8 p5, p4, 0x4

    .line 19
    if-eqz p5, :cond_2

    .line 21
    const/4 p2, 0x0

    .line 22
    :cond_2
    and-int/lit8 p4, p4, 0x8

    .line 24
    if-eqz p4, :cond_3

    .line 26
    sget-object p3, Lb/b$j$b$b;->a:Lb/b$j$b$b;

    .line 28
    :cond_3
    invoke-static {p0, p1, p2, p3}, Landroidx/activity/result/p;->f(Lb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
