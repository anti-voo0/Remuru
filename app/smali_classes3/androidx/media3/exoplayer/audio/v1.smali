.class public final Landroidx/media3/exoplayer/audio/v1;
.super Ljava/lang/Object;
.source "IamfUtil.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/v1$a;
    }
.end annotation


# static fields
.field public static final A:Lcom/google/common/collect/y6;
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private static final a:Ljava/lang/String;

.field public static final b:J = -0x1L

.field public static final c:I = -0x1

.field public static final d:I = 0x0

.field public static final e:I = 0x1

.field public static final f:I = 0x2

.field public static final g:I = 0x3

.field public static final h:I = 0x4

.field public static final i:I = 0x5

.field public static final j:I = 0x6

.field public static final k:I = 0x7

.field public static final l:I = 0x8

.field public static final m:I = 0x9

.field public static final n:I = 0xa

.field public static final o:I = 0xb

.field public static final p:I = 0xc

.field public static final q:I = 0xd

.field public static final r:I = 0xe

.field private static final s:I = 0x140fc
    .annotation build Landroidx/annotation/x0;
        value = 0x20
    .end annotation
.end field

.field private static final t:I = 0x158fc
    .annotation build Landroidx/annotation/x0;
        value = 0x20
    .end annotation
.end field

.field private static final u:I = 0xb5bfc
    .annotation build Landroidx/annotation/x0;
        value = 0x20
    .end annotation
.end field

.field private static final v:I = 0x3b5bfc
    .annotation build Landroidx/annotation/x0;
        value = 0x20
    .end annotation
.end field

.field private static final w:I = 0x8b40fc
    .annotation build Landroidx/annotation/x0;
        value = 0x20
    .end annotation
.end field

.field private static final x:I = 0x20558fc
    .annotation build Landroidx/annotation/x0;
        value = 0x20
    .end annotation
.end field

.field public static final y:I = 0x3fffffc
    .annotation build Landroidx/annotation/x0;
        value = 0x20
    .end annotation
.end field

.field private static final z:I = 0x1403c
    .annotation build Landroidx/annotation/x0;
        value = 0x20
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 21

    .prologue
    const-string v0, "IamfUtil"

    sput-object v0, Landroidx/media3/exoplayer/audio/v1;->a:Ljava/lang/String;

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x20

    .line 5
    const/4 v2, 0x4

    .line 6
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    move-result-object v6

    .line 10
    const/16 v2, 0x18fc

    .line 12
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    move-result-object v5

    .line 16
    const/16 v2, 0xfc

    .line 18
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    move-result-object v4

    .line 22
    const/16 v2, 0xc

    .line 24
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    move-result-object v3

    .line 28
    if-ge v0, v1, :cond_0

    .line 30
    invoke-static {v3, v4, v5, v6}, Lcom/google/common/collect/y6;->S(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/y6;

    .line 33
    move-result-object v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const v0, 0x3000fc

    .line 38
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    move-result-object v7

    .line 42
    const v0, 0x140fc

    .line 45
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    move-result-object v8

    .line 49
    const v0, 0xb40fc

    .line 52
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    move-result-object v9

    .line 56
    const v0, 0x8b40fc

    .line 59
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    move-result-object v10

    .line 63
    const v0, 0x20558fc

    .line 66
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    move-result-object v11

    .line 70
    const v0, 0xc0b58fc

    .line 73
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    move-result-object v12

    .line 77
    const v0, 0xb5bfc

    .line 80
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    move-result-object v13

    .line 84
    const v0, 0x3fffffc

    .line 87
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    move-result-object v14

    .line 91
    const v0, 0xb58fc

    .line 94
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    move-result-object v15

    .line 98
    const v0, 0x3018fc

    .line 101
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    move-result-object v16

    .line 105
    const v0, 0x158fc

    .line 108
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    move-result-object v17

    .line 112
    const v0, 0x1403c

    .line 115
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    move-result-object v18

    .line 119
    const v0, 0xc3b58fc

    .line 122
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    move-result-object v19

    .line 126
    const v0, 0x3b5bfc

    .line 129
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    move-result-object v20

    .line 133
    filled-new-array/range {v9 .. v20}, [Ljava/lang/Integer;

    .line 136
    move-result-object v9

    .line 137
    invoke-static/range {v3 .. v9}, Lcom/google/common/collect/y6;->U(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Lcom/google/common/collect/y6;

    .line 140
    move-result-object v0

    .line 141
    :goto_0
    sput-object v0, Landroidx/media3/exoplayer/audio/v1;->A:Lcom/google/common/collect/y6;

    .line 143
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(I)I
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0xc

    .line 3
    if-eqz p0, :cond_4

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq p0, v1, :cond_3

    .line 8
    const/16 v1, 0x8

    .line 10
    if-eq p0, v1, :cond_2

    .line 12
    if-eq p0, v0, :cond_1

    .line 14
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    const/16 v1, 0x20

    .line 18
    if-lt v0, v1, :cond_0

    .line 20
    packed-switch p0, :pswitch_data_0

    .line 23
    :pswitch_0
    goto :goto_0

    .line 24
    :pswitch_1
    const p0, 0x3b5bfc

    .line 27
    return p0

    .line 28
    :pswitch_2
    const p0, 0x1403c

    .line 31
    return p0

    .line 32
    :pswitch_3
    const p0, 0x158fc

    .line 35
    return p0

    .line 36
    :pswitch_4
    const p0, 0xb58fc

    .line 39
    return p0

    .line 40
    :pswitch_5
    const p0, 0x3fffffc

    .line 43
    return p0

    .line 44
    :pswitch_6
    const p0, 0xb5bfc

    .line 47
    return p0

    .line 48
    :pswitch_7
    const p0, 0x20558fc

    .line 51
    return p0

    .line 52
    :pswitch_8
    const p0, 0x8b40fc

    .line 55
    return p0

    .line 56
    :pswitch_9
    const p0, 0xb40fc

    .line 59
    return p0

    .line 60
    :pswitch_a
    const p0, 0x140fc

    .line 63
    return p0

    .line 64
    :cond_0
    :goto_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 66
    const-string v1, "Unsupported output layout: "

    .line 68
    invoke-static {v1, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 71
    move-result-object p0

    .line 72
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 75
    throw v0

    .line 76
    :cond_1
    const/4 p0, 0x4

    .line 77
    return p0

    .line 78
    :cond_2
    const/16 p0, 0x18fc

    .line 80
    return p0

    .line 81
    :cond_3
    const/16 p0, 0xfc

    .line 83
    return p0

    .line 84
    :cond_4
    return v0

    .line 20
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method private static b(Ljava/util/List;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Integer;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 20
    move-result v1

    .line 21
    sget-object v2, Landroidx/media3/exoplayer/audio/v1;->A:Lcom/google/common/collect/y6;

    .line 23
    invoke-virtual {v2, v0}, Lcom/google/common/collect/g6;->contains(Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    return v1

    .line 30
    :cond_1
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method public static c(Landroidx/media3/exoplayer/audio/e;)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/e;->o()Lcom/google/common/collect/k6;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/v1;->b(Ljava/util/List;)I

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return v0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/e;->p()Lcom/google/common/collect/k6;

    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/v1;->b(Ljava/util/List;)I

    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_1

    .line 22
    return p0

    .line 23
    :cond_1
    const/16 p0, 0xc

    .line 25
    return p0
.end method

.method public static d(I)I
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0xc

    .line 3
    const/4 v1, 0x4

    .line 4
    if-eq p0, v1, :cond_4

    .line 6
    if-eq p0, v0, :cond_3

    .line 8
    const/16 v0, 0xfc

    .line 10
    if-eq p0, v0, :cond_2

    .line 12
    const/16 v0, 0x18fc

    .line 14
    if-eq p0, v0, :cond_1

    .line 16
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    const/16 v2, 0x20

    .line 20
    if-lt v0, v2, :cond_0

    .line 22
    sparse-switch p0, :sswitch_data_0

    .line 25
    goto :goto_0

    .line 26
    :sswitch_0
    const/4 p0, 0x7

    .line 27
    return p0

    .line 28
    :sswitch_1
    const/4 p0, 0x5

    .line 29
    return p0

    .line 30
    :sswitch_2
    return v1

    .line 31
    :sswitch_3
    const/16 p0, 0xd

    .line 33
    return p0

    .line 34
    :sswitch_4
    const/4 p0, 0x6

    .line 35
    return p0

    .line 36
    :sswitch_5
    const/16 p0, 0x9

    .line 38
    return p0

    .line 39
    :sswitch_6
    const/4 p0, 0x3

    .line 40
    return p0

    .line 41
    :sswitch_7
    const/16 p0, 0xa

    .line 43
    return p0

    .line 44
    :sswitch_8
    const/4 p0, 0x2

    .line 45
    return p0

    .line 46
    :sswitch_9
    const/16 p0, 0xb

    .line 48
    return p0

    .line 49
    :cond_0
    :goto_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 51
    const-string v1, "Unsupported channel mask: "

    .line 53
    invoke-static {v1, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 56
    move-result-object p0

    .line 57
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    throw v0

    .line 61
    :cond_1
    const/16 p0, 0x8

    .line 63
    return p0

    .line 64
    :cond_2
    const/4 p0, 0x1

    .line 65
    return p0

    .line 66
    :cond_3
    const/4 p0, 0x0

    .line 67
    return p0

    .line 68
    :cond_4
    return v0

    .line 22
    :sswitch_data_0
    .sparse-switch
        0x1403c -> :sswitch_9
        0x140fc -> :sswitch_8
        0x158fc -> :sswitch_7
        0xb40fc -> :sswitch_6
        0xb58fc -> :sswitch_5
        0xb5bfc -> :sswitch_4
        0x3000fc -> :sswitch_8
        0x3018fc -> :sswitch_7
        0x3b5bfc -> :sswitch_3
        0x8b40fc -> :sswitch_2
        0x20558fc -> :sswitch_1
        0x3fffffc -> :sswitch_0
        0xc0b58fc -> :sswitch_4
        0xc3b58fc -> :sswitch_3
    .end sparse-switch
.end method

.method public static e(Landroidx/media3/exoplayer/audio/e;Z)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/e;->o()Lcom/google/common/collect/k6;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const/16 p0, 0xe

    .line 15
    return p0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/e;->o()Lcom/google/common/collect/k6;

    .line 19
    move-result-object p1

    .line 20
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/v1;->b(Ljava/util/List;)I

    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 26
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/v1;->d(I)I

    .line 29
    move-result p0

    .line 30
    return p0

    .line 31
    :cond_1
    const-string p1, "IamfUtil"

    .line 33
    const-string v0, "No spatializer channel mask is compatible with IAMF, falling back to speaker layout."

    .line 35
    invoke-static {p1, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/e;->p()Lcom/google/common/collect/k6;

    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/v1;->b(Ljava/util/List;)I

    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_3

    .line 48
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/v1;->d(I)I

    .line 51
    move-result p0

    .line 52
    return p0

    .line 53
    :cond_3
    const/4 p0, 0x0

    .line 54
    return p0
.end method
