.class final Landroidx/dynamicanimation/animation/i$a;
.super Ljava/lang/Object;
.source "FlingAnimation.java"

# interfaces
.implements Landroidx/dynamicanimation/animation/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/dynamicanimation/animation/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation


# static fields
.field private static final d:F = -4.2f

.field private static final e:F = 62.5f


# instance fields
.field private a:F

.field private b:F

.field private final c:Landroidx/dynamicanimation/animation/h$p;


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const v0, -0x3f79999a    # -4.2f

    .line 7
    iput v0, p0, Landroidx/dynamicanimation/animation/i$a;->a:F

    .line 9
    new-instance v0, Landroidx/dynamicanimation/animation/h$p;

    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object v0, p0, Landroidx/dynamicanimation/animation/i$a;->c:Landroidx/dynamicanimation/animation/h$p;

    .line 16
    return-void
.end method


# virtual methods
.method public a(FF)F
    .locals 0

    .prologue
    .line 1
    iget p1, p0, Landroidx/dynamicanimation/animation/i$a;->a:F

    .line 3
    mul-float/2addr p2, p1

    .line 4
    return p2
.end method

.method public b(FF)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 4
    move-result p1

    .line 5
    iget p2, p0, Landroidx/dynamicanimation/animation/i$a;->b:F

    .line 7
    cmpg-float p1, p1, p2

    .line 9
    if-gez p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method c()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/dynamicanimation/animation/i$a;->a:F

    .line 3
    const v1, -0x3f79999a    # -4.2f

    .line 6
    div-float/2addr v0, v1

    .line 7
    return v0
.end method

.method d(F)V
    .locals 1

    .prologue
    .line 1
    const v0, -0x3f79999a    # -4.2f

    .line 4
    mul-float/2addr p1, v0

    .line 5
    iput p1, p0, Landroidx/dynamicanimation/animation/i$a;->a:F

    .line 7
    return-void
.end method

.method e(F)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x427a0000    # 62.5f

    .line 3
    mul-float/2addr p1, v0

    .line 4
    iput p1, p0, Landroidx/dynamicanimation/animation/i$a;->b:F

    .line 6
    return-void
.end method

.method f(FFJ)Landroidx/dynamicanimation/animation/h$p;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/i$a;->c:Landroidx/dynamicanimation/animation/h$p;

    .line 3
    float-to-double v1, p2

    .line 4
    long-to-float p3, p3

    .line 5
    const/high16 p4, 0x447a0000    # 1000.0f

    .line 7
    div-float/2addr p3, p4

    .line 8
    iget p4, p0, Landroidx/dynamicanimation/animation/i$a;->a:F

    .line 10
    mul-float/2addr p3, p4

    .line 11
    float-to-double p3, p3

    .line 12
    invoke-static {p3, p4}, Ljava/lang/Math;->exp(D)D

    .line 15
    move-result-wide p3

    .line 16
    mul-double/2addr p3, v1

    .line 17
    double-to-float p3, p3

    .line 18
    iput p3, v0, Landroidx/dynamicanimation/animation/h$p;->b:F

    .line 20
    iget-object p3, p0, Landroidx/dynamicanimation/animation/i$a;->c:Landroidx/dynamicanimation/animation/h$p;

    .line 22
    iget p4, p3, Landroidx/dynamicanimation/animation/h$p;->b:F

    .line 24
    sub-float p2, p4, p2

    .line 26
    iget v0, p0, Landroidx/dynamicanimation/animation/i$a;->a:F

    .line 28
    div-float/2addr p2, v0

    .line 29
    add-float/2addr p2, p1

    .line 30
    iput p2, p3, Landroidx/dynamicanimation/animation/h$p;->a:F

    .line 32
    invoke-virtual {p0, p2, p4}, Landroidx/dynamicanimation/animation/i$a;->b(FF)Z

    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_0

    .line 38
    iget-object p1, p0, Landroidx/dynamicanimation/animation/i$a;->c:Landroidx/dynamicanimation/animation/h$p;

    .line 40
    const/4 p2, 0x0

    .line 41
    iput p2, p1, Landroidx/dynamicanimation/animation/h$p;->b:F

    .line 43
    :cond_0
    iget-object p1, p0, Landroidx/dynamicanimation/animation/i$a;->c:Landroidx/dynamicanimation/animation/h$p;

    .line 45
    return-object p1
.end method
