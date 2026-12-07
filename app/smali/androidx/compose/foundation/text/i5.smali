.class public final Landroidx/compose/foundation/text/i5;
.super Ljava/lang/Object;
.source "KeyboardActionRunner.kt"

# interfaces
.implements Landroidx/compose/foundation/text/j5;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00178\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u0018\u0010\u001a\"\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/compose/foundation/text/i5;",
        "Landroidx/compose/foundation/text/j5;",
        "Landroidx/compose/ui/platform/v4;",
        "keyboardController",
        "<init>",
        "(Landroidx/compose/ui/platform/v4;)V",
        "Landroidx/compose/ui/text/input/t;",
        "imeAction",
        "",
        "b",
        "(I)Z",
        "e",
        "",
        "a",
        "(I)V",
        "Landroidx/compose/ui/platform/v4;",
        "Landroidx/compose/foundation/text/k5;",
        "Landroidx/compose/foundation/text/k5;",
        "d",
        "()Landroidx/compose/foundation/text/k5;",
        "g",
        "(Landroidx/compose/foundation/text/k5;)V",
        "keyboardActions",
        "Landroidx/compose/ui/focus/s;",
        "c",
        "Landroidx/compose/ui/focus/s;",
        "()Landroidx/compose/ui/focus/s;",
        "f",
        "(Landroidx/compose/ui/focus/s;)V",
        "focusManager",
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


# static fields
.field public static final d:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/platform/v4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field public b:Landroidx/compose/foundation/text/k5;

.field public c:Landroidx/compose/ui/focus/s;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/platform/v4;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/platform/v4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/i5;->a:Landroidx/compose/ui/platform/v4;

    .line 6
    return-void
.end method

.method private final b(I)Z
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/text/input/t;->d()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne p1, v1, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/text/i5;->c()Landroidx/compose/ui/focus/s;

    .line 16
    move-result-object p1

    .line 17
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/ui/focus/h;->e()I

    .line 25
    move-result v0

    .line 26
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/s;->c(I)Z

    .line 29
    return v2

    .line 30
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/text/input/t;->f()I

    .line 36
    move-result v1

    .line 37
    if-ne p1, v1, :cond_1

    .line 39
    invoke-virtual {p0}, Landroidx/compose/foundation/text/i5;->c()Landroidx/compose/ui/focus/s;

    .line 42
    move-result-object p1

    .line 43
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Landroidx/compose/ui/focus/h;->f()I

    .line 51
    move-result v0

    .line 52
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/s;->c(I)Z

    .line 55
    return v2

    .line 56
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    invoke-static {}, Landroidx/compose/ui/text/input/t;->b()I

    .line 62
    move-result v0

    .line 63
    const/4 v1, 0x0

    .line 64
    if-ne p1, v0, :cond_2

    .line 66
    iget-object p1, p0, Landroidx/compose/foundation/text/i5;->a:Landroidx/compose/ui/platform/v4;

    .line 68
    if-eqz p1, :cond_2

    .line 70
    invoke-interface {p1}, Landroidx/compose/ui/platform/v4;->c()V

    .line 73
    return v2

    .line 74
    :cond_2
    return v1
.end method


# virtual methods
.method public a(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/i5;->b(I)Z

    .line 4
    return-void
.end method

.method public final c()Landroidx/compose/ui/focus/s;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/i5;->c:Landroidx/compose/ui/focus/s;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "focusManager"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final d()Landroidx/compose/foundation/text/k5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/i5;->b:Landroidx/compose/foundation/text/k5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "keyboardActions"

    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method public final e(I)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/text/input/t;->b()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    invoke-virtual {p0}, Landroidx/compose/foundation/text/i5;->d()Landroidx/compose/foundation/text/k5;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/foundation/text/k5;->b()Lkotlin/jvm/functions/Function1;

    .line 19
    move-result-object v0

    .line 20
    goto/16 :goto_1

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/ui/text/input/t;->c()I

    .line 28
    move-result v1

    .line 29
    if-ne p1, v1, :cond_1

    .line 31
    invoke-virtual {p0}, Landroidx/compose/foundation/text/i5;->d()Landroidx/compose/foundation/text/k5;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroidx/compose/foundation/text/k5;->c()Lkotlin/jvm/functions/Function1;

    .line 38
    move-result-object v0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/compose/ui/text/input/t;->d()I

    .line 46
    move-result v1

    .line 47
    if-ne p1, v1, :cond_2

    .line 49
    invoke-virtual {p0}, Landroidx/compose/foundation/text/i5;->d()Landroidx/compose/foundation/text/k5;

    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Landroidx/compose/foundation/text/k5;->d()Lkotlin/jvm/functions/Function1;

    .line 56
    move-result-object v0

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    invoke-static {}, Landroidx/compose/ui/text/input/t;->f()I

    .line 64
    move-result v1

    .line 65
    if-ne p1, v1, :cond_3

    .line 67
    invoke-virtual {p0}, Landroidx/compose/foundation/text/i5;->d()Landroidx/compose/foundation/text/k5;

    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Landroidx/compose/foundation/text/k5;->e()Lkotlin/jvm/functions/Function1;

    .line 74
    move-result-object v0

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    invoke-static {}, Landroidx/compose/ui/text/input/t;->g()I

    .line 82
    move-result v1

    .line 83
    if-ne p1, v1, :cond_4

    .line 85
    invoke-virtual {p0}, Landroidx/compose/foundation/text/i5;->d()Landroidx/compose/foundation/text/k5;

    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Landroidx/compose/foundation/text/k5;->f()Lkotlin/jvm/functions/Function1;

    .line 92
    move-result-object v0

    .line 93
    goto :goto_1

    .line 94
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    invoke-static {}, Landroidx/compose/ui/text/input/t;->h()I

    .line 100
    move-result v1

    .line 101
    if-ne p1, v1, :cond_5

    .line 103
    invoke-virtual {p0}, Landroidx/compose/foundation/text/i5;->d()Landroidx/compose/foundation/text/k5;

    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Landroidx/compose/foundation/text/k5;->g()Lkotlin/jvm/functions/Function1;

    .line 110
    move-result-object v0

    .line 111
    goto :goto_1

    .line 112
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    .line 118
    move-result v1

    .line 119
    if-ne p1, v1, :cond_6

    .line 121
    goto :goto_0

    .line 122
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    invoke-static {}, Landroidx/compose/ui/text/input/t;->e()I

    .line 128
    move-result v0

    .line 129
    if-ne p1, v0, :cond_8

    .line 131
    :goto_0
    const/4 v0, 0x0

    .line 132
    :goto_1
    if-eqz v0, :cond_7

    .line 134
    invoke-interface {v0, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    const/4 p1, 0x1

    .line 138
    return p1

    .line 139
    :cond_7
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/i5;->b(I)Z

    .line 142
    move-result p1

    .line 143
    return p1

    .line 144
    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 146
    const-string v0, "invalid ImeAction"

    .line 148
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 151
    throw p1
.end method

.method public final f(Landroidx/compose/ui/focus/s;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/i5;->c:Landroidx/compose/ui/focus/s;

    .line 3
    return-void
.end method

.method public final g(Landroidx/compose/foundation/text/k5;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/k5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/i5;->b:Landroidx/compose/foundation/text/k5;

    .line 3
    return-void
.end method
