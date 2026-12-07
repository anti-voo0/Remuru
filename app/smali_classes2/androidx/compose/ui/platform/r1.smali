.class public final Landroidx/compose/ui/platform/r1;
.super Ljava/lang/Object;
.source "HapticFeedback.android.kt"

# interfaces
.implements Lq0/a;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/ui/platform/r1;",
        "Lq0/a;",
        "Landroid/view/View;",
        "view",
        "<init>",
        "(Landroid/view/View;)V",
        "Lq0/b;",
        "hapticFeedbackType",
        "",
        "a",
        "(I)V",
        "Landroid/view/View;",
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


# static fields
.field public static final b:I = 0x8


# instance fields
.field private final a:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/r1;->a:Landroid/view/View;

    .line 6
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lq0/b;->b:Lq0/b$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    sget-object v1, Lq0/d;->a:Lq0/d;

    .line 8
    invoke-virtual {v1}, Lq0/d;->a()I

    .line 11
    move-result v2

    .line 12
    if-ne p1, v2, :cond_0

    .line 14
    const/16 p1, 0x10

    .line 16
    goto/16 :goto_0

    .line 18
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-virtual {v1}, Lq0/d;->b()I

    .line 24
    move-result v2

    .line 25
    if-ne p1, v2, :cond_1

    .line 27
    const/4 p1, 0x6

    .line 28
    goto/16 :goto_0

    .line 30
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-virtual {v1}, Lq0/d;->c()I

    .line 36
    move-result v2

    .line 37
    if-ne p1, v2, :cond_2

    .line 39
    const/16 p1, 0xd

    .line 41
    goto/16 :goto_0

    .line 43
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-virtual {v1}, Lq0/d;->d()I

    .line 49
    move-result v2

    .line 50
    if-ne p1, v2, :cond_3

    .line 52
    const/16 p1, 0x17

    .line 54
    goto/16 :goto_0

    .line 56
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    invoke-virtual {v1}, Lq0/d;->e()I

    .line 62
    move-result v2

    .line 63
    if-ne p1, v2, :cond_4

    .line 65
    const/4 p1, 0x3

    .line 66
    goto :goto_0

    .line 67
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    invoke-virtual {v1}, Lq0/d;->f()I

    .line 73
    move-result v2

    .line 74
    if-ne p1, v2, :cond_5

    .line 76
    const/4 p1, 0x0

    .line 77
    goto :goto_0

    .line 78
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    invoke-virtual {v1}, Lq0/d;->g()I

    .line 84
    move-result v2

    .line 85
    if-ne p1, v2, :cond_6

    .line 87
    const/16 p1, 0x11

    .line 89
    goto :goto_0

    .line 90
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    invoke-virtual {v1}, Lq0/d;->h()I

    .line 96
    move-result v2

    .line 97
    if-ne p1, v2, :cond_7

    .line 99
    const/16 p1, 0x1b

    .line 101
    goto :goto_0

    .line 102
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    invoke-virtual {v1}, Lq0/d;->i()I

    .line 108
    move-result v2

    .line 109
    if-ne p1, v2, :cond_8

    .line 111
    const/16 p1, 0x1a

    .line 113
    goto :goto_0

    .line 114
    :cond_8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    invoke-virtual {v1}, Lq0/d;->j()I

    .line 120
    move-result v2

    .line 121
    if-ne p1, v2, :cond_9

    .line 123
    const/16 p1, 0x9

    .line 125
    goto :goto_0

    .line 126
    :cond_9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    invoke-virtual {v1}, Lq0/d;->k()I

    .line 132
    move-result v2

    .line 133
    if-ne p1, v2, :cond_a

    .line 135
    const/16 p1, 0x16

    .line 137
    goto :goto_0

    .line 138
    :cond_a
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    invoke-virtual {v1}, Lq0/d;->l()I

    .line 144
    move-result v2

    .line 145
    if-ne p1, v2, :cond_b

    .line 147
    const/16 p1, 0x15

    .line 149
    goto :goto_0

    .line 150
    :cond_b
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    invoke-virtual {v1}, Lq0/d;->m()I

    .line 156
    move-result v0

    .line 157
    if-ne p1, v0, :cond_c

    .line 159
    const/4 p1, 0x1

    .line 160
    goto :goto_0

    .line 161
    :cond_c
    const/4 p1, -0x1

    .line 162
    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/platform/r1;->a:Landroid/view/View;

    .line 164
    invoke-static {v0, p1}, Landroidx/core/view/y1;->r1(Landroid/view/View;I)Z

    .line 167
    return-void
.end method
