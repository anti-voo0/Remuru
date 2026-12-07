.class public final Landroidx/compose/ui/spatial/m;
.super Ljava/lang/Object;
.source "ThrottledCallbacks.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/spatial/m$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nThrottledCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacks\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,535:1\n437#1,7:537\n427#1:568\n428#1,6:585\n434#1:598\n419#1,3:599\n422#1,3:603\n427#1:606\n428#1,6:623\n434#1:636\n419#1,6:637\n1051#2:536\n1051#2:602\n397#3,3:544\n354#3,6:547\n364#3,3:554\n367#3,9:558\n400#3:567\n397#3,3:569\n354#3,6:572\n364#3,3:579\n367#3,2:583\n370#3,6:591\n400#3:597\n397#3,3:607\n354#3,6:610\n364#3,3:617\n367#3,2:621\n370#3,6:629\n400#3:635\n397#3,3:643\n354#3,6:646\n364#3,3:653\n367#3,9:657\n400#3:666\n1399#4:553\n1270#4:557\n1399#4:578\n1270#4:582\n1399#4:616\n1270#4:620\n1399#4:652\n1270#4:656\n679#5:667\n1#6:668\n*S KotlinDebug\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacks\n*L\n186#1:537,7\n208#1:568\n208#1:585,6\n208#1:598\n224#1:599,3\n224#1:603,3\n252#1:606\n252#1:623,6\n252#1:636\n263#1:637,6\n123#1:536\n231#1:602\n192#1:544,3\n192#1:547,6\n192#1:554,3\n192#1:558,9\n192#1:567\n208#1:569,3\n208#1:572,6\n208#1:579,3\n208#1:583,2\n208#1:591,6\n208#1:597\n252#1:607,3\n252#1:610,6\n252#1:617,3\n252#1:621,2\n252#1:629,6\n252#1:635\n427#1:643,3\n427#1:646,6\n427#1:653,3\n427#1:657,9\n427#1:666\n192#1:553\n192#1:557\n208#1:578\n208#1:582\n252#1:616\n252#1:620\n427#1:652\n427#1:656\n446#1:667\n446#1:668\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008,\u0008\u0001\u0018\u00002\u00020\u0001:\u0001HB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J=\u0010\u0011\u001a\u00020\u00102\n\u0010\t\u001a\u00060\u0008R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\n2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012JE\u0010\u0014\u001a\u00020\u00042\n\u0010\t\u001a\u00060\u0008R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\n2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u00102\n\u0010\t\u001a\u00060\u0008R\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001b\u0010\u0005\u001a\u00020\u00182\n\u0010\t\u001a\u00060\u0008R\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0019J0\u0010\u001c\u001a\u00020\u0010*\u00060\u0008R\u00020\u00002\u0016\u0010\u001b\u001a\u0012\u0012\u0008\u0012\u00060\u0008R\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u001aH\u0082\u0008\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ6\u0010\u001f\u001a\u00020\u0010*\u000c\u0012\u0008\u0012\u00060\u0008R\u00020\u00000\u001e2\u0016\u0010\u001b\u001a\u0012\u0012\u0008\u0012\u00060\u0008R\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u001aH\u0082\u0008\u00a2\u0006\u0004\u0008\u001f\u0010 J>\u0010#\u001a\u00020\u0010*\u000c\u0012\u0008\u0012\u00060\u0008R\u00020\u00000\u001e2\u0006\u0010\"\u001a\u00020!2\u0016\u0010\u001b\u001a\u0012\u0012\u0008\u0012\u00060\u0008R\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u001aH\u0082\u0008\u00a2\u0006\u0004\u0008#\u0010$J5\u0010\'\u001a\u00060\u0008R\u00020\u0000*\u000c\u0012\u0008\u0012\u00060\u0008R\u00020\u00000\u001e2\u0006\u0010%\u001a\u00020!2\n\u0010&\u001a\u00060\u0008R\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J1\u0010)\u001a\u00020\u0018*\u000c\u0012\u0008\u0012\u00060\u0008R\u00020\u00000\u001e2\u0006\u0010%\u001a\u00020!2\n\u0010&\u001a\u00060\u0008R\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008)\u0010*J7\u00100\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n2\u0008\u0010-\u001a\u0004\u0018\u00010\r2\u0006\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u00020!\u00a2\u0006\u0004\u00080\u00101JA\u00109\u001a\u0002082\u0006\u0010\"\u001a\u00020!2\u0006\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00100\u001a\u00a2\u0006\u0004\u00089\u0010:JA\u0010;\u001a\u0002082\u0006\u0010\"\u001a\u00020!2\u0006\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00100\u001a\u00a2\u0006\u0004\u0008;\u0010:J-\u0010>\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004\u00a2\u0006\u0004\u0008>\u0010?J(\u0010@\u001a\u00020\u00102\u0016\u00107\u001a\u0012\u0012\u0008\u0012\u00060\u0008R\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u001aH\u0086\u0008\u00a2\u0006\u0004\u0008@\u0010AJ\u0015\u0010B\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004\u00a2\u0006\u0004\u0008B\u0010CJ\u0015\u0010D\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004\u00a2\u0006\u0004\u0008D\u0010CJ\u0015\u0010E\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004\u00a2\u0006\u0004\u0008E\u0010CJ3\u0010F\u001a\u00020\u00102\n\u0010\t\u001a\u00060\u0008R\u00020\u00002\u0006\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008F\u0010GR!\u0010L\u001a\u000c\u0012\u0008\u0012\u00060\u0008R\u00020\u00000\u001e8\u0006\u00a2\u0006\u000c\n\u0004\u0008H\u0010I\u001a\u0004\u0008J\u0010KR(\u0010R\u001a\u0008\u0018\u00010\u0008R\u00020\u00008\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008M\u0010N\u001a\u0004\u0008O\u0010P\"\u0004\u0008Q\u0010\u0017R\"\u0010W\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010S\u001a\u0004\u0008T\u0010U\"\u0004\u0008V\u0010CR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010S\u001a\u0004\u0008X\u0010U\"\u0004\u0008Y\u0010CR\"\u0010\u000c\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010S\u001a\u0004\u0008Z\u0010U\"\u0004\u0008[\u0010CR\"\u0010^\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008D\u0010S\u001a\u0004\u0008\\\u0010U\"\u0004\u0008]\u0010CR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008B\u0010_\u001a\u0004\u0008`\u0010a\"\u0004\u0008b\u0010c\u00a8\u0006d"
    }
    d2 = {
        "Landroidx/compose/ui/spatial/m;",
        "",
        "<init>",
        "()V",
        "",
        "x",
        "y",
        "(J)J",
        "Landroidx/compose/ui/spatial/m$a;",
        "entry",
        "Landroidx/compose/ui/unit/r;",
        "windowOffset",
        "screenOffset",
        "Landroidx/compose/ui/graphics/v3;",
        "viewToWindowMatrix",
        "currentMillis",
        "",
        "e",
        "(Landroidx/compose/ui/spatial/m$a;JJ[FJ)V",
        "minDeadline",
        "d",
        "(Landroidx/compose/ui/spatial/m$a;JJ[FJJ)J",
        "c",
        "(Landroidx/compose/ui/spatial/m$a;)V",
        "",
        "(Landroidx/compose/ui/spatial/m$a;)Z",
        "Lkotlin/Function1;",
        "block",
        "r",
        "(Landroidx/compose/ui/spatial/m$a;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/collection/a2;",
        "s",
        "(Landroidx/collection/a2;Lkotlin/jvm/functions/Function1;)V",
        "",
        "id",
        "z",
        "(Landroidx/collection/a2;ILkotlin/jvm/functions/Function1;)V",
        "key",
        "value",
        "t",
        "(Landroidx/collection/a2;ILandroidx/compose/ui/spatial/m$a;)Landroidx/compose/ui/spatial/m$a;",
        "u",
        "(Landroidx/collection/a2;ILandroidx/compose/ui/spatial/m$a;)Z",
        "screen",
        "window",
        "matrix",
        "windowWidth",
        "windowHeight",
        "H",
        "(JJ[FII)Z",
        "throttleMillis",
        "debounceMillis",
        "Landroidx/compose/ui/node/j;",
        "node",
        "Landroidx/compose/ui/spatial/l;",
        "callback",
        "Landroidx/compose/ui/node/j$a;",
        "w",
        "(IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;",
        "v",
        "topLeft",
        "bottomRight",
        "h",
        "(IJJJ)V",
        "j",
        "(Lkotlin/jvm/functions/Function1;)V",
        "g",
        "(J)V",
        "f",
        "G",
        "i",
        "(Landroidx/compose/ui/spatial/m$a;JJJ)V",
        "a",
        "Landroidx/collection/a2;",
        "m",
        "()Landroidx/collection/a2;",
        "rectChangedMap",
        "b",
        "Landroidx/compose/ui/spatial/m$a;",
        "k",
        "()Landroidx/compose/ui/spatial/m$a;",
        "A",
        "globalChangeEntries",
        "J",
        "l",
        "()J",
        "B",
        "minDebounceDeadline",
        "p",
        "E",
        "n",
        "C",
        "q",
        "F",
        "windowSize",
        "[F",
        "o",
        "()[F",
        "D",
        "([F)V",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nThrottledCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacks\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,535:1\n437#1,7:537\n427#1:568\n428#1,6:585\n434#1:598\n419#1,3:599\n422#1,3:603\n427#1:606\n428#1,6:623\n434#1:636\n419#1,6:637\n1051#2:536\n1051#2:602\n397#3,3:544\n354#3,6:547\n364#3,3:554\n367#3,9:558\n400#3:567\n397#3,3:569\n354#3,6:572\n364#3,3:579\n367#3,2:583\n370#3,6:591\n400#3:597\n397#3,3:607\n354#3,6:610\n364#3,3:617\n367#3,2:621\n370#3,6:629\n400#3:635\n397#3,3:643\n354#3,6:646\n364#3,3:653\n367#3,9:657\n400#3:666\n1399#4:553\n1270#4:557\n1399#4:578\n1270#4:582\n1399#4:616\n1270#4:620\n1399#4:652\n1270#4:656\n679#5:667\n1#6:668\n*S KotlinDebug\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacks\n*L\n186#1:537,7\n208#1:568\n208#1:585,6\n208#1:598\n224#1:599,3\n224#1:603,3\n252#1:606\n252#1:623,6\n252#1:636\n263#1:637,6\n123#1:536\n231#1:602\n192#1:544,3\n192#1:547,6\n192#1:554,3\n192#1:558,9\n192#1:567\n208#1:569,3\n208#1:572,6\n208#1:579,3\n208#1:583,2\n208#1:591,6\n208#1:597\n252#1:607,3\n252#1:610,6\n252#1:617,3\n252#1:621,2\n252#1:629,6\n252#1:635\n427#1:643,3\n427#1:646,6\n427#1:653,3\n427#1:657,9\n427#1:666\n192#1:553\n192#1:557\n208#1:578\n208#1:582\n252#1:616\n252#1:620\n427#1:652\n427#1:656\n446#1:667\n446#1:668\n*E\n"
    }
.end annotation


# static fields
.field public static final h:I = 0x8


# instance fields
.field private final a:Landroidx/collection/a2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/a2<",
            "Landroidx/compose/ui/spatial/m$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/spatial/m$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:J

.field private d:J

.field private e:J

.field private f:J

.field private g:[F
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Landroidx/collection/r0;->j()Landroidx/collection/a2;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/compose/ui/spatial/m;->a:Landroidx/collection/a2;

    .line 10
    const-wide/16 v0, -0x1

    .line 12
    iput-wide v0, p0, Landroidx/compose/ui/spatial/m;->c:J

    .line 14
    sget-object v0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 22
    move-result-wide v1

    .line 23
    iput-wide v1, p0, Landroidx/compose/ui/spatial/m;->d:J

    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 31
    move-result-wide v0

    .line 32
    iput-wide v0, p0, Landroidx/compose/ui/spatial/m;->e:J

    .line 34
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/spatial/m;Landroidx/collection/a2;ILandroidx/compose/ui/spatial/m$a;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/spatial/m;->u(Landroidx/collection/a2;ILandroidx/compose/ui/spatial/m$a;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b(Landroidx/compose/ui/spatial/m;Landroidx/compose/ui/spatial/m$a;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/spatial/m;->x(Landroidx/compose/ui/spatial/m$a;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final c(Landroidx/compose/ui/spatial/m$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/m;->b:Landroidx/compose/ui/spatial/m$a;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/spatial/m$a;->p(Landroidx/compose/ui/spatial/m$a;)V

    .line 6
    iput-object p1, p0, Landroidx/compose/ui/spatial/m;->b:Landroidx/compose/ui/spatial/m$a;

    .line 8
    return-void
.end method

.method private final d(Landroidx/compose/ui/spatial/m$a;JJ[FJJ)J
    .locals 12

    .prologue
    .line 1
    move-wide/from16 v1, p7

    .line 3
    move-wide/from16 v10, p9

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->e()J

    .line 8
    move-result-wide v3

    .line 9
    const-wide/16 v5, 0x0

    .line 11
    cmp-long v3, v3, v5

    .line 13
    if-lez v3, :cond_1

    .line 15
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->h()J

    .line 18
    move-result-wide v3

    .line 19
    cmp-long v3, v3, v5

    .line 21
    if-lez v3, :cond_1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->h()J

    .line 26
    move-result-wide v3

    .line 27
    sub-long v3, v1, v3

    .line 29
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->e()J

    .line 32
    move-result-wide v5

    .line 33
    cmp-long v3, v3, v5

    .line 35
    if-ltz v3, :cond_0

    .line 37
    invoke-virtual {p1, v1, v2}, Landroidx/compose/ui/spatial/m$a;->n(J)V

    .line 40
    const-wide/16 v1, -0x1

    .line 42
    invoke-virtual {p1, v1, v2}, Landroidx/compose/ui/spatial/m$a;->o(J)V

    .line 45
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->l()J

    .line 48
    move-result-wide v1

    .line 49
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->c()J

    .line 52
    move-result-wide v3

    .line 53
    move-object v0, p1

    .line 54
    move-wide v5, p2

    .line 55
    move-wide/from16 v7, p4

    .line 57
    move-object/from16 v9, p6

    .line 59
    invoke-virtual/range {v0 .. v9}, Landroidx/compose/ui/spatial/m$a;->b(JJJJ[F)V

    .line 62
    return-wide v10

    .line 63
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->h()J

    .line 66
    move-result-wide v0

    .line 67
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->e()J

    .line 70
    move-result-wide v2

    .line 71
    add-long/2addr v2, v0

    .line 72
    invoke-static {v10, v11, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 75
    move-result-wide v0

    .line 76
    return-wide v0

    .line 77
    :cond_1
    return-wide v10
.end method

.method private final e(Landroidx/compose/ui/spatial/m$a;JJ[FJ)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-wide/from16 v11, p7

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m$a;->g()J

    .line 10
    move-result-wide v2

    .line 11
    sub-long v4, v11, v2

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m$a;->k()J

    .line 16
    move-result-wide v6

    .line 17
    cmp-long v4, v4, v6

    .line 19
    const/4 v5, 0x1

    .line 20
    const/4 v6, 0x0

    .line 21
    if-gtz v4, :cond_1

    .line 23
    const-wide/high16 v7, -0x8000000000000000L

    .line 25
    cmp-long v2, v2, v7

    .line 27
    if-nez v2, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v2, v6

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    move v2, v5

    .line 33
    :goto_1
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m$a;->e()J

    .line 36
    move-result-wide v3

    .line 37
    const-wide/16 v13, 0x0

    .line 39
    cmp-long v3, v3, v13

    .line 41
    if-nez v3, :cond_2

    .line 43
    move v15, v5

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    move v15, v6

    .line 46
    :goto_2
    invoke-virtual {v1, v11, v12}, Landroidx/compose/ui/spatial/m$a;->o(J)V

    .line 49
    if-eqz v2, :cond_3

    .line 51
    if-eqz v15, :cond_3

    .line 53
    invoke-virtual {v1, v11, v12}, Landroidx/compose/ui/spatial/m$a;->n(J)V

    .line 56
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m$a;->l()J

    .line 59
    move-result-wide v2

    .line 60
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m$a;->c()J

    .line 63
    move-result-wide v4

    .line 64
    move-wide/from16 v6, p2

    .line 66
    move-wide/from16 v8, p4

    .line 68
    move-object/from16 v10, p6

    .line 70
    invoke-virtual/range {v1 .. v10}, Landroidx/compose/ui/spatial/m$a;->b(JJJJ[F)V

    .line 73
    :cond_3
    if-nez v15, :cond_4

    .line 75
    iget-wide v1, v0, Landroidx/compose/ui/spatial/m;->c:J

    .line 77
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/spatial/m$a;->e()J

    .line 80
    move-result-wide v3

    .line 81
    add-long/2addr v3, v11

    .line 82
    cmp-long v5, v1, v13

    .line 84
    if-lez v5, :cond_4

    .line 86
    cmp-long v3, v3, v1

    .line 88
    if-gez v3, :cond_4

    .line 90
    iput-wide v1, v0, Landroidx/compose/ui/spatial/m;->c:J

    .line 92
    :cond_4
    return-void
.end method

.method private final r(Landroidx/compose/ui/spatial/m$a;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/spatial/m$a;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/spatial/m$a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 9
    move-result-object p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    return-void
.end method

.method private final s(Landroidx/collection/a2;Lkotlin/jvm/functions/Function1;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/a2<",
            "Landroidx/compose/ui/spatial/m$a;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/spatial/m$a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 3
    iget-object p1, p1, Landroidx/collection/q0;->a:[J

    .line 5
    array-length v1, p1

    .line 6
    add-int/lit8 v1, v1, -0x2

    .line 8
    if-ltz v1, :cond_3

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    aget-wide v4, p1, v3

    .line 14
    not-long v6, v4

    .line 15
    const/4 v8, 0x7

    .line 16
    shl-long/2addr v6, v8

    .line 17
    and-long/2addr v6, v4

    .line 18
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 23
    and-long/2addr v6, v8

    .line 24
    cmp-long v6, v6, v8

    .line 26
    if-eqz v6, :cond_2

    .line 28
    sub-int v6, v3, v1

    .line 30
    not-int v6, v6

    .line 31
    ushr-int/lit8 v6, v6, 0x1f

    .line 33
    const/16 v7, 0x8

    .line 35
    rsub-int/lit8 v6, v6, 0x8

    .line 37
    move v8, v2

    .line 38
    :goto_1
    if-ge v8, v6, :cond_1

    .line 40
    const-wide/16 v9, 0xff

    .line 42
    and-long/2addr v9, v4

    .line 43
    const-wide/16 v11, 0x80

    .line 45
    cmp-long v9, v9, v11

    .line 47
    if-gez v9, :cond_0

    .line 49
    shl-int/lit8 v9, v3, 0x3

    .line 51
    add-int/2addr v9, v8

    .line 52
    aget-object v9, v0, v9

    .line 54
    check-cast v9, Landroidx/compose/ui/spatial/m$a;

    .line 56
    :goto_2
    if-eqz v9, :cond_0

    .line 58
    invoke-interface {p2, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    invoke-virtual {v9}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 64
    move-result-object v9

    .line 65
    goto :goto_2

    .line 66
    :cond_0
    shr-long/2addr v4, v7

    .line 67
    add-int/lit8 v8, v8, 0x1

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    if-ne v6, v7, :cond_3

    .line 72
    :cond_2
    if-eq v3, v1, :cond_3

    .line 74
    add-int/lit8 v3, v3, 0x1

    .line 76
    goto :goto_0

    .line 77
    :cond_3
    return-void
.end method

.method private final t(Landroidx/collection/a2;ILandroidx/compose/ui/spatial/m$a;)Landroidx/compose/ui/spatial/m$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/a2<",
            "Landroidx/compose/ui/spatial/m$a;",
            ">;I",
            "Landroidx/compose/ui/spatial/m$a;",
            ")",
            "Landroidx/compose/ui/spatial/m$a;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p1, p2, p3}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 10
    move-object v0, p3

    .line 11
    :cond_0
    check-cast v0, Landroidx/compose/ui/spatial/m$a;

    .line 13
    if-eq v0, p3, :cond_2

    .line 15
    :goto_0
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 21
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v0, p3}, Landroidx/compose/ui/spatial/m$a;->p(Landroidx/compose/ui/spatial/m$a;)V

    .line 32
    :cond_2
    return-object p3
.end method

.method private final u(Landroidx/collection/a2;ILandroidx/compose/ui/spatial/m$a;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/a2<",
            "Landroidx/compose/ui/spatial/m$a;",
            ">;I",
            "Landroidx/compose/ui/spatial/m$a;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroidx/collection/a2;->e0(I)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/compose/ui/spatial/m$a;

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {v0, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v1, :cond_2

    .line 18
    invoke-virtual {p3}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p3, v3}, Landroidx/compose/ui/spatial/m$a;->p(Landroidx/compose/ui/spatial/m$a;)V

    .line 25
    if-eqz v0, :cond_1

    .line 27
    invoke-virtual {p1, p2, v0}, Landroidx/collection/a2;->c0(ILjava/lang/Object;)Ljava/lang/Object;

    .line 30
    return v2

    .line 31
    :cond_1
    invoke-virtual {p3}, Landroidx/compose/ui/spatial/m$a;->j()Landroidx/compose/ui/node/j;

    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p1}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->P()Z

    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_5

    .line 49
    invoke-static {p1}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 52
    move-result-object p2

    .line 53
    invoke-interface {p2}, Landroidx/compose/ui/node/z1;->m0()Landroidx/compose/ui/spatial/j;

    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p2, p1}, Landroidx/compose/ui/spatial/j;->B(Landroidx/compose/ui/node/l0;)V

    .line 60
    return v2

    .line 61
    :cond_2
    invoke-virtual {p1, p2, v0}, Landroidx/collection/a2;->c0(ILjava/lang/Object;)Ljava/lang/Object;

    .line 64
    :goto_0
    if-eqz v0, :cond_5

    .line 66
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 69
    move-result-object p1

    .line 70
    if-nez p1, :cond_3

    .line 72
    :goto_1
    const/4 p1, 0x0

    .line 73
    return p1

    .line 74
    :cond_3
    if-ne p1, p3, :cond_4

    .line 76
    invoke-virtual {p3}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {v0, p1}, Landroidx/compose/ui/spatial/m$a;->p(Landroidx/compose/ui/spatial/m$a;)V

    .line 83
    invoke-virtual {p3, v3}, Landroidx/compose/ui/spatial/m$a;->p(Landroidx/compose/ui/spatial/m$a;)V

    .line 86
    return v2

    .line 87
    :cond_4
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 90
    move-result-object v0

    .line 91
    goto :goto_0

    .line 92
    :cond_5
    return v2
.end method

.method private final x(Landroidx/compose/ui/spatial/m$a;)Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/m;->b:Landroidx/compose/ui/spatial/m$a;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ne v0, p1, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/ui/spatial/m;->b:Landroidx/compose/ui/spatial/m$a;

    .line 13
    invoke-virtual {p1, v2}, Landroidx/compose/ui/spatial/m$a;->p(Landroidx/compose/ui/spatial/m$a;)V

    .line 16
    return v1

    .line 17
    :cond_0
    if-eqz v0, :cond_1

    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 22
    move-result-object v3

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move-object v3, v2

    .line 25
    :goto_0
    move-object v4, v3

    .line 26
    move-object v3, v0

    .line 27
    move-object v0, v4

    .line 28
    if-eqz v0, :cond_4

    .line 30
    if-ne v0, p1, :cond_3

    .line 32
    if-eqz v3, :cond_2

    .line 34
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v3, v0}, Landroidx/compose/ui/spatial/m$a;->p(Landroidx/compose/ui/spatial/m$a;)V

    .line 41
    :cond_2
    invoke-virtual {p1, v2}, Landroidx/compose/ui/spatial/m$a;->p(Landroidx/compose/ui/spatial/m$a;)V

    .line 44
    return v1

    .line 45
    :cond_3
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 48
    move-result-object v3

    .line 49
    goto :goto_0

    .line 50
    :cond_4
    const/4 p1, 0x0

    .line 51
    return p1
.end method

.method private final y(J)J
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    shr-long/2addr p1, v0

    .line 3
    shl-long/2addr p1, v0

    .line 4
    return-wide p1
.end method

.method private final z(Landroidx/collection/a2;ILkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/a2<",
            "Landroidx/compose/ui/spatial/m$a;",
            ">;I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/spatial/m$a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/ui/spatial/m$a;

    .line 7
    :goto_0
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 12
    move-result-object p2

    .line 13
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-object p1, p2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void
.end method


# virtual methods
.method public final A(Landroidx/compose/ui/spatial/m$a;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/spatial/m$a;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/spatial/m;->b:Landroidx/compose/ui/spatial/m$a;

    .line 3
    return-void
.end method

.method public final B(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m;->c:J

    .line 3
    return-void
.end method

.method public final C(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m;->e:J

    .line 3
    return-void
.end method

.method public final D([F)V
    .locals 0
    .param p1    # [F
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/spatial/m;->g:[F

    .line 3
    return-void
.end method

.method public final E(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m;->d:J

    .line 3
    return-void
.end method

.method public final F(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m;->f:J

    .line 3
    return-void
.end method

.method public final G(J)V
    .locals 26

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-wide v1, v0, Landroidx/compose/ui/spatial/m;->c:J

    .line 5
    cmp-long v1, v1, p1

    .line 7
    if-lez v1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-wide v2, v0, Landroidx/compose/ui/spatial/m;->d:J

    .line 12
    iget-wide v4, v0, Landroidx/compose/ui/spatial/m;->e:J

    .line 14
    iget-object v6, v0, Landroidx/compose/ui/spatial/m;->g:[F

    .line 16
    iget-object v1, v0, Landroidx/compose/ui/spatial/m;->a:Landroidx/collection/a2;

    .line 18
    iget-object v11, v1, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 20
    iget-object v12, v1, Landroidx/collection/q0;->a:[J

    .line 22
    array-length v1, v12

    .line 23
    add-int/lit8 v13, v1, -0x2

    .line 25
    if-ltz v13, :cond_5

    .line 27
    const/16 v16, 0x0

    .line 29
    move/from16 v1, v16

    .line 31
    const-wide v7, 0x7fffffffffffffffL

    .line 36
    :goto_0
    aget-wide v9, v12, v1

    .line 38
    const-wide v17, 0x7fffffffffffffffL

    .line 43
    not-long v14, v9

    .line 44
    const/16 v19, 0x7

    .line 46
    shl-long v14, v14, v19

    .line 48
    and-long/2addr v14, v9

    .line 49
    const-wide v19, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 54
    and-long v14, v14, v19

    .line 56
    cmp-long v14, v14, v19

    .line 58
    if-eqz v14, :cond_4

    .line 60
    sub-int v14, v1, v13

    .line 62
    not-int v14, v14

    .line 63
    ushr-int/lit8 v14, v14, 0x1f

    .line 65
    const/16 v15, 0x8

    .line 67
    rsub-int/lit8 v14, v14, 0x8

    .line 69
    move-wide/from16 v19, v9

    .line 71
    move/from16 v9, v16

    .line 73
    :goto_1
    if-ge v9, v14, :cond_3

    .line 75
    const-wide/16 v21, 0xff

    .line 77
    and-long v21, v19, v21

    .line 79
    const-wide/16 v23, 0x80

    .line 81
    cmp-long v10, v21, v23

    .line 83
    if-gez v10, :cond_2

    .line 85
    shl-int/lit8 v10, v1, 0x3

    .line 87
    add-int/2addr v10, v9

    .line 88
    aget-object v10, v11, v10

    .line 90
    check-cast v10, Landroidx/compose/ui/spatial/m$a;

    .line 92
    :goto_2
    if-eqz v10, :cond_1

    .line 94
    move/from16 v25, v1

    .line 96
    move/from16 v21, v9

    .line 98
    move-object v1, v10

    .line 99
    move-wide v9, v7

    .line 100
    move-wide/from16 v7, p1

    .line 102
    invoke-direct/range {v0 .. v10}, Landroidx/compose/ui/spatial/m;->d(Landroidx/compose/ui/spatial/m$a;JJ[FJJ)J

    .line 105
    move-result-wide v9

    .line 106
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 109
    move-result-object v1

    .line 110
    move-wide v7, v9

    .line 111
    move/from16 v9, v21

    .line 113
    move-object v10, v1

    .line 114
    move/from16 v1, v25

    .line 116
    goto :goto_2

    .line 117
    :cond_1
    move/from16 v21, v9

    .line 119
    move-wide v9, v7

    .line 120
    :goto_3
    move/from16 v25, v1

    .line 122
    goto :goto_4

    .line 123
    :cond_2
    move/from16 v21, v9

    .line 125
    goto :goto_3

    .line 126
    :goto_4
    shr-long v19, v19, v15

    .line 128
    add-int/lit8 v9, v21, 0x1

    .line 130
    move/from16 v1, v25

    .line 132
    goto :goto_1

    .line 133
    :cond_3
    move/from16 v25, v1

    .line 135
    if-ne v14, v15, :cond_6

    .line 137
    move/from16 v1, v25

    .line 139
    :cond_4
    if-eq v1, v13, :cond_6

    .line 141
    add-int/lit8 v1, v1, 0x1

    .line 143
    goto :goto_0

    .line 144
    :cond_5
    const-wide v17, 0x7fffffffffffffffL

    .line 149
    move-wide/from16 v7, v17

    .line 151
    :cond_6
    iget-object v1, v0, Landroidx/compose/ui/spatial/m;->b:Landroidx/compose/ui/spatial/m$a;

    .line 153
    if-eqz v1, :cond_8

    .line 155
    move-wide v9, v7

    .line 156
    :goto_5
    if-eqz v1, :cond_7

    .line 158
    move-wide/from16 v7, p1

    .line 160
    invoke-direct/range {v0 .. v10}, Landroidx/compose/ui/spatial/m;->d(Landroidx/compose/ui/spatial/m$a;JJ[FJJ)J

    .line 163
    move-result-wide v9

    .line 164
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 167
    move-result-object v1

    .line 168
    goto :goto_5

    .line 169
    :cond_7
    move-wide v7, v9

    .line 170
    :cond_8
    cmp-long v1, v7, v17

    .line 172
    if-nez v1, :cond_9

    .line 174
    const-wide/16 v7, -0x1

    .line 176
    :cond_9
    iput-wide v7, v0, Landroidx/compose/ui/spatial/m;->c:J

    .line 178
    return-void
.end method

.method public final H(JJ[FII)Z
    .locals 4
    .param p5    # [F
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/m;->d:J

    .line 3
    invoke-static {p3, p4, v0, v1}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 10
    iput-wide p3, p0, Landroidx/compose/ui/spatial/m;->d:J

    .line 12
    move p3, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p3, 0x0

    .line 15
    :goto_0
    iget-wide v2, p0, Landroidx/compose/ui/spatial/m;->e:J

    .line 17
    invoke-static {p1, p2, v2, v3}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 20
    move-result p4

    .line 21
    if-nez p4, :cond_1

    .line 23
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m;->e:J

    .line 25
    move p3, v1

    .line 26
    :cond_1
    if-eqz p5, :cond_2

    .line 28
    iput-object p5, p0, Landroidx/compose/ui/spatial/m;->g:[F

    .line 30
    move p3, v1

    .line 31
    :cond_2
    int-to-long p1, p6

    .line 32
    const/16 p4, 0x20

    .line 34
    shl-long/2addr p1, p4

    .line 35
    int-to-long p4, p7

    .line 36
    const-wide p6, 0xffffffffL

    .line 41
    and-long/2addr p4, p6

    .line 42
    or-long/2addr p1, p4

    .line 43
    iget-wide p4, p0, Landroidx/compose/ui/spatial/m;->f:J

    .line 45
    cmp-long p4, p1, p4

    .line 47
    if-eqz p4, :cond_3

    .line 49
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m;->f:J

    .line 51
    return v1

    .line 52
    :cond_3
    return p3
.end method

.method public final f(J)V
    .locals 14

    .prologue
    .line 1
    iget-wide v2, p0, Landroidx/compose/ui/spatial/m;->d:J

    .line 3
    iget-wide v4, p0, Landroidx/compose/ui/spatial/m;->e:J

    .line 5
    iget-object v6, p0, Landroidx/compose/ui/spatial/m;->g:[F

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/spatial/m;->b:Landroidx/compose/ui/spatial/m$a;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    move-object v1, v0

    .line 12
    :goto_0
    if-eqz v1, :cond_0

    .line 14
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m$a;->j()Landroidx/compose/ui/node/j;

    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 25
    move-result-object v7

    .line 26
    invoke-interface {v7}, Landroidx/compose/ui/node/z1;->m0()Landroidx/compose/ui/spatial/j;

    .line 29
    move-result-object v7

    .line 30
    invoke-virtual {v7, v0}, Landroidx/compose/ui/spatial/j;->e(Landroidx/compose/ui/node/l0;)J

    .line 33
    move-result-wide v7

    .line 34
    invoke-virtual {v1, v7, v8}, Landroidx/compose/ui/spatial/m$a;->q(J)V

    .line 37
    const/16 v9, 0x20

    .line 39
    shr-long v10, v7, v9

    .line 41
    long-to-int v10, v10

    .line 42
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->getWidth()I

    .line 45
    move-result v11

    .line 46
    add-int/2addr v11, v10

    .line 47
    const-wide v12, 0xffffffffL

    .line 52
    and-long/2addr v7, v12

    .line 53
    long-to-int v7, v7

    .line 54
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->getHeight()I

    .line 57
    move-result v0

    .line 58
    add-int/2addr v0, v7

    .line 59
    int-to-long v7, v11

    .line 60
    shl-long/2addr v7, v9

    .line 61
    int-to-long v9, v0

    .line 62
    and-long/2addr v9, v12

    .line 63
    or-long/2addr v7, v9

    .line 64
    invoke-virtual {v1, v7, v8}, Landroidx/compose/ui/spatial/m$a;->m(J)V

    .line 67
    move-object v0, p0

    .line 68
    move-wide v7, p1

    .line 69
    invoke-direct/range {v0 .. v8}, Landroidx/compose/ui/spatial/m;->e(Landroidx/compose/ui/spatial/m$a;JJ[FJ)V

    .line 72
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 75
    move-result-object v1

    .line 76
    goto :goto_0

    .line 77
    :cond_0
    return-void
.end method

.method public final g(J)V
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-wide v2, v0, Landroidx/compose/ui/spatial/m;->d:J

    .line 5
    iget-wide v4, v0, Landroidx/compose/ui/spatial/m;->e:J

    .line 7
    iget-object v6, v0, Landroidx/compose/ui/spatial/m;->g:[F

    .line 9
    iget-object v1, v0, Landroidx/compose/ui/spatial/m;->a:Landroidx/collection/a2;

    .line 11
    iget-object v9, v1, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 13
    iget-object v10, v1, Landroidx/collection/q0;->a:[J

    .line 15
    array-length v1, v10

    .line 16
    add-int/lit8 v11, v1, -0x2

    .line 18
    if-ltz v11, :cond_3

    .line 20
    const/4 v12, 0x0

    .line 21
    move v13, v12

    .line 22
    :goto_0
    aget-wide v7, v10, v13

    .line 24
    not-long v14, v7

    .line 25
    const/4 v1, 0x7

    .line 26
    shl-long/2addr v14, v1

    .line 27
    and-long/2addr v14, v7

    .line 28
    const-wide v16, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 33
    and-long v14, v14, v16

    .line 35
    cmp-long v1, v14, v16

    .line 37
    if-eqz v1, :cond_2

    .line 39
    sub-int v1, v13, v11

    .line 41
    not-int v1, v1

    .line 42
    ushr-int/lit8 v1, v1, 0x1f

    .line 44
    const/16 v14, 0x8

    .line 46
    rsub-int/lit8 v15, v1, 0x8

    .line 48
    move-wide/from16 v16, v7

    .line 50
    move v1, v12

    .line 51
    :goto_1
    if-ge v1, v15, :cond_1

    .line 53
    const-wide/16 v7, 0xff

    .line 55
    and-long v7, v16, v7

    .line 57
    const-wide/16 v18, 0x80

    .line 59
    cmp-long v7, v7, v18

    .line 61
    if-gez v7, :cond_0

    .line 63
    shl-int/lit8 v7, v13, 0x3

    .line 65
    add-int/2addr v7, v1

    .line 66
    aget-object v7, v9, v7

    .line 68
    check-cast v7, Landroidx/compose/ui/spatial/m$a;

    .line 70
    :goto_2
    if-eqz v7, :cond_0

    .line 72
    move/from16 v18, v1

    .line 74
    move-object v1, v7

    .line 75
    move-wide/from16 v7, p1

    .line 77
    invoke-direct/range {v0 .. v8}, Landroidx/compose/ui/spatial/m;->e(Landroidx/compose/ui/spatial/m$a;JJ[FJ)V

    .line 80
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 83
    move-result-object v7

    .line 84
    move-object/from16 v0, p0

    .line 86
    move/from16 v1, v18

    .line 88
    goto :goto_2

    .line 89
    :cond_0
    move/from16 v18, v1

    .line 91
    shr-long v16, v16, v14

    .line 93
    add-int/lit8 v1, v18, 0x1

    .line 95
    move-object/from16 v0, p0

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    if-ne v15, v14, :cond_3

    .line 100
    :cond_2
    if-eq v13, v11, :cond_3

    .line 102
    add-int/lit8 v13, v13, 0x1

    .line 104
    move-object/from16 v0, p0

    .line 106
    goto :goto_0

    .line 107
    :cond_3
    return-void
.end method

.method public final h(IJJJ)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/m;->a:Landroidx/collection/a2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/compose/ui/spatial/m$a;

    .line 9
    :goto_0
    move-object v1, p1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 15
    move-result-object p1

    .line 16
    move-object v0, p0

    .line 17
    move-wide v2, p2

    .line 18
    move-wide v4, p4

    .line 19
    move-wide v6, p6

    .line 20
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/ui/spatial/m;->i(Landroidx/compose/ui/spatial/m$a;JJJ)V

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public final i(Landroidx/compose/ui/spatial/m$a;JJJ)V
    .locals 14
    .param p1    # Landroidx/compose/ui/spatial/m$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object v0, p1

    .line 2
    move-wide/from16 v1, p6

    .line 4
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->g()J

    .line 7
    move-result-wide v3

    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->k()J

    .line 11
    move-result-wide v5

    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/spatial/m$a;->e()J

    .line 15
    move-result-wide v7

    .line 16
    sub-long v9, v1, v3

    .line 18
    cmp-long v9, v9, v5

    .line 20
    if-gez v9, :cond_1

    .line 22
    const-wide/high16 v12, -0x8000000000000000L

    .line 24
    cmp-long v3, v3, v12

    .line 26
    if-nez v3, :cond_0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v3, 0x0

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    const/4 v3, 0x1

    .line 32
    :goto_1
    const-wide/16 v12, 0x0

    .line 34
    cmp-long v4, v7, v12

    .line 36
    if-nez v4, :cond_2

    .line 38
    const/4 v4, 0x1

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/4 v4, 0x0

    .line 41
    :goto_2
    cmp-long v5, v5, v12

    .line 43
    if-nez v5, :cond_3

    .line 45
    const/4 v5, 0x1

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    const/4 v5, 0x0

    .line 48
    :goto_3
    invoke-virtual/range {p1 .. p3}, Landroidx/compose/ui/spatial/m$a;->q(J)V

    .line 51
    move-wide/from16 v10, p4

    .line 53
    invoke-virtual {p1, v10, v11}, Landroidx/compose/ui/spatial/m$a;->m(J)V

    .line 56
    if-nez v4, :cond_4

    .line 58
    if-eqz v5, :cond_5

    .line 60
    :cond_4
    if-eqz v4, :cond_6

    .line 62
    :cond_5
    const/4 v9, 0x1

    .line 63
    goto :goto_4

    .line 64
    :cond_6
    const/4 v9, 0x0

    .line 65
    :goto_4
    if-eqz v3, :cond_7

    .line 67
    if-eqz v9, :cond_7

    .line 69
    const-wide/16 v3, -0x1

    .line 71
    invoke-virtual {p1, v3, v4}, Landroidx/compose/ui/spatial/m$a;->o(J)V

    .line 74
    invoke-virtual {p1, v1, v2}, Landroidx/compose/ui/spatial/m$a;->n(J)V

    .line 77
    iget-wide v5, p0, Landroidx/compose/ui/spatial/m;->d:J

    .line 79
    iget-wide v7, p0, Landroidx/compose/ui/spatial/m;->e:J

    .line 81
    iget-object v9, p0, Landroidx/compose/ui/spatial/m;->g:[F

    .line 83
    move-wide/from16 v1, p2

    .line 85
    move-wide v3, v10

    .line 86
    invoke-virtual/range {v0 .. v9}, Landroidx/compose/ui/spatial/m$a;->b(JJJJ[F)V

    .line 89
    return-void

    .line 90
    :cond_7
    if-nez v4, :cond_8

    .line 92
    invoke-virtual {p1, v1, v2}, Landroidx/compose/ui/spatial/m$a;->o(J)V

    .line 95
    iget-wide v3, p0, Landroidx/compose/ui/spatial/m;->c:J

    .line 97
    add-long v0, v1, v7

    .line 99
    cmp-long v2, v3, v12

    .line 101
    if-lez v2, :cond_8

    .line 103
    cmp-long v0, v0, v3

    .line 105
    if-gez v0, :cond_8

    .line 107
    iput-wide v3, p0, Landroidx/compose/ui/spatial/m;->c:J

    .line 109
    :cond_8
    return-void
.end method

.method public final j(Lkotlin/jvm/functions/Function1;)V
    .locals 17
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/spatial/m$a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/spatial/m;->a:Landroidx/collection/a2;

    .line 5
    iget-object v2, v1, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 7
    iget-object v1, v1, Landroidx/collection/q0;->a:[J

    .line 9
    array-length v3, v1

    .line 10
    add-int/lit8 v3, v3, -0x2

    .line 12
    if-ltz v3, :cond_4

    .line 14
    const/4 v4, 0x0

    .line 15
    move v5, v4

    .line 16
    :goto_0
    aget-wide v6, v1, v5

    .line 18
    not-long v8, v6

    .line 19
    const/4 v10, 0x7

    .line 20
    shl-long/2addr v8, v10

    .line 21
    and-long/2addr v8, v6

    .line 22
    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 27
    and-long/2addr v8, v10

    .line 28
    cmp-long v8, v8, v10

    .line 30
    if-eqz v8, :cond_3

    .line 32
    sub-int v8, v5, v3

    .line 34
    not-int v8, v8

    .line 35
    ushr-int/lit8 v8, v8, 0x1f

    .line 37
    const/16 v9, 0x8

    .line 39
    rsub-int/lit8 v8, v8, 0x8

    .line 41
    move v10, v4

    .line 42
    :goto_1
    if-ge v10, v8, :cond_2

    .line 44
    const-wide/16 v11, 0xff

    .line 46
    and-long/2addr v11, v6

    .line 47
    const-wide/16 v13, 0x80

    .line 49
    cmp-long v11, v11, v13

    .line 51
    if-gez v11, :cond_1

    .line 53
    shl-int/lit8 v11, v5, 0x3

    .line 55
    add-int/2addr v11, v10

    .line 56
    aget-object v11, v2, v11

    .line 58
    check-cast v11, Landroidx/compose/ui/spatial/m$a;

    .line 60
    move-object v12, v11

    .line 61
    :goto_2
    if-eqz v12, :cond_1

    .line 63
    invoke-virtual {v11}, Landroidx/compose/ui/spatial/m$a;->g()J

    .line 66
    move-result-wide v13

    .line 67
    const-wide/high16 v15, -0x8000000000000000L

    .line 69
    cmp-long v13, v13, v15

    .line 71
    if-nez v13, :cond_0

    .line 73
    move-object/from16 v13, p1

    .line 75
    invoke-interface {v13, v11}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    goto :goto_3

    .line 79
    :cond_0
    move-object/from16 v13, p1

    .line 81
    :goto_3
    invoke-virtual {v12}, Landroidx/compose/ui/spatial/m$a;->i()Landroidx/compose/ui/spatial/m$a;

    .line 84
    move-result-object v12

    .line 85
    goto :goto_2

    .line 86
    :cond_1
    move-object/from16 v13, p1

    .line 88
    shr-long/2addr v6, v9

    .line 89
    add-int/lit8 v10, v10, 0x1

    .line 91
    goto :goto_1

    .line 92
    :cond_2
    move-object/from16 v13, p1

    .line 94
    if-ne v8, v9, :cond_4

    .line 96
    goto :goto_4

    .line 97
    :cond_3
    move-object/from16 v13, p1

    .line 99
    :goto_4
    if-eq v5, v3, :cond_4

    .line 101
    add-int/lit8 v5, v5, 0x1

    .line 103
    goto :goto_0

    .line 104
    :cond_4
    return-void
.end method

.method public final k()Landroidx/compose/ui/spatial/m$a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/m;->b:Landroidx/compose/ui/spatial/m$a;

    .line 3
    return-object v0
.end method

.method public final l()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/m;->c:J

    .line 3
    return-wide v0
.end method

.method public final m()Landroidx/collection/a2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/a2<",
            "Landroidx/compose/ui/spatial/m$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/m;->a:Landroidx/collection/a2;

    .line 3
    return-object v0
.end method

.method public final n()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/m;->e:J

    .line 3
    return-wide v0
.end method

.method public final o()[F
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/m;->g:[F

    .line 3
    return-object v0
.end method

.method public final p()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/m;->d:J

    .line 3
    return-wide v0
.end method

.method public final q()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/m;->f:J

    .line 3
    return-wide v0
.end method

.method public final v(IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;
    .locals 9
    .param p6    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJJ",
            "Landroidx/compose/ui/node/j;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/spatial/l;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/node/j$a;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p4, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    move-wide v5, p2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-wide v5, p4

    .line 10
    :goto_0
    new-instance v0, Landroidx/compose/ui/spatial/m$a;

    .line 12
    move-object v1, p0

    .line 13
    move v2, p1

    .line 14
    move-wide v3, p2

    .line 15
    move-object v7, p6

    .line 16
    move-object/from16 v8, p7

    .line 18
    invoke-direct/range {v0 .. v8}, Landroidx/compose/ui/spatial/m$a;-><init>(Landroidx/compose/ui/spatial/m;IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)V

    .line 21
    iget-object v2, p0, Landroidx/compose/ui/spatial/m;->b:Landroidx/compose/ui/spatial/m$a;

    .line 23
    invoke-virtual {v0, v2}, Landroidx/compose/ui/spatial/m$a;->p(Landroidx/compose/ui/spatial/m$a;)V

    .line 26
    iput-object v0, p0, Landroidx/compose/ui/spatial/m;->b:Landroidx/compose/ui/spatial/m$a;

    .line 28
    return-object v0
.end method

.method public final w(IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;
    .locals 10
    .param p6    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJJ",
            "Landroidx/compose/ui/node/j;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/spatial/l;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/node/j$a;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p4, v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    move-wide v6, p2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-wide v6, p4

    .line 10
    :goto_0
    iget-object p4, p0, Landroidx/compose/ui/spatial/m;->a:Landroidx/collection/a2;

    .line 12
    new-instance v1, Landroidx/compose/ui/spatial/m$a;

    .line 14
    move-object v2, p0

    .line 15
    move v3, p1

    .line 16
    move-wide v4, p2

    .line 17
    move-object/from16 v8, p6

    .line 19
    move-object/from16 v9, p7

    .line 21
    invoke-direct/range {v1 .. v9}, Landroidx/compose/ui/spatial/m$a;-><init>(Landroidx/compose/ui/spatial/m;IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)V

    .line 24
    invoke-direct {p0, p4, p1, v1}, Landroidx/compose/ui/spatial/m;->t(Landroidx/collection/a2;ILandroidx/compose/ui/spatial/m$a;)Landroidx/compose/ui/spatial/m$a;

    .line 27
    return-object v1
.end method
