.class public final Landroidx/compose/ui/platform/f2$a;
.super Ljava/lang/Object;
.source "AndroidComposeView.android.kt"

# interfaces
.implements Landroid/view/GestureDetector$OnGestureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/f2;-><init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\t*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0006J1\u0010\u0010\u001a\u00020\u00042\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\tJ1\u0010\u0015\u001a\u00020\u00042\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0011\u00a8\u0006\u0016"
    }
    d2 = {
        "androidx/compose/ui/platform/f2$a",
        "Landroid/view/GestureDetector$OnGestureListener;",
        "Landroid/view/MotionEvent;",
        "e",
        "",
        "onDown",
        "(Landroid/view/MotionEvent;)Z",
        "",
        "onShowPress",
        "(Landroid/view/MotionEvent;)V",
        "onSingleTapUp",
        "e1",
        "e2",
        "",
        "distanceX",
        "distanceY",
        "onScroll",
        "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z",
        "onLongPress",
        "velocityX",
        "velocityY",
        "onFling",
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
.field final synthetic a:Landroidx/compose/ui/platform/f2;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/f2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/f2$a;->a:Landroidx/compose/ui/platform/f2;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onDown(Landroid/view/MotionEvent;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 3

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/platform/f2$a;->a:Landroidx/compose/ui/platform/f2;

    .line 3
    invoke-static {p1}, Landroidx/compose/ui/platform/f2;->a(Landroidx/compose/ui/platform/f2;)Z

    .line 6
    move-result p1

    .line 7
    const/4 p2, 0x1

    .line 8
    if-eqz p1, :cond_0

    .line 10
    return p2

    .line 11
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/platform/f2$a;->a:Landroidx/compose/ui/platform/f2;

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/platform/f2;->d()I

    .line 16
    move-result p1

    .line 17
    sget-object v0, Ls0/d;->b:Ls0/d$a;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Ls0/d;->b()I

    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    if-ne p1, v1, :cond_2

    .line 29
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 32
    move-result p1

    .line 33
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    .line 36
    move-result p4

    .line 37
    cmpl-float p1, p1, p4

    .line 39
    if-lez p1, :cond_4

    .line 41
    cmpl-float p1, p3, v2

    .line 43
    if-lez p1, :cond_1

    .line 45
    sget-object p1, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 47
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Landroidx/compose/ui/focus/h;->e()I

    .line 53
    move-result p1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    sget-object p1, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {}, Landroidx/compose/ui/focus/h;->f()I

    .line 63
    move-result p1

    .line 64
    :goto_0
    iget-object p3, p0, Landroidx/compose/ui/platform/f2$a;->a:Landroidx/compose/ui/platform/f2;

    .line 66
    invoke-static {p3}, Landroidx/compose/ui/platform/f2;->b(Landroidx/compose/ui/platform/f2;)Lkotlin/jvm/functions/Function1;

    .line 69
    move-result-object p3

    .line 70
    invoke-static {p1}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 73
    move-result-object p1

    .line 74
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    iget-object p1, p0, Landroidx/compose/ui/platform/f2$a;->a:Landroidx/compose/ui/platform/f2;

    .line 80
    invoke-virtual {p1}, Landroidx/compose/ui/platform/f2;->d()I

    .line 83
    move-result p1

    .line 84
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    invoke-static {}, Ls0/d;->c()I

    .line 90
    move-result v0

    .line 91
    if-ne p1, v0, :cond_4

    .line 93
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    .line 96
    move-result p1

    .line 97
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 100
    move-result p3

    .line 101
    cmpl-float p1, p1, p3

    .line 103
    if-lez p1, :cond_4

    .line 105
    cmpl-float p1, p4, v2

    .line 107
    if-lez p1, :cond_3

    .line 109
    sget-object p1, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 111
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    invoke-static {}, Landroidx/compose/ui/focus/h;->e()I

    .line 117
    move-result p1

    .line 118
    goto :goto_1

    .line 119
    :cond_3
    sget-object p1, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 121
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    invoke-static {}, Landroidx/compose/ui/focus/h;->f()I

    .line 127
    move-result p1

    .line 128
    :goto_1
    iget-object p3, p0, Landroidx/compose/ui/platform/f2$a;->a:Landroidx/compose/ui/platform/f2;

    .line 130
    invoke-static {p3}, Landroidx/compose/ui/platform/f2;->b(Landroidx/compose/ui/platform/f2;)Lkotlin/jvm/functions/Function1;

    .line 133
    move-result-object p3

    .line 134
    invoke-static {p1}, Landroidx/compose/ui/focus/h;->i(I)Landroidx/compose/ui/focus/h;

    .line 137
    move-result-object p1

    .line 138
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    :cond_4
    :goto_2
    return p2
.end method

.method public onLongPress(Landroid/view/MotionEvent;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public onScroll(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public onShowPress(Landroid/view/MotionEvent;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public onSingleTapUp(Landroid/view/MotionEvent;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method
