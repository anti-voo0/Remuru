.class public final Landroidx/work/impl/utils/p;
.super Ljava/lang/Object;
.source "IdGenerator.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/work/impl/utils/p;",
        "",
        "Landroidx/work/impl/WorkDatabase;",
        "workDatabase",
        "<init>",
        "(Landroidx/work/impl/WorkDatabase;)V",
        "",
        "minInclusive",
        "maxInclusive",
        "e",
        "(II)I",
        "c",
        "()I",
        "a",
        "Landroidx/work/impl/WorkDatabase;",
        "work-runtime_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Landroidx/work/impl/WorkDatabase;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/work/impl/WorkDatabase;)V
    .locals 1
    .param p1    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "workDatabase"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/work/impl/utils/p;->a:Landroidx/work/impl/WorkDatabase;

    .line 11
    return-void
.end method

.method public static synthetic a(Landroidx/work/impl/utils/p;II)Ljava/lang/Integer;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/work/impl/utils/p;->f(Landroidx/work/impl/utils/p;II)Ljava/lang/Integer;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/work/impl/utils/p;)Ljava/lang/Integer;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/work/impl/utils/p;->d(Landroidx/work/impl/utils/p;)Ljava/lang/Integer;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/work/impl/utils/p;)Ljava/lang/Integer;
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/work/impl/utils/p;->a:Landroidx/work/impl/WorkDatabase;

    .line 3
    const-string v0, "next_alarm_manager_id"

    .line 5
    invoke-static {p0, v0}, Landroidx/work/impl/utils/q;->a(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)I

    .line 8
    move-result p0

    .line 9
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static final f(Landroidx/work/impl/utils/p;II)Ljava/lang/Integer;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/p;->a:Landroidx/work/impl/WorkDatabase;

    .line 3
    const-string v1, "next_job_scheduler_id"

    .line 5
    invoke-static {v0, v1}, Landroidx/work/impl/utils/q;->a(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)I

    .line 8
    move-result v0

    .line 9
    if-gt p1, v0, :cond_0

    .line 11
    if-gt v0, p2, :cond_0

    .line 13
    move p1, v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p0, p0, Landroidx/work/impl/utils/p;->a:Landroidx/work/impl/WorkDatabase;

    .line 17
    add-int/lit8 p2, p1, 0x1

    .line 19
    invoke-static {p0, v1, p2}, Landroidx/work/impl/utils/q;->b(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;I)V

    .line 22
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method


# virtual methods
.method public final c()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/p;->a:Landroidx/work/impl/WorkDatabase;

    .line 3
    new-instance v1, Landroidx/work/impl/utils/n;

    .line 5
    invoke-direct {v1, p0}, Landroidx/work/impl/utils/n;-><init>(Landroidx/work/impl/utils/p;)V

    .line 8
    invoke-virtual {v0, v1}, Landroidx/room/u1;->h0(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    const-string v1, "workDatabase.runInTransa\u2026NAGER_ID_KEY) }\n        )"

    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    check-cast v0, Ljava/lang/Number;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 22
    move-result v0

    .line 23
    return v0
.end method

.method public final e(II)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/p;->a:Landroidx/work/impl/WorkDatabase;

    .line 3
    new-instance v1, Landroidx/work/impl/utils/o;

    .line 5
    invoke-direct {v1, p0, p1, p2}, Landroidx/work/impl/utils/o;-><init>(Landroidx/work/impl/utils/p;II)V

    .line 8
    invoke-virtual {v0, v1}, Landroidx/room/u1;->h0(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    const-string p2, "workDatabase.runInTransa\u2026d\n            }\n        )"

    .line 14
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    check-cast p1, Ljava/lang/Number;

    .line 19
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 22
    move-result p1

    .line 23
    return p1
.end method
