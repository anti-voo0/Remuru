.class final Landroidx/constraintlayout/compose/e2$d$a;
.super Lkotlin/jvm/internal/Lambda;
.source "MotionLayout.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/e2$d;->d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/layout/j0;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/compose/ui/layout/j0;",
        "it",
        "",
        "d",
        "(Landroidx/compose/ui/layout/j0;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/constraintlayout/compose/e2;

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:[I

.field final synthetic e:Landroidx/compose/ui/node/h2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/node/h2<",
            "Lo0/j;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:[I

.field final synthetic g:Landroidx/compose/ui/node/h2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/node/h2<",
            "Lo0/j;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Lo0/j;",
            "Lo0/j;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/constraintlayout/compose/e2;Ljava/lang/String;[ILandroidx/compose/ui/node/h2;[ILandroidx/compose/ui/node/h2;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/compose/e2;",
            "Ljava/lang/String;",
            "[I",
            "Landroidx/compose/ui/node/h2<",
            "Lo0/j;",
            ">;[I",
            "Landroidx/compose/ui/node/h2<",
            "Lo0/j;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lo0/j;",
            "-",
            "Lo0/j;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/e2$d$a;->b:Landroidx/constraintlayout/compose/e2;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/e2$d$a;->c:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/e2$d$a;->d:[I

    .line 7
    iput-object p4, p0, Landroidx/constraintlayout/compose/e2$d$a;->e:Landroidx/compose/ui/node/h2;

    .line 9
    iput-object p5, p0, Landroidx/constraintlayout/compose/e2$d$a;->f:[I

    .line 11
    iput-object p6, p0, Landroidx/constraintlayout/compose/e2$d$a;->g:Landroidx/compose/ui/node/h2;

    .line 13
    iput-object p7, p0, Landroidx/constraintlayout/compose/e2$d$a;->h:Lkotlin/jvm/functions/Function2;

    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 19
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/j0;)V
    .locals 9

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/constraintlayout/compose/e2$d$a;->b:Landroidx/constraintlayout/compose/e2;

    .line 3
    invoke-static {p1}, Landroidx/constraintlayout/compose/e2;->a(Landroidx/constraintlayout/compose/e2;)Landroidx/constraintlayout/compose/g2;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroidx/constraintlayout/compose/g2;->I()Landroidx/constraintlayout/core/state/t;

    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2$d$a;->c:Ljava/lang/String;

    .line 13
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/state/t;->R(Ljava/lang/String;)Landroidx/constraintlayout/core/state/v;

    .line 16
    move-result-object p1

    .line 17
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->b:I

    .line 19
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2$d$a;->d:[I

    .line 21
    const/4 v2, 0x0

    .line 22
    aget v3, v1, v2

    .line 24
    const/4 v4, 0x3

    .line 25
    const/4 v5, 0x2

    .line 26
    const/4 v6, 0x1

    .line 27
    if-ne v0, v3, :cond_1

    .line 29
    iget v3, p1, Landroidx/constraintlayout/core/state/v;->c:I

    .line 31
    aget v7, v1, v6

    .line 33
    if-ne v3, v7, :cond_1

    .line 35
    iget v3, p1, Landroidx/constraintlayout/core/state/v;->d:I

    .line 37
    aget v7, v1, v5

    .line 39
    if-ne v3, v7, :cond_1

    .line 41
    iget v3, p1, Landroidx/constraintlayout/core/state/v;->e:I

    .line 43
    aget v7, v1, v4

    .line 45
    if-eq v3, v7, :cond_0

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move p1, v2

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_0
    aput v0, v1, v2

    .line 52
    iget v3, p1, Landroidx/constraintlayout/core/state/v;->c:I

    .line 54
    aput v3, v1, v6

    .line 56
    iget v7, p1, Landroidx/constraintlayout/core/state/v;->d:I

    .line 58
    aput v7, v1, v5

    .line 60
    iget p1, p1, Landroidx/constraintlayout/core/state/v;->e:I

    .line 62
    aput p1, v1, v4

    .line 64
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2$d$a;->e:Landroidx/compose/ui/node/h2;

    .line 66
    new-instance v8, Lo0/j;

    .line 68
    int-to-float v0, v0

    .line 69
    int-to-float v3, v3

    .line 70
    int-to-float v7, v7

    .line 71
    int-to-float p1, p1

    .line 72
    invoke-direct {v8, v0, v3, v7, p1}, Lo0/j;-><init>(FFFF)V

    .line 75
    invoke-virtual {v1, v8}, Landroidx/compose/ui/node/h2;->b(Ljava/lang/Object;)V

    .line 78
    move p1, v6

    .line 79
    :goto_1
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2$d$a;->b:Landroidx/constraintlayout/compose/e2;

    .line 81
    invoke-static {v0}, Landroidx/constraintlayout/compose/e2;->a(Landroidx/constraintlayout/compose/e2;)Landroidx/constraintlayout/compose/g2;

    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/g2;->I()Landroidx/constraintlayout/core/state/t;

    .line 88
    move-result-object v0

    .line 89
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2$d$a;->c:Ljava/lang/String;

    .line 91
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/t;->F(Ljava/lang/String;)Landroidx/constraintlayout/core/state/v;

    .line 94
    move-result-object v0

    .line 95
    iget v1, v0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 97
    iget-object v3, p0, Landroidx/constraintlayout/compose/e2$d$a;->f:[I

    .line 99
    aget v7, v3, v2

    .line 101
    if-ne v1, v7, :cond_3

    .line 103
    iget v7, v0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 105
    aget v8, v3, v6

    .line 107
    if-ne v7, v8, :cond_3

    .line 109
    iget v7, v0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 111
    aget v8, v3, v5

    .line 113
    if-ne v7, v8, :cond_3

    .line 115
    iget v7, v0, Landroidx/constraintlayout/core/state/v;->e:I

    .line 117
    aget v8, v3, v4

    .line 119
    if-eq v7, v8, :cond_2

    .line 121
    goto :goto_2

    .line 122
    :cond_2
    move v6, p1

    .line 123
    goto :goto_3

    .line 124
    :cond_3
    :goto_2
    aput v1, v3, v2

    .line 126
    iget p1, v0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 128
    aput p1, v3, v6

    .line 130
    iget v2, v0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 132
    aput v2, v3, v5

    .line 134
    iget v0, v0, Landroidx/constraintlayout/core/state/v;->e:I

    .line 136
    aput v0, v3, v4

    .line 138
    iget-object v3, p0, Landroidx/constraintlayout/compose/e2$d$a;->g:Landroidx/compose/ui/node/h2;

    .line 140
    new-instance v4, Lo0/j;

    .line 142
    int-to-float v1, v1

    .line 143
    int-to-float p1, p1

    .line 144
    int-to-float v2, v2

    .line 145
    int-to-float v0, v0

    .line 146
    invoke-direct {v4, v1, p1, v2, v0}, Lo0/j;-><init>(FFFF)V

    .line 149
    invoke-virtual {v3, v4}, Landroidx/compose/ui/node/h2;->b(Ljava/lang/Object;)V

    .line 152
    :goto_3
    if-eqz v6, :cond_6

    .line 154
    iget-object p1, p0, Landroidx/constraintlayout/compose/e2$d$a;->h:Lkotlin/jvm/functions/Function2;

    .line 156
    iget-object v0, p0, Landroidx/constraintlayout/compose/e2$d$a;->e:Landroidx/compose/ui/node/h2;

    .line 158
    invoke-virtual {v0}, Landroidx/compose/ui/node/h2;->a()Ljava/lang/Object;

    .line 161
    move-result-object v0

    .line 162
    check-cast v0, Lo0/j;

    .line 164
    if-nez v0, :cond_4

    .line 166
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 168
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 174
    move-result-object v0

    .line 175
    :cond_4
    iget-object v1, p0, Landroidx/constraintlayout/compose/e2$d$a;->g:Landroidx/compose/ui/node/h2;

    .line 177
    invoke-virtual {v1}, Landroidx/compose/ui/node/h2;->a()Ljava/lang/Object;

    .line 180
    move-result-object v1

    .line 181
    check-cast v1, Lo0/j;

    .line 183
    if-nez v1, :cond_5

    .line 185
    sget-object v1, Lo0/j;->e:Lo0/j$a;

    .line 187
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 193
    move-result-object v1

    .line 194
    :cond_5
    invoke-interface {p1, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    :cond_6
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/j0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/compose/e2$d$a;->d(Landroidx/compose/ui/layout/j0;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
