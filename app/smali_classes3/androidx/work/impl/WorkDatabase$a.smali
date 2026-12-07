.class public final Landroidx/work/impl/WorkDatabase$a;
.super Ljava/lang/Object;
.source "WorkDatabase.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/work/impl/WorkDatabase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J/\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/work/impl/WorkDatabase$a;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Ljava/util/concurrent/Executor;",
        "queryExecutor",
        "Landroidx/work/b;",
        "clock",
        "",
        "useTestDatabase",
        "Landroidx/work/impl/WorkDatabase;",
        "b",
        "(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/work/b;Z)Landroidx/work/impl/WorkDatabase;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Landroid/content/Context;Lv3/e$b;)Lv3/e;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/work/impl/WorkDatabase$a;->c(Landroid/content/Context;Lv3/e$b;)Lv3/e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroid/content/Context;Lv3/e$b;)Lv3/e;
    .locals 1

    .prologue
    .line 1
    const-string v0, "configuration"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Lv3/e$b;->f:Lv3/e$b$b;

    .line 8
    invoke-virtual {v0, p0}, Lv3/e$b$b;->a(Landroid/content/Context;)Lv3/e$b$a;

    .line 11
    move-result-object p0

    .line 12
    iget-object v0, p1, Lv3/e$b;->b:Ljava/lang/String;

    .line 14
    invoke-virtual {p0, v0}, Lv3/e$b$a;->d(Ljava/lang/String;)Lv3/e$b$a;

    .line 17
    iget-object p1, p1, Lv3/e$b;->c:Lv3/e$a;

    .line 19
    invoke-virtual {p0, p1}, Lv3/e$b$a;->c(Lv3/e$a;)Lv3/e$b$a;

    .line 22
    const/4 p1, 0x1

    .line 23
    invoke-virtual {p0, p1}, Lv3/e$b$a;->e(Z)Lv3/e$b$a;

    .line 26
    invoke-virtual {p0, p1}, Lv3/e$b$a;->a(Z)Lv3/e$b$a;

    .line 29
    new-instance p1, Landroidx/sqlite/db/framework/j;

    .line 31
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 34
    invoke-virtual {p0}, Lv3/e$b$a;->b()Lv3/e$b;

    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p1, p0}, Landroidx/sqlite/db/framework/j;->a(Lv3/e$b;)Lv3/e;

    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method


# virtual methods
.method public final b(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/work/b;Z)Landroidx/work/impl/WorkDatabase;
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/work/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "context"

    .line 5
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v2, "queryExecutor"

    .line 10
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v2, "clock"

    .line 15
    invoke-static {p3, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    const-class v2, Landroidx/work/impl/WorkDatabase;

    .line 20
    if-eqz p4, :cond_0

    .line 22
    invoke-static {p1, v2}, Landroidx/room/m1;->d(Landroid/content/Context;Ljava/lang/Class;)Landroidx/room/u1$a;

    .line 25
    move-result-object p4

    .line 26
    invoke-virtual {p4}, Landroidx/room/u1$a;->e()Landroidx/room/u1$a;

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-string p4, "androidx.work.workdb"

    .line 32
    invoke-static {p1, v2, p4}, Landroidx/room/m1;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Landroidx/room/u1$a;

    .line 35
    move-result-object p4

    .line 36
    new-instance v2, Landroidx/work/impl/h0;

    .line 38
    invoke-direct {v2, p1}, Landroidx/work/impl/h0;-><init>(Landroid/content/Context;)V

    .line 41
    invoke-virtual {p4, v2}, Landroidx/room/u1$a;->t(Lv3/e$c;)Landroidx/room/u1$a;

    .line 44
    :goto_0
    invoke-virtual {p4, p2}, Landroidx/room/u1$a;->C(Ljava/util/concurrent/Executor;)Landroidx/room/u1$a;

    .line 47
    move-result-object p2

    .line 48
    new-instance p4, Landroidx/work/impl/d;

    .line 50
    invoke-direct {p4, p3}, Landroidx/work/impl/d;-><init>(Landroidx/work/b;)V

    .line 53
    invoke-virtual {p2, p4}, Landroidx/room/u1$a;->b(Landroidx/room/u1$b;)Landroidx/room/u1$a;

    .line 56
    move-result-object p2

    .line 57
    new-array p3, v1, [Landroidx/room/migration/b;

    .line 59
    sget-object p4, Landroidx/work/impl/k;->c:Landroidx/work/impl/k;

    .line 61
    aput-object p4, p3, v0

    .line 63
    invoke-virtual {p2, p3}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 66
    move-result-object p2

    .line 67
    new-instance p3, Landroidx/work/impl/u;

    .line 69
    const/4 p4, 0x2

    .line 70
    const/4 v2, 0x3

    .line 71
    invoke-direct {p3, p1, p4, v2}, Landroidx/work/impl/u;-><init>(Landroid/content/Context;II)V

    .line 74
    new-array p4, v1, [Landroidx/room/migration/b;

    .line 76
    aput-object p3, p4, v0

    .line 78
    invoke-virtual {p2, p4}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 81
    move-result-object p2

    .line 82
    new-array p3, v1, [Landroidx/room/migration/b;

    .line 84
    sget-object p4, Landroidx/work/impl/l;->c:Landroidx/work/impl/l;

    .line 86
    aput-object p4, p3, v0

    .line 88
    invoke-virtual {p2, p3}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 91
    move-result-object p2

    .line 92
    new-array p3, v1, [Landroidx/room/migration/b;

    .line 94
    sget-object p4, Landroidx/work/impl/m;->c:Landroidx/work/impl/m;

    .line 96
    aput-object p4, p3, v0

    .line 98
    invoke-virtual {p2, p3}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 101
    move-result-object p2

    .line 102
    new-instance p3, Landroidx/work/impl/u;

    .line 104
    const/4 p4, 0x5

    .line 105
    const/4 v2, 0x6

    .line 106
    invoke-direct {p3, p1, p4, v2}, Landroidx/work/impl/u;-><init>(Landroid/content/Context;II)V

    .line 109
    new-array p4, v1, [Landroidx/room/migration/b;

    .line 111
    aput-object p3, p4, v0

    .line 113
    invoke-virtual {p2, p4}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 116
    move-result-object p2

    .line 117
    new-array p3, v1, [Landroidx/room/migration/b;

    .line 119
    sget-object p4, Landroidx/work/impl/n;->c:Landroidx/work/impl/n;

    .line 121
    aput-object p4, p3, v0

    .line 123
    invoke-virtual {p2, p3}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 126
    move-result-object p2

    .line 127
    new-array p3, v1, [Landroidx/room/migration/b;

    .line 129
    sget-object p4, Landroidx/work/impl/o;->c:Landroidx/work/impl/o;

    .line 131
    aput-object p4, p3, v0

    .line 133
    invoke-virtual {p2, p3}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 136
    move-result-object p2

    .line 137
    new-array p3, v1, [Landroidx/room/migration/b;

    .line 139
    sget-object p4, Landroidx/work/impl/p;->c:Landroidx/work/impl/p;

    .line 141
    aput-object p4, p3, v0

    .line 143
    invoke-virtual {p2, p3}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 146
    move-result-object p2

    .line 147
    new-instance p3, Landroidx/work/impl/e1;

    .line 149
    invoke-direct {p3, p1}, Landroidx/work/impl/e1;-><init>(Landroid/content/Context;)V

    .line 152
    new-array p4, v1, [Landroidx/room/migration/b;

    .line 154
    aput-object p3, p4, v0

    .line 156
    invoke-virtual {p2, p4}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 159
    move-result-object p2

    .line 160
    new-instance p3, Landroidx/work/impl/u;

    .line 162
    const/16 p4, 0xa

    .line 164
    const/16 v2, 0xb

    .line 166
    invoke-direct {p3, p1, p4, v2}, Landroidx/work/impl/u;-><init>(Landroid/content/Context;II)V

    .line 169
    new-array p4, v1, [Landroidx/room/migration/b;

    .line 171
    aput-object p3, p4, v0

    .line 173
    invoke-virtual {p2, p4}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 176
    move-result-object p2

    .line 177
    new-array p3, v1, [Landroidx/room/migration/b;

    .line 179
    sget-object p4, Landroidx/work/impl/g;->c:Landroidx/work/impl/g;

    .line 181
    aput-object p4, p3, v0

    .line 183
    invoke-virtual {p2, p3}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 186
    move-result-object p2

    .line 187
    new-array p3, v1, [Landroidx/room/migration/b;

    .line 189
    sget-object p4, Landroidx/work/impl/h;->c:Landroidx/work/impl/h;

    .line 191
    aput-object p4, p3, v0

    .line 193
    invoke-virtual {p2, p3}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 196
    move-result-object p2

    .line 197
    new-array p3, v1, [Landroidx/room/migration/b;

    .line 199
    sget-object p4, Landroidx/work/impl/i;->c:Landroidx/work/impl/i;

    .line 201
    aput-object p4, p3, v0

    .line 203
    invoke-virtual {p2, p3}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 206
    move-result-object p2

    .line 207
    new-array p3, v1, [Landroidx/room/migration/b;

    .line 209
    sget-object p4, Landroidx/work/impl/j;->c:Landroidx/work/impl/j;

    .line 211
    aput-object p4, p3, v0

    .line 213
    invoke-virtual {p2, p3}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 216
    move-result-object p2

    .line 217
    new-instance p3, Landroidx/work/impl/u;

    .line 219
    const/16 p4, 0x15

    .line 221
    const/16 v2, 0x16

    .line 223
    invoke-direct {p3, p1, p4, v2}, Landroidx/work/impl/u;-><init>(Landroid/content/Context;II)V

    .line 226
    new-array p1, v1, [Landroidx/room/migration/b;

    .line 228
    aput-object p3, p1, v0

    .line 230
    invoke-virtual {p2, p1}, Landroidx/room/u1$a;->c([Landroidx/room/migration/b;)Landroidx/room/u1$a;

    .line 233
    move-result-object p1

    .line 234
    invoke-virtual {p1}, Landroidx/room/u1$a;->n()Landroidx/room/u1$a;

    .line 237
    move-result-object p1

    .line 238
    invoke-virtual {p1}, Landroidx/room/u1$a;->f()Landroidx/room/u1;

    .line 241
    move-result-object p1

    .line 242
    check-cast p1, Landroidx/work/impl/WorkDatabase;

    .line 244
    return-object p1
.end method
