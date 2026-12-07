.class public final Landroidx/core/app/y$b$a;
.super Ljava/lang/Object;
.source "NotificationCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/app/y$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/app/y$b$a$b;,
        Landroidx/core/app/y$b$a$a;,
        Landroidx/core/app/y$b$a$c;,
        Landroidx/core/app/y$b$a$d;,
        Landroidx/core/app/y$b$a$e;,
        Landroidx/core/app/y$b$a$f;
    }
.end annotation


# instance fields
.field private final a:Landroidx/core/graphics/drawable/IconCompat;

.field private final b:Ljava/lang/CharSequence;

.field private final c:Landroid/app/PendingIntent;

.field private d:Z

.field private final e:Landroid/os/Bundle;

.field private f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/core/app/m0;",
            ">;"
        }
    .end annotation
.end field

.field private g:I

.field private h:Z

.field private i:Z

.field private j:Z


# direct methods
.method public constructor <init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V
    .locals 12

    .prologue
    const/4 v0, 0x0

    if-nez p1, :cond_0

    :goto_0
    move-object v2, v0

    goto :goto_1

    .line 2
    :cond_0
    const-string v1, ""

    invoke-static {v0, v1, p1}, Landroidx/core/graphics/drawable/IconCompat;->w(Landroid/content/res/Resources;Ljava/lang/String;I)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v0

    goto :goto_0

    :goto_1
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x1

    move-object v1, p0

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v1 .. v11}, Landroidx/core/app/y$b$a;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Landroidx/core/app/m0;ZIZZZ)V

    return-void
.end method

.method public constructor <init>(Landroidx/core/app/y$b;)V
    .locals 11

    .prologue
    .line 3
    invoke-virtual {p1}, Landroidx/core/app/y$b;->f()Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v1

    iget-object v2, p1, Landroidx/core/app/y$b;->j:Ljava/lang/CharSequence;

    iget-object v3, p1, Landroidx/core/app/y$b;->k:Landroid/app/PendingIntent;

    new-instance v4, Landroid/os/Bundle;

    iget-object v0, p1, Landroidx/core/app/y$b;->a:Landroid/os/Bundle;

    invoke-direct {v4, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 4
    invoke-virtual {p1}, Landroidx/core/app/y$b;->g()[Landroidx/core/app/m0;

    move-result-object v5

    invoke-virtual {p1}, Landroidx/core/app/y$b;->b()Z

    move-result v6

    .line 5
    invoke-virtual {p1}, Landroidx/core/app/y$b;->h()I

    move-result v7

    iget-boolean v8, p1, Landroidx/core/app/y$b;->f:Z

    .line 6
    invoke-virtual {p1}, Landroidx/core/app/y$b;->l()Z

    move-result v9

    invoke-virtual {p1}, Landroidx/core/app/y$b;->k()Z

    move-result v10

    move-object v0, p0

    .line 7
    invoke-direct/range {v0 .. v10}, Landroidx/core/app/y$b$a;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Landroidx/core/app/m0;ZIZZZ)V

    return-void
.end method

.method public constructor <init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V
    .locals 11

    .prologue
    .line 1
    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v8, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v0 .. v10}, Landroidx/core/app/y$b$a;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Landroidx/core/app/m0;ZIZZZ)V

    return-void
.end method

.method private constructor <init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Landroidx/core/app/m0;ZIZZZ)V
    .locals 1

    .prologue
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Landroidx/core/app/y$b$a;->d:Z

    .line 10
    iput-boolean v0, p0, Landroidx/core/app/y$b$a;->h:Z

    .line 11
    iput-object p1, p0, Landroidx/core/app/y$b$a;->a:Landroidx/core/graphics/drawable/IconCompat;

    .line 12
    invoke-static {p2}, Landroidx/core/app/y$n;->A(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, p0, Landroidx/core/app/y$b$a;->b:Ljava/lang/CharSequence;

    .line 13
    iput-object p3, p0, Landroidx/core/app/y$b$a;->c:Landroid/app/PendingIntent;

    .line 14
    iput-object p4, p0, Landroidx/core/app/y$b$a;->e:Landroid/os/Bundle;

    if-nez p5, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 15
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 16
    invoke-static {p5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    :goto_0
    iput-object p1, p0, Landroidx/core/app/y$b$a;->f:Ljava/util/ArrayList;

    .line 17
    iput-boolean p6, p0, Landroidx/core/app/y$b$a;->d:Z

    .line 18
    iput p7, p0, Landroidx/core/app/y$b$a;->g:I

    .line 19
    iput-boolean p8, p0, Landroidx/core/app/y$b$a;->h:Z

    .line 20
    iput-boolean p9, p0, Landroidx/core/app/y$b$a;->i:Z

    .line 21
    iput-boolean p10, p0, Landroidx/core/app/y$b$a;->j:Z

    return-void
.end method

.method private d()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/app/y$b$a;->i:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/core/app/y$b$a;->c:Landroid/app/PendingIntent;

    .line 8
    if-eqz v0, :cond_1

    .line 10
    :goto_0
    return-void

    .line 11
    :cond_1
    new-instance v0, Ljava/lang/NullPointerException;

    .line 13
    const-string v1, "Contextual Actions must contain a valid PendingIntent"

    .line 15
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 18
    throw v0
.end method

.method public static f(Landroid/app/Notification$Action;)Landroidx/core/app/y$b$a;
    .locals 5
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/core/app/y$b$a$b;->a(Landroid/app/Notification$Action;)Landroid/graphics/drawable/Icon;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/core/app/y$b$a$b;->a(Landroid/app/Notification$Action;)Landroid/graphics/drawable/Icon;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Landroidx/core/graphics/drawable/IconCompat;->m(Landroid/graphics/drawable/Icon;)Landroidx/core/graphics/drawable/IconCompat;

    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Landroidx/core/app/y$b$a;

    .line 17
    iget-object v2, p0, Landroid/app/Notification$Action;->title:Ljava/lang/CharSequence;

    .line 19
    iget-object v3, p0, Landroid/app/Notification$Action;->actionIntent:Landroid/app/PendingIntent;

    .line 21
    invoke-direct {v1, v0, v2, v3}, Landroidx/core/app/y$b$a;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v1, Landroidx/core/app/y$b$a;

    .line 27
    iget v0, p0, Landroid/app/Notification$Action;->icon:I

    .line 29
    iget-object v2, p0, Landroid/app/Notification$Action;->title:Ljava/lang/CharSequence;

    .line 31
    iget-object v3, p0, Landroid/app/Notification$Action;->actionIntent:Landroid/app/PendingIntent;

    .line 33
    invoke-direct {v1, v0, v2, v3}, Landroidx/core/app/y$b$a;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 36
    :goto_0
    invoke-static {p0}, Landroidx/core/app/y$b$a$a;->b(Landroid/app/Notification$Action;)[Landroid/app/RemoteInput;

    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_1

    .line 42
    array-length v2, v0

    .line 43
    if-eqz v2, :cond_1

    .line 45
    array-length v2, v0

    .line 46
    const/4 v3, 0x0

    .line 47
    :goto_1
    if-ge v3, v2, :cond_1

    .line 49
    aget-object v4, v0, v3

    .line 51
    invoke-static {v4}, Landroidx/core/app/m0$a;->c(Ljava/lang/Object;)Landroidx/core/app/m0;

    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v1, v4}, Landroidx/core/app/y$b$a;->b(Landroidx/core/app/m0;)Landroidx/core/app/y$b$a;

    .line 58
    add-int/lit8 v3, v3, 0x1

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 63
    invoke-static {p0}, Landroidx/core/app/y$b$a$c;->a(Landroid/app/Notification$Action;)Z

    .line 66
    move-result v2

    .line 67
    iput-boolean v2, v1, Landroidx/core/app/y$b$a;->d:Z

    .line 69
    const/16 v2, 0x1c

    .line 71
    if-lt v0, v2, :cond_2

    .line 73
    invoke-static {p0}, Landroidx/core/app/y$b$a$d;->a(Landroid/app/Notification$Action;)I

    .line 76
    move-result v2

    .line 77
    iput v2, v1, Landroidx/core/app/y$b$a;->g:I

    .line 79
    :cond_2
    const/16 v2, 0x1d

    .line 81
    if-lt v0, v2, :cond_3

    .line 83
    invoke-static {p0}, Landroidx/core/app/y$b$a$e;->a(Landroid/app/Notification$Action;)Z

    .line 86
    move-result v2

    .line 87
    iput-boolean v2, v1, Landroidx/core/app/y$b$a;->i:Z

    .line 89
    :cond_3
    const/16 v2, 0x1f

    .line 91
    if-lt v0, v2, :cond_4

    .line 93
    invoke-static {p0}, Landroidx/core/app/y$b$a$f;->a(Landroid/app/Notification$Action;)Z

    .line 96
    move-result v0

    .line 97
    iput-boolean v0, v1, Landroidx/core/app/y$b$a;->j:Z

    .line 99
    :cond_4
    invoke-static {p0}, Landroidx/core/app/y$b$a$a;->a(Landroid/app/Notification$Action;)Landroid/os/Bundle;

    .line 102
    move-result-object p0

    .line 103
    invoke-virtual {v1, p0}, Landroidx/core/app/y$b$a;->a(Landroid/os/Bundle;)Landroidx/core/app/y$b$a;

    .line 106
    return-object v1
.end method


# virtual methods
.method public a(Landroid/os/Bundle;)Landroidx/core/app/y$b$a;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/core/app/y$b$a;->e:Landroid/os/Bundle;

    .line 5
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 8
    :cond_0
    return-object p0
.end method

.method public b(Landroidx/core/app/m0;)Landroidx/core/app/y$b$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$b$a;->f:Ljava/util/ArrayList;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/core/app/y$b$a;->f:Ljava/util/ArrayList;

    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    iget-object v0, p0, Landroidx/core/app/y$b$a;->f:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    :cond_1
    return-object p0
.end method

.method public c()Landroidx/core/app/y$b;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-direct {v0}, Landroidx/core/app/y$b$a;->d()V

    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    new-instance v2, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 16
    iget-object v3, v0, Landroidx/core/app/y$b$a;->f:Ljava/util/ArrayList;

    .line 18
    if-eqz v3, :cond_1

    .line 20
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 23
    move-result v4

    .line 24
    const/4 v5, 0x0

    .line 25
    :goto_0
    if-ge v5, v4, :cond_1

    .line 27
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v6

    .line 31
    add-int/lit8 v5, v5, 0x1

    .line 33
    check-cast v6, Landroidx/core/app/m0;

    .line 35
    invoke-virtual {v6}, Landroidx/core/app/m0;->r()Z

    .line 38
    move-result v7

    .line 39
    if-eqz v7, :cond_0

    .line 41
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 52
    move-result v3

    .line 53
    const/4 v4, 0x0

    .line 54
    if-eqz v3, :cond_2

    .line 56
    move-object v11, v4

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 61
    move-result v3

    .line 62
    new-array v3, v3, [Landroidx/core/app/m0;

    .line 64
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 67
    move-result-object v1

    .line 68
    check-cast v1, [Landroidx/core/app/m0;

    .line 70
    move-object v11, v1

    .line 71
    :goto_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_3

    .line 77
    :goto_2
    move-object v10, v4

    .line 78
    goto :goto_3

    .line 79
    :cond_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 82
    move-result v1

    .line 83
    new-array v1, v1, [Landroidx/core/app/m0;

    .line 85
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 88
    move-result-object v1

    .line 89
    move-object v4, v1

    .line 90
    check-cast v4, [Landroidx/core/app/m0;

    .line 92
    goto :goto_2

    .line 93
    :goto_3
    new-instance v5, Landroidx/core/app/y$b;

    .line 95
    iget-object v6, v0, Landroidx/core/app/y$b$a;->a:Landroidx/core/graphics/drawable/IconCompat;

    .line 97
    iget-object v7, v0, Landroidx/core/app/y$b$a;->b:Ljava/lang/CharSequence;

    .line 99
    iget-object v8, v0, Landroidx/core/app/y$b$a;->c:Landroid/app/PendingIntent;

    .line 101
    iget-object v9, v0, Landroidx/core/app/y$b$a;->e:Landroid/os/Bundle;

    .line 103
    iget-boolean v12, v0, Landroidx/core/app/y$b$a;->d:Z

    .line 105
    iget v13, v0, Landroidx/core/app/y$b$a;->g:I

    .line 107
    iget-boolean v14, v0, Landroidx/core/app/y$b$a;->h:Z

    .line 109
    iget-boolean v15, v0, Landroidx/core/app/y$b$a;->i:Z

    .line 111
    iget-boolean v1, v0, Landroidx/core/app/y$b$a;->j:Z

    .line 113
    move/from16 v16, v1

    .line 115
    invoke-direct/range {v5 .. v16}, Landroidx/core/app/y$b;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Landroidx/core/app/m0;[Landroidx/core/app/m0;ZIZZZ)V

    .line 118
    return-object v5
.end method

.method public e(Landroidx/core/app/y$b$b;)Landroidx/core/app/y$b$a;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Landroidx/core/app/y$b$b;->a(Landroidx/core/app/y$b$a;)Landroidx/core/app/y$b$a;

    .line 4
    return-object p0
.end method

.method public g()Landroid/os/Bundle;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$b$a;->e:Landroid/os/Bundle;

    .line 3
    return-object v0
.end method

.method public h(Z)Landroidx/core/app/y$b$a;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$b$a;->d:Z

    .line 3
    return-object p0
.end method

.method public i(Z)Landroidx/core/app/y$b$a;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$b$a;->j:Z

    .line 3
    return-object p0
.end method

.method public j(Z)Landroidx/core/app/y$b$a;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$b$a;->i:Z

    .line 3
    return-object p0
.end method

.method public k(I)Landroidx/core/app/y$b$a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/app/y$b$a;->g:I

    .line 3
    return-object p0
.end method

.method public l(Z)Landroidx/core/app/y$b$a;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$b$a;->h:Z

    .line 3
    return-object p0
.end method
