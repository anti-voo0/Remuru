.class public Lcom/airbnb/lottie/animation/keyframe/l;
.super Lcom/airbnb/lottie/animation/keyframe/g;
.source "ScaleKeyframeAnimation.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/lottie/animation/keyframe/g<",
        "Lcom/airbnb/lottie/value/k;",
        ">;"
    }
.end annotation


# instance fields
.field private final i:Lcom/airbnb/lottie/value/k;


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/airbnb/lottie/value/a<",
            "Lcom/airbnb/lottie/value/k;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/airbnb/lottie/animation/keyframe/a;-><init>(Ljava/util/List;)V

    .line 4
    new-instance p1, Lcom/airbnb/lottie/value/k;

    .line 6
    invoke-direct {p1}, Lcom/airbnb/lottie/value/k;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/l;->i:Lcom/airbnb/lottie/value/k;

    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic i(Lcom/airbnb/lottie/value/a;F)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/lottie/animation/keyframe/l;->p(Lcom/airbnb/lottie/value/a;F)Lcom/airbnb/lottie/value/k;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p(Lcom/airbnb/lottie/value/a;F)Lcom/airbnb/lottie/value/k;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/lottie/value/a<",
            "Lcom/airbnb/lottie/value/k;",
            ">;F)",
            "Lcom/airbnb/lottie/value/k;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Lcom/airbnb/lottie/value/a;->b:Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget-object v1, p1, Lcom/airbnb/lottie/value/a;->c:Ljava/lang/Object;

    .line 7
    if-eqz v1, :cond_2

    .line 9
    move-object v5, v0

    .line 10
    check-cast v5, Lcom/airbnb/lottie/value/k;

    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Lcom/airbnb/lottie/value/k;

    .line 15
    iget-object v2, p0, Lcom/airbnb/lottie/animation/keyframe/a;->e:Lcom/airbnb/lottie/value/j;

    .line 17
    if-eqz v2, :cond_0

    .line 19
    iget v3, p1, Lcom/airbnb/lottie/value/a;->g:F

    .line 21
    iget-object p1, p1, Lcom/airbnb/lottie/value/a;->h:Ljava/lang/Float;

    .line 23
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 26
    move-result v4

    .line 27
    invoke-virtual {p0}, Lcom/airbnb/lottie/animation/keyframe/a;->e()F

    .line 30
    move-result v8

    .line 31
    invoke-virtual {p0}, Lcom/airbnb/lottie/animation/keyframe/a;->f()F

    .line 34
    move-result v9

    .line 35
    move v7, p2

    .line 36
    invoke-virtual/range {v2 .. v9}, Lcom/airbnb/lottie/value/j;->b(FFLjava/lang/Object;Ljava/lang/Object;FFF)Ljava/lang/Object;

    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Lcom/airbnb/lottie/value/k;

    .line 42
    if-eqz p1, :cond_1

    .line 44
    return-object p1

    .line 45
    :cond_0
    move v7, p2

    .line 46
    :cond_1
    iget-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/l;->i:Lcom/airbnb/lottie/value/k;

    .line 48
    invoke-virtual {v5}, Lcom/airbnb/lottie/value/k;->b()F

    .line 51
    move-result p2

    .line 52
    invoke-virtual {v6}, Lcom/airbnb/lottie/value/k;->b()F

    .line 55
    move-result v0

    .line 56
    invoke-static {p2, v0, v7}, Lcom/airbnb/lottie/utils/i;->k(FFF)F

    .line 59
    move-result p2

    .line 60
    invoke-virtual {v5}, Lcom/airbnb/lottie/value/k;->c()F

    .line 63
    move-result v0

    .line 64
    invoke-virtual {v6}, Lcom/airbnb/lottie/value/k;->c()F

    .line 67
    move-result v1

    .line 68
    invoke-static {v0, v1, v7}, Lcom/airbnb/lottie/utils/i;->k(FFF)F

    .line 71
    move-result v0

    .line 72
    invoke-virtual {p1, p2, v0}, Lcom/airbnb/lottie/value/k;->d(FF)V

    .line 75
    iget-object p1, p0, Lcom/airbnb/lottie/animation/keyframe/l;->i:Lcom/airbnb/lottie/value/k;

    .line 77
    return-object p1

    .line 78
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 80
    const-string p2, "Missing values for keyframe."

    .line 82
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 85
    throw p1
.end method
