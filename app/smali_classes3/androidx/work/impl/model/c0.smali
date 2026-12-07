.class public final Landroidx/work/impl/model/c0;
.super Ljava/lang/Object;
.source "WorkSpecDao_Impl.java"

# interfaces
.implements Landroidx/work/impl/model/y;


# instance fields
.field private final a:Landroidx/room/u1;

.field private final b:Landroidx/room/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/a0<",
            "Landroidx/work/impl/model/x;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Landroidx/room/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/y<",
            "Landroidx/work/impl/model/x;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Landroidx/room/o2;

.field private final e:Landroidx/room/o2;

.field private final f:Landroidx/room/o2;

.field private final g:Landroidx/room/o2;

.field private final h:Landroidx/room/o2;

.field private final i:Landroidx/room/o2;

.field private final j:Landroidx/room/o2;

.field private final k:Landroidx/room/o2;

.field private final l:Landroidx/room/o2;

.field private final m:Landroidx/room/o2;

.field private final n:Landroidx/room/o2;

.field private final o:Landroidx/room/o2;

.field private final p:Landroidx/room/o2;

.field private final q:Landroidx/room/o2;

.field private final r:Landroidx/room/o2;


# direct methods
.method public constructor <init>(Landroidx/room/u1;)V
    .locals 1
    .param p1    # Landroidx/room/u1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "__db"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 6
    new-instance v0, Landroidx/work/impl/model/c0$k;

    .line 8
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$k;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 11
    iput-object v0, p0, Landroidx/work/impl/model/c0;->b:Landroidx/room/a0;

    .line 13
    new-instance v0, Landroidx/work/impl/model/c0$s;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$s;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/model/c0;->c:Landroidx/room/y;

    .line 20
    new-instance v0, Landroidx/work/impl/model/c0$t;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$t;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 25
    iput-object v0, p0, Landroidx/work/impl/model/c0;->d:Landroidx/room/o2;

    .line 27
    new-instance v0, Landroidx/work/impl/model/c0$u;

    .line 29
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$u;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 32
    iput-object v0, p0, Landroidx/work/impl/model/c0;->e:Landroidx/room/o2;

    .line 34
    new-instance v0, Landroidx/work/impl/model/c0$v;

    .line 36
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$v;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 39
    iput-object v0, p0, Landroidx/work/impl/model/c0;->f:Landroidx/room/o2;

    .line 41
    new-instance v0, Landroidx/work/impl/model/c0$w;

    .line 43
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$w;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 46
    iput-object v0, p0, Landroidx/work/impl/model/c0;->g:Landroidx/room/o2;

    .line 48
    new-instance v0, Landroidx/work/impl/model/c0$x;

    .line 50
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$x;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 53
    iput-object v0, p0, Landroidx/work/impl/model/c0;->h:Landroidx/room/o2;

    .line 55
    new-instance v0, Landroidx/work/impl/model/c0$y;

    .line 57
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$y;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 60
    iput-object v0, p0, Landroidx/work/impl/model/c0;->i:Landroidx/room/o2;

    .line 62
    new-instance v0, Landroidx/work/impl/model/c0$z;

    .line 64
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$z;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 67
    iput-object v0, p0, Landroidx/work/impl/model/c0;->j:Landroidx/room/o2;

    .line 69
    new-instance v0, Landroidx/work/impl/model/c0$a;

    .line 71
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$a;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 74
    iput-object v0, p0, Landroidx/work/impl/model/c0;->k:Landroidx/room/o2;

    .line 76
    new-instance v0, Landroidx/work/impl/model/c0$b;

    .line 78
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$b;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 81
    iput-object v0, p0, Landroidx/work/impl/model/c0;->l:Landroidx/room/o2;

    .line 83
    new-instance v0, Landroidx/work/impl/model/c0$c;

    .line 85
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$c;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 88
    iput-object v0, p0, Landroidx/work/impl/model/c0;->m:Landroidx/room/o2;

    .line 90
    new-instance v0, Landroidx/work/impl/model/c0$d;

    .line 92
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$d;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 95
    iput-object v0, p0, Landroidx/work/impl/model/c0;->n:Landroidx/room/o2;

    .line 97
    new-instance v0, Landroidx/work/impl/model/c0$e;

    .line 99
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$e;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 102
    iput-object v0, p0, Landroidx/work/impl/model/c0;->o:Landroidx/room/o2;

    .line 104
    new-instance v0, Landroidx/work/impl/model/c0$f;

    .line 106
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$f;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 109
    iput-object v0, p0, Landroidx/work/impl/model/c0;->p:Landroidx/room/o2;

    .line 111
    new-instance v0, Landroidx/work/impl/model/c0$g;

    .line 113
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$g;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 116
    iput-object v0, p0, Landroidx/work/impl/model/c0;->q:Landroidx/room/o2;

    .line 118
    new-instance v0, Landroidx/work/impl/model/c0$h;

    .line 120
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/c0$h;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/u1;)V

    .line 123
    iput-object v0, p0, Landroidx/work/impl/model/c0;->r:Landroidx/room/o2;

    .line 125
    return-void
.end method

.method public static synthetic T(Landroidx/work/impl/model/c0;Ljava/util/HashMap;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/model/c0;->V(Ljava/util/HashMap;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic U(Landroidx/work/impl/model/c0;Ljava/util/HashMap;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/model/c0;->W(Ljava/util/HashMap;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private V(Ljava/util/HashMap;)V
    .locals 5
    .param p1    # Ljava/util/HashMap;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "_map"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Landroidx/work/g;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x3e7

    .line 18
    const/4 v3, 0x1

    .line 19
    if-le v1, v2, :cond_1

    .line 21
    new-instance v0, Landroidx/work/impl/model/b0;

    .line 23
    invoke-direct {v0, p0}, Landroidx/work/impl/model/b0;-><init>(Landroidx/work/impl/model/c0;)V

    .line 26
    invoke-static {p1, v3, v0}, Landroidx/room/util/m;->b(Ljava/util/HashMap;ZLkotlin/jvm/functions/Function1;)V

    .line 29
    return-void

    .line 30
    :cond_1
    const-string v1, "SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN ("

    .line 32
    invoke-static {v1}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 39
    move-result v2

    .line 40
    invoke-static {v1, v2}, Landroidx/room/util/v;->a(Ljava/lang/StringBuilder;I)V

    .line 43
    const-string v4, ")"

    .line 45
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-static {v1, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 59
    move-result-object v0

    .line 60
    move v2, v3

    .line 61
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    move-result v4

    .line 65
    if-eqz v4, :cond_2

    .line 67
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    move-result-object v4

    .line 71
    check-cast v4, Ljava/lang/String;

    .line 73
    invoke-virtual {v1, v2, v4}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 76
    add-int/2addr v2, v3

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 80
    const/4 v2, 0x0

    .line 81
    const/4 v3, 0x0

    .line 82
    invoke-static {v0, v1, v3, v2}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 85
    move-result-object v0

    .line 86
    :try_start_0
    const-string v1, "work_spec_id"

    .line 88
    invoke-static {v0, v1}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 91
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    const/4 v2, -0x1

    .line 93
    if-ne v1, v2, :cond_3

    .line 95
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 98
    return-void

    .line 99
    :cond_3
    :goto_1
    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_4

    .line 105
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    move-result-object v2

    .line 113
    check-cast v2, Ljava/util/ArrayList;

    .line 115
    if-eqz v2, :cond_3

    .line 117
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 120
    move-result-object v4

    .line 121
    invoke-static {v4}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    goto :goto_1

    .line 129
    :catchall_0
    move-exception p1

    .line 130
    goto :goto_2

    .line 131
    :cond_4
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 134
    return-void

    .line 135
    :goto_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 138
    throw p1
.end method

.method private W(Ljava/util/HashMap;)V
    .locals 5
    .param p1    # Ljava/util/HashMap;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "_map"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x3e7

    .line 18
    const/4 v3, 0x1

    .line 19
    if-le v1, v2, :cond_1

    .line 21
    new-instance v0, Landroidx/work/impl/model/a0;

    .line 23
    invoke-direct {v0, p0}, Landroidx/work/impl/model/a0;-><init>(Landroidx/work/impl/model/c0;)V

    .line 26
    invoke-static {p1, v3, v0}, Landroidx/room/util/m;->b(Ljava/util/HashMap;ZLkotlin/jvm/functions/Function1;)V

    .line 29
    return-void

    .line 30
    :cond_1
    const-string v1, "SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN ("

    .line 32
    invoke-static {v1}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 39
    move-result v2

    .line 40
    invoke-static {v1, v2}, Landroidx/room/util/v;->a(Ljava/lang/StringBuilder;I)V

    .line 43
    const-string v4, ")"

    .line 45
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-static {v1, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 59
    move-result-object v0

    .line 60
    move v2, v3

    .line 61
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    move-result v4

    .line 65
    if-eqz v4, :cond_2

    .line 67
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    move-result-object v4

    .line 71
    check-cast v4, Ljava/lang/String;

    .line 73
    invoke-virtual {v1, v2, v4}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 76
    add-int/2addr v2, v3

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 80
    const/4 v2, 0x0

    .line 81
    const/4 v3, 0x0

    .line 82
    invoke-static {v0, v1, v3, v2}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 85
    move-result-object v0

    .line 86
    :try_start_0
    const-string v1, "work_spec_id"

    .line 88
    invoke-static {v0, v1}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 91
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    const/4 v2, -0x1

    .line 93
    if-ne v1, v2, :cond_3

    .line 95
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 98
    return-void

    .line 99
    :cond_3
    :goto_1
    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_4

    .line 105
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    move-result-object v2

    .line 113
    check-cast v2, Ljava/util/ArrayList;

    .line 115
    if-eqz v2, :cond_3

    .line 117
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 120
    move-result-object v4

    .line 121
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 124
    goto :goto_1

    .line 125
    :catchall_0
    move-exception p1

    .line 126
    goto :goto_2

    .line 127
    :cond_4
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 130
    return-void

    .line 131
    :goto_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 134
    throw p1
.end method

.method static synthetic X(Landroidx/work/impl/model/c0;)Landroidx/room/u1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    return-object p0
.end method

.method static synthetic Y(Landroidx/work/impl/model/c0;Ljava/util/HashMap;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/model/c0;->W(Ljava/util/HashMap;)V

    .line 4
    return-void
.end method

.method static synthetic Z(Landroidx/work/impl/model/c0;Ljava/util/HashMap;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/model/c0;->V(Ljava/util/HashMap;)V

    .line 4
    return-void
.end method

.method public static a0()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 3
    return-object v0
.end method


# virtual methods
.method public A(Ljava/lang/String;I)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "id",
            "overrideGeneration"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->m:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 16
    const/4 p1, 0x2

    .line 17
    int-to-long v1, p2

    .line 18
    invoke-interface {v0, p1, v1, v2}, Lv3/f;->G(IJ)V

    .line 21
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 23
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 29
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 31
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 34
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 36
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 39
    iget-object p1, p0, Landroidx/work/impl/model/c0;->m:Landroidx/room/o2;

    .line 41
    invoke-virtual {p1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_0

    .line 47
    :catchall_1
    move-exception p1

    .line 48
    :try_start_3
    iget-object p2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 50
    invoke-virtual {p2}, Landroidx/room/u1;->t()V

    .line 53
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 54
    :goto_0
    iget-object p2, p0, Landroidx/work/impl/model/c0;->m:Landroidx/room/o2;

    .line 56
    invoke-virtual {p2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 59
    throw p1
.end method

.method public B()Ljava/util/List;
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
    const-string v0, "SELECT id FROM workspec"

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    iget-object v2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 10
    invoke-virtual {v2}, Landroidx/room/u1;->i()V

    .line 13
    iget-object v2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-static {v2, v0, v1, v3}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 19
    move-result-object v2

    .line 20
    :try_start_0
    new-instance v3, Ljava/util/ArrayList;

    .line 22
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 25
    move-result v4

    .line 26
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 29
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_0

    .line 35
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v1

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 48
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 51
    return-object v3

    .line 52
    :goto_1
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 55
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 58
    throw v1
.end method

.method public C(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "id"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->g:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 16
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 24
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 26
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 31
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    iget-object p1, p0, Landroidx/work/impl/model/c0;->g:Landroidx/room/o2;

    .line 36
    invoke-virtual {p1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_0

    .line 42
    :catchall_1
    move-exception p1

    .line 43
    :try_start_3
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 45
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 48
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 49
    :goto_0
    iget-object v1, p0, Landroidx/work/impl/model/c0;->g:Landroidx/room/o2;

    .line 51
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 54
    throw p1
.end method

.method public D(J)Ljava/util/List;
    .locals 82
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "startingAt"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC"

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v0, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 9
    move-result-object v3

    .line 10
    move-wide/from16 v4, p1

    .line 12
    invoke-virtual {v3, v2, v4, v5}, Landroidx/room/j2;->G(IJ)V

    .line 15
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 17
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 20
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-static {v0, v3, v4, v5}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 27
    move-result-object v6

    .line 28
    :try_start_0
    const-string v0, "id"

    .line 30
    invoke-static {v6, v0}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 33
    move-result v0

    .line 34
    const-string v7, "state"

    .line 36
    invoke-static {v6, v7}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 39
    move-result v7

    .line 40
    const-string v8, "worker_class_name"

    .line 42
    invoke-static {v6, v8}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 45
    move-result v8

    .line 46
    const-string v9, "input_merger_class_name"

    .line 48
    invoke-static {v6, v9}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 51
    move-result v9

    .line 52
    const-string v10, "input"

    .line 54
    invoke-static {v6, v10}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 57
    move-result v10

    .line 58
    const-string v11, "output"

    .line 60
    invoke-static {v6, v11}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 63
    move-result v11

    .line 64
    const-string v12, "initial_delay"

    .line 66
    invoke-static {v6, v12}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 69
    move-result v12

    .line 70
    const-string v13, "interval_duration"

    .line 72
    invoke-static {v6, v13}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 75
    move-result v13

    .line 76
    const-string v14, "flex_duration"

    .line 78
    invoke-static {v6, v14}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 81
    move-result v14

    .line 82
    const-string v15, "run_attempt_count"

    .line 84
    invoke-static {v6, v15}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 87
    move-result v15

    .line 88
    const-string v2, "backoff_policy"

    .line 90
    invoke-static {v6, v2}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 93
    move-result v2

    .line 94
    const-string v4, "backoff_delay_duration"

    .line 96
    invoke-static {v6, v4}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 99
    move-result v4

    .line 100
    const-string v5, "last_enqueue_time"

    .line 102
    invoke-static {v6, v5}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 105
    move-result v5

    .line 106
    const-string v1, "minimum_retention_duration"

    .line 108
    invoke-static {v6, v1}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 111
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 112
    move-object/from16 v16, v3

    .line 114
    :try_start_1
    const-string v3, "schedule_requested_at"

    .line 116
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 119
    move-result v3

    .line 120
    move/from16 v17, v3

    .line 122
    const-string v3, "run_in_foreground"

    .line 124
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 127
    move-result v3

    .line 128
    move/from16 v18, v3

    .line 130
    const-string v3, "out_of_quota_policy"

    .line 132
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 135
    move-result v3

    .line 136
    move/from16 v19, v3

    .line 138
    const-string v3, "period_count"

    .line 140
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 143
    move-result v3

    .line 144
    move/from16 v20, v3

    .line 146
    const-string v3, "generation"

    .line 148
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 151
    move-result v3

    .line 152
    move/from16 v21, v3

    .line 154
    const-string v3, "next_schedule_time_override"

    .line 156
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 159
    move-result v3

    .line 160
    move/from16 v22, v3

    .line 162
    const-string v3, "next_schedule_time_override_generation"

    .line 164
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 167
    move-result v3

    .line 168
    move/from16 v23, v3

    .line 170
    const-string v3, "stop_reason"

    .line 172
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 175
    move-result v3

    .line 176
    move/from16 v24, v3

    .line 178
    const-string v3, "trace_tag"

    .line 180
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 183
    move-result v3

    .line 184
    move/from16 v25, v3

    .line 186
    const-string v3, "required_network_type"

    .line 188
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 191
    move-result v3

    .line 192
    move/from16 v26, v3

    .line 194
    const-string v3, "required_network_request"

    .line 196
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 199
    move-result v3

    .line 200
    move/from16 v27, v3

    .line 202
    const-string v3, "requires_charging"

    .line 204
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 207
    move-result v3

    .line 208
    move/from16 v28, v3

    .line 210
    const-string v3, "requires_device_idle"

    .line 212
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 215
    move-result v3

    .line 216
    move/from16 v29, v3

    .line 218
    const-string v3, "requires_battery_not_low"

    .line 220
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 223
    move-result v3

    .line 224
    move/from16 v30, v3

    .line 226
    const-string v3, "requires_storage_not_low"

    .line 228
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 231
    move-result v3

    .line 232
    move/from16 v31, v3

    .line 234
    const-string v3, "trigger_content_update_delay"

    .line 236
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 239
    move-result v3

    .line 240
    move/from16 v32, v3

    .line 242
    const-string v3, "trigger_max_content_delay"

    .line 244
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 247
    move-result v3

    .line 248
    move/from16 v33, v3

    .line 250
    const-string v3, "content_uri_triggers"

    .line 252
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 255
    move-result v3

    .line 256
    move/from16 v34, v3

    .line 258
    new-instance v3, Ljava/util/ArrayList;

    .line 260
    move/from16 v35, v1

    .line 262
    invoke-interface {v6}, Landroid/database/Cursor;->getCount()I

    .line 265
    move-result v1

    .line 266
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 269
    :goto_0
    invoke-interface {v6}, Landroid/database/Cursor;->moveToNext()Z

    .line 272
    move-result v1

    .line 273
    if-eqz v1, :cond_6

    .line 275
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 278
    move-result-object v37

    .line 279
    invoke-interface {v6, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 282
    move-result v1

    .line 283
    invoke-static {v1}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 286
    move-result-object v38

    .line 287
    invoke-interface {v6, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 290
    move-result-object v39

    .line 291
    invoke-interface {v6, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 294
    move-result-object v40

    .line 295
    invoke-interface {v6, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 298
    move-result-object v1

    .line 299
    invoke-static {v1}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 302
    move-result-object v41

    .line 303
    invoke-interface {v6, v11}, Landroid/database/Cursor;->getBlob(I)[B

    .line 306
    move-result-object v1

    .line 307
    move/from16 v69, v0

    .line 309
    sget-object v0, Landroidx/work/g;->b:Landroidx/work/g$b;

    .line 311
    invoke-virtual {v0, v1}, Landroidx/work/g$b;->a([B)Landroidx/work/g;

    .line 314
    move-result-object v42

    .line 315
    invoke-interface {v6, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 318
    move-result-wide v43

    .line 319
    invoke-interface {v6, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 322
    move-result-wide v45

    .line 323
    invoke-interface {v6, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 326
    move-result-wide v47

    .line 327
    invoke-interface {v6, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 330
    move-result v50

    .line 331
    invoke-interface {v6, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 334
    move-result v0

    .line 335
    invoke-static {v0}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 338
    move-result-object v51

    .line 339
    invoke-interface {v6, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 342
    move-result-wide v52

    .line 343
    invoke-interface {v6, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 346
    move-result-wide v54

    .line 347
    move/from16 v0, v35

    .line 349
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 352
    move-result-wide v56

    .line 353
    move/from16 v1, v17

    .line 355
    invoke-interface {v6, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 358
    move-result-wide v58

    .line 359
    move/from16 v35, v0

    .line 361
    move/from16 v0, v18

    .line 363
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 366
    move-result v17

    .line 367
    if-eqz v17, :cond_0

    .line 369
    const/16 v60, 0x1

    .line 371
    :goto_1
    move/from16 v18, v0

    .line 373
    move/from16 v0, v19

    .line 375
    goto :goto_2

    .line 376
    :cond_0
    const/16 v60, 0x0

    .line 378
    goto :goto_1

    .line 379
    :goto_2
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 382
    move-result v17

    .line 383
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->f(I)Landroidx/work/o0;

    .line 386
    move-result-object v61

    .line 387
    move/from16 v19, v0

    .line 389
    move/from16 v0, v20

    .line 391
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 394
    move-result v62

    .line 395
    move/from16 v20, v0

    .line 397
    move/from16 v0, v21

    .line 399
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 402
    move-result v63

    .line 403
    move/from16 v21, v0

    .line 405
    move/from16 v0, v22

    .line 407
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 410
    move-result-wide v64

    .line 411
    move/from16 v22, v0

    .line 413
    move/from16 v0, v23

    .line 415
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 418
    move-result v66

    .line 419
    move/from16 v23, v0

    .line 421
    move/from16 v0, v24

    .line 423
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 426
    move-result v67

    .line 427
    move/from16 v24, v0

    .line 429
    move/from16 v0, v25

    .line 431
    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 434
    move-result v17

    .line 435
    if-eqz v17, :cond_1

    .line 437
    const/16 v68, 0x0

    .line 439
    :goto_3
    move/from16 v25, v0

    .line 441
    move/from16 v0, v26

    .line 443
    goto :goto_4

    .line 444
    :cond_1
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 447
    move-result-object v17

    .line 448
    move-object/from16 v68, v17

    .line 450
    goto :goto_3

    .line 451
    :goto_4
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 454
    move-result v17

    .line 455
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 458
    move-result-object v72

    .line 459
    move/from16 v26, v0

    .line 461
    move/from16 v0, v27

    .line 463
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 466
    move-result-object v17

    .line 467
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 470
    move-result-object v71

    .line 471
    move/from16 v27, v0

    .line 473
    move/from16 v0, v28

    .line 475
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 478
    move-result v17

    .line 479
    if-eqz v17, :cond_2

    .line 481
    const/16 v73, 0x1

    .line 483
    :goto_5
    move/from16 v28, v0

    .line 485
    move/from16 v0, v29

    .line 487
    goto :goto_6

    .line 488
    :cond_2
    const/16 v73, 0x0

    .line 490
    goto :goto_5

    .line 491
    :goto_6
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 494
    move-result v17

    .line 495
    if-eqz v17, :cond_3

    .line 497
    const/16 v74, 0x1

    .line 499
    :goto_7
    move/from16 v29, v0

    .line 501
    move/from16 v0, v30

    .line 503
    goto :goto_8

    .line 504
    :cond_3
    const/16 v74, 0x0

    .line 506
    goto :goto_7

    .line 507
    :goto_8
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 510
    move-result v17

    .line 511
    if-eqz v17, :cond_4

    .line 513
    const/16 v75, 0x1

    .line 515
    :goto_9
    move/from16 v30, v0

    .line 517
    move/from16 v0, v31

    .line 519
    goto :goto_a

    .line 520
    :cond_4
    const/16 v75, 0x0

    .line 522
    goto :goto_9

    .line 523
    :goto_a
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 526
    move-result v17

    .line 527
    if-eqz v17, :cond_5

    .line 529
    const/16 v76, 0x1

    .line 531
    :goto_b
    move/from16 v31, v0

    .line 533
    move/from16 v0, v32

    .line 535
    goto :goto_c

    .line 536
    :cond_5
    const/16 v76, 0x0

    .line 538
    goto :goto_b

    .line 539
    :goto_c
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 542
    move-result-wide v77

    .line 543
    move/from16 v32, v0

    .line 545
    move/from16 v0, v33

    .line 547
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 550
    move-result-wide v79

    .line 551
    move/from16 v33, v0

    .line 553
    move/from16 v0, v34

    .line 555
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 558
    move-result-object v17

    .line 559
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 562
    move-result-object v81

    .line 563
    new-instance v49, Landroidx/work/e;

    .line 565
    move-object/from16 v70, v49

    .line 567
    invoke-direct/range {v70 .. v81}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 570
    move-object/from16 v49, v70

    .line 572
    new-instance v36, Landroidx/work/impl/model/x;

    .line 574
    invoke-direct/range {v36 .. v68}, Landroidx/work/impl/model/x;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/o0;IIJIILjava/lang/String;)V

    .line 577
    move/from16 v34, v0

    .line 579
    move-object/from16 v0, v36

    .line 581
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 584
    move/from16 v17, v1

    .line 586
    move/from16 v0, v69

    .line 588
    goto/16 :goto_0

    .line 590
    :catchall_0
    move-exception v0

    .line 591
    goto :goto_d

    .line 592
    :cond_6
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 595
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 598
    return-object v3

    .line 599
    :catchall_1
    move-exception v0

    .line 600
    move-object/from16 v16, v3

    .line 602
    :goto_d
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 605
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 608
    throw v0
.end method

.method public E()Ljava/util/List;
    .locals 82
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v0, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 9
    move-result-object v3

    .line 10
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 12
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 15
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-static {v0, v3, v2, v4}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 21
    move-result-object v5

    .line 22
    :try_start_0
    const-string v0, "id"

    .line 24
    invoke-static {v5, v0}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 27
    move-result v0

    .line 28
    const-string v6, "state"

    .line 30
    invoke-static {v5, v6}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 33
    move-result v6

    .line 34
    const-string v7, "worker_class_name"

    .line 36
    invoke-static {v5, v7}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 39
    move-result v7

    .line 40
    const-string v8, "input_merger_class_name"

    .line 42
    invoke-static {v5, v8}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 45
    move-result v8

    .line 46
    const-string v9, "input"

    .line 48
    invoke-static {v5, v9}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 51
    move-result v9

    .line 52
    const-string v10, "output"

    .line 54
    invoke-static {v5, v10}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 57
    move-result v10

    .line 58
    const-string v11, "initial_delay"

    .line 60
    invoke-static {v5, v11}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 63
    move-result v11

    .line 64
    const-string v12, "interval_duration"

    .line 66
    invoke-static {v5, v12}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 69
    move-result v12

    .line 70
    const-string v13, "flex_duration"

    .line 72
    invoke-static {v5, v13}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 75
    move-result v13

    .line 76
    const-string v14, "run_attempt_count"

    .line 78
    invoke-static {v5, v14}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 81
    move-result v14

    .line 82
    const-string v15, "backoff_policy"

    .line 84
    invoke-static {v5, v15}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 87
    move-result v15

    .line 88
    const-string v2, "backoff_delay_duration"

    .line 90
    invoke-static {v5, v2}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 93
    move-result v2

    .line 94
    const-string v4, "last_enqueue_time"

    .line 96
    invoke-static {v5, v4}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 99
    move-result v4

    .line 100
    const-string v1, "minimum_retention_duration"

    .line 102
    invoke-static {v5, v1}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 105
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 106
    move-object/from16 v16, v3

    .line 108
    :try_start_1
    const-string v3, "schedule_requested_at"

    .line 110
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 113
    move-result v3

    .line 114
    move/from16 v17, v3

    .line 116
    const-string v3, "run_in_foreground"

    .line 118
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 121
    move-result v3

    .line 122
    move/from16 v18, v3

    .line 124
    const-string v3, "out_of_quota_policy"

    .line 126
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 129
    move-result v3

    .line 130
    move/from16 v19, v3

    .line 132
    const-string v3, "period_count"

    .line 134
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 137
    move-result v3

    .line 138
    move/from16 v20, v3

    .line 140
    const-string v3, "generation"

    .line 142
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 145
    move-result v3

    .line 146
    move/from16 v21, v3

    .line 148
    const-string v3, "next_schedule_time_override"

    .line 150
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 153
    move-result v3

    .line 154
    move/from16 v22, v3

    .line 156
    const-string v3, "next_schedule_time_override_generation"

    .line 158
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 161
    move-result v3

    .line 162
    move/from16 v23, v3

    .line 164
    const-string v3, "stop_reason"

    .line 166
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 169
    move-result v3

    .line 170
    move/from16 v24, v3

    .line 172
    const-string v3, "trace_tag"

    .line 174
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 177
    move-result v3

    .line 178
    move/from16 v25, v3

    .line 180
    const-string v3, "required_network_type"

    .line 182
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 185
    move-result v3

    .line 186
    move/from16 v26, v3

    .line 188
    const-string v3, "required_network_request"

    .line 190
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 193
    move-result v3

    .line 194
    move/from16 v27, v3

    .line 196
    const-string v3, "requires_charging"

    .line 198
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 201
    move-result v3

    .line 202
    move/from16 v28, v3

    .line 204
    const-string v3, "requires_device_idle"

    .line 206
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 209
    move-result v3

    .line 210
    move/from16 v29, v3

    .line 212
    const-string v3, "requires_battery_not_low"

    .line 214
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 217
    move-result v3

    .line 218
    move/from16 v30, v3

    .line 220
    const-string v3, "requires_storage_not_low"

    .line 222
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 225
    move-result v3

    .line 226
    move/from16 v31, v3

    .line 228
    const-string v3, "trigger_content_update_delay"

    .line 230
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 233
    move-result v3

    .line 234
    move/from16 v32, v3

    .line 236
    const-string v3, "trigger_max_content_delay"

    .line 238
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 241
    move-result v3

    .line 242
    move/from16 v33, v3

    .line 244
    const-string v3, "content_uri_triggers"

    .line 246
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 249
    move-result v3

    .line 250
    move/from16 v34, v3

    .line 252
    new-instance v3, Ljava/util/ArrayList;

    .line 254
    move/from16 v35, v1

    .line 256
    invoke-interface {v5}, Landroid/database/Cursor;->getCount()I

    .line 259
    move-result v1

    .line 260
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 263
    :goto_0
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 266
    move-result v1

    .line 267
    if-eqz v1, :cond_6

    .line 269
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 272
    move-result-object v37

    .line 273
    invoke-interface {v5, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 276
    move-result v1

    .line 277
    invoke-static {v1}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 280
    move-result-object v38

    .line 281
    invoke-interface {v5, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 284
    move-result-object v39

    .line 285
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 288
    move-result-object v40

    .line 289
    invoke-interface {v5, v9}, Landroid/database/Cursor;->getBlob(I)[B

    .line 292
    move-result-object v1

    .line 293
    invoke-static {v1}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 296
    move-result-object v41

    .line 297
    invoke-interface {v5, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 300
    move-result-object v1

    .line 301
    move/from16 v69, v0

    .line 303
    sget-object v0, Landroidx/work/g;->b:Landroidx/work/g$b;

    .line 305
    invoke-virtual {v0, v1}, Landroidx/work/g$b;->a([B)Landroidx/work/g;

    .line 308
    move-result-object v42

    .line 309
    invoke-interface {v5, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 312
    move-result-wide v43

    .line 313
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 316
    move-result-wide v45

    .line 317
    invoke-interface {v5, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 320
    move-result-wide v47

    .line 321
    invoke-interface {v5, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 324
    move-result v50

    .line 325
    invoke-interface {v5, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 328
    move-result v0

    .line 329
    invoke-static {v0}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 332
    move-result-object v51

    .line 333
    invoke-interface {v5, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 336
    move-result-wide v52

    .line 337
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 340
    move-result-wide v54

    .line 341
    move/from16 v0, v35

    .line 343
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 346
    move-result-wide v56

    .line 347
    move/from16 v1, v17

    .line 349
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 352
    move-result-wide v58

    .line 353
    move/from16 v35, v0

    .line 355
    move/from16 v0, v18

    .line 357
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 360
    move-result v17

    .line 361
    const/16 v18, 0x1

    .line 363
    if-eqz v17, :cond_0

    .line 365
    move/from16 v60, v18

    .line 367
    :goto_1
    move/from16 v17, v0

    .line 369
    move/from16 v0, v19

    .line 371
    goto :goto_2

    .line 372
    :cond_0
    const/16 v60, 0x0

    .line 374
    goto :goto_1

    .line 375
    :goto_2
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 378
    move-result v19

    .line 379
    invoke-static/range {v19 .. v19}, Landroidx/work/impl/model/h0;->f(I)Landroidx/work/o0;

    .line 382
    move-result-object v61

    .line 383
    move/from16 v19, v0

    .line 385
    move/from16 v0, v20

    .line 387
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 390
    move-result v62

    .line 391
    move/from16 v20, v0

    .line 393
    move/from16 v0, v21

    .line 395
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 398
    move-result v63

    .line 399
    move/from16 v21, v0

    .line 401
    move/from16 v0, v22

    .line 403
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 406
    move-result-wide v64

    .line 407
    move/from16 v22, v0

    .line 409
    move/from16 v0, v23

    .line 411
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 414
    move-result v66

    .line 415
    move/from16 v23, v0

    .line 417
    move/from16 v0, v24

    .line 419
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 422
    move-result v67

    .line 423
    move/from16 v24, v0

    .line 425
    move/from16 v0, v25

    .line 427
    invoke-interface {v5, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 430
    move-result v25

    .line 431
    if-eqz v25, :cond_1

    .line 433
    const/16 v68, 0x0

    .line 435
    :goto_3
    move/from16 v25, v0

    .line 437
    move/from16 v0, v26

    .line 439
    goto :goto_4

    .line 440
    :cond_1
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 443
    move-result-object v25

    .line 444
    move-object/from16 v68, v25

    .line 446
    goto :goto_3

    .line 447
    :goto_4
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 450
    move-result v26

    .line 451
    invoke-static/range {v26 .. v26}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 454
    move-result-object v72

    .line 455
    move/from16 v26, v0

    .line 457
    move/from16 v0, v27

    .line 459
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 462
    move-result-object v27

    .line 463
    invoke-static/range {v27 .. v27}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 466
    move-result-object v71

    .line 467
    move/from16 v27, v0

    .line 469
    move/from16 v0, v28

    .line 471
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 474
    move-result v28

    .line 475
    if-eqz v28, :cond_2

    .line 477
    move/from16 v73, v18

    .line 479
    :goto_5
    move/from16 v28, v0

    .line 481
    move/from16 v0, v29

    .line 483
    goto :goto_6

    .line 484
    :cond_2
    const/16 v73, 0x0

    .line 486
    goto :goto_5

    .line 487
    :goto_6
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 490
    move-result v29

    .line 491
    if-eqz v29, :cond_3

    .line 493
    move/from16 v74, v18

    .line 495
    :goto_7
    move/from16 v29, v0

    .line 497
    move/from16 v0, v30

    .line 499
    goto :goto_8

    .line 500
    :cond_3
    const/16 v74, 0x0

    .line 502
    goto :goto_7

    .line 503
    :goto_8
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 506
    move-result v30

    .line 507
    if-eqz v30, :cond_4

    .line 509
    move/from16 v75, v18

    .line 511
    :goto_9
    move/from16 v30, v0

    .line 513
    move/from16 v0, v31

    .line 515
    goto :goto_a

    .line 516
    :cond_4
    const/16 v75, 0x0

    .line 518
    goto :goto_9

    .line 519
    :goto_a
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 522
    move-result v31

    .line 523
    if-eqz v31, :cond_5

    .line 525
    move/from16 v76, v18

    .line 527
    :goto_b
    move/from16 v31, v0

    .line 529
    move/from16 v0, v32

    .line 531
    goto :goto_c

    .line 532
    :cond_5
    const/16 v76, 0x0

    .line 534
    goto :goto_b

    .line 535
    :goto_c
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 538
    move-result-wide v77

    .line 539
    move/from16 v32, v0

    .line 541
    move/from16 v0, v33

    .line 543
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 546
    move-result-wide v79

    .line 547
    move/from16 v33, v0

    .line 549
    move/from16 v0, v34

    .line 551
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 554
    move-result-object v18

    .line 555
    invoke-static/range {v18 .. v18}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 558
    move-result-object v81

    .line 559
    new-instance v49, Landroidx/work/e;

    .line 561
    move-object/from16 v70, v49

    .line 563
    invoke-direct/range {v70 .. v81}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 566
    move-object/from16 v49, v70

    .line 568
    new-instance v36, Landroidx/work/impl/model/x;

    .line 570
    invoke-direct/range {v36 .. v68}, Landroidx/work/impl/model/x;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/o0;IIJIILjava/lang/String;)V

    .line 573
    move/from16 v34, v0

    .line 575
    move-object/from16 v0, v36

    .line 577
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 580
    move/from16 v18, v17

    .line 582
    move/from16 v0, v69

    .line 584
    move/from16 v17, v1

    .line 586
    goto/16 :goto_0

    .line 588
    :catchall_0
    move-exception v0

    .line 589
    goto :goto_d

    .line 590
    :cond_6
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 593
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 596
    return-object v3

    .line 597
    :catchall_1
    move-exception v0

    .line 598
    move-object/from16 v16, v3

    .line 600
    :goto_d
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 603
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 606
    throw v0
.end method

.method public F(Ljava/lang/String;)Landroidx/work/impl/model/x$c;
    .locals 43
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "id"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id=?"

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v0, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 9
    move-result-object v3

    .line 10
    move-object/from16 v0, p1

    .line 12
    invoke-virtual {v3, v2, v0}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 15
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 17
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 20
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 22
    invoke-virtual {v0}, Landroidx/room/u1;->j()V

    .line 25
    :try_start_0
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-static {v0, v3, v2, v4}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 31
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 32
    :try_start_1
    new-instance v0, Ljava/util/HashMap;

    .line 34
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 37
    new-instance v6, Ljava/util/HashMap;

    .line 39
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 42
    :cond_0
    :goto_0
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 45
    move-result v7

    .line 46
    const/4 v8, 0x0

    .line 47
    if-eqz v7, :cond_2

    .line 49
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 52
    move-result-object v7

    .line 53
    invoke-virtual {v0, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 56
    move-result v9

    .line 57
    if-nez v9, :cond_1

    .line 59
    new-instance v9, Ljava/util/ArrayList;

    .line 61
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 64
    invoke-virtual {v0, v7, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    goto :goto_1

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    goto/16 :goto_6

    .line 71
    :cond_1
    :goto_1
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 74
    move-result-object v7

    .line 75
    invoke-virtual {v6, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 78
    move-result v8

    .line 79
    if-nez v8, :cond_0

    .line 81
    new-instance v8, Ljava/util/ArrayList;

    .line 83
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 86
    invoke-virtual {v6, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    goto :goto_0

    .line 90
    :cond_2
    const/4 v7, -0x1

    .line 91
    invoke-interface {v5, v7}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 94
    invoke-direct {v1, v0}, Landroidx/work/impl/model/c0;->W(Ljava/util/HashMap;)V

    .line 97
    invoke-direct {v1, v6}, Landroidx/work/impl/model/c0;->V(Ljava/util/HashMap;)V

    .line 100
    invoke-interface {v5}, Landroid/database/Cursor;->moveToFirst()Z

    .line 103
    move-result v7

    .line 104
    if-eqz v7, :cond_7

    .line 106
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 109
    move-result-object v10

    .line 110
    invoke-interface {v5, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 113
    move-result v4

    .line 114
    invoke-static {v4}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 117
    move-result-object v11

    .line 118
    const/4 v4, 0x2

    .line 119
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getBlob(I)[B

    .line 122
    move-result-object v4

    .line 123
    invoke-static {v4}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 126
    move-result-object v12

    .line 127
    const/4 v4, 0x3

    .line 128
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 131
    move-result v20

    .line 132
    const/4 v4, 0x4

    .line 133
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 136
    move-result v27

    .line 137
    const/16 v4, 0xe

    .line 139
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 142
    move-result-wide v13

    .line 143
    const/16 v4, 0xf

    .line 145
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 148
    move-result-wide v15

    .line 149
    const/16 v4, 0x10

    .line 151
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 154
    move-result-wide v17

    .line 155
    const/16 v4, 0x11

    .line 157
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 160
    move-result v4

    .line 161
    invoke-static {v4}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 164
    move-result-object v21

    .line 165
    const/16 v4, 0x12

    .line 167
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 170
    move-result-wide v22

    .line 171
    const/16 v4, 0x13

    .line 173
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 176
    move-result-wide v24

    .line 177
    const/16 v4, 0x14

    .line 179
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 182
    move-result v26

    .line 183
    const/16 v4, 0x15

    .line 185
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 188
    move-result-wide v28

    .line 189
    const/16 v4, 0x16

    .line 191
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 194
    move-result v30

    .line 195
    const/4 v4, 0x5

    .line 196
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 199
    move-result v4

    .line 200
    invoke-static {v4}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 203
    move-result-object v33

    .line 204
    const/4 v4, 0x6

    .line 205
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getBlob(I)[B

    .line 208
    move-result-object v4

    .line 209
    invoke-static {v4}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 212
    move-result-object v32

    .line 213
    const/4 v4, 0x7

    .line 214
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 217
    move-result v4

    .line 218
    if-eqz v4, :cond_3

    .line 220
    move/from16 v34, v2

    .line 222
    goto :goto_2

    .line 223
    :cond_3
    move/from16 v34, v8

    .line 225
    :goto_2
    const/16 v4, 0x8

    .line 227
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 230
    move-result v4

    .line 231
    if-eqz v4, :cond_4

    .line 233
    move/from16 v35, v2

    .line 235
    goto :goto_3

    .line 236
    :cond_4
    move/from16 v35, v8

    .line 238
    :goto_3
    const/16 v4, 0x9

    .line 240
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 243
    move-result v4

    .line 244
    if-eqz v4, :cond_5

    .line 246
    move/from16 v36, v2

    .line 248
    goto :goto_4

    .line 249
    :cond_5
    move/from16 v36, v8

    .line 251
    :goto_4
    const/16 v4, 0xa

    .line 253
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 256
    move-result v4

    .line 257
    if-eqz v4, :cond_6

    .line 259
    move/from16 v37, v2

    .line 261
    goto :goto_5

    .line 262
    :cond_6
    move/from16 v37, v8

    .line 264
    :goto_5
    const/16 v2, 0xb

    .line 266
    invoke-interface {v5, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 269
    move-result-wide v38

    .line 270
    const/16 v2, 0xc

    .line 272
    invoke-interface {v5, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 275
    move-result-wide v40

    .line 276
    const/16 v2, 0xd

    .line 278
    invoke-interface {v5, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 281
    move-result-object v2

    .line 282
    invoke-static {v2}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 285
    move-result-object v42

    .line 286
    new-instance v31, Landroidx/work/e;

    .line 288
    invoke-direct/range {v31 .. v42}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 291
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 294
    move-result-object v2

    .line 295
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 298
    move-result-object v0

    .line 299
    check-cast v0, Ljava/util/ArrayList;

    .line 301
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 304
    move-result-object v2

    .line 305
    invoke-virtual {v6, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 308
    move-result-object v2

    .line 309
    move-object/from16 v32, v2

    .line 311
    check-cast v32, Ljava/util/ArrayList;

    .line 313
    new-instance v9, Landroidx/work/impl/model/x$c;

    .line 315
    move-object/from16 v19, v31

    .line 317
    move-object/from16 v31, v0

    .line 319
    invoke-direct/range {v9 .. v32}, Landroidx/work/impl/model/x$c;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJIIJILjava/util/List;Ljava/util/List;)V

    .line 322
    move-object v4, v9

    .line 323
    :cond_7
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 325
    invoke-virtual {v0}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 328
    :try_start_2
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 331
    invoke-virtual {v3}, Landroidx/room/j2;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 334
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 336
    invoke-virtual {v0}, Landroidx/room/u1;->t()V

    .line 339
    return-object v4

    .line 340
    :catchall_1
    move-exception v0

    .line 341
    goto :goto_7

    .line 342
    :goto_6
    :try_start_3
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 345
    invoke-virtual {v3}, Landroidx/room/j2;->release()V

    .line 348
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 349
    :goto_7
    iget-object v2, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 351
    invoke-virtual {v2}, Landroidx/room/u1;->t()V

    .line 354
    throw v0
.end method

.method public G(Ljava/lang/String;)Landroidx/work/impl/model/x;
    .locals 80
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "id"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "SELECT * FROM workspec WHERE id=?"

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v0, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 9
    move-result-object v3

    .line 10
    move-object/from16 v0, p1

    .line 12
    invoke-virtual {v3, v2, v0}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 15
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 17
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 20
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-static {v0, v3, v4, v5}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 27
    move-result-object v6

    .line 28
    :try_start_0
    const-string v0, "id"

    .line 30
    invoke-static {v6, v0}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 33
    move-result v0

    .line 34
    const-string v7, "state"

    .line 36
    invoke-static {v6, v7}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 39
    move-result v7

    .line 40
    const-string v8, "worker_class_name"

    .line 42
    invoke-static {v6, v8}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 45
    move-result v8

    .line 46
    const-string v9, "input_merger_class_name"

    .line 48
    invoke-static {v6, v9}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 51
    move-result v9

    .line 52
    const-string v10, "input"

    .line 54
    invoke-static {v6, v10}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 57
    move-result v10

    .line 58
    const-string v11, "output"

    .line 60
    invoke-static {v6, v11}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 63
    move-result v11

    .line 64
    const-string v12, "initial_delay"

    .line 66
    invoke-static {v6, v12}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 69
    move-result v12

    .line 70
    const-string v13, "interval_duration"

    .line 72
    invoke-static {v6, v13}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 75
    move-result v13

    .line 76
    const-string v14, "flex_duration"

    .line 78
    invoke-static {v6, v14}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 81
    move-result v14

    .line 82
    const-string v15, "run_attempt_count"

    .line 84
    invoke-static {v6, v15}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 87
    move-result v15

    .line 88
    const-string v2, "backoff_policy"

    .line 90
    invoke-static {v6, v2}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 93
    move-result v2

    .line 94
    const-string v4, "backoff_delay_duration"

    .line 96
    invoke-static {v6, v4}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 99
    move-result v4

    .line 100
    const-string v5, "last_enqueue_time"

    .line 102
    invoke-static {v6, v5}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 105
    move-result v5

    .line 106
    const-string v1, "minimum_retention_duration"

    .line 108
    invoke-static {v6, v1}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 111
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 112
    move-object/from16 v16, v3

    .line 114
    :try_start_1
    const-string v3, "schedule_requested_at"

    .line 116
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 119
    move-result v3

    .line 120
    move/from16 v17, v3

    .line 122
    const-string v3, "run_in_foreground"

    .line 124
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 127
    move-result v3

    .line 128
    move/from16 v18, v3

    .line 130
    const-string v3, "out_of_quota_policy"

    .line 132
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 135
    move-result v3

    .line 136
    move/from16 v19, v3

    .line 138
    const-string v3, "period_count"

    .line 140
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 143
    move-result v3

    .line 144
    move/from16 v20, v3

    .line 146
    const-string v3, "generation"

    .line 148
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 151
    move-result v3

    .line 152
    move/from16 v21, v3

    .line 154
    const-string v3, "next_schedule_time_override"

    .line 156
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 159
    move-result v3

    .line 160
    move/from16 v22, v3

    .line 162
    const-string v3, "next_schedule_time_override_generation"

    .line 164
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 167
    move-result v3

    .line 168
    move/from16 v23, v3

    .line 170
    const-string v3, "stop_reason"

    .line 172
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 175
    move-result v3

    .line 176
    move/from16 v24, v3

    .line 178
    const-string v3, "trace_tag"

    .line 180
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 183
    move-result v3

    .line 184
    move/from16 v25, v3

    .line 186
    const-string v3, "required_network_type"

    .line 188
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 191
    move-result v3

    .line 192
    move/from16 v26, v3

    .line 194
    const-string v3, "required_network_request"

    .line 196
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 199
    move-result v3

    .line 200
    move/from16 v27, v3

    .line 202
    const-string v3, "requires_charging"

    .line 204
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 207
    move-result v3

    .line 208
    move/from16 v28, v3

    .line 210
    const-string v3, "requires_device_idle"

    .line 212
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 215
    move-result v3

    .line 216
    move/from16 v29, v3

    .line 218
    const-string v3, "requires_battery_not_low"

    .line 220
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 223
    move-result v3

    .line 224
    move/from16 v30, v3

    .line 226
    const-string v3, "requires_storage_not_low"

    .line 228
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 231
    move-result v3

    .line 232
    move/from16 v31, v3

    .line 234
    const-string v3, "trigger_content_update_delay"

    .line 236
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 239
    move-result v3

    .line 240
    move/from16 v32, v3

    .line 242
    const-string v3, "trigger_max_content_delay"

    .line 244
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 247
    move-result v3

    .line 248
    move/from16 v33, v3

    .line 250
    const-string v3, "content_uri_triggers"

    .line 252
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 255
    move-result v3

    .line 256
    invoke-interface {v6}, Landroid/database/Cursor;->moveToFirst()Z

    .line 259
    move-result v34

    .line 260
    if-eqz v34, :cond_6

    .line 262
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 265
    move-result-object v36

    .line 266
    invoke-interface {v6, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 269
    move-result v0

    .line 270
    invoke-static {v0}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 273
    move-result-object v37

    .line 274
    invoke-interface {v6, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 277
    move-result-object v38

    .line 278
    invoke-interface {v6, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 281
    move-result-object v39

    .line 282
    invoke-interface {v6, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 285
    move-result-object v0

    .line 286
    invoke-static {v0}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 289
    move-result-object v40

    .line 290
    invoke-interface {v6, v11}, Landroid/database/Cursor;->getBlob(I)[B

    .line 293
    move-result-object v0

    .line 294
    sget-object v7, Landroidx/work/g;->b:Landroidx/work/g$b;

    .line 296
    invoke-virtual {v7, v0}, Landroidx/work/g$b;->a([B)Landroidx/work/g;

    .line 299
    move-result-object v41

    .line 300
    invoke-interface {v6, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 303
    move-result-wide v42

    .line 304
    invoke-interface {v6, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 307
    move-result-wide v44

    .line 308
    invoke-interface {v6, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 311
    move-result-wide v46

    .line 312
    invoke-interface {v6, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 315
    move-result v49

    .line 316
    invoke-interface {v6, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 319
    move-result v0

    .line 320
    invoke-static {v0}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 323
    move-result-object v50

    .line 324
    invoke-interface {v6, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 327
    move-result-wide v51

    .line 328
    invoke-interface {v6, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 331
    move-result-wide v53

    .line 332
    invoke-interface {v6, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 335
    move-result-wide v55

    .line 336
    move/from16 v0, v17

    .line 338
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 341
    move-result-wide v57

    .line 342
    move/from16 v0, v18

    .line 344
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 347
    move-result v0

    .line 348
    if-eqz v0, :cond_0

    .line 350
    const/16 v59, 0x1

    .line 352
    :goto_0
    move/from16 v0, v19

    .line 354
    goto :goto_1

    .line 355
    :cond_0
    const/16 v59, 0x0

    .line 357
    goto :goto_0

    .line 358
    :goto_1
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 361
    move-result v0

    .line 362
    invoke-static {v0}, Landroidx/work/impl/model/h0;->f(I)Landroidx/work/o0;

    .line 365
    move-result-object v60

    .line 366
    move/from16 v0, v20

    .line 368
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 371
    move-result v61

    .line 372
    move/from16 v0, v21

    .line 374
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 377
    move-result v62

    .line 378
    move/from16 v0, v22

    .line 380
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 383
    move-result-wide v63

    .line 384
    move/from16 v0, v23

    .line 386
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 389
    move-result v65

    .line 390
    move/from16 v0, v24

    .line 392
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 395
    move-result v66

    .line 396
    move/from16 v0, v25

    .line 398
    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 401
    move-result v1

    .line 402
    if-eqz v1, :cond_1

    .line 404
    const/16 v67, 0x0

    .line 406
    :goto_2
    move/from16 v0, v26

    .line 408
    goto :goto_3

    .line 409
    :cond_1
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 412
    move-result-object v5

    .line 413
    move-object/from16 v67, v5

    .line 415
    goto :goto_2

    .line 416
    :goto_3
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 419
    move-result v0

    .line 420
    invoke-static {v0}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 423
    move-result-object v70

    .line 424
    move/from16 v0, v27

    .line 426
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 429
    move-result-object v0

    .line 430
    invoke-static {v0}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 433
    move-result-object v69

    .line 434
    move/from16 v0, v28

    .line 436
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 439
    move-result v0

    .line 440
    if-eqz v0, :cond_2

    .line 442
    const/16 v71, 0x1

    .line 444
    :goto_4
    move/from16 v0, v29

    .line 446
    goto :goto_5

    .line 447
    :cond_2
    const/16 v71, 0x0

    .line 449
    goto :goto_4

    .line 450
    :goto_5
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 453
    move-result v0

    .line 454
    if-eqz v0, :cond_3

    .line 456
    const/16 v72, 0x1

    .line 458
    :goto_6
    move/from16 v0, v30

    .line 460
    goto :goto_7

    .line 461
    :cond_3
    const/16 v72, 0x0

    .line 463
    goto :goto_6

    .line 464
    :goto_7
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 467
    move-result v0

    .line 468
    if-eqz v0, :cond_4

    .line 470
    const/16 v73, 0x1

    .line 472
    :goto_8
    move/from16 v0, v31

    .line 474
    goto :goto_9

    .line 475
    :cond_4
    const/16 v73, 0x0

    .line 477
    goto :goto_8

    .line 478
    :goto_9
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 481
    move-result v0

    .line 482
    if-eqz v0, :cond_5

    .line 484
    const/16 v74, 0x1

    .line 486
    :goto_a
    move/from16 v0, v32

    .line 488
    goto :goto_b

    .line 489
    :cond_5
    const/16 v74, 0x0

    .line 491
    goto :goto_a

    .line 492
    :goto_b
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 495
    move-result-wide v75

    .line 496
    move/from16 v0, v33

    .line 498
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 501
    move-result-wide v77

    .line 502
    invoke-interface {v6, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 505
    move-result-object v0

    .line 506
    invoke-static {v0}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 509
    move-result-object v79

    .line 510
    new-instance v48, Landroidx/work/e;

    .line 512
    move-object/from16 v68, v48

    .line 514
    invoke-direct/range {v68 .. v79}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 517
    move-object/from16 v48, v68

    .line 519
    new-instance v35, Landroidx/work/impl/model/x;

    .line 521
    invoke-direct/range {v35 .. v67}, Landroidx/work/impl/model/x;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/o0;IIJIILjava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 524
    move-object/from16 v5, v35

    .line 526
    goto :goto_c

    .line 527
    :catchall_0
    move-exception v0

    .line 528
    goto :goto_d

    .line 529
    :cond_6
    const/4 v5, 0x0

    .line 530
    :goto_c
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 533
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 536
    return-object v5

    .line 537
    :catchall_1
    move-exception v0

    .line 538
    move-object/from16 v16, v3

    .line 540
    :goto_d
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 543
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 546
    throw v0
.end method

.method public H(Ljava/lang/String;)Landroidx/lifecycle/v0;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "id"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Landroidx/lifecycle/v0<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT schedule_requested_at FROM workspec WHERE id=?"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 13
    invoke-virtual {p1}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 16
    move-result-object p1

    .line 17
    const-string v1, "workspec"

    .line 19
    filled-new-array {v1}, [Ljava/lang/String;

    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Landroidx/work/impl/model/c0$r;

    .line 25
    invoke-direct {v2, p0, v0}, Landroidx/work/impl/model/c0$r;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/j2;)V

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p1, v1, v0, v2}, Landroidx/room/s0;->r([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/v0;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public I()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->o:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 14
    invoke-virtual {v1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 23
    invoke-virtual {v2}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    :try_start_2
    iget-object v2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 28
    invoke-virtual {v2}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 31
    iget-object v2, p0, Landroidx/work/impl/model/c0;->o:Landroidx/room/o2;

    .line 33
    invoke-virtual {v2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 36
    return v1

    .line 37
    :catchall_0
    move-exception v1

    .line 38
    goto :goto_0

    .line 39
    :catchall_1
    move-exception v1

    .line 40
    :try_start_3
    iget-object v2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 42
    invoke-virtual {v2}, Landroidx/room/u1;->t()V

    .line 45
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 46
    :goto_0
    iget-object v2, p0, Landroidx/work/impl/model/c0;->o:Landroidx/room/o2;

    .line 48
    invoke-virtual {v2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 51
    throw v1
.end method

.method public J(Ljava/lang/String;J)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "id",
            "startTime"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->n:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p2, p3}, Lv3/f;->G(IJ)V

    .line 16
    const/4 p2, 0x2

    .line 17
    invoke-interface {v0, p2, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 20
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 22
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 28
    move-result p1

    .line 29
    iget-object p2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 31
    invoke-virtual {p2}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 34
    :try_start_2
    iget-object p2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 36
    invoke-virtual {p2}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 39
    iget-object p2, p0, Landroidx/work/impl/model/c0;->n:Landroidx/room/o2;

    .line 41
    invoke-virtual {p2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 44
    return p1

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_0

    .line 47
    :catchall_1
    move-exception p1

    .line 48
    :try_start_3
    iget-object p2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 50
    invoke-virtual {p2}, Landroidx/room/u1;->t()V

    .line 53
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 54
    :goto_0
    iget-object p2, p0, Landroidx/work/impl/model/c0;->n:Landroidx/room/o2;

    .line 56
    invoke-virtual {p2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 59
    throw p1
.end method

.method public K(Ljava/lang/String;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "name"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 13
    invoke-virtual {p1}, Landroidx/room/u1;->i()V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-static {p1, v0, v3, v2}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 23
    move-result-object p1

    .line 24
    :try_start_0
    new-instance v2, Ljava/util/ArrayList;

    .line 26
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 29
    move-result v4

    .line 30
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_0

    .line 39
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 42
    move-result-object v4

    .line 43
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 46
    move-result v5

    .line 47
    invoke-static {v5}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 50
    move-result-object v5

    .line 51
    new-instance v6, Landroidx/work/impl/model/x$b;

    .line 53
    invoke-direct {v6, v4, v5}, Landroidx/work/impl/model/x$b;-><init>(Ljava/lang/String;Landroidx/work/z0$c;)V

    .line 56
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception v1

    .line 61
    goto :goto_1

    .line 62
    :cond_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 65
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 68
    return-object v2

    .line 69
    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 72
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 75
    throw v1
.end method

.method public L()Lkotlinx/coroutines/flow/i;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/i<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    iget-object v2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 10
    const-string v3, "workspec"

    .line 12
    filled-new-array {v3}, [Ljava/lang/String;

    .line 15
    move-result-object v3

    .line 16
    new-instance v4, Landroidx/work/impl/model/c0$q;

    .line 18
    invoke-direct {v4, p0, v0}, Landroidx/work/impl/model/c0$q;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/j2;)V

    .line 21
    sget-object v0, Landroidx/room/m;->a:Landroidx/room/m$a;

    .line 23
    invoke-virtual {v0, v2, v1, v3, v4}, Landroidx/room/m$a;->b(Landroidx/room/u1;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lkotlinx/coroutines/flow/i;

    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public M(I)Ljava/util/List;
    .locals 82
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "schedulerLimit"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))"

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v0, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 9
    move-result-object v3

    .line 10
    move/from16 v0, p1

    .line 12
    int-to-long v4, v0

    .line 13
    invoke-virtual {v3, v2, v4, v5}, Landroidx/room/j2;->G(IJ)V

    .line 16
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 21
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    invoke-static {v0, v3, v4, v5}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 28
    move-result-object v6

    .line 29
    :try_start_0
    const-string v0, "id"

    .line 31
    invoke-static {v6, v0}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 34
    move-result v0

    .line 35
    const-string v7, "state"

    .line 37
    invoke-static {v6, v7}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 40
    move-result v7

    .line 41
    const-string v8, "worker_class_name"

    .line 43
    invoke-static {v6, v8}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 46
    move-result v8

    .line 47
    const-string v9, "input_merger_class_name"

    .line 49
    invoke-static {v6, v9}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 52
    move-result v9

    .line 53
    const-string v10, "input"

    .line 55
    invoke-static {v6, v10}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 58
    move-result v10

    .line 59
    const-string v11, "output"

    .line 61
    invoke-static {v6, v11}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 64
    move-result v11

    .line 65
    const-string v12, "initial_delay"

    .line 67
    invoke-static {v6, v12}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 70
    move-result v12

    .line 71
    const-string v13, "interval_duration"

    .line 73
    invoke-static {v6, v13}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 76
    move-result v13

    .line 77
    const-string v14, "flex_duration"

    .line 79
    invoke-static {v6, v14}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 82
    move-result v14

    .line 83
    const-string v15, "run_attempt_count"

    .line 85
    invoke-static {v6, v15}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 88
    move-result v15

    .line 89
    const-string v2, "backoff_policy"

    .line 91
    invoke-static {v6, v2}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 94
    move-result v2

    .line 95
    const-string v4, "backoff_delay_duration"

    .line 97
    invoke-static {v6, v4}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 100
    move-result v4

    .line 101
    const-string v5, "last_enqueue_time"

    .line 103
    invoke-static {v6, v5}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 106
    move-result v5

    .line 107
    const-string v1, "minimum_retention_duration"

    .line 109
    invoke-static {v6, v1}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 112
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 113
    move-object/from16 v16, v3

    .line 115
    :try_start_1
    const-string v3, "schedule_requested_at"

    .line 117
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 120
    move-result v3

    .line 121
    move/from16 v17, v3

    .line 123
    const-string v3, "run_in_foreground"

    .line 125
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 128
    move-result v3

    .line 129
    move/from16 v18, v3

    .line 131
    const-string v3, "out_of_quota_policy"

    .line 133
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 136
    move-result v3

    .line 137
    move/from16 v19, v3

    .line 139
    const-string v3, "period_count"

    .line 141
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 144
    move-result v3

    .line 145
    move/from16 v20, v3

    .line 147
    const-string v3, "generation"

    .line 149
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 152
    move-result v3

    .line 153
    move/from16 v21, v3

    .line 155
    const-string v3, "next_schedule_time_override"

    .line 157
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 160
    move-result v3

    .line 161
    move/from16 v22, v3

    .line 163
    const-string v3, "next_schedule_time_override_generation"

    .line 165
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 168
    move-result v3

    .line 169
    move/from16 v23, v3

    .line 171
    const-string v3, "stop_reason"

    .line 173
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 176
    move-result v3

    .line 177
    move/from16 v24, v3

    .line 179
    const-string v3, "trace_tag"

    .line 181
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 184
    move-result v3

    .line 185
    move/from16 v25, v3

    .line 187
    const-string v3, "required_network_type"

    .line 189
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 192
    move-result v3

    .line 193
    move/from16 v26, v3

    .line 195
    const-string v3, "required_network_request"

    .line 197
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 200
    move-result v3

    .line 201
    move/from16 v27, v3

    .line 203
    const-string v3, "requires_charging"

    .line 205
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 208
    move-result v3

    .line 209
    move/from16 v28, v3

    .line 211
    const-string v3, "requires_device_idle"

    .line 213
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 216
    move-result v3

    .line 217
    move/from16 v29, v3

    .line 219
    const-string v3, "requires_battery_not_low"

    .line 221
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 224
    move-result v3

    .line 225
    move/from16 v30, v3

    .line 227
    const-string v3, "requires_storage_not_low"

    .line 229
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 232
    move-result v3

    .line 233
    move/from16 v31, v3

    .line 235
    const-string v3, "trigger_content_update_delay"

    .line 237
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 240
    move-result v3

    .line 241
    move/from16 v32, v3

    .line 243
    const-string v3, "trigger_max_content_delay"

    .line 245
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 248
    move-result v3

    .line 249
    move/from16 v33, v3

    .line 251
    const-string v3, "content_uri_triggers"

    .line 253
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 256
    move-result v3

    .line 257
    move/from16 v34, v3

    .line 259
    new-instance v3, Ljava/util/ArrayList;

    .line 261
    move/from16 v35, v1

    .line 263
    invoke-interface {v6}, Landroid/database/Cursor;->getCount()I

    .line 266
    move-result v1

    .line 267
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 270
    :goto_0
    invoke-interface {v6}, Landroid/database/Cursor;->moveToNext()Z

    .line 273
    move-result v1

    .line 274
    if-eqz v1, :cond_6

    .line 276
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 279
    move-result-object v37

    .line 280
    invoke-interface {v6, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 283
    move-result v1

    .line 284
    invoke-static {v1}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 287
    move-result-object v38

    .line 288
    invoke-interface {v6, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 291
    move-result-object v39

    .line 292
    invoke-interface {v6, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 295
    move-result-object v40

    .line 296
    invoke-interface {v6, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 299
    move-result-object v1

    .line 300
    invoke-static {v1}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 303
    move-result-object v41

    .line 304
    invoke-interface {v6, v11}, Landroid/database/Cursor;->getBlob(I)[B

    .line 307
    move-result-object v1

    .line 308
    move/from16 v69, v0

    .line 310
    sget-object v0, Landroidx/work/g;->b:Landroidx/work/g$b;

    .line 312
    invoke-virtual {v0, v1}, Landroidx/work/g$b;->a([B)Landroidx/work/g;

    .line 315
    move-result-object v42

    .line 316
    invoke-interface {v6, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 319
    move-result-wide v43

    .line 320
    invoke-interface {v6, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 323
    move-result-wide v45

    .line 324
    invoke-interface {v6, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 327
    move-result-wide v47

    .line 328
    invoke-interface {v6, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 331
    move-result v50

    .line 332
    invoke-interface {v6, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 335
    move-result v0

    .line 336
    invoke-static {v0}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 339
    move-result-object v51

    .line 340
    invoke-interface {v6, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 343
    move-result-wide v52

    .line 344
    invoke-interface {v6, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 347
    move-result-wide v54

    .line 348
    move/from16 v0, v35

    .line 350
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 353
    move-result-wide v56

    .line 354
    move/from16 v1, v17

    .line 356
    invoke-interface {v6, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 359
    move-result-wide v58

    .line 360
    move/from16 v35, v0

    .line 362
    move/from16 v0, v18

    .line 364
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 367
    move-result v17

    .line 368
    if-eqz v17, :cond_0

    .line 370
    const/16 v60, 0x1

    .line 372
    :goto_1
    move/from16 v18, v0

    .line 374
    move/from16 v0, v19

    .line 376
    goto :goto_2

    .line 377
    :cond_0
    const/16 v60, 0x0

    .line 379
    goto :goto_1

    .line 380
    :goto_2
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 383
    move-result v17

    .line 384
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->f(I)Landroidx/work/o0;

    .line 387
    move-result-object v61

    .line 388
    move/from16 v19, v0

    .line 390
    move/from16 v0, v20

    .line 392
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 395
    move-result v62

    .line 396
    move/from16 v20, v0

    .line 398
    move/from16 v0, v21

    .line 400
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 403
    move-result v63

    .line 404
    move/from16 v21, v0

    .line 406
    move/from16 v0, v22

    .line 408
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 411
    move-result-wide v64

    .line 412
    move/from16 v22, v0

    .line 414
    move/from16 v0, v23

    .line 416
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 419
    move-result v66

    .line 420
    move/from16 v23, v0

    .line 422
    move/from16 v0, v24

    .line 424
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 427
    move-result v67

    .line 428
    move/from16 v24, v0

    .line 430
    move/from16 v0, v25

    .line 432
    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 435
    move-result v17

    .line 436
    if-eqz v17, :cond_1

    .line 438
    const/16 v68, 0x0

    .line 440
    :goto_3
    move/from16 v25, v0

    .line 442
    move/from16 v0, v26

    .line 444
    goto :goto_4

    .line 445
    :cond_1
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 448
    move-result-object v17

    .line 449
    move-object/from16 v68, v17

    .line 451
    goto :goto_3

    .line 452
    :goto_4
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 455
    move-result v17

    .line 456
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 459
    move-result-object v72

    .line 460
    move/from16 v26, v0

    .line 462
    move/from16 v0, v27

    .line 464
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 467
    move-result-object v17

    .line 468
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 471
    move-result-object v71

    .line 472
    move/from16 v27, v0

    .line 474
    move/from16 v0, v28

    .line 476
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 479
    move-result v17

    .line 480
    if-eqz v17, :cond_2

    .line 482
    const/16 v73, 0x1

    .line 484
    :goto_5
    move/from16 v28, v0

    .line 486
    move/from16 v0, v29

    .line 488
    goto :goto_6

    .line 489
    :cond_2
    const/16 v73, 0x0

    .line 491
    goto :goto_5

    .line 492
    :goto_6
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 495
    move-result v17

    .line 496
    if-eqz v17, :cond_3

    .line 498
    const/16 v74, 0x1

    .line 500
    :goto_7
    move/from16 v29, v0

    .line 502
    move/from16 v0, v30

    .line 504
    goto :goto_8

    .line 505
    :cond_3
    const/16 v74, 0x0

    .line 507
    goto :goto_7

    .line 508
    :goto_8
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 511
    move-result v17

    .line 512
    if-eqz v17, :cond_4

    .line 514
    const/16 v75, 0x1

    .line 516
    :goto_9
    move/from16 v30, v0

    .line 518
    move/from16 v0, v31

    .line 520
    goto :goto_a

    .line 521
    :cond_4
    const/16 v75, 0x0

    .line 523
    goto :goto_9

    .line 524
    :goto_a
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 527
    move-result v17

    .line 528
    if-eqz v17, :cond_5

    .line 530
    const/16 v76, 0x1

    .line 532
    :goto_b
    move/from16 v31, v0

    .line 534
    move/from16 v0, v32

    .line 536
    goto :goto_c

    .line 537
    :cond_5
    const/16 v76, 0x0

    .line 539
    goto :goto_b

    .line 540
    :goto_c
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 543
    move-result-wide v77

    .line 544
    move/from16 v32, v0

    .line 546
    move/from16 v0, v33

    .line 548
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 551
    move-result-wide v79

    .line 552
    move/from16 v33, v0

    .line 554
    move/from16 v0, v34

    .line 556
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 559
    move-result-object v17

    .line 560
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 563
    move-result-object v81

    .line 564
    new-instance v49, Landroidx/work/e;

    .line 566
    move-object/from16 v70, v49

    .line 568
    invoke-direct/range {v70 .. v81}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 571
    move-object/from16 v49, v70

    .line 573
    new-instance v36, Landroidx/work/impl/model/x;

    .line 575
    invoke-direct/range {v36 .. v68}, Landroidx/work/impl/model/x;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/o0;IIJIILjava/lang/String;)V

    .line 578
    move/from16 v34, v0

    .line 580
    move-object/from16 v0, v36

    .line 582
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 585
    move/from16 v17, v1

    .line 587
    move/from16 v0, v69

    .line 589
    goto/16 :goto_0

    .line 591
    :catchall_0
    move-exception v0

    .line 592
    goto :goto_d

    .line 593
    :cond_6
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 596
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 599
    return-object v3

    .line 600
    :catchall_1
    move-exception v0

    .line 601
    move-object/from16 v16, v3

    .line 603
    :goto_d
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 606
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 609
    throw v0
.end method

.method public N(Ljava/lang/String;Landroidx/work/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "id",
            "output"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->h:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {p2}, Landroidx/work/g;->y(Landroidx/work/g;)[B

    .line 15
    move-result-object p2

    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-interface {v0, v1, p2}, Lv3/f;->J(I[B)V

    .line 20
    const/4 p2, 0x2

    .line 21
    invoke-interface {v0, p2, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 24
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 26
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 32
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 34
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 37
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 39
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 42
    iget-object p1, p0, Landroidx/work/impl/model/c0;->h:Landroidx/room/o2;

    .line 44
    invoke-virtual {p1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_0

    .line 50
    :catchall_1
    move-exception p1

    .line 51
    :try_start_3
    iget-object p2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 53
    invoke-virtual {p2}, Landroidx/room/u1;->t()V

    .line 56
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 57
    :goto_0
    iget-object p2, p0, Landroidx/work/impl/model/c0;->h:Landroidx/room/o2;

    .line 59
    invoke-virtual {p2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 62
    throw p1
.end method

.method public O()Ljava/util/List;
    .locals 82
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "SELECT * FROM workspec WHERE state=1"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v0, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 9
    move-result-object v3

    .line 10
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 12
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 15
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-static {v0, v3, v2, v4}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 21
    move-result-object v5

    .line 22
    :try_start_0
    const-string v0, "id"

    .line 24
    invoke-static {v5, v0}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 27
    move-result v0

    .line 28
    const-string v6, "state"

    .line 30
    invoke-static {v5, v6}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 33
    move-result v6

    .line 34
    const-string v7, "worker_class_name"

    .line 36
    invoke-static {v5, v7}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 39
    move-result v7

    .line 40
    const-string v8, "input_merger_class_name"

    .line 42
    invoke-static {v5, v8}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 45
    move-result v8

    .line 46
    const-string v9, "input"

    .line 48
    invoke-static {v5, v9}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 51
    move-result v9

    .line 52
    const-string v10, "output"

    .line 54
    invoke-static {v5, v10}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 57
    move-result v10

    .line 58
    const-string v11, "initial_delay"

    .line 60
    invoke-static {v5, v11}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 63
    move-result v11

    .line 64
    const-string v12, "interval_duration"

    .line 66
    invoke-static {v5, v12}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 69
    move-result v12

    .line 70
    const-string v13, "flex_duration"

    .line 72
    invoke-static {v5, v13}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 75
    move-result v13

    .line 76
    const-string v14, "run_attempt_count"

    .line 78
    invoke-static {v5, v14}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 81
    move-result v14

    .line 82
    const-string v15, "backoff_policy"

    .line 84
    invoke-static {v5, v15}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 87
    move-result v15

    .line 88
    const-string v2, "backoff_delay_duration"

    .line 90
    invoke-static {v5, v2}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 93
    move-result v2

    .line 94
    const-string v4, "last_enqueue_time"

    .line 96
    invoke-static {v5, v4}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 99
    move-result v4

    .line 100
    const-string v1, "minimum_retention_duration"

    .line 102
    invoke-static {v5, v1}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 105
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 106
    move-object/from16 v16, v3

    .line 108
    :try_start_1
    const-string v3, "schedule_requested_at"

    .line 110
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 113
    move-result v3

    .line 114
    move/from16 v17, v3

    .line 116
    const-string v3, "run_in_foreground"

    .line 118
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 121
    move-result v3

    .line 122
    move/from16 v18, v3

    .line 124
    const-string v3, "out_of_quota_policy"

    .line 126
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 129
    move-result v3

    .line 130
    move/from16 v19, v3

    .line 132
    const-string v3, "period_count"

    .line 134
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 137
    move-result v3

    .line 138
    move/from16 v20, v3

    .line 140
    const-string v3, "generation"

    .line 142
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 145
    move-result v3

    .line 146
    move/from16 v21, v3

    .line 148
    const-string v3, "next_schedule_time_override"

    .line 150
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 153
    move-result v3

    .line 154
    move/from16 v22, v3

    .line 156
    const-string v3, "next_schedule_time_override_generation"

    .line 158
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 161
    move-result v3

    .line 162
    move/from16 v23, v3

    .line 164
    const-string v3, "stop_reason"

    .line 166
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 169
    move-result v3

    .line 170
    move/from16 v24, v3

    .line 172
    const-string v3, "trace_tag"

    .line 174
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 177
    move-result v3

    .line 178
    move/from16 v25, v3

    .line 180
    const-string v3, "required_network_type"

    .line 182
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 185
    move-result v3

    .line 186
    move/from16 v26, v3

    .line 188
    const-string v3, "required_network_request"

    .line 190
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 193
    move-result v3

    .line 194
    move/from16 v27, v3

    .line 196
    const-string v3, "requires_charging"

    .line 198
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 201
    move-result v3

    .line 202
    move/from16 v28, v3

    .line 204
    const-string v3, "requires_device_idle"

    .line 206
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 209
    move-result v3

    .line 210
    move/from16 v29, v3

    .line 212
    const-string v3, "requires_battery_not_low"

    .line 214
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 217
    move-result v3

    .line 218
    move/from16 v30, v3

    .line 220
    const-string v3, "requires_storage_not_low"

    .line 222
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 225
    move-result v3

    .line 226
    move/from16 v31, v3

    .line 228
    const-string v3, "trigger_content_update_delay"

    .line 230
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 233
    move-result v3

    .line 234
    move/from16 v32, v3

    .line 236
    const-string v3, "trigger_max_content_delay"

    .line 238
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 241
    move-result v3

    .line 242
    move/from16 v33, v3

    .line 244
    const-string v3, "content_uri_triggers"

    .line 246
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 249
    move-result v3

    .line 250
    move/from16 v34, v3

    .line 252
    new-instance v3, Ljava/util/ArrayList;

    .line 254
    move/from16 v35, v1

    .line 256
    invoke-interface {v5}, Landroid/database/Cursor;->getCount()I

    .line 259
    move-result v1

    .line 260
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 263
    :goto_0
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 266
    move-result v1

    .line 267
    if-eqz v1, :cond_6

    .line 269
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 272
    move-result-object v37

    .line 273
    invoke-interface {v5, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 276
    move-result v1

    .line 277
    invoke-static {v1}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 280
    move-result-object v38

    .line 281
    invoke-interface {v5, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 284
    move-result-object v39

    .line 285
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 288
    move-result-object v40

    .line 289
    invoke-interface {v5, v9}, Landroid/database/Cursor;->getBlob(I)[B

    .line 292
    move-result-object v1

    .line 293
    invoke-static {v1}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 296
    move-result-object v41

    .line 297
    invoke-interface {v5, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 300
    move-result-object v1

    .line 301
    move/from16 v69, v0

    .line 303
    sget-object v0, Landroidx/work/g;->b:Landroidx/work/g$b;

    .line 305
    invoke-virtual {v0, v1}, Landroidx/work/g$b;->a([B)Landroidx/work/g;

    .line 308
    move-result-object v42

    .line 309
    invoke-interface {v5, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 312
    move-result-wide v43

    .line 313
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 316
    move-result-wide v45

    .line 317
    invoke-interface {v5, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 320
    move-result-wide v47

    .line 321
    invoke-interface {v5, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 324
    move-result v50

    .line 325
    invoke-interface {v5, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 328
    move-result v0

    .line 329
    invoke-static {v0}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 332
    move-result-object v51

    .line 333
    invoke-interface {v5, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 336
    move-result-wide v52

    .line 337
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 340
    move-result-wide v54

    .line 341
    move/from16 v0, v35

    .line 343
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 346
    move-result-wide v56

    .line 347
    move/from16 v1, v17

    .line 349
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 352
    move-result-wide v58

    .line 353
    move/from16 v35, v0

    .line 355
    move/from16 v0, v18

    .line 357
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 360
    move-result v17

    .line 361
    const/16 v18, 0x1

    .line 363
    if-eqz v17, :cond_0

    .line 365
    move/from16 v60, v18

    .line 367
    :goto_1
    move/from16 v17, v0

    .line 369
    move/from16 v0, v19

    .line 371
    goto :goto_2

    .line 372
    :cond_0
    const/16 v60, 0x0

    .line 374
    goto :goto_1

    .line 375
    :goto_2
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 378
    move-result v19

    .line 379
    invoke-static/range {v19 .. v19}, Landroidx/work/impl/model/h0;->f(I)Landroidx/work/o0;

    .line 382
    move-result-object v61

    .line 383
    move/from16 v19, v0

    .line 385
    move/from16 v0, v20

    .line 387
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 390
    move-result v62

    .line 391
    move/from16 v20, v0

    .line 393
    move/from16 v0, v21

    .line 395
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 398
    move-result v63

    .line 399
    move/from16 v21, v0

    .line 401
    move/from16 v0, v22

    .line 403
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 406
    move-result-wide v64

    .line 407
    move/from16 v22, v0

    .line 409
    move/from16 v0, v23

    .line 411
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 414
    move-result v66

    .line 415
    move/from16 v23, v0

    .line 417
    move/from16 v0, v24

    .line 419
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 422
    move-result v67

    .line 423
    move/from16 v24, v0

    .line 425
    move/from16 v0, v25

    .line 427
    invoke-interface {v5, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 430
    move-result v25

    .line 431
    if-eqz v25, :cond_1

    .line 433
    const/16 v68, 0x0

    .line 435
    :goto_3
    move/from16 v25, v0

    .line 437
    move/from16 v0, v26

    .line 439
    goto :goto_4

    .line 440
    :cond_1
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 443
    move-result-object v25

    .line 444
    move-object/from16 v68, v25

    .line 446
    goto :goto_3

    .line 447
    :goto_4
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 450
    move-result v26

    .line 451
    invoke-static/range {v26 .. v26}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 454
    move-result-object v72

    .line 455
    move/from16 v26, v0

    .line 457
    move/from16 v0, v27

    .line 459
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 462
    move-result-object v27

    .line 463
    invoke-static/range {v27 .. v27}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 466
    move-result-object v71

    .line 467
    move/from16 v27, v0

    .line 469
    move/from16 v0, v28

    .line 471
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 474
    move-result v28

    .line 475
    if-eqz v28, :cond_2

    .line 477
    move/from16 v73, v18

    .line 479
    :goto_5
    move/from16 v28, v0

    .line 481
    move/from16 v0, v29

    .line 483
    goto :goto_6

    .line 484
    :cond_2
    const/16 v73, 0x0

    .line 486
    goto :goto_5

    .line 487
    :goto_6
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 490
    move-result v29

    .line 491
    if-eqz v29, :cond_3

    .line 493
    move/from16 v74, v18

    .line 495
    :goto_7
    move/from16 v29, v0

    .line 497
    move/from16 v0, v30

    .line 499
    goto :goto_8

    .line 500
    :cond_3
    const/16 v74, 0x0

    .line 502
    goto :goto_7

    .line 503
    :goto_8
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 506
    move-result v30

    .line 507
    if-eqz v30, :cond_4

    .line 509
    move/from16 v75, v18

    .line 511
    :goto_9
    move/from16 v30, v0

    .line 513
    move/from16 v0, v31

    .line 515
    goto :goto_a

    .line 516
    :cond_4
    const/16 v75, 0x0

    .line 518
    goto :goto_9

    .line 519
    :goto_a
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 522
    move-result v31

    .line 523
    if-eqz v31, :cond_5

    .line 525
    move/from16 v76, v18

    .line 527
    :goto_b
    move/from16 v31, v0

    .line 529
    move/from16 v0, v32

    .line 531
    goto :goto_c

    .line 532
    :cond_5
    const/16 v76, 0x0

    .line 534
    goto :goto_b

    .line 535
    :goto_c
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 538
    move-result-wide v77

    .line 539
    move/from16 v32, v0

    .line 541
    move/from16 v0, v33

    .line 543
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 546
    move-result-wide v79

    .line 547
    move/from16 v33, v0

    .line 549
    move/from16 v0, v34

    .line 551
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 554
    move-result-object v18

    .line 555
    invoke-static/range {v18 .. v18}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 558
    move-result-object v81

    .line 559
    new-instance v49, Landroidx/work/e;

    .line 561
    move-object/from16 v70, v49

    .line 563
    invoke-direct/range {v70 .. v81}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 566
    move-object/from16 v49, v70

    .line 568
    new-instance v36, Landroidx/work/impl/model/x;

    .line 570
    invoke-direct/range {v36 .. v68}, Landroidx/work/impl/model/x;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/o0;IIJIILjava/lang/String;)V

    .line 573
    move/from16 v34, v0

    .line 575
    move-object/from16 v0, v36

    .line 577
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 580
    move/from16 v18, v17

    .line 582
    move/from16 v0, v69

    .line 584
    move/from16 v17, v1

    .line 586
    goto/16 :goto_0

    .line 588
    :catchall_0
    move-exception v0

    .line 589
    goto :goto_d

    .line 590
    :cond_6
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 593
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 596
    return-object v3

    .line 597
    :catchall_1
    move-exception v0

    .line 598
    move-object/from16 v16, v3

    .line 600
    :goto_d
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 603
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 606
    throw v0
.end method

.method public P(Ljava/lang/String;)Lkotlinx/coroutines/flow/i;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "name"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 13
    const-string v2, "workspec"

    .line 15
    const-string v3, "workname"

    .line 17
    const-string v4, "WorkTag"

    .line 19
    const-string v5, "WorkProgress"

    .line 21
    filled-new-array {v4, v5, v2, v3}, [Ljava/lang/String;

    .line 24
    move-result-object v2

    .line 25
    new-instance v3, Landroidx/work/impl/model/c0$p;

    .line 27
    invoke-direct {v3, p0, v0}, Landroidx/work/impl/model/c0$p;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/j2;)V

    .line 30
    sget-object v0, Landroidx/room/m;->a:Landroidx/room/m$a;

    .line 32
    invoke-virtual {v0, p1, v1, v2, v3}, Landroidx/room/m$a;->b(Landroidx/room/u1;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lkotlinx/coroutines/flow/i;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public Q(Ljava/lang/String;)Ljava/util/List;
    .locals 43
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "tag"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)"

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v0, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 9
    move-result-object v3

    .line 10
    move-object/from16 v0, p1

    .line 12
    invoke-virtual {v3, v2, v0}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 15
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 17
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 20
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 22
    invoke-virtual {v0}, Landroidx/room/u1;->j()V

    .line 25
    :try_start_0
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-static {v0, v3, v2, v4}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 31
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 32
    :try_start_1
    new-instance v0, Ljava/util/HashMap;

    .line 34
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 37
    new-instance v5, Ljava/util/HashMap;

    .line 39
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 42
    :cond_0
    :goto_0
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 45
    move-result v6

    .line 46
    const/4 v7, 0x0

    .line 47
    if-eqz v6, :cond_2

    .line 49
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 52
    move-result-object v6

    .line 53
    invoke-virtual {v0, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 56
    move-result v8

    .line 57
    if-nez v8, :cond_1

    .line 59
    new-instance v8, Ljava/util/ArrayList;

    .line 61
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 64
    invoke-virtual {v0, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    goto :goto_1

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    goto/16 :goto_7

    .line 71
    :cond_1
    :goto_1
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 74
    move-result-object v6

    .line 75
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 78
    move-result v7

    .line 79
    if-nez v7, :cond_0

    .line 81
    new-instance v7, Ljava/util/ArrayList;

    .line 83
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 86
    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    goto :goto_0

    .line 90
    :cond_2
    const/4 v6, -0x1

    .line 91
    invoke-interface {v4, v6}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 94
    invoke-direct {v1, v0}, Landroidx/work/impl/model/c0;->W(Ljava/util/HashMap;)V

    .line 97
    invoke-direct {v1, v5}, Landroidx/work/impl/model/c0;->V(Ljava/util/HashMap;)V

    .line 100
    new-instance v6, Ljava/util/ArrayList;

    .line 102
    invoke-interface {v4}, Landroid/database/Cursor;->getCount()I

    .line 105
    move-result v8

    .line 106
    invoke-direct {v6, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 109
    :goto_2
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 112
    move-result v8

    .line 113
    if-eqz v8, :cond_7

    .line 115
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 118
    move-result-object v10

    .line 119
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 122
    move-result v8

    .line 123
    invoke-static {v8}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 126
    move-result-object v11

    .line 127
    const/4 v8, 0x2

    .line 128
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 131
    move-result-object v8

    .line 132
    invoke-static {v8}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 135
    move-result-object v12

    .line 136
    const/4 v8, 0x3

    .line 137
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 140
    move-result v20

    .line 141
    const/4 v8, 0x4

    .line 142
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 145
    move-result v27

    .line 146
    const/16 v8, 0xe

    .line 148
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 151
    move-result-wide v13

    .line 152
    const/16 v8, 0xf

    .line 154
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 157
    move-result-wide v15

    .line 158
    const/16 v8, 0x10

    .line 160
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 163
    move-result-wide v17

    .line 164
    const/16 v8, 0x11

    .line 166
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 169
    move-result v8

    .line 170
    invoke-static {v8}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 173
    move-result-object v21

    .line 174
    const/16 v8, 0x12

    .line 176
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 179
    move-result-wide v22

    .line 180
    const/16 v8, 0x13

    .line 182
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 185
    move-result-wide v24

    .line 186
    const/16 v8, 0x14

    .line 188
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 191
    move-result v26

    .line 192
    const/16 v8, 0x15

    .line 194
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 197
    move-result-wide v28

    .line 198
    const/16 v8, 0x16

    .line 200
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 203
    move-result v30

    .line 204
    const/4 v8, 0x5

    .line 205
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 208
    move-result v8

    .line 209
    invoke-static {v8}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 212
    move-result-object v33

    .line 213
    const/4 v8, 0x6

    .line 214
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 217
    move-result-object v8

    .line 218
    invoke-static {v8}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 221
    move-result-object v32

    .line 222
    const/4 v8, 0x7

    .line 223
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 226
    move-result v8

    .line 227
    if-eqz v8, :cond_3

    .line 229
    move/from16 v34, v2

    .line 231
    goto :goto_3

    .line 232
    :cond_3
    move/from16 v34, v7

    .line 234
    :goto_3
    const/16 v8, 0x8

    .line 236
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 239
    move-result v8

    .line 240
    if-eqz v8, :cond_4

    .line 242
    move/from16 v35, v2

    .line 244
    goto :goto_4

    .line 245
    :cond_4
    move/from16 v35, v7

    .line 247
    :goto_4
    const/16 v8, 0x9

    .line 249
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 252
    move-result v8

    .line 253
    if-eqz v8, :cond_5

    .line 255
    move/from16 v36, v2

    .line 257
    goto :goto_5

    .line 258
    :cond_5
    move/from16 v36, v7

    .line 260
    :goto_5
    const/16 v8, 0xa

    .line 262
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 265
    move-result v8

    .line 266
    if-eqz v8, :cond_6

    .line 268
    move/from16 v37, v2

    .line 270
    goto :goto_6

    .line 271
    :cond_6
    move/from16 v37, v7

    .line 273
    :goto_6
    const/16 v8, 0xb

    .line 275
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 278
    move-result-wide v38

    .line 279
    const/16 v8, 0xc

    .line 281
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 284
    move-result-wide v40

    .line 285
    const/16 v8, 0xd

    .line 287
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 290
    move-result-object v8

    .line 291
    invoke-static {v8}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 294
    move-result-object v42

    .line 295
    new-instance v31, Landroidx/work/e;

    .line 297
    invoke-direct/range {v31 .. v42}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 300
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 303
    move-result-object v8

    .line 304
    invoke-virtual {v0, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    move-result-object v8

    .line 308
    check-cast v8, Ljava/util/ArrayList;

    .line 310
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 313
    move-result-object v9

    .line 314
    invoke-virtual {v5, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    move-result-object v9

    .line 318
    move-object/from16 v32, v9

    .line 320
    check-cast v32, Ljava/util/ArrayList;

    .line 322
    new-instance v9, Landroidx/work/impl/model/x$c;

    .line 324
    move-object/from16 v19, v31

    .line 326
    move-object/from16 v31, v8

    .line 328
    invoke-direct/range {v9 .. v32}, Landroidx/work/impl/model/x$c;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJIIJILjava/util/List;Ljava/util/List;)V

    .line 331
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 334
    goto/16 :goto_2

    .line 336
    :cond_7
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 338
    invoke-virtual {v0}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 341
    :try_start_2
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 344
    invoke-virtual {v3}, Landroidx/room/j2;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 347
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 349
    invoke-virtual {v0}, Landroidx/room/u1;->t()V

    .line 352
    return-object v6

    .line 353
    :catchall_1
    move-exception v0

    .line 354
    goto :goto_8

    .line 355
    :goto_7
    :try_start_3
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 358
    invoke-virtual {v3}, Landroidx/room/j2;->release()V

    .line 361
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 362
    :goto_8
    iget-object v2, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 364
    invoke-virtual {v2}, Landroidx/room/u1;->t()V

    .line 367
    throw v0
.end method

.method public R(Ljava/lang/String;)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "id"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->j:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 16
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 24
    move-result p1

    .line 25
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 27
    invoke-virtual {v1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 30
    :try_start_2
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 32
    invoke-virtual {v1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 35
    iget-object v1, p0, Landroidx/work/impl/model/c0;->j:Landroidx/room/o2;

    .line 37
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 40
    return p1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_0

    .line 43
    :catchall_1
    move-exception p1

    .line 44
    :try_start_3
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 46
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 49
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 50
    :goto_0
    iget-object v1, p0, Landroidx/work/impl/model/c0;->j:Landroidx/room/o2;

    .line 52
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 55
    throw p1
.end method

.method public S(Ljava/util/List;)Ljava/util/List;
    .locals 43
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "ids"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN ("

    .line 5
    invoke-static {v0}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 12
    move-result v2

    .line 13
    invoke-static {v0, v2}, Landroidx/room/util/v;->a(Ljava/lang/StringBuilder;I)V

    .line 16
    const-string v3, ")"

    .line 18
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 28
    move-result-object v2

    .line 29
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    move-result-object v0

    .line 33
    const/4 v3, 0x1

    .line 34
    move v4, v3

    .line 35
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    move-result v5

    .line 39
    if-eqz v5, :cond_0

    .line 41
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Ljava/lang/String;

    .line 47
    invoke-virtual {v2, v4, v5}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 50
    add-int/2addr v4, v3

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 54
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 57
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 59
    invoke-virtual {v0}, Landroidx/room/u1;->j()V

    .line 62
    :try_start_0
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 64
    const/4 v4, 0x0

    .line 65
    invoke-static {v0, v2, v3, v4}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 68
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 69
    :try_start_1
    new-instance v0, Ljava/util/HashMap;

    .line 71
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 74
    new-instance v5, Ljava/util/HashMap;

    .line 76
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 79
    :cond_1
    :goto_1
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 82
    move-result v6

    .line 83
    const/4 v7, 0x0

    .line 84
    if-eqz v6, :cond_3

    .line 86
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 89
    move-result-object v6

    .line 90
    invoke-virtual {v0, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 93
    move-result v8

    .line 94
    if-nez v8, :cond_2

    .line 96
    new-instance v8, Ljava/util/ArrayList;

    .line 98
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 101
    invoke-virtual {v0, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    goto :goto_2

    .line 105
    :catchall_0
    move-exception v0

    .line 106
    goto/16 :goto_8

    .line 108
    :cond_2
    :goto_2
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 111
    move-result-object v6

    .line 112
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 115
    move-result v7

    .line 116
    if-nez v7, :cond_1

    .line 118
    new-instance v7, Ljava/util/ArrayList;

    .line 120
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 123
    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    goto :goto_1

    .line 127
    :cond_3
    const/4 v6, -0x1

    .line 128
    invoke-interface {v4, v6}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 131
    invoke-direct {v1, v0}, Landroidx/work/impl/model/c0;->W(Ljava/util/HashMap;)V

    .line 134
    invoke-direct {v1, v5}, Landroidx/work/impl/model/c0;->V(Ljava/util/HashMap;)V

    .line 137
    new-instance v6, Ljava/util/ArrayList;

    .line 139
    invoke-interface {v4}, Landroid/database/Cursor;->getCount()I

    .line 142
    move-result v8

    .line 143
    invoke-direct {v6, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 146
    :goto_3
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 149
    move-result v8

    .line 150
    if-eqz v8, :cond_8

    .line 152
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 155
    move-result-object v10

    .line 156
    invoke-interface {v4, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 159
    move-result v8

    .line 160
    invoke-static {v8}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 163
    move-result-object v11

    .line 164
    const/4 v8, 0x2

    .line 165
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 168
    move-result-object v8

    .line 169
    invoke-static {v8}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 172
    move-result-object v12

    .line 173
    const/4 v8, 0x3

    .line 174
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 177
    move-result v20

    .line 178
    const/4 v8, 0x4

    .line 179
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 182
    move-result v27

    .line 183
    const/16 v8, 0xe

    .line 185
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 188
    move-result-wide v13

    .line 189
    const/16 v8, 0xf

    .line 191
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 194
    move-result-wide v15

    .line 195
    const/16 v8, 0x10

    .line 197
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 200
    move-result-wide v17

    .line 201
    const/16 v8, 0x11

    .line 203
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 206
    move-result v8

    .line 207
    invoke-static {v8}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 210
    move-result-object v21

    .line 211
    const/16 v8, 0x12

    .line 213
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 216
    move-result-wide v22

    .line 217
    const/16 v8, 0x13

    .line 219
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 222
    move-result-wide v24

    .line 223
    const/16 v8, 0x14

    .line 225
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 228
    move-result v26

    .line 229
    const/16 v8, 0x15

    .line 231
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 234
    move-result-wide v28

    .line 235
    const/16 v8, 0x16

    .line 237
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 240
    move-result v30

    .line 241
    const/4 v8, 0x5

    .line 242
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 245
    move-result v8

    .line 246
    invoke-static {v8}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 249
    move-result-object v33

    .line 250
    const/4 v8, 0x6

    .line 251
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 254
    move-result-object v8

    .line 255
    invoke-static {v8}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 258
    move-result-object v32

    .line 259
    const/4 v8, 0x7

    .line 260
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 263
    move-result v8

    .line 264
    if-eqz v8, :cond_4

    .line 266
    move/from16 v34, v3

    .line 268
    goto :goto_4

    .line 269
    :cond_4
    move/from16 v34, v7

    .line 271
    :goto_4
    const/16 v8, 0x8

    .line 273
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 276
    move-result v8

    .line 277
    if-eqz v8, :cond_5

    .line 279
    move/from16 v35, v3

    .line 281
    goto :goto_5

    .line 282
    :cond_5
    move/from16 v35, v7

    .line 284
    :goto_5
    const/16 v8, 0x9

    .line 286
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 289
    move-result v8

    .line 290
    if-eqz v8, :cond_6

    .line 292
    move/from16 v36, v3

    .line 294
    goto :goto_6

    .line 295
    :cond_6
    move/from16 v36, v7

    .line 297
    :goto_6
    const/16 v8, 0xa

    .line 299
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 302
    move-result v8

    .line 303
    if-eqz v8, :cond_7

    .line 305
    move/from16 v37, v3

    .line 307
    goto :goto_7

    .line 308
    :cond_7
    move/from16 v37, v7

    .line 310
    :goto_7
    const/16 v8, 0xb

    .line 312
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 315
    move-result-wide v38

    .line 316
    const/16 v8, 0xc

    .line 318
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 321
    move-result-wide v40

    .line 322
    const/16 v8, 0xd

    .line 324
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 327
    move-result-object v8

    .line 328
    invoke-static {v8}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 331
    move-result-object v42

    .line 332
    new-instance v31, Landroidx/work/e;

    .line 334
    invoke-direct/range {v31 .. v42}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 337
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 340
    move-result-object v8

    .line 341
    invoke-virtual {v0, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    move-result-object v8

    .line 345
    check-cast v8, Ljava/util/ArrayList;

    .line 347
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 350
    move-result-object v9

    .line 351
    invoke-virtual {v5, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    move-result-object v9

    .line 355
    move-object/from16 v32, v9

    .line 357
    check-cast v32, Ljava/util/ArrayList;

    .line 359
    new-instance v9, Landroidx/work/impl/model/x$c;

    .line 361
    move-object/from16 v19, v31

    .line 363
    move-object/from16 v31, v8

    .line 365
    invoke-direct/range {v9 .. v32}, Landroidx/work/impl/model/x$c;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJIIJILjava/util/List;Ljava/util/List;)V

    .line 368
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 371
    goto/16 :goto_3

    .line 373
    :cond_8
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 375
    invoke-virtual {v0}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 378
    :try_start_2
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 381
    invoke-virtual {v2}, Landroidx/room/j2;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 384
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 386
    invoke-virtual {v0}, Landroidx/room/u1;->t()V

    .line 389
    return-object v6

    .line 390
    :catchall_1
    move-exception v0

    .line 391
    goto :goto_9

    .line 392
    :goto_8
    :try_start_3
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 395
    invoke-virtual {v2}, Landroidx/room/j2;->release()V

    .line 398
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 399
    :goto_9
    iget-object v2, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 401
    invoke-virtual {v2}, Landroidx/room/u1;->t()V

    .line 404
    throw v0
.end method

.method public a(Ljava/lang/String;I)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "id",
            "stopReason"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->r:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    int-to-long v2, p2

    .line 14
    invoke-interface {v0, v1, v2, v3}, Lv3/f;->G(IJ)V

    .line 17
    const/4 p2, 0x2

    .line 18
    invoke-interface {v0, p2, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 21
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 23
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 29
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 31
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 34
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 36
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 39
    iget-object p1, p0, Landroidx/work/impl/model/c0;->r:Landroidx/room/o2;

    .line 41
    invoke-virtual {p1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_0

    .line 47
    :catchall_1
    move-exception p1

    .line 48
    :try_start_3
    iget-object p2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 50
    invoke-virtual {p2}, Landroidx/room/u1;->t()V

    .line 53
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 54
    :goto_0
    iget-object p2, p0, Landroidx/work/impl/model/c0;->r:Landroidx/room/o2;

    .line 56
    invoke-virtual {p2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 59
    throw p1
.end method

.method public b(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "id"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->d:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 16
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 24
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 26
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 31
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    iget-object p1, p0, Landroidx/work/impl/model/c0;->d:Landroidx/room/o2;

    .line 36
    invoke-virtual {p1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_0

    .line 42
    :catchall_1
    move-exception p1

    .line 43
    :try_start_3
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 45
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 48
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 49
    :goto_0
    iget-object v1, p0, Landroidx/work/impl/model/c0;->d:Landroidx/room/o2;

    .line 51
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 54
    throw p1
.end method

.method public c(Landroidx/work/impl/model/x;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "workSpec"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 8
    invoke-virtual {v0}, Landroidx/room/u1;->j()V

    .line 11
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/model/c0;->c:Landroidx/room/y;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/room/y;->k(Ljava/lang/Object;)I

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 23
    invoke-virtual {p1}, Landroidx/room/u1;->t()V

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 30
    invoke-virtual {v0}, Landroidx/room/u1;->t()V

    .line 33
    throw p1
.end method

.method public d()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->p:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 14
    invoke-virtual {v1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 20
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 22
    invoke-virtual {v1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 25
    :try_start_2
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 27
    invoke-virtual {v1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 30
    iget-object v1, p0, Landroidx/work/impl/model/c0;->p:Landroidx/room/o2;

    .line 32
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception v1

    .line 37
    goto :goto_0

    .line 38
    :catchall_1
    move-exception v1

    .line 39
    :try_start_3
    iget-object v2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 41
    invoke-virtual {v2}, Landroidx/room/u1;->t()V

    .line 44
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 45
    :goto_0
    iget-object v2, p0, Landroidx/work/impl/model/c0;->p:Landroidx/room/o2;

    .line 47
    invoke-virtual {v2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 50
    throw v1
.end method

.method public e(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "id"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->q:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 16
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 24
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 26
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 31
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    iget-object p1, p0, Landroidx/work/impl/model/c0;->q:Landroidx/room/o2;

    .line 36
    invoke-virtual {p1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_0

    .line 42
    :catchall_1
    move-exception p1

    .line 43
    :try_start_3
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 45
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 48
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 49
    :goto_0
    iget-object v1, p0, Landroidx/work/impl/model/c0;->q:Landroidx/room/o2;

    .line 51
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 54
    throw p1
.end method

.method public f(Landroidx/work/impl/model/x;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "workSpec"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 8
    invoke-virtual {v0}, Landroidx/room/u1;->j()V

    .line 11
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/model/c0;->b:Landroidx/room/a0;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/room/a0;->l(Ljava/lang/Object;)V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 23
    invoke-virtual {p1}, Landroidx/room/u1;->t()V

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 30
    invoke-virtual {v0}, Landroidx/room/u1;->t()V

    .line 33
    throw p1
.end method

.method public g(Ljava/lang/String;J)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "id",
            "nextScheduleTimeOverrideMillis"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->l:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p2, p3}, Lv3/f;->G(IJ)V

    .line 16
    const/4 p2, 0x2

    .line 17
    invoke-interface {v0, p2, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 20
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 22
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 28
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 30
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 33
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 35
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 38
    iget-object p1, p0, Landroidx/work/impl/model/c0;->l:Landroidx/room/o2;

    .line 40
    invoke-virtual {p1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_0

    .line 46
    :catchall_1
    move-exception p1

    .line 47
    :try_start_3
    iget-object p2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 49
    invoke-virtual {p2}, Landroidx/room/u1;->t()V

    .line 52
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 53
    :goto_0
    iget-object p2, p0, Landroidx/work/impl/model/c0;->l:Landroidx/room/o2;

    .line 55
    invoke-virtual {p2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 58
    throw p1
.end method

.method public h(Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "name"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 13
    invoke-virtual {p1}, Landroidx/room/u1;->i()V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {p1, v0, v2, v1}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 23
    move-result-object p1

    .line 24
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 29
    move-result v3

    .line 30
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 39
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v1

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 52
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 55
    return-object v1

    .line 56
    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 59
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 62
    throw v1
.end method

.method public i(Ljava/util/List;)Lkotlinx/coroutines/flow/i;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "ids"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lkotlinx/coroutines/flow/i<",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN ("

    .line 3
    invoke-static {v0}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 10
    move-result v1

    .line 11
    invoke-static {v0, v1}, Landroidx/room/util/v;->a(Ljava/lang/StringBuilder;I)V

    .line 14
    const-string v2, ")"

    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 26
    move-result-object v0

    .line 27
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object p1

    .line 31
    const/4 v1, 0x1

    .line 32
    move v2, v1

    .line 33
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 39
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Ljava/lang/String;

    .line 45
    invoke-virtual {v0, v2, v3}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 48
    add-int/2addr v2, v1

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 52
    const-string v2, "WorkProgress"

    .line 54
    const-string v3, "workspec"

    .line 56
    const-string v4, "WorkTag"

    .line 58
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 61
    move-result-object v2

    .line 62
    new-instance v3, Landroidx/work/impl/model/c0$l;

    .line 64
    invoke-direct {v3, p0, v0}, Landroidx/work/impl/model/c0$l;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/j2;)V

    .line 67
    sget-object v0, Landroidx/room/m;->a:Landroidx/room/m$a;

    .line 69
    invoke-virtual {v0, p1, v1, v2, v3}, Landroidx/room/m$a;->b(Landroidx/room/u1;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lkotlinx/coroutines/flow/i;

    .line 72
    move-result-object p1

    .line 73
    return-object p1
.end method

.method public j(Ljava/lang/String;)Landroidx/work/z0$c;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "id"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT state FROM workspec WHERE id=?"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 13
    invoke-virtual {p1}, Landroidx/room/u1;->i()V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {p1, v0, v1, v2}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 23
    move-result-object p1

    .line 24
    :try_start_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_2

    .line 30
    invoke-interface {p1, v1}, Landroid/database/Cursor;->isNull(I)Z

    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 36
    move-object v1, v2

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 41
    move-result v1

    .line 42
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object v1

    .line 46
    :goto_0
    if-nez v1, :cond_1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 52
    move-result v1

    .line 53
    invoke-static {v1}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 56
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    goto :goto_1

    .line 58
    :catchall_0
    move-exception v1

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 63
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 66
    return-object v2

    .line 67
    :goto_2
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 70
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 73
    throw v1
.end method

.method public k(Ljava/lang/String;)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "id"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->f:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 16
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 24
    move-result p1

    .line 25
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 27
    invoke-virtual {v1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 30
    :try_start_2
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 32
    invoke-virtual {v1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 35
    iget-object v1, p0, Landroidx/work/impl/model/c0;->f:Landroidx/room/o2;

    .line 37
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 40
    return p1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_0

    .line 43
    :catchall_1
    move-exception p1

    .line 44
    :try_start_3
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 46
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 49
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 50
    :goto_0
    iget-object v1, p0, Landroidx/work/impl/model/c0;->f:Landroidx/room/o2;

    .line 52
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 55
    throw p1
.end method

.method public l(Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "tag"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 13
    invoke-virtual {p1}, Landroidx/room/u1;->i()V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {p1, v0, v2, v1}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 23
    move-result-object p1

    .line 24
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 29
    move-result v3

    .line 30
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 39
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v1

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 52
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 55
    return-object v1

    .line 56
    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 59
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 62
    throw v1
.end method

.method public m(Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "id"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Landroidx/work/g;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 13
    invoke-virtual {p1}, Landroidx/room/u1;->i()V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {p1, v0, v2, v1}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 23
    move-result-object p1

    .line 24
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 29
    move-result v3

    .line 30
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 39
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 42
    move-result-object v3

    .line 43
    invoke-static {v3}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception v1

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 56
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 59
    return-object v1

    .line 60
    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 63
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 66
    throw v1
.end method

.method public n(Ljava/lang/String;)Ljava/util/List;
    .locals 43
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "name"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v0, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 9
    move-result-object v3

    .line 10
    move-object/from16 v0, p1

    .line 12
    invoke-virtual {v3, v2, v0}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 15
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 17
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 20
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 22
    invoke-virtual {v0}, Landroidx/room/u1;->j()V

    .line 25
    :try_start_0
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-static {v0, v3, v2, v4}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 31
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 32
    :try_start_1
    new-instance v0, Ljava/util/HashMap;

    .line 34
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 37
    new-instance v5, Ljava/util/HashMap;

    .line 39
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 42
    :cond_0
    :goto_0
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 45
    move-result v6

    .line 46
    const/4 v7, 0x0

    .line 47
    if-eqz v6, :cond_2

    .line 49
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 52
    move-result-object v6

    .line 53
    invoke-virtual {v0, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 56
    move-result v8

    .line 57
    if-nez v8, :cond_1

    .line 59
    new-instance v8, Ljava/util/ArrayList;

    .line 61
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 64
    invoke-virtual {v0, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    goto :goto_1

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    goto/16 :goto_7

    .line 71
    :cond_1
    :goto_1
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 74
    move-result-object v6

    .line 75
    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 78
    move-result v7

    .line 79
    if-nez v7, :cond_0

    .line 81
    new-instance v7, Ljava/util/ArrayList;

    .line 83
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 86
    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    goto :goto_0

    .line 90
    :cond_2
    const/4 v6, -0x1

    .line 91
    invoke-interface {v4, v6}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 94
    invoke-direct {v1, v0}, Landroidx/work/impl/model/c0;->W(Ljava/util/HashMap;)V

    .line 97
    invoke-direct {v1, v5}, Landroidx/work/impl/model/c0;->V(Ljava/util/HashMap;)V

    .line 100
    new-instance v6, Ljava/util/ArrayList;

    .line 102
    invoke-interface {v4}, Landroid/database/Cursor;->getCount()I

    .line 105
    move-result v8

    .line 106
    invoke-direct {v6, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 109
    :goto_2
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 112
    move-result v8

    .line 113
    if-eqz v8, :cond_7

    .line 115
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 118
    move-result-object v10

    .line 119
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 122
    move-result v8

    .line 123
    invoke-static {v8}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 126
    move-result-object v11

    .line 127
    const/4 v8, 0x2

    .line 128
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 131
    move-result-object v8

    .line 132
    invoke-static {v8}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 135
    move-result-object v12

    .line 136
    const/4 v8, 0x3

    .line 137
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 140
    move-result v20

    .line 141
    const/4 v8, 0x4

    .line 142
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 145
    move-result v27

    .line 146
    const/16 v8, 0xe

    .line 148
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 151
    move-result-wide v13

    .line 152
    const/16 v8, 0xf

    .line 154
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 157
    move-result-wide v15

    .line 158
    const/16 v8, 0x10

    .line 160
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 163
    move-result-wide v17

    .line 164
    const/16 v8, 0x11

    .line 166
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 169
    move-result v8

    .line 170
    invoke-static {v8}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 173
    move-result-object v21

    .line 174
    const/16 v8, 0x12

    .line 176
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 179
    move-result-wide v22

    .line 180
    const/16 v8, 0x13

    .line 182
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 185
    move-result-wide v24

    .line 186
    const/16 v8, 0x14

    .line 188
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 191
    move-result v26

    .line 192
    const/16 v8, 0x15

    .line 194
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 197
    move-result-wide v28

    .line 198
    const/16 v8, 0x16

    .line 200
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 203
    move-result v30

    .line 204
    const/4 v8, 0x5

    .line 205
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 208
    move-result v8

    .line 209
    invoke-static {v8}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 212
    move-result-object v33

    .line 213
    const/4 v8, 0x6

    .line 214
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 217
    move-result-object v8

    .line 218
    invoke-static {v8}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 221
    move-result-object v32

    .line 222
    const/4 v8, 0x7

    .line 223
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 226
    move-result v8

    .line 227
    if-eqz v8, :cond_3

    .line 229
    move/from16 v34, v2

    .line 231
    goto :goto_3

    .line 232
    :cond_3
    move/from16 v34, v7

    .line 234
    :goto_3
    const/16 v8, 0x8

    .line 236
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 239
    move-result v8

    .line 240
    if-eqz v8, :cond_4

    .line 242
    move/from16 v35, v2

    .line 244
    goto :goto_4

    .line 245
    :cond_4
    move/from16 v35, v7

    .line 247
    :goto_4
    const/16 v8, 0x9

    .line 249
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 252
    move-result v8

    .line 253
    if-eqz v8, :cond_5

    .line 255
    move/from16 v36, v2

    .line 257
    goto :goto_5

    .line 258
    :cond_5
    move/from16 v36, v7

    .line 260
    :goto_5
    const/16 v8, 0xa

    .line 262
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 265
    move-result v8

    .line 266
    if-eqz v8, :cond_6

    .line 268
    move/from16 v37, v2

    .line 270
    goto :goto_6

    .line 271
    :cond_6
    move/from16 v37, v7

    .line 273
    :goto_6
    const/16 v8, 0xb

    .line 275
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 278
    move-result-wide v38

    .line 279
    const/16 v8, 0xc

    .line 281
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 284
    move-result-wide v40

    .line 285
    const/16 v8, 0xd

    .line 287
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 290
    move-result-object v8

    .line 291
    invoke-static {v8}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 294
    move-result-object v42

    .line 295
    new-instance v31, Landroidx/work/e;

    .line 297
    invoke-direct/range {v31 .. v42}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 300
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 303
    move-result-object v8

    .line 304
    invoke-virtual {v0, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    move-result-object v8

    .line 308
    check-cast v8, Ljava/util/ArrayList;

    .line 310
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 313
    move-result-object v9

    .line 314
    invoke-virtual {v5, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    move-result-object v9

    .line 318
    move-object/from16 v32, v9

    .line 320
    check-cast v32, Ljava/util/ArrayList;

    .line 322
    new-instance v9, Landroidx/work/impl/model/x$c;

    .line 324
    move-object/from16 v19, v31

    .line 326
    move-object/from16 v31, v8

    .line 328
    invoke-direct/range {v9 .. v32}, Landroidx/work/impl/model/x$c;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJIIJILjava/util/List;Ljava/util/List;)V

    .line 331
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 334
    goto/16 :goto_2

    .line 336
    :cond_7
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 338
    invoke-virtual {v0}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 341
    :try_start_2
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 344
    invoke-virtual {v3}, Landroidx/room/j2;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 347
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 349
    invoke-virtual {v0}, Landroidx/room/u1;->t()V

    .line 352
    return-object v6

    .line 353
    :catchall_1
    move-exception v0

    .line 354
    goto :goto_8

    .line 355
    :goto_7
    :try_start_3
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 358
    invoke-virtual {v3}, Landroidx/room/j2;->release()V

    .line 361
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 362
    :goto_8
    iget-object v2, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 364
    invoke-virtual {v2}, Landroidx/room/u1;->t()V

    .line 367
    throw v0
.end method

.method public o(I)Ljava/util/List;
    .locals 82
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "maxLimit"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?"

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v0, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 9
    move-result-object v3

    .line 10
    move/from16 v0, p1

    .line 12
    int-to-long v4, v0

    .line 13
    invoke-virtual {v3, v2, v4, v5}, Landroidx/room/j2;->G(IJ)V

    .line 16
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 21
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    invoke-static {v0, v3, v4, v5}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 28
    move-result-object v6

    .line 29
    :try_start_0
    const-string v0, "id"

    .line 31
    invoke-static {v6, v0}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 34
    move-result v0

    .line 35
    const-string v7, "state"

    .line 37
    invoke-static {v6, v7}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 40
    move-result v7

    .line 41
    const-string v8, "worker_class_name"

    .line 43
    invoke-static {v6, v8}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 46
    move-result v8

    .line 47
    const-string v9, "input_merger_class_name"

    .line 49
    invoke-static {v6, v9}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 52
    move-result v9

    .line 53
    const-string v10, "input"

    .line 55
    invoke-static {v6, v10}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 58
    move-result v10

    .line 59
    const-string v11, "output"

    .line 61
    invoke-static {v6, v11}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 64
    move-result v11

    .line 65
    const-string v12, "initial_delay"

    .line 67
    invoke-static {v6, v12}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 70
    move-result v12

    .line 71
    const-string v13, "interval_duration"

    .line 73
    invoke-static {v6, v13}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 76
    move-result v13

    .line 77
    const-string v14, "flex_duration"

    .line 79
    invoke-static {v6, v14}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 82
    move-result v14

    .line 83
    const-string v15, "run_attempt_count"

    .line 85
    invoke-static {v6, v15}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 88
    move-result v15

    .line 89
    const-string v2, "backoff_policy"

    .line 91
    invoke-static {v6, v2}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 94
    move-result v2

    .line 95
    const-string v4, "backoff_delay_duration"

    .line 97
    invoke-static {v6, v4}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 100
    move-result v4

    .line 101
    const-string v5, "last_enqueue_time"

    .line 103
    invoke-static {v6, v5}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 106
    move-result v5

    .line 107
    const-string v1, "minimum_retention_duration"

    .line 109
    invoke-static {v6, v1}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 112
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 113
    move-object/from16 v16, v3

    .line 115
    :try_start_1
    const-string v3, "schedule_requested_at"

    .line 117
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 120
    move-result v3

    .line 121
    move/from16 v17, v3

    .line 123
    const-string v3, "run_in_foreground"

    .line 125
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 128
    move-result v3

    .line 129
    move/from16 v18, v3

    .line 131
    const-string v3, "out_of_quota_policy"

    .line 133
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 136
    move-result v3

    .line 137
    move/from16 v19, v3

    .line 139
    const-string v3, "period_count"

    .line 141
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 144
    move-result v3

    .line 145
    move/from16 v20, v3

    .line 147
    const-string v3, "generation"

    .line 149
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 152
    move-result v3

    .line 153
    move/from16 v21, v3

    .line 155
    const-string v3, "next_schedule_time_override"

    .line 157
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 160
    move-result v3

    .line 161
    move/from16 v22, v3

    .line 163
    const-string v3, "next_schedule_time_override_generation"

    .line 165
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 168
    move-result v3

    .line 169
    move/from16 v23, v3

    .line 171
    const-string v3, "stop_reason"

    .line 173
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 176
    move-result v3

    .line 177
    move/from16 v24, v3

    .line 179
    const-string v3, "trace_tag"

    .line 181
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 184
    move-result v3

    .line 185
    move/from16 v25, v3

    .line 187
    const-string v3, "required_network_type"

    .line 189
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 192
    move-result v3

    .line 193
    move/from16 v26, v3

    .line 195
    const-string v3, "required_network_request"

    .line 197
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 200
    move-result v3

    .line 201
    move/from16 v27, v3

    .line 203
    const-string v3, "requires_charging"

    .line 205
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 208
    move-result v3

    .line 209
    move/from16 v28, v3

    .line 211
    const-string v3, "requires_device_idle"

    .line 213
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 216
    move-result v3

    .line 217
    move/from16 v29, v3

    .line 219
    const-string v3, "requires_battery_not_low"

    .line 221
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 224
    move-result v3

    .line 225
    move/from16 v30, v3

    .line 227
    const-string v3, "requires_storage_not_low"

    .line 229
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 232
    move-result v3

    .line 233
    move/from16 v31, v3

    .line 235
    const-string v3, "trigger_content_update_delay"

    .line 237
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 240
    move-result v3

    .line 241
    move/from16 v32, v3

    .line 243
    const-string v3, "trigger_max_content_delay"

    .line 245
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 248
    move-result v3

    .line 249
    move/from16 v33, v3

    .line 251
    const-string v3, "content_uri_triggers"

    .line 253
    invoke-static {v6, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 256
    move-result v3

    .line 257
    move/from16 v34, v3

    .line 259
    new-instance v3, Ljava/util/ArrayList;

    .line 261
    move/from16 v35, v1

    .line 263
    invoke-interface {v6}, Landroid/database/Cursor;->getCount()I

    .line 266
    move-result v1

    .line 267
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 270
    :goto_0
    invoke-interface {v6}, Landroid/database/Cursor;->moveToNext()Z

    .line 273
    move-result v1

    .line 274
    if-eqz v1, :cond_6

    .line 276
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 279
    move-result-object v37

    .line 280
    invoke-interface {v6, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 283
    move-result v1

    .line 284
    invoke-static {v1}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 287
    move-result-object v38

    .line 288
    invoke-interface {v6, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 291
    move-result-object v39

    .line 292
    invoke-interface {v6, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 295
    move-result-object v40

    .line 296
    invoke-interface {v6, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 299
    move-result-object v1

    .line 300
    invoke-static {v1}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 303
    move-result-object v41

    .line 304
    invoke-interface {v6, v11}, Landroid/database/Cursor;->getBlob(I)[B

    .line 307
    move-result-object v1

    .line 308
    move/from16 v69, v0

    .line 310
    sget-object v0, Landroidx/work/g;->b:Landroidx/work/g$b;

    .line 312
    invoke-virtual {v0, v1}, Landroidx/work/g$b;->a([B)Landroidx/work/g;

    .line 315
    move-result-object v42

    .line 316
    invoke-interface {v6, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 319
    move-result-wide v43

    .line 320
    invoke-interface {v6, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 323
    move-result-wide v45

    .line 324
    invoke-interface {v6, v14}, Landroid/database/Cursor;->getLong(I)J

    .line 327
    move-result-wide v47

    .line 328
    invoke-interface {v6, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 331
    move-result v50

    .line 332
    invoke-interface {v6, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 335
    move-result v0

    .line 336
    invoke-static {v0}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 339
    move-result-object v51

    .line 340
    invoke-interface {v6, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 343
    move-result-wide v52

    .line 344
    invoke-interface {v6, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 347
    move-result-wide v54

    .line 348
    move/from16 v0, v35

    .line 350
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 353
    move-result-wide v56

    .line 354
    move/from16 v1, v17

    .line 356
    invoke-interface {v6, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 359
    move-result-wide v58

    .line 360
    move/from16 v35, v0

    .line 362
    move/from16 v0, v18

    .line 364
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 367
    move-result v17

    .line 368
    if-eqz v17, :cond_0

    .line 370
    const/16 v60, 0x1

    .line 372
    :goto_1
    move/from16 v18, v0

    .line 374
    move/from16 v0, v19

    .line 376
    goto :goto_2

    .line 377
    :cond_0
    const/16 v60, 0x0

    .line 379
    goto :goto_1

    .line 380
    :goto_2
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 383
    move-result v17

    .line 384
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->f(I)Landroidx/work/o0;

    .line 387
    move-result-object v61

    .line 388
    move/from16 v19, v0

    .line 390
    move/from16 v0, v20

    .line 392
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 395
    move-result v62

    .line 396
    move/from16 v20, v0

    .line 398
    move/from16 v0, v21

    .line 400
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 403
    move-result v63

    .line 404
    move/from16 v21, v0

    .line 406
    move/from16 v0, v22

    .line 408
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 411
    move-result-wide v64

    .line 412
    move/from16 v22, v0

    .line 414
    move/from16 v0, v23

    .line 416
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 419
    move-result v66

    .line 420
    move/from16 v23, v0

    .line 422
    move/from16 v0, v24

    .line 424
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 427
    move-result v67

    .line 428
    move/from16 v24, v0

    .line 430
    move/from16 v0, v25

    .line 432
    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 435
    move-result v17

    .line 436
    if-eqz v17, :cond_1

    .line 438
    const/16 v68, 0x0

    .line 440
    :goto_3
    move/from16 v25, v0

    .line 442
    move/from16 v0, v26

    .line 444
    goto :goto_4

    .line 445
    :cond_1
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 448
    move-result-object v17

    .line 449
    move-object/from16 v68, v17

    .line 451
    goto :goto_3

    .line 452
    :goto_4
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 455
    move-result v17

    .line 456
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 459
    move-result-object v72

    .line 460
    move/from16 v26, v0

    .line 462
    move/from16 v0, v27

    .line 464
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 467
    move-result-object v17

    .line 468
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 471
    move-result-object v71

    .line 472
    move/from16 v27, v0

    .line 474
    move/from16 v0, v28

    .line 476
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 479
    move-result v17

    .line 480
    if-eqz v17, :cond_2

    .line 482
    const/16 v73, 0x1

    .line 484
    :goto_5
    move/from16 v28, v0

    .line 486
    move/from16 v0, v29

    .line 488
    goto :goto_6

    .line 489
    :cond_2
    const/16 v73, 0x0

    .line 491
    goto :goto_5

    .line 492
    :goto_6
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 495
    move-result v17

    .line 496
    if-eqz v17, :cond_3

    .line 498
    const/16 v74, 0x1

    .line 500
    :goto_7
    move/from16 v29, v0

    .line 502
    move/from16 v0, v30

    .line 504
    goto :goto_8

    .line 505
    :cond_3
    const/16 v74, 0x0

    .line 507
    goto :goto_7

    .line 508
    :goto_8
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 511
    move-result v17

    .line 512
    if-eqz v17, :cond_4

    .line 514
    const/16 v75, 0x1

    .line 516
    :goto_9
    move/from16 v30, v0

    .line 518
    move/from16 v0, v31

    .line 520
    goto :goto_a

    .line 521
    :cond_4
    const/16 v75, 0x0

    .line 523
    goto :goto_9

    .line 524
    :goto_a
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 527
    move-result v17

    .line 528
    if-eqz v17, :cond_5

    .line 530
    const/16 v76, 0x1

    .line 532
    :goto_b
    move/from16 v31, v0

    .line 534
    move/from16 v0, v32

    .line 536
    goto :goto_c

    .line 537
    :cond_5
    const/16 v76, 0x0

    .line 539
    goto :goto_b

    .line 540
    :goto_c
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 543
    move-result-wide v77

    .line 544
    move/from16 v32, v0

    .line 546
    move/from16 v0, v33

    .line 548
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 551
    move-result-wide v79

    .line 552
    move/from16 v33, v0

    .line 554
    move/from16 v0, v34

    .line 556
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 559
    move-result-object v17

    .line 560
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 563
    move-result-object v81

    .line 564
    new-instance v49, Landroidx/work/e;

    .line 566
    move-object/from16 v70, v49

    .line 568
    invoke-direct/range {v70 .. v81}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 571
    move-object/from16 v49, v70

    .line 573
    new-instance v36, Landroidx/work/impl/model/x;

    .line 575
    invoke-direct/range {v36 .. v68}, Landroidx/work/impl/model/x;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/o0;IIJIILjava/lang/String;)V

    .line 578
    move/from16 v34, v0

    .line 580
    move-object/from16 v0, v36

    .line 582
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 585
    move/from16 v17, v1

    .line 587
    move/from16 v0, v69

    .line 589
    goto/16 :goto_0

    .line 591
    :catchall_0
    move-exception v0

    .line 592
    goto :goto_d

    .line 593
    :cond_6
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 596
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 599
    return-object v3

    .line 600
    :catchall_1
    move-exception v0

    .line 601
    move-object/from16 v16, v3

    .line 603
    :goto_d
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    .line 606
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 609
    throw v0
.end method

.method public p(Ljava/lang/String;)Lkotlinx/coroutines/flow/i;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "tag"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lkotlinx/coroutines/flow/i<",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 13
    const-string v2, "workspec"

    .line 15
    const-string v3, "worktag"

    .line 17
    const-string v4, "WorkTag"

    .line 19
    const-string v5, "WorkProgress"

    .line 21
    filled-new-array {v4, v5, v2, v3}, [Ljava/lang/String;

    .line 24
    move-result-object v2

    .line 25
    new-instance v3, Landroidx/work/impl/model/c0$m;

    .line 27
    invoke-direct {v3, p0, v0}, Landroidx/work/impl/model/c0$m;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/j2;)V

    .line 30
    sget-object v0, Landroidx/room/m;->a:Landroidx/room/m$a;

    .line 32
    invoke-virtual {v0, p1, v1, v2, v3}, Landroidx/room/m$a;->b(Landroidx/room/u1;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lkotlinx/coroutines/flow/i;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public q(Landroidx/work/z0$c;Ljava/lang/String;)I
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "state",
            "id"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->e:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1}, Landroidx/work/impl/model/h0;->k(Landroidx/work/z0$c;)I

    .line 15
    move-result p1

    .line 16
    int-to-long v1, p1

    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-interface {v0, p1, v1, v2}, Lv3/f;->G(IJ)V

    .line 21
    const/4 p1, 0x2

    .line 22
    invoke-interface {v0, p1, p2}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 25
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 27
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 33
    move-result p1

    .line 34
    iget-object p2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 36
    invoke-virtual {p2}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    :try_start_2
    iget-object p2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 41
    invoke-virtual {p2}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 44
    iget-object p2, p0, Landroidx/work/impl/model/c0;->e:Landroidx/room/o2;

    .line 46
    invoke-virtual {p2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 49
    return p1

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto :goto_0

    .line 52
    :catchall_1
    move-exception p1

    .line 53
    :try_start_3
    iget-object p2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 55
    invoke-virtual {p2}, Landroidx/room/u1;->t()V

    .line 58
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 59
    :goto_0
    iget-object p2, p0, Landroidx/work/impl/model/c0;->e:Landroidx/room/o2;

    .line 61
    invoke-virtual {p2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 64
    throw p1
.end method

.method public r()Landroidx/lifecycle/v0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/v0<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT id FROM workspec"

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 10
    invoke-virtual {v1}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 13
    move-result-object v1

    .line 14
    const-string v2, "workspec"

    .line 16
    filled-new-array {v2}, [Ljava/lang/String;

    .line 19
    move-result-object v2

    .line 20
    new-instance v3, Landroidx/work/impl/model/c0$i;

    .line 22
    invoke-direct {v3, p0, v0}, Landroidx/work/impl/model/c0$i;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/j2;)V

    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-virtual {v1, v2, v0, v3}, Landroidx/room/s0;->r([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/v0;

    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method

.method public s(Ljava/lang/String;)Landroidx/lifecycle/v0;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "name"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Landroidx/lifecycle/v0<",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 13
    invoke-virtual {p1}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 16
    move-result-object p1

    .line 17
    const-string v2, "WorkTag"

    .line 19
    const-string v3, "WorkProgress"

    .line 21
    const-string v4, "workspec"

    .line 23
    const-string v5, "workname"

    .line 25
    filled-new-array {v2, v3, v4, v5}, [Ljava/lang/String;

    .line 28
    move-result-object v2

    .line 29
    new-instance v3, Landroidx/work/impl/model/c0$o;

    .line 31
    invoke-direct {v3, p0, v0}, Landroidx/work/impl/model/c0$o;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/j2;)V

    .line 34
    invoke-virtual {p1, v2, v1, v3}, Landroidx/room/s0;->r([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/v0;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public t(Ljava/lang/String;J)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "id",
            "enqueueTime"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->i:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p2, p3}, Lv3/f;->G(IJ)V

    .line 16
    const/4 p2, 0x2

    .line 17
    invoke-interface {v0, p2, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 20
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 22
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 28
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 30
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 33
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 35
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 38
    iget-object p1, p0, Landroidx/work/impl/model/c0;->i:Landroidx/room/o2;

    .line 40
    invoke-virtual {p1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_0

    .line 46
    :catchall_1
    move-exception p1

    .line 47
    :try_start_3
    iget-object p2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 49
    invoke-virtual {p2}, Landroidx/room/u1;->t()V

    .line 52
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 53
    :goto_0
    iget-object p2, p0, Landroidx/work/impl/model/c0;->i:Landroidx/room/o2;

    .line 55
    invoke-virtual {p2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 58
    throw p1
.end method

.method public u(Ljava/lang/String;)Landroidx/lifecycle/v0;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "tag"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Landroidx/lifecycle/v0<",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 13
    invoke-virtual {p1}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 16
    move-result-object p1

    .line 17
    const-string v2, "WorkTag"

    .line 19
    const-string v3, "WorkProgress"

    .line 21
    const-string v4, "workspec"

    .line 23
    const-string v5, "worktag"

    .line 25
    filled-new-array {v2, v3, v4, v5}, [Ljava/lang/String;

    .line 28
    move-result-object v2

    .line 29
    new-instance v3, Landroidx/work/impl/model/c0$n;

    .line 31
    invoke-direct {v3, p0, v0}, Landroidx/work/impl/model/c0$n;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/j2;)V

    .line 34
    invoke-virtual {p1, v2, v1, v3}, Landroidx/room/s0;->r([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/v0;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public v()Ljava/util/List;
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
    const-string v0, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)"

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    iget-object v2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 10
    invoke-virtual {v2}, Landroidx/room/u1;->i()V

    .line 13
    iget-object v2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-static {v2, v0, v1, v3}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 19
    move-result-object v2

    .line 20
    :try_start_0
    new-instance v3, Ljava/util/ArrayList;

    .line 22
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 25
    move-result v4

    .line 26
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 29
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_0

    .line 35
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v1

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 48
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 51
    return-object v3

    .line 52
    :goto_1
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 55
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 58
    throw v1
.end method

.method public w()Ljava/util/List;
    .locals 82
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v0, v2}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 9
    move-result-object v3

    .line 10
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 12
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 15
    iget-object v0, v1, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-static {v0, v3, v2, v4}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 21
    move-result-object v5

    .line 22
    :try_start_0
    const-string v0, "id"

    .line 24
    invoke-static {v5, v0}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 27
    move-result v0

    .line 28
    const-string v6, "state"

    .line 30
    invoke-static {v5, v6}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 33
    move-result v6

    .line 34
    const-string v7, "worker_class_name"

    .line 36
    invoke-static {v5, v7}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 39
    move-result v7

    .line 40
    const-string v8, "input_merger_class_name"

    .line 42
    invoke-static {v5, v8}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 45
    move-result v8

    .line 46
    const-string v9, "input"

    .line 48
    invoke-static {v5, v9}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 51
    move-result v9

    .line 52
    const-string v10, "output"

    .line 54
    invoke-static {v5, v10}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 57
    move-result v10

    .line 58
    const-string v11, "initial_delay"

    .line 60
    invoke-static {v5, v11}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 63
    move-result v11

    .line 64
    const-string v12, "interval_duration"

    .line 66
    invoke-static {v5, v12}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 69
    move-result v12

    .line 70
    const-string v13, "flex_duration"

    .line 72
    invoke-static {v5, v13}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 75
    move-result v13

    .line 76
    const-string v14, "run_attempt_count"

    .line 78
    invoke-static {v5, v14}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 81
    move-result v14

    .line 82
    const-string v15, "backoff_policy"

    .line 84
    invoke-static {v5, v15}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 87
    move-result v15

    .line 88
    const-string v2, "backoff_delay_duration"

    .line 90
    invoke-static {v5, v2}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 93
    move-result v2

    .line 94
    const-string v4, "last_enqueue_time"

    .line 96
    invoke-static {v5, v4}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 99
    move-result v4

    .line 100
    const-string v1, "minimum_retention_duration"

    .line 102
    invoke-static {v5, v1}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 105
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 106
    move-object/from16 v16, v3

    .line 108
    :try_start_1
    const-string v3, "schedule_requested_at"

    .line 110
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 113
    move-result v3

    .line 114
    move/from16 v17, v3

    .line 116
    const-string v3, "run_in_foreground"

    .line 118
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 121
    move-result v3

    .line 122
    move/from16 v18, v3

    .line 124
    const-string v3, "out_of_quota_policy"

    .line 126
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 129
    move-result v3

    .line 130
    move/from16 v19, v3

    .line 132
    const-string v3, "period_count"

    .line 134
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 137
    move-result v3

    .line 138
    move/from16 v20, v3

    .line 140
    const-string v3, "generation"

    .line 142
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 145
    move-result v3

    .line 146
    move/from16 v21, v3

    .line 148
    const-string v3, "next_schedule_time_override"

    .line 150
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 153
    move-result v3

    .line 154
    move/from16 v22, v3

    .line 156
    const-string v3, "next_schedule_time_override_generation"

    .line 158
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 161
    move-result v3

    .line 162
    move/from16 v23, v3

    .line 164
    const-string v3, "stop_reason"

    .line 166
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 169
    move-result v3

    .line 170
    move/from16 v24, v3

    .line 172
    const-string v3, "trace_tag"

    .line 174
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 177
    move-result v3

    .line 178
    move/from16 v25, v3

    .line 180
    const-string v3, "required_network_type"

    .line 182
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 185
    move-result v3

    .line 186
    move/from16 v26, v3

    .line 188
    const-string v3, "required_network_request"

    .line 190
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 193
    move-result v3

    .line 194
    move/from16 v27, v3

    .line 196
    const-string v3, "requires_charging"

    .line 198
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 201
    move-result v3

    .line 202
    move/from16 v28, v3

    .line 204
    const-string v3, "requires_device_idle"

    .line 206
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 209
    move-result v3

    .line 210
    move/from16 v29, v3

    .line 212
    const-string v3, "requires_battery_not_low"

    .line 214
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 217
    move-result v3

    .line 218
    move/from16 v30, v3

    .line 220
    const-string v3, "requires_storage_not_low"

    .line 222
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 225
    move-result v3

    .line 226
    move/from16 v31, v3

    .line 228
    const-string v3, "trigger_content_update_delay"

    .line 230
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 233
    move-result v3

    .line 234
    move/from16 v32, v3

    .line 236
    const-string v3, "trigger_max_content_delay"

    .line 238
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 241
    move-result v3

    .line 242
    move/from16 v33, v3

    .line 244
    const-string v3, "content_uri_triggers"

    .line 246
    invoke-static {v5, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 249
    move-result v3

    .line 250
    move/from16 v34, v3

    .line 252
    new-instance v3, Ljava/util/ArrayList;

    .line 254
    move/from16 v35, v1

    .line 256
    invoke-interface {v5}, Landroid/database/Cursor;->getCount()I

    .line 259
    move-result v1

    .line 260
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 263
    :goto_0
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 266
    move-result v1

    .line 267
    if-eqz v1, :cond_6

    .line 269
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 272
    move-result-object v37

    .line 273
    invoke-interface {v5, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 276
    move-result v1

    .line 277
    invoke-static {v1}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 280
    move-result-object v38

    .line 281
    invoke-interface {v5, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 284
    move-result-object v39

    .line 285
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 288
    move-result-object v40

    .line 289
    invoke-interface {v5, v9}, Landroid/database/Cursor;->getBlob(I)[B

    .line 292
    move-result-object v1

    .line 293
    invoke-static {v1}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 296
    move-result-object v41

    .line 297
    invoke-interface {v5, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 300
    move-result-object v1

    .line 301
    move/from16 v69, v0

    .line 303
    sget-object v0, Landroidx/work/g;->b:Landroidx/work/g$b;

    .line 305
    invoke-virtual {v0, v1}, Landroidx/work/g$b;->a([B)Landroidx/work/g;

    .line 308
    move-result-object v42

    .line 309
    invoke-interface {v5, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 312
    move-result-wide v43

    .line 313
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 316
    move-result-wide v45

    .line 317
    invoke-interface {v5, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 320
    move-result-wide v47

    .line 321
    invoke-interface {v5, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 324
    move-result v50

    .line 325
    invoke-interface {v5, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 328
    move-result v0

    .line 329
    invoke-static {v0}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 332
    move-result-object v51

    .line 333
    invoke-interface {v5, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 336
    move-result-wide v52

    .line 337
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 340
    move-result-wide v54

    .line 341
    move/from16 v0, v35

    .line 343
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 346
    move-result-wide v56

    .line 347
    move/from16 v1, v17

    .line 349
    invoke-interface {v5, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 352
    move-result-wide v58

    .line 353
    move/from16 v35, v0

    .line 355
    move/from16 v0, v18

    .line 357
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 360
    move-result v17

    .line 361
    const/16 v18, 0x1

    .line 363
    if-eqz v17, :cond_0

    .line 365
    move/from16 v60, v18

    .line 367
    :goto_1
    move/from16 v17, v0

    .line 369
    move/from16 v0, v19

    .line 371
    goto :goto_2

    .line 372
    :cond_0
    const/16 v60, 0x0

    .line 374
    goto :goto_1

    .line 375
    :goto_2
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 378
    move-result v19

    .line 379
    invoke-static/range {v19 .. v19}, Landroidx/work/impl/model/h0;->f(I)Landroidx/work/o0;

    .line 382
    move-result-object v61

    .line 383
    move/from16 v19, v0

    .line 385
    move/from16 v0, v20

    .line 387
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 390
    move-result v62

    .line 391
    move/from16 v20, v0

    .line 393
    move/from16 v0, v21

    .line 395
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 398
    move-result v63

    .line 399
    move/from16 v21, v0

    .line 401
    move/from16 v0, v22

    .line 403
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 406
    move-result-wide v64

    .line 407
    move/from16 v22, v0

    .line 409
    move/from16 v0, v23

    .line 411
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 414
    move-result v66

    .line 415
    move/from16 v23, v0

    .line 417
    move/from16 v0, v24

    .line 419
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 422
    move-result v67

    .line 423
    move/from16 v24, v0

    .line 425
    move/from16 v0, v25

    .line 427
    invoke-interface {v5, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 430
    move-result v25

    .line 431
    if-eqz v25, :cond_1

    .line 433
    const/16 v68, 0x0

    .line 435
    :goto_3
    move/from16 v25, v0

    .line 437
    move/from16 v0, v26

    .line 439
    goto :goto_4

    .line 440
    :cond_1
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 443
    move-result-object v25

    .line 444
    move-object/from16 v68, v25

    .line 446
    goto :goto_3

    .line 447
    :goto_4
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 450
    move-result v26

    .line 451
    invoke-static/range {v26 .. v26}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 454
    move-result-object v72

    .line 455
    move/from16 v26, v0

    .line 457
    move/from16 v0, v27

    .line 459
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 462
    move-result-object v27

    .line 463
    invoke-static/range {v27 .. v27}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 466
    move-result-object v71

    .line 467
    move/from16 v27, v0

    .line 469
    move/from16 v0, v28

    .line 471
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 474
    move-result v28

    .line 475
    if-eqz v28, :cond_2

    .line 477
    move/from16 v73, v18

    .line 479
    :goto_5
    move/from16 v28, v0

    .line 481
    move/from16 v0, v29

    .line 483
    goto :goto_6

    .line 484
    :cond_2
    const/16 v73, 0x0

    .line 486
    goto :goto_5

    .line 487
    :goto_6
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 490
    move-result v29

    .line 491
    if-eqz v29, :cond_3

    .line 493
    move/from16 v74, v18

    .line 495
    :goto_7
    move/from16 v29, v0

    .line 497
    move/from16 v0, v30

    .line 499
    goto :goto_8

    .line 500
    :cond_3
    const/16 v74, 0x0

    .line 502
    goto :goto_7

    .line 503
    :goto_8
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 506
    move-result v30

    .line 507
    if-eqz v30, :cond_4

    .line 509
    move/from16 v75, v18

    .line 511
    :goto_9
    move/from16 v30, v0

    .line 513
    move/from16 v0, v31

    .line 515
    goto :goto_a

    .line 516
    :cond_4
    const/16 v75, 0x0

    .line 518
    goto :goto_9

    .line 519
    :goto_a
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 522
    move-result v31

    .line 523
    if-eqz v31, :cond_5

    .line 525
    move/from16 v76, v18

    .line 527
    :goto_b
    move/from16 v31, v0

    .line 529
    move/from16 v0, v32

    .line 531
    goto :goto_c

    .line 532
    :cond_5
    const/16 v76, 0x0

    .line 534
    goto :goto_b

    .line 535
    :goto_c
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 538
    move-result-wide v77

    .line 539
    move/from16 v32, v0

    .line 541
    move/from16 v0, v33

    .line 543
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 546
    move-result-wide v79

    .line 547
    move/from16 v33, v0

    .line 549
    move/from16 v0, v34

    .line 551
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 554
    move-result-object v18

    .line 555
    invoke-static/range {v18 .. v18}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 558
    move-result-object v81

    .line 559
    new-instance v49, Landroidx/work/e;

    .line 561
    move-object/from16 v70, v49

    .line 563
    invoke-direct/range {v70 .. v81}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 566
    move-object/from16 v49, v70

    .line 568
    new-instance v36, Landroidx/work/impl/model/x;

    .line 570
    invoke-direct/range {v36 .. v68}, Landroidx/work/impl/model/x;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/o0;IIJIILjava/lang/String;)V

    .line 573
    move/from16 v34, v0

    .line 575
    move-object/from16 v0, v36

    .line 577
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 580
    move/from16 v18, v17

    .line 582
    move/from16 v0, v69

    .line 584
    move/from16 v17, v1

    .line 586
    goto/16 :goto_0

    .line 588
    :catchall_0
    move-exception v0

    .line 589
    goto :goto_d

    .line 590
    :cond_6
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 593
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 596
    return-object v3

    .line 597
    :catchall_1
    move-exception v0

    .line 598
    move-object/from16 v16, v3

    .line 600
    :goto_d
    invoke-interface {v5}, Landroid/database/Cursor;->close()V

    .line 603
    invoke-virtual/range {v16 .. v16}, Landroidx/room/j2;->release()V

    .line 606
    throw v0
.end method

.method public x(Ljava/lang/String;)I
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "id"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/c0;->k:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-interface {v0, v1, p1}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 16
    :try_start_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 24
    move-result p1

    .line 25
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 27
    invoke-virtual {v1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 30
    :try_start_2
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 32
    invoke-virtual {v1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 35
    iget-object v1, p0, Landroidx/work/impl/model/c0;->k:Landroidx/room/o2;

    .line 37
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 40
    return p1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_0

    .line 43
    :catchall_1
    move-exception p1

    .line 44
    :try_start_3
    iget-object v1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 46
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 49
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 50
    :goto_0
    iget-object v1, p0, Landroidx/work/impl/model/c0;->k:Landroidx/room/o2;

    .line 52
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 55
    throw p1
.end method

.method public y(Ljava/util/List;)Landroidx/lifecycle/v0;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "ids"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/lifecycle/v0<",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN ("

    .line 3
    invoke-static {v0}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 10
    move-result v1

    .line 11
    invoke-static {v0, v1}, Landroidx/room/util/v;->a(Ljava/lang/StringBuilder;I)V

    .line 14
    const-string v2, ")"

    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 26
    move-result-object v0

    .line 27
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object p1

    .line 31
    const/4 v1, 0x1

    .line 32
    move v2, v1

    .line 33
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 39
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Ljava/lang/String;

    .line 45
    invoke-virtual {v0, v2, v3}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 48
    add-int/2addr v2, v1

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    iget-object p1, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 52
    invoke-virtual {p1}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 55
    move-result-object p1

    .line 56
    const-string v2, "workspec"

    .line 58
    const-string v3, "WorkTag"

    .line 60
    const-string v4, "WorkProgress"

    .line 62
    filled-new-array {v3, v4, v2}, [Ljava/lang/String;

    .line 65
    move-result-object v2

    .line 66
    new-instance v3, Landroidx/work/impl/model/c0$j;

    .line 68
    invoke-direct {v3, p0, v0}, Landroidx/work/impl/model/c0$j;-><init>(Landroidx/work/impl/model/c0;Landroidx/room/j2;)V

    .line 71
    invoke-virtual {p1, v2, v1, v3}, Landroidx/room/s0;->r([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/v0;

    .line 74
    move-result-object p1

    .line 75
    return-object p1
.end method

.method public z()I
    .locals 4

    .prologue
    .line 1
    const-string v0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)"

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    iget-object v2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 10
    invoke-virtual {v2}, Landroidx/room/u1;->i()V

    .line 13
    iget-object v2, p0, Landroidx/work/impl/model/c0;->a:Landroidx/room/u1;

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-static {v2, v0, v1, v3}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 19
    move-result-object v2

    .line 20
    :try_start_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 26
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 29
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v1

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 36
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 39
    return v1

    .line 40
    :goto_1
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 43
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 46
    throw v1
.end method
