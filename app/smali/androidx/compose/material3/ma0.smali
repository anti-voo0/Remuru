.class public final Landroidx/compose/material3/ma0;
.super Ljava/lang/Object;
.source "Typography.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/ma0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\" \u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\"\u0018\u0010\u0002\u001a\u00020\u0003*\u00020\u00018AX\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/compose/material3/ka0;",
        "Lc0/f3;",
        "value",
        "Landroidx/compose/ui/text/v4;",
        "c",
        "(Landroidx/compose/material3/ka0;Lc0/f3;)Landroidx/compose/ui/text/v4;",
        "Landroidx/compose/runtime/g6;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "d",
        "()Landroidx/compose/runtime/g6;",
        "LocalTypography",
        "e",
        "(Lc0/f3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material3/ka0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/la0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/runtime/e9;

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v0, v2}, Landroidx/compose/runtime/r0;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    sput-object v1, Landroidx/compose/material3/ma0;->a:Landroidx/compose/runtime/g6;

    .line 14
    return-void
.end method

.method public static synthetic a()Landroidx/compose/material3/ka0;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/material3/ma0;->b()Landroidx/compose/material3/ka0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final b()Landroidx/compose/material3/ka0;
    .locals 18

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/ka0;

    .line 3
    const/16 v16, 0x7fff

    .line 5
    const/16 v17, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x0

    .line 16
    const/4 v10, 0x0

    .line 17
    const/4 v11, 0x0

    .line 18
    const/4 v12, 0x0

    .line 19
    const/4 v13, 0x0

    .line 20
    const/4 v14, 0x0

    .line 21
    const/4 v15, 0x0

    .line 22
    invoke-direct/range {v0 .. v17}, Landroidx/compose/material3/ka0;-><init>(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    return-object v0
.end method

.method public static final c(Landroidx/compose/material3/ka0;Lc0/f3;)Landroidx/compose/ui/text/v4;
    .locals 1
    .param p0    # Landroidx/compose/material3/ka0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lc0/f3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/ma0$a;->a:[I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 9
    packed-switch p1, :pswitch_data_0

    .line 12
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 14
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 17
    throw p0

    .line 18
    :pswitch_0
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->B()Landroidx/compose/ui/text/v4;

    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_1
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->z()Landroidx/compose/ui/text/v4;

    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :pswitch_2
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->x()Landroidx/compose/ui/text/v4;

    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :pswitch_3
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->j()Landroidx/compose/ui/text/v4;

    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :pswitch_4
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->h()Landroidx/compose/ui/text/v4;

    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :pswitch_5
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->f()Landroidx/compose/ui/text/v4;

    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :pswitch_6
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->H()Landroidx/compose/ui/text/v4;

    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :pswitch_7
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->F()Landroidx/compose/ui/text/v4;

    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :pswitch_8
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->D()Landroidx/compose/ui/text/v4;

    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :pswitch_9
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->v()Landroidx/compose/ui/text/v4;

    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :pswitch_a
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->t()Landroidx/compose/ui/text/v4;

    .line 71
    move-result-object p0

    .line 72
    return-object p0

    .line 73
    :pswitch_b
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->r()Landroidx/compose/ui/text/v4;

    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :pswitch_c
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->p()Landroidx/compose/ui/text/v4;

    .line 81
    move-result-object p0

    .line 82
    return-object p0

    .line 83
    :pswitch_d
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->n()Landroidx/compose/ui/text/v4;

    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :pswitch_e
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->l()Landroidx/compose/ui/text/v4;

    .line 91
    move-result-object p0

    .line 92
    return-object p0

    .line 93
    :pswitch_f
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->A()Landroidx/compose/ui/text/v4;

    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    :pswitch_10
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->y()Landroidx/compose/ui/text/v4;

    .line 101
    move-result-object p0

    .line 102
    return-object p0

    .line 103
    :pswitch_11
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->w()Landroidx/compose/ui/text/v4;

    .line 106
    move-result-object p0

    .line 107
    return-object p0

    .line 108
    :pswitch_12
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->i()Landroidx/compose/ui/text/v4;

    .line 111
    move-result-object p0

    .line 112
    return-object p0

    .line 113
    :pswitch_13
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->g()Landroidx/compose/ui/text/v4;

    .line 116
    move-result-object p0

    .line 117
    return-object p0

    .line 118
    :pswitch_14
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->e()Landroidx/compose/ui/text/v4;

    .line 121
    move-result-object p0

    .line 122
    return-object p0

    .line 123
    :pswitch_15
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->G()Landroidx/compose/ui/text/v4;

    .line 126
    move-result-object p0

    .line 127
    return-object p0

    .line 128
    :pswitch_16
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->E()Landroidx/compose/ui/text/v4;

    .line 131
    move-result-object p0

    .line 132
    return-object p0

    .line 133
    :pswitch_17
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->C()Landroidx/compose/ui/text/v4;

    .line 136
    move-result-object p0

    .line 137
    return-object p0

    .line 138
    :pswitch_18
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->u()Landroidx/compose/ui/text/v4;

    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :pswitch_19
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->s()Landroidx/compose/ui/text/v4;

    .line 146
    move-result-object p0

    .line 147
    return-object p0

    .line 148
    :pswitch_1a
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->q()Landroidx/compose/ui/text/v4;

    .line 151
    move-result-object p0

    .line 152
    return-object p0

    .line 153
    :pswitch_1b
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->o()Landroidx/compose/ui/text/v4;

    .line 156
    move-result-object p0

    .line 157
    return-object p0

    .line 158
    :pswitch_1c
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->m()Landroidx/compose/ui/text/v4;

    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :pswitch_1d
    invoke-virtual {p0}, Landroidx/compose/material3/ka0;->k()Landroidx/compose/ui/text/v4;

    .line 166
    move-result-object p0

    .line 167
    return-object p0

    .line 9
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final d()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material3/ka0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/ma0;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final e(Lc0/f3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;
    .locals 3
    .param p0    # Lc0/f3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/j6;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getValue"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.<get-value> (Typography.kt:524)"

    .line 10
    const v2, -0x3e879211

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/ka0;

    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1, p0}, Landroidx/compose/material3/ma0;->c(Landroidx/compose/material3/ka0;Lc0/f3;)Landroidx/compose/ui/text/v4;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method
