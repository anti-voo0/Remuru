.class final Landroidx/compose/material3/pulltorefresh/i$a$a;
.super Ljava/lang/Object;
.source "PullToRefresh.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/pulltorefresh/i$a;->d(Landroidx/compose/foundation/layout/h0;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Ljava/lang/Boolean;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults$Indicator$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,755:1\n1282#2,6:756\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults$Indicator$1$1\n*L\n537#1:756,6\n*E\n"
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults$Indicator$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,755:1\n1282#2,6:756\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults$Indicator$1$1\n*L\n537#1:756,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:J

.field final synthetic b:Landroidx/compose/material3/pulltorefresh/s;


# direct methods
.method constructor <init>(JLandroidx/compose/material3/pulltorefresh/s;)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/material3/pulltorefresh/i$a$a;->a:J

    .line 3
    iput-object p3, p0, Landroidx/compose/material3/pulltorefresh/i$a$a;->b:Landroidx/compose/material3/pulltorefresh/s;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method public static d(Landroidx/compose/material3/pulltorefresh/s;)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/material3/pulltorefresh/s;->a()F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final h(Landroidx/compose/material3/pulltorefresh/s;)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/material3/pulltorefresh/s;->a()F

    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final e(ZLandroidx/compose/runtime/h0;I)V
    .locals 11
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p3, 0x6

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x2

    .line 14
    :goto_0
    or-int/2addr p3, v0

    .line 15
    :cond_1
    and-int/lit8 v0, p3, 0x13

    .line 17
    const/16 v1, 0x12

    .line 19
    const/4 v2, 0x0

    .line 20
    if-eq v0, v1, :cond_2

    .line 22
    const/4 v0, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    move v0, v2

    .line 25
    :goto_1
    and-int/lit8 v1, p3, 0x1

    .line 27
    invoke-interface {p2, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_8

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 39
    const-string v0, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous>.<anonymous> (PullToRefresh.kt:528)"

    .line 41
    const v1, -0x7b07a338

    .line 44
    const/4 v3, -0x1

    .line 45
    invoke-static {v1, p3, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 48
    :cond_3
    if-eqz p1, :cond_4

    .line 50
    const p1, -0x1dca1a97

    .line 53
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 56
    invoke-static {}, Landroidx/compose/material3/pulltorefresh/q;->r()F

    .line 59
    move-result v3

    .line 60
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 62
    invoke-static {}, Landroidx/compose/material3/pulltorefresh/q;->v()F

    .line 65
    move-result p3

    .line 66
    invoke-static {p1, p3}, Landroidx/compose/foundation/layout/u9;->w(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 69
    move-result-object v0

    .line 70
    iget-wide v1, p0, Landroidx/compose/material3/pulltorefresh/i$a$a;->a:J

    .line 72
    const/4 v6, 0x0

    .line 73
    const/4 v7, 0x0

    .line 74
    const-wide/16 v4, 0x0

    .line 76
    const/16 v9, 0x186

    .line 78
    const/16 v10, 0x38

    .line 80
    move-object v8, p2

    .line 81
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/ps;->F(Landroidx/compose/ui/g0;JFJIFLandroidx/compose/runtime/h0;II)V

    .line 84
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    move-object v8, p2

    .line 89
    const p1, -0x1dc66309

    .line 92
    invoke-interface {v8, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 95
    iget-object p1, p0, Landroidx/compose/material3/pulltorefresh/i$a$a;->b:Landroidx/compose/material3/pulltorefresh/s;

    .line 97
    invoke-interface {v8, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 100
    move-result p1

    .line 101
    iget-object p2, p0, Landroidx/compose/material3/pulltorefresh/i$a$a;->b:Landroidx/compose/material3/pulltorefresh/s;

    .line 103
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 106
    move-result-object p3

    .line 107
    if-nez p1, :cond_5

    .line 109
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 111
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 114
    move-result-object p1

    .line 115
    if-ne p3, p1, :cond_6

    .line 117
    :cond_5
    new-instance p3, Landroidx/compose/material3/pulltorefresh/h;

    .line 119
    invoke-direct {p3, p2}, Landroidx/compose/material3/pulltorefresh/h;-><init>(Landroidx/compose/material3/pulltorefresh/s;)V

    .line 122
    invoke-interface {v8, p3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 125
    :cond_6
    check-cast p3, Landroidx/compose/material3/internal/o2;

    .line 127
    iget-wide p1, p0, Landroidx/compose/material3/pulltorefresh/i$a$a;->a:J

    .line 129
    invoke-static {p3, p1, p2, v8, v2}, Landroidx/compose/material3/pulltorefresh/q;->q(Landroidx/compose/material3/internal/o2;JLandroidx/compose/runtime/h0;I)V

    .line 132
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 135
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 138
    move-result p1

    .line 139
    if-eqz p1, :cond_7

    .line 141
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 144
    :cond_7
    return-void

    .line 145
    :cond_8
    move-object v8, p2

    .line 146
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 149
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    move-result p1

    .line 7
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p3, Ljava/lang/Number;

    .line 11
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 14
    move-result p3

    .line 15
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/pulltorefresh/i$a$a;->e(ZLandroidx/compose/runtime/h0;I)V

    .line 18
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method
