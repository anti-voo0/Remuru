.class public final Landroidx/compose/ui/input/pointer/m;
.super Ljava/lang/Object;
.source "MotionEventAdapter.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/input/pointer/m$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMotionEventAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionEventAdapter.android.kt\nandroidx/compose/ui/input/pointer/MotionEventAdapter\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n+ 5 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,681:1\n30#2:682\n30#2:686\n30#2:691\n30#2:695\n30#2:700\n30#2:705\n30#2:709\n30#2:713\n53#3,3:683\n53#3,3:687\n53#3,3:692\n53#3,3:696\n53#3,3:701\n53#3,3:706\n53#3,3:710\n53#3,3:714\n517#4:690\n139#5:699\n1#6:704\n*S KotlinDebug\n*F\n+ 1 MotionEventAdapter.android.kt\nandroidx/compose/ui/input/pointer/MotionEventAdapter\n*L\n238#1:682\n331#1:686\n507#1:691\n509#1:695\n551#1:700\n569#1:705\n611#1:709\n643#1:713\n238#1:683,3\n331#1:687,3\n507#1:692,3\n509#1:696,3\n551#1:701,3\n569#1:706,3\n611#1:710,3\n643#1:714,3\n339#1:690\n550#1:699\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u0001:\u0001\u0008B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u0017\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r*\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\tJ9\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ!\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0000\u00a2\u0006\u0004\u0008\u001f\u0010 J%\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0008\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0000\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008&\u0010\'R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010)R \u00100\u001a\u00020+8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010,\u0012\u0004\u0008/\u0010\u0003\u001a\u0004\u0008-\u0010.R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u00102R\u001a\u00107\u001a\u0008\u0012\u0004\u0012\u00020\u001b048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u001a\u0010;\u001a\u0008\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010:R\u0016\u0010=\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010<R\u0016\u0010>\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010<R\u0016\u0010@\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010?R\u0016\u0010A\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010B\u00a8\u0006D"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/m;",
        "",
        "<init>",
        "()V",
        "",
        "m",
        "Landroid/view/MotionEvent;",
        "motionEvent",
        "a",
        "(Landroid/view/MotionEvent;)V",
        "l",
        "",
        "pointerId",
        "",
        "k",
        "(Landroid/view/MotionEvent;I)Z",
        "motionEventPointerId",
        "Landroidx/compose/ui/input/pointer/e0;",
        "h",
        "(I)J",
        "b",
        "Landroidx/compose/ui/input/pointer/u0;",
        "positionCalculator",
        "Lo0/g;",
        "rawPositionOverride",
        "index",
        "pressed",
        "Landroidx/compose/ui/input/pointer/i0;",
        "f",
        "(Landroidx/compose/ui/input/pointer/u0;Landroid/view/MotionEvent;Lo0/g;IZ)Landroidx/compose/ui/input/pointer/i0;",
        "Landroidx/compose/ui/input/pointer/h0;",
        "e",
        "(Landroid/view/MotionEvent;Landroidx/compose/ui/input/pointer/u0;)Landroidx/compose/ui/input/pointer/h0;",
        "Ls0/d;",
        "primaryDirectionalMotionAxisOverride",
        "Ls0/a;",
        "c",
        "(Landroid/view/MotionEvent;Ls0/d;)Ls0/a;",
        "g",
        "(I)V",
        "",
        "J",
        "nextId",
        "Landroid/util/SparseLongArray;",
        "Landroid/util/SparseLongArray;",
        "i",
        "()Landroid/util/SparseLongArray;",
        "j",
        "motionEventToComposePointerIdMap",
        "Landroid/util/SparseBooleanArray;",
        "Landroid/util/SparseBooleanArray;",
        "activeHoverIds",
        "",
        "d",
        "Ljava/util/List;",
        "pointers",
        "Landroidx/collection/i1;",
        "Landroidx/compose/ui/input/pointer/m$a;",
        "Landroidx/collection/i1;",
        "previousIndirectPointerEventData",
        "I",
        "previousToolType",
        "previousSource",
        "Z",
        "isInFakeFingerGesture",
        "isReinterpretingFakeFingerGesture",
        "Lo0/g;",
        "inferredCursorRawOffset",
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
        "SMAP\nMotionEventAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionEventAdapter.android.kt\nandroidx/compose/ui/input/pointer/MotionEventAdapter\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n+ 5 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,681:1\n30#2:682\n30#2:686\n30#2:691\n30#2:695\n30#2:700\n30#2:705\n30#2:709\n30#2:713\n53#3,3:683\n53#3,3:687\n53#3,3:692\n53#3,3:696\n53#3,3:701\n53#3,3:706\n53#3,3:710\n53#3,3:714\n517#4:690\n139#5:699\n1#6:704\n*S KotlinDebug\n*F\n+ 1 MotionEventAdapter.android.kt\nandroidx/compose/ui/input/pointer/MotionEventAdapter\n*L\n238#1:682\n331#1:686\n507#1:691\n509#1:695\n551#1:700\n569#1:705\n611#1:709\n643#1:713\n238#1:683,3\n331#1:687,3\n507#1:692,3\n509#1:696,3\n551#1:701,3\n569#1:706,3\n611#1:710,3\n643#1:714,3\n339#1:690\n550#1:699\n*E\n"
    }
.end annotation


# static fields
.field public static final k:I = 0x8


# instance fields
.field private a:J

.field private final b:Landroid/util/SparseLongArray;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroid/util/SparseBooleanArray;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/i0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/collection/i1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/i1<",
            "Landroidx/compose/ui/input/pointer/m$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:I

.field private g:I

.field private h:Z

.field private i:Z

.field private j:Lo0/g;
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
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroid/util/SparseLongArray;

    .line 6
    invoke-direct {v0}, Landroid/util/SparseLongArray;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 11
    new-instance v0, Landroid/util/SparseBooleanArray;

    .line 13
    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/compose/ui/input/pointer/m;->c:Landroid/util/SparseBooleanArray;

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    iput-object v0, p0, Landroidx/compose/ui/input/pointer/m;->d:Ljava/util/List;

    .line 25
    new-instance v0, Landroidx/collection/i1;

    .line 27
    const/4 v1, 0x1

    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-direct {v0, v3, v1, v2}, Landroidx/collection/i1;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 33
    iput-object v0, p0, Landroidx/compose/ui/input/pointer/m;->e:Landroidx/collection/i1;

    .line 35
    const/4 v0, -0x1

    .line 36
    iput v0, p0, Landroidx/compose/ui/input/pointer/m;->f:I

    .line 38
    iput v0, p0, Landroidx/compose/ui/input/pointer/m;->g:I

    .line 40
    return-void
.end method

.method private final a(Landroid/view/MotionEvent;)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x1

    .line 7
    if-eqz v0, :cond_1

    .line 9
    const/4 v3, 0x5

    .line 10
    if-eq v0, v3, :cond_1

    .line 12
    const/16 v3, 0x9

    .line 14
    if-eq v0, v3, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 21
    move-result p1

    .line 22
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 24
    invoke-virtual {v0, p1}, Landroid/util/SparseLongArray;->indexOfKey(I)I

    .line 27
    move-result v0

    .line 28
    if-gez v0, :cond_2

    .line 30
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 32
    iget-wide v3, p0, Landroidx/compose/ui/input/pointer/m;->a:J

    .line 34
    add-long/2addr v1, v3

    .line 35
    iput-wide v1, p0, Landroidx/compose/ui/input/pointer/m;->a:J

    .line 37
    invoke-virtual {v0, p1, v3, v4}, Landroid/util/SparseLongArray;->put(IJ)V

    .line 40
    return-void

    .line 41
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 44
    move-result v0

    .line 45
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 48
    move-result v3

    .line 49
    iget-object v4, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 51
    invoke-virtual {v4, v3}, Landroid/util/SparseLongArray;->indexOfKey(I)I

    .line 54
    move-result v4

    .line 55
    if-gez v4, :cond_2

    .line 57
    iget-object v4, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 59
    iget-wide v5, p0, Landroidx/compose/ui/input/pointer/m;->a:J

    .line 61
    add-long/2addr v1, v5

    .line 62
    iput-wide v1, p0, Landroidx/compose/ui/input/pointer/m;->a:J

    .line 64
    invoke-virtual {v4, v3, v5, v6}, Landroid/util/SparseLongArray;->put(IJ)V

    .line 67
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 70
    move-result p1

    .line 71
    const/4 v0, 0x3

    .line 72
    if-ne p1, v0, :cond_2

    .line 74
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/m;->c:Landroid/util/SparseBooleanArray;

    .line 76
    const/4 v0, 0x1

    .line 77
    invoke-virtual {p1, v3, v0}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 80
    :cond_2
    :goto_0
    return-void
.end method

.method private final b(Landroid/view/MotionEvent;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getSource()I

    .line 17
    move-result p1

    .line 18
    iget v1, p0, Landroidx/compose/ui/input/pointer/m;->f:I

    .line 20
    if-ne v0, v1, :cond_2

    .line 22
    iget v1, p0, Landroidx/compose/ui/input/pointer/m;->g:I

    .line 24
    if-eq p1, v1, :cond_1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    return-void

    .line 28
    :cond_2
    :goto_1
    iput v0, p0, Landroidx/compose/ui/input/pointer/m;->f:I

    .line 30
    iput p1, p0, Landroidx/compose/ui/input/pointer/m;->g:I

    .line 32
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/m;->c:Landroid/util/SparseBooleanArray;

    .line 34
    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clear()V

    .line 37
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 39
    invoke-virtual {p1}, Landroid/util/SparseLongArray;->clear()V

    .line 42
    return-void
.end method

.method public static synthetic d(Landroidx/compose/ui/input/pointer/m;Landroid/view/MotionEvent;Ls0/d;ILjava/lang/Object;)Ls0/a;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/input/pointer/m;->c(Landroid/view/MotionEvent;Ls0/d;)Ls0/a;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final f(Landroidx/compose/ui/input/pointer/u0;Landroid/view/MotionEvent;Lo0/g;IZ)Landroidx/compose/ui/input/pointer/i0;
    .locals 43

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move/from16 v3, p4

    .line 9
    invoke-virtual {v2, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 12
    move-result v4

    .line 13
    invoke-direct {v0, v4}, Landroidx/compose/ui/input/pointer/m;->h(I)J

    .line 16
    move-result-wide v6

    .line 17
    invoke-virtual {v2, v3}, Landroid/view/MotionEvent;->getPressure(I)F

    .line 20
    move-result v15

    .line 21
    invoke-virtual {v2, v3}, Landroid/view/MotionEvent;->getX(I)F

    .line 24
    move-result v4

    .line 25
    invoke-virtual {v2, v3}, Landroid/view/MotionEvent;->getY(I)F

    .line 28
    move-result v5

    .line 29
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 32
    move-result v4

    .line 33
    int-to-long v8, v4

    .line 34
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 37
    move-result v4

    .line 38
    int-to-long v4, v4

    .line 39
    const/16 v10, 0x20

    .line 41
    shl-long/2addr v8, v10

    .line 42
    const-wide v11, 0xffffffffL

    .line 47
    and-long/2addr v4, v11

    .line 48
    or-long/2addr v4, v8

    .line 49
    const/16 v8, 0x1d

    .line 51
    if-nez v3, :cond_1

    .line 53
    if-eqz p3, :cond_0

    .line 55
    invoke-virtual/range {p3 .. p3}, Lo0/g;->B()J

    .line 58
    move-result-wide v13

    .line 59
    move-wide/from16 v16, v13

    .line 61
    move v14, v10

    .line 62
    move-wide/from16 v9, v16

    .line 64
    move-wide/from16 v16, v11

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawX()F

    .line 70
    move-result v9

    .line 71
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getRawY()F

    .line 74
    move-result v13

    .line 75
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 78
    move-result v9

    .line 79
    move v14, v10

    .line 80
    move-wide/from16 v16, v11

    .line 82
    int-to-long v10, v9

    .line 83
    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 86
    move-result v9

    .line 87
    int-to-long v12, v9

    .line 88
    shl-long v9, v10, v14

    .line 90
    and-long v11, v12, v16

    .line 92
    or-long/2addr v9, v11

    .line 93
    :goto_0
    invoke-interface {v1, v9, v10}, Landroidx/compose/ui/input/pointer/u0;->o(J)J

    .line 96
    move-result-wide v11

    .line 97
    :goto_1
    move-wide v12, v11

    .line 98
    :goto_2
    move-wide v10, v9

    .line 99
    goto :goto_4

    .line 100
    :cond_1
    move v14, v10

    .line 101
    move-wide/from16 v16, v11

    .line 103
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 105
    if-lt v9, v8, :cond_3

    .line 107
    if-eqz p3, :cond_2

    .line 109
    invoke-virtual/range {p3 .. p3}, Lo0/g;->B()J

    .line 112
    move-result-wide v9

    .line 113
    goto :goto_3

    .line 114
    :cond_2
    sget-object v9, Landroidx/compose/ui/input/pointer/o;->a:Landroidx/compose/ui/input/pointer/o;

    .line 116
    invoke-virtual {v9, v2, v3}, Landroidx/compose/ui/input/pointer/o;->a(Landroid/view/MotionEvent;I)J

    .line 119
    move-result-wide v9

    .line 120
    :goto_3
    invoke-interface {v1, v9, v10}, Landroidx/compose/ui/input/pointer/u0;->o(J)J

    .line 123
    move-result-wide v11

    .line 124
    goto :goto_1

    .line 125
    :cond_3
    invoke-interface {v1, v4, v5}, Landroidx/compose/ui/input/pointer/u0;->G(J)J

    .line 128
    move-result-wide v9

    .line 129
    move-wide v12, v4

    .line 130
    goto :goto_2

    .line 131
    :goto_4
    invoke-virtual {v2, v3}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 134
    move-result v1

    .line 135
    const/4 v9, 0x3

    .line 136
    if-eqz v1, :cond_c

    .line 138
    move/from16 v18, v14

    .line 140
    const/4 v14, 0x1

    .line 141
    if-eq v1, v14, :cond_7

    .line 143
    const/4 v14, 0x2

    .line 144
    if-eq v1, v14, :cond_6

    .line 146
    if-eq v1, v9, :cond_5

    .line 148
    const/4 v14, 0x4

    .line 149
    if-eq v1, v14, :cond_4

    .line 151
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 153
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->e()I

    .line 159
    move-result v1

    .line 160
    goto :goto_6

    .line 161
    :cond_4
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 163
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->a()I

    .line 169
    move-result v1

    .line 170
    goto :goto_6

    .line 171
    :cond_5
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 173
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->b()I

    .line 179
    move-result v1

    .line 180
    goto :goto_6

    .line 181
    :cond_6
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 183
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->c()I

    .line 189
    move-result v1

    .line 190
    goto :goto_6

    .line 191
    :cond_7
    sget-boolean v1, Landroidx/compose/ui/l;->k:Z

    .line 193
    if-eqz v1, :cond_b

    .line 195
    const/16 v1, 0x2002

    .line 197
    invoke-virtual {v2, v1}, Landroid/view/InputEvent;->isFromSource(I)Z

    .line 200
    move-result v1

    .line 201
    if-nez v1, :cond_8

    .line 203
    const v1, 0x100008

    .line 206
    invoke-virtual {v2, v1}, Landroid/view/InputEvent;->isFromSource(I)Z

    .line 209
    move-result v1

    .line 210
    if-eqz v1, :cond_9

    .line 212
    :cond_8
    iget-boolean v1, v0, Landroidx/compose/ui/input/pointer/m;->h:Z

    .line 214
    if-eqz v1, :cond_a

    .line 216
    iget-boolean v1, v0, Landroidx/compose/ui/input/pointer/m;->i:Z

    .line 218
    if-eqz v1, :cond_9

    .line 220
    goto :goto_5

    .line 221
    :cond_9
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 223
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    .line 229
    move-result v1

    .line 230
    goto :goto_6

    .line 231
    :cond_a
    :goto_5
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 233
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->b()I

    .line 239
    move-result v1

    .line 240
    goto :goto_6

    .line 241
    :cond_b
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 243
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    .line 249
    move-result v1

    .line 250
    goto :goto_6

    .line 251
    :cond_c
    move/from16 v18, v14

    .line 253
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 255
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 258
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->e()I

    .line 261
    move-result v1

    .line 262
    :goto_6
    new-instance v14, Ljava/util/ArrayList;

    .line 264
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getHistorySize()I

    .line 267
    move-result v9

    .line 268
    invoke-direct {v14, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 271
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getHistorySize()I

    .line 274
    move-result v9

    .line 275
    move/from16 v20, v1

    .line 277
    const/4 v8, 0x0

    .line 278
    :goto_7
    const/16 v22, 0x0

    .line 280
    const/high16 v24, 0x3f800000    # 1.0f

    .line 282
    const/16 v25, 0x0

    .line 284
    if-ge v8, v9, :cond_11

    .line 286
    invoke-virtual {v2, v3, v8}, Landroid/view/MotionEvent;->getHistoricalX(II)F

    .line 289
    move-result v26

    .line 290
    invoke-virtual {v2, v3, v8}, Landroid/view/MotionEvent;->getHistoricalY(II)F

    .line 293
    move-result v27

    .line 294
    invoke-static/range {v26 .. v26}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 297
    move-result v28

    .line 298
    const v29, 0x7fffffff

    .line 301
    and-int v1, v28, v29

    .line 303
    move-wide/from16 v30, v4

    .line 305
    const/high16 v4, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 307
    if-ge v1, v4, :cond_10

    .line 309
    invoke-static/range {v27 .. v27}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 312
    move-result v1

    .line 313
    and-int v1, v1, v29

    .line 315
    if-ge v1, v4, :cond_10

    .line 317
    invoke-static/range {v26 .. v26}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 320
    move-result v1

    .line 321
    int-to-long v4, v1

    .line 322
    invoke-static/range {v27 .. v27}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 325
    move-result v1

    .line 326
    move-wide/from16 v26, v4

    .line 328
    int-to-long v4, v1

    .line 329
    shl-long v26, v26, v18

    .line 331
    and-long v4, v4, v16

    .line 333
    or-long v35, v26, v4

    .line 335
    invoke-virtual {v2, v8}, Landroid/view/MotionEvent;->getHistoricalEventTime(I)J

    .line 338
    move-result-wide v33

    .line 339
    const/16 v1, 0x34

    .line 341
    invoke-virtual {v2, v1, v3, v8}, Landroid/view/MotionEvent;->getHistoricalAxisValue(III)F

    .line 344
    move-result v1

    .line 345
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 348
    move-result-object v1

    .line 349
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 352
    move-result v4

    .line 353
    cmpl-float v4, v4, v25

    .line 355
    if-lez v4, :cond_d

    .line 357
    move-object/from16 v22, v1

    .line 359
    :cond_d
    if-eqz v22, :cond_e

    .line 361
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Float;->floatValue()F

    .line 364
    move-result v24

    .line 365
    :cond_e
    move/from16 v37, v24

    .line 367
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 369
    const/16 v4, 0x1d

    .line 371
    if-lt v1, v4, :cond_f

    .line 373
    invoke-static {v2}, Landroidx/compose/ui/input/pointer/j;->a(Landroid/view/MotionEvent;)I

    .line 376
    move-result v1

    .line 377
    const/4 v4, 0x3

    .line 378
    if-ne v1, v4, :cond_f

    .line 380
    const/16 v1, 0x32

    .line 382
    invoke-virtual {v2, v1, v3, v8}, Landroid/view/MotionEvent;->getHistoricalAxisValue(III)F

    .line 385
    move-result v1

    .line 386
    const/16 v4, 0x33

    .line 388
    invoke-virtual {v2, v4, v3, v8}, Landroid/view/MotionEvent;->getHistoricalAxisValue(III)F

    .line 391
    move-result v4

    .line 392
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 395
    move-result v1

    .line 396
    move/from16 v21, v4

    .line 398
    int-to-long v4, v1

    .line 399
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 402
    move-result v1

    .line 403
    move-wide/from16 v21, v4

    .line 405
    int-to-long v4, v1

    .line 406
    shl-long v21, v21, v18

    .line 408
    and-long v4, v4, v16

    .line 410
    or-long v4, v21, v4

    .line 412
    :goto_8
    move-wide/from16 v38, v4

    .line 414
    goto :goto_9

    .line 415
    :cond_f
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 417
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 420
    invoke-static {}, Lo0/g;->c()J

    .line 423
    move-result-wide v4

    .line 424
    goto :goto_8

    .line 425
    :goto_9
    new-instance v32, Landroidx/compose/ui/input/pointer/e;

    .line 427
    const/16 v42, 0x0

    .line 429
    move-wide/from16 v40, v35

    .line 431
    invoke-direct/range {v32 .. v42}, Landroidx/compose/ui/input/pointer/e;-><init>(JJFJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 434
    move-object/from16 v1, v32

    .line 436
    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 439
    :cond_10
    add-int/lit8 v8, v8, 0x1

    .line 441
    move-wide/from16 v4, v30

    .line 443
    goto/16 :goto_7

    .line 445
    :cond_11
    move-wide/from16 v30, v4

    .line 447
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 450
    move-result v1

    .line 451
    const/16 v4, 0x8

    .line 453
    if-ne v1, v4, :cond_12

    .line 455
    const/16 v1, 0xa

    .line 457
    invoke-virtual {v2, v1}, Landroid/view/MotionEvent;->getAxisValue(I)F

    .line 460
    move-result v1

    .line 461
    const/16 v4, 0x9

    .line 463
    invoke-virtual {v2, v4}, Landroid/view/MotionEvent;->getAxisValue(I)F

    .line 466
    move-result v4

    .line 467
    neg-float v4, v4

    .line 468
    add-float v4, v4, v25

    .line 470
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 473
    move-result v1

    .line 474
    int-to-long v8, v1

    .line 475
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 478
    move-result v1

    .line 479
    int-to-long v4, v1

    .line 480
    shl-long v8, v8, v18

    .line 482
    and-long v4, v4, v16

    .line 484
    or-long/2addr v4, v8

    .line 485
    goto :goto_a

    .line 486
    :cond_12
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 488
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 491
    invoke-static {}, Lo0/g;->c()J

    .line 494
    move-result-wide v4

    .line 495
    :goto_a
    sget-boolean v1, Landroidx/compose/ui/l;->k:Z

    .line 497
    if-eqz v1, :cond_14

    .line 499
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 501
    const/16 v8, 0x1d

    .line 503
    if-lt v1, v8, :cond_14

    .line 505
    invoke-static {v2}, Landroidx/compose/ui/input/pointer/j;->a(Landroid/view/MotionEvent;)I

    .line 508
    move-result v1

    .line 509
    const/4 v8, 0x5

    .line 510
    if-ne v1, v8, :cond_14

    .line 512
    const/16 v1, 0x34

    .line 514
    invoke-virtual {v2, v1, v3}, Landroid/view/MotionEvent;->getAxisValue(II)F

    .line 517
    move-result v1

    .line 518
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 521
    move-result-object v1

    .line 522
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 525
    move-result v8

    .line 526
    cmpl-float v8, v8, v25

    .line 528
    if-lez v8, :cond_13

    .line 530
    move-object/from16 v22, v1

    .line 532
    :cond_13
    if-eqz v22, :cond_14

    .line 534
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Float;->floatValue()F

    .line 537
    move-result v24

    .line 538
    :cond_14
    sget-boolean v1, Landroidx/compose/ui/l;->k:Z

    .line 540
    if-eqz v1, :cond_15

    .line 542
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 544
    const/16 v8, 0x1d

    .line 546
    if-lt v1, v8, :cond_15

    .line 548
    invoke-static {v2}, Landroidx/compose/ui/input/pointer/j;->a(Landroid/view/MotionEvent;)I

    .line 551
    move-result v1

    .line 552
    const/4 v8, 0x3

    .line 553
    if-ne v1, v8, :cond_15

    .line 555
    const/16 v1, 0x32

    .line 557
    invoke-virtual {v2, v1, v3}, Landroid/view/MotionEvent;->getAxisValue(II)F

    .line 560
    move-result v1

    .line 561
    const/16 v8, 0x33

    .line 563
    invoke-virtual {v2, v8, v3}, Landroid/view/MotionEvent;->getAxisValue(II)F

    .line 566
    move-result v8

    .line 567
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 570
    move-result v1

    .line 571
    move-wide/from16 v21, v4

    .line 573
    int-to-long v4, v1

    .line 574
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 577
    move-result v1

    .line 578
    int-to-long v8, v1

    .line 579
    shl-long v4, v4, v18

    .line 581
    and-long v8, v8, v16

    .line 583
    or-long/2addr v4, v8

    .line 584
    goto :goto_b

    .line 585
    :cond_15
    move-wide/from16 v21, v4

    .line 587
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 589
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 592
    invoke-static {}, Lo0/g;->c()J

    .line 595
    move-result-wide v4

    .line 596
    :goto_b
    iget-object v1, v0, Landroidx/compose/ui/input/pointer/m;->c:Landroid/util/SparseBooleanArray;

    .line 598
    invoke-virtual {v2, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 601
    move-result v3

    .line 602
    const/4 v8, 0x0

    .line 603
    invoke-virtual {v1, v3, v8}, Landroid/util/SparseBooleanArray;->get(IZ)Z

    .line 606
    move-result v17

    .line 607
    move/from16 v16, v20

    .line 609
    move-wide/from16 v19, v21

    .line 611
    move-wide/from16 v22, v4

    .line 613
    new-instance v5, Landroidx/compose/ui/input/pointer/i0;

    .line 615
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getEventTime()J

    .line 618
    move-result-wide v8

    .line 619
    const/16 v26, 0x0

    .line 621
    move-object/from16 v18, v14

    .line 623
    move/from16 v21, v24

    .line 625
    move-wide/from16 v24, v30

    .line 627
    move/from16 v14, p5

    .line 629
    invoke-direct/range {v5 .. v26}, Landroidx/compose/ui/input/pointer/i0;-><init>(JJJJZFIZLjava/util/List;JFJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 632
    return-object v5
.end method

.method private final h(I)J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseLongArray;->indexOfKey(I)I

    .line 6
    move-result v0

    .line 7
    if-ltz v0, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 11
    invoke-virtual {p1, v0}, Landroid/util/SparseLongArray;->valueAt(I)J

    .line 14
    move-result-wide v0

    .line 15
    return-wide v0

    .line 16
    :cond_0
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/m;->a:J

    .line 18
    const-wide/16 v2, 0x1

    .line 20
    add-long/2addr v2, v0

    .line 21
    iput-wide v2, p0, Landroidx/compose/ui/input/pointer/m;->a:J

    .line 23
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 25
    invoke-virtual {v2, p1, v0, v1}, Landroid/util/SparseLongArray;->put(IJ)V

    .line 28
    return-wide v0
.end method

.method public static synthetic j()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final k(Landroid/view/MotionEvent;I)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    if-ge v2, v0, :cond_1

    .line 9
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 12
    move-result v3

    .line 13
    if-ne v3, p2, :cond_0

    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    return v1
.end method

.method private final l(Landroid/view/MotionEvent;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    const/4 v2, 0x6

    .line 9
    if-eq v0, v2, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 15
    move-result v0

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 19
    move-result v0

    .line 20
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/m;->c:Landroid/util/SparseBooleanArray;

    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-virtual {v2, v0, v3}, Landroid/util/SparseBooleanArray;->get(IZ)Z

    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 29
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 31
    invoke-virtual {v2, v0}, Landroid/util/SparseLongArray;->delete(I)V

    .line 34
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/m;->c:Landroid/util/SparseBooleanArray;

    .line 36
    invoke-virtual {v2, v0}, Landroid/util/SparseBooleanArray;->delete(I)V

    .line 39
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 41
    invoke-virtual {v0}, Landroid/util/SparseLongArray;->size()I

    .line 44
    move-result v0

    .line 45
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 48
    move-result v2

    .line 49
    if-le v0, v2, :cond_3

    .line 51
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 53
    invoke-virtual {v0}, Landroid/util/SparseLongArray;->size()I

    .line 56
    move-result v0

    .line 57
    sub-int/2addr v0, v1

    .line 58
    :goto_1
    const/4 v1, -0x1

    .line 59
    if-ge v1, v0, :cond_3

    .line 61
    iget-object v1, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 63
    invoke-virtual {v1, v0}, Landroid/util/SparseLongArray;->keyAt(I)I

    .line 66
    move-result v1

    .line 67
    invoke-direct {p0, p1, v1}, Landroidx/compose/ui/input/pointer/m;->k(Landroid/view/MotionEvent;I)Z

    .line 70
    move-result v2

    .line 71
    if-nez v2, :cond_2

    .line 73
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 75
    invoke-virtual {v2, v0}, Landroid/util/SparseLongArray;->removeAt(I)V

    .line 78
    iget-object v2, p0, Landroidx/compose/ui/input/pointer/m;->c:Landroid/util/SparseBooleanArray;

    .line 80
    invoke-virtual {v2, v1}, Landroid/util/SparseBooleanArray;->delete(I)V

    .line 83
    :cond_2
    add-int/lit8 v0, v0, -0x1

    .line 85
    goto :goto_1

    .line 86
    :cond_3
    return-void
.end method

.method private final m()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/input/pointer/m;->h:Z

    .line 4
    iput-boolean v0, p0, Landroidx/compose/ui/input/pointer/m;->i:Z

    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Landroidx/compose/ui/input/pointer/m;->j:Lo0/g;

    .line 9
    return-void
.end method


# virtual methods
.method public final c(Landroid/view/MotionEvent;Ls0/d;)Ls0/a;
    .locals 27
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ls0/d;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v5, p1

    .line 5
    invoke-virtual {v5}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 8
    move-result v1

    .line 9
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/input/pointer/m;->b(Landroid/view/MotionEvent;)V

    .line 12
    const/4 v2, 0x3

    .line 13
    if-ne v1, v2, :cond_0

    .line 15
    iget-object v1, v0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 17
    invoke-virtual {v1}, Landroid/util/SparseLongArray;->clear()V

    .line 20
    iget-object v1, v0, Landroidx/compose/ui/input/pointer/m;->c:Landroid/util/SparseBooleanArray;

    .line 22
    invoke-virtual {v1}, Landroid/util/SparseBooleanArray;->clear()V

    .line 25
    const/4 v1, 0x0

    .line 26
    return-object v1

    .line 27
    :cond_0
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/input/pointer/m;->a(Landroid/view/MotionEvent;)V

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eq v1, v3, :cond_2

    .line 34
    const/4 v4, 0x6

    .line 35
    if-eq v1, v4, :cond_1

    .line 37
    const/4 v4, -0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v5}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 42
    move-result v4

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    move v4, v2

    .line 45
    :goto_0
    if-eqz v1, :cond_3

    .line 47
    const/4 v6, 0x2

    .line 48
    if-eq v1, v6, :cond_3

    .line 50
    const/4 v6, 0x5

    .line 51
    if-eq v1, v6, :cond_3

    .line 53
    move v6, v2

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    move v6, v3

    .line 56
    :goto_1
    invoke-virtual {v5}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 59
    move-result v7

    .line 60
    move v8, v2

    .line 61
    new-instance v2, Ljava/util/ArrayList;

    .line 63
    invoke-direct {v2, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 66
    move v9, v8

    .line 67
    :goto_2
    if-ge v9, v7, :cond_a

    .line 69
    invoke-virtual {v5, v9}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 72
    move-result v10

    .line 73
    invoke-direct {v0, v10}, Landroidx/compose/ui/input/pointer/m;->h(I)J

    .line 76
    move-result-wide v12

    .line 77
    invoke-virtual {v5, v9}, Landroid/view/MotionEvent;->getX(I)F

    .line 80
    move-result v10

    .line 81
    invoke-virtual {v5, v9}, Landroid/view/MotionEvent;->getY(I)F

    .line 84
    move-result v11

    .line 85
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 88
    move-result v10

    .line 89
    int-to-long v14, v10

    .line 90
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 93
    move-result v10

    .line 94
    int-to-long v10, v10

    .line 95
    const/16 v16, 0x20

    .line 97
    shl-long v14, v14, v16

    .line 99
    const-wide v16, 0xffffffffL

    .line 104
    and-long v10, v10, v16

    .line 106
    or-long/2addr v10, v14

    .line 107
    if-eq v9, v4, :cond_4

    .line 109
    move/from16 v18, v3

    .line 111
    goto :goto_3

    .line 112
    :cond_4
    move/from16 v18, v8

    .line 114
    :goto_3
    iget-object v14, v0, Landroidx/compose/ui/input/pointer/m;->e:Landroidx/collection/i1;

    .line 116
    invoke-virtual {v14, v12, v13}, Landroidx/collection/i1;->g(J)Ljava/lang/Object;

    .line 119
    move-result-object v14

    .line 120
    check-cast v14, Landroidx/compose/ui/input/pointer/m$a;

    .line 122
    if-ne v9, v4, :cond_6

    .line 124
    iget-object v15, v0, Landroidx/compose/ui/input/pointer/m;->e:Landroidx/collection/i1;

    .line 126
    invoke-virtual {v15, v12, v13}, Landroidx/collection/i1;->p(J)V

    .line 129
    :cond_5
    move/from16 v26, v9

    .line 131
    :goto_4
    move-wide/from16 v16, v10

    .line 133
    goto :goto_5

    .line 134
    :cond_6
    if-eqz v6, :cond_5

    .line 136
    iget-object v15, v0, Landroidx/compose/ui/input/pointer/m;->e:Landroidx/collection/i1;

    .line 138
    move/from16 v26, v9

    .line 140
    invoke-virtual {v5}, Landroid/view/MotionEvent;->getEventTime()J

    .line 143
    move-result-wide v8

    .line 144
    invoke-static {v8, v9, v10, v11, v3}, Landroidx/compose/ui/input/pointer/m$a;->c(JJZ)J

    .line 147
    move-result-wide v8

    .line 148
    invoke-static {v8, v9}, Landroidx/compose/ui/input/pointer/m$a;->a(J)Landroidx/compose/ui/input/pointer/m$a;

    .line 151
    move-result-object v8

    .line 152
    invoke-virtual {v15, v12, v13, v8}, Landroidx/collection/i1;->m(JLjava/lang/Object;)V

    .line 155
    goto :goto_4

    .line 156
    :goto_5
    new-instance v11, Ls0/f;

    .line 158
    move-object v8, v14

    .line 159
    invoke-virtual {v5}, Landroid/view/MotionEvent;->getEventTime()J

    .line 162
    move-result-wide v14

    .line 163
    move/from16 v9, v26

    .line 165
    invoke-virtual {v5, v9}, Landroid/view/MotionEvent;->getPressure(I)F

    .line 168
    move-result v19

    .line 169
    if-eqz v8, :cond_7

    .line 171
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/m$a;->l()J

    .line 174
    move-result-wide v20

    .line 175
    invoke-static/range {v20 .. v21}, Landroidx/compose/ui/input/pointer/m$a;->i(J)J

    .line 178
    move-result-wide v20

    .line 179
    goto :goto_6

    .line 180
    :cond_7
    invoke-virtual {v5}, Landroid/view/MotionEvent;->getEventTime()J

    .line 183
    move-result-wide v20

    .line 184
    :goto_6
    if-eqz v8, :cond_8

    .line 186
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/m$a;->l()J

    .line 189
    move-result-wide v22

    .line 190
    invoke-static/range {v22 .. v23}, Landroidx/compose/ui/input/pointer/m$a;->h(J)J

    .line 193
    move-result-wide v22

    .line 194
    goto :goto_7

    .line 195
    :cond_8
    move-wide/from16 v22, v16

    .line 197
    :goto_7
    if-eqz v8, :cond_9

    .line 199
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/m$a;->l()J

    .line 202
    move-result-wide v24

    .line 203
    invoke-static/range {v24 .. v25}, Landroidx/compose/ui/input/pointer/m$a;->f(J)Z

    .line 206
    move-result v8

    .line 207
    move/from16 v24, v8

    .line 209
    goto :goto_8

    .line 210
    :cond_9
    const/16 v24, 0x0

    .line 212
    :goto_8
    const/16 v25, 0x0

    .line 214
    invoke-direct/range {v11 .. v25}, Ls0/f;-><init>(JJJZFJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 217
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 220
    add-int/lit8 v9, v9, 0x1

    .line 222
    const/4 v8, 0x0

    .line 223
    goto/16 :goto_2

    .line 225
    :cond_a
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/input/pointer/m;->l(Landroid/view/MotionEvent;)V

    .line 228
    if-eqz p2, :cond_b

    .line 230
    invoke-virtual/range {p2 .. p2}, Ls0/d;->j()I

    .line 233
    move-result v3

    .line 234
    :goto_9
    move v4, v3

    .line 235
    move v3, v1

    .line 236
    goto :goto_a

    .line 237
    :cond_b
    invoke-static {v5}, Ls0/b;->e(Landroid/view/MotionEvent;)I

    .line 240
    move-result v3

    .line 241
    goto :goto_9

    .line 242
    :goto_a
    new-instance v1, Ls0/a;

    .line 244
    invoke-static {v3}, Ls0/b;->c(I)I

    .line 247
    move-result v3

    .line 248
    const/4 v6, 0x0

    .line 249
    invoke-direct/range {v1 .. v6}, Ls0/a;-><init>(Ljava/util/List;IILandroid/view/MotionEvent;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 252
    return-object v1
.end method

.method public final e(Landroid/view/MotionEvent;Landroidx/compose/ui/input/pointer/u0;)Landroidx/compose/ui/input/pointer/h0;
    .locals 13
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    if-eq v0, v1, :cond_12

    .line 8
    const/4 v2, 0x4

    .line 9
    if-eq v0, v2, :cond_12

    .line 11
    invoke-direct {p0, p1}, Landroidx/compose/ui/input/pointer/m;->b(Landroid/view/MotionEvent;)V

    .line 14
    invoke-direct {p0, p1}, Landroidx/compose/ui/input/pointer/m;->a(Landroid/view/MotionEvent;)V

    .line 17
    const/16 v2, 0x9

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x1

    .line 21
    if-eq v0, v2, :cond_1

    .line 23
    const/4 v2, 0x7

    .line 24
    if-eq v0, v2, :cond_1

    .line 26
    const/16 v2, 0xa

    .line 28
    if-ne v0, v2, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v2, v3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    move v2, v4

    .line 34
    :goto_1
    const/16 v5, 0x8

    .line 36
    if-ne v0, v5, :cond_2

    .line 38
    move v5, v4

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move v5, v3

    .line 41
    :goto_2
    if-eqz v2, :cond_3

    .line 43
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 46
    move-result v6

    .line 47
    invoke-virtual {p1, v6}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 50
    move-result v6

    .line 51
    iget-object v7, p0, Landroidx/compose/ui/input/pointer/m;->c:Landroid/util/SparseBooleanArray;

    .line 53
    invoke-virtual {v7, v6, v4}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 56
    :cond_3
    if-eq v0, v4, :cond_5

    .line 58
    const/4 v6, 0x6

    .line 59
    if-eq v0, v6, :cond_4

    .line 61
    const/4 v0, -0x1

    .line 62
    goto :goto_3

    .line 63
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 66
    move-result v0

    .line 67
    goto :goto_3

    .line 68
    :cond_5
    move v0, v3

    .line 69
    :goto_3
    iget-object v6, p0, Landroidx/compose/ui/input/pointer/m;->d:Ljava/util/List;

    .line 71
    invoke-interface {v6}, Ljava/util/List;->clear()V

    .line 74
    sget-boolean v6, Landroidx/compose/ui/l;->k:Z

    .line 76
    const/16 v7, 0x22

    .line 78
    if-eqz v6, :cond_b

    .line 80
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 83
    move-result v6

    .line 84
    if-nez v6, :cond_b

    .line 86
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 88
    if-lt v6, v7, :cond_7

    .line 90
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/j;->a(Landroid/view/MotionEvent;)I

    .line 93
    move-result v6

    .line 94
    if-eq v6, v1, :cond_6

    .line 96
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/j;->a(Landroid/view/MotionEvent;)I

    .line 99
    move-result v6

    .line 100
    const/4 v8, 0x5

    .line 101
    if-ne v6, v8, :cond_7

    .line 103
    :cond_6
    move v6, v4

    .line 104
    goto :goto_4

    .line 105
    :cond_7
    move v6, v3

    .line 106
    :goto_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getButtonState()I

    .line 109
    move-result v8

    .line 110
    if-nez v8, :cond_9

    .line 112
    const/16 v8, 0x2002

    .line 114
    invoke-virtual {p1, v8}, Landroid/view/InputEvent;->isFromSource(I)Z

    .line 117
    move-result v8

    .line 118
    if-nez v8, :cond_8

    .line 120
    const v8, 0x100008

    .line 123
    invoke-virtual {p1, v8}, Landroid/view/InputEvent;->isFromSource(I)Z

    .line 126
    move-result v8

    .line 127
    if-eqz v8, :cond_9

    .line 129
    :cond_8
    move v8, v4

    .line 130
    goto :goto_5

    .line 131
    :cond_9
    move v8, v3

    .line 132
    :goto_5
    if-nez v6, :cond_a

    .line 134
    if-eqz v8, :cond_b

    .line 136
    :cond_a
    iput-boolean v4, p0, Landroidx/compose/ui/input/pointer/m;->h:Z

    .line 138
    :cond_b
    sget-boolean v6, Landroidx/compose/ui/l;->k:Z

    .line 140
    if-eqz v6, :cond_d

    .line 142
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 144
    if-lt v6, v7, :cond_d

    .line 146
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/j;->a(Landroid/view/MotionEvent;)I

    .line 149
    move-result v6

    .line 150
    if-ne v6, v1, :cond_d

    .line 152
    iput-boolean v4, p0, Landroidx/compose/ui/input/pointer/m;->i:Z

    .line 154
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 157
    move-result v0

    .line 158
    if-nez v0, :cond_c

    .line 160
    invoke-static {p1, v3}, Landroidx/compose/ui/input/pointer/k;->a(Landroid/view/MotionEvent;I)F

    .line 163
    move-result v0

    .line 164
    invoke-static {p1, v3}, Landroidx/compose/ui/input/pointer/l;->a(Landroid/view/MotionEvent;I)F

    .line 167
    move-result v1

    .line 168
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 171
    move-result v0

    .line 172
    int-to-long v2, v0

    .line 173
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 176
    move-result v0

    .line 177
    int-to-long v0, v0

    .line 178
    const/16 v5, 0x20

    .line 180
    shl-long/2addr v2, v5

    .line 181
    const-wide v5, 0xffffffffL

    .line 186
    and-long/2addr v0, v5

    .line 187
    or-long/2addr v0, v2

    .line 188
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 191
    move-result-object v0

    .line 192
    iput-object v0, p0, Landroidx/compose/ui/input/pointer/m;->j:Lo0/g;

    .line 194
    :cond_c
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/m;->d:Ljava/util/List;

    .line 196
    iget-object v8, p0, Landroidx/compose/ui/input/pointer/m;->j:Lo0/g;

    .line 198
    const/4 v9, 0x0

    .line 199
    const/4 v10, 0x0

    .line 200
    move-object v5, p0

    .line 201
    move-object v7, p1

    .line 202
    move-object v6, p2

    .line 203
    invoke-direct/range {v5 .. v10}, Landroidx/compose/ui/input/pointer/m;->f(Landroidx/compose/ui/input/pointer/u0;Landroid/view/MotionEvent;Lo0/g;IZ)Landroidx/compose/ui/input/pointer/i0;

    .line 206
    move-result-object p1

    .line 207
    move-object v6, v5

    .line 208
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 211
    goto :goto_8

    .line 212
    :cond_d
    move-object v6, p0

    .line 213
    move-object v8, p1

    .line 214
    move-object v7, p2

    .line 215
    iput-boolean v3, v6, Landroidx/compose/ui/input/pointer/m;->i:Z

    .line 217
    invoke-virtual {v8}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 220
    move-result p1

    .line 221
    move v10, v3

    .line 222
    :goto_6
    if-ge v10, p1, :cond_10

    .line 224
    iget-object p2, v6, Landroidx/compose/ui/input/pointer/m;->d:Ljava/util/List;

    .line 226
    if-nez v2, :cond_f

    .line 228
    if-eq v10, v0, :cond_f

    .line 230
    if-eqz v5, :cond_e

    .line 232
    invoke-virtual {v8}, Landroid/view/MotionEvent;->getButtonState()I

    .line 235
    move-result v1

    .line 236
    if-eqz v1, :cond_f

    .line 238
    :cond_e
    move v11, v4

    .line 239
    goto :goto_7

    .line 240
    :cond_f
    move v11, v3

    .line 241
    :goto_7
    const/4 v9, 0x0

    .line 242
    invoke-direct/range {v6 .. v11}, Landroidx/compose/ui/input/pointer/m;->f(Landroidx/compose/ui/input/pointer/u0;Landroid/view/MotionEvent;Lo0/g;IZ)Landroidx/compose/ui/input/pointer/i0;

    .line 245
    move-result-object v1

    .line 246
    move-object v12, v8

    .line 247
    move-object v8, v7

    .line 248
    move-object v7, v12

    .line 249
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 252
    add-int/lit8 v10, v10, 0x1

    .line 254
    move-object v12, v8

    .line 255
    move-object v8, v7

    .line 256
    move-object v7, v12

    .line 257
    goto :goto_6

    .line 258
    :cond_10
    move-object v7, v8

    .line 259
    :goto_8
    invoke-virtual {v7}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 262
    move-result p1

    .line 263
    if-ne p1, v4, :cond_11

    .line 265
    invoke-direct {p0}, Landroidx/compose/ui/input/pointer/m;->m()V

    .line 268
    :cond_11
    invoke-direct {p0, v7}, Landroidx/compose/ui/input/pointer/m;->l(Landroid/view/MotionEvent;)V

    .line 271
    new-instance p1, Landroidx/compose/ui/input/pointer/h0;

    .line 273
    invoke-virtual {v7}, Landroid/view/MotionEvent;->getEventTime()J

    .line 276
    move-result-wide v0

    .line 277
    iget-object p2, v6, Landroidx/compose/ui/input/pointer/m;->d:Ljava/util/List;

    .line 279
    invoke-direct {p1, v0, v1, p2, v7}, Landroidx/compose/ui/input/pointer/h0;-><init>(JLjava/util/List;Landroid/view/MotionEvent;)V

    .line 282
    return-object p1

    .line 283
    :cond_12
    move-object v6, p0

    .line 284
    iget-object p1, v6, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 286
    invoke-virtual {p1}, Landroid/util/SparseLongArray;->clear()V

    .line 289
    iget-object p1, v6, Landroidx/compose/ui/input/pointer/m;->c:Landroid/util/SparseBooleanArray;

    .line 291
    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clear()V

    .line 294
    invoke-direct {p0}, Landroidx/compose/ui/input/pointer/m;->m()V

    .line 297
    const/4 p1, 0x0

    .line 298
    return-object p1
.end method

.method public final g(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/m;->c:Landroid/util/SparseBooleanArray;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseBooleanArray;->delete(I)V

    .line 6
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 8
    invoke-virtual {v0, p1}, Landroid/util/SparseLongArray;->delete(I)V

    .line 11
    return-void
.end method

.method public final i()Landroid/util/SparseLongArray;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/m;->b:Landroid/util/SparseLongArray;

    .line 3
    return-object v0
.end method
