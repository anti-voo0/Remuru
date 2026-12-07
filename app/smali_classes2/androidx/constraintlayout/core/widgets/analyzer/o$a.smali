.class Landroidx/constraintlayout/core/widgets/analyzer/o$a;
.super Ljava/lang/Object;
.source "WidgetGroup.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/widgets/analyzer/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/constraintlayout/core/widgets/e;",
            ">;"
        }
    .end annotation
.end field

.field b:I

.field c:I

.field d:I

.field e:I

.field f:I

.field g:I


# direct methods
.method constructor <init>(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/e;I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 6
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->a:Ljava/lang/ref/WeakReference;

    .line 11
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 13
    invoke-virtual {p2, v0}, Landroidx/constraintlayout/core/e;->M(Ljava/lang/Object;)I

    .line 16
    move-result v0

    .line 17
    iput v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->b:I

    .line 19
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 21
    invoke-virtual {p2, v0}, Landroidx/constraintlayout/core/e;->M(Ljava/lang/Object;)I

    .line 24
    move-result v0

    .line 25
    iput v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->c:I

    .line 27
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 29
    invoke-virtual {p2, v0}, Landroidx/constraintlayout/core/e;->M(Ljava/lang/Object;)I

    .line 32
    move-result v0

    .line 33
    iput v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->d:I

    .line 35
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 37
    invoke-virtual {p2, v0}, Landroidx/constraintlayout/core/e;->M(Ljava/lang/Object;)I

    .line 40
    move-result v0

    .line 41
    iput v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->e:I

    .line 43
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/e;->U:Landroidx/constraintlayout/core/widgets/d;

    .line 45
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/e;->M(Ljava/lang/Object;)I

    .line 48
    move-result p1

    .line 49
    iput p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->f:I

    .line 51
    iput p3, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->g:I

    .line 53
    return-void
.end method


# virtual methods
.method public a()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->a:Ljava/lang/ref/WeakReference;

    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Landroidx/constraintlayout/core/widgets/e;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    iget v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->b:I

    .line 14
    iget v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->c:I

    .line 16
    iget v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->d:I

    .line 18
    iget v5, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->e:I

    .line 20
    iget v6, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->f:I

    .line 22
    iget v7, p0, Landroidx/constraintlayout/core/widgets/analyzer/o$a;->g:I

    .line 24
    invoke-virtual/range {v1 .. v7}, Landroidx/constraintlayout/core/widgets/e;->q1(IIIIII)V

    .line 27
    :cond_0
    return-void
.end method
