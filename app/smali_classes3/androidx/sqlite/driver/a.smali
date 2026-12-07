.class public final Landroidx/sqlite/driver/a;
.super Ljava/lang/Object;
.source "AndroidSQLiteConnection.android.kt"

# interfaces
.implements Lu3/c;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0011\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/sqlite/driver/a;",
        "Lu3/c;",
        "Landroid/database/sqlite/SQLiteDatabase;",
        "db",
        "<init>",
        "(Landroid/database/sqlite/SQLiteDatabase;)V",
        "",
        "h0",
        "()Z",
        "",
        "sql",
        "Lu3/f;",
        "F2",
        "(Ljava/lang/String;)Lu3/f;",
        "",
        "close",
        "()V",
        "a",
        "Landroid/database/sqlite/SQLiteDatabase;",
        "()Landroid/database/sqlite/SQLiteDatabase;",
        "sqlite-framework"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Landroid/database/sqlite/SQLiteDatabase;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1
    .param p1    # Landroid/database/sqlite/SQLiteDatabase;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "db"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/sqlite/driver/a;->a:Landroid/database/sqlite/SQLiteDatabase;

    .line 11
    return-void
.end method


# virtual methods
.method public F2(Ljava/lang/String;)Lu3/f;
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "sql"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/sqlite/driver/a;->a:Landroid/database/sqlite/SQLiteDatabase;

    .line 8
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    sget-object v0, Landroidx/sqlite/driver/f;->d:Landroidx/sqlite/driver/f$a;

    .line 16
    new-instance v1, Landroidx/sqlite/db/framework/f;

    .line 18
    iget-object v2, p0, Landroidx/sqlite/driver/a;->a:Landroid/database/sqlite/SQLiteDatabase;

    .line 20
    invoke-direct {v1, v2}, Landroidx/sqlite/db/framework/f;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 23
    invoke-virtual {v0, v1, p1}, Landroidx/sqlite/driver/f$a;->a(Lv3/d;Ljava/lang/String;)Landroidx/sqlite/driver/f;

    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    const/16 p1, 0x15

    .line 30
    const-string v0, "connection is closed"

    .line 32
    invoke-static {p1, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 35
    const/4 p1, 0x0

    .line 36
    throw p1
.end method

.method public final a()Landroid/database/sqlite/SQLiteDatabase;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/sqlite/driver/a;->a:Landroid/database/sqlite/SQLiteDatabase;

    .line 3
    return-object v0
.end method

.method public close()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/sqlite/driver/a;->a:Landroid/database/sqlite/SQLiteDatabase;

    .line 3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 6
    return-void
.end method

.method public h0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/sqlite/driver/a;->a:Landroid/database/sqlite/SQLiteDatabase;

    .line 3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method
