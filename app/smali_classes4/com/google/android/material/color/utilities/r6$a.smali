.class final Lcom/google/android/material/color/utilities/r6$a;
.super Ljava/lang/Object;
.source "TonalPalette.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/color/utilities/r6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# static fields
.field private static final d:D = 200.0


# instance fields
.field private final a:D

.field private final b:D

.field private final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(DD)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/color/utilities/r6$a;->c:Ljava/util/Map;

    .line 11
    iput-wide p1, p0, Lcom/google/android/material/color/utilities/r6$a;->a:D

    .line 13
    iput-wide p3, p0, Lcom/google/android/material/color/utilities/r6$a;->b:D

    .line 15
    return-void
.end method

.method private b(I)D
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/color/utilities/r6$a;->c:Ljava/util/Map;

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-wide v1, p0, Lcom/google/android/material/color/utilities/r6$a;->a:D

    .line 15
    const-wide/high16 v3, 0x4069000000000000L    # 200.0

    .line 17
    int-to-double v5, p1

    .line 18
    invoke-static/range {v1 .. v6}, Lcom/google/android/material/color/utilities/l;->a(DDD)Lcom/google/android/material/color/utilities/l;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/l;->c()D

    .line 25
    move-result-wide v0

    .line 26
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/google/android/material/color/utilities/r6$a;->c:Ljava/util/Map;

    .line 32
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/color/utilities/r6$a;->c:Ljava/util/Map;

    .line 41
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    move-result-object p1

    .line 45
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Ljava/lang/Double;

    .line 51
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 54
    move-result-wide v0

    .line 55
    return-wide v0
.end method


# virtual methods
.method public a()Lcom/google/android/material/color/utilities/l;
    .locals 13

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0x64

    .line 4
    move v2, v0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_5

    .line 7
    add-int v3, v2, v1

    .line 9
    div-int/lit8 v3, v3, 0x2

    .line 11
    invoke-direct {p0, v3}, Lcom/google/android/material/color/utilities/r6$a;->b(I)D

    .line 14
    move-result-wide v4

    .line 15
    add-int/lit8 v6, v3, 0x1

    .line 17
    invoke-direct {p0, v6}, Lcom/google/android/material/color/utilities/r6$a;->b(I)D

    .line 20
    move-result-wide v7

    .line 21
    cmpg-double v4, v4, v7

    .line 23
    if-gez v4, :cond_0

    .line 25
    const/4 v4, 0x1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    move v4, v0

    .line 28
    :goto_1
    invoke-direct {p0, v3}, Lcom/google/android/material/color/utilities/r6$a;->b(I)D

    .line 31
    move-result-wide v7

    .line 32
    iget-wide v9, p0, Lcom/google/android/material/color/utilities/r6$a;->b:D

    .line 34
    const-wide v11, 0x3f847ae147ae147bL    # 0.01

    .line 39
    sub-double/2addr v9, v11

    .line 40
    cmpl-double v5, v7, v9

    .line 42
    if-ltz v5, :cond_3

    .line 44
    add-int/lit8 v4, v2, -0x32

    .line 46
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 49
    move-result v4

    .line 50
    add-int/lit8 v5, v1, -0x32

    .line 52
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 55
    move-result v5

    .line 56
    if-ge v4, v5, :cond_1

    .line 58
    goto :goto_2

    .line 59
    :cond_1
    if-ne v2, v3, :cond_2

    .line 61
    iget-wide v6, p0, Lcom/google/android/material/color/utilities/r6$a;->a:D

    .line 63
    iget-wide v8, p0, Lcom/google/android/material/color/utilities/r6$a;->b:D

    .line 65
    int-to-double v10, v2

    .line 66
    invoke-static/range {v6 .. v11}, Lcom/google/android/material/color/utilities/l;->a(DDD)Lcom/google/android/material/color/utilities/l;

    .line 69
    move-result-object v0

    .line 70
    return-object v0

    .line 71
    :cond_2
    move v2, v3

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    if-eqz v4, :cond_4

    .line 75
    move v2, v6

    .line 76
    goto :goto_0

    .line 77
    :cond_4
    :goto_2
    move v1, v3

    .line 78
    goto :goto_0

    .line 79
    :cond_5
    iget-wide v3, p0, Lcom/google/android/material/color/utilities/r6$a;->a:D

    .line 81
    iget-wide v5, p0, Lcom/google/android/material/color/utilities/r6$a;->b:D

    .line 83
    int-to-double v7, v2

    .line 84
    invoke-static/range {v3 .. v8}, Lcom/google/android/material/color/utilities/l;->a(DDD)Lcom/google/android/material/color/utilities/l;

    .line 87
    move-result-object v0

    .line 88
    return-object v0
.end method
