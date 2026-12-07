.class public final Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;
.super Ljava/lang/Object;
.source "AndroidViewHolder.android.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/viewinterop/AndroidViewHolder;-><init>(Landroid/content/Context;Landroidx/compose/runtime/m0;ILandroidx/compose/ui/input/nestedscroll/b;Landroid/view/View;Landroidx/compose/ui/node/z1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0005J)\u0010\u000f\u001a\u00020\u000e*\u00020\u00082\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u0002*\u00020\u00112\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J)\u0010\u0015\u001a\u00020\u0002*\u00020\u00112\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J)\u0010\u0016\u001a\u00020\u0002*\u00020\u00112\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0002*\u00020\u00112\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0014\u00a8\u0006\u0018"
    }
    d2 = {
        "androidx/compose/ui/viewinterop/AndroidViewHolder$h",
        "Landroidx/compose/ui/layout/f1;",
        "",
        "height",
        "g",
        "(I)I",
        "width",
        "f",
        "Landroidx/compose/ui/layout/h1;",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "a",
        "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/layout/b0;",
        "Landroidx/compose/ui/layout/a0;",
        "c",
        "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I",
        "e",
        "b",
        "d",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

.field final synthetic b:Landroidx/compose/ui/node/l0;


# direct methods
.method constructor <init>(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroidx/compose/ui/node/l0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->b:Landroidx/compose/ui/node/l0;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method private final f(I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    move-result-object v1

    .line 7
    iget v1, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v0, v2, p1, v1}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->z(Landroidx/compose/ui/viewinterop/AndroidViewHolder;III)I

    .line 13
    move-result p1

    .line 14
    invoke-static {v2, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 17
    move-result v1

    .line 18
    invoke-virtual {v0, p1, v1}, Landroid/view/View;->measure(II)V

    .line 21
    iget-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 23
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method private final g(I)I
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 7
    move-result v2

    .line 8
    iget-object v3, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 10
    invoke-virtual {v3}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 13
    move-result-object v4

    .line 14
    iget v4, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 16
    invoke-static {v3, v1, p1, v4}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->z(Landroidx/compose/ui/viewinterop/AndroidViewHolder;III)I

    .line 19
    move-result p1

    .line 20
    invoke-virtual {v0, v2, p1}, Landroid/view/View;->measure(II)V

    .line 23
    iget-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 28
    move-result p1

    .line 29
    return p1
.end method


# virtual methods
.method public a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;J)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 3
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    move-result p2

    .line 7
    if-nez p2, :cond_0

    .line 9
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 12
    move-result v1

    .line 13
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 16
    move-result v2

    .line 17
    sget-object v4, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h$a;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder$h$a;

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v5, 0x4

    .line 22
    move-object v0, p1

    .line 23
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    move-object v0, p1

    .line 29
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 32
    move-result p1

    .line 33
    const/4 p2, 0x0

    .line 34
    if-eqz p1, :cond_1

    .line 36
    iget-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 38
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 41
    move-result-object p1

    .line 42
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 45
    move-result v1

    .line 46
    invoke-virtual {p1, v1}, Landroid/view/View;->setMinimumWidth(I)V

    .line 49
    :cond_1
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_2

    .line 55
    iget-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 57
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 60
    move-result-object p1

    .line 61
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 64
    move-result p2

    .line 65
    invoke-virtual {p1, p2}, Landroid/view/View;->setMinimumHeight(I)V

    .line 68
    :cond_2
    iget-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 70
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 73
    move-result p2

    .line 74
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 77
    move-result v1

    .line 78
    iget-object v2, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 80
    invoke-virtual {v2}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 83
    move-result-object v2

    .line 84
    iget v2, v2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 86
    invoke-static {p1, p2, v1, v2}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->z(Landroidx/compose/ui/viewinterop/AndroidViewHolder;III)I

    .line 89
    move-result p2

    .line 90
    iget-object v1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 92
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 95
    move-result v2

    .line 96
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 99
    move-result p3

    .line 100
    iget-object p4, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 102
    invoke-virtual {p4}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 105
    move-result-object p4

    .line 106
    iget p4, p4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 108
    invoke-static {v1, v2, p3, p4}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->z(Landroidx/compose/ui/viewinterop/AndroidViewHolder;III)I

    .line 111
    move-result p3

    .line 112
    invoke-virtual {p1, p2, p3}, Landroid/view/View;->measure(II)V

    .line 115
    iget-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 117
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 120
    move-result v1

    .line 121
    iget-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 123
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 126
    move-result v2

    .line 127
    new-instance v4, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h$b;

    .line 129
    iget-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->a:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 131
    iget-object p2, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->b:Landroidx/compose/ui/node/l0;

    .line 133
    invoke-direct {v4, p1, p2}, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h$b;-><init>(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroidx/compose/ui/node/l0;)V

    .line 136
    const/4 v6, 0x0

    .line 137
    const/4 v3, 0x0

    .line 138
    const/4 v5, 0x4

    .line 139
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 142
    move-result-object p1

    .line 143
    return-object p1
.end method

.method public b(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/b0;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;I)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->f(I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public c(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/b0;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;I)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->g(I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public d(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/b0;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;I)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->f(I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public e(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/b0;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;I)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3}, Landroidx/compose/ui/viewinterop/AndroidViewHolder$h;->g(I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method
