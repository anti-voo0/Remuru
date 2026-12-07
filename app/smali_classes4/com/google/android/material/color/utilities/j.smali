.class public final Lcom/google/android/material/color/utilities/j;
.super Ljava/lang/Object;
.source "DynamicColor.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/function/Function;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/r6;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/function/Function;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Z

.field public final e:Ljava/util/function/Function;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/j;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/function/Function;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/j;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Lcom/google/android/material/color/utilities/e;

.field public final h:Ljava/util/function/Function;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/s6;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Ljava/util/function/Function;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field private final j:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/l;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/function/Function;Ljava/util/function/Function;ZLjava/util/function/Function;Ljava/util/function/Function;Lcom/google/android/material/color/utilities/e;Ljava/util/function/Function;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Lcom/google/android/material/color/utilities/e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p8    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/r6;",
            ">;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Ljava/lang/Double;",
            ">;Z",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/j;",
            ">;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/j;",
            ">;",
            "Lcom/google/android/material/color/utilities/e;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/s6;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/color/utilities/j;->j:Ljava/util/HashMap;

    .line 3
    iput-object p1, p0, Lcom/google/android/material/color/utilities/j;->a:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/google/android/material/color/utilities/j;->b:Ljava/util/function/Function;

    .line 5
    iput-object p3, p0, Lcom/google/android/material/color/utilities/j;->c:Ljava/util/function/Function;

    .line 6
    iput-boolean p4, p0, Lcom/google/android/material/color/utilities/j;->d:Z

    .line 7
    iput-object p5, p0, Lcom/google/android/material/color/utilities/j;->e:Ljava/util/function/Function;

    .line 8
    iput-object p6, p0, Lcom/google/android/material/color/utilities/j;->f:Ljava/util/function/Function;

    .line 9
    iput-object p7, p0, Lcom/google/android/material/color/utilities/j;->g:Lcom/google/android/material/color/utilities/e;

    .line 10
    iput-object p8, p0, Lcom/google/android/material/color/utilities/j;->h:Ljava/util/function/Function;

    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lcom/google/android/material/color/utilities/j;->i:Ljava/util/function/Function;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/function/Function;Ljava/util/function/Function;ZLjava/util/function/Function;Ljava/util/function/Function;Lcom/google/android/material/color/utilities/e;Ljava/util/function/Function;Ljava/util/function/Function;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Lcom/google/android/material/color/utilities/e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p8    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p9    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/r6;",
            ">;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Ljava/lang/Double;",
            ">;Z",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/j;",
            ">;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/j;",
            ">;",
            "Lcom/google/android/material/color/utilities/e;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/s6;",
            ">;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Ljava/lang/Double;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/color/utilities/j;->j:Ljava/util/HashMap;

    .line 14
    iput-object p1, p0, Lcom/google/android/material/color/utilities/j;->a:Ljava/lang/String;

    .line 15
    iput-object p2, p0, Lcom/google/android/material/color/utilities/j;->b:Ljava/util/function/Function;

    .line 16
    iput-object p3, p0, Lcom/google/android/material/color/utilities/j;->c:Ljava/util/function/Function;

    .line 17
    iput-boolean p4, p0, Lcom/google/android/material/color/utilities/j;->d:Z

    .line 18
    iput-object p5, p0, Lcom/google/android/material/color/utilities/j;->e:Ljava/util/function/Function;

    .line 19
    iput-object p6, p0, Lcom/google/android/material/color/utilities/j;->f:Ljava/util/function/Function;

    .line 20
    iput-object p7, p0, Lcom/google/android/material/color/utilities/j;->g:Lcom/google/android/material/color/utilities/e;

    .line 21
    iput-object p8, p0, Lcom/google/android/material/color/utilities/j;->h:Ljava/util/function/Function;

    .line 22
    iput-object p9, p0, Lcom/google/android/material/color/utilities/j;->i:Ljava/util/function/Function;

    return-void
.end method

.method public static synthetic a(Lcom/google/android/material/color/utilities/l;Lcom/google/android/material/color/utilities/k;)Ljava/lang/Double;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/color/utilities/l;->e()D

    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic b(Lcom/google/android/material/color/utilities/r6;Lcom/google/android/material/color/utilities/k;)Lcom/google/android/material/color/utilities/r6;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public static c(D)D
    .locals 1

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/google/android/material/color/utilities/j;->l(D)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0, p1}, Lcom/google/android/material/color/utilities/j;->k(D)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    const-wide p0, 0x4048800000000000L    # 49.0

    .line 18
    :cond_0
    return-wide p0
.end method

.method public static d(DD)D
    .locals 10

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/material/color/utilities/d;->d(DD)D

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/material/color/utilities/d;->b(DD)D

    .line 8
    move-result-wide v2

    .line 9
    invoke-static {v0, v1, p0, p1}, Lcom/google/android/material/color/utilities/d;->e(DD)D

    .line 12
    move-result-wide v4

    .line 13
    invoke-static {v2, v3, p0, p1}, Lcom/google/android/material/color/utilities/d;->e(DD)D

    .line 16
    move-result-wide v6

    .line 17
    invoke-static {p0, p1}, Lcom/google/android/material/color/utilities/j;->l(D)Z

    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_1

    .line 23
    sub-double p0, v4, v6

    .line 25
    invoke-static {p0, p1}, Ljava/lang/Math;->abs(D)D

    .line 28
    move-result-wide p0

    .line 29
    const-wide v8, 0x3fb999999999999aL    # 0.1

    .line 34
    cmpg-double p0, p0, v8

    .line 36
    if-gez p0, :cond_0

    .line 38
    cmpg-double p0, v4, p2

    .line 40
    if-gez p0, :cond_0

    .line 42
    cmpg-double p0, v6, p2

    .line 44
    if-gez p0, :cond_0

    .line 46
    const/4 p0, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 p0, 0x0

    .line 49
    :goto_0
    cmpl-double p1, v4, p2

    .line 51
    if-gez p1, :cond_2

    .line 53
    cmpl-double p1, v4, v6

    .line 55
    if-gez p1, :cond_2

    .line 57
    if-eqz p0, :cond_3

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    cmpl-double p0, v6, p2

    .line 62
    if-gez p0, :cond_3

    .line 64
    cmpl-double p0, v6, v4

    .line 66
    if-ltz p0, :cond_2

    .line 68
    goto :goto_2

    .line 69
    :cond_2
    :goto_1
    return-wide v0

    .line 70
    :cond_3
    :goto_2
    return-wide v2
.end method

.method public static e(Ljava/lang/String;I)Lcom/google/android/material/color/utilities/j;
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/android/material/color/utilities/l;->b(I)Lcom/google/android/material/color/utilities/l;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1}, Lcom/google/android/material/color/utilities/r6;->c(I)Lcom/google/android/material/color/utilities/r6;

    .line 8
    move-result-object p1

    .line 9
    new-instance v1, Lcom/google/android/material/color/utilities/h;

    .line 11
    invoke-direct {v1, p1}, Lcom/google/android/material/color/utilities/h;-><init>(Lcom/google/android/material/color/utilities/r6;)V

    .line 14
    new-instance p1, Lcom/google/android/material/color/utilities/i;

    .line 16
    invoke-direct {p1, v0}, Lcom/google/android/material/color/utilities/i;-><init>(Lcom/google/android/material/color/utilities/l;)V

    .line 19
    invoke-static {p0, v1, p1}, Lcom/google/android/material/color/utilities/j;->f(Ljava/lang/String;Ljava/util/function/Function;Ljava/util/function/Function;)Lcom/google/android/material/color/utilities/j;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static f(Ljava/lang/String;Ljava/util/function/Function;Ljava/util/function/Function;)Lcom/google/android/material/color/utilities/j;
    .locals 9
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/r6;",
            ">;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Ljava/lang/Double;",
            ">;)",
            "Lcom/google/android/material/color/utilities/j;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/j;

    .line 3
    const/4 v7, 0x0

    .line 4
    const/4 v8, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v6, 0x0

    .line 8
    move-object v1, p0

    .line 9
    move-object v2, p1

    .line 10
    move-object v3, p2

    .line 11
    invoke-direct/range {v0 .. v8}, Lcom/google/android/material/color/utilities/j;-><init>(Ljava/lang/String;Ljava/util/function/Function;Ljava/util/function/Function;ZLjava/util/function/Function;Ljava/util/function/Function;Lcom/google/android/material/color/utilities/e;Ljava/util/function/Function;)V

    .line 14
    return-object v0
.end method

.method public static g(Ljava/lang/String;Ljava/util/function/Function;Ljava/util/function/Function;Z)Lcom/google/android/material/color/utilities/j;
    .locals 9
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/function/Function;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Lcom/google/android/material/color/utilities/r6;",
            ">;",
            "Ljava/util/function/Function<",
            "Lcom/google/android/material/color/utilities/k;",
            "Ljava/lang/Double;",
            ">;Z)",
            "Lcom/google/android/material/color/utilities/j;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/j;

    .line 3
    const/4 v7, 0x0

    .line 4
    const/4 v8, 0x0

    .line 5
    const/4 v5, 0x0

    .line 6
    const/4 v6, 0x0

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    invoke-direct/range {v0 .. v8}, Lcom/google/android/material/color/utilities/j;-><init>(Ljava/lang/String;Ljava/util/function/Function;Ljava/util/function/Function;ZLjava/util/function/Function;Ljava/util/function/Function;Lcom/google/android/material/color/utilities/e;Ljava/util/function/Function;)V

    .line 14
    return-object v0
.end method

.method public static k(D)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    .line 4
    move-result-wide p0

    .line 5
    const-wide/16 v0, 0x31

    .line 7
    cmp-long p0, p0, v0

    .line 9
    if-gtz p0, :cond_0

    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public static l(D)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    .line 4
    move-result-wide p0

    .line 5
    const-wide/16 v0, 0x3c

    .line 7
    cmp-long p0, p0, v0

    .line 9
    if-gez p0, :cond_0

    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method


# virtual methods
.method public h(Lcom/google/android/material/color/utilities/k;)I
    .locals 5
    .param p1    # Lcom/google/android/material/color/utilities/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/color/utilities/j;->i(Lcom/google/android/material/color/utilities/k;)Lcom/google/android/material/color/utilities/l;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/l;->k()I

    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/google/android/material/color/utilities/j;->i:Ljava/util/function/Function;

    .line 11
    if-nez v1, :cond_0

    .line 13
    return v0

    .line 14
    :cond_0
    invoke-interface {v1, p1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/Double;

    .line 20
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 23
    move-result-wide v1

    .line 24
    const-wide v3, 0x406fe00000000000L    # 255.0

    .line 29
    mul-double/2addr v1, v3

    .line 30
    invoke-static {v1, v2}, Ljava/lang/Math;->round(D)J

    .line 33
    move-result-wide v1

    .line 34
    long-to-int p1, v1

    .line 35
    const/4 v1, 0x0

    .line 36
    const/16 v2, 0xff

    .line 38
    invoke-static {v1, v2, p1}, Lcom/google/android/material/color/utilities/u5;->b(III)I

    .line 41
    move-result p1

    .line 42
    const v1, 0xffffff

    .line 45
    and-int/2addr v0, v1

    .line 46
    shl-int/lit8 p1, p1, 0x18

    .line 48
    or-int/2addr p1, v0

    .line 49
    return p1
.end method

.method public i(Lcom/google/android/material/color/utilities/k;)Lcom/google/android/material/color/utilities/l;
    .locals 3
    .param p1    # Lcom/google/android/material/color/utilities/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/color/utilities/j;->j:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/material/color/utilities/l;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/color/utilities/j;->j(Lcom/google/android/material/color/utilities/k;)D

    .line 15
    move-result-wide v0

    .line 16
    iget-object v2, p0, Lcom/google/android/material/color/utilities/j;->b:Ljava/util/function/Function;

    .line 18
    invoke-interface {v2, p1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/google/android/material/color/utilities/r6;

    .line 24
    invoke-virtual {v2, v0, v1}, Lcom/google/android/material/color/utilities/r6;->e(D)Lcom/google/android/material/color/utilities/l;

    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/google/android/material/color/utilities/j;->j:Ljava/util/HashMap;

    .line 30
    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    .line 33
    move-result v1

    .line 34
    const/4 v2, 0x4

    .line 35
    if-le v1, v2, :cond_1

    .line 37
    iget-object v1, p0, Lcom/google/android/material/color/utilities/j;->j:Ljava/util/HashMap;

    .line 39
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 42
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/color/utilities/j;->j:Ljava/util/HashMap;

    .line 44
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    return-object v0
.end method

.method public j(Lcom/google/android/material/color/utilities/k;)D
    .locals 32
    .param p1    # Lcom/google/android/material/color/utilities/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-wide v2, v1, Lcom/google/android/material/color/utilities/k;->e:D

    .line 7
    const-wide/16 v4, 0x0

    .line 9
    cmpg-double v2, v2, v4

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    if-gez v2, :cond_0

    .line 15
    move v2, v6

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v2, v3

    .line 18
    :goto_0
    iget-object v7, v0, Lcom/google/android/material/color/utilities/j;->h:Ljava/util/function/Function;

    .line 20
    if-eqz v7, :cond_13

    .line 22
    invoke-interface {v7, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object v7

    .line 26
    check-cast v7, Lcom/google/android/material/color/utilities/s6;

    .line 28
    invoke-virtual {v7}, Lcom/google/android/material/color/utilities/s6;->c()Lcom/google/android/material/color/utilities/j;

    .line 31
    move-result-object v16

    .line 32
    invoke-virtual {v7}, Lcom/google/android/material/color/utilities/s6;->d()Lcom/google/android/material/color/utilities/j;

    .line 35
    move-result-object v17

    .line 36
    invoke-virtual {v7}, Lcom/google/android/material/color/utilities/s6;->a()D

    .line 39
    move-result-wide v18

    .line 40
    move-wide/from16 v20, v4

    .line 42
    invoke-virtual {v7}, Lcom/google/android/material/color/utilities/s6;->b()Lcom/google/android/material/color/utilities/t6;

    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v7}, Lcom/google/android/material/color/utilities/s6;->e()Z

    .line 49
    move-result v5

    .line 50
    iget-object v7, v0, Lcom/google/android/material/color/utilities/j;->e:Ljava/util/function/Function;

    .line 52
    invoke-interface {v7, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    move-result-object v7

    .line 56
    check-cast v7, Lcom/google/android/material/color/utilities/j;

    .line 58
    const-wide/high16 v22, 0x4049000000000000L    # 50.0

    .line 60
    invoke-virtual {v7, v1}, Lcom/google/android/material/color/utilities/j;->j(Lcom/google/android/material/color/utilities/k;)D

    .line 63
    move-result-wide v8

    .line 64
    sget-object v7, Lcom/google/android/material/color/utilities/t6;->NEARER:Lcom/google/android/material/color/utilities/t6;

    .line 66
    if-eq v4, v7, :cond_2

    .line 68
    sget-object v7, Lcom/google/android/material/color/utilities/t6;->LIGHTER:Lcom/google/android/material/color/utilities/t6;

    .line 70
    if-ne v4, v7, :cond_1

    .line 72
    iget-boolean v7, v1, Lcom/google/android/material/color/utilities/k;->d:Z

    .line 74
    if-eqz v7, :cond_2

    .line 76
    :cond_1
    sget-object v7, Lcom/google/android/material/color/utilities/t6;->DARKER:Lcom/google/android/material/color/utilities/t6;

    .line 78
    if-ne v4, v7, :cond_3

    .line 80
    iget-boolean v4, v1, Lcom/google/android/material/color/utilities/k;->d:Z

    .line 82
    if-eqz v4, :cond_3

    .line 84
    :cond_2
    move v3, v6

    .line 85
    :cond_3
    if-eqz v3, :cond_4

    .line 87
    move-object/from16 v4, v16

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    move-object/from16 v4, v17

    .line 92
    :goto_1
    if-eqz v3, :cond_5

    .line 94
    move-object/from16 v3, v17

    .line 96
    goto :goto_2

    .line 97
    :cond_5
    move-object/from16 v3, v16

    .line 99
    :goto_2
    iget-object v6, v0, Lcom/google/android/material/color/utilities/j;->a:Ljava/lang/String;

    .line 101
    iget-object v7, v4, Lcom/google/android/material/color/utilities/j;->a:Ljava/lang/String;

    .line 103
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    move-result v6

    .line 107
    iget-boolean v7, v1, Lcom/google/android/material/color/utilities/k;->d:Z

    .line 109
    if-eqz v7, :cond_6

    .line 111
    const-wide/high16 v10, 0x3ff0000000000000L    # 1.0

    .line 113
    goto :goto_3

    .line 114
    :cond_6
    const-wide/high16 v10, -0x4010000000000000L    # -1.0

    .line 116
    :goto_3
    iget-object v7, v4, Lcom/google/android/material/color/utilities/j;->g:Lcom/google/android/material/color/utilities/e;

    .line 118
    const-wide/high16 v16, 0x404e000000000000L    # 60.0

    .line 120
    iget-wide v14, v1, Lcom/google/android/material/color/utilities/k;->e:D

    .line 122
    invoke-virtual {v7, v14, v15}, Lcom/google/android/material/color/utilities/e;->a(D)D

    .line 125
    move-result-wide v14

    .line 126
    iget-object v7, v3, Lcom/google/android/material/color/utilities/j;->g:Lcom/google/android/material/color/utilities/e;

    .line 128
    const-wide v24, 0x4048800000000000L    # 49.0

    .line 133
    iget-wide v12, v1, Lcom/google/android/material/color/utilities/k;->e:D

    .line 135
    invoke-virtual {v7, v12, v13}, Lcom/google/android/material/color/utilities/e;->a(D)D

    .line 138
    move-result-wide v12

    .line 139
    iget-object v4, v4, Lcom/google/android/material/color/utilities/j;->c:Ljava/util/function/Function;

    .line 141
    invoke-interface {v4, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    move-result-object v4

    .line 145
    check-cast v4, Ljava/lang/Double;

    .line 147
    move v7, v5

    .line 148
    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    .line 151
    move-result-wide v4

    .line 152
    invoke-static {v8, v9, v4, v5}, Lcom/google/android/material/color/utilities/d;->e(DD)D

    .line 155
    move-result-wide v26

    .line 156
    cmpl-double v26, v26, v14

    .line 158
    if-ltz v26, :cond_7

    .line 160
    goto :goto_4

    .line 161
    :cond_7
    invoke-static {v8, v9, v14, v15}, Lcom/google/android/material/color/utilities/j;->d(DD)D

    .line 164
    move-result-wide v4

    .line 165
    :goto_4
    iget-object v3, v3, Lcom/google/android/material/color/utilities/j;->c:Ljava/util/function/Function;

    .line 167
    invoke-interface {v3, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    move-result-object v1

    .line 171
    check-cast v1, Ljava/lang/Double;

    .line 173
    move/from16 v26, v2

    .line 175
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    .line 178
    move-result-wide v1

    .line 179
    invoke-static {v8, v9, v1, v2}, Lcom/google/android/material/color/utilities/d;->e(DD)D

    .line 182
    move-result-wide v27

    .line 183
    cmpl-double v3, v27, v12

    .line 185
    if-ltz v3, :cond_8

    .line 187
    goto :goto_5

    .line 188
    :cond_8
    invoke-static {v8, v9, v12, v13}, Lcom/google/android/material/color/utilities/j;->d(DD)D

    .line 191
    move-result-wide v1

    .line 192
    :goto_5
    if-eqz v26, :cond_9

    .line 194
    invoke-static {v8, v9, v14, v15}, Lcom/google/android/material/color/utilities/j;->d(DD)D

    .line 197
    move-result-wide v4

    .line 198
    invoke-static {v8, v9, v12, v13}, Lcom/google/android/material/color/utilities/j;->d(DD)D

    .line 201
    move-result-wide v1

    .line 202
    :cond_9
    sub-double v8, v1, v4

    .line 204
    mul-double/2addr v8, v10

    .line 205
    cmpg-double v3, v8, v18

    .line 207
    if-gez v3, :cond_b

    .line 209
    mul-double v1, v18, v10

    .line 211
    add-double v30, v4, v1

    .line 213
    const-wide/16 v26, 0x0

    .line 215
    const-wide/high16 v28, 0x4059000000000000L    # 100.0

    .line 217
    invoke-static/range {v26 .. v31}, Lcom/google/android/material/color/utilities/u5;->a(DDD)D

    .line 220
    move-result-wide v8

    .line 221
    sub-double v12, v8, v4

    .line 223
    mul-double/2addr v12, v10

    .line 224
    cmpg-double v3, v12, v18

    .line 226
    if-gez v3, :cond_a

    .line 228
    const-wide/high16 v28, 0x4059000000000000L    # 100.0

    .line 230
    sub-double v30, v8, v1

    .line 232
    const-wide/16 v26, 0x0

    .line 234
    invoke-static/range {v26 .. v31}, Lcom/google/android/material/color/utilities/u5;->a(DDD)D

    .line 237
    move-result-wide v4

    .line 238
    :cond_a
    move-wide v1, v8

    .line 239
    :cond_b
    cmpg-double v3, v22, v4

    .line 241
    if-gtz v3, :cond_d

    .line 243
    cmpg-double v3, v4, v16

    .line 245
    if-gez v3, :cond_d

    .line 247
    cmpl-double v3, v10, v20

    .line 249
    if-lez v3, :cond_c

    .line 251
    mul-double v18, v18, v10

    .line 253
    add-double v3, v18, v16

    .line 255
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(DD)D

    .line 258
    move-result-wide v12

    .line 259
    :goto_6
    move-wide/from16 v4, v16

    .line 261
    goto :goto_8

    .line 262
    :cond_c
    mul-double v18, v18, v10

    .line 264
    add-double v3, v18, v24

    .line 266
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(DD)D

    .line 269
    move-result-wide v1

    .line 270
    :goto_7
    move-wide v12, v1

    .line 271
    move-wide/from16 v4, v24

    .line 273
    goto :goto_8

    .line 274
    :cond_d
    cmpg-double v3, v22, v1

    .line 276
    if-gtz v3, :cond_11

    .line 278
    cmpg-double v3, v1, v16

    .line 280
    if-gez v3, :cond_11

    .line 282
    if-eqz v7, :cond_f

    .line 284
    cmpl-double v3, v10, v20

    .line 286
    if-lez v3, :cond_e

    .line 288
    mul-double v18, v18, v10

    .line 290
    add-double v3, v18, v16

    .line 292
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(DD)D

    .line 295
    move-result-wide v12

    .line 296
    goto :goto_6

    .line 297
    :cond_e
    mul-double v18, v18, v10

    .line 299
    add-double v3, v18, v24

    .line 301
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(DD)D

    .line 304
    move-result-wide v1

    .line 305
    goto :goto_7

    .line 306
    :cond_f
    cmpl-double v1, v10, v20

    .line 308
    if-lez v1, :cond_10

    .line 310
    move-wide/from16 v12, v16

    .line 312
    goto :goto_8

    .line 313
    :cond_10
    move-wide/from16 v12, v24

    .line 315
    goto :goto_8

    .line 316
    :cond_11
    move-wide v12, v1

    .line 317
    :goto_8
    if-eqz v6, :cond_12

    .line 319
    return-wide v4

    .line 320
    :cond_12
    return-wide v12

    .line 321
    :cond_13
    move/from16 v26, v2

    .line 323
    move-wide/from16 v20, v4

    .line 325
    const-wide/high16 v16, 0x404e000000000000L    # 60.0

    .line 327
    const-wide/high16 v22, 0x4049000000000000L    # 50.0

    .line 329
    const-wide v24, 0x4048800000000000L    # 49.0

    .line 334
    iget-object v2, v0, Lcom/google/android/material/color/utilities/j;->c:Ljava/util/function/Function;

    .line 336
    invoke-interface {v2, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    move-result-object v2

    .line 340
    check-cast v2, Ljava/lang/Double;

    .line 342
    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    .line 345
    move-result-wide v4

    .line 346
    iget-object v2, v0, Lcom/google/android/material/color/utilities/j;->e:Ljava/util/function/Function;

    .line 348
    if-nez v2, :cond_14

    .line 350
    return-wide v4

    .line 351
    :cond_14
    invoke-interface {v2, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    move-result-object v2

    .line 355
    check-cast v2, Lcom/google/android/material/color/utilities/j;

    .line 357
    invoke-virtual {v2, v1}, Lcom/google/android/material/color/utilities/j;->j(Lcom/google/android/material/color/utilities/k;)D

    .line 360
    move-result-wide v7

    .line 361
    iget-object v2, v0, Lcom/google/android/material/color/utilities/j;->g:Lcom/google/android/material/color/utilities/e;

    .line 363
    iget-wide v12, v1, Lcom/google/android/material/color/utilities/k;->e:D

    .line 365
    invoke-virtual {v2, v12, v13}, Lcom/google/android/material/color/utilities/e;->a(D)D

    .line 368
    move-result-wide v12

    .line 369
    invoke-static {v7, v8, v4, v5}, Lcom/google/android/material/color/utilities/d;->e(DD)D

    .line 372
    move-result-wide v14

    .line 373
    cmpl-double v2, v14, v12

    .line 375
    if-ltz v2, :cond_15

    .line 377
    goto :goto_9

    .line 378
    :cond_15
    invoke-static {v7, v8, v12, v13}, Lcom/google/android/material/color/utilities/j;->d(DD)D

    .line 381
    move-result-wide v4

    .line 382
    :goto_9
    if-eqz v26, :cond_16

    .line 384
    invoke-static {v7, v8, v12, v13}, Lcom/google/android/material/color/utilities/j;->d(DD)D

    .line 387
    move-result-wide v4

    .line 388
    :cond_16
    iget-boolean v2, v0, Lcom/google/android/material/color/utilities/j;->d:Z

    .line 390
    if-eqz v2, :cond_18

    .line 392
    cmpg-double v2, v22, v4

    .line 394
    if-gtz v2, :cond_18

    .line 396
    cmpg-double v2, v4, v16

    .line 398
    if-gez v2, :cond_18

    .line 400
    move-wide/from16 v14, v24

    .line 402
    invoke-static {v14, v15, v7, v8}, Lcom/google/android/material/color/utilities/d;->e(DD)D

    .line 405
    move-result-wide v4

    .line 406
    cmpl-double v2, v4, v12

    .line 408
    if-ltz v2, :cond_17

    .line 410
    goto :goto_a

    .line 411
    :cond_17
    move-wide/from16 v14, v16

    .line 413
    goto :goto_a

    .line 414
    :cond_18
    move-wide v14, v4

    .line 415
    :goto_a
    iget-object v2, v0, Lcom/google/android/material/color/utilities/j;->f:Ljava/util/function/Function;

    .line 417
    if-eqz v2, :cond_21

    .line 419
    iget-object v2, v0, Lcom/google/android/material/color/utilities/j;->e:Ljava/util/function/Function;

    .line 421
    invoke-interface {v2, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 424
    move-result-object v2

    .line 425
    check-cast v2, Lcom/google/android/material/color/utilities/j;

    .line 427
    invoke-virtual {v2, v1}, Lcom/google/android/material/color/utilities/j;->j(Lcom/google/android/material/color/utilities/k;)D

    .line 430
    move-result-wide v4

    .line 431
    iget-object v2, v0, Lcom/google/android/material/color/utilities/j;->f:Ljava/util/function/Function;

    .line 433
    invoke-interface {v2, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 436
    move-result-object v2

    .line 437
    check-cast v2, Lcom/google/android/material/color/utilities/j;

    .line 439
    invoke-virtual {v2, v1}, Lcom/google/android/material/color/utilities/j;->j(Lcom/google/android/material/color/utilities/k;)D

    .line 442
    move-result-wide v1

    .line 443
    invoke-static {v4, v5, v1, v2}, Ljava/lang/Math;->max(DD)D

    .line 446
    move-result-wide v7

    .line 447
    const-wide/high16 v16, -0x4010000000000000L    # -1.0

    .line 449
    invoke-static {v4, v5, v1, v2}, Ljava/lang/Math;->min(DD)D

    .line 452
    move-result-wide v10

    .line 453
    invoke-static {v7, v8, v14, v15}, Lcom/google/android/material/color/utilities/d;->e(DD)D

    .line 456
    move-result-wide v18

    .line 457
    cmpl-double v9, v18, v12

    .line 459
    if-ltz v9, :cond_19

    .line 461
    invoke-static {v10, v11, v14, v15}, Lcom/google/android/material/color/utilities/d;->e(DD)D

    .line 464
    move-result-wide v18

    .line 465
    cmpl-double v9, v18, v12

    .line 467
    if-ltz v9, :cond_19

    .line 469
    goto :goto_c

    .line 470
    :cond_19
    invoke-static {v7, v8, v12, v13}, Lcom/google/android/material/color/utilities/d;->c(DD)D

    .line 473
    move-result-wide v7

    .line 474
    invoke-static {v10, v11, v12, v13}, Lcom/google/android/material/color/utilities/d;->a(DD)D

    .line 477
    move-result-wide v9

    .line 478
    new-instance v11, Ljava/util/ArrayList;

    .line 480
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 483
    cmpl-double v12, v7, v16

    .line 485
    if-eqz v12, :cond_1a

    .line 487
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 490
    move-result-object v13

    .line 491
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 494
    :cond_1a
    cmpl-double v13, v9, v16

    .line 496
    if-eqz v13, :cond_1b

    .line 498
    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 501
    move-result-object v14

    .line 502
    invoke-virtual {v11, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 505
    :cond_1b
    invoke-static {v4, v5}, Lcom/google/android/material/color/utilities/j;->l(D)Z

    .line 508
    move-result v4

    .line 509
    if-nez v4, :cond_1f

    .line 511
    invoke-static {v1, v2}, Lcom/google/android/material/color/utilities/j;->l(D)Z

    .line 514
    move-result v1

    .line 515
    if-eqz v1, :cond_1c

    .line 517
    goto :goto_b

    .line 518
    :cond_1c
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 521
    move-result v1

    .line 522
    if-ne v1, v6, :cond_1d

    .line 524
    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 527
    move-result-object v1

    .line 528
    check-cast v1, Ljava/lang/Double;

    .line 530
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    .line 533
    move-result-wide v1

    .line 534
    return-wide v1

    .line 535
    :cond_1d
    if-nez v13, :cond_1e

    .line 537
    return-wide v20

    .line 538
    :cond_1e
    return-wide v9

    .line 539
    :cond_1f
    :goto_b
    if-nez v12, :cond_20

    .line 541
    const-wide/high16 v1, 0x4059000000000000L    # 100.0

    .line 543
    return-wide v1

    .line 544
    :cond_20
    return-wide v7

    .line 545
    :cond_21
    :goto_c
    return-wide v14
.end method
