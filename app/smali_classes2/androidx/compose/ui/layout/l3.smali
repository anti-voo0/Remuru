.class final Landroidx/compose/ui/layout/l3;
.super Ljava/lang/IllegalStateException;
.source "SubcomposeLayout.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutPausableCompositionException\n+ 2 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,1577:1\n65#2:1578\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutPausableCompositionException\n*L\n1535#1:1578\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\n\u0008\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000c8VX\u0096\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u000f\u0010\u0014\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/ui/layout/l3;",
        "Ljava/lang/IllegalStateException;",
        "Lkotlin/IllegalStateException;",
        "Landroidx/collection/m0;",
        "operations",
        "",
        "slotId",
        "",
        "cause",
        "<init>",
        "(Landroidx/collection/m0;Ljava/lang/Object;Ljava/lang/Throwable;)V",
        "",
        "",
        "b",
        "()Ljava/util/List;",
        "a",
        "Landroidx/collection/m0;",
        "Ljava/lang/Object;",
        "getMessage",
        "()Ljava/lang/String;",
        "()V",
        "message",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutPausableCompositionException\n+ 2 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,1577:1\n65#2:1578\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutPausableCompositionException\n*L\n1535#1:1578\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/collection/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/collection/m0;Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 0
    .param p1    # Landroidx/collection/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Throwable;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/layout/l3;->a:Landroidx/collection/m0;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/layout/l3;->b:Ljava/lang/Object;

    .line 8
    return-void
.end method

.method public static synthetic a()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final b()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->j()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/layout/l3;->a:Landroidx/collection/m0;

    .line 7
    iget v1, v1, Landroidx/collection/m0;->b:I

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 11
    :goto_0
    if-ltz v1, :cond_12

    .line 13
    iget-object v2, p0, Landroidx/compose/ui/layout/l3;->a:Landroidx/collection/m0;

    .line 15
    invoke-virtual {v2, v1}, Landroidx/collection/m0;->w(I)I

    .line 18
    move-result v2

    .line 19
    sget-object v3, Landroidx/compose/ui/layout/g3;->b:Landroidx/compose/ui/layout/g3$a;

    .line 21
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/layout/g3;->b()I

    .line 27
    move-result v4

    .line 28
    if-ne v2, v4, :cond_0

    .line 30
    const-string v2, "CancelPausedPrecomposition"

    .line 32
    goto/16 :goto_1

    .line 34
    :cond_0
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-static {}, Landroidx/compose/ui/layout/g3;->h()I

    .line 40
    move-result v4

    .line 41
    if-ne v2, v4, :cond_1

    .line 43
    const-string v2, "ReuseForceSyncDeactivation"

    .line 45
    goto/16 :goto_1

    .line 47
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Landroidx/compose/ui/layout/g3;->i()I

    .line 53
    move-result v4

    .line 54
    if-ne v2, v4, :cond_2

    .line 56
    const-string v2, "ReuseScheduleOutOfFrameDeactivation"

    .line 58
    goto/16 :goto_1

    .line 60
    :cond_2
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    invoke-static {}, Landroidx/compose/ui/layout/g3;->j()I

    .line 66
    move-result v4

    .line 67
    if-ne v2, v4, :cond_3

    .line 69
    const-string v2, "ReuseSyncDeactivation"

    .line 71
    goto/16 :goto_1

    .line 73
    :cond_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    invoke-static {}, Landroidx/compose/ui/layout/g3;->g()I

    .line 79
    move-result v4

    .line 80
    if-ne v2, v4, :cond_4

    .line 82
    const-string v2, "ReuseDeactivationViaHost"

    .line 84
    goto/16 :goto_1

    .line 86
    :cond_4
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    invoke-static {}, Landroidx/compose/ui/layout/g3;->r()I

    .line 92
    move-result v4

    .line 93
    if-ne v2, v4, :cond_5

    .line 95
    const-string v2, "TookFromPrecomposeMap"

    .line 97
    goto/16 :goto_1

    .line 99
    :cond_5
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    invoke-static {}, Landroidx/compose/ui/layout/g3;->n()I

    .line 105
    move-result v4

    .line 106
    if-ne v2, v4, :cond_6

    .line 108
    const-string v2, "Subcompose"

    .line 110
    goto/16 :goto_1

    .line 112
    :cond_6
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    invoke-static {}, Landroidx/compose/ui/layout/g3;->p()I

    .line 118
    move-result v4

    .line 119
    if-ne v2, v4, :cond_7

    .line 121
    const-string v2, "SubcomposeNew"

    .line 123
    goto/16 :goto_1

    .line 125
    :cond_7
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    invoke-static {}, Landroidx/compose/ui/layout/g3;->q()I

    .line 131
    move-result v4

    .line 132
    if-ne v2, v4, :cond_8

    .line 134
    const-string v2, "SubcomposePausable"

    .line 136
    goto/16 :goto_1

    .line 138
    :cond_8
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    invoke-static {}, Landroidx/compose/ui/layout/g3;->o()I

    .line 144
    move-result v4

    .line 145
    if-ne v2, v4, :cond_9

    .line 147
    const-string v2, "SubcomposeForceReuse"

    .line 149
    goto/16 :goto_1

    .line 151
    :cond_9
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    invoke-static {}, Landroidx/compose/ui/layout/g3;->c()I

    .line 157
    move-result v4

    .line 158
    if-ne v2, v4, :cond_a

    .line 160
    const-string v2, "DeactivateOutOfFrame"

    .line 162
    goto :goto_1

    .line 163
    :cond_a
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    invoke-static {}, Landroidx/compose/ui/layout/g3;->d()I

    .line 169
    move-result v4

    .line 170
    if-ne v2, v4, :cond_b

    .line 172
    const-string v2, "DeactivateOutOfFrameCancelled"

    .line 174
    goto :goto_1

    .line 175
    :cond_b
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    invoke-static {}, Landroidx/compose/ui/layout/g3;->l()I

    .line 181
    move-result v4

    .line 182
    if-ne v2, v4, :cond_c

    .line 184
    const-string v2, "SlotToReusedFromOnDeactivate"

    .line 186
    goto :goto_1

    .line 187
    :cond_c
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    invoke-static {}, Landroidx/compose/ui/layout/g3;->m()I

    .line 193
    move-result v4

    .line 194
    if-ne v2, v4, :cond_d

    .line 196
    const-string v2, "SlotToReusedFromOnReuse"

    .line 198
    goto :goto_1

    .line 199
    :cond_d
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 202
    invoke-static {}, Landroidx/compose/ui/layout/g3;->k()I

    .line 205
    move-result v4

    .line 206
    if-ne v2, v4, :cond_e

    .line 208
    const-string v2, "Reused"

    .line 210
    goto :goto_1

    .line 211
    :cond_e
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 214
    invoke-static {}, Landroidx/compose/ui/layout/g3;->f()I

    .line 217
    move-result v4

    .line 218
    if-ne v2, v4, :cond_f

    .line 220
    const-string v2, "ResumePaused"

    .line 222
    goto :goto_1

    .line 223
    :cond_f
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    invoke-static {}, Landroidx/compose/ui/layout/g3;->e()I

    .line 229
    move-result v4

    .line 230
    if-ne v2, v4, :cond_10

    .line 232
    const-string v2, "PausePaused"

    .line 234
    goto :goto_1

    .line 235
    :cond_10
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 238
    invoke-static {}, Landroidx/compose/ui/layout/g3;->a()I

    .line 241
    move-result v3

    .line 242
    if-ne v2, v3, :cond_11

    .line 244
    const-string v2, "ApplyPaused"

    .line 246
    goto :goto_1

    .line 247
    :cond_11
    const-string v3, "Unexpected "

    .line 249
    invoke-static {v3, v2}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 252
    move-result-object v2

    .line 253
    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 255
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 258
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 261
    const-string v4, ": "

    .line 263
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    move-result-object v2

    .line 273
    move-object v3, v0

    .line 274
    check-cast v3, Lkotlin/collections/builders/ListBuilder;

    .line 276
    invoke-virtual {v3, v2}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 279
    add-int/lit8 v1, v1, -0x1

    .line 281
    goto/16 :goto_0

    .line 283
    :cond_12
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->b(Ljava/util/List;)Ljava/util/List;

    .line 286
    move-result-object v0

    .line 287
    return-object v0
.end method


# virtual methods
.method public getMessage()Ljava/lang/String;
    .locals 11
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "\n            |slotid="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/ui/layout/l3;->b:Ljava/lang/Object;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ". Last operations:\n            |"

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-direct {p0}, Landroidx/compose/ui/layout/l3;->b()Ljava/util/List;

    .line 21
    move-result-object v2

    .line 22
    const/16 v9, 0x3e

    .line 24
    const/4 v10, 0x0

    .line 25
    const-string v3, "\n"

    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x0

    .line 31
    const/4 v8, 0x0

    .line 32
    invoke-static/range {v2 .. v10}, Lkotlin/collections/CollectionsKt;->r3(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 35
    move-result-object v1

    .line 36
    const-string v2, "\n            "

    .line 38
    invoke-static {v0, v1, v2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    move-result-object v0

    .line 42
    const/4 v1, 0x0

    .line 43
    const/4 v2, 0x1

    .line 44
    invoke-static {v0, v1, v2, v1}, Lkotlin/text/StringsKt;->x(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    return-object v0
.end method
