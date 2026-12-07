.class public final Landroidx/work/impl/model/g0;
.super Ljava/lang/Object;
.source "WorkTagDao_Impl.java"

# interfaces
.implements Landroidx/work/impl/model/f0;


# instance fields
.field private final a:Landroidx/room/u1;

.field private final b:Landroidx/room/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/a0<",
            "Landroidx/work/impl/model/e0;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Landroidx/room/o2;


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
    iput-object p1, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 6
    new-instance v0, Landroidx/work/impl/model/g0$a;

    .line 8
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/g0$a;-><init>(Landroidx/work/impl/model/g0;Landroidx/room/u1;)V

    .line 11
    iput-object v0, p0, Landroidx/work/impl/model/g0;->b:Landroidx/room/a0;

    .line 13
    new-instance v0, Landroidx/work/impl/model/g0$b;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/g0$b;-><init>(Landroidx/work/impl/model/g0;Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/model/g0;->c:Landroidx/room/o2;

    .line 20
    return-void
.end method

.method public static g()Ljava/util/List;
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
.method public a(Ljava/lang/String;)V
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
    iget-object v0, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/g0;->c:Landroidx/room/o2;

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
    iget-object p1, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 24
    iget-object p1, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 26
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 31
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    iget-object p1, p0, Landroidx/work/impl/model/g0;->c:Landroidx/room/o2;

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
    iget-object v1, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 45
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 48
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 49
    :goto_0
    iget-object v1, p0, Landroidx/work/impl/model/g0;->c:Landroidx/room/o2;

    .line 51
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 54
    throw p1
.end method

.method public d(Ljava/lang/String;)Ljava/util/List;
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
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 13
    invoke-virtual {p1}, Landroidx/room/u1;->i()V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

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

.method public e(Landroidx/work/impl/model/e0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "workTag"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 8
    invoke-virtual {v0}, Landroidx/room/u1;->j()V

    .line 11
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/model/g0;->b:Landroidx/room/a0;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/room/a0;->l(Ljava/lang/Object;)V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    iget-object p1, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 23
    invoke-virtual {p1}, Landroidx/room/u1;->t()V

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    iget-object v0, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 30
    invoke-virtual {v0}, Landroidx/room/u1;->t()V

    .line 33
    throw p1
.end method

.method public f(Ljava/lang/String;)Ljava/util/List;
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
    const-string v0, "SELECT work_spec_id FROM worktag WHERE tag=?"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

    .line 13
    invoke-virtual {p1}, Landroidx/room/u1;->i()V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/g0;->a:Landroidx/room/u1;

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
