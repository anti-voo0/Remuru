.class public final Lcom/google/android/material/color/utilities/r6;
.super Ljava/lang/Object;
.source "TonalPalette.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/color/utilities/r6$a;
    }
.end annotation


# instance fields
.field a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field b:Lcom/google/android/material/color/utilities/l;

.field c:D

.field d:D


# direct methods
.method private constructor <init>(DDLcom/google/android/material/color/utilities/l;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/color/utilities/r6;->a:Ljava/util/Map;

    .line 11
    iput-wide p1, p0, Lcom/google/android/material/color/utilities/r6;->c:D

    .line 13
    iput-wide p3, p0, Lcom/google/android/material/color/utilities/r6;->d:D

    .line 15
    iput-object p5, p0, Lcom/google/android/material/color/utilities/r6;->b:Lcom/google/android/material/color/utilities/l;

    .line 17
    return-void
.end method

.method public static a(Lcom/google/android/material/color/utilities/l;)Lcom/google/android/material/color/utilities/r6;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/r6;

    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/color/utilities/l;->d()D

    .line 6
    move-result-wide v1

    .line 7
    invoke-virtual {p0}, Lcom/google/android/material/color/utilities/l;->c()D

    .line 10
    move-result-wide v3

    .line 11
    move-object v5, p0

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/google/android/material/color/utilities/r6;-><init>(DDLcom/google/android/material/color/utilities/l;)V

    .line 15
    return-object v0
.end method

.method public static b(DD)Lcom/google/android/material/color/utilities/r6;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/color/utilities/r6$a;

    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/google/android/material/color/utilities/r6$a;-><init>(DD)V

    .line 6
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/r6$a;->a()Lcom/google/android/material/color/utilities/l;

    .line 9
    move-result-object v6

    .line 10
    new-instance v1, Lcom/google/android/material/color/utilities/r6;

    .line 12
    move-wide v2, p0

    .line 13
    move-wide v4, p2

    .line 14
    invoke-direct/range {v1 .. v6}, Lcom/google/android/material/color/utilities/r6;-><init>(DDLcom/google/android/material/color/utilities/l;)V

    .line 17
    return-object v1
.end method

.method public static c(I)Lcom/google/android/material/color/utilities/r6;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/android/material/color/utilities/l;->b(I)Lcom/google/android/material/color/utilities/l;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/google/android/material/color/utilities/r6;->a(Lcom/google/android/material/color/utilities/l;)Lcom/google/android/material/color/utilities/r6;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public d()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/r6;->d:D

    .line 3
    return-wide v0
.end method

.method public e(D)Lcom/google/android/material/color/utilities/l;
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/r6;->c:D

    .line 3
    iget-wide v2, p0, Lcom/google/android/material/color/utilities/r6;->d:D

    .line 5
    move-wide v4, p1

    .line 6
    invoke-static/range {v0 .. v5}, Lcom/google/android/material/color/utilities/l;->a(DDD)Lcom/google/android/material/color/utilities/l;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public f()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/r6;->c:D

    .line 3
    return-wide v0
.end method

.method public g()Lcom/google/android/material/color/utilities/l;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/color/utilities/r6;->b:Lcom/google/android/material/color/utilities/l;

    .line 3
    return-object v0
.end method

.method public h(I)I
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/color/utilities/r6;->a:Ljava/util/Map;

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Integer;

    .line 13
    if-nez v0, :cond_0

    .line 15
    iget-wide v1, p0, Lcom/google/android/material/color/utilities/r6;->c:D

    .line 17
    iget-wide v3, p0, Lcom/google/android/material/color/utilities/r6;->d:D

    .line 19
    int-to-double v5, p1

    .line 20
    invoke-static/range {v1 .. v6}, Lcom/google/android/material/color/utilities/l;->a(DDD)Lcom/google/android/material/color/utilities/l;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/google/android/material/color/utilities/l;->k()I

    .line 27
    move-result v0

    .line 28
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lcom/google/android/material/color/utilities/r6;->a:Ljava/util/Map;

    .line 34
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object p1

    .line 38
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 44
    move-result p1

    .line 45
    return p1
.end method
