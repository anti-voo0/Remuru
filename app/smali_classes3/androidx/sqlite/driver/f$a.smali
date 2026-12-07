.class public final Landroidx/sqlite/driver/f$a;
.super Ljava/lang/Object;
.source "SupportSQLiteStatement.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/sqlite/driver/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/sqlite/driver/f$a$a;,
        Landroidx/sqlite/driver/f$a$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\u000b\u0017B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/sqlite/driver/f$a;",
        "",
        "<init>",
        "()V",
        "",
        "prefix",
        "sql",
        "Landroidx/sqlite/driver/f$a$b;",
        "e",
        "(Ljava/lang/String;Ljava/lang/String;)Landroidx/sqlite/driver/f$a$b;",
        "Landroidx/sqlite/driver/f$a$a;",
        "b",
        "(Ljava/lang/String;Ljava/lang/String;)Landroidx/sqlite/driver/f$a$a;",
        "",
        "f",
        "(Ljava/lang/String;)Z",
        "s",
        "",
        "d",
        "(Ljava/lang/String;)I",
        "Lv3/d;",
        "db",
        "Landroidx/sqlite/driver/f;",
        "a",
        "(Lv3/d;Ljava/lang/String;)Landroidx/sqlite/driver/f;",
        "c",
        "(Ljava/lang/String;)Ljava/lang/String;",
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

.method private final b(Ljava/lang/String;Ljava/lang/String;)Landroidx/sqlite/driver/f$a$a;
    .locals 3

    .prologue
    .line 1
    const-string v0, "PRA"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 10
    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 12
    invoke-virtual {p2, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 15
    move-result-object p1

    .line 16
    const-string p2, "toLowerCase(...)"

    .line 18
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    const-string p2, "journal_mode"

    .line 23
    const-string v1, ""

    .line 25
    invoke-static {p1, p2, v1}, Lkotlin/text/StringsKt;->K5(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    const/4 p2, 0x0

    .line 30
    const/4 v1, 0x2

    .line 31
    const-string v2, "="

    .line 33
    invoke-static {p1, v2, p2, v1, v0}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_0

    .line 39
    sget-object p1, Landroidx/sqlite/driver/f$a$a$a;->a:Landroidx/sqlite/driver/f$a$a$a;

    .line 41
    return-object p1

    .line 42
    :cond_0
    return-object v0
.end method

.method private final d(Ljava/lang/String;)I
    .locals 11

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x2

    .line 7
    const/4 v1, -0x1

    .line 8
    if-gez v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v0, :cond_9

    .line 14
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 17
    move-result v3

    .line 18
    const/16 v4, 0x20

    .line 20
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 23
    move-result v4

    .line 24
    if-gtz v4, :cond_1

    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/16 v4, 0x2d

    .line 31
    if-ne v3, v4, :cond_4

    .line 33
    add-int/lit8 v3, v2, 0x1

    .line 35
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 38
    move-result v3

    .line 39
    if-eq v3, v4, :cond_2

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    add-int/lit8 v7, v2, 0x2

    .line 44
    const/4 v9, 0x4

    .line 45
    const/4 v10, 0x0

    .line 46
    const/16 v6, 0xa

    .line 48
    const/4 v8, 0x0

    .line 49
    move-object v5, p1

    .line 50
    invoke-static/range {v5 .. v10}, Lkotlin/text/StringsKt;->I3(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    .line 53
    move-result p1

    .line 54
    if-gez p1, :cond_3

    .line 56
    return v1

    .line 57
    :cond_3
    add-int/lit8 v2, p1, 0x1

    .line 59
    :goto_1
    move-object p1, v5

    .line 60
    goto :goto_0

    .line 61
    :cond_4
    move-object v5, p1

    .line 62
    const/16 p1, 0x2f

    .line 64
    if-ne v3, p1, :cond_8

    .line 66
    add-int/lit8 v3, v2, 0x1

    .line 68
    invoke-virtual {v5, v3}, Ljava/lang/String;->charAt(I)C

    .line 71
    move-result v4

    .line 72
    const/16 v6, 0x2a

    .line 74
    if-eq v4, v6, :cond_5

    .line 76
    goto :goto_2

    .line 77
    :cond_5
    add-int/lit8 v4, v3, 0x1

    .line 79
    const/4 v6, 0x4

    .line 80
    const/4 v7, 0x0

    .line 81
    const/16 v3, 0x2a

    .line 83
    move-object v2, v5

    .line 84
    const/4 v5, 0x0

    .line 85
    invoke-static/range {v2 .. v7}, Lkotlin/text/StringsKt;->I3(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    .line 88
    move-result v3

    .line 89
    move-object v5, v2

    .line 90
    if-gez v3, :cond_6

    .line 92
    return v1

    .line 93
    :cond_6
    add-int/lit8 v2, v3, 0x1

    .line 95
    if-ge v2, v0, :cond_7

    .line 97
    invoke-virtual {v5, v2}, Ljava/lang/String;->charAt(I)C

    .line 100
    move-result v2

    .line 101
    if-ne v2, p1, :cond_5

    .line 103
    :cond_7
    add-int/lit8 v2, v3, 0x2

    .line 105
    goto :goto_1

    .line 106
    :cond_8
    :goto_2
    return v2

    .line 107
    :cond_9
    return v1
.end method

.method private final e(Ljava/lang/String;Ljava/lang/String;)Landroidx/sqlite/driver/f$a$b;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    sparse-switch v0, :sswitch_data_0

    .line 11
    goto :goto_0

    .line 12
    :sswitch_0
    const-string v0, "ROL"

    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string p1, " TO "

    .line 23
    invoke-static {p2, p1, v2, v1, v3}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 29
    return-object v3

    .line 30
    :cond_1
    sget-object p1, Landroidx/sqlite/driver/f$a$b;->ROLLBACK:Landroidx/sqlite/driver/f$a$b;

    .line 32
    return-object p1

    .line 33
    :sswitch_1
    const-string p2, "END"

    .line 35
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 41
    goto :goto_0

    .line 42
    :sswitch_2
    const-string p2, "COM"

    .line 44
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_2

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    sget-object p1, Landroidx/sqlite/driver/f$a$b;->END:Landroidx/sqlite/driver/f$a$b;

    .line 53
    return-object p1

    .line 54
    :sswitch_3
    const-string v0, "BEG"

    .line 56
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_3

    .line 62
    :goto_0
    return-object v3

    .line 63
    :cond_3
    const-string p1, "EXCLUSIVE"

    .line 65
    invoke-static {p2, p1, v2, v1, v3}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_4

    .line 71
    sget-object p1, Landroidx/sqlite/driver/f$a$b;->BEGIN_EXCLUSIVE:Landroidx/sqlite/driver/f$a$b;

    .line 73
    return-object p1

    .line 74
    :cond_4
    const-string p1, "IMMEDIATE"

    .line 76
    invoke-static {p2, p1, v2, v1, v3}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_5

    .line 82
    sget-object p1, Landroidx/sqlite/driver/f$a$b;->BEGIN_IMMEDIATE:Landroidx/sqlite/driver/f$a$b;

    .line 84
    return-object p1

    .line 85
    :cond_5
    sget-object p1, Landroidx/sqlite/driver/f$a$b;->BEGIN_DEFERRED:Landroidx/sqlite/driver/f$a$b;

    .line 87
    return-object p1

    .line 8
    nop

    :sswitch_data_0
    .sparse-switch
        0x10064 -> :sswitch_3
        0x10561 -> :sswitch_2
        0x10cbb -> :sswitch_1
        0x13daf -> :sswitch_0
    .end sparse-switch
.end method

.method private final f(Ljava/lang/String;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 4
    move-result v0

    .line 5
    const v1, 0x1367f

    .line 8
    if-eq v0, v1, :cond_2

    .line 10
    const v1, 0x1403a

    .line 13
    if-eq v0, v1, :cond_1

    .line 15
    const v1, 0x14fc2

    .line 18
    if-eq v0, v1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v0, "WIT"

    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_3

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string v0, "SEL"

    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_3

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const-string v0, "PRA"

    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_4

    .line 47
    :cond_3
    const/4 p1, 0x1

    .line 48
    return p1

    .line 49
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 50
    return p1
.end method


# virtual methods
.method public final a(Lv3/d;Ljava/lang/String;)Landroidx/sqlite/driver/f;
    .locals 3
    .param p1    # Lv3/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "db"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "sql"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {p2}, Lkotlin/text/StringsKt;->b6(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    const-string v1, "toUpperCase(...)"

    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    invoke-virtual {p0, v0}, Landroidx/sqlite/driver/f$a;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object v1

    .line 34
    if-nez v1, :cond_0

    .line 36
    new-instance v0, Landroidx/sqlite/driver/f$c;

    .line 38
    invoke-direct {v0, p1, p2}, Landroidx/sqlite/driver/f$c;-><init>(Lv3/d;Ljava/lang/String;)V

    .line 41
    return-object v0

    .line 42
    :cond_0
    invoke-direct {p0, v1, v0}, Landroidx/sqlite/driver/f$a;->e(Ljava/lang/String;Ljava/lang/String;)Landroidx/sqlite/driver/f$a$b;

    .line 45
    move-result-object v2

    .line 46
    if-eqz v2, :cond_1

    .line 48
    new-instance v0, Landroidx/sqlite/driver/f$e;

    .line 50
    invoke-direct {v0, p1, p2, v2}, Landroidx/sqlite/driver/f$e;-><init>(Lv3/d;Ljava/lang/String;Landroidx/sqlite/driver/f$a$b;)V

    .line 53
    return-object v0

    .line 54
    :cond_1
    invoke-direct {p0, v1, v0}, Landroidx/sqlite/driver/f$a;->b(Ljava/lang/String;Ljava/lang/String;)Landroidx/sqlite/driver/f$a$a;

    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_2

    .line 60
    new-instance v0, Landroidx/sqlite/driver/f$b;

    .line 62
    new-instance v1, Landroidx/sqlite/driver/f$d;

    .line 64
    invoke-direct {v1, p1, p2}, Landroidx/sqlite/driver/f$d;-><init>(Lv3/d;Ljava/lang/String;)V

    .line 67
    invoke-direct {v0, p1, p2, v1}, Landroidx/sqlite/driver/f$b;-><init>(Lv3/d;Ljava/lang/String;Landroidx/sqlite/driver/f;)V

    .line 70
    return-object v0

    .line 71
    :cond_2
    invoke-direct {p0, v1}, Landroidx/sqlite/driver/f$a;->f(Ljava/lang/String;)Z

    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_3

    .line 77
    new-instance v0, Landroidx/sqlite/driver/f$d;

    .line 79
    invoke-direct {v0, p1, p2}, Landroidx/sqlite/driver/f$d;-><init>(Lv3/d;Ljava/lang/String;)V

    .line 82
    return-object v0

    .line 83
    :cond_3
    new-instance v0, Landroidx/sqlite/driver/f$c;

    .line 85
    invoke-direct {v0, p1, p2}, Landroidx/sqlite/driver/f$c;-><init>(Lv3/d;Ljava/lang/String;)V

    .line 88
    return-object v0
.end method

.method public final c(Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "sql"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, p1}, Landroidx/sqlite/driver/f$a;->d(Ljava/lang/String;)I

    .line 9
    move-result v0

    .line 10
    if-ltz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 15
    move-result v1

    .line 16
    if-le v0, v1, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    add-int/lit8 v1, v0, 0x3

    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 24
    move-result v2

    .line 25
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 28
    move-result v1

    .line 29
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 32
    move-result-object p1

    .line 33
    const-string v0, "substring(...)"

    .line 35
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    return-object p1

    .line 39
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 40
    return-object p1
.end method
