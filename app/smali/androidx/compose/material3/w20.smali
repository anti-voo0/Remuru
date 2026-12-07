.class public final Landroidx/compose/material3/w20;
.super Landroidx/compose/ui/g0$d;
.source "TabRow.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabIndicatorOffsetNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1427:1\n1#2:1428\n55#3:1429\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabIndicatorOffsetNode\n*L\n741#1:1429\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ#\u0010\u0016\u001a\u00020\u0015*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R.\u0010\u0006\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR\"\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'\"\u0004\u0008(\u0010)R(\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-\"\u0004\u0008.\u0010/R$\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u000201\u0018\u0001008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R$\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u000201\u0018\u0001008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u00103R\u0018\u00109\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u00108\u00a8\u0006<"
    }
    d2 = {
        "Landroidx/compose/material3/w20;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/runtime/d9;",
        "",
        "Landroidx/compose/material3/f30;",
        "tabPositionsState",
        "",
        "selectedTabIndex",
        "",
        "followContentSize",
        "Landroidx/compose/animation/core/z0;",
        "Landroidx/compose/ui/unit/i;",
        "animationSpec",
        "<init>",
        "(Landroidx/compose/runtime/d9;IZLandroidx/compose/animation/core/z0;)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "p",
        "Landroidx/compose/runtime/d9;",
        "lc",
        "()Landroidx/compose/runtime/d9;",
        "rc",
        "(Landroidx/compose/runtime/d9;)V",
        "q",
        "I",
        "kc",
        "()I",
        "qc",
        "(I)V",
        "r",
        "Z",
        "jc",
        "()Z",
        "pc",
        "(Z)V",
        "s",
        "Landroidx/compose/animation/core/z0;",
        "ic",
        "()Landroidx/compose/animation/core/z0;",
        "oc",
        "(Landroidx/compose/animation/core/z0;)V",
        "Landroidx/compose/animation/core/c;",
        "Landroidx/compose/animation/core/r;",
        "t",
        "Landroidx/compose/animation/core/c;",
        "offsetAnimatable",
        "u",
        "widthAnimatable",
        "v",
        "Landroidx/compose/ui/unit/i;",
        "initialOffset",
        "w",
        "initialWidth",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabIndicatorOffsetNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1427:1\n1#2:1428\n55#3:1429\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabIndicatorOffsetNode\n*L\n741#1:1429\n*E\n"
    }
.end annotation


# static fields
.field public static final x:I = 0x8


# instance fields
.field private p:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "+",
            "Ljava/util/List<",
            "Landroidx/compose/material3/f30;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:I

.field private r:Z

.field private s:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/i;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Landroidx/compose/ui/unit/i;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private u:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Landroidx/compose/ui/unit/i;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private v:Landroidx/compose/ui/unit/i;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:Landroidx/compose/ui/unit/i;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/d9;IZLandroidx/compose/animation/core/z0;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/d9;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Ljava/util/List<",
            "Landroidx/compose/material3/f30;",
            ">;>;IZ",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/i;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/w20;->p:Landroidx/compose/runtime/d9;

    .line 6
    iput p2, p0, Landroidx/compose/material3/w20;->q:I

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/w20;->r:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/w20;->s:Landroidx/compose/animation/core/z0;

    .line 12
    return-void
.end method

.method public static gc(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic hc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;FLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/w20;->nc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;FLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final mc(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final nc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;FLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-interface {p1, p2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 4
    move-result v2

    .line 5
    const/4 v5, 0x4

    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v1, p0

    .line 10
    move-object v0, p3

    .line 11
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method


# virtual methods
.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 18
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/w20;->p:Landroidx/compose/runtime/d9;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/util/List;

    .line 11
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    new-instance v5, Landroidx/compose/material3/u20;

    .line 19
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v6, 0x4

    .line 26
    const/4 v7, 0x0

    .line 27
    move-object/from16 v1, p1

    .line 29
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 32
    move-result-object v1

    .line 33
    return-object v1

    .line 34
    :cond_0
    move-object/from16 v1, p1

    .line 36
    iget-boolean v2, v0, Landroidx/compose/material3/w20;->r:Z

    .line 38
    if-eqz v2, :cond_1

    .line 40
    iget-object v2, v0, Landroidx/compose/material3/w20;->p:Landroidx/compose/runtime/d9;

    .line 42
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Ljava/util/List;

    .line 48
    iget v3, v0, Landroidx/compose/material3/w20;->q:I

    .line 50
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Landroidx/compose/material3/f30;

    .line 56
    invoke-virtual {v2}, Landroidx/compose/material3/f30;->a()F

    .line 59
    move-result v2

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object v2, v0, Landroidx/compose/material3/w20;->p:Landroidx/compose/runtime/d9;

    .line 63
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Ljava/util/List;

    .line 69
    iget v3, v0, Landroidx/compose/material3/w20;->q:I

    .line 71
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    move-result-object v2

    .line 75
    check-cast v2, Landroidx/compose/material3/f30;

    .line 77
    invoke-virtual {v2}, Landroidx/compose/material3/f30;->d()F

    .line 80
    move-result v2

    .line 81
    :goto_0
    iget-object v4, v0, Landroidx/compose/material3/w20;->w:Landroidx/compose/ui/unit/i;

    .line 83
    const/4 v10, 0x0

    .line 84
    if-eqz v4, :cond_3

    .line 86
    iget-object v3, v0, Landroidx/compose/material3/w20;->u:Landroidx/compose/animation/core/c;

    .line 88
    if-nez v3, :cond_2

    .line 90
    new-instance v3, Landroidx/compose/animation/core/c;

    .line 92
    sget-object v5, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 94
    invoke-static {v5}, Landroidx/compose/animation/core/v4;->L(Landroidx/compose/ui/unit/i$a;)Landroidx/compose/animation/core/b4;

    .line 97
    move-result-object v5

    .line 98
    const/4 v6, 0x0

    .line 99
    const/4 v7, 0x0

    .line 100
    const/16 v8, 0xc

    .line 102
    const/4 v9, 0x0

    .line 103
    invoke-direct/range {v3 .. v9}, Landroidx/compose/animation/core/c;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 106
    iput-object v3, v0, Landroidx/compose/material3/w20;->u:Landroidx/compose/animation/core/c;

    .line 108
    :cond_2
    invoke-virtual {v3}, Landroidx/compose/animation/core/c;->s()Ljava/lang/Object;

    .line 111
    move-result-object v4

    .line 112
    check-cast v4, Landroidx/compose/ui/unit/i;

    .line 114
    invoke-virtual {v4}, Landroidx/compose/ui/unit/i;->u()F

    .line 117
    move-result v4

    .line 118
    invoke-static {v2, v4}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 121
    move-result v4

    .line 122
    if-nez v4, :cond_4

    .line 124
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 127
    move-result-object v11

    .line 128
    new-instance v14, Landroidx/compose/material3/w20$a;

    .line 130
    invoke-direct {v14, v3, v2, v0, v10}, Landroidx/compose/material3/w20$a;-><init>(Landroidx/compose/animation/core/c;FLandroidx/compose/material3/w20;Lkotlin/coroutines/Continuation;)V

    .line 133
    const/4 v12, 0x0

    .line 134
    const/4 v13, 0x0

    .line 135
    const/4 v15, 0x3

    .line 136
    const/16 v16, 0x0

    .line 138
    invoke-static/range {v11 .. v16}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 141
    goto :goto_1

    .line 142
    :cond_3
    invoke-static {v2}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 145
    move-result-object v3

    .line 146
    iput-object v3, v0, Landroidx/compose/material3/w20;->w:Landroidx/compose/ui/unit/i;

    .line 148
    :cond_4
    :goto_1
    iget-object v3, v0, Landroidx/compose/material3/w20;->p:Landroidx/compose/runtime/d9;

    .line 150
    invoke-interface {v3}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 153
    move-result-object v3

    .line 154
    check-cast v3, Ljava/util/List;

    .line 156
    iget v4, v0, Landroidx/compose/material3/w20;->q:I

    .line 158
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 161
    move-result-object v3

    .line 162
    check-cast v3, Landroidx/compose/material3/f30;

    .line 164
    invoke-virtual {v3}, Landroidx/compose/material3/f30;->b()F

    .line 167
    move-result v3

    .line 168
    iget-object v12, v0, Landroidx/compose/material3/w20;->v:Landroidx/compose/ui/unit/i;

    .line 170
    if-eqz v12, :cond_6

    .line 172
    iget-object v4, v0, Landroidx/compose/material3/w20;->t:Landroidx/compose/animation/core/c;

    .line 174
    if-nez v4, :cond_5

    .line 176
    new-instance v11, Landroidx/compose/animation/core/c;

    .line 178
    sget-object v4, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 180
    invoke-static {v4}, Landroidx/compose/animation/core/v4;->L(Landroidx/compose/ui/unit/i$a;)Landroidx/compose/animation/core/b4;

    .line 183
    move-result-object v13

    .line 184
    const/4 v14, 0x0

    .line 185
    const/4 v15, 0x0

    .line 186
    const/16 v16, 0xc

    .line 188
    const/16 v17, 0x0

    .line 190
    invoke-direct/range {v11 .. v17}, Landroidx/compose/animation/core/c;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 193
    iput-object v11, v0, Landroidx/compose/material3/w20;->t:Landroidx/compose/animation/core/c;

    .line 195
    move-object v4, v11

    .line 196
    :cond_5
    invoke-virtual {v4}, Landroidx/compose/animation/core/c;->s()Ljava/lang/Object;

    .line 199
    move-result-object v5

    .line 200
    check-cast v5, Landroidx/compose/ui/unit/i;

    .line 202
    invoke-virtual {v5}, Landroidx/compose/ui/unit/i;->u()F

    .line 205
    move-result v5

    .line 206
    invoke-static {v3, v5}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 209
    move-result v5

    .line 210
    if-nez v5, :cond_7

    .line 212
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 215
    move-result-object v11

    .line 216
    new-instance v14, Landroidx/compose/material3/w20$b;

    .line 218
    invoke-direct {v14, v4, v3, v0, v10}, Landroidx/compose/material3/w20$b;-><init>(Landroidx/compose/animation/core/c;FLandroidx/compose/material3/w20;Lkotlin/coroutines/Continuation;)V

    .line 221
    const/4 v12, 0x0

    .line 222
    const/4 v13, 0x0

    .line 223
    const/4 v15, 0x3

    .line 224
    const/16 v16, 0x0

    .line 226
    invoke-static/range {v11 .. v16}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 229
    goto :goto_2

    .line 230
    :cond_6
    invoke-static {v3}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 233
    move-result-object v4

    .line 234
    iput-object v4, v0, Landroidx/compose/material3/w20;->v:Landroidx/compose/ui/unit/i;

    .line 236
    :cond_7
    :goto_2
    invoke-interface {v1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 239
    move-result-object v4

    .line 240
    sget-object v5, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 242
    if-ne v4, v5, :cond_8

    .line 244
    iget-object v4, v0, Landroidx/compose/material3/w20;->t:Landroidx/compose/animation/core/c;

    .line 246
    if-eqz v4, :cond_a

    .line 248
    invoke-virtual {v4}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 251
    move-result-object v3

    .line 252
    check-cast v3, Landroidx/compose/ui/unit/i;

    .line 254
    invoke-virtual {v3}, Landroidx/compose/ui/unit/i;->u()F

    .line 257
    move-result v3

    .line 258
    goto :goto_3

    .line 259
    :cond_8
    iget-object v4, v0, Landroidx/compose/material3/w20;->t:Landroidx/compose/animation/core/c;

    .line 261
    if-eqz v4, :cond_9

    .line 263
    invoke-virtual {v4}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 266
    move-result-object v3

    .line 267
    check-cast v3, Landroidx/compose/ui/unit/i;

    .line 269
    invoke-virtual {v3}, Landroidx/compose/ui/unit/i;->u()F

    .line 272
    move-result v3

    .line 273
    :cond_9
    neg-float v3, v3

    .line 274
    :cond_a
    :goto_3
    iget-object v4, v0, Landroidx/compose/material3/w20;->u:Landroidx/compose/animation/core/c;

    .line 276
    if-eqz v4, :cond_b

    .line 278
    invoke-virtual {v4}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 281
    move-result-object v2

    .line 282
    check-cast v2, Landroidx/compose/ui/unit/i;

    .line 284
    invoke-virtual {v2}, Landroidx/compose/ui/unit/i;->u()F

    .line 287
    move-result v2

    .line 288
    :cond_b
    invoke-interface {v1, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 291
    move-result v6

    .line 292
    invoke-interface {v1, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 295
    move-result v7

    .line 296
    const/4 v8, 0x0

    .line 297
    const/4 v9, 0x0

    .line 298
    const/16 v10, 0xc

    .line 300
    const/4 v11, 0x0

    .line 301
    move-wide/from16 v4, p3

    .line 303
    invoke-static/range {v4 .. v11}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 306
    move-result-wide v4

    .line 307
    move-object/from16 v2, p2

    .line 309
    invoke-interface {v2, v4, v5}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 312
    move-result-object v2

    .line 313
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 316
    move-result v4

    .line 317
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 320
    move-result v5

    .line 321
    move v6, v5

    .line 322
    new-instance v5, Landroidx/compose/material3/v20;

    .line 324
    invoke-direct {v5, v2, v1, v3}, Landroidx/compose/material3/v20;-><init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;F)V

    .line 327
    const/4 v7, 0x0

    .line 328
    move v2, v4

    .line 329
    const/4 v4, 0x0

    .line 330
    move v3, v6

    .line 331
    const/4 v6, 0x4

    .line 332
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 335
    move-result-object v1

    .line 336
    return-object v1
.end method

.method public final ic()Landroidx/compose/animation/core/z0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/i;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/w20;->s:Landroidx/compose/animation/core/z0;

    .line 3
    return-object v0
.end method

.method public final jc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/w20;->r:Z

    .line 3
    return v0
.end method

.method public final kc()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/w20;->q:I

    .line 3
    return v0
.end method

.method public final lc()Landroidx/compose/runtime/d9;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/d9<",
            "Ljava/util/List<",
            "Landroidx/compose/material3/f30;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/w20;->p:Landroidx/compose/runtime/d9;

    .line 3
    return-object v0
.end method

.method public final oc(Landroidx/compose/animation/core/z0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/i;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/w20;->s:Landroidx/compose/animation/core/z0;

    .line 3
    return-void
.end method

.method public final pc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/w20;->r:Z

    .line 3
    return-void
.end method

.method public final qc(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/w20;->q:I

    .line 3
    return-void
.end method

.method public final rc(Landroidx/compose/runtime/d9;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/d9;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Ljava/util/List<",
            "Landroidx/compose/material3/f30;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/w20;->p:Landroidx/compose/runtime/d9;

    .line 3
    return-void
.end method
