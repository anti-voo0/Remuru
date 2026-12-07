.class public final Landroidx/work/impl/model/v;
.super Ljava/lang/Object;
.source "WorkProgressDao_Impl.java"

# interfaces
.implements Landroidx/work/impl/model/u;


# instance fields
.field private final a:Landroidx/room/u1;

.field private final b:Landroidx/room/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/a0<",
            "Landroidx/work/impl/model/t;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Landroidx/room/o2;

.field private final d:Landroidx/room/o2;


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
    iput-object p1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 6
    new-instance v0, Landroidx/work/impl/model/v$a;

    .line 8
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/v$a;-><init>(Landroidx/work/impl/model/v;Landroidx/room/u1;)V

    .line 11
    iput-object v0, p0, Landroidx/work/impl/model/v;->b:Landroidx/room/a0;

    .line 13
    new-instance v0, Landroidx/work/impl/model/v$b;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/v$b;-><init>(Landroidx/work/impl/model/v;Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/model/v;->c:Landroidx/room/o2;

    .line 20
    new-instance v0, Landroidx/work/impl/model/v$c;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/v$c;-><init>(Landroidx/work/impl/model/v;Landroidx/room/u1;)V

    .line 25
    iput-object v0, p0, Landroidx/work/impl/model/v;->d:Landroidx/room/o2;

    .line 27
    return-void
.end method

.method public static a()Ljava/util/List;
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
.method public b(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "workSpecId"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/v;->c:Landroidx/room/o2;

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
    iget-object p1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 24
    iget-object p1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 26
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 31
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    iget-object p1, p0, Landroidx/work/impl/model/v;->c:Landroidx/room/o2;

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
    iget-object v1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 45
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 48
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 49
    :goto_0
    iget-object v1, p0, Landroidx/work/impl/model/v;->c:Landroidx/room/o2;

    .line 51
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 54
    throw p1
.end method

.method public j()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/v;->d:Landroidx/room/o2;

    .line 8
    invoke-virtual {v0}, Landroidx/room/o2;->b()Lv3/i;

    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    iget-object v1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 14
    invoke-virtual {v1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 20
    iget-object v1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 22
    invoke-virtual {v1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 25
    :try_start_2
    iget-object v1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 27
    invoke-virtual {v1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 30
    iget-object v1, p0, Landroidx/work/impl/model/v;->d:Landroidx/room/o2;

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
    iget-object v2, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 41
    invoke-virtual {v2}, Landroidx/room/u1;->t()V

    .line 44
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 45
    :goto_0
    iget-object v2, p0, Landroidx/work/impl/model/v;->d:Landroidx/room/o2;

    .line 47
    invoke-virtual {v2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 50
    throw v1
.end method

.method public k(Ljava/lang/String;)Landroidx/work/g;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "workSpecId"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT progress FROM WorkProgress WHERE work_spec_id=?"

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, v1, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 11
    iget-object p1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 13
    invoke-virtual {p1}, Landroidx/room/u1;->i()V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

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
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 41
    move-result-object v1

    .line 42
    :goto_0
    if-nez v1, :cond_1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-static {v1}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 48
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    goto :goto_1

    .line 50
    :catchall_0
    move-exception v1

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 55
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 58
    return-object v2

    .line 59
    :goto_2
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 62
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 65
    throw v1
.end method

.method public l(Landroidx/work/impl/model/t;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "progress"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 8
    invoke-virtual {v0}, Landroidx/room/u1;->j()V

    .line 11
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/model/v;->b:Landroidx/room/a0;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/room/a0;->l(Ljava/lang/Object;)V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    iget-object p1, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 23
    invoke-virtual {p1}, Landroidx/room/u1;->t()V

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    iget-object v0, p0, Landroidx/work/impl/model/v;->a:Landroidx/room/u1;

    .line 30
    invoke-virtual {v0}, Landroidx/room/u1;->t()V

    .line 33
    throw p1
.end method
