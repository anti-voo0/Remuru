.class public final Landroidx/sqlite/db/framework/h;
.super Ljava/lang/Object;
.source "FrameworkSQLiteOpenHelper.android.kt"

# interfaces
.implements Lv3/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/sqlite/db/framework/h$a;,
        Landroidx/sqlite/db/framework/h$b;,
        Landroidx/sqlite/db/framework/h$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0000\u0018\u0000 02\u00020\u0001:\u0003\u0017\u0013\u0015B7\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001aR\u001a\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u001aR\u001b\u0010&\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\u000c\u001a\u0004\u0008\u0015\u0010#*\u0004\u0008$\u0010%R\u0016\u0010)\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\'\u0010(R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010,R\u0014\u0010/\u001a\u00020*8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010,\u00a8\u00061"
    }
    d2 = {
        "Landroidx/sqlite/db/framework/h;",
        "Lv3/e;",
        "Landroid/content/Context;",
        "context",
        "",
        "name",
        "Lv3/e$a;",
        "callback",
        "",
        "useNoBackupDirectory",
        "allowDataLossOnRecovery",
        "<init>",
        "(Landroid/content/Context;Ljava/lang/String;Lv3/e$a;ZZ)V",
        "enabled",
        "",
        "setWriteAheadLoggingEnabled",
        "(Z)V",
        "close",
        "()V",
        "a",
        "Landroid/content/Context;",
        "b",
        "Ljava/lang/String;",
        "c",
        "Lv3/e$a;",
        "d",
        "Z",
        "e",
        "Lkotlin/Lazy;",
        "Landroidx/sqlite/db/framework/h$c;",
        "f",
        "Lkotlin/Lazy;",
        "lazyDelegate",
        "g",
        "writeAheadLoggingEnabled",
        "()Landroidx/sqlite/db/framework/h$c;",
        "getDelegate$delegate",
        "(Landroidx/sqlite/db/framework/h;)Ljava/lang/Object;",
        "delegate",
        "getDatabaseName",
        "()Ljava/lang/String;",
        "databaseName",
        "Lv3/d;",
        "getWritableDatabase",
        "()Lv3/d;",
        "writableDatabase",
        "getReadableDatabase",
        "readableDatabase",
        "h",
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


# static fields
.field public static final h:Landroidx/sqlite/db/framework/h$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final i:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Lv3/e$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Z

.field private final e:Z

.field private final f:Lkotlin/Lazy;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Lazy<",
            "Landroidx/sqlite/db/framework/h$c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "SupportSQLite"

    sput-object v0, Landroidx/sqlite/db/framework/h;->i:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/sqlite/db/framework/h$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/sqlite/db/framework/h;->h:Landroidx/sqlite/db/framework/h$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lv3/e$a;)V
    .locals 9
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lv3/e$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v7, 0x18

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v1 .. v8}, Landroidx/sqlite/db/framework/h;-><init>(Landroid/content/Context;Ljava/lang/String;Lv3/e$a;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lv3/e$a;Z)V
    .locals 9
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lv3/e$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 2
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v7, 0x10

    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-direct/range {v1 .. v8}, Landroidx/sqlite/db/framework/h;-><init>(Landroid/content/Context;Ljava/lang/String;Lv3/e$a;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lv3/e$a;ZZ)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lv3/e$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/sqlite/db/framework/h;->a:Landroid/content/Context;

    .line 5
    iput-object p2, p0, Landroidx/sqlite/db/framework/h;->b:Ljava/lang/String;

    .line 6
    iput-object p3, p0, Landroidx/sqlite/db/framework/h;->c:Lv3/e$a;

    .line 7
    iput-boolean p4, p0, Landroidx/sqlite/db/framework/h;->d:Z

    .line 8
    iput-boolean p5, p0, Landroidx/sqlite/db/framework/h;->e:Z

    .line 9
    new-instance p1, Landroidx/sqlite/db/framework/g;

    invoke-direct {p1, p0}, Landroidx/sqlite/db/framework/g;-><init>(Landroidx/sqlite/db/framework/h;)V

    invoke-static {p1}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Landroidx/sqlite/db/framework/h;->f:Lkotlin/Lazy;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;Lv3/e$a;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p7, p6, 0x8

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    move p4, v0

    :cond_0
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_1

    move p6, v0

    :goto_0
    move p5, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_1
    move p6, p5

    goto :goto_0

    .line 10
    :goto_1
    invoke-direct/range {p1 .. p6}, Landroidx/sqlite/db/framework/h;-><init>(Landroid/content/Context;Ljava/lang/String;Lv3/e$a;ZZ)V

    return-void
.end method

.method public static synthetic a(Landroidx/sqlite/db/framework/h;)Landroidx/sqlite/db/framework/h$c;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/sqlite/db/framework/h;->d(Landroidx/sqlite/db/framework/h;)Landroidx/sqlite/db/framework/h$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final b()Landroidx/sqlite/db/framework/h$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/sqlite/db/framework/h;->f:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/sqlite/db/framework/h$c;

    .line 9
    return-object v0
.end method

.method private static c(Landroidx/sqlite/db/framework/h;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/sqlite/db/framework/h;->f:Lkotlin/Lazy;

    .line 3
    return-object p0
.end method

.method private static final d(Landroidx/sqlite/db/framework/h;)Landroidx/sqlite/db/framework/h$c;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/sqlite/db/framework/h;->b:Ljava/lang/String;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iget-boolean v0, p0, Landroidx/sqlite/db/framework/h;->d:Z

    .line 8
    if-eqz v0, :cond_0

    .line 10
    new-instance v0, Ljava/io/File;

    .line 12
    iget-object v2, p0, Landroidx/sqlite/db/framework/h;->a:Landroid/content/Context;

    .line 14
    invoke-static {v2}, Lv3/c$c;->a(Landroid/content/Context;)Ljava/io/File;

    .line 17
    move-result-object v2

    .line 18
    iget-object v3, p0, Landroidx/sqlite/db/framework/h;->b:Ljava/lang/String;

    .line 20
    invoke-direct {v0, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 23
    new-instance v4, Landroidx/sqlite/db/framework/h$c;

    .line 25
    iget-object v5, p0, Landroidx/sqlite/db/framework/h;->a:Landroid/content/Context;

    .line 27
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 30
    move-result-object v6

    .line 31
    new-instance v7, Landroidx/sqlite/db/framework/h$b;

    .line 33
    invoke-direct {v7, v1}, Landroidx/sqlite/db/framework/h$b;-><init>(Landroidx/sqlite/db/framework/f;)V

    .line 36
    iget-object v8, p0, Landroidx/sqlite/db/framework/h;->c:Lv3/e$a;

    .line 38
    iget-boolean v9, p0, Landroidx/sqlite/db/framework/h;->e:Z

    .line 40
    invoke-direct/range {v4 .. v9}, Landroidx/sqlite/db/framework/h$c;-><init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/framework/h$b;Lv3/e$a;Z)V

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance v5, Landroidx/sqlite/db/framework/h$c;

    .line 46
    iget-object v6, p0, Landroidx/sqlite/db/framework/h;->a:Landroid/content/Context;

    .line 48
    iget-object v7, p0, Landroidx/sqlite/db/framework/h;->b:Ljava/lang/String;

    .line 50
    new-instance v8, Landroidx/sqlite/db/framework/h$b;

    .line 52
    invoke-direct {v8, v1}, Landroidx/sqlite/db/framework/h$b;-><init>(Landroidx/sqlite/db/framework/f;)V

    .line 55
    iget-object v9, p0, Landroidx/sqlite/db/framework/h;->c:Lv3/e$a;

    .line 57
    iget-boolean v10, p0, Landroidx/sqlite/db/framework/h;->e:Z

    .line 59
    invoke-direct/range {v5 .. v10}, Landroidx/sqlite/db/framework/h$c;-><init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/framework/h$b;Lv3/e$a;Z)V

    .line 62
    move-object v4, v5

    .line 63
    :goto_0
    iget-boolean p0, p0, Landroidx/sqlite/db/framework/h;->g:Z

    .line 65
    invoke-virtual {v4, p0}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    .line 68
    return-object v4
.end method


# virtual methods
.method public close()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/sqlite/db/framework/h;->f:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->b0()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0}, Landroidx/sqlite/db/framework/h;->b()Landroidx/sqlite/db/framework/h$c;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/sqlite/db/framework/h$c;->close()V

    .line 16
    :cond_0
    return-void
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/sqlite/db/framework/h;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public getReadableDatabase()Lv3/d;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/sqlite/db/framework/h;->b()Landroidx/sqlite/db/framework/h$c;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroidx/sqlite/db/framework/h$c;->g(Z)Lv3/d;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public getWritableDatabase()Lv3/d;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/sqlite/db/framework/h;->b()Landroidx/sqlite/db/framework/h$c;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Landroidx/sqlite/db/framework/h$c;->g(Z)Lv3/d;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public setWriteAheadLoggingEnabled(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/sqlite/db/framework/h;->f:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->b0()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0}, Landroidx/sqlite/db/framework/h;->b()Landroidx/sqlite/db/framework/h$c;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p1}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    .line 16
    :cond_0
    iput-boolean p1, p0, Landroidx/sqlite/db/framework/h;->g:Z

    .line 18
    return-void
.end method
