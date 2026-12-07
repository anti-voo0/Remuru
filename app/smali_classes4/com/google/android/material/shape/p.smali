.class public Lcom/google/android/material/shape/p;
.super Lcom/google/android/material/shape/f;
.source "RoundedCornerTreatment.java"


# instance fields
.field a:F


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, -0x40800000    # -1.0f

    .line 2
    iput v0, p0, Lcom/google/android/material/shape/p;->a:F

    return-void
.end method

.method public constructor <init>(F)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/google/android/material/shape/p;->a:F

    return-void
.end method


# virtual methods
.method public b(Lcom/google/android/material/shape/t;FFF)V
    .locals 7
    .param p1    # Lcom/google/android/material/shape/t;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    mul-float/2addr p4, p3

    .line 2
    const/high16 p3, 0x43340000    # 180.0f

    .line 4
    sub-float v0, p3, p2

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p1, v1, p4, p3, v0}, Lcom/google/android/material/shape/t;->r(FFFF)V

    .line 10
    const/high16 p3, 0x40000000    # 2.0f

    .line 12
    mul-float v3, p4, p3

    .line 14
    const/high16 v5, 0x43340000    # 180.0f

    .line 16
    const/4 v2, 0x0

    .line 17
    move v4, v3

    .line 18
    move-object v0, p1

    .line 19
    move v6, p2

    .line 20
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/material/shape/t;->a(FFFFFF)V

    .line 23
    return-void
.end method
