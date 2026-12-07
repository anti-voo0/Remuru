.class Landroidx/transition/c;
.super Ljava/lang/Object;
.source "FloatArrayEvaluator.java"

# interfaces
.implements Landroid/animation/TypeEvaluator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/animation/TypeEvaluator<",
        "[F>;"
    }
.end annotation


# instance fields
.field private a:[F


# direct methods
.method constructor <init>([F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/transition/c;->a:[F

    .line 6
    return-void
.end method


# virtual methods
.method public a(F[F[F)[F
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/transition/c;->a:[F

    .line 3
    if-nez v0, :cond_0

    .line 5
    array-length v0, p2

    .line 6
    new-array v0, v0, [F

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    array-length v2, v0

    .line 10
    if-ge v1, v2, :cond_1

    .line 12
    aget v2, p2, v1

    .line 14
    aget v3, p3, v1

    .line 16
    invoke-static {v3, v2, p1, v2}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 19
    move-result v2

    .line 20
    aput v2, v0, v1

    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-object v0
.end method

.method public bridge synthetic evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, [F

    .line 3
    check-cast p3, [F

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Landroidx/transition/c;->a(F[F[F)[F

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
