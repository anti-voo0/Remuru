.class public final Landroidx/work/impl/model/n;
.super Ljava/lang/Object;
.source "SystemIdInfoDao_Impl.java"

# interfaces
.implements Landroidx/work/impl/model/m;


# instance fields
.field private final a:Landroidx/room/u1;

.field private final b:Landroidx/room/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/a0<",
            "Landroidx/work/impl/model/l;",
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
    iput-object p1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 6
    new-instance v0, Landroidx/work/impl/model/n$a;

    .line 8
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/n$a;-><init>(Landroidx/work/impl/model/n;Landroidx/room/u1;)V

    .line 11
    iput-object v0, p0, Landroidx/work/impl/model/n;->b:Landroidx/room/a0;

    .line 13
    new-instance v0, Landroidx/work/impl/model/n$b;

    .line 15
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/n$b;-><init>(Landroidx/work/impl/model/n;Landroidx/room/u1;)V

    .line 18
    iput-object v0, p0, Landroidx/work/impl/model/n;->c:Landroidx/room/o2;

    .line 20
    new-instance v0, Landroidx/work/impl/model/n$c;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/model/n$c;-><init>(Landroidx/work/impl/model/n;Landroidx/room/u1;)V

    .line 25
    iput-object v0, p0, Landroidx/work/impl/model/n;->d:Landroidx/room/o2;

    .line 27
    return-void
.end method

.method public static j()Ljava/util/List;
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
.method public b(Ljava/lang/String;I)Landroidx/work/impl/model/l;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "workSpecId",
            "generation"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?"

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-virtual {v0, v2, p1}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 12
    int-to-long p1, p2

    .line 13
    invoke-virtual {v0, v1, p1, p2}, Landroidx/room/j2;->G(IJ)V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->i()V

    .line 21
    iget-object p1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 23
    const/4 p2, 0x0

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-static {p1, v0, p2, v1}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 28
    move-result-object p1

    .line 29
    :try_start_0
    const-string p2, "work_spec_id"

    .line 31
    invoke-static {p1, p2}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 34
    move-result p2

    .line 35
    const-string v2, "generation"

    .line 37
    invoke-static {p1, v2}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 40
    move-result v2

    .line 41
    const-string v3, "system_id"

    .line 43
    invoke-static {p1, v3}, Landroidx/room/util/b;->e(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 46
    move-result v3

    .line 47
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_0

    .line 53
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 56
    move-result-object p2

    .line 57
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 60
    move-result v1

    .line 61
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 64
    move-result v2

    .line 65
    new-instance v3, Landroidx/work/impl/model/l;

    .line 67
    invoke-direct {v3, p2, v1, v2}, Landroidx/work/impl/model/l;-><init>(Ljava/lang/String;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    move-object v1, v3

    .line 71
    goto :goto_0

    .line 72
    :catchall_0
    move-exception p2

    .line 73
    goto :goto_1

    .line 74
    :cond_0
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 77
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 80
    return-object v1

    .line 81
    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 84
    invoke-virtual {v0}, Landroidx/room/j2;->release()V

    .line 87
    throw p2
.end method

.method public d(Landroidx/work/impl/model/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "systemIdInfo"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 8
    invoke-virtual {v0}, Landroidx/room/u1;->j()V

    .line 11
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/model/n;->b:Landroidx/room/a0;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/room/a0;->l(Ljava/lang/Object;)V

    .line 16
    iget-object p1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    iget-object p1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 23
    invoke-virtual {p1}, Landroidx/room/u1;->t()V

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    iget-object v0, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 30
    invoke-virtual {v0}, Landroidx/room/u1;->t()V

    .line 33
    throw p1
.end method

.method public f()Ljava/util/List;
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
    const-string v0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo"

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/room/j2;->e(Ljava/lang/String;I)Landroidx/room/j2;

    .line 7
    move-result-object v0

    .line 8
    iget-object v2, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 10
    invoke-virtual {v2}, Landroidx/room/u1;->i()V

    .line 13
    iget-object v2, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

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

.method public g(Ljava/lang/String;I)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "workSpecId",
            "generation"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/n;->c:Landroidx/room/o2;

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
    iget-object p1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 23
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 29
    iget-object p1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 31
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 34
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 36
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 39
    iget-object p1, p0, Landroidx/work/impl/model/n;->c:Landroidx/room/o2;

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
    iget-object p2, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 50
    invoke-virtual {p2}, Landroidx/room/u1;->t()V

    .line 53
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 54
    :goto_0
    iget-object p2, p0, Landroidx/work/impl/model/n;->c:Landroidx/room/o2;

    .line 56
    invoke-virtual {p2, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 59
    throw p1
.end method

.method public i(Ljava/lang/String;)V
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
    iget-object v0, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 3
    invoke-virtual {v0}, Landroidx/room/u1;->i()V

    .line 6
    iget-object v0, p0, Landroidx/work/impl/model/n;->d:Landroidx/room/o2;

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
    iget-object p1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 18
    invoke-virtual {p1}, Landroidx/room/u1;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    :try_start_1
    invoke-interface {v0}, Lv3/i;->D0()I

    .line 24
    iget-object p1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 26
    invoke-virtual {p1}, Landroidx/room/u1;->n0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    :try_start_2
    iget-object p1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 31
    invoke-virtual {p1}, Landroidx/room/u1;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    iget-object p1, p0, Landroidx/work/impl/model/n;->d:Landroidx/room/o2;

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
    iget-object v1, p0, Landroidx/work/impl/model/n;->a:Landroidx/room/u1;

    .line 45
    invoke-virtual {v1}, Landroidx/room/u1;->t()V

    .line 48
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 49
    :goto_0
    iget-object v1, p0, Landroidx/work/impl/model/n;->d:Landroidx/room/o2;

    .line 51
    invoke-virtual {v1, v0}, Landroidx/room/o2;->h(Lv3/i;)V

    .line 54
    throw p1
.end method
