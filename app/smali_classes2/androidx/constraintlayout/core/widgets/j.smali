.class public Landroidx/constraintlayout/core/widgets/j;
.super Landroidx/constraintlayout/core/widgets/e;
.source "HelperWidget.java"

# interfaces
.implements Landroidx/constraintlayout/core/widgets/i;


# instance fields
.field public B1:[Landroidx/constraintlayout/core/widgets/e;

.field public C1:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/constraintlayout/core/widgets/e;-><init>()V

    .line 4
    const/4 v0, 0x4

    .line 5
    new-array v0, v0, [Landroidx/constraintlayout/core/widgets/e;

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/j;->B1:[Landroidx/constraintlayout/core/widgets/e;

    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Landroidx/constraintlayout/core/widgets/j;->C1:I

    .line 12
    return-void
.end method


# virtual methods
.method public a(Landroidx/constraintlayout/core/widgets/e;)V
    .locals 3

    .prologue
    .line 1
    if-eq p1, p0, :cond_2

    .line 3
    if-nez p1, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/widgets/j;->C1:I

    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 10
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/j;->B1:[Landroidx/constraintlayout/core/widgets/e;

    .line 12
    array-length v2, v1

    .line 13
    if-le v0, v2, :cond_1

    .line 15
    array-length v0, v1

    .line 16
    mul-int/lit8 v0, v0, 0x2

    .line 18
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, [Landroidx/constraintlayout/core/widgets/e;

    .line 24
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/j;->B1:[Landroidx/constraintlayout/core/widgets/e;

    .line 26
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/j;->B1:[Landroidx/constraintlayout/core/widgets/e;

    .line 28
    iget v1, p0, Landroidx/constraintlayout/core/widgets/j;->C1:I

    .line 30
    aput-object p1, v0, v1

    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 34
    iput v1, p0, Landroidx/constraintlayout/core/widgets/j;->C1:I

    .line 36
    :cond_2
    :goto_0
    return-void
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/constraintlayout/core/widgets/j;->C1:I

    .line 4
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/j;->B1:[Landroidx/constraintlayout/core/widgets/e;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public c(Landroidx/constraintlayout/core/widgets/f;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public l2(Ljava/util/ArrayList;ILandroidx/constraintlayout/core/widgets/analyzer/o;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/analyzer/o;",
            ">;I",
            "Landroidx/constraintlayout/core/widgets/analyzer/o;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget v2, p0, Landroidx/constraintlayout/core/widgets/j;->C1:I

    .line 5
    if-ge v1, v2, :cond_0

    .line 7
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/j;->B1:[Landroidx/constraintlayout/core/widgets/e;

    .line 9
    aget-object v2, v2, v1

    .line 11
    invoke-virtual {p3, v2}, Landroidx/constraintlayout/core/widgets/analyzer/o;->a(Landroidx/constraintlayout/core/widgets/e;)Z

    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    :goto_1
    iget v1, p0, Landroidx/constraintlayout/core/widgets/j;->C1:I

    .line 19
    if-ge v0, v1, :cond_1

    .line 21
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/j;->B1:[Landroidx/constraintlayout/core/widgets/e;

    .line 23
    aget-object v1, v1, v0

    .line 25
    invoke-static {v1, p2, p1, p3}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 28
    add-int/lit8 v0, v0, 0x1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    return-void
.end method

.method public m2(I)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Landroidx/constraintlayout/core/widgets/j;->C1:I

    .line 4
    const/4 v2, -0x1

    .line 5
    if-ge v0, v1, :cond_2

    .line 7
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/j;->B1:[Landroidx/constraintlayout/core/widgets/e;

    .line 9
    aget-object v1, v1, v0

    .line 11
    if-nez p1, :cond_0

    .line 13
    iget v3, v1, Landroidx/constraintlayout/core/widgets/e;->S0:I

    .line 15
    if-eq v3, v2, :cond_0

    .line 17
    return v3

    .line 18
    :cond_0
    const/4 v3, 0x1

    .line 19
    if-ne p1, v3, :cond_1

    .line 21
    iget v1, v1, Landroidx/constraintlayout/core/widgets/e;->T0:I

    .line 23
    if-eq v1, v2, :cond_1

    .line 25
    return v1

    .line 26
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    return v2
.end method

.method public n(Landroidx/constraintlayout/core/widgets/e;Ljava/util/HashMap;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/core/widgets/e;",
            "Ljava/util/HashMap<",
            "Landroidx/constraintlayout/core/widgets/e;",
            "Landroidx/constraintlayout/core/widgets/e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/constraintlayout/core/widgets/e;->n(Landroidx/constraintlayout/core/widgets/e;Ljava/util/HashMap;)V

    .line 4
    check-cast p1, Landroidx/constraintlayout/core/widgets/j;

    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Landroidx/constraintlayout/core/widgets/j;->C1:I

    .line 9
    iget v1, p1, Landroidx/constraintlayout/core/widgets/j;->C1:I

    .line 11
    :goto_0
    if-ge v0, v1, :cond_0

    .line 13
    iget-object v2, p1, Landroidx/constraintlayout/core/widgets/j;->B1:[Landroidx/constraintlayout/core/widgets/e;

    .line 15
    aget-object v2, v2, v0

    .line 17
    invoke-virtual {p2, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Landroidx/constraintlayout/core/widgets/e;

    .line 23
    invoke-virtual {p0, v2}, Landroidx/constraintlayout/core/widgets/j;->a(Landroidx/constraintlayout/core/widgets/e;)V

    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method
