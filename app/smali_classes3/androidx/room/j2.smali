.class public final Landroidx/room/j2;
.super Ljava/lang/Object;
.source "RoomSQLiteQuery.android.kt"

# interfaces
.implements Lv3/g;
.implements Lv3/f;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "WrongConstant"
    }
.end annotation

.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/room/j2$a;,
        Landroidx/room/j2$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u0005\n\u0002\u0010\u0012\n\u0002\u0008\r\n\u0002\u0010\u0016\n\u0002\u0008\u0003\n\u0002\u0010\u0013\n\u0002\u0008\u0004\n\u0002\u0010\u0011\n\u0002\u0008\u0007\n\u0002\u0010\u0015\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0002,0B\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0006J\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u001d\u0010#\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0007\u00a2\u0006\u0004\u0008#\u0010\"J\u001f\u0010%\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\'\u0010\u000eJ\u0015\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0000\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008+\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/R\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u001a\u00105\u001a\u0002028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0013\u00103\u0012\u0004\u00084\u0010\u000eR\u001a\u0010:\u001a\u0002068\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u00087\u00108\u0012\u0004\u00089\u0010\u000eR\"\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070;8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008<\u0010=\u0012\u0004\u0008>\u0010\u000eR\"\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0;8\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010@\u0012\u0004\u0008A\u0010\u000eR\u001a\u0010F\u001a\u00020C8\u0002X\u0082\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010D\u0012\u0004\u0008E\u0010\u000eR$\u0010H\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008G\u0010-\u001a\u0004\u0008,\u0010/R\u0014\u0010J\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00080\u0010I\u00a8\u0006K"
    }
    d2 = {
        "Landroidx/room/j2;",
        "Lv3/g;",
        "Lv3/f;",
        "",
        "capacity",
        "<init>",
        "(I)V",
        "",
        "query",
        "initArgCount",
        "",
        "u",
        "(Ljava/lang/String;I)V",
        "release",
        "()V",
        "Landroidx/room/h2;",
        "v",
        "()Landroidx/room/h2;",
        "statement",
        "c",
        "(Lv3/f;)V",
        "Lu3/f;",
        "f",
        "(Lu3/f;)V",
        "index",
        "M",
        "",
        "value",
        "G",
        "(IJ)V",
        "",
        "S",
        "(ID)V",
        "E1",
        "(ILjava/lang/String;)V",
        "X2",
        "",
        "J",
        "(I[B)V",
        "close",
        "other",
        "g",
        "(Landroidx/room/j2;)V",
        "j0",
        "a",
        "I",
        "o",
        "()I",
        "b",
        "Ljava/lang/String;",
        "",
        "[J",
        "r",
        "longBindings",
        "",
        "d",
        "[D",
        "p",
        "doubleBindings",
        "",
        "e",
        "[Ljava/lang/String;",
        "t",
        "stringBindings",
        "[[B",
        "k",
        "blobBindings",
        "",
        "[I",
        "i",
        "bindingTypes",
        "h",
        "argCount",
        "()Ljava/lang/String;",
        "sql",
        "room-runtime"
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
.field public static final i:Landroidx/room/j2$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final j:I = 0xf

.field public static final k:I = 0xa

.field public static final l:Ljava/util/TreeMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeMap<",
            "Ljava/lang/Integer;",
            "Landroidx/room/j2;",
            ">;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final m:I = 0x1

.field private static final n:I = 0x2

.field private static final o:I = 0x3

.field private static final p:I = 0x4

.field private static final q:I = 0x5


# instance fields
.field private final a:I
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private volatile b:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field public final c:[J
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public final d:[D
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public final e:[Ljava/lang/String;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public final f:[[B
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:[I
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/room/j2$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/room/j2;->i:Landroidx/room/j2$b;

    .line 8
    new-instance v0, Ljava/util/TreeMap;

    .line 10
    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    .line 13
    sput-object v0, Landroidx/room/j2;->l:Ljava/util/TreeMap;

    .line 15
    return-void
.end method

.method private constructor <init>(I)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/room/j2;->a:I

    add-int/lit8 p1, p1, 0x1

    .line 3
    new-array v0, p1, [I

    iput-object v0, p0, Landroidx/room/j2;->g:[I

    .line 4
    new-array v0, p1, [J

    iput-object v0, p0, Landroidx/room/j2;->c:[J

    .line 5
    new-array v0, p1, [D

    iput-object v0, p0, Landroidx/room/j2;->d:[D

    .line 6
    new-array v0, p1, [Ljava/lang/String;

    iput-object v0, p0, Landroidx/room/j2;->e:[Ljava/lang/String;

    .line 7
    new-array p1, p1, [[B

    iput-object p1, p0, Landroidx/room/j2;->f:[[B

    return-void
.end method

.method public synthetic constructor <init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/room/j2;-><init>(I)V

    return-void
.end method

.method public static synthetic d(Landroidx/room/j2;Lu3/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/room/j2;->x(Landroidx/room/j2;Lu3/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final e(Ljava/lang/String;I)Landroidx/room/j2;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/room/j2;->i:Landroidx/room/j2$b;

    .line 3
    invoke-virtual {v0, p0, p1}, Landroidx/room/j2$b;->a(Ljava/lang/String;I)Landroidx/room/j2;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final h(Lv3/g;)Landroidx/room/j2;
    .locals 1
    .param p0    # Lv3/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/room/j2;->i:Landroidx/room/j2$b;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/room/j2$b;->b(Lv3/g;)Landroidx/room/j2;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static synthetic i()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic k()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic p()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic r()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic t()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static final x(Landroidx/room/j2;Lu3/f;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1}, Landroidx/room/j2;->f(Lu3/f;)V

    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p0
.end method


# virtual methods
.method public E1(ILjava/lang/String;)V
    .locals 2
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "value"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/room/j2;->g:[I

    .line 8
    const/4 v1, 0x4

    .line 9
    aput v1, v0, p1

    .line 11
    iget-object v0, p0, Landroidx/room/j2;->e:[Ljava/lang/String;

    .line 13
    aput-object p2, v0, p1

    .line 15
    return-void
.end method

.method public G(IJ)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/j2;->g:[I

    .line 3
    const/4 v1, 0x2

    .line 4
    aput v1, v0, p1

    .line 6
    iget-object v0, p0, Landroidx/room/j2;->c:[J

    .line 8
    aput-wide p2, v0, p1

    .line 10
    return-void
.end method

.method public J(I[B)V
    .locals 2
    .param p2    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "value"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/room/j2;->g:[I

    .line 8
    const/4 v1, 0x5

    .line 9
    aput v1, v0, p1

    .line 11
    iget-object v0, p0, Landroidx/room/j2;->f:[[B

    .line 13
    aput-object p2, v0, p1

    .line 15
    return-void
.end method

.method public M(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/j2;->g:[I

    .line 3
    const/4 v1, 0x1

    .line 4
    aput v1, v0, p1

    .line 6
    return-void
.end method

.method public S(ID)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/j2;->g:[I

    .line 3
    const/4 v1, 0x3

    .line 4
    aput v1, v0, p1

    .line 6
    iget-object v0, p0, Landroidx/room/j2;->d:[D

    .line 8
    aput-wide p2, v0, p1

    .line 10
    return-void
.end method

.method public final X2(ILjava/lang/String;)V
    .locals 1
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "value"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1, p2}, Landroidx/room/j2;->E1(ILjava/lang/String;)V

    .line 9
    return-void
.end method

.method public a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/room/j2;->h:I

    .line 3
    return v0
.end method

.method public b()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/j2;->b:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "Required value was null."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method public c(Lv3/f;)V
    .locals 6
    .param p1    # Lv3/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "statement"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget v0, p0, Landroidx/room/j2;->h:I

    .line 8
    const/4 v1, 0x1

    .line 9
    if-gt v1, v0, :cond_7

    .line 11
    move v2, v1

    .line 12
    :goto_0
    iget-object v3, p0, Landroidx/room/j2;->g:[I

    .line 14
    aget v3, v3, v2

    .line 16
    if-eq v3, v1, :cond_6

    .line 18
    const/4 v4, 0x2

    .line 19
    if-eq v3, v4, :cond_5

    .line 21
    const/4 v4, 0x3

    .line 22
    if-eq v3, v4, :cond_4

    .line 24
    const/4 v4, 0x4

    .line 25
    const-string v5, "Required value was null."

    .line 27
    if-eq v3, v4, :cond_2

    .line 29
    const/4 v4, 0x5

    .line 30
    if-eq v3, v4, :cond_0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-object v3, p0, Landroidx/room/j2;->f:[[B

    .line 35
    aget-object v3, v3, v2

    .line 37
    if-eqz v3, :cond_1

    .line 39
    invoke-interface {p1, v2, v3}, Lv3/f;->J(I[B)V

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 45
    invoke-direct {p1, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p1

    .line 49
    :cond_2
    iget-object v3, p0, Landroidx/room/j2;->e:[Ljava/lang/String;

    .line 51
    aget-object v3, v3, v2

    .line 53
    if-eqz v3, :cond_3

    .line 55
    invoke-interface {p1, v2, v3}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 61
    invoke-direct {p1, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    throw p1

    .line 65
    :cond_4
    iget-object v3, p0, Landroidx/room/j2;->d:[D

    .line 67
    aget-wide v4, v3, v2

    .line 69
    invoke-interface {p1, v2, v4, v5}, Lv3/f;->S(ID)V

    .line 72
    goto :goto_1

    .line 73
    :cond_5
    iget-object v3, p0, Landroidx/room/j2;->c:[J

    .line 75
    aget-wide v4, v3, v2

    .line 77
    invoke-interface {p1, v2, v4, v5}, Lv3/f;->G(IJ)V

    .line 80
    goto :goto_1

    .line 81
    :cond_6
    invoke-interface {p1, v2}, Lv3/f;->M(I)V

    .line 84
    :goto_1
    if-eq v2, v0, :cond_7

    .line 86
    add-int/lit8 v2, v2, 0x1

    .line 88
    goto :goto_0

    .line 89
    :cond_7
    return-void
.end method

.method public close()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final f(Lu3/f;)V
    .locals 6
    .param p1    # Lu3/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "statement"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget v0, p0, Landroidx/room/j2;->h:I

    .line 8
    const/4 v1, 0x1

    .line 9
    if-gt v1, v0, :cond_7

    .line 11
    move v2, v1

    .line 12
    :goto_0
    iget-object v3, p0, Landroidx/room/j2;->g:[I

    .line 14
    aget v3, v3, v2

    .line 16
    if-eq v3, v1, :cond_6

    .line 18
    const/4 v4, 0x2

    .line 19
    if-eq v3, v4, :cond_5

    .line 21
    const/4 v4, 0x3

    .line 22
    if-eq v3, v4, :cond_4

    .line 24
    const/4 v4, 0x4

    .line 25
    const-string v5, "Required value was null."

    .line 27
    if-eq v3, v4, :cond_2

    .line 29
    const/4 v4, 0x5

    .line 30
    if-eq v3, v4, :cond_0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    iget-object v3, p0, Landroidx/room/j2;->f:[[B

    .line 35
    aget-object v3, v3, v2

    .line 37
    if-eqz v3, :cond_1

    .line 39
    invoke-interface {p1, v2, v3}, Lu3/f;->J(I[B)V

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 45
    invoke-direct {p1, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p1

    .line 49
    :cond_2
    iget-object v3, p0, Landroidx/room/j2;->e:[Ljava/lang/String;

    .line 51
    aget-object v3, v3, v2

    .line 53
    if-eqz v3, :cond_3

    .line 55
    invoke-interface {p1, v2, v3}, Lu3/f;->X2(ILjava/lang/String;)V

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 61
    invoke-direct {p1, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    throw p1

    .line 65
    :cond_4
    iget-object v3, p0, Landroidx/room/j2;->d:[D

    .line 67
    aget-wide v4, v3, v2

    .line 69
    invoke-interface {p1, v2, v4, v5}, Lu3/f;->S(ID)V

    .line 72
    goto :goto_1

    .line 73
    :cond_5
    iget-object v3, p0, Landroidx/room/j2;->c:[J

    .line 75
    aget-wide v4, v3, v2

    .line 77
    invoke-interface {p1, v2, v4, v5}, Lu3/f;->G(IJ)V

    .line 80
    goto :goto_1

    .line 81
    :cond_6
    invoke-interface {p1, v2}, Lu3/f;->M(I)V

    .line 84
    :goto_1
    if-eq v2, v0, :cond_7

    .line 86
    add-int/lit8 v2, v2, 0x1

    .line 88
    goto :goto_0

    .line 89
    :cond_7
    return-void
.end method

.method public final g(Landroidx/room/j2;)V
    .locals 4
    .param p1    # Landroidx/room/j2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget v0, p1, Landroidx/room/j2;->h:I

    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 10
    iget-object v1, p1, Landroidx/room/j2;->g:[I

    .line 12
    iget-object v2, p0, Landroidx/room/j2;->g:[I

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-static {v1, v3, v2, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    iget-object v1, p1, Landroidx/room/j2;->c:[J

    .line 20
    iget-object v2, p0, Landroidx/room/j2;->c:[J

    .line 22
    invoke-static {v1, v3, v2, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 25
    iget-object v1, p1, Landroidx/room/j2;->e:[Ljava/lang/String;

    .line 27
    iget-object v2, p0, Landroidx/room/j2;->e:[Ljava/lang/String;

    .line 29
    invoke-static {v1, v3, v2, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 32
    iget-object v1, p1, Landroidx/room/j2;->f:[[B

    .line 34
    iget-object v2, p0, Landroidx/room/j2;->f:[[B

    .line 36
    invoke-static {v1, v3, v2, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 39
    iget-object p1, p1, Landroidx/room/j2;->d:[D

    .line 41
    iget-object v1, p0, Landroidx/room/j2;->d:[D

    .line 43
    invoke-static {p1, v3, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 46
    return-void
.end method

.method public j0()V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/j2;->g:[I

    .line 3
    const/4 v4, 0x6

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static/range {v0 .. v5}, Lkotlin/collections/ArraysKt;->T1([IIIIILjava/lang/Object;)V

    .line 11
    iget-object v6, p0, Landroidx/room/j2;->e:[Ljava/lang/String;

    .line 13
    const/4 v10, 0x6

    .line 14
    const/4 v11, 0x0

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x0

    .line 17
    const/4 v9, 0x0

    .line 18
    invoke-static/range {v6 .. v11}, Lkotlin/collections/ArraysKt;->V1([Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 21
    iget-object v0, p0, Landroidx/room/j2;->f:[[B

    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-static/range {v0 .. v5}, Lkotlin/collections/ArraysKt;->V1([Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 27
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, Landroidx/room/j2;->b:Ljava/lang/String;

    .line 30
    return-void
.end method

.method public final o()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/room/j2;->a:I

    .line 3
    return v0
.end method

.method public final release()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/room/j2;->l:Ljava/util/TreeMap;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Landroidx/room/j2;->a:I

    .line 6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    sget-object v1, Landroidx/room/j2;->i:Landroidx/room/j2$b;

    .line 15
    invoke-virtual {v1}, Landroidx/room/j2$b;->f()V

    .line 18
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    monitor-exit v0

    .line 24
    throw v1
.end method

.method public final u(Ljava/lang/String;I)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "query"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/room/j2;->b:Ljava/lang/String;

    .line 8
    iput p2, p0, Landroidx/room/j2;->h:I

    .line 10
    return-void
.end method

.method public final v()Landroidx/room/h2;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/room/h2;

    .line 3
    invoke-virtual {p0}, Landroidx/room/j2;->b()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Landroidx/room/i2;

    .line 9
    invoke-direct {v2, p0}, Landroidx/room/i2;-><init>(Landroidx/room/j2;)V

    .line 12
    invoke-direct {v0, v1, v2}, Landroidx/room/h2;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 15
    return-object v0
.end method
