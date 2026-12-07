.class final Landroidx/compose/material3/ag$c;
.super Ljava/lang/Object;
.source "ExposedDropdownMenu.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ag;->C(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/e5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/input/key/c;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Z

.field final synthetic d:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/e5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ag$c;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/ag$c;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/ag$c;->c:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/ag$c;->d:Landroidx/compose/runtime/e5;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;
    .locals 5

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/material3/ag;->z(Landroid/view/KeyEvent;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/compose/material3/ag$c;->a:Ljava/lang/String;

    .line 9
    sget-object v1, Landroidx/compose/material3/ef;->b:Landroidx/compose/material3/ef$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/material3/ef;->a()Ljava/lang/String;

    .line 17
    move-result-object v1

    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 24
    iget-object v0, p0, Landroidx/compose/material3/ag$c;->b:Lkotlin/jvm/functions/Function0;

    .line 26
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {p1}, Landroidx/compose/material3/ag;->A(Landroid/view/KeyEvent;)Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 36
    iget-object p1, p0, Landroidx/compose/material3/ag$c;->b:Lkotlin/jvm/functions/Function0;

    .line 38
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 41
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 43
    return-object p1

    .line 44
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/compose/material3/ag$c;->a:Ljava/lang/String;

    .line 46
    sget-object v1, Landroidx/compose/material3/ef;->b:Landroidx/compose/material3/ef$a;

    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-static {}, Landroidx/compose/material3/ef;->a()Ljava/lang/String;

    .line 54
    move-result-object v1

    .line 55
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_3

    .line 61
    iget-boolean v0, p0, Landroidx/compose/material3/ag$c;->c:Z

    .line 63
    if-eqz v0, :cond_3

    .line 65
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 68
    move-result v0

    .line 69
    invoke-static {v0}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 72
    move-result-wide v0

    .line 73
    sget-object v2, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 75
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    invoke-static {}, Landroidx/compose/ui/input/key/b;->J3()J

    .line 81
    move-result-wide v3

    .line 82
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 85
    move-result v0

    .line 86
    if-nez v0, :cond_2

    .line 88
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 91
    move-result v0

    .line 92
    invoke-static {v0}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 95
    move-result-wide v0

    .line 96
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 102
    move-result-wide v3

    .line 103
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_2

    .line 109
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 112
    move-result p1

    .line 113
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 116
    move-result-wide v0

    .line 117
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 123
    move-result-wide v2

    .line 124
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 127
    move-result p1

    .line 128
    if-eqz p1, :cond_3

    .line 130
    :cond_2
    iget-object p1, p0, Landroidx/compose/material3/ag$c;->d:Landroidx/compose/runtime/e5;

    .line 132
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 134
    invoke-interface {p1, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 137
    return-object v0

    .line 138
    :cond_3
    iget-object p1, p0, Landroidx/compose/material3/ag$c;->d:Landroidx/compose/runtime/e5;

    .line 140
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 142
    invoke-interface {p1, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 145
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/input/key/c;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/input/key/c;->h()Landroid/view/KeyEvent;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/material3/ag$c;->d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
