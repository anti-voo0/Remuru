.class final Landroidx/work/impl/h1$a;
.super Lkotlin/jvm/internal/Lambda;
.source "WorkerUpdater.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/h1;->c(Landroidx/work/impl/c1;Ljava/lang/String;Landroidx/work/c1;)Landroidx/work/j0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "()V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/work/impl/c1;

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:Landroidx/work/c1;


# direct methods
.method constructor <init>(Landroidx/work/impl/c1;Ljava/lang/String;Landroidx/work/c1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/h1$a;->b:Landroidx/work/impl/c1;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/h1$a;->c:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Landroidx/work/impl/h1$a;->d:Landroidx/work/c1;

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 45

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/work/impl/h1$a$a;

    .line 5
    iget-object v2, v0, Landroidx/work/impl/h1$a;->d:Landroidx/work/c1;

    .line 7
    iget-object v3, v0, Landroidx/work/impl/h1$a;->b:Landroidx/work/impl/c1;

    .line 9
    iget-object v4, v0, Landroidx/work/impl/h1$a;->c:Ljava/lang/String;

    .line 11
    invoke-direct {v1, v2, v3, v4}, Landroidx/work/impl/h1$a$a;-><init>(Landroidx/work/c1;Landroidx/work/impl/c1;Ljava/lang/String;)V

    .line 14
    invoke-virtual {v3}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 21
    move-result-object v2

    .line 22
    iget-object v3, v0, Landroidx/work/impl/h1$a;->c:Ljava/lang/String;

    .line 24
    invoke-interface {v2, v3}, Landroidx/work/impl/model/y;->K(Ljava/lang/String;)Ljava/util/List;

    .line 27
    move-result-object v3

    .line 28
    move-object v4, v3

    .line 29
    check-cast v4, Ljava/util/ArrayList;

    .line 31
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 34
    move-result v4

    .line 35
    const/4 v5, 0x1

    .line 36
    if-gt v4, v5, :cond_4

    .line 38
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Landroidx/work/impl/model/x$b;

    .line 44
    if-nez v3, :cond_0

    .line 46
    invoke-virtual {v1}, Landroidx/work/impl/h1$a$a;->invoke()Ljava/lang/Object;

    .line 49
    return-void

    .line 50
    :cond_0
    iget-object v4, v3, Landroidx/work/impl/model/x$b;->a:Ljava/lang/String;

    .line 52
    invoke-interface {v2, v4}, Landroidx/work/impl/model/y;->G(Ljava/lang/String;)Landroidx/work/impl/model/x;

    .line 55
    move-result-object v4

    .line 56
    if-eqz v4, :cond_3

    .line 58
    invoke-virtual {v4}, Landroidx/work/impl/model/x;->L()Z

    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_2

    .line 64
    iget-object v4, v3, Landroidx/work/impl/model/x$b;->b:Landroidx/work/z0$c;

    .line 66
    sget-object v5, Landroidx/work/z0$c;->CANCELLED:Landroidx/work/z0$c;

    .line 68
    if-ne v4, v5, :cond_1

    .line 70
    iget-object v3, v3, Landroidx/work/impl/model/x$b;->a:Ljava/lang/String;

    .line 72
    invoke-interface {v2, v3}, Landroidx/work/impl/model/y;->b(Ljava/lang/String;)V

    .line 75
    invoke-virtual {v1}, Landroidx/work/impl/h1$a$a;->invoke()Ljava/lang/Object;

    .line 78
    return-void

    .line 79
    :cond_1
    iget-object v1, v0, Landroidx/work/impl/h1$a;->d:Landroidx/work/c1;

    .line 81
    invoke-virtual {v1}, Landroidx/work/c1;->d()Landroidx/work/impl/model/x;

    .line 84
    move-result-object v4

    .line 85
    iget-object v5, v3, Landroidx/work/impl/model/x$b;->a:Ljava/lang/String;

    .line 87
    const/16 v35, 0x0

    .line 89
    const/16 v36, 0x0

    .line 91
    const/4 v6, 0x0

    .line 92
    const/4 v7, 0x0

    .line 93
    const/4 v8, 0x0

    .line 94
    const/4 v9, 0x0

    .line 95
    const/4 v10, 0x0

    .line 96
    const-wide/16 v11, 0x0

    .line 98
    const-wide/16 v13, 0x0

    .line 100
    const-wide/16 v15, 0x0

    .line 102
    const/16 v17, 0x0

    .line 104
    const/16 v18, 0x0

    .line 106
    const/16 v19, 0x0

    .line 108
    const-wide/16 v20, 0x0

    .line 110
    const-wide/16 v22, 0x0

    .line 112
    const-wide/16 v24, 0x0

    .line 114
    const-wide/16 v26, 0x0

    .line 116
    const/16 v28, 0x0

    .line 118
    const/16 v29, 0x0

    .line 120
    const/16 v30, 0x0

    .line 122
    const/16 v31, 0x0

    .line 124
    const-wide/16 v32, 0x0

    .line 126
    const/16 v34, 0x0

    .line 128
    const v37, 0xfffffe

    .line 131
    const/16 v38, 0x0

    .line 133
    invoke-static/range {v4 .. v38}, Landroidx/work/impl/model/x;->C(Landroidx/work/impl/model/x;Ljava/lang/String;Landroidx/work/z0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/o0;IIJIILjava/lang/String;ILjava/lang/Object;)Landroidx/work/impl/model/x;

    .line 136
    move-result-object v43

    .line 137
    iget-object v1, v0, Landroidx/work/impl/h1$a;->b:Landroidx/work/impl/c1;

    .line 139
    invoke-virtual {v1}, Landroidx/work/impl/c1;->Q()Landroidx/work/impl/t;

    .line 142
    move-result-object v1

    .line 143
    const-string v2, "processor"

    .line 145
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    iget-object v2, v0, Landroidx/work/impl/h1$a;->b:Landroidx/work/impl/c1;

    .line 150
    invoke-virtual {v2}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 153
    move-result-object v2

    .line 154
    const-string v3, "workDatabase"

    .line 156
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    iget-object v3, v0, Landroidx/work/impl/h1$a;->b:Landroidx/work/impl/c1;

    .line 161
    invoke-virtual {v3}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 164
    move-result-object v3

    .line 165
    const-string v4, "configuration"

    .line 167
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    iget-object v4, v0, Landroidx/work/impl/h1$a;->b:Landroidx/work/impl/c1;

    .line 172
    invoke-virtual {v4}, Landroidx/work/impl/c1;->S()Ljava/util/List;

    .line 175
    move-result-object v4

    .line 176
    const-string v5, "schedulers"

    .line 178
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    iget-object v5, v0, Landroidx/work/impl/h1$a;->d:Landroidx/work/c1;

    .line 183
    invoke-virtual {v5}, Landroidx/work/c1;->c()Ljava/util/Set;

    .line 186
    move-result-object v44

    .line 187
    move-object/from16 v39, v1

    .line 189
    move-object/from16 v40, v2

    .line 191
    move-object/from16 v41, v3

    .line 193
    move-object/from16 v42, v4

    .line 195
    invoke-static/range {v39 .. v44}, Landroidx/work/impl/h1;->b(Landroidx/work/impl/t;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Ljava/util/List;Landroidx/work/impl/model/x;Ljava/util/Set;)Landroidx/work/a1$b;

    .line 198
    return-void

    .line 199
    :cond_2
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    .line 201
    const-string v2, "Can\'t update OneTimeWorker to Periodic Worker. Update operation must preserve worker\'s type."

    .line 203
    invoke-direct {v1, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 206
    throw v1

    .line 207
    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 209
    new-instance v2, Ljava/lang/StringBuilder;

    .line 211
    const-string v4, "WorkSpec with "

    .line 213
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 216
    iget-object v3, v3, Landroidx/work/impl/model/x$b;->a:Ljava/lang/String;

    .line 218
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    const-string v3, ", that matches a name \""

    .line 223
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    iget-object v3, v0, Landroidx/work/impl/h1$a;->c:Ljava/lang/String;

    .line 228
    const-string v4, "\", wasn\'t found"

    .line 230
    invoke-static {v2, v3, v4}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 233
    move-result-object v2

    .line 234
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 237
    throw v1

    .line 238
    :cond_4
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    .line 240
    const-string v2, "Can\'t apply UPDATE policy to the chains of work."

    .line 242
    invoke-direct {v1, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 245
    throw v1
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/h1$a;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
