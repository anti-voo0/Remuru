.class public final Landroidx/compose/foundation/text/selection/e3$d;
.super Ljava/lang/Object;
.source "SelectionManager.kt"

# interfaces
.implements Landroidx/compose/foundation/text/r6;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/e3;->x0(Z)Landroidx/compose/foundation/text/r6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager$handleDragObserver$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,1372:1\n278#2:1373\n278#2:1384\n72#3,5:1374\n72#3,5:1379\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager$handleDragObserver$1\n*L\n910#1:1373\n945#1:1384\n928#1:1374,5\n938#1:1379,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000c\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0008J\u000f\u0010\u0010\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0004\u00a8\u0006\u0013"
    }
    d2 = {
        "androidx/compose/foundation/text/selection/e3$d",
        "Landroidx/compose/foundation/text/r6;",
        "",
        "e",
        "()V",
        "Lo0/g;",
        "point",
        "a",
        "(J)V",
        "startPoint",
        "Landroidx/compose/foundation/text/selection/c1;",
        "selectionAdjustment",
        "c",
        "(JLandroidx/compose/foundation/text/selection/c1;)V",
        "delta",
        "b",
        "d",
        "onStop",
        "onCancel",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager$handleDragObserver$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,1372:1\n278#2:1373\n278#2:1384\n72#3,5:1374\n72#3,5:1379\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager$handleDragObserver$1\n*L\n910#1:1373\n945#1:1384\n928#1:1374,5\n938#1:1379,5\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:Landroidx/compose/foundation/text/selection/e3;


# direct methods
.method constructor <init>(ZLandroidx/compose/foundation/text/selection/e3;)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->a:Z

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method private final e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/selection/e3;->d1(Z)V

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/e3;->H(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/text/m4;)V

    .line 13
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 15
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/e3;->E(Landroidx/compose/foundation/text/selection/e3;Lo0/g;)V

    .line 18
    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 5

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->a:Z

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/e3;->t0()Lo0/g;

    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 14
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/e3;->b0()Lo0/g;

    .line 17
    move-result-object p1

    .line 18
    :goto_0
    if-eqz p1, :cond_7

    .line 20
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 22
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 25
    move-result-object p1

    .line 26
    if-nez p1, :cond_1

    .line 28
    goto :goto_3

    .line 29
    :cond_1
    iget-boolean p2, p0, Landroidx/compose/foundation/text/selection/e3$d;->a:Z

    .line 31
    if-eqz p2, :cond_2

    .line 33
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 36
    move-result-object p2

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 41
    move-result-object p2

    .line 42
    :goto_1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 44
    invoke-virtual {v0, p2}, Landroidx/compose/foundation/text/selection/e3;->P(Landroidx/compose/foundation/text/selection/w0$a;)Landroidx/compose/foundation/text/selection/t0;

    .line 47
    move-result-object p2

    .line 48
    if-nez p2, :cond_3

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    invoke-interface {p2}, Landroidx/compose/foundation/text/selection/t0;->O()Landroidx/compose/ui/layout/j0;

    .line 54
    move-result-object v0

    .line 55
    if-nez v0, :cond_4

    .line 57
    goto :goto_3

    .line 58
    :cond_4
    iget-boolean v1, p0, Landroidx/compose/foundation/text/selection/e3$d;->a:Z

    .line 60
    invoke-interface {p2, p1, v1}, Landroidx/compose/foundation/text/selection/t0;->h(Landroidx/compose/foundation/text/selection/w0;Z)J

    .line 63
    move-result-wide p1

    .line 64
    const-wide v1, 0x7fffffff7fffffffL

    .line 69
    and-long/2addr v1, p1

    .line 70
    const-wide v3, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 75
    cmp-long v1, v1, v3

    .line 77
    if-nez v1, :cond_5

    .line 79
    return-void

    .line 80
    :cond_5
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/d2;->a(J)J

    .line 83
    move-result-wide p1

    .line 84
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 86
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 89
    move-result-object v2

    .line 90
    invoke-interface {v2, v0, p1, p2}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 93
    move-result-wide p1

    .line 94
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 97
    move-result-object p1

    .line 98
    invoke-static {v1, p1}, Landroidx/compose/foundation/text/selection/e3;->E(Landroidx/compose/foundation/text/selection/e3;Lo0/g;)V

    .line 101
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 103
    iget-boolean p2, p0, Landroidx/compose/foundation/text/selection/e3$d;->a:Z

    .line 105
    if-eqz p2, :cond_6

    .line 107
    sget-object p2, Landroidx/compose/foundation/text/m4;->SelectionStart:Landroidx/compose/foundation/text/m4;

    .line 109
    goto :goto_2

    .line 110
    :cond_6
    sget-object p2, Landroidx/compose/foundation/text/m4;->SelectionEnd:Landroidx/compose/foundation/text/m4;

    .line 112
    :goto_2
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/e3;->H(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/text/m4;)V

    .line 115
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 117
    const/4 p2, 0x0

    .line 118
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/e3;->d1(Z)V

    .line 121
    :cond_7
    :goto_3
    return-void
.end method

.method public b(J)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/e3;->Z()Landroidx/compose/foundation/text/m4;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/e3;->Y()J

    .line 15
    move-result-wide v1

    .line 16
    invoke-static {v1, v2, p1, p2}, Lo0/g;->w(JJ)J

    .line 19
    move-result-wide p1

    .line 20
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/selection/e3;->G(Landroidx/compose/foundation/text/selection/e3;J)V

    .line 23
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 25
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/e3;->X()J

    .line 28
    move-result-wide p1

    .line 29
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/e3;->Y()J

    .line 34
    move-result-wide v0

    .line 35
    invoke-static {p1, p2, v0, v1}, Lo0/g;->w(JJ)J

    .line 38
    move-result-wide p1

    .line 39
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 41
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 44
    move-result-object v1

    .line 45
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 47
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/e3;->X()J

    .line 50
    move-result-wide v2

    .line 51
    iget-boolean v4, p0, Landroidx/compose/foundation/text/selection/e3$d;->a:Z

    .line 53
    sget-object v5, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 55
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/c1$a;->l()Landroidx/compose/foundation/text/selection/c1;

    .line 58
    move-result-object v5

    .line 59
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/e3;->n1(Lo0/g;JZLandroidx/compose/foundation/text/selection/c1;)Z

    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_1

    .line 65
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 67
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/selection/e3;->F(Landroidx/compose/foundation/text/selection/e3;J)V

    .line 70
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 72
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 74
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    invoke-static {}, Lo0/g;->c()J

    .line 80
    move-result-wide v0

    .line 81
    invoke-static {p1, v0, v1}, Landroidx/compose/foundation/text/selection/e3;->G(Landroidx/compose/foundation/text/selection/e3;J)V

    .line 84
    :cond_1
    :goto_0
    return-void
.end method

.method public c(JLandroidx/compose/foundation/text/selection/c1;)V
    .locals 4

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/e3;->Z()Landroidx/compose/foundation/text/m4;

    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 12
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 19
    iget-boolean p2, p0, Landroidx/compose/foundation/text/selection/e3$d;->a:Z

    .line 21
    if-eqz p2, :cond_1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 26
    move-result-object p2

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 31
    move-result-object p2

    .line 32
    :goto_0
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 34
    invoke-static {p3}, Landroidx/compose/foundation/text/selection/e3;->C(Landroidx/compose/foundation/text/selection/e3;)Landroidx/compose/foundation/text/selection/b4;

    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/b4;->y()Landroidx/collection/e1;

    .line 41
    move-result-object p3

    .line 42
    invoke-virtual {p2}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 45
    move-result-wide v0

    .line 46
    invoke-virtual {p3, v0, v1}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 49
    move-result-object p2

    .line 50
    if-eqz p2, :cond_4

    .line 52
    check-cast p2, Landroidx/compose/foundation/text/selection/t0;

    .line 54
    invoke-interface {p2}, Landroidx/compose/foundation/text/selection/t0;->O()Landroidx/compose/ui/layout/j0;

    .line 57
    move-result-object p3

    .line 58
    if-eqz p3, :cond_3

    .line 60
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/e3$d;->a:Z

    .line 62
    invoke-interface {p2, p1, v0}, Landroidx/compose/foundation/text/selection/t0;->h(Landroidx/compose/foundation/text/selection/w0;Z)J

    .line 65
    move-result-wide p1

    .line 66
    const-wide v0, 0x7fffffff7fffffffL

    .line 71
    and-long/2addr v0, p1

    .line 72
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 77
    cmp-long v0, v0, v2

    .line 79
    if-nez v0, :cond_2

    .line 81
    return-void

    .line 82
    :cond_2
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/d2;->a(J)J

    .line 85
    move-result-wide p1

    .line 86
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 88
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 91
    move-result-object v1

    .line 92
    invoke-interface {v1, p3, p1, p2}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 95
    move-result-wide p1

    .line 96
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/selection/e3;->F(Landroidx/compose/foundation/text/selection/e3;J)V

    .line 99
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$d;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 101
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 103
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    invoke-static {}, Lo0/g;->c()J

    .line 109
    move-result-wide p2

    .line 110
    invoke-static {p1, p2, p3}, Landroidx/compose/foundation/text/selection/e3;->G(Landroidx/compose/foundation/text/selection/e3;J)V

    .line 113
    return-void

    .line 114
    :cond_3
    const-string p1, "Current selectable should have layout coordinates."

    .line 116
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->j(Ljava/lang/String;)Ljava/lang/Void;

    .line 119
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 121
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 124
    throw p1

    .line 125
    :cond_4
    const-string p1, "SelectionRegistrar should contain the current selection\'s selectableIds"

    .line 127
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->j(Ljava/lang/String;)Ljava/lang/Void;

    .line 130
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 132
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 135
    throw p1
.end method

.method public d()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3$d;->e()V

    .line 4
    return-void
.end method

.method public onCancel()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3$d;->e()V

    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3$d;->e()V

    .line 4
    return-void
.end method
